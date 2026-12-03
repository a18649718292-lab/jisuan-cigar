package com.finogeeks.lib.applet.api.network.udp;

import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.ai.g0;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.SocketException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: UDPSocket.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u000223B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ7\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket;", "", "", "socketId", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket$Callback;", "callback", "<init>", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket$Callback;)V", "", "port", "Lkotlin/Pair;", "bindPort", "(Ljava/lang/Integer;)Lkotlin/Pair;", "", "close", "()V", "receiveMessage", g0.g, "", "message", TypedValues.CycleType.S_WAVE_OFFSET, "length", "sendMessage", "(Ljava/lang/String;I[BII)Ljava/lang/String;", "startSocketThread", "boundPort", "Ljava/lang/Integer;", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket$Callback;", "Ljava/net/DatagramPacket;", "datagramPacket$delegate", "Lkotlin/Lazy;", "getDatagramPacket", "()Ljava/net/DatagramPacket;", "datagramPacket", "Ljava/net/DatagramSocket;", "datagramSocket", "Ljava/net/DatagramSocket;", "", "isSocketThreadRunning", "Z", "receiveByte$delegate", "getReceiveByte", "()[B", "receiveByte", "Ljava/lang/String;", "getSocketId", "()Ljava/lang/String;", "Ljava/lang/Thread;", "socketThread", "Ljava/lang/Thread;", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class UDPSocket {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UDPSocket.class), "receiveByte", "getReceiveByte()[B")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UDPSocket.class), "datagramPacket", "getDatagramPacket()Ljava/net/DatagramPacket;"))};
    private final Lazy a;
    private final Lazy b;
    private DatagramSocket c;
    private Thread d;
    private boolean e;
    private volatile Integer f;
    private final String g;
    private final a h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a$a */
    /* JADX INFO: compiled from: UDPSocket.kt */
    public interface a {
        void a(String str, String str2, String str3, int i, int i2, String str4);

        void onError(String str);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a$b */
    /* JADX INFO: compiled from: UDPSocket.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a$c */
    /* JADX INFO: compiled from: UDPSocket.kt */
    static final class c extends Lambda implements Function0<DatagramPacket> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final DatagramPacket invoke() {
            return new DatagramPacket(UDPSocket.this.d(), UDPSocket.this.d().length);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a$d */
    /* JADX INFO: compiled from: UDPSocket.kt */
    static final class d extends Lambda implements Function0<byte[]> {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final byte[] invoke() {
            return new byte[1024];
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.a$e */
    /* JADX INFO: compiled from: UDPSocket.kt */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            UDPSocket.this.e();
        }
    }

    static {
        new b(null);
    }

    public UDPSocket(String socketId, a callback) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.g = socketId;
        this.h = callback;
        this.a = LazyKt.lazy(d.b);
        this.b = LazyKt.lazy(new c());
    }

    private final DatagramPacket c() {
        Lazy lazy = this.b;
        KProperty kProperty = i[1];
        return (DatagramPacket) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] d() {
        Lazy lazy = this.a;
        KProperty kProperty = i[0];
        return (byte[]) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        while (this.e) {
            try {
                DatagramSocket datagramSocket = this.c;
                if (datagramSocket != null) {
                    datagramSocket.receive(c());
                }
                int length = c().getLength();
                String message = Base64.encodeToString(c().getData(), 0, length, 2);
                FLog.d$default("UDPSocket", "receiveMessage message : " + message, null, 4, null);
                InetAddress address = c().getAddress();
                String str = address instanceof Inet6Address ? "IPv6" : "IPv4";
                a aVar = this.h;
                String str2 = this.g;
                Intrinsics.checkExpressionValueIsNotNull(address, "address");
                String hostAddress = address.getHostAddress();
                Intrinsics.checkExpressionValueIsNotNull(hostAddress, "address.hostAddress");
                int port = c().getPort();
                Intrinsics.checkExpressionValueIsNotNull(message, "message");
                aVar.a(str2, hostAddress, str, port, length, message);
                c().setLength(1024);
            } catch (Exception e2) {
                e2.printStackTrace();
                a aVar2 = this.h;
                String message2 = e2.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                aVar2.onError(message2);
                a();
                return;
            }
        }
    }

    private final void f() {
        Thread thread = new Thread(new e());
        thread.start();
        this.e = true;
        this.d = thread;
    }

    public final Pair<Integer, String> a(Integer num) {
        if (num == null) {
            if (this.f == null) {
                try {
                    DatagramSocket datagramSocket = new DatagramSocket();
                    this.c = datagramSocket;
                    this.f = Integer.valueOf(datagramSocket.getLocalPort());
                    f();
                } catch (SocketException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            }
            e = null;
        } else if (this.f == null) {
            try {
                DatagramSocket datagramSocket2 = new DatagramSocket(num.intValue());
                this.c = datagramSocket2;
                this.f = Integer.valueOf(datagramSocket2.getLocalPort());
                f();
                e = null;
            } catch (SocketException e3) {
                e = e3;
                e.printStackTrace();
            }
        } else {
            if (!Intrinsics.areEqual(num, this.f)) {
                a();
            }
            try {
                DatagramSocket datagramSocket3 = new DatagramSocket(num.intValue());
                this.c = datagramSocket3;
                this.f = Integer.valueOf(datagramSocket3.getLocalPort());
                f();
                e = null;
            } catch (SocketException e4) {
                e = e4;
                e.printStackTrace();
            }
        }
        return TuplesKt.to(this.f, e != null ? e.getLocalizedMessage() : null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void a() {
        this.e = false;
        try {
            Thread thread = this.d;
            if (thread != null) {
                thread.interrupt();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        DatagramSocket datagramSocket = this.c;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        this.f = null;
    }

    public final String a(String address, int i2, byte[] message, int i3, int i4) {
        Intrinsics.checkParameterIsNotNull(address, "address");
        Intrinsics.checkParameterIsNotNull(message, "message");
        FLog.d$default("UDPSocket", "sendMessage : " + address + ", " + i2 + ", " + message + ", " + i3 + ", " + i4, null, 4, null);
        try {
            InetAddress byName = InetAddress.getByName(address);
            Intrinsics.checkExpressionValueIsNotNull(byName, "InetAddress.getByName(address)");
            DatagramPacket datagramPacket = new DatagramPacket(message, i3, i4, byName, i2);
            try {
                DatagramSocket datagramSocket = this.c;
                if (datagramSocket != null) {
                    datagramSocket.send(datagramPacket);
                }
                if (!FLog.INSTANCE.isEnableLog()) {
                    return null;
                }
                FLog.d$default("UDPSocket", "sendMessage succeed : " + new String(message, Charsets.UTF_8) + ", " + address + ", " + i2, null, 4, null);
                return null;
            } catch (Exception e2) {
                e = e2;
                if (FLog.INSTANCE.isEnableLog()) {
                    FLog.d$default("UDPSocket", "sendMessage failed : " + new String(message, Charsets.UTF_8) + ", " + address + ", " + i2, null, 4, null);
                }
                String message2 = e.getMessage();
                return message2 != null ? message2 : "";
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
