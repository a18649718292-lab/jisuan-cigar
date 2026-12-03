package com.finogeeks.lib.applet.api.network;

import com.finogeeks.lib.applet.f.c.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NetWorkConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\tJ\u001c\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t*\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/NetWorkConfig;", "", "()V", "DEFAULT_PING_INTERVAL", "", "DEFAULT_TIME_OUT", "parseHeader", "Lcom/finogeeks/lib/applet/api/network/HeaderWrapper;", "headers", "", "", "", "toMapHeaders", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Headers;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class NetWorkConfig {
    public static final NetWorkConfig a = new NetWorkConfig();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.j$a */
    /* JADX INFO: compiled from: NetWorkConfig.kt */
    static final class a extends Lambda implements Function1<String, String> {
        final /* synthetic */ String b;
        final /* synthetic */ JSONArray c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, JSONArray jSONArray) {
            super(1);
            this.b = str;
            this.c = jSONArray;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (StringsKt.equals(this.b, "Set-Cookie", true)) {
                this.c.put(it);
            }
            return it;
        }
    }

    private NetWorkConfig() {
    }

    public final i a(Map<String, ? extends List<String>> headers) {
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        if (headers.isEmpty()) {
            return new i(new JSONArray(), new JSONObject());
        }
        JSONObject jSONObject = new JSONObject();
        Set<String> setKeySet = headers.keySet();
        JSONArray jSONArray = new JSONArray();
        for (String str : setKeySet) {
            jSONObject.put(str, CollectionsKt.joinToString$default((List) MapsKt.getValue(headers, str), null, null, null, 0, null, new a(str, jSONArray), 31, null));
        }
        return new i(jSONArray, jSONObject);
    }

    public final Map<String, List<String>> a(s toMapHeaders) {
        Intrinsics.checkParameterIsNotNull(toMapHeaders, "$this$toMapHeaders");
        Set<String> setB = toMapHeaders.b();
        Intrinsics.checkExpressionValueIsNotNull(setB, "names()");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setB, 10)), 16));
        for (Object obj : setB) {
            linkedHashMap.put(obj, toMapHeaders.b((String) obj));
        }
        return linkedHashMap;
    }
}
