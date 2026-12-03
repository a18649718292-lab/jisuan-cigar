package com.finogeeks.lib.applet.modules.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.utils.b0;
import com.umeng.analytics.pro.f;
import java.util.UUID;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "", "getDeviceId", "()Ljava/lang/String;", "getUniqueDeviceId", "getUniqueDeviceIdUsingAndroidId", "getUniqueDeviceIdUsingRandomUUID", "Landroid/content/Context;", "Landroid/telephony/TelephonyManager;", "telephonyManager$delegate", "Lkotlin/Lazy;", "getTelephonyManager", "()Landroid/telephony/TelephonyManager;", "telephonyManager", "Landroid/net/wifi/WifiManager;", "wifiManager$delegate", "getWifiManager", "()Landroid/net/wifi/WifiManager;", "wifiManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DeviceManager {
    private static final Object b;
    private static volatile String c;
    private final Context a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.a$a */
    /* JADX INFO: compiled from: DeviceManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.a$b */
    /* JADX INFO: compiled from: DeviceManager.kt */
    static final class b extends Lambda implements Function0<TelephonyManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TelephonyManager invoke() {
            Object systemService = DeviceManager.this.a.getApplicationContext().getSystemService("phone");
            if (systemService != null) {
                return (TelephonyManager) systemService;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.telephony.TelephonyManager");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.a$c */
    /* JADX INFO: compiled from: DeviceManager.kt */
    static final class c extends Lambda implements Function0<WifiManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final WifiManager invoke() {
            Object systemService = DeviceManager.this.a.getApplicationContext().getSystemService(AppConfig.PRELOAD_RULE_NETWORK_WIFI);
            if (systemService != null) {
                return (WifiManager) systemService;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.wifi.WifiManager");
        }
    }

    static {
        KProperty[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceManager.class), "telephonyManager", "getTelephonyManager()Landroid/telephony/TelephonyManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceManager.class), "wifiManager", "getWifiManager()Landroid/net/wifi/WifiManager;"))};
        new a(null);
        b = new Object();
    }

    public DeviceManager(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = context;
        LazyKt.lazy(new b());
        LazyKt.lazy(new c());
    }

    private final String c() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("unique_id", 4);
        String string = sharedPreferences.getString("uniqueID", "");
        String str = string != null ? string : "";
        Intrinsics.checkExpressionValueIsNotNull(str, "sp.getString(KEY_UNIQUE_ID, \"\") ?: \"\"");
        if (str.length() > 0) {
            FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
            Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
            String strA = b0.a(com.finogeeks.lib.applet.utils.a.a(str, finClipSDKCoreManagerB.getSDKCoreContactKey()));
            Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(AE…nce().sdkCoreContactKey))");
            return strA;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID().toString()");
        FinClipSDKCoreManager finClipSDKCoreManagerB2 = com.finogeeks.lib.applet.m.a.a.b();
        Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB2, "FinClipSDKCoreManagerHolder.getInstance()");
        sharedPreferences.edit().putString("uniqueID", com.finogeeks.lib.applet.utils.a.b(string2, finClipSDKCoreManagerB2.getSDKCoreContactKey())).apply();
        String strA2 = b0.a(string2);
        Intrinsics.checkExpressionValueIsNotNull(strA2, "MD5Utils.getMD5String(uuid)");
        return strA2;
    }

    public final String b() {
        String str = c;
        if (str != null) {
            return str;
        }
        synchronized (b) {
            String str2 = c;
            if (str2 != null) {
                return str2;
            }
            String strC = c();
            c = strC;
            return strC;
        }
    }

    public final String a() {
        return b();
    }
}
