package com.capsuleai.outfitadviceanduse.adapter.out.persistence;

import com.capsuleai.outfitadviceanduse.application.ports.OutfitTransactions;
import java.util.function.Supplier;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

/** {@link OutfitTransactions} backed by Spring's {@link TransactionTemplate}. */
public final class SpringOutfitTransactions implements OutfitTransactions {

    private final TransactionTemplate transactionTemplate;

    public SpringOutfitTransactions(PlatformTransactionManager transactionManager) {
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    @Override
    public <T> T inTransaction(Supplier<T> work) {
        return transactionTemplate.execute(status -> work.get());
    }
}
