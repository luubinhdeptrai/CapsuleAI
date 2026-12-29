package com.capsuleai.outfitadviceanduse.application.ports;

import java.util.function.Supplier;

public interface OutfitTransactions {

    <T> T inTransaction(Supplier<T> work);
}
