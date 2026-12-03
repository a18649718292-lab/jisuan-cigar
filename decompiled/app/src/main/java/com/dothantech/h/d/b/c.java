package com.dothantech.h.d.b;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.dothantech.h.d.a.b.values().length];
        a = iArr;
        try {
            iArr[com.dothantech.h.d.a.b.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[com.dothantech.h.d.a.b.ALPHANUMERIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[com.dothantech.h.d.a.b.BYTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[com.dothantech.h.d.a.b.KANJI.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
