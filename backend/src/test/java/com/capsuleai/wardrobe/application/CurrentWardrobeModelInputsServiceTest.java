package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.api.GarmentModelInput;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentFit;
import com.capsuleai.wardrobe.domain.GarmentLength;
import com.capsuleai.wardrobe.domain.GarmentMaterial;
import com.capsuleai.wardrobe.domain.GarmentNeckline;
import com.capsuleai.wardrobe.domain.GarmentPattern;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.GarmentSilhouette;
import com.capsuleai.wardrobe.domain.GarmentSleeveLength;
import com.capsuleai.wardrobe.domain.GarmentStyle;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import com.capsuleai.wardrobe.domain.ValueProvenance;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Every approved value must reach the layered OCPHN model as a label it knows. The expected labels come from
 * {@code layered-ocphn-vocabulary.json}, exported from the model's {@code build_properties_schema_dict()};
 * export it again when the model is retrained with another schema.
 */
class CurrentWardrobeModelInputsServiceTest {

    private static final Instant START = Instant.parse("2026-01-05T08:00:00Z");

    private static ModelVocabulary model;

    private final InMemoryGarmentRepository garments = new InMemoryGarmentRepository();
    private final CurrentWardrobeModelInputsService service = new CurrentWardrobeModelInputsService(garments);
    private final UUID owner = UUID.randomUUID();

    record ModelVocabulary(String schemaVersion, Map<String, List<String>> subtypesBySlot,
                           Map<String, List<String>> properties) {
    }

    @BeforeAll
    static void readModelVocabulary() throws IOException {
        try (InputStream file = CurrentWardrobeModelInputsServiceTest.class
                .getResourceAsStream("/layered-ocphn-vocabulary.json")) {
            model = JsonMapper.builder().build().readValue(file, ModelVocabulary.class);
        }
    }

    @ParameterizedTest
    @EnumSource(GarmentSubtype.class)
    void everySubtypeIsOneTheModelAcceptsForThatSlot(GarmentSubtype subtype) {
        GarmentModelInput input = translate(profile(subtype.category(), Optional.of(subtype)));

        assertThat(model.subtypesBySlot()).containsKey(input.slot());
        assertThat(model.subtypesBySlot().get(input.slot())).contains(input.subtype());
    }

    @Test
    void everyPropertyValueIsOneTheModelAccepts() {
        for (GarmentColor color : GarmentColor.values()) {
            assertAccepted(GarmentProfile.minimum(GarmentCategory.SHOES, color));
        }
        for (GarmentPattern pattern : GarmentPattern.values()) {
            assertAccepted(new GarmentProfile(GarmentCategory.SKIRTS, Optional.empty(), GarmentColor.RED,
                    EnumSet.allOf(GarmentMaterial.class), Optional.of(pattern), Set.of(), Optional.empty(),
                    Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                    Optional.empty()));
        }
        for (GarmentFit fit : GarmentFit.values()) {
            assertAccepted(top(fit, GarmentNeckline.ROUND, GarmentSleeveLength.SLEEVELESS, GarmentLength.HIP));
        }
        for (GarmentNeckline neckline : GarmentNeckline.values()) {
            assertAccepted(top(GarmentFit.SLIM, neckline, GarmentSleeveLength.SLEEVELESS, GarmentLength.HIP));
        }
        for (GarmentSleeveLength sleeveLength : GarmentSleeveLength.values()) {
            assertAccepted(top(GarmentFit.SLIM, GarmentNeckline.ROUND, sleeveLength, GarmentLength.HIP));
        }
        for (GarmentLength length : GarmentLength.values()) {
            assertAccepted(length.category() == GarmentCategory.TOPS
                    ? top(GarmentFit.SLIM, GarmentNeckline.ROUND, GarmentSleeveLength.SLEEVELESS, length)
                    : pants(GarmentSilhouette.SLIM, length));
        }
        for (GarmentSilhouette silhouette : GarmentSilhouette.values()) {
            assertAccepted(pants(silhouette, GarmentLength.LONG));
        }
    }

    @Test
    void allDressSubtypesBecomeTheModelsSingleOneAndCamisUsesTheModelsSpelling() {
        assertThat(translate(profile(GarmentCategory.DRESSES_JUMPSUITS, Optional.of(GarmentSubtype.JUMPSUIT))))
                .returns("Dresses / Jumpsuits", GarmentModelInput::slot)
                .returns("Dresses / Jumpsuits", GarmentModelInput::subtype);
        assertThat(translate(profile(GarmentCategory.TOPS, Optional.of(GarmentSubtype.TANKS_AND_CAMIS))).subtype())
                .isEqualTo("Tanks & Camils");
    }

    @Test
    void confirmedValuesUseTheModelsPropertyGroups() {
        assertThat(translate(top(GarmentFit.LOOSE, GarmentNeckline.V_NECK, GarmentSleeveLength.CAP_SLEEVE,
                GarmentLength.HIP)).properties())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "color", List.of("Navy"),
                        "material", List.of("Cotton", "Linen"),
                        "pattern", List.of("Striped"),
                        "top_fit", List.of("Loose"),
                        "top_neckline", List.of("V-Neck"),
                        "top_sleeve_length", List.of("Cap Sleeve"),
                        "top_length", List.of("Hip")));
        assertThat(translate(pants(GarmentSilhouette.WIDE_LEG, GarmentLength.SHORT)).properties())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "color", List.of("Navy"),
                        "pant_silhouette", List.of("Wide-leg"),
                        "pant_length", List.of("Short")));
    }

    @Test
    void valuesTheUserDidNotConfirmAreLeftForTheModelToEstimate() {
        GarmentModelInput input = translate(GarmentProfile.minimum(GarmentCategory.TOPS, GarmentColor.BLACK));

        assertThat(input.subtype()).isNull();
        assertThat(input.properties()).containsOnlyKeys("color");
    }

    @Test
    void onlyTheAccountsCurrentGarmentsAreReturnedNewestFirst() {
        Garment older = garment(owner, START, null);
        Garment newer = garment(owner, START.plusSeconds(60), null);
        garments.add(older);
        garments.add(newer);
        garments.add(garment(owner, START, START.plusSeconds(60)));
        garments.add(garment(UUID.randomUUID(), START, null));

        assertThat(service.findAll(owner)).extracting(GarmentModelInput::garmentId)
                .containsExactly(newer.id(), older.id());
        assertThat(service.findAll(UUID.randomUUID())).isEmpty();
    }

    private static void assertAccepted(GarmentProfile profile) {
        translate(profile).properties().forEach((group, labels) -> {
            assertThat(model.properties()).containsKey(group);
            assertThat(model.properties().get(group)).containsAll(labels);
        });
    }

    private static GarmentModelInput translate(GarmentProfile profile) {
        return CurrentWardrobeModelInputsService.translate(
                Garment.confirmManualEntry(UUID.randomUUID(), UUID.randomUUID(), profile, START));
    }

    private static Garment garment(UUID owner, Instant createdAt, Instant removedAt) {
        return new Garment(UUID.randomUUID(), owner, GarmentProfile.minimum(GarmentCategory.BAGS, GarmentColor.RED),
                ValueProvenance.USER_ENTERED, createdAt, removedAt);
    }

    private static GarmentProfile profile(GarmentCategory category, Optional<GarmentSubtype> subtype) {
        return new GarmentProfile(category, subtype, GarmentColor.NAVY, Set.of(), Optional.empty(), Set.of(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty());
    }

    private static GarmentProfile top(GarmentFit fit, GarmentNeckline neckline, GarmentSleeveLength sleeveLength,
                                      GarmentLength length) {
        return new GarmentProfile(GarmentCategory.TOPS, Optional.empty(), GarmentColor.NAVY,
                Set.of(GarmentMaterial.LINEN, GarmentMaterial.COTTON), Optional.of(GarmentPattern.STRIPED),
                Set.of(GarmentStyle.CASUAL), Optional.of(fit), Optional.of(neckline), Optional.of(sleeveLength),
                Optional.of(length), Optional.empty(), Optional.empty(), Optional.empty());
    }

    private static GarmentProfile pants(GarmentSilhouette silhouette, GarmentLength length) {
        return new GarmentProfile(GarmentCategory.PANTS, Optional.empty(), GarmentColor.NAVY, Set.of(),
                Optional.empty(), Set.of(), Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.of(length), Optional.of(silhouette), Optional.empty(), Optional.empty());
    }
}
