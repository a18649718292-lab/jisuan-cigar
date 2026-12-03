package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.finogeeks.mop.plugins.a.a.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class RecordService extends Service {
    private static final String a = "RecordService";
    private static a b = new a();

    private void a(String str) {
        c.d(a, "doStartRecording path: %s", str);
        b.f().a(str, b);
    }

    private void b() {
        c.d(a, "doResumeRecording", new Object[0]);
        b.f().c();
    }

    private void c() throws Throwable {
        c.d(a, "doStopRecording", new Object[0]);
        b.f().d();
        stopSelf();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws Throwable {
        if (intent == null) {
            return super.onStartCommand(intent, i, i2);
        }
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey("action_type")) {
            return super.onStartCommand(intent, i, i2);
        }
        int i3 = extras.getInt("action_type", 0);
        if (i3 == 1) {
            a(extras.getString("path"));
        } else if (i3 == 2) {
            c();
        } else if (i3 == 3) {
            b();
        } else if (i3 == 4) {
            a();
        }
        return 1;
    }

    private void a() {
        c.d(a, "doResumeRecording", new Object[0]);
        b.f().b();
    }
}
