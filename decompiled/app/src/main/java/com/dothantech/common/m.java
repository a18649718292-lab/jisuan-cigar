package com.dothantech.common;

/* JADX INFO: compiled from: DzCollectionsUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class m {
    private int a;

    public synchronized boolean a() {
        try {
            if (this.a <= 0) {
                super.wait();
            }
            int i = this.a;
            if (i > 0) {
                this.a = i - 1;
                return true;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public synchronized boolean a(long j) {
        try {
            if (this.a <= 0) {
                super.wait(j);
            }
            int i = this.a;
            if (i > 0) {
                this.a = i - 1;
                return true;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public synchronized void b() {
        int i = this.a;
        if (i > 0) {
            this.a = i + 1;
        } else {
            this.a = 1;
            super.notifyAll();
        }
    }

    public synchronized void c() {
        if (this.a <= 0) {
            this.a = 1;
            super.notifyAll();
        }
    }
}
