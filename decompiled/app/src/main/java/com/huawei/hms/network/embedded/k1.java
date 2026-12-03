package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes2.dex */
public class k1 {
    public long a;
    public String b;
    public long c;

    public k1() {
        this.a = 0L;
        this.b = "unknown";
        this.c = 0L;
    }

    public k1(long j, String str, long j2) {
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public String getCurrentHost() {
        return this.b;
    }

    public long getEstimatedBandwidthBps() {
        return this.c;
    }

    public long getReceivedTime() {
        return this.a;
    }

    public void setCurrentHost(String str) {
        this.b = str;
    }

    public void setEstimatedBandwidthBps(long j) {
        this.c = j;
    }

    public void setTime(long j) {
        this.a = j;
    }

    public String toString() {
        return "BandwidthInfo{receivedTime=" + this.a + ", currentHost='" + this.b + "', estimatedBandwidthBps=" + this.c + '}';
    }
}
