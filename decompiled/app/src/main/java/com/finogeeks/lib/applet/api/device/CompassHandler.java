package com.finogeeks.lib.applet.api.device;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CompassHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u000256B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0019J\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u0019R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u000e\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010-R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010#¨\u00067"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/CompassHandler;", "Landroid/hardware/SensorEventListener;", "Landroid/app/Activity;", q2.b, "<init>", "(Landroid/app/Activity;)V", "Landroid/hardware/SensorEvent;", "event", "", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "", "value", "convert", "(D)D", "", "isSensorAvailable", "()Z", "pause", "()V", "resume", "Lcom/finogeeks/lib/applet/api/device/CompassHandler$CompassSensorEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/finogeeks/lib/applet/api/device/CompassHandler$CompassSensorEventListener;)V", "startCompass", "stopCompass", "", "accelerometerValues", "[F", "", "Ljava/lang/String;", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "enableCompass", "Z", "getEnableCompass", "setEnableCompass", "(Z)V", "isPause", "setPause", "Lcom/finogeeks/lib/applet/api/device/CompassHandler$CompassSensorEventListener;", "Landroid/hardware/SensorManager;", "mSensorManager", "Landroid/hardware/SensorManager;", "magneticValues", "Companion", "CompassSensorEventListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CompassHandler implements SensorEventListener {
    private SensorManager a;
    private float[] b;
    private float[] c;
    private b d;
    private String e;
    private boolean f;
    private boolean g;
    private final Activity h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.d$a */
    /* JADX INFO: compiled from: CompassHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.d$b */
    /* JADX INFO: compiled from: CompassHandler.kt */
    public interface b {
        void a(double d, String str);
    }

    static {
        new a(null);
    }

    public CompassHandler(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.h = activity;
        this.b = new float[3];
        this.c = new float[3];
        this.e = "";
        Object systemService = activity.getSystemService("sensor");
        this.a = (SensorManager) (systemService instanceof SensorManager ? systemService : null);
    }

    private final double a(double d) {
        return d >= ((double) 0) ? d : d + 6.283185307179586d;
    }

    public final void a(boolean z) {
        this.f = z;
    }

    public final void b() {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.g = true;
    }

    public final void c() {
        if (this.g) {
            d();
        }
    }

    public final void d() {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        SensorManager sensorManager2 = this.a;
        if (sensorManager2 != null) {
            sensorManager2.registerListener(this, sensorManager2 != null ? sensorManager2.getDefaultSensor(1) : null, 3);
        }
        SensorManager sensorManager3 = this.a;
        if (sensorManager3 != null) {
            sensorManager3.registerListener(this, sensorManager3 != null ? sensorManager3.getDefaultSensor(2) : null, 3);
        }
        this.g = false;
    }

    public final void e() {
        b();
        this.d = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        Intrinsics.checkParameterIsNotNull(sensor, "sensor");
        if (accuracy == -1) {
            this.e = "no-contact";
            return;
        }
        if (accuracy == 0) {
            this.e = "unreliable";
            return;
        }
        if (accuracy == 1) {
            this.e = "low";
            return;
        }
        if (accuracy == 2) {
            this.e = "medium";
        } else if (accuracy != 3) {
            this.e = "unknow";
        } else {
            this.e = "high";
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.f) {
            Sensor sensor = event.sensor;
            Intrinsics.checkExpressionValueIsNotNull(sensor, "event.sensor");
            if (sensor.getType() == 1) {
                this.b = (float[]) event.values.clone();
            } else {
                Sensor sensor2 = event.sensor;
                Intrinsics.checkExpressionValueIsNotNull(sensor2, "event.sensor");
                if (sensor2.getType() == 2) {
                    this.c = (float[]) event.values.clone();
                }
            }
            float[] fArr = new float[9];
            float[] fArr2 = new float[3];
            SensorManager.getRotationMatrix(fArr, null, this.b, this.c);
            SensorManager.getOrientation(fArr, fArr2);
            double degrees = Math.toDegrees(a(fArr2[0]));
            b bVar = this.d;
            if (bVar != null) {
                bVar.a(degrees, this.e);
            }
        }
    }

    public final boolean a() {
        SensorManager sensorManager = this.a;
        if ((sensorManager != null ? sensorManager.getDefaultSensor(1) : null) != null) {
            SensorManager sensorManager2 = this.a;
            if ((sensorManager2 != null ? sensorManager2.getDefaultSensor(2) : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final void a(b listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.d = listener;
    }
}
