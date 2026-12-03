package com.sunmi.printerx.api;

import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.style.FileStyle;

/* JADX INFO: loaded from: classes2.dex */
public interface FileApi {
    void printFile(String str, PrintResult printResult) throws SdkException;

    void printFile(String str, FileStyle fileStyle, PrintResult printResult) throws SdkException;
}
