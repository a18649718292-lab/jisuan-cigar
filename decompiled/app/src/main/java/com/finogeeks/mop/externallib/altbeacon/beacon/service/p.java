package com.finogeeks.mop.externallib.altbeacon.beacon.service;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import java.io.Serializable;

/* JADX INFO: compiled from: StartRMData.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements Serializable, Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new a();
    private com.finogeeks.mop.externallib.altbeacon.beacon.l a;
    private long b;
    private long c;
    private boolean d;
    private String e;

    /* JADX INFO: compiled from: StartRMData.java */
    static class a implements Parcelable.Creator<p> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public p createFromParcel(Parcel parcel) {
            return new p(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public p[] newArray(int i) {
            return new p[i];
        }
    }

    /* synthetic */ p(Parcel parcel, a aVar) {
        this(parcel);
    }

    public boolean a() {
        return this.d;
    }

    public long b() {
        return this.c;
    }

    public String c() {
        return this.e;
    }

    public com.finogeeks.mop.externallib.altbeacon.beacon.l d() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.b;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putLong("scanPeriod", this.b);
        bundle.putLong("betweenScanPeriod", this.c);
        bundle.putBoolean("backgroundFlag", this.d);
        bundle.putString("callbackPackageName", this.e);
        com.finogeeks.mop.externallib.altbeacon.beacon.l lVar = this.a;
        if (lVar != null) {
            bundle.putSerializable(AgConnectInfo.AgConnectKey.REGION, lVar);
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.e);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
    }

    private p() {
    }

    public static p a(Bundle bundle) {
        boolean z;
        bundle.setClassLoader(com.finogeeks.mop.externallib.altbeacon.beacon.l.class.getClassLoader());
        p pVar = new p();
        boolean z2 = true;
        if (bundle.containsKey(AgConnectInfo.AgConnectKey.REGION)) {
            pVar.a = (com.finogeeks.mop.externallib.altbeacon.beacon.l) bundle.getSerializable(AgConnectInfo.AgConnectKey.REGION);
            z = true;
        } else {
            z = false;
        }
        if (bundle.containsKey("scanPeriod")) {
            pVar.b = ((Long) bundle.get("scanPeriod")).longValue();
        } else {
            z2 = z;
        }
        if (bundle.containsKey("betweenScanPeriod")) {
            pVar.c = ((Long) bundle.get("betweenScanPeriod")).longValue();
        }
        if (bundle.containsKey("backgroundFlag")) {
            pVar.d = ((Boolean) bundle.get("backgroundFlag")).booleanValue();
        }
        if (bundle.containsKey("callbackPackageName")) {
            pVar.e = (String) bundle.get("callbackPackageName");
        }
        if (z2) {
            return pVar;
        }
        return null;
    }

    public p(long j, long j2, boolean z) {
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    public p(com.finogeeks.mop.externallib.altbeacon.beacon.l lVar, String str, long j, long j2, boolean z) {
        this.b = j;
        this.c = j2;
        this.a = lVar;
        this.e = str;
        this.d = z;
    }

    private p(Parcel parcel) {
        this.a = (com.finogeeks.mop.externallib.altbeacon.beacon.l) parcel.readParcelable(p.class.getClassLoader());
        this.e = parcel.readString();
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readByte() != 0;
    }
}
