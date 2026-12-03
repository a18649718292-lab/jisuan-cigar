package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public class m2 {
    public String a;
    public int b = g2.n;
    public int c = g2.n;
    public boolean d;

    public int getAlternatePort() {
        return this.c;
    }

    public boolean getEnableQuic() {
        return this.d;
    }

    public String getHost() {
        return this.a;
    }

    public int getPort() {
        return this.b;
    }

    public void setAlternatePort(int i) {
        this.c = i;
    }

    public void setEnableQuic(boolean z) {
        this.d = z;
    }

    public void setHost(String str) {
        this.a = str;
    }

    public void setPort(int i) {
        this.b = i;
    }

    public String toString() {
        return "Host:" + this.a + ", Port:" + this.b + ", AlternatePort:" + this.c + ", Enable:" + this.d;
    }
}
