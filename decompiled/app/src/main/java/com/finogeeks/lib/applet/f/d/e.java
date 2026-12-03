package com.finogeeks.lib.applet.f.d;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: BufferedSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface e extends u, ReadableByteChannel {
    long a(byte b);

    long a(t tVar);

    String a(Charset charset);

    void a(c cVar, long j);

    boolean a(long j, f fVar);

    f d(long j);

    boolean e(long j);

    c f();

    byte[] f(long j);

    String g(long j);

    void h(long j);

    String j();

    byte[] k();

    int l();

    boolean m();

    short n();

    long o();

    InputStream p();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);
}
