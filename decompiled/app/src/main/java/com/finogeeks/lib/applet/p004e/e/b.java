package com.finogeeks.lib.applet.p004e.e;

import java.io.FileInputStream;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: ProcessUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static String a;
    private static boolean b;

    @Nullable
    public static synchronized String a() {
        if (!b) {
            b = true;
            try {
                a = b();
            } catch (IOException unused) {
            }
        }
        return a;
    }

    private static String b() throws Throwable {
        byte[] bArr = new byte[64];
        FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
        boolean z = false;
        try {
            int i = fileInputStream.read(bArr);
            try {
                int iA = a(bArr, 0, i, (byte) 0);
                if (iA > 0) {
                    i = iA;
                }
                String str = new String(bArr, 0, i);
                d.a(fileInputStream, false);
                return str;
            } catch (Throwable th) {
                th = th;
                z = true;
                d.a(fileInputStream, true ^ z);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static int a(byte[] bArr, int i, int i2, byte b2) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] == b2) {
                return i3;
            }
        }
        return -1;
    }
}
