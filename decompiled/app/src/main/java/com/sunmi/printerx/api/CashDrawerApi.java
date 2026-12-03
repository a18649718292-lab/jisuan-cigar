package com.sunmi.printerx.api;

import com.sunmi.printerx.SdkException;

/* JADX INFO: loaded from: classes2.dex */
public interface CashDrawerApi {
    boolean isOpen() throws SdkException;

    void open(PrintResult printResult) throws SdkException;
}
