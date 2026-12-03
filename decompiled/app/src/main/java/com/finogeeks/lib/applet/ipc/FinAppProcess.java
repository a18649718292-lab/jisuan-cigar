package com.finogeeks.lib.applet.ipc;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.finogeeks.lib.applet.utils.p0;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppProcess.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0002HIB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0081\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00104\u001a\u00020\u0012HÆ\u0003J\t\u00105\u001a\u00020\u0017HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\t\u0010;\u001a\u00020\tHÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J£\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\b\u0010?\u001a\u00020\u0006H\u0016J\u0013\u0010@\u001a\u00020\u00122\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\u0006HÖ\u0001J\t\u0010D\u001a\u00020\tHÖ\u0001J\u0018\u0010E\u001a\u00020F2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u0006H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010$R\u001a\u0010\u0015\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010%\"\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010%R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-¨\u0006J"}, d2 = {"Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "processId", "", "taskId", "activityName", "", "codeId", "appId", "appType", "appVersion", "appMd5", "finStoreName", "frameworkVersion", "isSingleTask", "", "isSingleProcess", "fromAppId", "isRunningBackgroundTasks", "launchTime", "", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZJ)V", "getActivityName", "()Ljava/lang/String;", "getAppId", "getAppMd5", "getAppType", "getAppVersion", "getCodeId", "getFinStoreName", "getFrameworkVersion", "getFromAppId", "setFromAppId", "(Ljava/lang/String;)V", "()Z", "setRunningBackgroundTasks", "(Z)V", "getLaunchTime", "()J", "setLaunchTime", "(J)V", "getProcessId", "()I", "getTaskId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "ReleasedPriorityComparator", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinAppProcess implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int b;
    private final int c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final boolean l;
    private final boolean m;
    private String n;
    private boolean o;
    private long p;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FinAppProcess.kt */
    public static final class Companion implements Parcelable.Creator<FinAppProcess> {
        private Companion() {
        }

        public final boolean a(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return a(p0.a(context));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String str) {
            return str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) ":FinApp", false, 2, (Object) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FinAppProcess createFromParcel(Parcel parcel) {
            Intrinsics.checkParameterIsNotNull(parcel, "parcel");
            return new FinAppProcess(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FinAppProcess[] newArray(int i) {
            return new FinAppProcess[i];
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.d$b */
    /* JADX INFO: compiled from: FinAppProcess.kt */
    public static final class b implements Comparator<FinAppProcess> {
        private final List<String> b;

        public b(List<String> fromAppIds) {
            Intrinsics.checkParameterIsNotNull(fromAppIds, "fromAppIds");
            this.b = fromAppIds;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(FinAppProcess process1, FinAppProcess process2) {
            Intrinsics.checkParameterIsNotNull(process1, "process1");
            Intrinsics.checkParameterIsNotNull(process2, "process2");
            if (Intrinsics.areEqual(process1, process2)) {
                return 0;
            }
            boolean z = process1.getO() || this.b.contains(process1.getF());
            boolean z2 = process2.getO() || this.b.contains(process2.getF());
            if (z && !z2) {
                return -1;
            }
            if (z || !z2) {
                return (int) (process2.getP() - process1.getP());
            }
            return 1;
        }
    }

    public FinAppProcess(int i, int i2, String activityName, String str, String appId, String appType, String appVersion, String appMd5, String finStoreName, String frameworkVersion, boolean z, boolean z2, String str2, boolean z3, long j) {
        Intrinsics.checkParameterIsNotNull(activityName, "activityName");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
        Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
        Intrinsics.checkParameterIsNotNull(finStoreName, "finStoreName");
        Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
        this.b = i;
        this.c = i2;
        this.d = activityName;
        this.e = str;
        this.f = appId;
        this.g = appType;
        this.h = appVersion;
        this.i = appMd5;
        this.j = finStoreName;
        this.k = frameworkVersion;
        this.l = z;
        this.m = z2;
        this.n = str2;
        this.o = z3;
        this.p = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getG() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinAppProcess)) {
            return false;
        }
        FinAppProcess finAppProcess = (FinAppProcess) other;
        return this.b == finAppProcess.b && this.c == finAppProcess.c && Intrinsics.areEqual(this.d, finAppProcess.d) && Intrinsics.areEqual(this.e, finAppProcess.e) && Intrinsics.areEqual(this.f, finAppProcess.f) && Intrinsics.areEqual(this.g, finAppProcess.g) && Intrinsics.areEqual(this.h, finAppProcess.h) && Intrinsics.areEqual(this.i, finAppProcess.i) && Intrinsics.areEqual(this.j, finAppProcess.j) && Intrinsics.areEqual(this.k, finAppProcess.k) && this.l == finAppProcess.l && this.m == finAppProcess.m && Intrinsics.areEqual(this.n, finAppProcess.n) && this.o == finAppProcess.o && this.p == finAppProcess.p;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26, types: [int] */
    /* JADX WARN: Type inference failed for: r1v28, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int i = ((this.b * 31) + this.c) * 31;
        String str = this.d;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.i;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.j;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.k;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z = this.l;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i2 = (iHashCode8 + r1) * 31;
        boolean z2 = this.m;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (i2 + r2) * 31;
        String str9 = this.n;
        int iHashCode9 = (i3 + (str9 != null ? str9.hashCode() : 0)) * 31;
        boolean z3 = this.o;
        ?? r3 = z3 ? 1 : z3;
        long j = this.p;
        return ((iHashCode9 + r3) * 31) + ((int) (j ^ (j >>> 32)));
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    public String toString() {
        return "FinAppProcess(processId=" + this.b + ", taskId=" + this.c + ", activityName=" + this.d + ", codeId=" + this.e + ", appId=" + this.f + ", appType=" + this.g + ", appVersion=" + this.h + ", appMd5=" + this.i + ", finStoreName=" + this.j + ", frameworkVersion=" + this.k + ", isSingleTask=" + this.l + ", isSingleProcess=" + this.m + ", fromAppId=" + this.n + ", isRunningBackgroundTasks=" + this.o + ", launchTime=" + this.p + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeString(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.p);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FinAppProcess(Parcel parcel) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "parcel.readString()!!");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        if (string3 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string3, "parcel.readString()!!");
        String string4 = parcel.readString();
        if (string4 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string4, "parcel.readString()!!");
        String string5 = parcel.readString();
        if (string5 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string5, "parcel.readString()!!");
        String string6 = parcel.readString();
        if (string6 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string6, "parcel.readString()!!");
        String string7 = parcel.readString();
        if (string7 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string7, "parcel.readString()!!");
        String string8 = parcel.readString();
        if (string8 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(string8, "parcel.readString()!!");
        this(i, i2, string, string2, string3, string4, string5, string6, string7, string8, parcel.readByte() != 0, parcel.readByte() != 0, parcel.readString(), parcel.readByte() != 0, parcel.readLong());
    }

    public final void a(String str) {
        this.n = str;
    }
}
