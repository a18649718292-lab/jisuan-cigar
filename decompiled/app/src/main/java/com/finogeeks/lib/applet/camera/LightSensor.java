package com.finogeeks.lib.applet.camera;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.f;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LightSensor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u000e\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tR\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/camera/LightSensor;", "", f.X, "Landroid/content/Context;", "threshold", "", "(Landroid/content/Context;I)V", "callbackRef", "Ljava/lang/ref/WeakReference;", "Lcom/finogeeks/lib/applet/camera/LightSensor$Callback;", "lightSensor", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "sensorEventListener", "com/finogeeks/lib/applet/camera/LightSensor$sensorEventListener$1", "Lcom/finogeeks/lib/applet/camera/LightSensor$sensorEventListener$1;", "sensorMan", "Landroid/hardware/SensorManager;", "getThreshold", "()I", "observe", "", "callback", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LightSensor {
    private final SensorManager a;
    private final b b;
    private final Sensor c;
    private WeakReference<a> d;
    private final int e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.b$a */
    /* JADX INFO: compiled from: LightSensor.kt */
    public interface a {
        void a(boolean z, float f);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.b$b */
    /* JADX INFO: compiled from: LightSensor.kt */
    public static final class b implements SensorEventListener {
        b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent != null) {
                float f = sensorEvent.values[0];
                WeakReference weakReference = LightSensor.this.d;
                if (weakReference != null) {
                    a aVar = (a) weakReference.get();
                    if (aVar != null) {
                        aVar.a(f <= ((float) LightSensor.this.getE()), f);
                    }
                    if (weakReference != null) {
                        weakReference.clear();
                    }
                }
                LightSensor.this.a.unregisterListener(this);
            }
        }
    }

    public LightSensor(Context context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.e = i;
        Object systemService = context.getSystemService("sensor");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.hardware.SensorManager");
        }
        SensorManager sensorManager = (SensorManager) systemService;
        this.a = sensorManager;
        this.b = new b();
        this.c = sensorManager.getDefaultSensor(5);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getE() {
        return this.e;
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.d = new WeakReference<>(callback);
        this.a.registerListener(this.b, this.c, 10000);
    }
}
