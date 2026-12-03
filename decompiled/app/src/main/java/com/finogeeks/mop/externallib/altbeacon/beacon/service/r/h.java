package com.finogeeks.mop.externallib.altbeacon.beacon.service.r;

import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ScanFilterUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: compiled from: ScanFilterUtils.java */
    class a {
        public Long a = null;
        public int b;
        public byte[] c;
        public byte[] d;

        a(h hVar) {
        }
    }

    public List<ScanFilter> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ScanFilter.Builder().build());
        return arrayList;
    }

    public List<a> a(com.finogeeks.mop.externallib.altbeacon.beacon.g gVar) {
        ArrayList arrayList = new ArrayList();
        for (int i : gVar.b()) {
            Long lG = gVar.g();
            long jLongValue = gVar.d().longValue();
            int iF = gVar.f();
            int iE = gVar.e();
            int i2 = iE - 1;
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[i2];
            byte[] bArrA = com.finogeeks.mop.externallib.altbeacon.beacon.g.a(jLongValue, (iE - iF) + 1);
            for (int i3 = 2; i3 <= iE; i3++) {
                int i4 = i3 - 2;
                if (i3 < iF) {
                    bArr[i4] = 0;
                    bArr2[i4] = 0;
                } else {
                    bArr[i4] = bArrA[i3 - iF];
                    bArr2[i4] = -1;
                }
            }
            a aVar = new a(this);
            aVar.b = i;
            aVar.c = bArr;
            aVar.d = bArr2;
            aVar.a = lG;
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public List<ScanFilter> a(List<com.finogeeks.mop.externallib.altbeacon.beacon.g> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<com.finogeeks.mop.externallib.altbeacon.beacon.g> it = list.iterator();
        while (it.hasNext()) {
            for (a aVar : a(it.next())) {
                ScanFilter.Builder builder = new ScanFilter.Builder();
                Long l = aVar.a;
                if (l != null) {
                    String str = String.format("0000%04X-0000-1000-8000-00805f9b34fb", l);
                    ParcelUuid parcelUuidFromString = ParcelUuid.fromString(str);
                    ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
                    if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ScanFilterUtils", "making scan filter for service: " + str + " " + parcelUuidFromString, new Object[0]);
                        StringBuilder sb = new StringBuilder("making scan filter with service mask: FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF ");
                        sb.append(parcelUuidFromString2);
                        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ScanFilterUtils", sb.toString(), new Object[0]);
                    }
                    builder.setServiceUuid(parcelUuidFromString, parcelUuidFromString2);
                } else {
                    builder.setServiceUuid(null);
                    builder.setManufacturerData(aVar.b, aVar.c, aVar.d);
                }
                ScanFilter scanFilterBuild = builder.build();
                if (com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a()) {
                    com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("ScanFilterUtils", "Set up a scan filter: " + scanFilterBuild, new Object[0]);
                }
                arrayList.add(scanFilterBuild);
            }
        }
        return arrayList;
    }
}
