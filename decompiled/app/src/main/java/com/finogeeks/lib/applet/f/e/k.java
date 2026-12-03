package com.finogeeks.lib.applet.f.e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.q;
import com.finogeeks.lib.applet.f.c.s;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.c.w;
import com.huawei.hms.network.embedded.x0;
import com.umeng.analytics.pro.dn;
import javax.annotation.Nullable;
import kotlin.UByte;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
final class k {
    private static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String a;
    private final t b;

    @Nullable
    private String c;

    @Nullable
    private t.a d;
    private final a0.a e;

    @Nullable
    private v f;
    private final boolean g;

    @Nullable
    private w.a h;

    @Nullable
    private q.a i;

    @Nullable
    private b0 j;

    /* JADX INFO: compiled from: RequestBuilder.java */
    private static class a extends b0 {
        private final b0 a;
        private final v b;

        a(b0 b0Var, v vVar) {
            this.a = b0Var;
            this.b = vVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public long a() {
            return this.a.a();
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public v b() {
            return this.b;
        }

        @Override // com.finogeeks.lib.applet.f.c.b0
        public void a(com.finogeeks.lib.applet.f.d.d dVar) {
            this.a.a(dVar);
        }
    }

    k(String str, t tVar, @Nullable String str2, @Nullable s sVar, @Nullable v vVar, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = tVar;
        this.c = str2;
        a0.a aVar = new a0.a();
        this.e = aVar;
        this.f = vVar;
        this.g = z;
        if (sVar != null) {
            aVar.a(sVar);
        }
        if (z2) {
            this.i = new q.a();
        } else if (z3) {
            w.a aVar2 = new w.a();
            this.h = aVar2;
            aVar2.a(w.f);
        }
    }

    void a(String str, String str2) {
        if (!x0.KEY_CONTENT_TYPE.equalsIgnoreCase(str)) {
            this.e.a(str, str2);
            return;
        }
        v vVarB = v.b(str2);
        if (vVarB != null) {
            this.f = vVarB;
        } else {
            throw new IllegalArgumentException("Malformed content type: " + str2);
        }
    }

    void b(String str, String str2, boolean z) {
        String str3 = this.c;
        if (str3 == null) {
            throw new AssertionError();
        }
        this.c = str3.replace("{" + str + "}", a(str2, z));
    }

    void c(String str, @Nullable String str2, boolean z) {
        String str3 = this.c;
        if (str3 != null) {
            t.a aVarA = this.b.a(str3);
            this.d = aVarA;
            if (aVarA == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
            }
            this.c = null;
        }
        if (z) {
            this.d.a(str, str2);
        } else {
            this.d.b(str, str2);
        }
    }

    private static String a(String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
                cVar.a(str, 0, iCharCount);
                a(cVar, str, iCharCount, length, z);
                return cVar.t();
            }
        }
        return str;
    }

    private static void a(com.finogeeks.lib.applet.f.d.c cVar, String str, int i, int i2, boolean z) {
        com.finogeeks.lib.applet.f.d.c cVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                    cVar.d(iCodePointAt);
                } else {
                    if (cVar2 == null) {
                        cVar2 = new com.finogeeks.lib.applet.f.d.c();
                    }
                    cVar2.d(iCodePointAt);
                    while (!cVar2.m()) {
                        byte b = cVar2.readByte();
                        int i3 = b & UByte.MAX_VALUE;
                        cVar.writeByte(37);
                        char[] cArr = k;
                        cVar.writeByte((int) cArr[(i3 >> 4) & 15]);
                        cVar.writeByte((int) cArr[b & dn.m]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    void a(String str, String str2, boolean z) {
        if (z) {
            this.i.b(str, str2);
        } else {
            this.i.a(str, str2);
        }
    }

    void a(s sVar, b0 b0Var) {
        this.h.a(sVar, b0Var);
    }

    void a(w.b bVar) {
        this.h.a(bVar);
    }

    void a(b0 b0Var) {
        this.j = b0Var;
    }

    a0 a() {
        t tVarB;
        t.a aVar = this.d;
        if (aVar != null) {
            tVarB = aVar.a();
        } else {
            tVarB = this.b.b(this.c);
            if (tVarB == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
            }
        }
        b0 aVar2 = this.j;
        if (aVar2 == null) {
            q.a aVar3 = this.i;
            if (aVar3 != null) {
                aVar2 = aVar3.a();
            } else {
                w.a aVar4 = this.h;
                if (aVar4 != null) {
                    aVar2 = aVar4.a();
                } else if (this.g) {
                    aVar2 = b0.a((v) null, new byte[0]);
                }
            }
        }
        v vVar = this.f;
        if (vVar != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, vVar);
            } else {
                this.e.a(x0.KEY_CONTENT_TYPE, vVar.toString());
            }
        }
        return this.e.a(tVarB).a(this.a, aVar2).a();
    }
}
