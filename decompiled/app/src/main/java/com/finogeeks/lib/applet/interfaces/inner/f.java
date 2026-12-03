package com.finogeeks.lib.applet.interfaces.inner;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONObjectAction.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends a<JSONObject> {
    @Override // com.finogeeks.lib.applet.interfaces.inner.a
    public JSONObject a(String params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        return new JSONObject(params);
    }
}
