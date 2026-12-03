package com.finogeeks.lib.applet.jsbridge;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSBridgeAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IJSBridge {
    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public String a(String str, String str2) {
        return null;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void a(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2) {
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2, String callbackId) {
        Intrinsics.checkParameterIsNotNull(callbackId, "callbackId");
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2) {
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2, String str3) {
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void d(String str, String str2, String str3) {
    }
}
