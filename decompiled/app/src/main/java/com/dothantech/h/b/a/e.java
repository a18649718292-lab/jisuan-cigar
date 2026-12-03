package com.dothantech.h.b.a;

/* JADX INFO: compiled from: EdifactEncoder.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements f {
    e() {
    }

    @Override // com.dothantech.h.b.a.f
    public final void a(g gVar) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        while (true) {
            z = true;
            if (!gVar.g()) {
                break;
            }
            char cB = gVar.b();
            if (cB >= ' ' && cB <= '?') {
                sb.append(cB);
            } else if (cB < '@' || cB > '^') {
                a.f(cB);
            } else {
                sb.append((char) (cB - '@'));
            }
            gVar.a++;
            if (sb.length() >= 4) {
                gVar.a(a(sb));
                sb.delete(0, 4);
                if (a.a(gVar.a(), gVar.a, 4) != 4) {
                    gVar.b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        try {
            int length = sb.length();
            if (length == 0) {
                gVar.b(0);
                return;
            }
            if (length == 1) {
                gVar.j();
                int iF = gVar.i().f() - gVar.d();
                int iH = gVar.h();
                if (iH > iF) {
                    gVar.c(gVar.d() + 1);
                    iF = gVar.i().f() - gVar.d();
                }
                if (iH <= iF && iF <= 2) {
                    gVar.b(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i = length - 1;
            String strA = a(sb);
            if (!(!gVar.g()) || i > 2) {
                z = false;
            }
            if (i <= 2) {
                gVar.c(gVar.d() + i);
                if (gVar.i().f() - gVar.d() >= 3) {
                    gVar.c(gVar.d() + strA.length());
                    z = false;
                }
            }
            if (z) {
                gVar.k();
                gVar.a -= i;
            } else {
                gVar.a(strA);
            }
            gVar.b(0);
        } catch (Throwable th) {
            gVar.b(0);
            throw th;
        }
    }

    private static String a(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c = (char) ((iCharAt >> 16) & 255);
        char c2 = (char) ((iCharAt >> 8) & 255);
        char c3 = (char) (iCharAt & 255);
        StringBuilder sb = new StringBuilder(3);
        sb.append(c);
        if (length >= 2) {
            sb.append(c2);
        }
        if (length >= 3) {
            sb.append(c3);
        }
        return sb.toString();
    }
}
