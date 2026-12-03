package com.finogeeks.lib.applet.main.game;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbsGameContainer.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IGameContainer {
    private final GameManager b;
    private final FinAppHomeActivity c;

    public a(FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.c = activity;
        this.b = GameManager.r.a(activity);
    }

    public final FinAppHomeActivity a() {
        return this.c;
    }

    public final GameManager b() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IGameContainer.a.a(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IGameContainer.a.b(this, str, str2, num, valueCallback);
    }
}
