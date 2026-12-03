package com.dothantech.h.c;

/* JADX INFO: compiled from: ContentsCheck.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: ContentsCheck.java */
    public static class a extends g {
        @Override // com.dothantech.h.c.g
        public final boolean a(char c) {
            return c >= '0' && c <= '9';
        }
    }

    public abstract boolean a(char c);

    /* JADX INFO: compiled from: ContentsCheck.java */
    public static class b extends g {
        private String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.dothantech.h.c.g
        public final boolean a(char c) {
            return this.a.indexOf(c) >= 0;
        }
    }
}
