package com.capsuleai.identity.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.domain.Account;
import com.capsuleai.identity.domain.DisplayName;
import com.capsuleai.identity.domain.EmailAddress;
import com.capsuleai.identity.domain.PasswordHash;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CurrentAccountIdentityServiceTest {

    private static final Instant CREATED_AT = Instant.parse("2026-12-01T08:30:00Z");

    @Test
    void derivesSlugHandleFromDisplayNameWithDiacriticsAndSpaces() {
        InMemoryAccountRepository accounts = new InMemoryAccountRepository();
        UUID id = UUID.randomUUID();
        accounts.addIfEmailAvailable(new Account(
                id,
                new EmailAddress("danh@example.com"),
                new PasswordHash("hash"),
                Optional.of(new DisplayName("Nguyễn Đại Trường Đạt")),
                CREATED_AT));

        CurrentAccountIdentityService service = new CurrentAccountIdentityService(accounts);
        Optional<AccountIdentitySummary> summary = service.findByAccountId(id);

        assertThat(summary).contains(new AccountIdentitySummary(
                id, "danh@example.com", "Nguyễn Đại Trường Đạt", "@nguyen-dai-truong-dat"));
    }

    @Test
    void fallsBackToEmailLocalPartWhenDisplayNameIsAbsent() {
        InMemoryAccountRepository accounts = new InMemoryAccountRepository();
        UUID id = UUID.randomUUID();
        accounts.addIfEmailAvailable(new Account(
                id,
                new EmailAddress("alex.smith+work@example.com"),
                new PasswordHash("hash"),
                Optional.empty(),
                CREATED_AT));

        CurrentAccountIdentityService service = new CurrentAccountIdentityService(accounts);
        Optional<AccountProfile> profile = service.findProfileByAccountId(id);

        assertThat(profile).contains(new AccountProfile(
                id, "alex.smith+work@example.com", null, "@alex-smith-work", CREATED_AT));
    }

    @Test
    void returnsEmptyForUnknownAccount() {
        CurrentAccountIdentityService service = new CurrentAccountIdentityService(new InMemoryAccountRepository());
        assertThat(service.findByAccountId(UUID.randomUUID())).isEmpty();
        assertThat(service.findProfileByAccountId(UUID.randomUUID())).isEmpty();
    }

    @Test
    void findsSeveralAccountsAtOnceAndLeavesOutUnknownOnes() {
        InMemoryAccountRepository accounts = new InMemoryAccountRepository();
        UUID linh = UUID.randomUUID();
        UUID minh = UUID.randomUUID();
        accounts.addIfEmailAvailable(new Account(linh, new EmailAddress("linh@example.com"),
                new PasswordHash("hash"), Optional.of(new DisplayName("Linh")), CREATED_AT));
        accounts.addIfEmailAvailable(new Account(minh, new EmailAddress("minh@example.com"),
                new PasswordHash("hash"), Optional.empty(), CREATED_AT));

        CurrentAccountIdentityService service = new CurrentAccountIdentityService(accounts);

        assertThat(service.findByAccountIds(List.of(linh, minh, UUID.randomUUID()))).containsOnly(
                Map.entry(linh, new AccountIdentitySummary(linh, "linh@example.com", "Linh", "@linh")),
                Map.entry(minh, new AccountIdentitySummary(minh, "minh@example.com", null, "@minh")));
    }

    @Test
    void fallsBackToUserSlugWhenBaseHasNoAlphanumericCharacters() {
        assertThat(CurrentAccountIdentityService.deriveHandle("!!!", "a@b.com")).isEqualTo("@user");
    }
}
