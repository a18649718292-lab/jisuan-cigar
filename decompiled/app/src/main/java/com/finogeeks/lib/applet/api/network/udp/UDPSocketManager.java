package com.finogeeks.lib.applet.api.network.udp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.huawei.hms.network.ai.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: UDPSocketManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J-\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J8\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J8\u0010 \u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/udp/UDPSocketManager;", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket$Callback;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "udpSockets", "", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocket;", "getUdpSockets", "()Ljava/util/List;", "udpSockets$delegate", "Lkotlin/Lazy;", "bindUDPPort", "Lkotlin/Pair;", "", "", "socketId", "port", "(Ljava/lang/String;Ljava/lang/Integer;)Lkotlin/Pair;", "closeUDPSocket", "", "createUDPSocket", "getSocketIdNotExistError", "onDestroy", "", "onError", "errMsg", "onReceiveMessage", g0.g, "family", "size", "message", "sendUDPMessage", "", TypedValues.CycleType.S_WAVE_OFFSET, "length", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class UDPSocketManager implements UDPSocket.a {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UDPSocketManager.class), "udpSockets", "getUdpSockets()Ljava/util/List;"))};
    private final Lazy a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.b$a */
    /* JADX INFO: compiled from: UDPSocketManager.kt */
    static final class a extends Lambda implements Function0<List<UDPSocket>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<UDPSocket> invoke() {
            return new ArrayList();
        }
    }

    public UDPSocketManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = LazyKt.lazy(a.b);
    }

    private final List<UDPSocket> b() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (List) lazy.getValue();
    }

    private final String c(String str) {
        return "UDP Socket with socketId \"" + str + "\" does not exist";
    }

    public final Pair<Integer, String> a(String socketId, Integer num) {
        Object next;
        Pair<Integer, String> pairA;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((UDPSocket) next).getG(), socketId));
        UDPSocket uDPSocket = (UDPSocket) next;
        return (uDPSocket == null || (pairA = uDPSocket.a(num)) == null) ? TuplesKt.to(null, c(socketId)) : pairA;
    }

    public final boolean b(String socketId) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((UDPSocket) next).getG(), socketId));
        if (next != null) {
            return false;
        }
        b().add(new UDPSocket(socketId, this));
        return true;
    }

    @Override // com.finogeeks.lib.applet.api.network.udp.UDPSocket.a
    public void onError(String errMsg) {
        Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
        try {
            JSONObject jSONObjectPut = new JSONObject().put("errMsg", errMsg);
            HostBase.sendToServiceJSBridge$default(this.b, "onUDPError", jSONObjectPut.toString(), 0, null, 8, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String a(String socketId, String address, int i, byte[] message, int i2, int i3) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(address, "address");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((UDPSocket) next).getG(), socketId));
        UDPSocket uDPSocket = (UDPSocket) next;
        if (uDPSocket != null) {
            return uDPSocket.a(address, i, message, i2, i3);
        }
        return c(socketId);
    }

    public final boolean a(String socketId) {
        Object next;
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((UDPSocket) next).getG(), socketId));
        UDPSocket uDPSocket = (UDPSocket) next;
        if (uDPSocket == null) {
            return false;
        }
        uDPSocket.a();
        return true;
    }

    @Override // com.finogeeks.lib.applet.api.network.udp.UDPSocket.a
    public void a(String socketId, String address, String family, int i, int i2, String message) {
        Intrinsics.checkParameterIsNotNull(socketId, "socketId");
        Intrinsics.checkParameterIsNotNull(address, "address");
        Intrinsics.checkParameterIsNotNull(family, "family");
        Intrinsics.checkParameterIsNotNull(message, "message");
        try {
            JSONObject jSONObjectPut = new JSONObject().put("socketId", socketId).put(g0.g, address).put("family", family).put("port", i).put("size", i2).put("message", message);
            HostBase.sendToServiceJSBridge$default(this.b, "onUDPMessage", jSONObjectPut.toString(), 0, null, 8, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a() {
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            ((UDPSocket) it.next()).a();
        }
        b().clear();
    }
}
