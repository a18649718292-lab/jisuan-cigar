package com.finogeeks.lib.applet.page.n.camera1;

import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.camera.FinCameraManager;
import com.finogeeks.lib.applet.camera.realistic.IRealisticCamera;
import com.finogeeks.lib.applet.camera.realistic.RealisticCamera1;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.f1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraCommander.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u001b\b\u0002\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/camera1/CameraCommander;", "", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "", "callbackId", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function1;", "Lorg/json/JSONObject;", "", "Lkotlin/ExtensionFunctionType;", "block", "postCallback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "params", "", "updateCamera", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager$delegate", "Lkotlin/Lazy;", "getCameraManager", "()Lcom/finogeeks/lib/applet/camera/FinCameraManager;", "cameraManager", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraCommander {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CameraCommander.class), "cameraManager", "getCameraManager()Lcom/finogeeks/lib/applet/camera/FinCameraManager;"))};
    private final Lazy a;
    private final PageCore b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.a$a */
    /* JADX INFO: compiled from: CameraCommander.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.a$b */
    /* JADX INFO: compiled from: CameraCommander.kt */
    static final class b extends Lambda implements Function0<FinCameraManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinCameraManager invoke() {
            return FinCameraManager.h.a(CameraCommander.this.b.getE0());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.a.a$c */
    /* JADX INFO: compiled from: CameraCommander.kt */
    static final class c implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ String e;

        c(String str, Function1 function1, String str2) {
            this.c = str;
            this.d = function1;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errMsg", this.c);
            Function1 function1 = this.d;
            if (function1 != null) {
            }
            CameraCommander.this.b.b(this.e, jSONObject.toString());
        }
    }

    static {
        new a(null);
    }

    public CameraCommander(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.b = pageCore;
        this.a = LazyKt.lazy(new b());
    }

    private final FinCameraManager a() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (FinCameraManager) lazy.getValue();
    }

    public final boolean a(String str, String str2) throws JSONException {
        String strOptString;
        if (str == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("webviewId");
        if ((!a().c() && !a().c(iOptInt)) || (strOptString = jSONObject.optString("cname")) == null) {
            return false;
        }
        int iHashCode = strOptString.hashCode();
        if (iHashCode != -1777972675) {
            if (iHashCode != 97513456) {
                if (iHashCode != 433546655) {
                    if (iHashCode != 545095438 || !strOptString.equals("frameSize")) {
                        return false;
                    }
                    String strOptString2 = jSONObject.optString("frameSize", "medium");
                    String str3 = (Intrinsics.areEqual(strOptString2, "small") || Intrinsics.areEqual(strOptString2, "medium") || Intrinsics.areEqual(strOptString2, "large")) ? strOptString2 : "medium";
                    JSONObject jSONObjectA = a().a(iOptInt);
                    if (jSONObjectA != null) {
                        jSONObjectA.put("frameSize", str3);
                    }
                    if (a().c(iOptInt)) {
                        return false;
                    }
                    if (str3.length() > 0) {
                        IRealisticCamera<?> iRealisticCameraA = a().a();
                        if (iRealisticCameraA != null) {
                            iRealisticCameraA.a(str3);
                        }
                        a(this, str2, "updateCamera:ok", null, 4, null);
                    }
                } else {
                    if (!strOptString.equals("devicePosition")) {
                        return false;
                    }
                    String str4 = CameraParams.DEVICE_POSITION_FACING_BACK;
                    String strOptString3 = jSONObject.optString("data", CameraParams.DEVICE_POSITION_FACING_BACK);
                    if (Intrinsics.areEqual(strOptString3, CameraParams.DEVICE_POSITION_FACING_FRONT) || Intrinsics.areEqual(strOptString3, CameraParams.DEVICE_POSITION_FACING_BACK)) {
                        str4 = strOptString3;
                    }
                    JSONObject jSONObjectA2 = a().a(iOptInt);
                    if (jSONObjectA2 != null) {
                        jSONObjectA2.put("devicePosition", str4);
                    }
                    if (a().c(iOptInt)) {
                        return false;
                    }
                    RealisticCamera1 realisticCamera1 = (RealisticCamera1) a().b();
                    if (realisticCamera1 != null) {
                        if (str4 != null && str4.hashCode() == 97705513 && str4.equals(CameraParams.DEVICE_POSITION_FACING_FRONT)) {
                            realisticCamera1.a(realisticCamera1.b().b().intValue());
                        } else {
                            realisticCamera1.a(realisticCamera1.b().a().intValue());
                        }
                    }
                    a(this, str2, "updateCamera:ok", null, 4, null);
                }
            } else {
                if (!strOptString.equals("flash")) {
                    return false;
                }
                String strOptString4 = jSONObject.optString("data", "auto");
                String str5 = (Intrinsics.areEqual(strOptString4, DebugKt.DEBUG_PROPERTY_VALUE_ON) || Intrinsics.areEqual(strOptString4, DebugKt.DEBUG_PROPERTY_VALUE_OFF) || Intrinsics.areEqual(strOptString4, "auto") || Intrinsics.areEqual(strOptString4, "torch")) ? strOptString4 : "auto";
                IRealisticCamera<?> iRealisticCameraA2 = a().a();
                Object objA = iRealisticCameraA2 != null ? iRealisticCameraA2.a() : null;
                Integer num = (Integer) (objA instanceof Integer ? objA : null);
                if (num == null) {
                    return false;
                }
                a().b(num.intValue()).setFlash(str5);
                JSONObject jSONObjectA3 = a().a(iOptInt);
                if (jSONObjectA3 != null) {
                    jSONObjectA3.put("flash", str5);
                }
                if (a().c(iOptInt)) {
                    a(this, str2, "updateCamera:fail", null, 4, null);
                } else {
                    IRealisticCamera<?> iRealisticCameraA3 = a().a();
                    if (iRealisticCameraA3 != null) {
                        iRealisticCameraA3.b(str5);
                    }
                    a(this, str2, "updateCamera:ok", null, 4, null);
                }
            }
        } else {
            if (!strOptString.equals("updateTCCamera")) {
                return false;
            }
            boolean zOptBoolean = jSONObject.optBoolean(AppConfig.NAVIGATION_STYLE_HIDE, false);
            a().a(iOptInt, zOptBoolean);
            if (zOptBoolean) {
                IRealisticCamera<?> iRealisticCameraA4 = a().a();
                if (iRealisticCameraA4 != null) {
                    iRealisticCameraA4.pause();
                }
            } else {
                IRealisticCamera<?> iRealisticCameraA5 = a().a();
                if (iRealisticCameraA5 != null) {
                    iRealisticCameraA5.resume();
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(CameraCommander cameraCommander, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        cameraCommander.a(str, str2, function1);
    }

    public final void a(String str, String msg, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        f1.a().post(new c(msg, function1, str));
    }
}
