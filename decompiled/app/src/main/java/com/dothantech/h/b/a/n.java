package com.dothantech.h.b.a;

/* JADX INFO: compiled from: X12Encoder.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends c {
    @Override // com.dothantech.h.b.a.c
    public final int a() {
        return 3;
    }

    n() {
    }

    @Override // com.dothantech.h.b.a.c, com.dothantech.h.b.a.f
    public final void a(g gVar) {
        StringBuilder sb = new StringBuilder();
        while (gVar.g()) {
            char cB = gVar.b();
            gVar.a++;
            a(cB, sb);
            if (sb.length() % 3 == 0) {
                a(gVar, sb);
                if (a.a(gVar.a(), gVar.a, 3) != 3) {
                    gVar.b(0);
                    break;
                }
            }
        }
        b(gVar, sb);
    }

    @Override // com.dothantech.h.b.a.c
    final int a(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
        } else {
            a.f(c);
        }
        return 1;
    }

    @Override // com.dothantech.h.b.a.c
    final void b(g gVar, StringBuilder sb) {
        gVar.j();
        int iF = gVar.i().f() - gVar.d();
        gVar.a -= sb.length();
        if (gVar.h() > 1 || iF > 1 || gVar.h() != iF) {
            gVar.a((char) 254);
        }
        if (gVar.e() < 0) {
            gVar.b(0);
        }
    }
}
