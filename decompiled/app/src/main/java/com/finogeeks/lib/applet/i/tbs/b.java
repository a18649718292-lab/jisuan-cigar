package com.finogeeks.lib.applet.i.tbs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TbsCoreDownloadInfoCache.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final String a;
    private final String b;

    public b(String url, String str) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.a = url;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TbsCoreDownloadInfoCache(url=" + this.a + ", eTag=" + this.b + ")";
    }
}
