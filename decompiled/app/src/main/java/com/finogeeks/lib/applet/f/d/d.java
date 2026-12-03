package com.finogeeks.lib.applet.f.d;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: BufferedSink.java */
/* JADX INFO: loaded from: classes.dex */
public interface d extends t, WritableByteChannel {
    long a(u uVar);

    d a(f fVar);

    d b(int i);

    d b(long j);

    d b(String str);

    d c(long j);

    c f();

    @Override // com.finogeeks.lib.applet.f.d.t, java.io.Flushable
    void flush();

    d h();

    d i();

    d write(byte[] bArr);

    d write(byte[] bArr, int i, int i2);

    d writeByte(int i);

    d writeInt(int i);

    d writeShort(int i);
}
