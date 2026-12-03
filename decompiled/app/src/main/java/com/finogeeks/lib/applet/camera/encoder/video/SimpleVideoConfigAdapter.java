package com.finogeeks.lib.applet.camera.encoder.video;

import android.media.MediaCodecInfo;
import android.util.Range;
import com.finogeeks.lib.applet.camera.c;
import com.finogeeks.lib.applet.utils.z0;
import com.huawei.hms.framework.common.ExceptionCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SimpleVideoConfigAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/camera/encoder/video/SimpleVideoConfigAdapter;", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoEncoder$OnConfigListener;", "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "surfaceProvider", "", "level", "<init>", "(Lcom/finogeeks/lib/applet/camera/SurfaceProvider;I)V", "width", "height", "calculateBitRate", "(II)I", "Landroid/media/MediaCodecInfo$VideoCapabilities;", "cap", "Lcom/finogeeks/lib/applet/camera/encoder/video/VideoConfig;", "onConfig", "(Landroid/media/MediaCodecInfo$VideoCapabilities;)Lcom/finogeeks/lib/applet/camera/encoder/video/VideoConfig;", "I", "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SimpleVideoConfigAdapter implements VideoEncoder.b {
    private final c a;
    private final int b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.e.a$a */
    /* JADX INFO: compiled from: SimpleVideoConfigAdapter.kt */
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

    public SimpleVideoConfigAdapter(c surfaceProvider, int i) {
        Intrinsics.checkParameterIsNotNull(surfaceProvider, "surfaceProvider");
        this.a = surfaceProvider;
        this.b = i;
    }

    @Override // com.finogeeks.lib.applet.camera.encoder.video.VideoEncoder.b
    public b a(MediaCodecInfo.VideoCapabilities cap) {
        int i;
        Intrinsics.checkParameterIsNotNull(cap, "cap");
        z0 outputSize = this.a.getOutputSize();
        int iIntValue = outputSize.c().intValue();
        int iIntValue2 = outputSize.b().intValue();
        if (iIntValue % 2 == 1) {
            iIntValue++;
        }
        Object objClamp = cap.getSupportedWidths().clamp(Integer.valueOf(iIntValue));
        Intrinsics.checkExpressionValueIsNotNull(objClamp, "cap.supportedWidths.clamp(width)");
        int iIntValue3 = ((Number) objClamp).intValue();
        Range<Integer> supportedHeight = cap.getSupportedHeights();
        int i2 = 0;
        int iIntValue4 = iIntValue2;
        int i3 = 1;
        while (true) {
            if (cap.isSizeSupported(iIntValue3, iIntValue4)) {
                i = iIntValue4;
                break;
            }
            if (i2 > 100) {
                i = iIntValue2;
                break;
            }
            if (iIntValue4 % 2 == 1) {
                iIntValue4++;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(supportedHeight, "supportedHeight");
                Object upper = supportedHeight.getUpper();
                Intrinsics.checkExpressionValueIsNotNull(upper, "supportedHeight.upper");
                if (Intrinsics.compare(iIntValue4, ((Number) upper).intValue()) > 0) {
                    Object upper2 = supportedHeight.getUpper();
                    Intrinsics.checkExpressionValueIsNotNull(upper2, "supportedHeight.upper");
                    iIntValue4 = ((Number) upper2).intValue();
                    i3 = -1;
                } else {
                    Object lower = supportedHeight.getLower();
                    Intrinsics.checkExpressionValueIsNotNull(lower, "supportedHeight.lower");
                    if (Intrinsics.compare(iIntValue4, ((Number) lower).intValue()) < 0) {
                        Object lower2 = supportedHeight.getLower();
                        Intrinsics.checkExpressionValueIsNotNull(lower2, "supportedHeight.lower");
                        iIntValue4 = ((Number) lower2).intValue();
                        i3 = 1;
                    }
                }
                iIntValue4 += i3 * 2;
            }
            i2++;
        }
        Integer bitrate = (Integer) cap.getBitrateRange().clamp(Integer.valueOf(a(iIntValue3, i)));
        Range<Integer> supportedFrameRates = cap.getSupportedFrameRates();
        int i4 = this.b;
        Integer frameRate = (Integer) supportedFrameRates.clamp(Integer.valueOf((i4 == -1 || i4 != 1) ? 24 : 30));
        Intrinsics.checkExpressionValueIsNotNull(bitrate, "bitrate");
        int iIntValue5 = bitrate.intValue();
        Intrinsics.checkExpressionValueIsNotNull(frameRate, "frameRate");
        return new b(iIntValue3, i, iIntValue5, frameRate.intValue(), 1);
    }

    public /* synthetic */ SimpleVideoConfigAdapter(c cVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i2 & 2) != 0 ? 0 : i);
    }

    private final int a(int i, int i2) {
        int iMin = Math.min(i, i2);
        if (iMin == 240) {
            return 384000;
        }
        if (iMin == 360) {
            return DurationKt.NANOS_IN_MILLIS;
        }
        if (iMin == 480) {
            return 2000000;
        }
        if (iMin != 720) {
            return iMin != 1080 ? (int) (((double) i) * 4.8d * ((double) i2)) : ExceptionCode.CRASH_EXCEPTION;
        }
        return 4000000;
    }
}
