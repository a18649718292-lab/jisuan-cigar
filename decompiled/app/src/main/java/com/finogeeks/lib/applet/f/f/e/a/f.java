package com.finogeeks.lib.applet.f.f.e.a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: NumberedSplitInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends h {
    public f(File file, boolean z, int i) {
        super(file, z, i);
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.h
    protected File a(int i) throws IOException {
        String canonicalPath = this.c.getCanonicalPath();
        return new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")) + com.finogeeks.lib.applet.f.f.i.c.b(i));
    }
}
