package com.taobao.idlefish.y.core.database;

public interface TransactionCallback {

    void handleEvent(Transaction transaction);

}
