package com.dothantech.f;

import com.dothantech.common.w;
import java.io.InputStream;

/* JADX INFO: compiled from: SocketReader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final w a = w.a("DzPrinter.SocketReader");
    protected final InputStream b;

    protected abstract void a();

    protected abstract void a(byte b);

    public c(InputStream inputStream) {
        this(inputStream, 8);
    }

    private c(InputStream inputStream, int i) {
        this.b = inputStream;
        d dVar = new d(this);
        dVar.setPriority(8);
        dVar.start();
    }
}
