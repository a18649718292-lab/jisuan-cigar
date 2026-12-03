package com.finogeeks.mop.externallib.altbeacon.beacon.n;

import android.content.Context;
import android.os.AsyncTask;
import android.provider.Settings;

/* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends AsyncTask<Void, Void, Void> {
    private Context a;
    private d b;
    private a c;

    /* JADX INFO: compiled from: ModelSpecificDistanceUpdater.java */
    interface a {
        void a(String str, Exception exc, int i);
    }

    public f(Context context, String str, a aVar) {
        this.a = context;
        this.b = new d(str, d());
        this.c = aVar;
    }

    private String b() {
        return com.finogeeks.mop.externallib.altbeacon.beacon.n.a.e().toString();
    }

    private String c() {
        return this.a.getPackageName();
    }

    private String d() {
        return "Android Beacon Library;" + e() + ";" + c() + ";" + a() + ";" + b();
    }

    private String e() {
        return "2.54.3";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        this.b.d();
        a aVar = this.c;
        if (aVar == null) {
            return null;
        }
        aVar.a(this.b.c(), this.b.a(), this.b.b());
        return null;
    }

    private String a() {
        return Settings.Secure.getString(this.a.getContentResolver(), "android_id");
    }
}
