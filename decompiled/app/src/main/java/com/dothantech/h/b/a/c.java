package com.dothantech.h.b.a;

import com.huawei.hms.network.embedded.g4;

/* JADX INFO: compiled from: C40Encoder.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f {
    public int a() {
        return 1;
    }

    c() {
    }

    @Override // com.dothantech.h.b.a.f
    public void a(g gVar) {
        StringBuilder sb = new StringBuilder();
        while (gVar.g()) {
            char cB = gVar.b();
            gVar.a++;
            int iA = a(cB, sb);
            int iD = gVar.d() + ((sb.length() / 3) << 1);
            gVar.c(iD);
            int iF = gVar.i().f() - iD;
            if (!gVar.g()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && iF != 2) {
                    iA = a(gVar, sb, sb2, iA);
                }
                while (sb.length() % 3 == 1 && (iA > 3 || iF != 1)) {
                    iA = a(gVar, sb, sb2, iA);
                }
                break;
            }
            if (sb.length() % 3 == 0 && a.a(gVar.a(), gVar.a, a()) != a()) {
                gVar.b(0);
                break;
            }
        }
        b(gVar, sb);
    }

    private int a(g gVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        gVar.a--;
        int iA = a(gVar.b(), sb2);
        gVar.k();
        return iA;
    }

    void b(g gVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int iD = gVar.d() + length;
        gVar.c(iD);
        int iF = gVar.i().f() - iD;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                a(gVar, sb);
            }
            if (gVar.g()) {
                gVar.a((char) 254);
            }
        } else if (iF == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                a(gVar, sb);
            }
            if (gVar.g()) {
                gVar.a((char) 254);
            }
            gVar.a--;
        } else if (length2 == 0) {
            while (sb.length() >= 3) {
                a(gVar, sb);
            }
            if (iF > 0 || gVar.g()) {
                gVar.a((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        gVar.b(0);
    }

    int a(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c <= 127) {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
        sb.append("\u0001\u001e");
        return a((char) (c - 128), sb) + 2;
    }

    static void a(g gVar, StringBuilder sb) {
        int iCharAt = (sb.charAt(0) * 1600) + (sb.charAt(1) * g4.k) + sb.charAt(2) + 1;
        gVar.a(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }
}
