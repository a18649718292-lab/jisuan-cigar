package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c;

import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: AACEncodeThread.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Thread {
    private static final String k = "a";
    private File b;
    private FileOutputStream c;
    private d d;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.b e;
    private int f;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a i;
    private List<c> a = Collections.synchronizedList(new LinkedList());
    private volatile boolean g = false;
    private volatile boolean h = true;
    private Handler j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AACEncodeThread.java */
    class C0228a implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.b.a {
        C0228a() {
        }

        @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.b.a
        public void a(byte[] bArr) {
            try {
                a.this.c.write(bArr);
                a.this.a(bArr);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: AACEncodeThread.java */
    class b implements Runnable {
        final /* synthetic */ byte[] a;

        b(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.i != null) {
                a.this.i.a(this.a);
            }
        }
    }

    /* JADX INFO: compiled from: AACEncodeThread.java */
    public static class c {
        private byte[] a;
        private int b;

        public c(byte[] bArr, int i) {
            this.a = (byte[]) bArr.clone();
            this.b = i;
        }

        byte[] a() {
            return this.a;
        }

        int b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: AACEncodeThread.java */
    public interface d {
        void a();
    }

    public a(File file, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar) {
        this.b = file;
        int iJ = aVar.j();
        this.f = iJ;
        com.finogeeks.mop.plugins.a.a.a.c.e(k, "in_sampleRate:%s，getChannelCount:%s ，out_sampleRate：%s 位宽： %s,", Integer.valueOf(iJ), Integer.valueOf(aVar.c()), Integer.valueOf(this.f), Integer.valueOf(aVar.h()));
        this.e = new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.b(this.f, aVar.c(), new C0228a());
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.c = new FileOutputStream(this.b);
            while (this.h) {
                c cVarB = b();
                com.finogeeks.mop.plugins.a.a.a.c.d(k, "处理数据：%s", cVarB == null ? "null" : Integer.valueOf(cVarB.b()));
                b(cVarB);
            }
        } catch (FileNotFoundException e) {
            com.finogeeks.mop.plugins.a.a.a.c.a(e, k, e.getMessage(), new Object[0]);
        }
    }

    private c b() {
        while (true) {
            List<c> list = this.a;
            if (list != null && list.size() != 0) {
                return this.a.remove(0);
            }
            try {
                if (this.g) {
                    a();
                }
                synchronized (this) {
                    try {
                        wait();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                com.finogeeks.mop.plugins.a.a.a.c.a(e, k, e.getMessage(), new Object[0]);
            }
        }
    }

    public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a aVar) {
        this.i = aVar;
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.a.add(cVar);
            synchronized (this) {
                notify();
            }
        }
    }

    public void a(d dVar) {
        this.d = dVar;
        this.g = true;
        synchronized (this) {
            notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        this.j.post(new b(bArr));
    }

    private void a() {
        this.h = false;
        try {
            this.c.close();
        } catch (IOException e) {
            com.finogeeks.mop.plugins.a.a.a.c.b(k, e.getMessage(), new Object[0]);
        }
        com.finogeeks.mop.plugins.a.a.a.c.a(k, "转换结束 :%s", Long.valueOf(this.b.length()));
        d dVar = this.d;
        if (dVar != null) {
            dVar.a();
        }
    }

    private void b(c cVar) {
        if (cVar == null) {
            return;
        }
        byte[] bArrA = cVar.a();
        if (cVar.b() > 0) {
            this.e.a(bArrA, this.f);
        }
    }
}
