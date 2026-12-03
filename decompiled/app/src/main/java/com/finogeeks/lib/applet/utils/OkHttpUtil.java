package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.rest.FinAppletHostnameVerifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.l0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OkHttpUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/utils/OkHttpUtil;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "callback", "", "enqueue", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "execute", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;)Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "newCall", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;)Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "uploadOkHttp", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "Lcom/finogeeks/lib/applet/main/host/Host;", "uploadClient", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class OkHttpUtil {
    public static final a d = new a(null);
    private com.finogeeks.lib.applet.f.c.x a;
    private volatile com.finogeeks.lib.applet.f.c.x b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.l0$a */
    /* JADX INFO: compiled from: OkHttpUtil.kt */
    public static final class a {
        private a() {
        }

        public final Map<String, String> a(JSONObject jSONObject) {
            HashMap map = new HashMap();
            if (jSONObject == null) {
                return map;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                String strOptString = jSONObject.optString(key);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "json.optString(key)");
                map.put(key, strOptString);
            }
            return map;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public OkHttpUtil(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized com.finogeeks.lib.applet.f.c.x a() {
        com.finogeeks.lib.applet.f.c.x xVar;
        if (this.a == null) {
            FLog.d$default("OkHttpUtil", "build client", null, 4, null);
            com.finogeeks.lib.applet.f.c.x.b builder = new com.finogeeks.lib.applet.f.c.x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            builder.a(false);
            builder.a(new com.finogeeks.lib.applet.rest.e());
            Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
            com.finogeeks.lib.applet.modules.ext.t.a(builder, FinAppEnv.INSTANCE.getFinAppConfig().isDebugMode(), null, 2, null);
            com.finogeeks.lib.applet.modules.ext.t.b(builder);
            builder.a(new FinAppletHostnameVerifier(this.c, null, 2, 0 == true ? 1 : 0));
            this.a = builder.a();
        }
        xVar = this.a;
        if (xVar == null) {
            Intrinsics.throwNpe();
        }
        return xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized com.finogeeks.lib.applet.f.c.x b() {
        com.finogeeks.lib.applet.f.c.x xVar;
        if (this.b == null) {
            com.finogeeks.lib.applet.f.c.x.b builder = new com.finogeeks.lib.applet.f.c.x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            builder.a(false);
            builder.a(new com.finogeeks.lib.applet.rest.e());
            Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
            com.finogeeks.lib.applet.modules.ext.t.a(builder, FinAppEnv.INSTANCE.getFinAppConfig().isDebugMode(), com.finogeeks.lib.applet.f.c.j0.a.EnumC0076a.HEADERS);
            com.finogeeks.lib.applet.modules.ext.t.b(builder);
            builder.a(new FinAppletHostnameVerifier(this.c, null, 2, 0 == true ? 1 : 0));
            this.b = builder.a();
        }
        xVar = this.b;
        if (xVar == null) {
            Intrinsics.throwNpe();
        }
        return xVar;
    }

    public final void a(com.finogeeks.lib.applet.f.c.a0 request, com.finogeeks.lib.applet.f.c.f callback) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a().a(request).a(callback);
    }

    public final com.finogeeks.lib.applet.f.c.e a(com.finogeeks.lib.applet.f.c.a0 request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        com.finogeeks.lib.applet.f.c.e eVarA = a().a(request);
        Intrinsics.checkExpressionValueIsNotNull(eVarA, "client().newCall(request)");
        return eVarA;
    }
}
