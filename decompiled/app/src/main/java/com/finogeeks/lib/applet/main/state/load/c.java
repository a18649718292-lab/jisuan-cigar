package com.finogeeks.lib.applet.main.state.load;

import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[IFinAppletRequest.ReLaunchMode.values().length];
        a = iArr;
        iArr[IFinAppletRequest.ReLaunchMode.PARAMS_EXIST.ordinal()] = 1;
        iArr[IFinAppletRequest.ReLaunchMode.ONLY_PARAMS_DIFF.ordinal()] = 2;
        iArr[IFinAppletRequest.ReLaunchMode.ALWAYS.ordinal()] = 3;
        iArr[IFinAppletRequest.ReLaunchMode.NEVER.ordinal()] = 4;
    }
}
