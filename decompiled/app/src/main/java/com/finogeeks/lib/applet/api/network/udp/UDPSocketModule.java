package com.finogeeks.lib.applet.api.network.udp;

import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.huawei.hms.network.ai.g0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: UDPSocketModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/udp/UDPSocketModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "", "onDestroy", "()V", "bindUDPPort", "(Lorg/json/JSONObject;)Ljava/lang/String;", "closeUDPSocket", "createUDPSocket", "sendUDPMessage", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocketManager;", "udpSocketManager", "Lcom/finogeeks/lib/applet/api/network/udp/UDPSocketManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class UDPSocketModule extends SyncApi {
    private UDPSocketManager a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.p.c$a */
    /* JADX INFO: compiled from: UDPSocketModule.kt */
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
    public UDPSocketModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    private final String a(JSONObject jSONObject) {
        if (q.a(jSONObject)) {
            return getFailureRes("bindUDPPort", "param is empty");
        }
        String strOptString = jSONObject.optString("socketId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return getFailureRes("bindUDPPort", "socketId is " + strOptString);
        }
        int iOptInt = jSONObject.optInt("port", -1);
        UDPSocketManager uDPSocketManager = this.a;
        if (uDPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("udpSocketManager");
        }
        Pair<Integer, String> pairA = uDPSocketManager.a(strOptString, iOptInt == -1 ? null : Integer.valueOf(iOptInt));
        Integer first = pairA.getFirst();
        if (first != null && first.intValue() >= 0) {
            return getSuccessRes("bindUDPPort").put("port", first.intValue()).toString();
        }
        String second = pairA.getSecond();
        if (second == null || StringsKt.isBlank(second)) {
            second = "bound port is " + first;
        }
        return getFailureRes("bindUDPPort", second);
    }

    private final String b(JSONObject jSONObject) {
        if (q.a(jSONObject)) {
            return getFailureRes("closeUDPSocket", "param is empty");
        }
        String strOptString = jSONObject.optString("socketId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return getFailureRes("closeUDPSocket", "socketId is " + strOptString);
        }
        UDPSocketManager uDPSocketManager = this.a;
        if (uDPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("udpSocketManager");
        }
        if (uDPSocketManager.a(strOptString)) {
            return getSuccessRes("closeUDPSocket").toString();
        }
        return getFailureRes("closeUDPSocket", "UDP Socket with socketId " + strOptString + " does not exist");
    }

    private final String c(JSONObject jSONObject) {
        if (q.a(jSONObject)) {
            return getFailureRes("createUDPSocket", "param is empty");
        }
        String strOptString = jSONObject.optString("socketId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return getFailureRes("createUDPSocket", "socketId is " + strOptString);
        }
        UDPSocketManager uDPSocketManager = this.a;
        if (uDPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("udpSocketManager");
        }
        if (uDPSocketManager.b(strOptString)) {
            return getSuccessRes("createUDPSocket").toString();
        }
        return getFailureRes("createUDPSocket", "UDP Socket with socketId " + strOptString + " already exist");
    }

    private final String d(JSONObject jSONObject) {
        if (q.a(jSONObject)) {
            return getFailureRes("sendUDPMessage", "param is empty");
        }
        String strOptString = jSONObject.optString("socketId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return getFailureRes("sendUDPMessage", "socketId is " + strOptString);
        }
        String strOptString2 = jSONObject.optString(g0.g);
        if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
            return getFailureRes("sendUDPMessage", "address is " + strOptString2);
        }
        int iOptInt = jSONObject.optInt("port", -1);
        if (iOptInt == -1) {
            return getFailureRes("sendUDPMessage", "port is " + iOptInt);
        }
        if (jSONObject.isNull("message")) {
            return getFailureRes("sendUDPMessage", "message is null");
        }
        byte[] message = Base64.decode(jSONObject.optString("message"), 0);
        int iOptInt2 = jSONObject.optInt(TypedValues.CycleType.S_WAVE_OFFSET);
        int iOptInt3 = jSONObject.optInt("length", -1);
        if (iOptInt3 < 0) {
            iOptInt3 = message.length;
        }
        int i = iOptInt3;
        UDPSocketManager uDPSocketManager = this.a;
        if (uDPSocketManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("udpSocketManager");
        }
        Intrinsics.checkExpressionValueIsNotNull(message, "message");
        String strA = uDPSocketManager.a(strOptString, strOptString2, iOptInt, message, iOptInt2, i);
        return strA == null ? getSuccessRes("sendUDPMessage").toString() : getFailureRes("sendUDPMessage", strA);
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (this.a == null) {
            this.a = new UDPSocketManager(this.b);
        }
        int iHashCode = event.hashCode();
        if (iHashCode != -2144292996) {
            if (iHashCode != -2079217435) {
                if (iHashCode != -1727025490) {
                    if (iHashCode == 530714872 && event.equals("createUDPSocket")) {
                        return c(param);
                    }
                } else if (event.equals("sendUDPMessage")) {
                    return d(param);
                }
            } else if (event.equals("bindUDPPort")) {
                return a(param);
            }
        } else if (event.equals("closeUDPSocket")) {
            return b(param);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        UDPSocketManager uDPSocketManager = this.a;
        if (uDPSocketManager != null) {
            if (uDPSocketManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("udpSocketManager");
            }
            uDPSocketManager.a();
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"createUDPSocket", "bindUDPPort", "sendUDPMessage", "closeUDPSocket"};
    }
}
