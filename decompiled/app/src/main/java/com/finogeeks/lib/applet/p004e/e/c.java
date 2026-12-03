package com.finogeeks.lib.applet.p004e.e;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Utf8Charset.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final Charset a = Charset.forName("UTF-8");

    public static byte[] a(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
