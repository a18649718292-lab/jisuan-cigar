package com.finogeeks.mop.externallib.altbeacon.beacon.n;

/* JADX INFO: compiled from: CurveFittedDistanceCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements c {
    private double a;
    private double b;
    private double c;

    public b(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.n.c
    public double a(int i, double d) {
        if (d == 0.0d) {
            return -1.0d;
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CurveFittedDistanceCalculator", "calculating distance based on mRssi of %s and txPower of %s", Double.valueOf(d), Integer.valueOf(i));
        double d2 = (d * 1.0d) / ((double) i);
        double dPow = d2 < 1.0d ? Math.pow(d2, 10.0d) : (this.a * Math.pow(d2, this.b)) + this.c;
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("CurveFittedDistanceCalculator", "avg mRssi: %s distance: %s", Double.valueOf(d), Double.valueOf(dPow));
        return dPow;
    }
}
