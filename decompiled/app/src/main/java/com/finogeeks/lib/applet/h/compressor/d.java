package com.finogeeks.lib.applet.h.compressor;

import com.finogeeks.lib.applet.modules.log.FLog;

/* JADX INFO: compiled from: FrameDropper.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private int a;
    private int b;
    private boolean c;
    private int d;
    private int e;

    public d(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i <= i2) {
            FLog.e("d", "原始帧率:" + i + "小于目标帧率:" + i2 + "，不支持补帧");
            this.c = true;
        }
    }

    public boolean a(int i) {
        if (this.c) {
            return false;
        }
        if (i == 0) {
            this.e++;
            return false;
        }
        int i2 = this.a;
        float f = (i2 - this.b) / i2;
        int i3 = this.d;
        int i4 = this.e + i3;
        boolean z = Math.abs((((float) (i3 + 1)) / ((float) i4)) - f) < Math.abs((((float) i3) / ((float) (i4 + 1))) - f);
        if (z) {
            this.d++;
        } else {
            this.e++;
        }
        return z;
    }
}
