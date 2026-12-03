package com.finogeeks.lib.applet.modules.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoSource.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> {
    private final String a;
    private final T b;

    public c(String type, T t) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.a = type;
        this.b = t;
    }

    public final T a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.a, cVar.a) && Intrinsics.areEqual(this.b, cVar.b);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t = this.b;
        return iHashCode + (t != null ? t.hashCode() : 0);
    }

    public String toString() {
        return "VideoSource(type=" + this.a + ", source=" + this.b + ")";
    }
}
