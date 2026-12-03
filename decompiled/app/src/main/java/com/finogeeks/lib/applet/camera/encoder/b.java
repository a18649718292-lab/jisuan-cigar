package com.finogeeks.lib.applet.camera.encoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaMuxerProxy.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final MediaMuxer a;
    private int b;
    private boolean c;
    private boolean d;
    private boolean e;
    private final File f;

    public b(File output) {
        Intrinsics.checkParameterIsNotNull(output, "output");
        this.f = output;
        this.a = new MediaMuxer(output.getAbsolutePath(), 0);
    }

    public final File a() {
        return this.f;
    }

    public final int b(MediaFormat format) {
        Intrinsics.checkParameterIsNotNull(format, "format");
        this.c = true;
        return c(format);
    }

    public final void c() {
        if (this.d && this.c) {
            this.a.start();
            this.e = true;
        }
    }

    public final void d() {
        this.a.stop();
        this.e = false;
    }

    public final int a(MediaFormat format) {
        Intrinsics.checkParameterIsNotNull(format, "format");
        this.d = true;
        return c(format);
    }

    public final void b() {
        this.a.release();
    }

    public final void a(int i, ByteBuffer buffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        Intrinsics.checkParameterIsNotNull(bufferInfo, "bufferInfo");
        if (this.e) {
            this.a.writeSampleData(i, buffer, bufferInfo);
        }
    }

    private final int c(MediaFormat mediaFormat) {
        this.b++;
        return this.a.addTrack(mediaFormat);
    }
}
