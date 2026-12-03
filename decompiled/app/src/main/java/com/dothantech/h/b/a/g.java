package com.dothantech.h.b.a;

import java.nio.charset.StandardCharsets;
import kotlin.UByte;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
final class g {
    int a;
    private final String b;
    private l c;
    private com.dothantech.h.b d;
    private com.dothantech.h.b e;
    private final StringBuilder f;
    private int g;
    private k h;
    private int i;

    g(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & UByte.MAX_VALUE);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.b = sb.toString();
        this.c = l.FORCE_NONE;
        this.f = new StringBuilder(str.length());
        this.g = -1;
    }

    public final void a(l lVar) {
        this.c = lVar;
    }

    public final void a(com.dothantech.h.b bVar, com.dothantech.h.b bVar2) {
        this.d = bVar;
        this.e = bVar2;
    }

    public final String a() {
        return this.b;
    }

    public final void a(int i) {
        this.i = 2;
    }

    public final char b() {
        return this.b.charAt(this.a);
    }

    public final StringBuilder c() {
        return this.f;
    }

    public final void a(String str) {
        this.f.append(str);
    }

    public final void a(char c) {
        this.f.append(c);
    }

    public final int d() {
        return this.f.length();
    }

    public final int e() {
        return this.g;
    }

    public final void b(int i) {
        this.g = i;
    }

    public final void f() {
        this.g = -1;
    }

    public final boolean g() {
        return this.a < l();
    }

    private int l() {
        return this.b.length() - this.i;
    }

    public final int h() {
        return l() - this.a;
    }

    public final k i() {
        return this.h;
    }

    public final void c(int i) {
        k kVar = this.h;
        if (kVar == null || i > kVar.f()) {
            this.h = k.a(i, this.c, this.d, this.e);
        }
    }

    public final void k() {
        this.h = null;
    }

    public final void j() {
        c(this.f.length());
    }
}
