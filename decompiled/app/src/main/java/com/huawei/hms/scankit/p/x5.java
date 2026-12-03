package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class x5 implements f4 {
    private List a = new ArrayList();

    public void a(f4 f4Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(f4Var);
    }

    @Override // com.huawei.hms.scankit.p.f4
    public void a(w5 w5Var, long j) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((f4) it.next()).a(w5Var, j);
        }
    }
}
