package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3;

/* JADX INFO: loaded from: classes2.dex */
public class Mp3Encoder {
    static {
        System.loadLibrary("finmp3lame");
    }

    public static void a(int i, int i2, int i3, int i4) {
        init(i, i2, i3, i4, 7);
    }

    public static native int encode(short[] sArr, short[] sArr2, int i, byte[] bArr);

    public static native int encodeInterleaved(short[] sArr, int i, byte[] bArr);

    public static native int flush(byte[] bArr);

    public static native void init(int i, int i2, int i3, int i4, int i5);
}
