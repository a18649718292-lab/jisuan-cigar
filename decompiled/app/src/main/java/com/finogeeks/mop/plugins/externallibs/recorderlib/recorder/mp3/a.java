package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3;

import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: Mp3EncodeThread.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Thread {
    private static final String k = "a";
    private File b;
    private FileOutputStream c;
    private byte[] d;
    private c e;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a h;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a i;
    private List<b> a = Collections.synchronizedList(new LinkedList());
    private volatile boolean f = false;
    private volatile boolean g = true;
    private Handler j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Mp3EncodeThread.java */
    class RunnableC0230a implements Runnable {
        final /* synthetic */ byte[] a;

        RunnableC0230a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.i != null) {
                a.this.i.a(this.a);
            }
        }
    }

    /* JADX INFO: compiled from: Mp3EncodeThread.java */
    public static class b {
        private short[] a;
        private int b;

        public b(short[] sArr, int i) {
            this.a = (short[]) sArr.clone();
            this.b = i;
        }

        short[] a() {
            return this.a;
        }

        int b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: Mp3EncodeThread.java */
    public interface c {
        void a();
    }

    public a(File file, int i, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar) {
        this.b = file;
        this.d = new byte[(int) ((((double) (i * 2)) * 1.25d) + 7200.0d)];
        int iJ = aVar.j();
        this.h = aVar;
        com.finogeeks.mop.plugins.a.a.a.c.e(k, "in_sampleRate:%s，getChannelCount:%s ，out_sampleRate：%s 位宽： %s,", Integer.valueOf(iJ), Integer.valueOf(aVar.c()), Integer.valueOf(iJ), Integer.valueOf(aVar.h()));
        Mp3Encoder.a(iJ, aVar.c(), iJ, aVar.h());
    }

    private b b() {
        while (true) {
            List<b> list = this.a;
            if (list != null && list.size() != 0) {
                return this.a.remove(0);
            }
            try {
                if (this.f) {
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

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.c = new FileOutputStream(this.b);
            while (this.g) {
                b bVarB = b();
                com.finogeeks.mop.plugins.a.a.a.c.d(k, "处理数据：%s", bVarB == null ? "null" : Integer.valueOf(bVarB.b()));
                b(bVarB);
            }
        } catch (FileNotFoundException e) {
            com.finogeeks.mop.plugins.a.a.a.c.a(e, k, e.getMessage(), new Object[0]);
        }
    }

    public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a aVar) {
        this.i = aVar;
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.a.add(bVar);
            synchronized (this) {
                notify();
            }
        }
    }

    public void a(c cVar) {
        this.e = cVar;
        this.f = true;
        synchronized (this) {
            notify();
        }
    }

    private void a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.j.post(new RunnableC0230a(bArr2));
    }

    private void a() {
        this.g = false;
        int iFlush = Mp3Encoder.flush(this.d);
        if (iFlush > 0) {
            try {
                this.c.write(this.d, 0, iFlush);
                this.c.close();
                a(this.d, iFlush);
            } catch (IOException e) {
                com.finogeeks.mop.plugins.a.a.a.c.b(k, e.getMessage(), new Object[0]);
            }
        }
        com.finogeeks.mop.plugins.a.a.a.c.a(k, "转换结束 :%s", Long.valueOf(this.b.length()));
        c cVar = this.e;
        if (cVar != null) {
            cVar.a();
        }
    }

    private void b(b bVar) {
        int iEncodeInterleaved;
        if (bVar == null) {
            return;
        }
        short[] sArrA = bVar.a();
        int iB = bVar.b();
        if (iB > 0) {
            if (this.h.b() == 16) {
                iEncodeInterleaved = Mp3Encoder.encode(sArrA, sArrA, iB, this.d);
            } else {
                iEncodeInterleaved = Mp3Encoder.encodeInterleaved(sArrA, iB / 2, this.d);
            }
            if (iEncodeInterleaved < 0) {
                com.finogeeks.mop.plugins.a.a.a.c.b(k, "Lame encoded size: " + iEncodeInterleaved, new Object[0]);
            }
            try {
                this.c.write(this.d, 0, iEncodeInterleaved);
                a(this.d, iEncodeInterleaved);
            } catch (IOException e) {
                com.finogeeks.mop.plugins.a.a.a.c.a(e, k, "Unable to write to file", new Object[0]);
            }
        }
    }
}
