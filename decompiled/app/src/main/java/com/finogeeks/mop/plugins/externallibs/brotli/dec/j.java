package com.finogeeks.mop.plugins.externallibs.brotli.dec;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes2.dex */
final class j {
    byte[] A;
    int B;
    int C;
    int D;
    int E;
    int F;
    int G;
    byte[] H;
    int I;
    int J;
    int K;
    int L;
    int M;
    int N;
    int O;
    int P;
    int U;
    int V;
    int W;
    int X;
    int Y;
    byte[] Z;
    int b;
    byte[] d;
    int g;
    boolean h;
    boolean i;
    boolean j;
    int w;
    int x;
    int y;
    byte[] z;
    int a = 0;
    final a c = new a();
    final int[] e = new int[3240];
    final int[] f = new int[3240];
    final g k = new g();
    final g l = new g();
    final g m = new g();
    final int[] n = new int[3];
    final int[] o = new int[3];
    final int[] p = new int[6];
    final int[] q = {16, 15, 11, 4};
    int r = 0;
    int s = 0;
    int t = 0;
    boolean u = false;
    int v = 0;
    int Q = 0;
    long R = 0;
    byte[] S = new byte[0];
    int T = 0;

    j() {
    }

    private static int a(a aVar) {
        if (a.a(aVar, 1) == 0) {
            return 16;
        }
        int iA = a.a(aVar, 3);
        if (iA != 0) {
            return iA + 17;
        }
        int iA2 = a.a(aVar, 3);
        if (iA2 != 0) {
            return iA2 + 8;
        }
        return 17;
    }

    static void a(j jVar, InputStream inputStream) {
        if (jVar.a == 0) {
            a.a(jVar.c, inputStream);
            int iA = a(jVar.c);
            if (iA != 9) {
                int i = 1 << iA;
                jVar.P = i;
                jVar.O = i - 16;
                jVar.a = 1;
                return;
            }
            throw new b("Invalid 'windowBits' code");
        }
        throw new IllegalStateException("State MUST be uninitialized");
    }

    static void a(j jVar) throws IOException {
        int i = jVar.a;
        if (i == 0) {
            throw new IllegalStateException("State MUST be initialized");
        }
        if (i == 11) {
            return;
        }
        jVar.a = 11;
        a.a(jVar.c);
    }
}
