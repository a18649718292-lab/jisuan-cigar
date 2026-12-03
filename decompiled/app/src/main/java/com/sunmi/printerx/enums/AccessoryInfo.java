package com.sunmi.printerx.enums;

/* JADX INFO: loaded from: classes2.dex */
public enum AccessoryInfo {
    ID,
    NAME,
    VERSION,
    NULL;

    public static AccessoryInfo findInfo(String str) {
        AccessoryInfo[] accessoryInfoArrValues = values();
        for (int i = 0; i < 4; i++) {
            AccessoryInfo accessoryInfo = accessoryInfoArrValues[i];
            if (accessoryInfo.name().equals(str)) {
                return accessoryInfo;
            }
        }
        return NULL;
    }
}
