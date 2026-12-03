package com.dothantech.common;

import android.os.Handler;
import android.os.Message;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;

/* JADX INFO: compiled from: MiniFsm.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class as {
    private static w a = w.a("MiniFsm");
    private static boolean b = false;
    private String c;
    private int f;
    private int g;
    private Object h;
    private Handler i;
    private int d = 0;
    public int m = 0;
    private byte e = 0;

    private static int d(int i) {
        if ((i & 255) != 0) {
            return -1;
        }
        if ((65280 & i) != 0) {
            return InputDeviceCompat.SOURCE_ANY;
        }
        if ((16711680 & i) != 0) {
            return SupportMenu.CATEGORY_MASK;
        }
        return (i & (-16777216)) != 0 ? -16777216 : 0;
    }

    private static int e(int i) {
        return (i < 0 || i >= 10) ? i : i + 2130706675;
    }

    public abstract int a(int i, int i2, int i3, Object obj);

    public as(String str) {
        this.c = str;
    }

    public final void a(int i) {
        a(i, 0, null);
    }

    public final void a(int i, int i2) {
        a(i, i2, null);
    }

    public final void a(int i, Object obj) {
        a(i, 0, obj);
    }

    public final void a(int i, int i2, Object obj) {
        int i3 = this.d;
        if (i == i3) {
            return;
        }
        if (this.e != 0) {
            this.e = (byte) 2;
            this.f = i;
            this.g = i2;
            this.h = obj;
            return;
        }
        int iD = d(i);
        int i4 = -1;
        while (i4 != 0 && (this.d & i4) != (i4 & i)) {
            i4 <<= 8;
        }
        this.e = (byte) 1;
        for (int iD2 = d(i3); iD2 != i4; iD2 <<= 8) {
            a(this.d & iD2, 2130706674, i2, obj);
        }
        this.d = i;
        int i5 = (-16777216) | (i4 >>> 8);
        if ((i5 & Integer.MAX_VALUE) <= (Integer.MAX_VALUE & iD)) {
            while (true) {
                a(i & i5, 2130706673, i2, obj);
                if (i5 == iD) {
                    break;
                } else {
                    i5 |= i5 >>> 8;
                }
            }
        }
        if (this.e == 2) {
            this.e = (byte) 0;
            Object obj2 = this.h;
            this.h = null;
            a(this.f, this.g, obj2);
            return;
        }
        this.e = (byte) 0;
    }

    public int b(int i, int i2, Object obj) {
        int iD = d(this.d);
        int i3 = this.d;
        while (true) {
            int i4 = this.d;
            int iA = 0;
            if ((i4 & iD) == 0) {
                return 0;
            }
            try {
                iA = a(i4 & iD, i, i2, obj);
            } catch (Exception e) {
                a.d("%s.stateEvent(0x%08X, 0x%08X, %d, ...) failed for exception [%s]!", this.c, Integer.valueOf(this.d & iD), Integer.valueOf(i), Integer.valueOf(i2), e.getMessage());
            }
            if (iA != 0) {
                return iA;
            }
            if (i3 != this.d) {
                return 1;
            }
            iD <<= 8;
        }
    }

    public final boolean c(int i, int i2, Object obj) {
        k();
        Message messageObtainMessage = this.i.obtainMessage(5242880, i2, 0, obj);
        if (messageObtainMessage == null) {
            return false;
        }
        messageObtainMessage.sendToTarget();
        return true;
    }

    public final synchronized boolean a(Runnable runnable) {
        Handler handler = this.i;
        if (handler == null) {
            return false;
        }
        return handler.post(runnable);
    }

    public final synchronized boolean a(Runnable runnable, long j) {
        Handler handler = this.i;
        if (handler == null) {
            return false;
        }
        return handler.postDelayed(runnable, j);
    }

    public final boolean b(int i) {
        return 134217728 == (d(134217728) & this.d);
    }

    private void a(int i, long j) {
        c(i);
        k();
        this.i.sendEmptyMessageDelayed(e(i), j);
    }

    public final void a(long j) {
        a(2130706675, j);
    }

    public final void b(long j) {
        a(2130706676, j);
    }

    public final void c(long j) {
        a(2130706677, j);
    }

    public final void d(long j) {
        a(2130706678, j);
    }

    private void c(int i) {
        if (this.i == null) {
            return;
        }
        this.i.removeMessages(e(i));
    }

    public final void f() {
        c(2130706675);
    }

    public final void g() {
        c(2130706676);
    }

    public final void h() {
        c(2130706677);
    }

    public final void i() {
        c(2130706678);
    }

    public final synchronized void k() {
        if (this.i == null) {
            this.i = new Handler(new at(this));
        }
    }

    public final boolean j() {
        if (this.i == null) {
            return false;
        }
        return this.i.hasMessages(e(2130706677));
    }
}
