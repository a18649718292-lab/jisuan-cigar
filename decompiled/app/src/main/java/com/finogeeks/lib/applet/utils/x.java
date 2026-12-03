package com.finogeeks.lib.applet.utils;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: IOUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class x {
    public static void a(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
