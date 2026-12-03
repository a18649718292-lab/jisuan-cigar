package com.finogeeks.lib.applet.p004e.client.e;

import com.finogeeks.lib.applet.p004e.client.d.d;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProxyRequestJsonCreator.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    private a() {
    }

    private final String a(Object obj) {
        String string = ((JSONObject) new com.finogeeks.lib.applet.p004e.h.a().a(obj, JSONObject.class)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "ObjectMapper().convertVa…t::class.java).toString()");
        return string;
    }

    public final String a(String channelId) {
        Intrinsics.checkParameterIsNotNull(channelId, "channelId");
        return a(new d(new JSONObject().put(com.umeng.ccg.a.z, "connectToChannel").put("channelId", channelId).put("type", com.umeng.ccg.a.x)));
    }
}
