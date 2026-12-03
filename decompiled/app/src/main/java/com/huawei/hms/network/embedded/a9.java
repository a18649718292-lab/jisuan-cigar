package com.huawei.hms.network.embedded;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a9 {
    public final Set<x7> a = new LinkedHashSet();

    public synchronized void a(x7 x7Var) {
        this.a.remove(x7Var);
    }

    public synchronized void b(x7 x7Var) {
        this.a.add(x7Var);
    }

    public synchronized boolean c(x7 x7Var) {
        return this.a.contains(x7Var);
    }
}
