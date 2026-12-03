package com.sunmi.printerx.enums;

/* JADX INFO: loaded from: classes2.dex */
public enum PrinterInfo {
    ID,
    NAME,
    VERSION,
    DISTANCE,
    CUTTER,
    HOT,
    DENSITY,
    TYPE,
    PAPER,
    GRAY,
    NULL;

    public static PrinterInfo findInfo(String str) {
        PrinterInfo[] printerInfoArrValues = values();
        for (int i = 0; i < 11; i++) {
            PrinterInfo printerInfo = printerInfoArrValues[i];
            if (printerInfo.name().equals(str)) {
                return printerInfo;
            }
        }
        return NULL;
    }
}
