package com.umeng.analytics.pro;

/* JADX INFO: compiled from: TApplicationException.java */
/* JADX INFO: loaded from: classes2.dex */
public class cg extends cn {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final dl j = new dl("TApplicationException");
    private static final db k = new db("message", (byte) 11, 1);
    private static final db l = new db("type", (byte) 8, 2);
    private static final long m = 1;
    protected int i;

    public cg() {
        this.i = 0;
    }

    public cg(int i) {
        this.i = i;
    }

    public cg(int i, String str) {
        super(str);
        this.i = i;
    }

    public cg(String str) {
        super(str);
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public static cg a(dg dgVar) throws cn {
        dgVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            db dbVarL = dgVar.l();
            if (dbVarL.b != 0) {
                short s = dbVarL.c;
                if (s != 1) {
                    if (s == 2) {
                        if (dbVarL.b == 8) {
                            iW = dgVar.w();
                        } else {
                            dj.a(dgVar, dbVarL.b);
                        }
                    } else {
                        dj.a(dgVar, dbVarL.b);
                    }
                } else if (dbVarL.b == 11) {
                    strZ = dgVar.z();
                } else {
                    dj.a(dgVar, dbVarL.b);
                }
                dgVar.m();
            } else {
                dgVar.k();
                return new cg(iW, strZ);
            }
        }
    }

    public void b(dg dgVar) throws cn {
        dgVar.a(j);
        if (getMessage() != null) {
            dgVar.a(k);
            dgVar.a(getMessage());
            dgVar.c();
        }
        dgVar.a(l);
        dgVar.a(this.i);
        dgVar.c();
        dgVar.d();
        dgVar.b();
    }
}
