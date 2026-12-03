package com.finogeeks.lib.applet.modules.barcode.u.a.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.finogeeks.lib.applet.modules.barcode.t.f;

/* JADX INFO: compiled from: AmbientLightManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements SensorEventListener {
    private final com.finogeeks.lib.applet.modules.barcode.t.d a;
    private final f b;
    private Sensor c;
    private final Context d;
    private final Handler e = new Handler();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.u.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AmbientLightManager.java */
    class RunnableC0156a implements Runnable {
        final /* synthetic */ boolean b;

        RunnableC0156a(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a.a(this.b);
        }
    }

    public a(Context context, com.finogeeks.lib.applet.modules.barcode.t.d dVar, f fVar) {
        this.d = context;
        this.a = dVar;
        this.b = fVar;
    }

    public void b() {
        if (this.c != null) {
            ((SensorManager) this.d.getSystemService("sensor")).unregisterListener(this);
            this.c = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        if (this.a != null) {
            if (f <= 45.0f) {
                a(true);
            } else if (f >= 450.0f) {
                a(false);
            }
        }
    }

    public void a() {
        if (this.b.d()) {
            SensorManager sensorManager = (SensorManager) this.d.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    private void a(boolean z) {
        this.e.post(new RunnableC0156a(z));
    }
}
