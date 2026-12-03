package com.finogeeks.lib.applet.api.file;

import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RequestCacheModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\r\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/api/file/RequestCacheModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/api/file/RequestCacheHandler;", "requestCacheHandler$delegate", "Lkotlin/Lazy;", "getRequestCacheHandler", "()Lcom/finogeeks/lib/applet/api/file/RequestCacheHandler;", "requestCacheHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RequestCacheModule extends SyncApi {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RequestCacheModule.class), "requestCacheHandler", "getRequestCacheHandler()Lcom/finogeeks/lib/applet/api/file/RequestCacheHandler;"))};
    private final Lazy a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.f$a */
    /* JADX INFO: compiled from: RequestCacheModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.f$b */
    /* JADX INFO: compiled from: RequestCacheModule.kt */
    static final class b extends Lambda implements Function0<RequestCacheHandler> {
        final /* synthetic */ Host b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Host host) {
            super(0);
            this.b = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RequestCacheHandler invoke() {
            return new RequestCacheHandler(this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestCacheModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = LazyKt.lazy(new b(host));
    }

    private final RequestCacheHandler b() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (RequestCacheHandler) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (event.hashCode() != -1391615831 || !event.equals("getRequestCache")) {
            return "";
        }
        FLog.d$default("RequestCacheModule", "invoke(sync): " + event + " ; param: " + param, null, 4, null);
        try {
            return b().a(event, param);
        } catch (Exception e) {
            FLog.e("RequestCacheModule", "invoke: ", e);
            String string = CallbackHandlerKt.apiFail(event, "").toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "apiFail(event, \"\").toString()");
            return string;
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"addRequestCache", "getRequestCache", "deleteRequestCache", "deleteRequestCaches", "clearRequestCaches"};
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("RequestCacheModule", "invoke: " + event + " ; param: " + param, null, 4, null);
        int iHashCode = event.hashCode();
        if (iHashCode != -941952652) {
            if (iHashCode != 20103038) {
                if (iHashCode != 309172051) {
                    if (iHashCode == 623194293 && event.equals("deleteRequestCaches")) {
                        b().b(param, callback);
                        return;
                    }
                } else if (event.equals("clearRequestCaches")) {
                    b().a(callback);
                    return;
                }
            } else if (event.equals("deleteRequestCache")) {
                b().a(param, callback);
                return;
            }
        } else if (event.equals("addRequestCache")) {
            b().a(event, param, callback);
            return;
        }
        callback.onFail();
    }
}
