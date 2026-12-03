package com.finogeeks.lib.applet.f.f.d;

import com.finogeeks.lib.applet.f.f.f.j;
import com.finogeeks.lib.applet.f.f.f.p;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HeaderUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static j a(p pVar, String str) throws com.finogeeks.lib.applet.f.f.c.a {
        j jVarB = b(pVar, str);
        if (jVarB != null) {
            return jVarB;
        }
        String strReplaceAll = str.replaceAll("\\\\", "/");
        j jVarB2 = b(pVar, strReplaceAll);
        return jVarB2 == null ? b(pVar, strReplaceAll.replaceAll("/", "\\\\")) : jVarB2;
    }

    private static j b(p pVar, String str) throws com.finogeeks.lib.applet.f.f.c.a {
        if (pVar == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("zip model is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (!com.finogeeks.lib.applet.f.f.i.g.a(str)) {
            throw new com.finogeeks.lib.applet.f.f.c.a("file name is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.e() == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("central directory is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.e().a() == null) {
            throw new com.finogeeks.lib.applet.f.f.c.a("file Headers are null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.e().a().size() == 0) {
            return null;
        }
        for (j jVar : pVar.e().a()) {
            String strJ = jVar.j();
            if (com.finogeeks.lib.applet.f.f.i.g.a(strJ) && str.equalsIgnoreCase(strJ)) {
                return jVar;
            }
        }
        return null;
    }

    public static String a(byte[] bArr, boolean z, Charset charset) {
        if (charset != null) {
            return new String(bArr, charset);
        }
        if (z) {
            return new String(bArr, com.finogeeks.lib.applet.f.f.i.d.b);
        }
        try {
            return new String(bArr, "Cp437");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static long a(p pVar) {
        if (pVar.m()) {
            return pVar.j().d();
        }
        return pVar.f().f();
    }

    public static List<j> a(List<j> list, j jVar) {
        if (!jVar.r()) {
            return Collections.emptyList();
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (j jVar2 : list) {
                if (jVar2.j().startsWith(jVar.j())) {
                    arrayList.add(jVar2);
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static long a(List<j> list) {
        long jN;
        long j = 0;
        for (j jVar : list) {
            if (jVar.p() != null && jVar.p().e() > 0) {
                jN = jVar.p().e();
            } else {
                jN = jVar.n();
            }
            j += jN;
        }
        return j;
    }
}
