package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g;

import android.content.Context;
import android.hardware.Camera;
import android.view.WindowManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: CameraParamUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b b;
    private C0066b a = new C0066b();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraParamUtil.java */
    private class C0066b implements Comparator<Camera.Size> {
        private C0066b(b bVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            int i = size.width;
            int i2 = size2.width;
            if (i == i2) {
                return 0;
            }
            return i > i2 ? 1 : -1;
        }
    }

    private b() {
    }

    public static b a() {
        b bVar = b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        b = bVar2;
        return bVar2;
    }

    public Camera.Size b(List<Camera.Size> list, int i, float f) {
        Collections.sort(list, this.a);
        int i2 = 0;
        for (Camera.Size size : list) {
            if (size.width > i && a(size, f)) {
                break;
            }
            i2++;
        }
        return i2 == list.size() ? a(list, f) : list.get(i2);
    }

    public Camera.Size a(List<Camera.Size> list, int i, float f) {
        Collections.sort(list, this.a);
        int i2 = 0;
        for (Camera.Size size : list) {
            if (size.width > i && a(size, f)) {
                break;
            }
            i2++;
        }
        if (i2 == list.size()) {
            return a(list, f);
        }
        return list.get(i2);
    }

    private Camera.Size a(List<Camera.Size> list, float f) {
        float fAbs = 100.0f;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Camera.Size size = list.get(i2);
            float f2 = f - ((size.width * 1.0f) / size.height);
            if (Math.abs(f2) < fAbs) {
                fAbs = Math.abs(f2);
                i = i2;
            }
        }
        return list.get(i);
    }

    private boolean a(Camera.Size size, float f) {
        return ((double) Math.abs(((((float) size.width) * 1.0f) / ((float) size.height)) - f)) <= 0.08d;
    }

    public boolean a(List<String> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean a(List<Integer> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == list.get(i2).intValue()) {
                return true;
            }
        }
        return false;
    }

    public int a(Context context, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
        } catch (Exception e) {
            e.printStackTrace();
            FLog.w("CameraParamUtil", "getCameraDisplayOrientation getCameraInfo error", e);
        }
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        int i2 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i2) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i2) + 360) % 360;
    }
}
