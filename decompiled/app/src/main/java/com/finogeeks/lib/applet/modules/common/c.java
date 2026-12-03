package com.finogeeks.lib.applet.modules.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final String a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        if (systemService != null) {
            return a(((ConnectivityManager) systemService).getActiveNetworkInfo());
        }
        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }

    public static final boolean b(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        Intrinsics.checkExpressionValueIsNotNull(activeNetworkInfo, "connectivityManager.acti…tworkInfo ?: return false");
        return activeNetworkInfo.isAvailable();
    }

    public static final boolean c(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Intrinsics.areEqual(a(context), AppConfig.PRELOAD_RULE_NETWORK_WIFI);
    }

    public static final String a(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            FLog.d$default("NetworkManager", "activeNetworkInfo is null", null, 4, null);
            return null;
        }
        if (!networkInfo.isConnectedOrConnecting()) {
            FLog.d$default("NetworkManager", "activeNetworkInfo is not connected or Connecting", null, 4, null);
            return null;
        }
        int type = networkInfo.getType();
        FLog.d$default("NetworkManager", "activeNetworkInfoType : " + type, null, 4, null);
        if (type == 1) {
            return AppConfig.PRELOAD_RULE_NETWORK_WIFI;
        }
        if (type != 0) {
            return "unknown";
        }
        int subtype = networkInfo.getSubtype();
        FLog.d$default("NetworkManager", "activeNetworkInfoSubtype : " + subtype, null, 4, null);
        if (subtype == 20) {
            return "5g";
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                return "unknown";
        }
    }

    public static final String a() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = networkInterfaces.nextElement();
                Intrinsics.checkExpressionValueIsNotNull(networkInterface, "networkInterface");
                Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddress = inetAddresses.nextElement();
                    Intrinsics.checkExpressionValueIsNotNull(inetAddress, "inetAddress");
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        return inetAddress.getHostAddress().toString();
                    }
                }
            }
            return null;
        } catch (SocketException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final JSONObject a(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        boolean z2 = !z;
        jSONObject.put("isWeakNetwork", z2);
        jSONObject.put("isNoNetwork", z2);
        return jSONObject;
    }
}
