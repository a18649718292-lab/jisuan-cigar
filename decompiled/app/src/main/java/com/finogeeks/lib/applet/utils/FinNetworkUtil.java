package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.telephony.TelephonyManager;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.v, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinNetworkUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/utils/FinNetworkUtil;", "", "()V", "TIMEOUT", "", "getForceCellularNetwork", "", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "networkCallback", "Lkotlin/Function1;", "Landroid/net/Network;", "Lkotlin/ParameterName;", "name", "network", "hasCellularTransport", "", "isMobileData", "isMobileDataAvailable", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinNetworkUtil {
    public static final FinNetworkUtil a = new FinNetworkUtil();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.v$a */
    /* JADX INFO: compiled from: FinNetworkUtil.kt */
    static final class a implements Runnable {
        final /* synthetic */ b b;
        final /* synthetic */ Context c;

        a(b bVar, Context context) {
            this.b = bVar;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (FinNetworkUtil.a.a(this.c) || this.b.a() != null) {
                return;
            }
            this.b.onUnavailable();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.v$b */
    /* JADX INFO: compiled from: FinNetworkUtil.kt */
    public static final class b extends ConnectivityManager.NetworkCallback {
        private volatile Boolean a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ ConnectivityManager c;

        b(Function1 function1, ConnectivityManager connectivityManager) {
            this.b = function1;
            this.c = connectivityManager;
        }

        public final Boolean a() {
            return this.a;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            super.onAvailable(network);
            if (this.a == null) {
                this.a = false;
                this.b.invoke(network);
                this.c.unregisterNetworkCallback(this);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            if (this.a == null) {
                this.a = true;
                this.b.invoke(null);
                this.c.unregisterNetworkCallback(this);
            }
        }
    }

    private FinNetworkUtil() {
    }

    public final boolean b(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.getType() == 0;
    }

    public final boolean c(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            Object systemService = context.getSystemService("phone");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.telephony.TelephonyManager");
            }
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            if (telephonyManager.getSimState() == 1) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return telephonyManager.isDataEnabled();
            }
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getDataEnabled", null);
            if (declaredMethod != null) {
                Object objInvoke = declaredMethod.invoke(telephonyManager, null);
                if (objInvoke != null) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(Context context, Function1<? super Network, Unit> networkCallback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(networkCallback, "networkCallback");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        if (systemService != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addTransportType(0).addCapability(12);
            NetworkRequest networkRequestBuild = builder.build();
            b bVar = new b(networkCallback, connectivityManager);
            if (Build.VERSION.SDK_INT >= 26) {
                connectivityManager.requestNetwork(networkRequestBuild, bVar, 5000);
                return;
            } else {
                connectivityManager.requestNetwork(networkRequestBuild, bVar);
                new Handler().postDelayed(new a(bVar, context), 5000);
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }

    public final boolean a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        if (systemService != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics.checkExpressionValueIsNotNull(allNetworks, "connectivityManager.allNetworks");
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (Intrinsics.areEqual((Object) (networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(0)) : null), (Object) true)) {
                    return true;
                }
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }
}
