package com.finogeeks.lib.applet.externallib.subscaleview;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: ImageSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final Uri a;
    private final Bitmap b;
    private final Integer c;
    private boolean d;
    private int e;
    private int f;
    private Rect g;
    private boolean h;

    private a(Uri uri) {
        String string = uri.toString();
        if (string.startsWith("file:///") && !new File(string.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(string, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.b = null;
        this.a = uri;
        this.c = null;
        this.d = true;
    }

    public static a a(int i) {
        return new a(i);
    }

    public static a b(String str) {
        if (str == null) {
            throw new NullPointerException("Uri must not be null");
        }
        if (!str.contains("://")) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            str = "file:///" + str;
        }
        return new a(Uri.parse(str));
    }

    private void k() {
        Rect rect = this.g;
        if (rect != null) {
            this.d = true;
            this.e = rect.width();
            this.f = this.g.height();
        }
    }

    protected final int c() {
        return this.f;
    }

    protected final Rect d() {
        return this.g;
    }

    protected final int e() {
        return this.e;
    }

    protected final boolean f() {
        return this.d;
    }

    protected final Uri g() {
        return this.a;
    }

    protected final boolean h() {
        return this.h;
    }

    public a i() {
        return a(false);
    }

    public a j() {
        return a(true);
    }

    public static a a(String str) {
        if (str == null) {
            throw new NullPointerException("Asset name must not be null");
        }
        return b("file:///android_asset/" + str);
    }

    public static a a(Uri uri) {
        if (uri != null) {
            return new a(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    public a a(boolean z) {
        this.d = z;
        return this;
    }

    public a a(int i, int i2) {
        if (this.b == null) {
            this.e = i;
            this.f = i2;
        }
        k();
        return this;
    }

    protected final Integer b() {
        return this.c;
    }

    protected final Bitmap a() {
        return this.b;
    }

    private a(int i) {
        this.b = null;
        this.a = null;
        this.c = Integer.valueOf(i);
        this.d = true;
    }
}
