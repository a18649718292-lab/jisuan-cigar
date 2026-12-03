package com.finogeeks.lib.applet.api.device;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.bt;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AccelerometerModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/AccelerometerModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onPause", "()V", "onResume", "onDestroy", "setListener", "startSensor", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler;", "accelerometerHandler$delegate", "Lkotlin/Lazy;", "getAccelerometerHandler", "()Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler;", "accelerometerHandler", "Lkotlin/Lazy;", "accelerometerHandlerDelegate", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AccelerometerModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AccelerometerModule.class), "accelerometerHandler", "getAccelerometerHandler()Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler;"))};
    private final Lazy<AccelerometerHandler> a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.b$a */
    /* JADX INFO: compiled from: AccelerometerModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.b$b */
    /* JADX INFO: compiled from: AccelerometerModule.kt */
    static final class b extends Lambda implements Function0<AccelerometerHandler> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AccelerometerHandler invoke() {
            return new AccelerometerHandler(AccelerometerModule.this.c.getL());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.b$c */
    /* JADX INFO: compiled from: AccelerometerModule.kt */
    public static final class c implements AccelerometerHandler.a {
        c() {
        }

        @Override // com.finogeeks.lib.applet.api.device.AccelerometerHandler.a
        public void a(float f, float f2, float f3) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", Float.valueOf(-f));
            jSONObject.put("y", Float.valueOf(-f2));
            jSONObject.put(bt.aB, Float.valueOf(-f3));
            AccelerometerModule.this.c.sendToServiceJSBridge("onAccelerometerChange", jSONObject.toString(), 0, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccelerometerModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        Lazy<AccelerometerHandler> lazy = LazyKt.lazy(new b());
        this.a = lazy;
        this.b = lazy;
    }

    private final AccelerometerHandler b() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (AccelerometerHandler) lazy.getValue();
    }

    private final void c() {
        b().a(new c());
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("InnerApi", "event: " + event, null, 4, null);
        int iHashCode = event.hashCode();
        if (iHashCode == -1832227987) {
            if (event.equals("stopAccelerometer")) {
                b().d();
                callback.onSuccess(null);
                return;
            }
            return;
        }
        if (iHashCode == -479918196) {
            if (event.equals("enableAccelerometer")) {
                b().a(param.optBoolean(k.g));
            }
        } else if (iHashCode == 137546509 && event.equals("startAccelerometer")) {
            a(param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        if (this.a.isInitialized()) {
            b().d();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onPause() {
        super.onPause();
        if (this.a.isInitialized()) {
            b().b();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onResume() {
        super.onResume();
        if (this.a.isInitialized()) {
            b().c();
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        if (!b().a()) {
            iCallback.onFail();
            return;
        }
        String strOptString = jSONObject.optString(bt.aS);
        if (strOptString == null) {
            strOptString = "normal";
        }
        b().a(strOptString);
        c();
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"startAccelerometer", "stopAccelerometer", "enableAccelerometer"};
    }
}
