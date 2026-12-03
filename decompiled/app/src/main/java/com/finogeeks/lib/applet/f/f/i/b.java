package com.finogeeks.lib.applet.f.f.i;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: CrcUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static long a(File file, com.finogeeks.lib.applet.f.f.g.a aVar) throws IOException {
        if (file == null || !file.exists() || !file.canRead()) {
            throw new com.finogeeks.lib.applet.f.f.c.a("input file is null or does not exist or cannot read. Cannot calculate CRC for the file");
        }
        byte[] bArr = new byte[16384];
        CRC32 crc32 = new CRC32();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    long value = crc32.getValue();
                    fileInputStream.close();
                    return value;
                }
                crc32.update(bArr, 0, i);
                if (aVar != null) {
                    aVar.b(i);
                    if (aVar.d()) {
                        aVar.a(com.finogeeks.lib.applet.f.f.g.a.EnumC0086a.CANCELLED);
                        aVar.a(com.finogeeks.lib.applet.f.f.g.a.b.READY);
                        fileInputStream.close();
                        return 0L;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }
}
