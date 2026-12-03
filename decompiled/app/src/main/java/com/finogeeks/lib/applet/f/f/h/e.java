package com.finogeeks.lib.applet.f.f.h;

import com.finogeeks.lib.applet.f.f.f.p;
import com.finogeeks.lib.applet.f.f.f.q;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: AddFilesToZipTask.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends com.finogeeks.lib.applet.f.f.h.a<a> {

    /* JADX INFO: compiled from: AddFilesToZipTask.java */
    public static class a extends d {
        private List<File> b;
        private q c;

        public a(List<File> list, q qVar, Charset charset) {
            super(charset);
            this.b = list;
            this.c = qVar;
        }
    }

    public e(p pVar, char[] cArr, com.finogeeks.lib.applet.f.f.d.e eVar, f.b bVar) {
        super(pVar, cArr, eVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public void a(a aVar, com.finogeeks.lib.applet.f.f.g.a aVar2) throws IOException {
        a(aVar.c);
        a(aVar.b, aVar2, aVar.c, aVar.a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.f.h.f
    public long a(a aVar) {
        return a(aVar.b, aVar.c);
    }

    @Override // com.finogeeks.lib.applet.f.f.h.a, com.finogeeks.lib.applet.f.f.h.f
    protected com.finogeeks.lib.applet.f.f.g.a.c a() {
        return super.a();
    }
}
