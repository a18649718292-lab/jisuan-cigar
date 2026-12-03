package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class h7 extends u7 {
    public static final o7 c = o7.a("application/x-www-form-urlencoded");
    public final List<String> a;
    public final List<String> b;

    public static final class a {
        public final List<String> a;
        public final List<String> b;

        @Nullable
        public final Charset c;

        public a() {
            this(null);
        }

        public a(@Nullable Charset charset) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = charset;
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.a.add(m7.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            this.b.add(m7.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            return this;
        }

        public h7 a() {
            return new h7(this.a, this.b);
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.a.add(m7.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            this.b.add(m7.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            return this;
        }
    }

    public h7(List<String> list, List<String> list2) {
        this.a = f8.a(list);
        this.b = f8.a(list2);
    }

    private long a(@Nullable cb cbVar, boolean z) {
        bb bbVar = z ? new bb() : cbVar.a();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                bbVar.writeByte(38);
            }
            bbVar.a(this.a.get(i));
            bbVar.writeByte(61);
            bbVar.a(this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jB = bbVar.B();
        bbVar.s();
        return jB;
    }

    public int a() {
        return this.a.size();
    }

    public String a(int i) {
        return this.a.get(i);
    }

    public String b(int i) {
        return this.b.get(i);
    }

    public String c(int i) {
        return m7.a(a(i), true);
    }

    @Override // com.huawei.hms.network.embedded.u7
    public long contentLength() {
        return a(null, true);
    }

    @Override // com.huawei.hms.network.embedded.u7
    public o7 contentType() {
        return c;
    }

    public String d(int i) {
        return m7.a(b(i), true);
    }

    @Override // com.huawei.hms.network.embedded.u7
    public void writeTo(cb cbVar) throws IOException {
        a(cbVar, false);
    }
}
