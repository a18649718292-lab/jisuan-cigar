package com.dothantech.printer;

/* JADX INFO: compiled from: R.java */
/* JADX INFO: loaded from: classes.dex */
public class ab {
    private com.dothantech.h.d.a.b a;
    private com.dothantech.h.d.a.a b;
    private com.dothantech.h.d.a.c c;
    private int d = -1;
    private com.dothantech.c.a e;

    /* JADX INFO: compiled from: R.java */
    public static final class a {
        public static int a = 2132082801;
        public static int b = 2132082802;
        public static int c = 2132082887;
        public static int d = 2132082888;
        public static int e = 2132082889;
        public static int f = 2132082892;
        public static int g = 2132082894;
        public static int h = 2132082895;
        public static int i = 2132082896;
        public static int j = 2132082897;
        public static int k = 2132082898;
        public static int l = 2132082899;
        public static int m = 2132082900;
        public static int n = 2132082901;
        public static int o = 2132082902;
        public static int p = 2132082903;
        public static int q = 2132082904;
    }

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public com.dothantech.c.a a() {
        return this.e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n mode: ");
        sb.append(this.a);
        sb.append("\n ecLevel: ");
        sb.append(this.b);
        sb.append("\n version: ");
        sb.append(this.c);
        sb.append("\n maskPattern: ");
        sb.append(this.d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(com.dothantech.h.d.a.b bVar) {
        this.a = bVar;
    }

    public void a(com.dothantech.h.d.a.a aVar) {
        this.b = aVar;
    }

    public void a(com.dothantech.h.d.a.c cVar) {
        this.c = cVar;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(com.dothantech.c.a aVar) {
        this.e = aVar;
    }
}
