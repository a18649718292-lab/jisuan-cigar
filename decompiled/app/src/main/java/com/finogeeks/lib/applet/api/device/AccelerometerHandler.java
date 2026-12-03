package com.finogeeks.lib.applet.api.device;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AccelerometerHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u000223B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010\u001bJ\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0015R\"\u0010\"\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler;", "Landroid/hardware/SensorEventListener;", "Landroid/app/Activity;", "mActivity", "<init>", "(Landroid/app/Activity;)V", "Landroid/hardware/SensorEvent;", "event", "", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "", "isSensorAvailable", "()Z", "pause", "()V", "registerListener", "resume", "", "type", "setGapByType", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler$AccelerometerSensorEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler$AccelerometerSensorEventListener;)V", "startAccelerometer", "stopAccelerometer", "enableAccelerometer", "Z", "getEnableAccelerometer", "setEnableAccelerometer", "(Z)V", "isPause", "setPause", "Lcom/finogeeks/lib/applet/api/device/AccelerometerHandler$AccelerometerSensorEventListener;", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "Landroid/hardware/SensorManager;", "mSensorManager", "Landroid/hardware/SensorManager;", "sensorDelay", "I", "AccelerometerSensorEventListener", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AccelerometerHandler implements SensorEventListener {
    private SensorManager a;
    private int b;
    private a c;
    private boolean d;
    private boolean e;
    private final Activity f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.a$a */
    /* JADX INFO: compiled from: AccelerometerHandler.kt */
    public interface a {
        void a(float f, float f2, float f3);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.k.a$b */
    /* JADX INFO: compiled from: AccelerometerHandler.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public AccelerometerHandler(Activity mActivity) {
        Intrinsics.checkParameterIsNotNull(mActivity, "mActivity");
        this.f = mActivity;
        this.b = 3;
        Object systemService = mActivity.getSystemService("sensor");
        this.a = (SensorManager) (systemService instanceof SensorManager ? systemService : null);
    }

    private final void b(String str) {
        int i;
        int iHashCode = str.hashCode();
        if (iHashCode != -1039745817) {
            if (iHashCode != 3732) {
                if (iHashCode == 3165170 && str.equals("game")) {
                    i = 1;
                }
            } else if (str.equals("ui")) {
                i = 2;
            }
            this.b = i;
        }
        str.equals("normal");
        i = 3;
        this.b = i;
    }

    private final void e() {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        SensorManager sensorManager2 = this.a;
        if (sensorManager2 != null) {
            sensorManager2.registerListener(this, sensorManager2 != null ? sensorManager2.getDefaultSensor(1) : null, this.b);
        }
        this.e = false;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final void c() {
        if (this.e) {
            e();
        }
    }

    public final void d() {
        b();
        this.c = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        Intrinsics.checkParameterIsNotNull(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Float orNull;
        Float orNull2;
        Float orNull3;
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.d) {
            float[] fArr = event.values;
            float fFloatValue = 0.0f;
            float fFloatValue2 = (fArr == null || (orNull3 = ArraysKt.getOrNull(fArr, 0)) == null) ? 0.0f : orNull3.floatValue();
            float fFloatValue3 = (fArr == null || (orNull2 = ArraysKt.getOrNull(fArr, 1)) == null) ? 0.0f : orNull2.floatValue();
            if (fArr != null && (orNull = ArraysKt.getOrNull(fArr, 2)) != null) {
                fFloatValue = orNull.floatValue();
            }
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(fFloatValue2 / 10.0f, fFloatValue3 / 10.0f, fFloatValue / 10.0f);
            }
        }
    }

    public final boolean a() {
        SensorManager sensorManager = this.a;
        return (sensorManager != null ? sensorManager.getDefaultSensor(1) : null) != null;
    }

    public final void a(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        b(type);
        e();
    }

    public final void a(a listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.c = listener;
    }

    public final void b() {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.e = true;
    }
}
