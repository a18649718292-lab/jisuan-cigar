package com.finogeeks.lib.applet.modules.barcode.u.a.a.f.a;

import android.hardware.Camera;
import com.finogeeks.lib.applet.modules.log.FLog;

/* JADX INFO: compiled from: OpenCameraInterface.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static int a(int i) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            FLog.w("OpenCameraInterface", "No cameras!");
            return -1;
        }
        boolean z = i >= 0;
        if (!z) {
            i = 0;
            while (i < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i++;
            }
        }
        if (i < numberOfCameras) {
            return i;
        }
        return z ? -1 : 0;
    }

    public static Camera b(int i) {
        int iA = a(i);
        if (iA == -1) {
            return null;
        }
        return Camera.open(iA);
    }
}
