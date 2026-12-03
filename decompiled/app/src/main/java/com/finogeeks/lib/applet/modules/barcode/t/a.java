package com.finogeeks.lib.applet.modules.barcode.t;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: AutoFocusManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final Collection<String> h;
    private boolean a;
    private boolean b;
    private final boolean c;
    private final Camera d;
    private final Handler e;
    private final Handler.Callback f;
    private final Camera.AutoFocusCallback g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.t.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoFocusManager.java */
    class C0153a implements Handler.Callback {
        C0153a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            a.this.e();
            return true;
        }
    }

    /* JADX INFO: compiled from: AutoFocusManager.java */
    class b implements Camera.AutoFocusCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.t.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoFocusManager.java */
        class RunnableC0154a implements Runnable {
            RunnableC0154a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b = false;
                a.this.c();
            }
        }

        b() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            a.this.e.post(new RunnableC0154a());
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public a(Camera camera, f fVar) {
        C0153a c0153a = new C0153a();
        this.f = c0153a;
        this.g = new b();
        this.e = new Handler(c0153a);
        this.d = camera;
        this.c = fVar.c() && h.contains(camera.getParameters().getFocusMode());
        a();
    }

    private void d() {
        this.e.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!this.c || this.a || this.b) {
            return;
        }
        try {
            this.d.autoFocus(this.g);
            this.b = true;
        } catch (RuntimeException e) {
            FLog.w("AutoFocusManager", "Unexpected exception while focusing", e);
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (!this.a && !this.e.hasMessages(1)) {
            Handler handler = this.e;
            handler.sendMessageDelayed(handler.obtainMessage(1), 2000L);
        }
    }

    public void b() {
        this.a = true;
        this.b = false;
        d();
        if (this.c) {
            try {
                this.d.cancelAutoFocus();
            } catch (RuntimeException e) {
                FLog.w("AutoFocusManager", "Unexpected exception while cancelling focusing", e);
            }
        }
    }

    public void a() {
        this.a = false;
        e();
    }
}
