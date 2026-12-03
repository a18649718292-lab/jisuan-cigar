package com.finogeeks.lib.applet.api.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NetworkModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/NetworkModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getLocalIPAddress", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getLocalIPAddressV2", "", "prefixLength", "prefixLengthToSubnetMask", "(I)Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NetworkModule extends BaseApi {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.k$a */
    /* JADX INFO: compiled from: NetworkModule.kt */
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
    public NetworkModule(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    private final String a(int i) {
        int i2 = (-1) << (32 - i);
        int[] iArr = new int[4];
        for (int i3 = 0; i3 <= 3; i3++) {
            iArr[i3] = i2 & 255;
            i2 >>= 8;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iArr[3]);
        sb.append('.');
        sb.append(iArr[2]);
        sb.append('.');
        sb.append(iArr[1]);
        sb.append('.');
        sb.append(iArr[0]);
        return sb.toString();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getLocalIPAddress"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (event.hashCode() == -218040648 && event.equals("getLocalIPAddress")) {
            a(event, callback);
        }
    }

    private final void a(String str, ICallback iCallback) throws JSONException {
        String str2;
        List<LinkAddress> linkAddresses;
        String strA;
        String str3 = "255.255.255.255";
        System.currentTimeMillis();
        try {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Object systemService = context.getApplicationContext().getSystemService(AppConfig.PRELOAD_RULE_NETWORK_WIFI);
            try {
                if (systemService != null) {
                    WifiManager wifiManager = (WifiManager) systemService;
                    WifiInfo wifiInfo = wifiManager.getConnectionInfo();
                    Intrinsics.checkExpressionValueIsNotNull(wifiInfo, "wifiInfo");
                    int ipAddress = wifiInfo.getIpAddress();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str2 = String.format("%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255)}, 4));
                    Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                    if (Build.VERSION.SDK_INT < 31) {
                        int i = wifiManager.getDhcpInfo().netmask;
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        strA = String.format("%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(i & 255), Integer.valueOf((i >> 8) & 255), Integer.valueOf((i >> 16) & 255), Integer.valueOf((i >> 24) & 255)}, 4));
                        Intrinsics.checkExpressionValueIsNotNull(strA, "java.lang.String.format(format, *args)");
                    } else {
                        Context context2 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        Object systemService2 = context2.getApplicationContext().getSystemService("connectivity");
                        if (systemService2 != null) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) systemService2;
                            LinkProperties linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork());
                            if (linkProperties != null && (linkAddresses = linkProperties.getLinkAddresses()) != null) {
                                strA = "255.255.255.255";
                                for (LinkAddress linkAddress : linkAddresses) {
                                    Intrinsics.checkExpressionValueIsNotNull(linkAddress, "linkAddress");
                                    InetAddress address = linkAddress.getAddress();
                                    Intrinsics.checkExpressionValueIsNotNull(address, "linkAddress.address");
                                    if (Intrinsics.areEqual(address.getHostAddress(), str2)) {
                                        strA = a(linkAddress.getPrefixLength());
                                    }
                                }
                            }
                            System.currentTimeMillis();
                            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
                            jSONObjectApiOk.put("localip", str2);
                            jSONObjectApiOk.put("netmask", str3);
                            iCallback.onSuccess(jSONObjectApiOk);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                    }
                    str3 = strA;
                    System.currentTimeMillis();
                    JSONObject jSONObjectApiOk2 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk2.put("localip", str2);
                    jSONObjectApiOk2.put("netmask", str3);
                    iCallback.onSuccess(jSONObjectApiOk2);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.net.wifi.WifiManager");
            } catch (Exception e) {
                e = e;
                FLog.e("NetworkModule", "get local ip address failure", e);
                str2 = "0.0.0.0";
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
