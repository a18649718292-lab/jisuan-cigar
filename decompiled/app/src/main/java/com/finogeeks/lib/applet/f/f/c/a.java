package com.finogeeks.lib.applet.f.f.c;

import java.io.IOException;

/* JADX INFO: compiled from: ZipException.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends IOException {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.f.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ZipException.java */
    public enum EnumC0085a {
        WRONG_PASSWORD,
        TASK_CANCELLED_EXCEPTION,
        CHECKSUM_MISMATCH,
        UNKNOWN_COMPRESSION_METHOD,
        FILE_NOT_FOUND,
        UNSUPPORTED_ENCRYPTION,
        UNKNOWN
    }

    public a(String str) {
        super(str);
        EnumC0085a enumC0085a = EnumC0085a.UNKNOWN;
    }

    public a(Exception exc) {
        super(exc);
        EnumC0085a enumC0085a = EnumC0085a.UNKNOWN;
    }

    public a(String str, Exception exc) {
        super(str, exc);
        EnumC0085a enumC0085a = EnumC0085a.UNKNOWN;
    }

    public a(String str, EnumC0085a enumC0085a) {
        super(str);
        EnumC0085a enumC0085a2 = EnumC0085a.UNKNOWN;
    }

    public a(String str, Throwable th, EnumC0085a enumC0085a) {
        super(str, th);
        EnumC0085a enumC0085a2 = EnumC0085a.UNKNOWN;
    }
}
