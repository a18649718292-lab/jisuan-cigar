package com.finogeeks.lib.applet.camera.encoder.audio;

import android.media.MediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioConfig.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public b(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "AudioConfig(audioSource=" + this.a + ", sampleRate=" + this.b + ", channelCount=" + this.c + ", bitRate=" + this.d + ")";
    }

    public final MediaFormat a(String mimeType) {
        Intrinsics.checkParameterIsNotNull(mimeType, "mimeType");
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(mimeType, this.b, this.c);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.d);
        Intrinsics.checkExpressionValueIsNotNull(mediaFormatCreateAudioFormat, "MediaFormat.createAudioF…_RATE, bitRate)\n        }");
        return mediaFormatCreateAudioFormat;
    }
}
