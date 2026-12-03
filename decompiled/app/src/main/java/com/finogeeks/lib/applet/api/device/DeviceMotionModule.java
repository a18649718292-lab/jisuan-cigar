package com.finogeeks.lib.applet.api.device;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DeviceMotionModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u00011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ'\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J'\u0010 \u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0012J'\u0010!\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/DeviceMotionModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Landroid/hardware/SensorEventListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Landroid/hardware/SensorEvent;", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "onResume", "()V", "onPause", "enableDeviceMotionListener", "startDeviceMotionListening", "stopDeviceMotionListening", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "isListening", "Z", "isStartedDeviceMotionListener", "", "rotationAngles", "[F", "rotationMatrix", "samplingPeriodUs", "I", "Landroid/hardware/Sensor;", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/SensorManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DeviceMotionModule extends BaseApi implements SensorEventListener {
    private SensorManager a;
    private Sensor b;
    private boolean c;
    private boolean d;
    private int e;
    private final float[] f;
    private final float[] g;
    private final Host h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.f$a */
    /* JADX INFO: compiled from: DeviceMotionModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceMotionModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = host;
        this.e = 3;
        this.f = new float[9];
        this.g = new float[3];
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        this.d = jSONObject.optBoolean(k.g);
        iCallback.onSuccess(CallbackHandlerKt.apiOk(str));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    private final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        int i;
        if (this.c) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "has enable, should stop pre operation"));
            return;
        }
        if (this.a == null) {
            Object systemService = getContext().getSystemService("sensor");
            if (!(systemService instanceof SensorManager)) {
                systemService = null;
            }
            this.a = (SensorManager) systemService;
        }
        if (this.b == null) {
            SensorManager sensorManager = this.a;
            this.b = sensorManager != null ? sensorManager.getDefaultSensor(11) : null;
        }
        String strOptString = jSONObject.optString(bt.aS);
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3732) {
                if (iHashCode == 3165170 && strOptString.equals("game")) {
                    i = 1;
                } else {
                    i = 3;
                }
            } else if (strOptString.equals("ui")) {
                i = 2;
            } else {
                i = 3;
            }
        } else {
            i = 3;
        }
        this.e = i;
        SensorManager sensorManager2 = this.a;
        if (sensorManager2 != null) {
            sensorManager2.registerListener(this, this.b, i);
        }
        this.c = true;
        iCallback.onSuccess(CallbackHandlerKt.apiOk(str));
    }

    private final void c(String str, JSONObject jSONObject, ICallback iCallback) {
        if (!this.c) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "fail to disable, not enable?"));
            return;
        }
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.c = false;
        iCallback.onSuccess(CallbackHandlerKt.apiOk(str));
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -680743539) {
            if (event.equals("stopDeviceMotionListening")) {
                c(event, param, callback);
            }
        } else if (iHashCode == 1074364111) {
            if (event.equals("enableDeviceMotion")) {
                a(event, param, callback);
            }
        } else if (iHashCode == 1959488813 && event.equals("startDeviceMotionListening")) {
            b(event, param, callback);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onPause() {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        super.onPause();
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onResume() {
        SensorManager sensorManager;
        super.onResume();
        if (!this.c || (sensorManager = this.a) == null) {
            return;
        }
        sensorManager.registerListener(this, this.b, this.e);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.d) {
            SensorManager.getRotationMatrixFromVector(this.f, event.values);
            SensorManager.getOrientation(this.f, this.g);
            double degrees = Math.toDegrees(this.g[0]);
            double degrees2 = Math.toDegrees(this.g[1]);
            double degrees3 = Math.toDegrees(this.g[2]);
            if (degrees < 0) {
                degrees += (double) 360;
            }
            double d = 180;
            if (degrees2 >= d) {
                degrees2 -= (double) 360;
            } else if (degrees2 < -180) {
                degrees2 += (double) 360;
            }
            if (degrees3 >= d) {
                degrees3 -= (double) 360;
            } else if (degrees3 < -180) {
                degrees3 += (double) 360;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("alpha", degrees);
            jSONObject.put("beta", degrees2);
            jSONObject.put("gamma", degrees3 * ((double) (-1)));
            String string = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply {\n   …mma)\n        }.toString()");
            HostBase.sendToServiceJSBridge$default(this.h, "onDeviceMotionChange", string, 0, null, 8, null);
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"enableDeviceMotion", "startDeviceMotionListening", "stopDeviceMotionListening"};
    }
}
