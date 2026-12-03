package com.finogeeks.lib.applet.camera.h;

import android.hardware.Camera;
import android.view.Display;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera1Orientation.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int a(Display display, int i) {
        Intrinsics.checkParameterIsNotNull(display, "display");
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int rotation = display.getRotation();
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
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i2) % 360)) % 360 : ((cameraInfo.orientation - i2) + 360) % 360;
    }
}
