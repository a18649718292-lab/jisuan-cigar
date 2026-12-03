package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class z5 implements g4 {
    private List a = new ArrayList();

    public void a(g4 g4Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(g4Var);
    }

    @Override // com.huawei.hms.scankit.p.g4
    public void a(w5 w5Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g4) it.next()).a(w5Var);
        }
    }
}
