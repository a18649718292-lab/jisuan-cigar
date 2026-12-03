package com.finogeeks.lib.applet.f.f.e.a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: ZipStandardSplitInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends h {
    private int g;

    public m(File file, boolean z, int i) {
        super(file, z, i);
        this.g = i;
    }

    @Override // com.finogeeks.lib.applet.f.f.e.a.h
    protected File a(int i) throws IOException {
        if (i == this.g) {
            return this.c;
        }
        String canonicalPath = this.c.getCanonicalPath();
        return new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")) + (i >= 9 ? ".z" : ".z0") + (i + 1));
    }
}
