package com.dothantech.printer;

/* JADX INFO: compiled from: DzPrinter.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class n {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;
    static final /* synthetic */ int[] c;
    static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[IDzPrinter.AddressType.values().length];
        d = iArr;
        try {
            iArr[IDzPrinter.AddressType.SPP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            d[IDzPrinter.AddressType.BLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            d[IDzPrinter.AddressType.DUAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            d[IDzPrinter.AddressType.USB.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[IDzPrinter.PrinterState.values().length];
        c = iArr2;
        try {
            iArr2[IDzPrinter.PrinterState.Disconnected.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            c[IDzPrinter.PrinterState.Connecting.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            c[IDzPrinter.PrinterState.Connected.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[IDzPrinter.GeneralProgress.values().length];
        b = iArr3;
        try {
            iArr3[IDzPrinter.GeneralProgress.Start.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            b[IDzPrinter.GeneralProgress.Info.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            b[IDzPrinter.GeneralProgress.Timeout.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            b[IDzPrinter.GeneralProgress.Cancelled.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            b[IDzPrinter.GeneralProgress.Failed.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr4 = new int[com.dothantech.b.b.EnumC0007b.a().length];
        a = iArr4;
        try {
            int i = com.dothantech.b.b.EnumC0007b.d;
            iArr4[3] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            int[] iArr5 = a;
            int i2 = com.dothantech.b.b.EnumC0007b.e;
            iArr5[4] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            int[] iArr6 = a;
            int i3 = com.dothantech.b.b.EnumC0007b.b;
            iArr6[1] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            int[] iArr7 = a;
            int i4 = com.dothantech.b.b.EnumC0007b.c;
            iArr7[2] = 4;
        } catch (NoSuchFieldError unused16) {
        }
    }
}
