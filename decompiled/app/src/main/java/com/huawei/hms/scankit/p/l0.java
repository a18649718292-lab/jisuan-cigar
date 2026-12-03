package com.huawei.hms.scankit.p;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class l0 {
    private Camera a;

    public synchronized k0 a() {
        RuntimeException e;
        int maxNumMeteringAreas;
        Rect rect;
        try {
            maxNumMeteringAreas = this.a.getParameters().getMaxNumMeteringAreas();
            try {
                rect = this.a.getParameters().getMeteringAreas().get(0).rect;
            } catch (RuntimeException e2) {
                e = e2;
                Log.w("CameraManager", "CameraMeteringManager::getCameraMeteringData failed: " + e.getMessage());
                rect = null;
            }
        } catch (RuntimeException e3) {
            e = e3;
            maxNumMeteringAreas = 0;
        }
        return new k0(maxNumMeteringAreas, rect);
    }

    public synchronized void a(Camera camera) {
        this.a = camera;
    }

    public synchronized void a(List list) {
        Camera camera = this.a;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new Camera.Area(((k0.a) list.get(i)).a, ((k0.a) list.get(i)).b));
        }
        parameters.setMeteringAreas(arrayList);
        try {
            this.a.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.w("CameraManager", "CameraMeteringManager::setCameraMeteringArea failed: " + e.getMessage());
        }
    }
}
