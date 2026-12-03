package com.finogeeks.lib.applet.camera.encoder.video;

import android.media.MediaFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VideoConfig.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private int a;
    private int b;
    private final int c;
    private final int d;
    private final int e;

    public b(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        if ((i & 1) == 1) {
            this.a = RangesKt.coerceAtLeast(i - 1, 2);
        }
        int i6 = this.b;
        if ((i6 & 1) == 1) {
            this.b = RangesKt.coerceAtLeast(i6 - 1, 2);
        }
    }

    public final MediaFormat a(String mimeType) {
        Intrinsics.checkParameterIsNotNull(mimeType, "mimeType");
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(mimeType, this.a, this.b);
        mediaFormatCreateVideoFormat.setString("mime", mimeType);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("width", this.a);
        mediaFormatCreateVideoFormat.setInteger("height", this.b);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.c);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.d);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.e);
        Intrinsics.checkExpressionValueIsNotNull(mediaFormatCreateVideoFormat, "MediaFormat.createVideoF…            }*/\n        }");
        return mediaFormatCreateVideoFormat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e;
    }

    public int hashCode() {
        return (((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    public String toString() {
        return "VideoConfig(width=" + this.a + ", height=" + this.b + ", bitRate=" + this.c + ", frameRate=" + this.d + ", iFrameInterval=" + this.e + ")";
    }
}
