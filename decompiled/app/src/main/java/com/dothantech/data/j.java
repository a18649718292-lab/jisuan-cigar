package com.dothantech.data;

import android.os.SystemClock;
import android.text.TextUtils;
import com.dothantech.common.ab;
import com.dothantech.common.u;
import com.dothantech.common.w;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import java.io.InvalidObjectException;

/* JADX INFO: compiled from: PackageReader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    private static w a = w.a("DzPrinter.PackageReader");
    private byte[] b = new byte[1024];
    private int c = 0;
    private a d = null;
    private long e = 0;

    /* JADX INFO: compiled from: PackageReader.java */
    public interface a {
        int a();
    }

    protected abstract void a(f fVar);

    public final void a(a aVar) {
        this.d = aVar;
        if (aVar != null) {
            a();
        }
    }

    public final void a(byte b) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.e;
        if (j != 0) {
            if (j > 0) {
                if (jUptimeMillis >= j) {
                    if (this.c != 0) {
                        a.f("Ignored data: " + com.dothantech.common.f.a(this.b, 0, this.c));
                        this.c = 0;
                    }
                    if (jUptimeMillis < this.e + 1000) {
                        a.f("Ignored data: 0x" + u.a(b));
                        this.e = -(jUptimeMillis + 1000);
                        return;
                    }
                }
            } else if (jUptimeMillis < (-j)) {
                a.f("Ignored data: 0x" + u.a(b));
                this.e = -(jUptimeMillis + 1000);
                return;
            }
        }
        if (b(b)) {
            if (this.c > 0) {
                this.e = jUptimeMillis + PreConnectManager.CONNECT_INTERNAL;
                return;
            } else {
                this.e = 0L;
                return;
            }
        }
        this.e = -(jUptimeMillis + 1000);
        this.c = 0;
    }

    public final void a(byte[] bArr, int i) {
        if (bArr == null || i <= 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            a(bArr[i2]);
        }
    }

    public final void a(byte[] bArr, int i, int i2) {
        if (bArr == null || i2 <= 0) {
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            a(bArr[i + i3]);
        }
    }

    private boolean b(byte b) {
        int i = this.c;
        if (i >= 1024) {
            a.f("Package exceeds max package size!");
            return false;
        }
        byte[] bArr = this.b;
        this.c = i + 1;
        bArr[i] = b;
        if (this.d != null && (a() || this.c <= 0)) {
            return true;
        }
        if (this.b[0] == f.b) {
            try {
                f fVarA = f.a(this.b, 0, this.c);
                if (fVarA != null) {
                    try {
                        a(fVarA);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.c = 0;
                }
            } catch (InvalidObjectException e2) {
                a.f("Invalid package: " + com.dothantech.common.f.a(this.b, 0, this.c));
                e2.printStackTrace();
                return false;
            }
        } else {
            byte[] bArr2 = this.b;
            byte b2 = bArr2[0];
            if (b2 < 0 || b2 >= 127) {
                a.f("Invalid leading byte: " + com.dothantech.common.f.a(this.b, 0, this.c));
                return false;
            }
            if (b == 0 || b == 13 || b == 10) {
                int i2 = this.c;
                if (i2 > 1) {
                    String strA = ab.a(bArr2, 0, i2);
                    if (strA == null) {
                        a.f("Invalid command: " + com.dothantech.common.f.a(this.b, 0, this.c));
                        return false;
                    }
                    String strTrim = strA.trim();
                    if (!TextUtils.isEmpty(strTrim) && a.a()) {
                        a.b("onReadCommand: " + strTrim);
                    }
                }
                this.c = 0;
            }
        }
        return true;
    }

    private boolean a() {
        int i = 0;
        int iA = 0;
        while (i < this.c) {
            a aVar = this.d;
            if (aVar != null) {
                iA = aVar.a();
                if (iA <= 0) {
                    break;
                }
                i += iA;
            } else {
                iA = 0;
                break;
            }
        }
        if (i > 0) {
            int i2 = this.c;
            if (i < i2) {
                byte[] bArr = this.b;
                com.dothantech.common.f.a(bArr, 0, bArr, i, i2);
                this.c -= i;
            } else {
                this.c = 0;
            }
        }
        return iA < 0;
    }
}
