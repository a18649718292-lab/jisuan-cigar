package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.e;

import com.finogeeks.mop.plugins.a.a.a.b;
import com.finogeeks.mop.plugins.a.a.a.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: WavUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = "a";

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavUtils.java */
    public static class C0229a {
        int a;
        short b;
        int c;
        int d;
        short e;
        short f;
        int g;

        C0229a(int i, int i2, short s, short s2) {
            this.a = i;
            this.b = s;
            this.c = i2;
            this.d = ((i2 * s2) / 8) * s;
            this.e = (short) ((s * s2) / 8);
            this.f = s2;
            this.g = i - 44;
        }

        public byte[] a() {
            return com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a(com.finogeeks.mop.plugins.a.a.a.a.a("RIFF"), com.finogeeks.mop.plugins.a.a.a.a.a(this.a)), com.finogeeks.mop.plugins.a.a.a.a.a("WAVE")), com.finogeeks.mop.plugins.a.a.a.a.a("fmt ")), com.finogeeks.mop.plugins.a.a.a.a.a(16)), com.finogeeks.mop.plugins.a.a.a.a.a((short) 1)), com.finogeeks.mop.plugins.a.a.a.a.a(this.b)), com.finogeeks.mop.plugins.a.a.a.a.a(this.c)), com.finogeeks.mop.plugins.a.a.a.a.a(this.d)), com.finogeeks.mop.plugins.a.a.a.a.a(this.e)), com.finogeeks.mop.plugins.a.a.a.a.a(this.f)), com.finogeeks.mop.plugins.a.a.a.a.a("data")), com.finogeeks.mop.plugins.a.a.a.a.a(this.g));
        }
    }

    public static byte[] a(int i, int i2, int i3, int i4) {
        return new C0229a(i, i2, (short) i3, (short) i4).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static void a(File file, byte[] bArr) throws Throwable {
        if (b.b(file)) {
            int i = 0;
            i = 0;
            i = 0;
            i = 0;
            i = 0;
            ?? r1 = 0;
            r1 = 0;
            RandomAccessFile randomAccessFile = null;
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    try {
                        randomAccessFile2.seek(0L);
                        randomAccessFile2.write(bArr);
                        randomAccessFile2.close();
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e) {
                            String str = a;
                            String message = e.getMessage();
                            Object[] objArr = new Object[0];
                            c.a(e, str, message, objArr);
                            i = objArr;
                            r1 = message;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        randomAccessFile = randomAccessFile2;
                        c.a(e, a, e.getMessage(), new Object[0]);
                        r1 = randomAccessFile;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                r1 = randomAccessFile;
                            } catch (IOException e3) {
                                String str2 = a;
                                String message2 = e3.getMessage();
                                Object[] objArr2 = new Object[0];
                                c.a(e3, str2, message2, objArr2);
                                i = objArr2;
                                r1 = message2;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r1 = randomAccessFile2;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (IOException e4) {
                                c.a(e4, a, e4.getMessage(), new Object[i]);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
            }
        }
    }
}
