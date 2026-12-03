package com.dothantech.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: DzLog.java */
/* JADX INFO: loaded from: classes.dex */
final class y implements Parcelable.Creator<w.a> {
    y() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ w.a[] newArray(int i) {
        return new w.a[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ w.a createFromParcel(Parcel parcel) {
        return new w.a(parcel);
    }
}
