package com.finogeeks.lib.applet.api.device;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.n, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VibrateModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/VibrateModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Landroid/app/Activity;", "mActivity", "<init>", "(Landroid/app/Activity;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "vibrateLong", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "vibrateShort", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "Landroid/os/Vibrator;", "vibrator$delegate", "Lkotlin/Lazy;", "getVibrator", "()Landroid/os/Vibrator;", "vibrator", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VibrateModule extends BaseApi {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VibrateModule.class), "vibrator", "getVibrator()Landroid/os/Vibrator;"))};
    private final Lazy a;
    private final Activity b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.n$a */
    /* JADX INFO: compiled from: VibrateModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.n$b */
    /* JADX INFO: compiled from: VibrateModule.kt */
    static final class b extends Lambda implements Function0<Vibrator> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Vibrator invoke() {
            try {
                Object systemService = VibrateModule.this.getB().getSystemService("vibrator");
                if (!(systemService instanceof Vibrator)) {
                    systemService = null;
                }
                return (Vibrator) systemService;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VibrateModule(Activity mActivity) {
        super(mActivity);
        Intrinsics.checkParameterIsNotNull(mActivity, "mActivity");
        this.b = mActivity;
        this.a = LazyKt.lazy(new b());
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (!PermissionKt.isPermissionGranted(context, "android.permission.VIBRATE")) {
            CallbackHandlerKt.unauthorized(iCallback, "vibrateLong", new String[]{"android.permission.VIBRATE"});
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibratorC = c();
            if (vibratorC != null) {
                vibratorC.vibrate(VibrationEffect.createOneShot(400L, -1));
            }
        } else {
            Vibrator vibratorC2 = c();
            if (vibratorC2 != null) {
                vibratorC2.vibrate(400L);
            }
        }
        iCallback.onSuccess(null);
    }

    private final Vibrator c() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (Vibrator) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"vibrateShort", "vibrateLong"};
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Activity getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1360764789) {
            if (event.equals("vibrateLong")) {
                a(param, callback);
            }
        } else if (iHashCode == 772222029 && event.equals("vibrateShort")) {
            b(param, callback);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    private final void b(JSONObject jSONObject, ICallback iCallback) {
        int i;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (!PermissionKt.isPermissionGranted(context, "android.permission.VIBRATE")) {
            CallbackHandlerKt.unauthorized(iCallback, "vibrateShort", new String[]{"android.permission.VIBRATE"});
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strOptString = jSONObject.optString("type");
            FLog.d$default("InnerApi", "vibrateShort " + strOptString, null, 4, null);
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != -1078030475) {
                    if (iHashCode != 99152071) {
                        if (iHashCode == 102970646 && strOptString.equals("light")) {
                            i = 85;
                        } else {
                            i = -1;
                        }
                    } else if (strOptString.equals("heavy")) {
                        i = 255;
                    } else {
                        i = -1;
                    }
                } else if (strOptString.equals("medium")) {
                    i = 170;
                } else {
                    i = -1;
                }
            } else {
                i = -1;
            }
            Vibrator vibratorC = c();
            if (vibratorC != null) {
                vibratorC.vibrate(VibrationEffect.createOneShot(150L, i));
            }
        } else {
            Vibrator vibratorC2 = c();
            if (vibratorC2 != null) {
                vibratorC2.vibrate(150L);
            }
        }
        iCallback.onSuccess(null);
    }
}
