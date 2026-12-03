package com.finogeeks.lib.applet.externallib.wheel;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[Paint.Align.values().length];
        a = iArr;
        iArr[Paint.Align.LEFT.ordinal()] = 1;
        iArr[Paint.Align.RIGHT.ordinal()] = 2;
        int[] iArr2 = new int[WheelView.c.values().length];
        b = iArr2;
        iArr2[WheelView.c.WRAP.ordinal()] = 1;
        iArr2[WheelView.c.WRAP_ALL.ordinal()] = 2;
        int[] iArr3 = new int[WheelView.b.values().length];
        c = iArr3;
        iArr3[WheelView.b.LEFT.ordinal()] = 1;
        iArr3[WheelView.b.RIGHT.ordinal()] = 2;
    }
}
