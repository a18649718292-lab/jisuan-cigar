package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v5 {
    public static final String d = "IQuery";
    public ExecutorService b;
    public w5 a = new w5();
    public i5 c = i5.e;

    public final v5 a() {
        this.c.b(this.a);
        w5 w5VarB = b(this.c);
        this.a = w5VarB;
        if (w5VarB == null) {
            this.a = new w5();
        }
        this.c.a(this.a);
        return this;
    }

    public final v5 a(i5 i5Var) {
        this.c = i5Var;
        return this;
    }

    public final v5 a(v5 v5Var) {
        if (this.a.c()) {
            this.a.b(false);
            v5Var.a = this.a;
            v5Var.a();
        } else {
            Logger.i(d, "the next quary will not execute!");
        }
        return this;
    }

    public abstract w5 b(i5 i5Var);
}
