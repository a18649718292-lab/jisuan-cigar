package com.dothantech.h.d.b;

/* JADX INFO: compiled from: MinimalEncoder.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[com.dothantech.h.d.a.b.values().length];
        b = iArr;
        try {
            iArr[com.dothantech.h.d.a.b.KANJI.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[com.dothantech.h.d.a.b.ALPHANUMERIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[com.dothantech.h.d.a.b.NUMERIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[com.dothantech.h.d.a.b.BYTE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[com.dothantech.h.d.a.b.ECI.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[e.c.values().length];
        a = iArr2;
        try {
            iArr2[e.c.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[e.c.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[e.c.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
