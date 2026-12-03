package com.finogeeks.lib.applet.api.device;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SystemInfoModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0018R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/SystemInfoModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "getAppAuthorizeSetting", "()Ljava/lang/String;", "getAppBaseInfo", "getDeviceInfo", "getRendererUserAgent", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getSystemInfo", "getSystemInfoSync", "getSystemSetting", "getWindowInfo", "openAppAuthorizeSetting", "openSystemBluetoothSetting", "Lcom/finogeeks/lib/applet/api/device/SystemInfoHandler;", "systemInfoHandler$delegate", "Lkotlin/Lazy;", "getSystemInfoHandler", "()Lcom/finogeeks/lib/applet/api/device/SystemInfoHandler;", "systemInfoHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SystemInfoModule extends SyncApi {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SystemInfoModule.class), "systemInfoHandler", "getSystemInfoHandler()Lcom/finogeeks/lib/applet/api/device/SystemInfoHandler;"))};
    public static final a c = new a(null);
    private final Lazy a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.m$a */
    /* JADX INFO: compiled from: SystemInfoModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long a(long j) {
            return (System.nanoTime() - j) / 1000000;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.m$b */
    /* JADX INFO: compiled from: SystemInfoModule.kt */
    static final class b extends Lambda implements Function0<l> {
        final /* synthetic */ Host b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Host host) {
            super(0);
            this.b = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final l invoke() {
            return new l(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemInfoModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = LazyKt.lazy(new b(host));
    }

    private final void a(ICallback iCallback) {
        JSONObject jSONObjectD = e().d();
        if (jSONObjectD == null) {
            iCallback.onFail();
        } else {
            iCallback.onSuccess(jSONObjectD);
        }
    }

    private final void b(ICallback iCallback) {
        JSONObject jSONObjectF = e().f();
        if (jSONObjectF == null) {
            CallbackHandlerKt.cancelAsFail(iCallback);
        } else {
            iCallback.onSuccess(jSONObjectF);
        }
    }

    private final String c() {
        try {
            JSONObject jSONObjectB = e().b();
            return String.valueOf(jSONObjectB != null ? jSONObjectB.put("errMsg", "getAppBaseInfo:ok") : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private final String d() {
        try {
            JSONObject jSONObjectC = e().c();
            return String.valueOf(jSONObjectC != null ? jSONObjectC.put("errMsg", "getDeviceInfo:ok") : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private final l e() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (l) lazy.getValue();
    }

    private final String f() {
        long jNanoTime = System.nanoTime();
        try {
            JSONObject jSONObjectF = e().f();
            return String.valueOf(jSONObjectF != null ? jSONObjectF.put("errMsg", "getSystemInfoSync:ok") : null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            FLog.d$default("SystemInfoModule", "getSystemInfoSync cost time:" + c.a(jNanoTime) + "ms", null, 4, null);
        }
    }

    private final String g() {
        try {
            JSONObject jSONObjectG = e().g();
            return String.valueOf(jSONObjectG != null ? jSONObjectG.put("errMsg", "getSystemSetting:ok") : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private final String h() {
        try {
            JSONObject jSONObjectH = e().h();
            return String.valueOf(jSONObjectH != null ? jSONObjectH.put("errMsg", "getWindowInfo:ok") : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1408327743) {
            if (event.equals("getRendererUserAgent")) {
                a(callback);
            }
        } else if (iHashCode == -245314626) {
            if (event.equals("openAppAuthorizeSetting")) {
                c(callback);
            }
        } else if (iHashCode == 344806259) {
            if (event.equals("getSystemInfo")) {
                b(callback);
            }
        } else if (iHashCode == 1049246459 && event.equals("openSystemBluetoothSetting")) {
            d(callback);
        }
    }

    private final void c(ICallback iCallback) {
        try {
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            intent.setData(Uri.fromParts(WiseOpenHianalyticsData.UNION_PACKAGE, context.getPackageName(), null));
            iCallback.startActivity(intent);
            iCallback.onSuccess(null);
        } catch (Exception unused) {
            iCallback.onFail();
        }
    }

    private final void d(ICallback iCallback) {
        iCallback.startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getSystemInfo", "getSystemInfoSync", "getSystemSetting", "getDeviceInfo", "getAppBaseInfo", "getRendererUserAgent", "getWindowInfo", "openAppAuthorizeSetting", "openSystemBluetoothSetting", "getAppAuthorizeSetting"};
    }

    private final String b() {
        try {
            JSONObject jSONObjectA = e().a();
            return String.valueOf(jSONObjectA != null ? jSONObjectA.put("errMsg", "getAppAuthorizeSetting:ok") : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        switch (event.hashCode()) {
            case -1641549650:
                if (event.equals("getSystemInfoSync")) {
                    return f();
                }
                return null;
            case -1614183638:
                if (event.equals("getAppBaseInfo")) {
                    return c();
                }
                return null;
            case -1397887637:
                if (event.equals("getSystemSetting")) {
                    return g();
                }
                return null;
            case 483103770:
                if (event.equals("getDeviceInfo")) {
                    return d();
                }
                return null;
            case 1564472500:
                if (event.equals("getWindowInfo")) {
                    return h();
                }
                return null;
            case 2029440818:
                if (event.equals("getAppAuthorizeSetting")) {
                    return b();
                }
                return null;
            default:
                return null;
        }
    }
}
