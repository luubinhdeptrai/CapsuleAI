package com.capsuleai.identity.api;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Published Identity contract: read basic identity metadata for an account id
 * without exposing Identity's domain or persistence types.
 */
public interface CurrentAccountIdentity {

    /**
     * @return the account summary if the account exists; otherwise empty
     */
    Optional<AccountIdentitySummary> findByAccountId(UUID accountId);

    /**
     * @return the summaries of the accounts that exist, by account id
     */
    Map<UUID, AccountIdentitySummary> findByAccountIds(Collection<UUID> accountIds);
}
