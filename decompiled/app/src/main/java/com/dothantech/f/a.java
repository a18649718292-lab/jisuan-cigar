package com.dothantech.f;

import com.dothantech.data.f;
import com.dothantech.data.j;
import java.io.InputStream;

/* JADX INFO: compiled from: SocketPackageReader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c {
    private j c;

    protected abstract void a(f fVar);

    public a(InputStream inputStream) {
        super(inputStream);
        this.c = new b(this);
    }

    public final void a(j.a aVar) {
        this.c.a(aVar);
    }

    @Override // com.dothantech.f.c
    protected final void a(byte b) {
        this.c.a(b);
    }
}
