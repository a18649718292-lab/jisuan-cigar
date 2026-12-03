package com.finogeeks.lib.applet.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.util.Log;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.i0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NetworkConnectivityReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/utils/NetworkConnectivityReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "<init>", "(Landroid/content/Context;)V", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/finogeeks/lib/applet/utils/NetworkListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addListener", "(Lcom/finogeeks/lib/applet/utils/NetworkListener;)V", "Landroid/net/NetworkInfo;", "aNetworkInfo", "checkNetworkConnection", "(Landroid/content/Context;Landroid/net/NetworkInfo;)V", "onNetworkUpdate", "()V", "removeListeners", "", "isConnected", "Z", "", "listeners$delegate", "Lkotlin/Lazy;", "getListeners", "()Ljava/util/List;", "listeners", "", "networkType", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NetworkConnectivityReceiver extends BroadcastReceiver {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetworkConnectivityReceiver.class), "listeners", "getListeners()Ljava/util/List;"))};
    private final Lazy a;
    private boolean b;
    private String c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.i0$a */
    /* JADX INFO: compiled from: NetworkConnectivityReceiver.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.i0$b */
    /* JADX INFO: compiled from: NetworkConnectivityReceiver.kt */
    static final class b extends Lambda implements Function0<List<j0>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<j0> invoke() {
            return new ArrayList();
        }
    }

    static {
        new a(null);
    }

    public NetworkConnectivityReceiver(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = LazyKt.lazy(b.b);
        this.b = com.finogeeks.lib.applet.modules.common.c.b(context);
        this.c = "unknown";
    }

    private final void a(Context context, NetworkInfo networkInfo) {
        if (networkInfo == null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("connectivity");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
                networkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            } catch (Exception e) {
                Log.e("NetworkConnectivity", "Failed to report :" + e.getMessage(), e);
                return;
            }
        }
        this.c = com.finogeeks.lib.applet.modules.ext.u.a(com.finogeeks.lib.applet.modules.common.c.a(networkInfo), "none");
        boolean z = networkInfo != null && networkInfo.isConnectedOrConnecting();
        if (z) {
            Log.d("NetworkConnectivity", "## checkNetworkConnection() : Connected to " + networkInfo);
        } else if (networkInfo != null) {
            Log.d("NetworkConnectivity", "## checkNetworkConnection() : there is a default connection but it is not connected " + networkInfo);
        } else {
            Log.d("NetworkConnectivity", "## checkNetworkConnection() : there is no connection");
        }
        if (this.b == z) {
            Log.d("NetworkConnectivity", "## checkNetworkConnection() : No network update");
            return;
        }
        Log.d("NetworkConnectivity", "## checkNetworkConnection() : Warn there is a connection update");
        this.b = z;
        c();
    }

    private final List<j0> b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (List) lazy.getValue();
    }

    private final void c() {
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            ((j0) it.next()).a(this.b, this.c);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        Intrinsics.checkParameterIsNotNull(context, "context");
        NetworkInfo networkInfo = null;
        FLog.d$default("NetworkConnectivity", "onReceive", null, 4, null);
        if (intent != null && (extras = intent.getExtras()) != null && extras.containsKey("networkInfo")) {
            Object obj = extras.get("networkInfo");
            if (obj instanceof NetworkInfo) {
                NetworkInfo networkInfo2 = (NetworkInfo) obj;
                FLog.d$default("NetworkConnectivity", "networkInfo : " + networkInfo2, null, 4, null);
                networkInfo = networkInfo2;
            }
        }
        a(context, networkInfo);
    }

    public final void a(j0 listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        b().add(listener);
    }

    public final void a() {
        b().clear();
    }
}
