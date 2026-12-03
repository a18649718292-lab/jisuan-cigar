package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes2.dex */
public class c6 implements Comparable {
    public j2 a;
    public int b;

    public c6(j2 j2Var, int i) {
        this.a = j2Var;
        this.b = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c6 c6Var) {
        return Float.compare((-c6Var.a.g()) + c6Var.a.h(), (-this.a.g()) + this.a.h());
    }
}
