package com.finogeeks.lib.applet.modules.base;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BaseActivity.StatusBarStyle.values().length];
        a = iArr;
        iArr[BaseActivity.StatusBarStyle.DEFAULT.ordinal()] = 1;
        iArr[BaseActivity.StatusBarStyle.TRANSPARENT_FRONT_LIGHT.ordinal()] = 2;
        iArr[BaseActivity.StatusBarStyle.TRANSPARENT_FRONT_DARK.ordinal()] = 3;
        iArr[BaseActivity.StatusBarStyle.TRANSPARENT_FRONT_AUTO.ordinal()] = 4;
    }
}
