package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UnzipUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
final class k1 {
    private boolean a;
    private final String b;
    private final String c;
    private final String d;
    private final Map<String, String> e;
    private final List<String> f;
    private final i1 g;

    public k1(String str, String str2, String str3, Map<String, String> map, List<String> list, i1 i1Var) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = map;
        this.f = list;
        this.g = i1Var;
    }

    private final void a() {
        List<k1> list;
        if (this.a) {
            String string = toString();
            synchronized (l1.d) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) l1.f().get(string);
                list = copyOnWriteArrayList != null ? CollectionsKt.toList(copyOnWriteArrayList) : null;
            }
            if (list != null) {
                for (k1 k1Var : list) {
                    try {
                        FLog.d$default("UnzipUtils", "unzip onSuccess " + k1Var + ", tasks:" + l1.f().size(), null, 4, null);
                        i1 i1Var = k1Var.g;
                        if (i1Var != null) {
                            i1Var.onSuccess();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FLog.e$default("UnzipUtils", "unzip onSuccess callback error:" + e + ", " + k1Var + ", tasks:" + l1.f().size(), null, 4, null);
                    }
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(k1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.utils.UnZipTask");
        }
        k1 k1Var = (k1) obj;
        return ((Intrinsics.areEqual(this.b, k1Var.b) ^ true) || (Intrinsics.areEqual(this.c, k1Var.c) ^ true) || (Intrinsics.areEqual(this.d, k1Var.d) ^ true) || (Intrinsics.areEqual(this.e, k1Var.e) ^ true) || (Intrinsics.areEqual(this.f, k1Var.f) ^ true)) ? false : true;
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Map<String, String> map = this.e;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        List<String> list = this.f;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        i1 i1Var = this.g;
        return iHashCode5 + (i1Var != null ? i1Var.hashCode() : 0);
    }

    public String toString() {
        return "UnZipTask(path=" + this.b + ", dstPath=" + this.c + ", psd=" + this.d + g4.l;
    }

    public /* synthetic */ k1(String str, String str2, String str3, Map map, List list, i1 i1Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : i1Var);
    }

    private final void a(String str) {
        List<k1> list;
        if (this.a) {
            String string = toString();
            synchronized (l1.d) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) l1.f().get(string);
                list = copyOnWriteArrayList != null ? CollectionsKt.toList(copyOnWriteArrayList) : null;
            }
            if (list != null) {
                for (k1 k1Var : list) {
                    try {
                        FLog.d$default("UnzipUtils", "unzip onFailure " + k1Var + ", tasks:" + l1.f().size(), null, 4, null);
                        i1 i1Var = k1Var.g;
                        if (i1Var != null) {
                            i1Var.onFailure(str);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FLog.e$default("UnzipUtils", "unzip onFailure callback error:" + e + ", " + k1Var + ", tasks:" + l1.f().size(), null, 4, null);
                    }
                }
            }
        }
    }

    public final boolean a(boolean z) {
        ArrayList arrayList;
        this.a = z;
        String str = this.b;
        if (str == null || StringsKt.isBlank(str)) {
            FLog.e$default("UnzipUtils", "unzip file path is " + this.b + ", " + this, null, 4, null);
            StringBuilder sb = new StringBuilder("unzip file path is ");
            sb.append(this.b);
            a(sb.toString());
            return false;
        }
        String str2 = this.c;
        if (str2 == null || StringsKt.isBlank(str2)) {
            FLog.e$default("UnzipUtils", "unzip dst path is " + this.c + ", " + this, null, 4, null);
            StringBuilder sb2 = new StringBuilder("unzip dst path is ");
            sb2.append(this.c);
            a(sb2.toString());
            return false;
        }
        if (!new File(this.b).exists()) {
            FLog.e$default("UnzipUtils", "unzip file does not exist, " + this, null, 4, null);
            a("unzip file does not exist");
            return false;
        }
        if (z) {
            FLog.d$default("UnzipUtils", "unzip start, " + this + ", tasks:" + l1.f().size(), null, 4, null);
        } else {
            FLog.d$default("UnzipUtils", "unzip start, " + this, null, 4, null);
        }
        if (f1.b()) {
            if (z) {
                FLog.e$default("UnzipUtils", "unzip should not in main thread!!! " + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.e$default("UnzipUtils", "unzip should not in main thread!!! " + this, null, 4, null);
            }
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.finogeeks.lib.applet.f.f.a aVar = new com.finogeeks.lib.applet.f.f.a(this.b);
            if (aVar.a() && this.d != null) {
                if (z) {
                    FLog.d$default("UnzipUtils", "unzip is encrypted, " + this + ", tasks:" + l1.f().size(), null, 4, null);
                } else {
                    FLog.d$default("UnzipUtils", "unzip is encrypted, " + this, null, 4, null);
                }
                String str3 = this.d;
                if (str3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                char[] charArray = str3.toCharArray();
                Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
                aVar.a(charArray);
            } else if (z) {
                FLog.d$default("UnzipUtils", "unzip not encrypted, " + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.d$default("UnzipUtils", "unzip not encrypted, " + this, null, 4, null);
            }
            Map<String, String> map = this.e;
            if (map != null) {
                arrayList = null;
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    com.finogeeks.lib.applet.f.f.f.j jVarA = aVar.a(entry.getKey());
                    if (jVarA != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        if (arrayList == null) {
                            Intrinsics.throwNpe();
                        }
                        String strJ = jVarA.j();
                        Intrinsics.checkExpressionValueIsNotNull(strJ, "fileHeader.fileName");
                        arrayList.add(strJ);
                        aVar.a(entry.getKey(), this.c, entry.getValue(), this.f);
                    }
                }
            } else {
                arrayList = null;
            }
            aVar.a(this.c, arrayList, this.f);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z) {
                FLog.d$default("UnzipUtils", "unzip cost time:" + jCurrentTimeMillis2 + ", " + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.d$default("UnzipUtils", "unzip cost time:" + jCurrentTimeMillis2 + ", " + this, null, 4, null);
            }
            a();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (z) {
                FLog.e$default("UnzipUtils", "unzip error:" + e.getLocalizedMessage() + ' ' + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.e$default("UnzipUtils", "unzip error:" + e.getLocalizedMessage() + ' ' + this, null, 4, null);
            }
            a(e.getLocalizedMessage());
            return false;
        }
    }
}
