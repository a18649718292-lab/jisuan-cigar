package com.finogeeks.lib.applet.sdk.map;

import com.finogeeks.lib.applet.l.event.FinEventSigner;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.sdk.p013event.helper.ExtFinEventHelper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CustomMapEventSender.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final a a = new a();

    private a() {
    }

    private final String a(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("mapId", str);
        jSONObject3.put("eventName", str2);
        if (jSONObject != null) {
            jSONObject3.put("detail", jSONObject);
        }
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject2.get(next));
            }
        }
        String string = jSONObject3.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply {\n   …   }\n        }.toString()");
        return string;
    }

    public final /* synthetic */ void a(Host host, String event, String params) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        ExtFinEventHelper.INSTANCE.notifyServiceSubscribeHandler(host, event, params, 0, FinEventSigner.c.a(event, params, 0));
    }

    public final /* synthetic */ void a(Host host, String mapId, String eventName, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        String strA = a(mapId, eventName, jSONObject, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("mapId", mapId);
        ExtFinEventHelper.INSTANCE.notifyPageSubscribeHandler(host, "custom_event_onMapTask", strA, null, FinEventSigner.c.a("custom_event_onMapTask", strA, (int[]) null), jSONObject3);
    }
}
