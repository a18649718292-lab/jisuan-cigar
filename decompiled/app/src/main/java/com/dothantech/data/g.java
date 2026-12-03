package com.dothantech.data;

/* JADX INFO: compiled from: DzTagObject.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[DzTagObject.a.values().length];
        a = iArr;
        try {
            iArr[DzTagObject.a.Attribute.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[DzTagObject.a.Property.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
