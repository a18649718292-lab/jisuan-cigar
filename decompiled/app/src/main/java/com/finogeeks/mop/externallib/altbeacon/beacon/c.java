package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Beacon.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements Parcelable, Serializable {

    @Deprecated
    public static final Parcelable.Creator<c> CREATOR;
    private static final List<Long> q = Collections.unmodifiableList(new ArrayList());
    protected static boolean r;
    protected static com.finogeeks.mop.externallib.altbeacon.beacon.n.c s;
    protected List<h> a;
    protected List<Long> b;
    protected List<Long> c;
    protected Double d;
    protected int e;
    protected int f;
    protected String g;
    private int h;
    private int i;
    private Double j;
    protected int k;
    protected int l;
    protected int m;
    protected String n;
    protected String o;
    protected boolean p;

    /* JADX INFO: compiled from: Beacon.java */
    static class a implements Parcelable.Creator<c> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c[] newArray(int i) {
            return new c[i];
        }
    }

    static {
        Collections.unmodifiableList(new ArrayList());
        r = false;
        s = null;
        new com.finogeeks.mop.externallib.altbeacon.beacon.m.b();
        CREATOR = new a();
    }

    @Deprecated
    protected c(Parcel parcel) {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.p = false;
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(h.a(parcel.readString()));
        }
        this.d = Double.valueOf(parcel.readDouble());
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.k = parcel.readInt();
        this.m = parcel.readInt();
        int i3 = parcel.readInt();
        this.b = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            this.b.add(Long.valueOf(parcel.readLong()));
        }
        int i5 = parcel.readInt();
        this.c = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            this.c.add(Long.valueOf(parcel.readLong()));
        }
        this.l = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readByte() != 0;
        this.j = (Double) parcel.readValue(null);
        this.h = parcel.readInt();
        this.i = parcel.readInt();
    }

    public static void a(com.finogeeks.mop.externallib.altbeacon.beacon.n.c cVar) {
        s = cVar;
    }

    public static com.finogeeks.mop.externallib.altbeacon.beacon.n.c l() {
        return s;
    }

    public static boolean m() {
        return r;
    }

    private StringBuilder n() {
        StringBuilder sb = new StringBuilder();
        Iterator<h> it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            h next = it.next();
            if (i > 1) {
                sb.append(" ");
            }
            sb.append("id");
            sb.append(i);
            sb.append(": ");
            sb.append(next == null ? "null" : next.toString());
            i++;
        }
        if (this.o != null) {
            sb.append(" type " + this.o);
        }
        return sb;
    }

    public void b(int i) {
        this.i = i;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        this.h = i;
    }

    @Override // android.os.Parcelable
    @Deprecated
    public int describeContents() {
        return 0;
    }

    public h e() {
        return this.a.get(0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.a.equals(cVar.a)) {
            return false;
        }
        if (r) {
            return a().equals(cVar.a());
        }
        return true;
    }

    public h f() {
        return this.a.get(1);
    }

    public h g() {
        return this.a.get(2);
    }

    public int h() {
        return this.e;
    }

    public int hashCode() {
        StringBuilder sbN = n();
        if (r) {
            sbN.append(this.g);
        }
        return sbN.toString().hashCode();
    }

    public int i() {
        return this.m;
    }

    public boolean j() {
        return this.a.size() == 0 && this.b.size() != 0;
    }

    public boolean k() {
        return this.p;
    }

    public String toString() {
        return n().toString();
    }

    @Override // android.os.Parcelable
    @Deprecated
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.size());
        Iterator<h> it = this.a.iterator();
        while (it.hasNext()) {
            h next = it.next();
            parcel.writeString(next == null ? null : next.toString());
        }
        parcel.writeDouble(c());
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.k);
        parcel.writeInt(this.m);
        parcel.writeInt(this.b.size());
        Iterator<Long> it2 = this.b.iterator();
        while (it2.hasNext()) {
            parcel.writeLong(it2.next().longValue());
        }
        parcel.writeInt(this.c.size());
        Iterator<Long> it3 = this.c.iterator();
        while (it3.hasNext()) {
            parcel.writeLong(it3.next().longValue());
        }
        parcel.writeInt(this.l);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.j);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
    }

    public static void a(boolean z) {
        r = z;
    }

    public List<Long> b() {
        return this.b.getClass().isInstance(q) ? this.b : Collections.unmodifiableList(this.b);
    }

    public double c() {
        if (this.d == null) {
            double dDoubleValue = this.e;
            Double d = this.j;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                com.finogeeks.mop.externallib.altbeacon.beacon.o.d.a("Beacon", "Not using running average RSSI because it is null", new Object[0]);
            }
            this.d = a(this.f, dDoubleValue);
        }
        return this.d.doubleValue();
    }

    public List<Long> d() {
        return this.c.getClass().isInstance(q) ? this.c : Collections.unmodifiableList(this.c);
    }

    public void a(double d) {
        this.j = Double.valueOf(d);
        this.d = null;
    }

    public h a(int i) {
        return this.a.get(i);
    }

    public void a(List<Long> list) {
        this.c = list;
    }

    public String a() {
        return this.g;
    }

    protected static Double a(int i, double d) {
        if (l() != null) {
            return Double.valueOf(l().a(i, d));
        }
        com.finogeeks.mop.externallib.altbeacon.beacon.o.d.b("Beacon", "Distance calculator not set.  Distance will bet set to -1", new Object[0]);
        return Double.valueOf(-1.0d);
    }

    protected c() {
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.m = -1;
        this.p = false;
        this.a = new ArrayList(1);
        this.b = new ArrayList(1);
        this.c = new ArrayList(1);
    }
}
