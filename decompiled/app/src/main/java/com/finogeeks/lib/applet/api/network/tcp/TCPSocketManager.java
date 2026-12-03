package com.finogeeks.lib.applet.api.network.tcp;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.huawei.hms.network.ai.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TCPSocketManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R!\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocketManager;", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket$Callback;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "socketId", "closeSocket", "(Ljava/lang/String;)Ljava/lang/String;", g0.g, "", "port", "timeout", "connectSocket", "(Ljava/lang/String;Ljava/lang/String;II)Ljava/lang/String;", "createSocket", "getSocketNotExistError", "", "onDestroy", "()V", "onSocketClose", "(Ljava/lang/String;)V", "onSocketConnect", "errMsg", "errCode", "onSocketError", "(Ljava/lang/String;Ljava/lang/String;I)V", "Lorg/json/JSONObject;", "info", "onSocketMessage", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "", "data", "sendSocketMessage", "(Ljava/lang/String;[B)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket;", "tcpSockets$delegate", "Lkotlin/Lazy;", "getTcpSockets", "()Ljava/util/List;", "tcpSockets", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TCPSocketManager implements TCPSocket.a {
    private final Lazy a;
    private final Host b;
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TCPSocketManager.class), "tcpSockets", "getTcpSockets()Ljava/util/List;"))};
    public static final b e = new b(null);
    private static final Lazy d = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b$a */
    /* JADX INFO: compiled from: TCPSocketManager.kt */
    static final class a extends Lambda implements Function0<ExecutorService> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newCachedThreadPool();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b$b */
    /* JADX INFO: compiled from: TCPSocketManager.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;"))};

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ExecutorService a() {
            Lazy lazy = TCPSocketManager.d;
            b bVar = TCPSocketManager.e;
            KProperty kProperty = a[0];
            return (ExecutorService) lazy.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b$c */
    /* JADX INFO: compiled from: TCPSocketManager.kt */
    static final class c implements Runnable {
        final /* synthetic */ TCPSocket b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        c(TCPSocket tCPSocket, String str, int i, int i2) {
            this.b = tCPSocket;
            this.c = str;
            this.d = i;
            this.e = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.a(this.c, this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b$d */
    /* JADX INFO: compiled from: TCPSocketManager.kt */
    static final class d implements Runnable {
        final /* synthetic */ TCPSocket b;
        final /* synthetic */ byte[] c;

        d(TCPSocket tCPSocket, byte[] bArr) {
            this.b = tCPSocket;
            this.c = bArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.b$e */
    /* JADX INFO: compiled from: TCPSocketManager.kt */
    static final class e extends Lambda implements Function0<List<TCPSocket>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<TCPSocket> invoke() {
            return new ArrayList();
        }
    }

    public TCPSocketManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = LazyKt.lazy(e.b);
    }

    private final List<TCPSocket> c() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (List) lazy.getValue();
    }

    private final String e(String str) {
        return "TCP Socket with socketId " + str + " does not exist";
    }

    public final String a(String socketId, String address, int i, int i2) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(address, "address");
        Iterator<T> it = c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TCPSocket) next).getD(), socketId));
        TCPSocket tCPSocket = (TCPSocket) next;
        if (tCPSocket == null) {
            return e(socketId);
        }
        e.a().execute(new c(tCPSocket, address, i, i2));
        return null;
    }

    public final String c(String socketId) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TCPSocket) next).getD(), socketId));
        TCPSocket tCPSocket = (TCPSocket) next;
        if (tCPSocket == null) {
            return e(socketId);
        }
        tCPSocket.a();
        return null;
    }

    public final String d(String socketId) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TCPSocket) next).getD(), socketId));
        if (((TCPSocket) next) == null) {
            c().add(new TCPSocket(socketId, this));
            return null;
        }
        return "TCP Socket with socketId " + socketId + " already exist";
    }

    @Override // com.finogeeks.lib.applet.api.network.tcp.TCPSocket.a
    public void b(String socketId) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        String string = new JSONObject().put("type", "onClose").put("socketId", socketId).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        HostBase.sendToServiceJSBridge$default(this.b, "onTCPEvent", string, 0, null, 8, null);
    }

    public final String a(String socketId, byte[] data) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Iterator<T> it = c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TCPSocket) next).getD(), socketId));
        TCPSocket tCPSocket = (TCPSocket) next;
        if (tCPSocket != null) {
            e.a().execute(new d(tCPSocket, data));
            return null;
        }
        return e(socketId);
    }

    @Override // com.finogeeks.lib.applet.api.network.tcp.TCPSocket.a
    public void a(String socketId) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        String string = new JSONObject().put("type", "onConnect").put("socketId", socketId).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        HostBase.sendToServiceJSBridge$default(this.b, "onTCPEvent", string, 0, null, 8, null);
    }

    @Override // com.finogeeks.lib.applet.api.network.tcp.TCPSocket.a
    public void a(String socketId, String str, int i) throws JSONException {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        JSONObject jSONObjectPut = new JSONObject().put("type", "onError").put("socketId", socketId);
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        String string = jSONObjectPut.put("payload", jSONObject.put("errMsg", str).put("errCode", i)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        HostBase.sendToServiceJSBridge$default(this.b, "onTCPEvent", string, 0, null, 8, null);
    }

    @Override // com.finogeeks.lib.applet.api.network.tcp.TCPSocket.a
    public void a(String socketId, JSONObject info) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(info, "info");
        String string = new JSONObject().put("type", "onMessage").put("socketId", socketId).put("payload", info).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        HostBase.sendToServiceJSBridge$default(this.b, "onTCPEvent", string, 0, null, 8, null);
    }

    public final void a() {
        Iterator<T> it = c().iterator();
        while (it.hasNext()) {
            ((TCPSocket) it.next()).b();
        }
        c().clear();
    }
}
