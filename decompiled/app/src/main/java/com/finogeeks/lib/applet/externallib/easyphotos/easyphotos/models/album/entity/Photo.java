package com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class Photo implements Parcelable {
    public static final Parcelable.Creator<Photo> CREATOR = new a();
    private static final String TAG = "Photo";
    public String compressPath;
    public String cropPath;
    public long duration;
    public int height;
    public String name;
    public String path;
    public boolean selectedOriginal;
    public long size;
    public long time;
    public String type;
    public int width;

    static class a implements Parcelable.Creator<Photo> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Photo createFromParcel(Parcel parcel) {
            return new Photo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Photo[] newArray(int i) {
            return new Photo[i];
        }
    }

    public Photo(String str, String str2, long j, int i, int i2, long j2, long j3, String str3) {
        this.name = str;
        this.path = str2;
        this.time = j;
        this.width = i;
        this.height = i2;
        this.type = str3;
        this.size = j2;
        this.duration = j3;
        this.selectedOriginal = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return this.path.equalsIgnoreCase(((Photo) obj).path);
        } catch (ClassCastException unused) {
            return super.equals(obj);
        }
    }

    public String toString() {
        return "Photo{name='" + this.name + "', path='" + this.path + "', cropPath='" + this.cropPath + "', compressPath='" + this.compressPath + "', time=" + this.time + "', minWidth=" + this.width + "', minHeight=" + this.height + "', type=" + this.type + "', duration=" + this.duration + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.path);
        parcel.writeString(this.cropPath);
        parcel.writeString(this.compressPath);
        parcel.writeString(this.type);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.size);
        parcel.writeLong(this.duration);
        parcel.writeLong(this.time);
        parcel.writeByte(this.selectedOriginal ? (byte) 1 : (byte) 0);
    }

    public Photo(String str, String str2, String str3) {
        this.name = str;
        this.path = str2;
        this.type = str3;
    }

    protected Photo(Parcel parcel) {
        this.name = parcel.readString();
        this.path = parcel.readString();
        this.cropPath = parcel.readString();
        this.compressPath = parcel.readString();
        this.type = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.size = parcel.readLong();
        this.duration = parcel.readLong();
        this.time = parcel.readLong();
        this.selectedOriginal = parcel.readByte() != 0;
    }
}
