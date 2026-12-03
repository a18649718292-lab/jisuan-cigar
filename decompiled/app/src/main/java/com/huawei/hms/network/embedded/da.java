package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class da extends IOException {
    public final r9 a;

    public da(r9 r9Var) {
        super("stream was reset: " + r9Var);
        this.a = r9Var;
    }
}
