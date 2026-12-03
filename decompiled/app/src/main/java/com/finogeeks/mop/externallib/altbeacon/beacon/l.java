package com.finogeeks.mop.externallib.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Region.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements Parcelable, Serializable {
    protected final List<h> a;
    protected final String b;
    protected final String c;
    private static final Pattern d = Pattern.compile("^[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}\\:[0-9A-Fa-f]{2}$");
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: compiled from: Region.java */
    static class a implements Parcelable.Creator<l> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public l[] newArray(int i) {
            return new l[i];
        }
    }

    public l(String str, List<h> list) {
        this(str, list, null);
    }

    public h a(int i) {
        if (this.a.size() > i) {
            return this.a.get(i);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return ((l) obj).c.equals(this.c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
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
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.b);
        parcel.writeInt(this.a.size());
        for (h hVar : this.a) {
            if (hVar != null) {
                parcel.writeString(hVar.toString());
            } else {
                parcel.writeString(null);
            }
        }
    }

    public l(String str, List<h> list, String str2) {
        a(str2);
        this.a = new ArrayList(list);
        this.c = str;
        this.b = str2;
        if (str == null) {
            throw new NullPointerException("uniqueId may not be null");
        }
    }

    public String a() {
        return this.c;
    }

    @Deprecated
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public l m230clone() {
        return new l(this.c, this.a, this.b);
    }

    public boolean a(c cVar) {
        int size = this.a.size();
        while (true) {
            size--;
            if (size >= 0) {
                h hVar = this.a.get(size);
                h hVarA = size < cVar.a.size() ? cVar.a(size) : null;
                if ((hVarA == null && hVar != null) || (hVarA != null && hVar != null && !hVar.equals(hVarA))) {
                    return false;
                }
            } else {
                String str = this.b;
                return str == null || str.equalsIgnoreCase(cVar.g);
            }
        }
    }

    protected l(Parcel parcel) {
        this.c = parcel.readString();
        this.b = parcel.readString();
        int i = parcel.readInt();
        this.a = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string == null) {
                this.a.add(null);
            } else {
                this.a.add(h.a(string));
            }
        }
    }

    public boolean a(l lVar) {
        if (lVar.a.size() != this.a.size()) {
            return false;
        }
        for (int i = 0; i < lVar.a.size(); i++) {
            if (lVar.a(i) == null && a(i) != null) {
                return false;
            }
            if (lVar.a(i) != null && a(i) == null) {
                return false;
            }
            if ((lVar.a(i) != null || a(i) != null) && !lVar.a(i).equals(a(i))) {
                return false;
            }
        }
        return true;
    }

    private void a(String str) {
        if (str == null || d.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("Invalid mac address: '" + str + "' Must be 6 hex bytes separated by colons.");
    }
}
