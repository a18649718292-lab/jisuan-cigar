package com.sunmi.printerx.api;

import com.sunmi.printerx.SdkException;

/* JADX INFO: loaded from: classes2.dex */
public interface CommandApi {
    void sendEscCommand(byte[] bArr) throws SdkException;

    void sendTsplCommand(byte[] bArr) throws SdkException;
}
