package com.finogeeks.lib.applet.f.d;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: Sink.java */
/* JADX INFO: loaded from: classes.dex */
public interface t extends Closeable, Flushable {
    void b(c cVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    v g();
}
