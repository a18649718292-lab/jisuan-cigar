package com.finogeeks.lib.applet.api.device;

import android.content.res.Resources;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.huawei.hms.network.embedded.k;
import com.huawei.hms.network.embedded.q2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ScreenModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0013J\u0019\u0010 \u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b \u0010\u001bR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R#\u0010+\u001a\n &*\u0004\u0018\u00010%0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/ScreenModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "checkStartListenScreenShot", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "enableUserCaptureScreenListener", "", "getMaxScreenBrightness", "()I", "getScreenBrightness", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "setKeepScreenOn", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "setScreenBrightness", "startListenScreenShot", "stopListenScreenShot", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/modules/common/ScreenShotListenManager;", "kotlin.jvm.PlatformType", "screenShotListenManager$delegate", "Lkotlin/Lazy;", "getScreenShotListenManager", "()Lcom/finogeeks/lib/applet/modules/common/ScreenShotListenManager;", "screenShotListenManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ScreenModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScreenModule.class), "screenShotListenManager", "getScreenShotListenManager()Lcom/finogeeks/lib/applet/modules/common/ScreenShotListenManager;"))};
    private final FragmentActivity a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$a */
    /* JADX INFO: compiled from: ScreenModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$b */
    /* JADX INFO: compiled from: ScreenModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "preAllow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ String d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$b$a */
        /* JADX INFO: compiled from: ScreenModule.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.i$default("ScreenModule", "listen screen shot, granted permission", null, 4, null);
                b bVar = b.this;
                bVar.c.authResultCallback(bVar.d, true);
                ScreenModule.this.d();
                b.this.e.onSuccess(null);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScreenModule.kt */
        static final class C0025b extends Lambda implements Function1<String[], Unit> {
            C0025b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.i$default("ScreenModule", "listen screen shot, denied permission", null, 4, null);
                b bVar = b.this;
                bVar.c.authResultCallback(bVar.d, false);
                b bVar2 = b.this;
                CallbackHandlerKt.unauthorized(bVar2.e, bVar2.f, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$b$c */
        /* JADX INFO: compiled from: ScreenModule.kt */
        static final class c extends Lambda implements Function0<Unit> {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.i$default("ScreenModule", "listen screen shot, disable request permission", null, 4, null);
                b bVar = b.this;
                bVar.c.authResultCallback(bVar.d, false);
                b bVar2 = b.this;
                CallbackHandlerKt.disableAuthorized(bVar2.e, bVar2.f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AppletScopeManager appletScopeManager, String str, ICallback iCallback, String str2) {
            super(1);
            this.c = appletScopeManager;
            this.d = str;
            this.e = iCallback;
            this.f = str2;
        }

        public final void a(boolean z) {
            if (z) {
                com.finogeeks.lib.applet.modules.ext.a.a(ScreenModule.this.a, 2, new a(), new C0025b(), new c());
            } else {
                this.c.authResultCallback(this.d, false);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$c */
    /* JADX INFO: compiled from: ScreenModule.kt */
    static final class c extends Lambda implements Function0<com.finogeeks.lib.applet.modules.common.d> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.modules.common.d invoke() {
            return com.finogeeks.lib.applet.modules.common.d.a(ScreenModule.this.a.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.k$d */
    /* JADX INFO: compiled from: ScreenModule.kt */
    static final class d implements com.finogeeks.lib.applet.modules.common.d.b {
        d() {
        }

        @Override // com.finogeeks.lib.applet.modules.common.d.b
        public final void a(String str) {
            FLog.i$default("ScreenModule", "onShot", null, 4, null);
            HostBase.sendToServiceJSBridge$default(ScreenModule.this.c, "onUserCaptureScreen", "{}", 0, null, 8, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = host.getL();
        this.b = LazyKt.lazy(new c());
    }

    private final com.finogeeks.lib.applet.modules.common.d c() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (com.finogeeks.lib.applet.modules.common.d) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        b((ICallback) null);
        c().a(new d());
        c().a();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1350947233) {
            if (event.equals("setScreenBrightness")) {
                b(param, callback);
            }
        } else if (iHashCode == -1225644142) {
            if (event.equals("setKeepScreenOn")) {
                a(param, callback);
            }
        } else if (iHashCode == 192780627) {
            if (event.equals("getScreenBrightness")) {
                a(callback);
            }
        } else if (iHashCode == 2125054680 && event.equals("enableUserCaptureScreenListener")) {
            a(event, param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        b((ICallback) null);
    }

    private final void a(ICallback iCallback) {
        Window window = this.a.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes == null) {
            iCallback.onFail();
            return;
        }
        float f = attributes.screenBrightness;
        if (f == -1.0f) {
            try {
                f = Settings.System.getFloat(this.a.getContentResolver(), "screen_brightness") / Math.max(b(), 255);
            } catch (Exception e) {
                e.printStackTrace();
                iCallback.onFail();
                return;
            }
        }
        iCallback.onSuccess(new JSONObject().put("value", Float.valueOf(f)));
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        Window window = this.a.getWindow();
        if (window == null) {
            iCallback.onFail();
            return;
        }
        double d2 = -1;
        double dOptDouble = jSONObject.optDouble("value", d2);
        if (dOptDouble < 0 && dOptDouble != d2) {
            dOptDouble = 0.0d;
        } else if (dOptDouble > 1) {
            dOptDouble = 1.0d;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.screenBrightness = (float) dOptDouble;
        } else {
            attributes = null;
        }
        window.setAttributes(attributes);
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setScreenBrightness", "getScreenBrightness", "setKeepScreenOn", "enableUserCaptureScreenListener"};
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #1 {Exception -> 0x003c, blocks: (B:12:0x0027, B:14:0x0037), top: B:20:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    private final int b() {
        Resources system;
        int identifier;
        try {
            Object obj = PowerManager.class.getDeclaredField("BRIGHTNESS_ON").get(null);
            if (obj != null) {
                return ((Integer) obj).intValue();
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            try {
                system = Resources.getSystem();
                identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", TypedValues.Custom.S_INT, "android");
                if (identifier != 0) {
                    return system.getInteger(identifier);
                }
                return 255;
            } catch (Exception e2) {
                e2.printStackTrace();
                return 255;
            }
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            system = Resources.getSystem();
            identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", TypedValues.Custom.S_INT, "android");
            if (identifier != 0) {
                return system.getInteger(identifier);
            }
            return 255;
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        Window window = this.a.getWindow();
        if (window == null) {
            iCallback.onFail();
            return;
        }
        if (jSONObject.optBoolean("keepScreenOn")) {
            window.addFlags(128);
        } else {
            window.clearFlags(128);
        }
        iCallback.onSuccess(null);
    }

    private final void b(ICallback iCallback) {
        c().b();
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject.optBoolean(k.g)) {
            FLog.i$default("ScreenModule", "start to listen screen shot", null, 4, null);
            a(str, iCallback);
        } else {
            FLog.i$default("ScreenModule", "stop to listen screen shot", null, 4, null);
            b(iCallback);
        }
    }

    private final void a(String str, ICallback iCallback) {
        String str2 = Build.VERSION.SDK_INT >= 33 ? PermissionConfig.READ_MEDIA_IMAGES : PermissionConfig.READ_EXTERNAL_STORAGE;
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.a, this.c.getAppId());
        appletScopeManager.preRequestAuth(new String[]{str2}, new b(appletScopeManager, str2, iCallback, str));
    }
}
