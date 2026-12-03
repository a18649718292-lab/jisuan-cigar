package com.umeng.analytics.pro;

/* JADX INFO: compiled from: DelayedStartCondition.java */
/* JADX INFO: loaded from: classes2.dex */
public class af implements ac {
    private long a;

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        return true;
    }

    public af(long j) {
        this.a = j;
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.ac
    public long c() {
        return this.a;
    }
}
