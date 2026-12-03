package com.finogeeks.lib.applet.webview;

import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;

    static {
        int[] iArr = new int[WebSettings.ZoomDensity.values().length];
        a = iArr;
        iArr[WebSettings.ZoomDensity.FAR.ordinal()] = 1;
        iArr[WebSettings.ZoomDensity.MEDIUM.ordinal()] = 2;
        iArr[WebSettings.ZoomDensity.CLOSE.ordinal()] = 3;
        int[] iArr2 = new int[com.tencent.smtt.sdk.WebSettings.ZoomDensity.values().length];
        b = iArr2;
        iArr2[com.tencent.smtt.sdk.WebSettings.ZoomDensity.FAR.ordinal()] = 1;
        iArr2[com.tencent.smtt.sdk.WebSettings.ZoomDensity.MEDIUM.ordinal()] = 2;
        iArr2[com.tencent.smtt.sdk.WebSettings.ZoomDensity.CLOSE.ordinal()] = 3;
        int[] iArr3 = new int[WebSettings.LayoutAlgorithm.values().length];
        c = iArr3;
        iArr3[WebSettings.LayoutAlgorithm.NORMAL.ordinal()] = 1;
        iArr3[WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING.ordinal()] = 2;
        iArr3[WebSettings.LayoutAlgorithm.NARROW_COLUMNS.ordinal()] = 3;
        iArr3[WebSettings.LayoutAlgorithm.SINGLE_COLUMN.ordinal()] = 4;
        int[] iArr4 = new int[com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.values().length];
        d = iArr4;
        iArr4[com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.NORMAL.ordinal()] = 1;
        iArr4[com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.NARROW_COLUMNS.ordinal()] = 2;
        iArr4[com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.SINGLE_COLUMN.ordinal()] = 3;
        int[] iArr5 = new int[WebSettings.PluginState.values().length];
        e = iArr5;
        iArr5[WebSettings.PluginState.ON.ordinal()] = 1;
        iArr5[WebSettings.PluginState.OFF.ordinal()] = 2;
        iArr5[WebSettings.PluginState.ON_DEMAND.ordinal()] = 3;
        int[] iArr6 = new int[com.tencent.smtt.sdk.WebSettings.PluginState.values().length];
        f = iArr6;
        iArr6[com.tencent.smtt.sdk.WebSettings.PluginState.ON.ordinal()] = 1;
        iArr6[com.tencent.smtt.sdk.WebSettings.PluginState.OFF.ordinal()] = 2;
        iArr6[com.tencent.smtt.sdk.WebSettings.PluginState.ON_DEMAND.ordinal()] = 3;
        int[] iArr7 = new int[WebSettings.RenderPriority.values().length];
        g = iArr7;
        iArr7[WebSettings.RenderPriority.NORMAL.ordinal()] = 1;
        iArr7[WebSettings.RenderPriority.HIGH.ordinal()] = 2;
        iArr7[WebSettings.RenderPriority.LOW.ordinal()] = 3;
    }
}
