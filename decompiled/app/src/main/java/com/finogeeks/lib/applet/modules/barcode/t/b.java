package com.finogeeks.lib.applet.modules.barcode.t;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: CameraConfigurationUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(Camera.Parameters parameters, f.a aVar, boolean z) {
        String strA;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z || aVar == f.a.AUTO) {
            strA = a("focus mode", supportedFocusModes, "auto");
        } else if (aVar == f.a.CONTINUOUS) {
            strA = a("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else if (aVar == f.a.INFINITY) {
            strA = a("focus mode", supportedFocusModes, "infinity");
        } else {
            strA = aVar == f.a.MACRO ? a("focus mode", supportedFocusModes, "macro") : null;
        }
        if (!z && strA == null) {
            strA = a("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strA != null) {
            if (!strA.equals(parameters.getFocusMode())) {
                parameters.setFocusMode(strA);
                return;
            }
            FLog.i("CameraConfiguration", "Focus mode already set to " + strA);
        }
    }

    public static void b(Camera.Parameters parameters, boolean z) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strA = z ? a("flash mode", supportedFlashModes, "torch", DebugKt.DEBUG_PROPERTY_VALUE_ON) : a("flash mode", supportedFlashModes, DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        if (strA != null) {
            if (strA.equals(parameters.getFlashMode())) {
                FLog.i("CameraConfiguration", "Flash mode already set to " + strA);
            } else {
                FLog.i("CameraConfiguration", "Setting flash mode to " + strA);
                parameters.setFlashMode(strA);
            }
        }
    }

    public static void c(Camera.Parameters parameters) {
        a(parameters, 10, 20);
    }

    public static void d(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() <= 0) {
            FLog.i("CameraConfiguration", "Device does not support focus areas");
            return;
        }
        FLog.i("CameraConfiguration", "Old focus areas: " + a((Iterable<Camera.Area>) parameters.getFocusAreas()));
        List<Camera.Area> listA = a(400);
        FLog.i("CameraConfiguration", "Setting focus area to : " + a((Iterable<Camera.Area>) listA));
        parameters.setFocusAreas(listA);
    }

    public static void e(Camera.Parameters parameters) {
        if ("negative".equals(parameters.getColorEffect())) {
            FLog.i("CameraConfiguration", "Negative effect already set");
            return;
        }
        String strA = a("color effect", parameters.getSupportedColorEffects(), "negative");
        if (strA != null) {
            parameters.setColorEffect(strA);
        }
    }

    public static void f(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() <= 0) {
            FLog.i("CameraConfiguration", "Device does not support metering areas");
            return;
        }
        FLog.i("CameraConfiguration", "Old metering areas: " + parameters.getMeteringAreas());
        List<Camera.Area> listA = a(400);
        FLog.i("CameraConfiguration", "Setting metering area to : " + a((Iterable<Camera.Area>) listA));
        parameters.setMeteringAreas(listA);
    }

    public static void g(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported()) {
            FLog.i("CameraConfiguration", "This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            FLog.i("CameraConfiguration", "Video stabilization already enabled");
        } else {
            FLog.i("CameraConfiguration", "Enabling video stabilization...");
            parameters.setVideoStabilization(true);
        }
    }

    public static void b(Camera.Parameters parameters) {
        if ("barcode".equals(parameters.getSceneMode())) {
            FLog.i("CameraConfiguration", "Barcode scene mode already set");
            return;
        }
        String strA = a("scene mode", parameters.getSupportedSceneModes(), "barcode");
        if (strA != null) {
            parameters.setSceneMode(strA);
        }
    }

    public static boolean a(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public static void a(Camera.Parameters parameters, boolean z) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            if (exposureCompensationStep > 0.0f) {
                int iRound = Math.round((z ? 0.0f : 1.5f) / exposureCompensationStep);
                float f = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    FLog.i("CameraConfiguration", "Exposure compensation already set to " + iMax + " / " + f);
                    return;
                }
                FLog.i("CameraConfiguration", "Setting exposure compensation to " + iMax + " / " + f);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        FLog.i("CameraConfiguration", "Camera does not support exposure compensation");
    }

    public static void a(Camera.Parameters parameters, int i, int i2) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        FLog.i("CameraConfiguration", "Supported FPS ranges: " + a((Collection<int[]>) supportedPreviewFpsRange));
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i3 = next[0];
            int i4 = next[1];
            if (i3 >= i * 1000 && i4 <= i2 * 1000) {
                break;
            }
        }
        if (next == null) {
            FLog.i("CameraConfiguration", "No suitable FPS range?");
            return;
        }
        int[] iArr = new int[2];
        parameters.getPreviewFpsRange(iArr);
        if (Arrays.equals(iArr, next)) {
            FLog.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(next));
        } else {
            FLog.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(next));
            parameters.setPreviewFpsRange(next[0], next[1]);
        }
    }

    private static List<Camera.Area> a(int i) {
        int i2 = -i;
        return Collections.singletonList(new Camera.Area(new Rect(i2, i2, i, i), 1));
    }

    static Integer a(Camera.Parameters parameters, double d) {
        List<Integer> zoomRatios = parameters.getZoomRatios();
        FLog.i("CameraConfiguration", "Zoom ratios: " + zoomRatios);
        int maxZoom = parameters.getMaxZoom();
        if (zoomRatios != null && !zoomRatios.isEmpty() && zoomRatios.size() == maxZoom + 1) {
            double d2 = d * 100.0d;
            double d3 = Double.POSITIVE_INFINITY;
            int i = 0;
            for (int i2 = 0; i2 < zoomRatios.size(); i2++) {
                double dAbs = Math.abs(((double) zoomRatios.get(i2).intValue()) - d2);
                if (dAbs < d3) {
                    i = i2;
                    d3 = dAbs;
                }
            }
            FLog.i("CameraConfiguration", "Chose zoom ratio of " + (((double) zoomRatios.get(i).intValue()) / 100.0d));
            return Integer.valueOf(i);
        }
        FLog.w("CameraConfiguration", "Invalid zoom ratios!");
        return null;
    }

    static double a(Camera.Parameters parameters) {
        int zoom = parameters.getZoom();
        List<Integer> zoomRatios = parameters.getZoomRatios();
        int maxZoom = parameters.getMaxZoom();
        if (zoomRatios != null && !zoomRatios.isEmpty() && zoomRatios.size() == maxZoom + 1) {
            return ((double) zoomRatios.get(zoom).intValue()) / 100.0d;
        }
        FLog.w("CameraConfiguration", "Invalid zoom ratios!");
        return 1.0d;
    }

    private static String a(String str, Collection<String> collection, String... strArr) {
        FLog.i("CameraConfiguration", "Requesting " + str + " value from among: " + Arrays.toString(strArr));
        FLog.i("CameraConfiguration", "Supported " + str + " values: " + collection);
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    FLog.i("CameraConfiguration", "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        FLog.i("CameraConfiguration", "No supported values match");
        return null;
    }

    private static String a(Collection<int[]> collection) {
        if (collection == null || collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(Arrays.toString(it.next()));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    private static String a(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }
}
