package com.finogeeks.lib.applet.modules.barcode;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Result;

/* JADX INFO: compiled from: DecoderThread.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private final com.finogeeks.lib.applet.modules.barcode.t.c a;
    private HandlerThread b;
    private Handler c;
    private e d;
    private final Handler e;
    private Rect f;
    private boolean g = false;
    private final Object h = new Object();
    private final Handler.Callback i = new a();
    private final com.finogeeks.lib.applet.modules.barcode.t.k j = new b();

    /* JADX INFO: compiled from: DecoderThread.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1001) {
                h.this.b((r) message.obj);
                return true;
            }
            if (i != 1002) {
                return true;
            }
            h.this.c();
            return true;
        }
    }

    public h(com.finogeeks.lib.applet.modules.barcode.t.c cVar, e eVar, Handler handler) {
        s.a();
        this.a = cVar;
        this.d = eVar;
        this.e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.a.a(this.j);
    }

    public void b() {
        s.a();
        synchronized (this.h) {
            this.g = false;
            this.c.removeCallbacksAndMessages(null);
            this.b.quit();
        }
    }

    public void a(e eVar) {
        this.d = eVar;
    }

    public void a(Rect rect) {
        this.f = rect;
    }

    public void a() {
        s.a();
        HandlerThread handlerThread = new HandlerThread("DecoderThread");
        this.b = handlerThread;
        handlerThread.start();
        this.c = new Handler(this.b.getLooper(), this.i);
        this.g = true;
        c();
    }

    /* JADX INFO: compiled from: DecoderThread.java */
    class b implements com.finogeeks.lib.applet.modules.barcode.t.k {
        b() {
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.t.k
        public void a(r rVar) {
            synchronized (h.this.h) {
                if (h.this.g) {
                    h.this.c.obtainMessage(1001, rVar).sendToTarget();
                }
            }
        }

        @Override // com.finogeeks.lib.applet.modules.barcode.t.k
        public void a(Exception exc) {
            synchronized (h.this.h) {
                if (h.this.g) {
                    h.this.c.obtainMessage(1002).sendToTarget();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(r rVar) {
        rVar.a(this.f);
        LuminanceSource luminanceSourceA = a(rVar);
        Result resultA = luminanceSourceA != null ? this.d.a(luminanceSourceA) : null;
        if (resultA != null) {
            if (this.e != null) {
                Message messageObtain = Message.obtain(this.e, 1004, new com.finogeeks.lib.applet.modules.barcode.b(resultA, rVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.e;
            if (handler != null) {
                Message.obtain(handler, 1003).sendToTarget();
            }
        }
        if (this.e != null) {
            Message.obtain(this.e, 1005, com.finogeeks.lib.applet.modules.barcode.b.a(this.d.a(), rVar)).sendToTarget();
        }
        c();
    }

    protected LuminanceSource a(r rVar) {
        if (this.f == null) {
            return null;
        }
        return rVar.a();
    }
}
