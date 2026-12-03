package com.finogeeks.lib.applet.api.network.tcp;

import android.util.Base64;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.ai.g0;
import com.umeng.analytics.pro.k;
import java.io.InputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TCPSocket.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\f\u0018\u00002\u00020\u0001:\u000212B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ!\u0010\u001a\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R$\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket;", "", "", "socketId", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket$Callback;", "callback", "<init>", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket$Callback;)V", "", "close", "()V", "closeQuietly", g0.g, "", "port", "timeout", "connect", "(Ljava/lang/String;II)V", "Ljava/net/Socket;", "socket", "loopReadData", "(Ljava/net/Socket;)V", "onSocketClose", "onSocketConnect", "errMsg", "errCode", "onSocketError", "(Ljava/lang/String;I)V", "", "data", "sendMessage", "([B)V", "Lcom/finogeeks/lib/applet/api/network/tcp/TCPSocket$Callback;", "", "<set-?>", "connected", "Z", "getConnected", "()Z", "", "forbiddenPorts$delegate", "Lkotlin/Lazy;", "getForbiddenPorts", "()[I", "forbiddenPorts", "Ljava/net/Socket;", "Ljava/lang/String;", "getSocketId", "()Ljava/lang/String;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TCPSocket {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TCPSocket.class), "forbiddenPorts", "getForbiddenPorts()[I"))};
    private final Lazy a;
    private Socket b;
    private boolean c;
    private final String d;
    private final a e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.a$a */
    /* JADX INFO: compiled from: TCPSocket.kt */
    public interface a {
        void a(String str);

        void a(String str, String str2, int i);

        void a(String str, JSONObject jSONObject);

        void b(String str);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.a$b */
    /* JADX INFO: compiled from: TCPSocket.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public TCPSocket(String socketId, a callback) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.d = socketId;
        this.e = callback;
        this.a = LazyKt.lazy(c.b);
    }

    private final int[] d() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (int[]) lazy.getValue();
    }

    private final void e() {
        this.e.b(this.d);
    }

    private final void f() {
        this.c = true;
        this.e.a(this.d);
    }

    public final void a(String address, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(address, "address");
        if (this.c) {
            a("this socket tcp has already connected", -1);
            return;
        }
        if (i <= 1024 || ArraysKt.contains(d(), i) || (8000 <= i && 8100 >= i)) {
            FLog.d$default("TCPSocket", "connect fail: 禁止的端口", null, 4, null);
            a("connect fail: invalid address " + address + ':' + i, -4);
            return;
        }
        try {
            InetAddress inetAddress = InetAddress.getByName(address);
            Intrinsics.checkExpressionValueIsNotNull(inetAddress, "inetAddress");
            if (inetAddress.isLoopbackAddress()) {
                FLog.d$default("TCPSocket", "connect fail: 回环地址", null, 4, null);
                a("connect fail: invalid address " + address + ':' + i, -4);
                return;
            }
            try {
                Socket socket = new Socket();
                socket.connect(new InetSocketAddress(address, i), i2);
                this.b = socket;
                InetAddress remoteAddress = socket.getInetAddress();
                InetAddress localAddress = socket.getLocalAddress();
                Intrinsics.checkExpressionValueIsNotNull(remoteAddress, "remoteAddress");
                String hostAddress = remoteAddress.getHostAddress();
                Intrinsics.checkExpressionValueIsNotNull(localAddress, "localAddress");
                if (!Intrinsics.areEqual(hostAddress, localAddress.getHostAddress())) {
                    f();
                    a(socket);
                } else {
                    FLog.d$default("TCPSocket", "connect fail: 禁止与本机IP通信", null, 4, null);
                    a("connect socket fail: Connection refused", -2);
                    e();
                }
            } catch (Exception e) {
                if (e instanceof IllegalArgumentException) {
                    a("invalid port \"" + i + Typography.quote, 2);
                } else if (e instanceof UnknownHostException) {
                    FLog.d$default("TCPSocket", "connect fail: 未知Host", null, 4, null);
                    a("connect socket getaddrinfo fail: " + e.getMessage(), 1);
                } else if (e instanceof SocketTimeoutException) {
                    a("connect socket fail: timeout", -2);
                } else {
                    a("connect socket fail: " + e.getMessage(), -2);
                }
                e();
            }
        } catch (Exception e2) {
            FLog.d$default("TCPSocket", "connect fail: 无法解析ip地址", null, 4, null);
            a("connect socket getaddrinfo fail: " + e2.getMessage(), 1);
        }
    }

    public final void b() {
        try {
            Socket socket = this.b;
            if (socket != null) {
                socket.close();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.o.a$c */
    /* JADX INFO: compiled from: TCPSocket.kt */
    static final class c extends Lambda implements Function0<int[]> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{1099, 1433, 1521, 1719, 1720, 1723, k.a, 2375, 3128, 3306, 3389, 3659, 4045, 5060, 5061, 5432, 5984, 6379, 6000, 6566, 7001, 7002, 8443, 8888, 9200, 9300, 10051, 10080, 11211, 27017, 27018, 27019};
        }
    }

    private final void a(Socket socket) {
        String str;
        String str2;
        String str3 = "recv socket fail: ";
        InetAddress remoteAddress = socket.getInetAddress();
        Intrinsics.checkExpressionValueIsNotNull(remoteAddress, "remoteAddress");
        String hostAddress = remoteAddress.getHostAddress();
        Object obj = remoteAddress instanceof Inet4Address ? "IPv4" : "IPv6";
        int port = socket.getPort();
        InetAddress localAddress = socket.getLocalAddress();
        Intrinsics.checkExpressionValueIsNotNull(localAddress, "localAddress");
        String hostAddress2 = localAddress.getHostAddress();
        String str4 = localAddress instanceof Inet4Address ? "IPv4" : "IPv6";
        int localPort = socket.getLocalPort();
        try {
            InputStream inputStream = socket.getInputStream();
            byte[] bArr = new byte[4096];
            Ref.IntRef intRef = new Ref.IntRef();
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    intRef.element = i;
                    InputStream inputStream2 = inputStream;
                    if (i != -1) {
                        str2 = str3;
                        try {
                            Object obj2 = obj;
                            JSONObject info = new JSONObject().put("message", Base64.encodeToString(bArr, 0, intRef.element, 2)).put("remoteInfo", new JSONObject().put(g0.g, hostAddress).put("port", port).put("family", obj).put("size", intRef.element)).put("localInfo", new JSONObject().put(g0.g, hostAddress2).put("port", localPort).put("family", str4)).put("size", intRef.element);
                            a aVar = this.e;
                            String str5 = this.d;
                            Intrinsics.checkExpressionValueIsNotNull(info, "info");
                            aVar.a(str5, info);
                            inputStream = inputStream2;
                            str3 = str2;
                            obj = obj2;
                        } catch (Exception e) {
                            e = e;
                        }
                    } else {
                        str2 = str3;
                        a("recv socket fail: remote socket " + this.d + " closed", -2);
                        return;
                    }
                    e = e;
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                }
                try {
                    if (!this.c) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    str = str2;
                    try {
                        sb.append(str);
                        sb.append(e.getMessage());
                        a(sb.toString(), -2);
                        return;
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = str2;
                }
                a(str + e.getMessage(), -2);
                return;
            }
        } catch (Exception e5) {
            e = e5;
            str = "recv socket fail: ";
        }
    }

    public final void a(byte[] data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (!this.c) {
            a("send socket tcp not call accept or connect", -1);
            return;
        }
        Socket socket = this.b;
        if (socket != null) {
            try {
                socket.getOutputStream().write(data);
            } catch (Exception e) {
                a("send socket fail: " + e.getMessage(), -2);
            }
        }
    }

    public final void a() {
        if (!this.c) {
            a("close socket tcp not call bind or connect", -1);
            return;
        }
        this.c = false;
        b();
        e();
    }

    private final void a(String str, int i) {
        this.e.a(this.d, str, i);
    }
}
