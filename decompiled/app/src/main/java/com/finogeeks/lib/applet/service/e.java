package com.finogeeks.lib.applet.service;

import android.webkit.ValueCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceInjectPackageJsRecord.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private final String a;
    private final List<String> b;
    private final ValueCallback<String> c;

    public e(String key, List<String> packageJSs, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(packageJSs, "packageJSs");
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        this.a = key;
        this.b = packageJSs;
        this.c = valueCallback;
    }

    public final List<String> a() {
        return this.b;
    }

    public final ValueCallback<String> b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.a, eVar.a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        ValueCallback<String> valueCallback = this.c;
        return iHashCode2 + (valueCallback != null ? valueCallback.hashCode() : 0);
    }

    public String toString() {
        return "ServiceInjectPackageJSRecord(key=" + this.a + ", packageJSs=" + this.b + ", valueCallback=" + this.c + ")";
    }
}
