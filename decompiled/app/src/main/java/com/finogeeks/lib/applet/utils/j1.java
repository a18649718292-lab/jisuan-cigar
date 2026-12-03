package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UnzipUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
final class j1 {
    private boolean a;
    private final String b;
    private final String c;
    private final i1 d;

    public j1(String str, String str2, i1 i1Var) {
        this.b = str;
        this.c = str2;
        this.d = i1Var;
    }

    private final void b() {
        List<j1> list;
        if (this.a) {
            String strA = a();
            synchronized (l1.e) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) l1.e().get(strA);
                list = copyOnWriteArrayList != null ? CollectionsKt.toList(copyOnWriteArrayList) : null;
            }
            if (list != null) {
                for (j1 j1Var : list) {
                    try {
                        FLog.d$default("UnzipUtils", "unzip ftpkg.z onSuccess " + j1Var + ", tasks:" + l1.e().size(), null, 4, null);
                        i1 i1Var = j1Var.d;
                        if (i1Var != null) {
                            i1Var.onSuccess();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FLog.e$default("UnzipUtils", "unzip ftpkg.z onSuccess callback error:" + e + ", " + j1Var + ", tasks:" + l1.e().size(), null, 4, null);
                    }
                }
            }
        }
    }

    public final String a() {
        return "UnZipFtpkgzTask(path=" + this.b + ", dstPath=" + this.c + g4.l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return ((Intrinsics.areEqual(this.b, j1Var.b) ^ true) || (Intrinsics.areEqual(this.c, j1Var.c) ^ true)) ? false : true;
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    private final void a(String str) {
        List<j1> list;
        if (this.a) {
            String strA = a();
            synchronized (l1.e) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) l1.e().get(strA);
                list = copyOnWriteArrayList != null ? CollectionsKt.toList(copyOnWriteArrayList) : null;
            }
            if (list != null) {
                for (j1 j1Var : list) {
                    try {
                        FLog.d$default("UnzipUtils", "unzip ftpkg.z onFailure " + j1Var + ", tasks:" + l1.e().size(), null, 4, null);
                        i1 i1Var = j1Var.d;
                        if (i1Var != null) {
                            i1Var.onFailure(str);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FLog.e$default("UnzipUtils", "unzip ftpkg.z onFailure callback error:" + e + ", " + j1Var + ", tasks:" + l1.e().size(), null, 4, null);
                    }
                }
            }
        }
    }

    public final boolean a(boolean z) {
        this.a = z;
        String str = this.b;
        if (str == null || StringsKt.isBlank(str)) {
            FLog.e$default("UnzipUtils", "unzip ftpkg.z file path is " + this.b + ", " + this, null, 4, null);
            StringBuilder sb = new StringBuilder("unzip ftpkg.z file path is ");
            sb.append(this.b);
            a(sb.toString());
            return false;
        }
        String str2 = this.c;
        if (str2 == null || StringsKt.isBlank(str2)) {
            FLog.e$default("UnzipUtils", "unzip ftpkg.z dst path is " + this.c + ", " + this, null, 4, null);
            StringBuilder sb2 = new StringBuilder("unzip ftpkg.z dst path is ");
            sb2.append(this.c);
            a(sb2.toString());
            return false;
        }
        File file = new File(this.b);
        if (!file.exists()) {
            FLog.e$default("UnzipUtils", "unzip ftpkg.z file does not exist, " + this, null, 4, null);
            a("unzip ftpkg.z file does not exist");
            return false;
        }
        if (z) {
            FLog.d$default("UnzipUtils", "unzip ftpkg.z start, " + this + ", tasks:" + l1.e().size(), null, 4, null);
        } else {
            FLog.d$default("UnzipUtils", "unzip ftpkg.z start, " + this, null, 4, null);
        }
        if (f1.b()) {
            if (z) {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z should not in main thread!!! " + this + ", tasks:" + l1.e().size(), null, 4, null);
            } else {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z should not in main thread!!! " + this, null, 4, null);
            }
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file2 = new File(this.c);
            if (com.finogeeks.lib.applet.m.a.a.b().makeDecompress(file.getAbsolutePath(), file2.getAbsolutePath()) == 0) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (z) {
                    FLog.d$default("UnzipUtils", "unzip ftpkg.z cost time:" + jCurrentTimeMillis2 + ", " + file.getName() + ", tasks:" + l1.e().size(), null, 4, null);
                } else {
                    FLog.d$default("UnzipUtils", "unzip ftpkg.z cost time:" + jCurrentTimeMillis2 + ", " + file.getName(), null, 4, null);
                }
                b();
                return true;
            }
            file2.delete();
            if (z) {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z fail " + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z fail " + this, null, 4, null);
            }
            a("unzip ftpkg.z fail");
            return false;
        } catch (Exception e) {
            if (z) {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z error:" + e.getLocalizedMessage() + ' ' + this + ", tasks:" + l1.f().size(), null, 4, null);
            } else {
                FLog.e$default("UnzipUtils", "unzip ftpkg.z error:" + e.getLocalizedMessage() + ' ' + this, null, 4, null);
            }
            a(e.getLocalizedMessage());
            return false;
        }
    }
}
