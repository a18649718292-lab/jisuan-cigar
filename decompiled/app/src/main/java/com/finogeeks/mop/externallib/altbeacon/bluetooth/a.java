package com.finogeeks.mop.externallib.altbeacon.bluetooth;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BleAdvertisement.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private List<d> a = b();
    private byte[] b;

    public a(byte[] bArr) {
        this.b = bArr;
    }

    private List<d> b() {
        ArrayList arrayList = new ArrayList();
        int iA = 0;
        do {
            d dVarA = d.a(this.b, iA);
            if (dVarA != null) {
                iA = iA + dVarA.a() + 1;
                arrayList.add(dVarA);
            }
            if (dVarA == null) {
                break;
            }
        } while (iA < this.b.length);
        return arrayList;
    }

    public List<d> a() {
        return this.a;
    }
}
