package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class b9 extends RuntimeException {
    public IOException a;
    public IOException b;

    public b9(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.b = iOException;
    }

    public IOException a() {
        return this.a;
    }

    public void a(IOException iOException) {
        f8.a(this.a, iOException);
        this.b = iOException;
    }

    public IOException b() {
        return this.b;
    }
}
