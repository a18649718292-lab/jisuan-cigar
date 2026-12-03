package com.huawei.hms.scankit.p;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class u6 implements Parcelable {
    public static final Parcelable.Creator<u6> CREATOR = new a();
    private final float a;
    private final float b;
    private int c;
    private boolean d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + com.huawei.hms.network.embedded.g4.l;
    }

    public u6(float f, float f2) {
        this.c = 0;
        this.d = false;
        this.a = f;
        this.b = f2;
    }

    public final float b() {
        return this.a;
    }

    public final float c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u6)) {
            return false;
        }
        u6 u6Var = (u6) obj;
        return ((double) Math.abs(this.a - u6Var.a)) < 1.0E-4d && ((double) Math.abs(this.b - u6Var.b)) < 1.0E-4d;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public u6(float f, float f2, int i) {
        this.d = false;
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public u6(float f, float f2, boolean z) {
        this.c = 0;
        this.a = f;
        this.b = f2;
        this.d = z;
    }

    private static float a(u6 u6Var, u6 u6Var2, u6 u6Var3) {
        float f = u6Var2.a;
        float f2 = u6Var2.b;
        return ((u6Var3.a - f) * (u6Var.b - f2)) - ((u6Var3.b - f2) * (u6Var.a - f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u6[] newArray(int i) {
            return new u6[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u6 createFromParcel(Parcel parcel) {
            return new u6(parcel);
        }
    }

    public static float a(u6 u6Var, u6 u6Var2) {
        return s4.a(u6Var.a, u6Var.b, u6Var2.a, u6Var2.b);
    }

    protected u6(Parcel parcel) {
        this.c = 0;
        this.d = false;
        this.a = parcel.readFloat();
        this.b = parcel.readFloat();
    }

    public int a() {
        return this.c;
    }

    private static int[] a(float f, float f2, float f3) {
        int i = 1;
        int i2 = 0;
        int i3 = 2;
        if (f < f2 || f < f3) {
            if (f3 < f || f3 < f2) {
                i = 2;
                if (f > f) {
                    i3 = 1;
                }
            } else {
                i2 = f <= f2 ? 2 : 1;
            }
            i3 = 0;
        } else {
            i = 0;
            if (f2 > f3) {
                i2 = 2;
                i3 = 1;
            } else {
                i2 = 1;
            }
        }
        return new int[]{i, i2, i3};
    }

    public static void a(u6[] u6VarArr) {
        float fA = a(u6VarArr[0], u6VarArr[1]);
        float fA2 = a(u6VarArr[1], u6VarArr[2]);
        float fA3 = a(u6VarArr[0], u6VarArr[2]);
        int[] iArrA = a(fA2, fA, fA3);
        int i = iArrA[0];
        int i2 = iArrA[1];
        int i3 = iArrA[2];
        u6 u6Var = u6VarArr[i];
        u6 u6Var2 = u6VarArr[i2];
        u6 u6Var3 = u6VarArr[i3];
        float[] fArr = {fA2, fA3, fA};
        if (r3.j % 2 == 0) {
            float f = fArr[i2];
            float f2 = fArr[i];
        }
        if (a(u6Var2, u6Var, u6Var3) < 0.0f) {
            u6Var2 = u6Var3;
            u6Var3 = u6Var2;
        }
        u6VarArr[0] = u6Var2;
        u6VarArr[1] = u6Var;
        u6VarArr[2] = u6Var3;
    }
}
