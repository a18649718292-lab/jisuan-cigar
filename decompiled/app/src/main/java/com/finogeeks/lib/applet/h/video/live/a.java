package com.finogeeks.lib.applet.h.video.live;

import com.finogeeks.lib.applet.interfaces.INativeView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyICallback.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a implements INativeView.ICallback {
    @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
    public void onFail(Map<String, ? extends Object> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
    }

    @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
    public void onSuccess(Map<String, ? extends Object> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
    }
}
