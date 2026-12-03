package com.finogeeks.lib.applet.interfaces.inner;

import com.finogeeks.lib.applet.interfaces.ICallback;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbsAction.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements d {
    public abstract T a(String str);

    public String a(String event, T t) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return null;
    }

    public void a(String event, T t, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        throw new NotImplementedError("An operation is not implemented: " + ("onInvokeAsync NOT implemented, You can see this error when onInvokeSync returned null for " + event + " event"));
    }

    @Override // com.finogeeks.lib.applet.interfaces.inner.d
    public final void a(String event, String params, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(event, a(params), callback);
    }

    @Override // com.finogeeks.lib.applet.interfaces.inner.d
    public final String a(String event, String params) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        return a(event, a(params));
    }
}
