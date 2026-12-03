package com.finogeeks.lib.applet.p004e.f.j;

import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Console;
import com.finogeeks.lib.applet.p004e.f.g.a;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.InflaterOutputStream;

/* JADX INFO: compiled from: DecompressionHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public static InputStream a(m mVar, String str, InputStream inputStream, OutputStream outputStream, String str2, s sVar) {
        f fVar;
        if (str2 != null) {
            boolean zEquals = "gzip".equals(str2);
            boolean zEquals2 = "deflate".equals(str2);
            if (zEquals || zEquals2) {
                fVar = new f(outputStream);
                if (zEquals) {
                    outputStream = i.a(fVar);
                } else if (zEquals2) {
                    outputStream = new InflaterOutputStream(fVar);
                }
            } else {
                a.a(mVar, Console.d.WARNING, Console.e.NETWORK, "Unsupported Content-Encoding in response for request #" + str + ": " + str2);
                fVar = null;
            }
        } else {
            fVar = null;
        }
        return new t(inputStream, str, outputStream, fVar, mVar, sVar);
    }
}
