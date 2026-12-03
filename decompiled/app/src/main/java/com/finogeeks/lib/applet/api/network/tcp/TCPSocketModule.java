package com.finogeeks.lib.applet.api.network.tcp;

import android.util.Base64;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.ai.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TCPSocketModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocketModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "socketId", "closeTCPSocket", "connectTCPSocket", "createTCPSocket", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "sendTCPMessage", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocketManager;", "tcpSocketManager", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocketManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TCPSocketModule extends BaseApi {
    private TCPSocketManager a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.c$a */
    /* JADX INFO: compiled from: TCPSocketModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TCPSocketModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    private final void a(String str, ICallback iCallback) {
        TCPSocketManager tCPSocketManager = this.a;
        if (tCPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcpSocketManager");
        }
        String strD = tCPSocketManager.d(str);
        if (strD == null) {
            iCallback.onSuccess(null);
        } else {
            CallbackHandlerKt.fail(iCallback, strD);
        }
    }

    private final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        String address = jSONObject.optString(g0.g);
        int iOptInt = jSONObject.optInt("port", -1);
        double dOptDouble = jSONObject.optDouble("timeout", 2.0d);
        double d = dOptDouble > ((double) 0) ? dOptDouble : 2.0d;
        TCPSocketManager tCPSocketManager = this.a;
        if (tCPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcpSocketManager");
        }
        Intrinsics.checkExpressionValueIsNotNull(address, "address");
        String strA = tCPSocketManager.a(str, address, iOptInt, (int) (d * ((double) 1000)));
        if (strA == null) {
            iCallback.onSuccess(null);
        } else {
            CallbackHandlerKt.fail(iCallback, strA);
        }
    }

    private final void c(String str, JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject.isNull("message")) {
            return;
        }
        String strOptString = jSONObject.optString("message");
        TCPSocketManager tCPSocketManager = this.a;
        if (tCPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcpSocketManager");
        }
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(data, Base64.DEFAULT)");
        String strA = tCPSocketManager.a(str, bArrDecode);
        if (strA == null) {
            iCallback.onSuccess(null);
        } else {
            CallbackHandlerKt.fail(iCallback, strA);
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("TCPSocketModule", "invoke event:" + event + ", param:" + param, null, 4, null);
        if (this.a == null) {
            this.a = new TCPSocketManager(this.b);
        }
        String socketId = param.optString("socketId");
        int iHashCode = event.hashCode();
        if (iHashCode == -2079648868) {
            if (event.equals("closeTCPSocket")) {
                Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
                a(socketId, param, callback);
                return;
            }
            return;
        }
        if (iHashCode == -63526678) {
            if (event.equals("connectTCPSocket")) {
                Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
                b(socketId, param, callback);
                return;
            }
            return;
        }
        if (iHashCode == 276942478) {
            if (event.equals("sendTCPMessage")) {
                Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
                c(socketId, param, callback);
                return;
            }
            return;
        }
        if (iHashCode == 595359000 && event.equals("createTCPSocket")) {
            Intrinsics.checkExpressionValueIsNotNull(socketId, "socketId");
            a(socketId, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        TCPSocketManager tCPSocketManager = this.a;
        if (tCPSocketManager != null) {
            if (tCPSocketManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tcpSocketManager");
            }
            tCPSocketManager.a();
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"createTCPSocket", "connectTCPSocket", "sendTCPMessage", "closeTCPSocket"};
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        TCPSocketManager tCPSocketManager = this.a;
        if (tCPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcpSocketManager");
        }
        String strC = tCPSocketManager.c(str);
        if (strC == null) {
            iCallback.onSuccess(null);
        } else {
            CallbackHandlerKt.fail(iCallback, strC);
        }
    }
}
