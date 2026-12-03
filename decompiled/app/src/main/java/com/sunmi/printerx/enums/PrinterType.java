package com.sunmi.printerx.enums;

/* JADX INFO: loaded from: classes2.dex */
public enum PrinterType {
    THERMAL(0, "thermal printer"),
    BLACK_LABEL(1, "black mark printer"),
    LABEL(2, "label printer"),
    NEEDLE(3, "needle printer"),
    LASER(4, "laser printer");

    private String name;
    private int type;

    PrinterType(int i, String str) {
        this.type = i;
        this.name = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }

    public static String valueOf(int i) {
        return values()[i].name;
    }
}
