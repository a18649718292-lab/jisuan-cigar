package com.finogeeks.lib.applet.api.device;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.k;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CompassModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/CompassModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onPause", "()V", "onResume", "onDestroy", "setListener", "startSensor", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/api/device/CompassHandler;", "compassHandler$delegate", "Lkotlin/Lazy;", "getCompassHandler", "()Lcom/finogeeks/lib/applet/api/device/CompassHandler;", "compassHandler", "Lkotlin/Lazy;", "compassHandlerDelegate", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CompassModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CompassModule.class), "compassHandler", "getCompassHandler()Lcom/finogeeks/lib/applet/api/device/CompassHandler;"))};
    private final Lazy<CompassHandler> a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.e$a */
    /* JADX INFO: compiled from: CompassModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.e$b */
    /* JADX INFO: compiled from: CompassModule.kt */
    static final class b extends Lambda implements Function0<CompassHandler> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CompassHandler invoke() {
            return new CompassHandler(CompassModule.this.c.getL());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.e$c */
    /* JADX INFO: compiled from: CompassModule.kt */
    public static final class c implements CompassHandler.b {
        c() {
        }

        @Override // com.finogeeks.lib.applet.api.device.CompassHandler.b
        public void a(double d, String accuracy) throws JSONException {
            Intrinsics.checkParameterIsNotNull(accuracy, "accuracy");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("direction", d);
            jSONObject.put("accuracy", accuracy);
            HostBase.sendToServiceJSBridge$default(CompassModule.this.c, "onCompassChange", jSONObject.toString(), 0, null, 8, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompassModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        Lazy<CompassHandler> lazy = LazyKt.lazy(new b());
        this.a = lazy;
        this.b = lazy;
    }

    private final CompassHandler b() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (CompassHandler) lazy.getValue();
    }

    private final void c() {
        b().a(new c());
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"startCompass", "stopCompass", "enableCompass"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("InnerApi", "event: " + event, null, 4, null);
        int iHashCode = event.hashCode();
        if (iHashCode == -334289232) {
            if (event.equals("stopCompass")) {
                b().e();
                callback.onSuccess(null);
                return;
            }
            return;
        }
        if (iHashCode == 816037456) {
            if (event.equals("startCompass")) {
                a(callback);
            }
        } else if (iHashCode == 2069956111 && event.equals("enableCompass")) {
            b().a(param.optBoolean(k.g));
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        if (this.a.isInitialized()) {
            b().e();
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

    private final void a(ICallback iCallback) {
        if (!b().a()) {
            iCallback.onFail();
            return;
        }
        b().d();
        c();
        iCallback.onSuccess(null);
    }
}
