package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
final class n8 extends d0 {
    @Override // com.huawei.hms.scankit.p.d0
    public int a() {
        return 3;
    }

    n8() {
    }

    @Override // com.huawei.hms.scankit.p.d0
    int a(char c, StringBuilder sb) {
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
            d4.a(c);
        }
        return 1;
    }

    @Override // com.huawei.hms.scankit.p.d0
    void a(y2 y2Var, StringBuilder sb) {
        y2Var.l();
        int iA = y2Var.g().a() - y2Var.a();
        y2Var.d -= sb.length();
        if (y2Var.f() > 1 || iA > 1 || y2Var.f() != iA) {
            y2Var.a((char) 254);
        }
        if (y2Var.e() < 0) {
            y2Var.b(0);
        }
    }

    @Override // com.huawei.hms.scankit.p.d0, com.huawei.hms.scankit.p.v2
    public void a(y2 y2Var) {
        StringBuilder sb = new StringBuilder();
        while (y2Var.i()) {
            char c = y2Var.c();
            y2Var.d++;
            a(c, sb);
            if (sb.length() % 3 == 0) {
                d0.b(y2Var, sb);
                if (d4.a(y2Var.d(), y2Var.d, a()) != a()) {
                    y2Var.b(0);
                    break;
                }
            }
        }
        a(y2Var, sb);
    }
}
