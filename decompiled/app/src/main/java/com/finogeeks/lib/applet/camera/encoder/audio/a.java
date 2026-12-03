package com.finogeeks.lib.applet.camera.encoder.audio;

import android.media.AudioRecord;

/* JADX INFO: compiled from: AudioCapture.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private AudioRecord a;
    private int b = -1;
    private final int c;
    private final int d;

    public a(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public final byte[] a() {
        int i = this.b;
        byte[] bArr = new byte[i];
        AudioRecord audioRecord = this.a;
        if (audioRecord != null) {
            audioRecord.read(bArr, 0, i);
        }
        return bArr;
    }

    public final void b() {
        int minBufferSize = AudioRecord.getMinBufferSize(this.d, 16, 2);
        this.b = minBufferSize;
        if (minBufferSize == -2) {
            throw new IllegalArgumentException("Illegal args lead to bad bufferSize");
        }
        AudioRecord audioRecord = new AudioRecord(this.c, this.d, 16, 2, minBufferSize);
        this.a = audioRecord;
        audioRecord.startRecording();
    }

    public final void c() {
        AudioRecord audioRecord = this.a;
        if (audioRecord != null) {
            audioRecord.stop();
        }
        AudioRecord audioRecord2 = this.a;
        if (audioRecord2 != null) {
            audioRecord2.release();
        }
        this.a = null;
        this.b = -1;
    }
}
