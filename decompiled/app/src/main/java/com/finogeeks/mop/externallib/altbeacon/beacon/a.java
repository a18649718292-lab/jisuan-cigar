package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AltBeacon.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new C0219a();

    /* JADX INFO: renamed from: com.finogeeks.mop.externallib.altbeacon.beacon.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AltBeacon.java */
    static class C0219a implements Parcelable.Creator<a> {
        C0219a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    protected a() {
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.c, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.c, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    protected a(Parcel parcel) {
        super(parcel);
    }
}
