package com.finogeeks.mop.externallib.altbeacon.beacon.o;

import android.util.Log;

/* JADX INFO: compiled from: VerboseAndroidLogger.java */
/* JADX INFO: loaded from: classes2.dex */
final class g extends a {
    g() {
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void a(String str, String str2, Object... objArr) {
        Log.w(str, a(str2, objArr));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void b(String str, String str2, Object... objArr) {
        Log.i(str, a(str2, objArr));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void c(String str, String str2, Object... objArr) {
        Log.e(str, a(str2, objArr));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void d(String str, String str2, Object... objArr) {
        Log.d(str, a(str2, objArr));
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void a(Throwable th, String str, String str2, Object... objArr) {
        Log.w(str, a(str2, objArr), th);
    }

    @Override // com.finogeeks.mop.externallib.altbeacon.beacon.o.e
    public void b(Throwable th, String str, String str2, Object... objArr) {
        Log.e(str, a(str2, objArr), th);
    }
}
