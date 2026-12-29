package com.capsuleai.identity.application;

import com.capsuleai.identity.api.AccountIdentitySummary;
import com.capsuleai.identity.api.CurrentAccountIdentity;
import com.capsuleai.identity.application.ports.AccountRepository;
import com.capsuleai.identity.domain.Account;
import com.capsuleai.identity.domain.DisplayName;
import java.text.Normalizer;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Serves the authenticated account's profile and implements the published
 * {@link CurrentAccountIdentity} contract.
 */
public final class CurrentAccountIdentityService implements CurrentAccountIdentity {

    private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{M}+");
    private static final Pattern NON_SLUG_CHARS = Pattern.compile("[^a-z0-9]+");

    private final AccountRepository accounts;

    public CurrentAccountIdentityService(AccountRepository accounts) {
        this.accounts = Objects.requireNonNull(accounts, "accounts");
    }

    @Override
    public Optional<AccountIdentitySummary> findByAccountId(UUID accountId) {
        return findProfileByAccountId(accountId).map(CurrentAccountIdentityService::toSummary);
    }

    @Override
    public Map<UUID, AccountIdentitySummary> findByAccountIds(Collection<UUID> accountIds) {
        Objects.requireNonNull(accountIds, "accountIds");
        return accounts.findAllByIds(accountIds).stream()
                .map(account -> toSummary(toProfile(account)))
                .collect(Collectors.toMap(AccountIdentitySummary::accountId, summary -> summary));
    }

    public Optional<AccountProfile> findProfileByAccountId(UUID accountId) {
        Objects.requireNonNull(accountId, "accountId");
        return accounts.findById(accountId).map(CurrentAccountIdentityService::toProfile);
    }

    private static AccountIdentitySummary toSummary(AccountProfile profile) {
        return new AccountIdentitySummary(
                profile.accountId(), profile.email(), profile.displayName(), profile.handle());
    }

    private static AccountProfile toProfile(Account account) {
        String email = account.email().value();
        String displayName = account.displayName().map(DisplayName::value).orElse(null);
        String handle = deriveHandle(displayName, email);
        return new AccountProfile(account.id(), email, displayName, handle, account.createdAt());
    }

    static String deriveHandle(String displayName, String email) {
        String base = (displayName != null && !displayName.isBlank()) ? displayName : localPart(email);
        String normalized = Normalizer.normalize(base, Normalizer.Form.NFD);
        String withoutMarks = COMBINING_MARKS.matcher(normalized).replaceAll("");
        String asciiFolded = withoutMarks.replace('đ', 'd').replace('Đ', 'D').toLowerCase(Locale.ROOT);
        String slug = NON_SLUG_CHARS.matcher(asciiFolded).replaceAll("-");
        int start = 0;
        int end = slug.length();
        while (start < end && slug.charAt(start) == '-') {
            start++;
        }
        while (end > start && slug.charAt(end - 1) == '-') {
            end--;
        }
        String trimmed = slug.substring(start, end);
        return "@" + (trimmed.isEmpty() ? "user" : trimmed);
    }

    private static String localPart(String email) {
        int at = email.indexOf('@');
        return at > 0 ? email.substring(0, at) : email;
    }
}
