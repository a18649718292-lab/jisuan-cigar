package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import android.net.Network;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkRequestHandler;
import com.finogeeks.lib.applet.utils.FinNetworkUtil;
import javax.net.SocketFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RequestModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/RequestModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "taskId", "onAbort", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;", "requestModuleHandler$delegate", "Lkotlin/Lazy;", "getRequestModuleHandler", "()Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;", "requestModuleHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RequestModule extends BaseApi {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RequestModule.class), "requestModuleHandler", "getRequestModuleHandler()Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;"))};
    private final Lazy a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.l$a */
    /* JADX INFO: compiled from: RequestModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.l$b */
    /* JADX INFO: compiled from: RequestModule.kt */
    static final class b extends Lambda implements Function1<Network, Unit> {
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;
        final /* synthetic */ JSONObject e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ICallback iCallback, String str, JSONObject jSONObject) {
            super(1);
            this.c = iCallback;
            this.d = str;
            this.e = jSONObject;
        }

        public final void a(Network network) throws JSONException {
            if (network == null) {
                CallbackHandlerKt.forceCellularNetworkError(this.c);
            } else {
                RequestModule.this.b().a(this.d, this.e, this.c, network.getSocketFactory());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Network network) throws JSONException {
            a(network);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.l$c */
    /* JADX INFO: compiled from: RequestModule.kt */
    static final class c extends Lambda implements Function0<RequestModuleHandler> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RequestModuleHandler invoke() {
            return new RequestModuleHandler(RequestModule.this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestModule(Host host) {
        super(host.getF0());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = LazyKt.lazy(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RequestModuleHandler b() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (RequestModuleHandler) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{FLogCommonTag.REQUEST};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (event.hashCode() != 1095692943 || !event.equals(FLogCommonTag.REQUEST)) {
            callback.onFail();
            return;
        }
        boolean zOptBoolean = param.optBoolean("forceCellularNetwork", false);
        IAppletNetWorkRequestHandler iAppletNetWorkRequestHandlerA = b().a(event, this.b.getFinAppConfig());
        if (!zOptBoolean || iAppletNetWorkRequestHandlerA != null) {
            b().a(event, param, callback, (SocketFactory) null);
            return;
        }
        FinNetworkUtil finNetworkUtil = FinNetworkUtil.a;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (finNetworkUtil.b(context)) {
            b().a(event, param, callback, (SocketFactory) null);
            return;
        }
        FinNetworkUtil finNetworkUtil2 = FinNetworkUtil.a;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        if (!finNetworkUtil2.c(context2)) {
            CallbackHandlerKt.forceCellularNetworkError(callback);
            return;
        }
        FinNetworkUtil finNetworkUtil3 = FinNetworkUtil.a;
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        finNetworkUtil3.a(context3, new b(callback, event, param));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        b().a();
    }

    public final void a(String taskId) {
        Intrinsics.checkParameterIsNotNull(taskId, "taskId");
        b().a(taskId);
    }
}
