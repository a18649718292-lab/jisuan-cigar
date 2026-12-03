package com.sunmi.printerx.api;

import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.enums.AccessoryInfo;
import com.sunmi.printerx.enums.PrinterInfo;
import com.sunmi.printerx.enums.PrinterParam;
import com.sunmi.printerx.enums.Status;

/* JADX INFO: loaded from: classes2.dex */
public interface QueryApi {
    String getAccessoryInfo(AccessoryInfo accessoryInfo) throws SdkException;

    String getInfo(PrinterInfo printerInfo) throws SdkException;

    int getParam(PrinterParam printerParam) throws SdkException;

    Status getStatus() throws SdkException;
}
