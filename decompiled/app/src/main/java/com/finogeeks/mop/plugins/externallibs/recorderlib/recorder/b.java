package com.finogeeks.mop.plugins.externallibs.recorderlib.recorder;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: RecordHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String q = "b";
    private static volatile b r;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e b;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a c;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.d d;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.c e;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.b f;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a g;
    private h h;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a m;
    private com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a n;
    private long o;
    private Timer p;
    private volatile j a = j.IDLE;
    private Handler i = new Handler(Looper.getMainLooper());
    private File j = null;
    private File k = null;
    private List<File> l = new ArrayList();

    /* JADX INFO: compiled from: RecordHelper.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b.a(b.this.a);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RecordHelper.java */
    class RunnableC0227b implements Runnable {
        RunnableC0227b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.b != null) {
                b.this.b.a(j.FINISH);
            }
            if (b.this.e != null) {
                b.this.e.a(b.this.j, b.this.o);
            }
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    class c implements Runnable {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b.a(this.a);
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    class d implements Runnable {
        final /* synthetic */ byte[] a;

        d(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.c != null) {
                b.this.c.a(this.a);
            }
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    class e implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a.c {
        e() {
        }

        @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a.c
        public void a() {
            b.this.l();
            b.this.m = null;
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    class f implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a.d {
        f() {
        }

        @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a.d
        public void a() {
            b.this.l();
            b.this.n = null;
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    static /* synthetic */ class g {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.values().length];
            a = iArr;
            try {
                iArr[com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.AAC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.WAV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.PCM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    private class h extends Thread {
        private final AudioRecord a;
        private final int b;

        h() {
            int minBufferSize = AudioRecord.getMinBufferSize(b.this.g.j(), b.this.g.b(), b.this.g.e());
            this.b = minBufferSize;
            com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "record buffer size = %s", Integer.valueOf(minBufferSize));
            this.a = new AudioRecord(b.this.g.a(), b.this.g.j(), b.this.g.b(), b.this.g.e(), minBufferSize);
            if (b.this.g.f() == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3) {
                if (b.this.m == null) {
                    b.this.a(minBufferSize);
                    return;
                } else {
                    com.finogeeks.mop.plugins.a.a.a.c.b(b.q, "mp3EncodeThread != null, 请检查代码", new Object[0]);
                    return;
                }
            }
            if (b.this.g.f() == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.AAC) {
                if (b.this.n == null) {
                    b.this.h();
                } else {
                    com.finogeeks.mop.plugins.a.a.a.c.b(b.q, "aacEncodeThread != null, 请检查代码", new Object[0]);
                }
            }
        }

        private void a() {
            b.this.a = j.RECORDING;
            b.this.m();
            try {
                this.a.startRecording();
                int i = this.b;
                byte[] bArr = new byte[i];
                while (b.this.a == j.RECORDING) {
                    int i2 = this.a.read(bArr, 0, i);
                    if (b.this.n != null) {
                        b.this.n.a(new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a.c(bArr, i2));
                    }
                }
                this.a.stop();
            } catch (Exception e) {
                com.finogeeks.mop.plugins.a.a.a.c.a(e, b.q, e.getMessage(), new Object[0]);
                b.this.a("录音失败");
            }
            if (b.this.a == j.PAUSE) {
                com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "暂停", new Object[0]);
                return;
            }
            b.this.a = j.IDLE;
            b.this.m();
            b.this.o();
        }

        private void b() {
            b.this.a = j.RECORDING;
            b.this.m();
            try {
                this.a.startRecording();
                int i = this.b;
                short[] sArr = new short[i];
                while (b.this.a == j.RECORDING) {
                    int i2 = this.a.read(sArr, 0, i);
                    if (b.this.m != null) {
                        b.this.m.a(new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a.b(sArr, i2));
                    }
                }
                this.a.stop();
            } catch (Exception e) {
                com.finogeeks.mop.plugins.a.a.a.c.a(e, b.q, e.getMessage(), new Object[0]);
                b.this.a("录音失败");
            }
            if (b.this.a == j.PAUSE) {
                com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "暂停", new Object[0]);
                return;
            }
            b.this.a = j.IDLE;
            b.this.m();
            b.this.p();
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        private void c() throws Throwable {
            Throwable th;
            FileOutputStream fileOutputStream;
            b.this.a = j.RECORDING;
            b.this.m();
            com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "开始录制 Pcm", new Object[0]);
            j jVar = null;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(b.this.k);
                        try {
                            this.a.startRecording();
                            int i = this.b;
                            byte[] bArr = new byte[i];
                            while (b.this.a == j.RECORDING) {
                                int i2 = this.a.read(bArr, 0, i);
                                b.this.a(bArr);
                                fileOutputStream.write(bArr, 0, i2);
                                fileOutputStream.flush();
                            }
                            this.a.stop();
                            b.this.l.add(b.this.k);
                            if (b.this.a == j.STOP) {
                                b.this.i();
                            } else {
                                com.finogeeks.mop.plugins.a.a.a.c.c(b.q, "暂停！", new Object[0]);
                            }
                            fileOutputStream.close();
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream2 = fileOutputStream;
                            com.finogeeks.mop.plugins.a.a.a.c.a(e, b.q, e.getMessage(), new Object[0]);
                            b.this.a("录音失败");
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            jVar = b.this.a;
                            if (jVar != j.PAUSE) {
                                b.this.a = j.IDLE;
                                b.this.m();
                                com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "录音结束", new Object[0]);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileOutputStream != 0) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        j jVar2 = jVar;
                        th = th3;
                        fileOutputStream = jVar2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            jVar = b.this.a;
            if (jVar != j.PAUSE) {
                b.this.a = j.IDLE;
                b.this.m();
                com.finogeeks.mop.plugins.a.a.a.c.a(b.q, "录音结束", new Object[0]);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            super.run();
            int i = g.a[b.this.g.f().ordinal()];
            if (i == 1) {
                b();
            } else if (i != 2) {
                c();
            } else {
                a();
            }
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    private class i extends TimerTask {
        private i() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws Throwable {
            if (b.this.a != j.RECORDING) {
                return;
            }
            b.this.o += 100;
            if (b.this.o >= b.this.g.g()) {
                b.this.d();
            }
        }

        /* synthetic */ i(b bVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RecordHelper.java */
    public enum j {
        IDLE,
        RECORDING,
        PAUSE,
        STOP,
        FINISH
    }

    private b() {
    }

    public static b f() {
        if (r == null) {
            synchronized (b.class) {
                if (r == null) {
                    r = new b();
                }
            }
        }
        return r;
    }

    private String g() {
        String strI = this.g.i();
        if (!com.finogeeks.mop.plugins.a.a.a.b.a(strI)) {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "文件夹创建失败：%s", strI);
        }
        return String.format(Locale.getDefault(), "%s%s.pcm", strI, String.format(Locale.getDefault(), "record_tmp_%s", com.finogeeks.mop.plugins.a.a.a.b.a(new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.SIMPLIFIED_CHINESE))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a aVar = new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a(this.j, this.g);
            this.n = aVar;
            aVar.a(this.c);
            this.n.start();
        } catch (Exception e2) {
            com.finogeeks.mop.plugins.a.a.a.c.a(e2, q, e2.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() throws Throwable {
        int i2 = g.a[this.g.f().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return;
        }
        if (i2 == 3) {
            k();
            j();
        } else if (i2 == 4) {
            k();
        }
        l();
        com.finogeeks.mop.plugins.a.a.a.c.c(q, "录音完成！ path: %s ； 大小：%s", this.j.getAbsoluteFile(), Long.valueOf(this.j.length()));
    }

    private void j() throws Throwable {
        if (!com.finogeeks.mop.plugins.a.a.a.b.b(this.j) || this.j.length() == 0) {
            return;
        }
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.e.a.a(this.j, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.e.a.a((int) this.j.length(), this.g.j(), this.g.c(), this.g.d()));
    }

    private void k() {
        if (a(this.j, this.l)) {
            return;
        }
        a("合并失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.finogeeks.mop.plugins.a.a.a.c.a(q, "录音结束 file: %s", this.j.getAbsolutePath());
        this.i.post(new RunnableC0227b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.d dVar;
        if (this.b == null) {
            return;
        }
        this.i.post(new a());
        if ((this.a == j.STOP || this.a == j.PAUSE) && (dVar = this.d) != null) {
            dVar.a(0);
        }
    }

    private void n() {
        Timer timer = this.p;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.p = timer2;
        timer2.schedule(new i(this, null), 100L, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.c.a aVar = this.n;
        if (aVar != null) {
            aVar.a(new f());
        } else {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "aacEncodeThread is null, 代码业务流程有误，请检查！！ ", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a aVar = this.m;
        if (aVar != null) {
            aVar.a(new e());
        } else {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "mp3EncodeThread is null, 代码业务流程有误，请检查！！ ", new Object[0]);
        }
    }

    private void q() {
        Timer timer = this.p;
        if (timer != null) {
            timer.cancel();
            this.p = null;
        }
    }

    public void b() {
        if (this.a != j.RECORDING) {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "状态异常当前状态： %s", this.a.name());
            return;
        }
        q();
        this.a = j.PAUSE;
        m();
    }

    public void c() {
        if (this.a != j.PAUSE) {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "状态异常当前状态： %s", this.a.name());
            return;
        }
        n();
        String strG = g();
        com.finogeeks.mop.plugins.a.a.a.c.c(q, "tmpPCM File: %s", strG);
        this.k = new File(strG);
        h hVar = new h();
        this.h = hVar;
        hVar.start();
    }

    public void d() throws Throwable {
        if (this.a == j.IDLE) {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "状态异常当前状态： %s", this.a.name());
            return;
        }
        q();
        if (this.a != j.PAUSE) {
            this.a = j.STOP;
            m();
            return;
        }
        i();
        this.a = j.IDLE;
        m();
        p();
        o();
    }

    public j a() {
        return this.a;
    }

    public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e eVar) {
        this.b = eVar;
    }

    public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a aVar) {
        this.c = aVar;
    }

    public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.c cVar) {
        this.e = cVar;
    }

    public void a(String str, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar) {
        this.g = aVar;
        if (this.a != j.IDLE && this.a != j.STOP) {
            com.finogeeks.mop.plugins.a.a.a.c.b(q, "状态异常当前状态： %s", this.a.name());
            return;
        }
        this.o = 0L;
        n();
        this.j = new File(str);
        String strG = g();
        String str2 = q;
        com.finogeeks.mop.plugins.a.a.a.c.a(str2, "----------------开始录制 %s------------------------", this.g.f().name());
        com.finogeeks.mop.plugins.a.a.a.c.a(str2, "参数： %s", this.g.toString());
        com.finogeeks.mop.plugins.a.a.a.c.c(str2, "pcm缓存 tmpFile: %s", strG);
        com.finogeeks.mop.plugins.a.a.a.c.c(str2, "录音文件 resultFile: %s", str + " ; size : " + this.l.size());
        this.k = new File(strG);
        h hVar = new h();
        this.h = hVar;
        hVar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.b == null) {
            return;
        }
        this.i.post(new c(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        if (this.c == null && this.d == null && this.f == null) {
            return;
        }
        this.i.post(new d(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        try {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a aVar = new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.mp3.a(this.j, i2, this.g);
            this.m = aVar;
            aVar.a(this.c);
            this.m.start();
        } catch (Exception e2) {
            com.finogeeks.mop.plugins.a.a.a.c.a(e2, q, e2.getMessage(), new Object[0]);
        }
    }

    public int a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar) {
        return AudioRecord.getMinBufferSize(aVar.j(), aVar.b(), aVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:51:0x009c A[Catch: IOException -> 0x0098, TRY_LEAVE, TryCatch #4 {IOException -> 0x0098, blocks: (B:47:0x0094, B:51:0x009c), top: B:81:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa A[LOOP:3: B:55:0x00a4->B:57:0x00aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd A[Catch: IOException -> 0x00c9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00c9, blocks: (B:63:0x00c5, B:67:0x00cd), top: B:77:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00db A[LOOP:4: B:71:0x00d5->B:73:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private boolean a(File file, List<File> list) throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e2;
        int i2;
        Throwable th;
        int i3;
        if (file == null || list == null || list.size() <= 0) {
            return false;
        }
        byte[] bArr = new byte[1024];
        BufferedOutputStream bufferedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    try {
                        File file2 = list.get(i4);
                        if (file2.exists()) {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                            while (true) {
                                int i5 = bufferedInputStream.read(bArr);
                                if (i5 <= 0) {
                                    break;
                                }
                                bufferedOutputStream2.write(bArr, 0, i5);
                            }
                            bufferedInputStream.close();
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            com.finogeeks.mop.plugins.a.a.a.c.a(e2, q, e2.getMessage(), new Object[0]);
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    for (i3 = 0; i3 < list.size(); i3++) {
                                        list.get(i3).delete();
                                    }
                                    com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                                    list.clear();
                                    return false;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            while (i3 < list.size()) {
                                list.get(i3).delete();
                            }
                            com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                            list.clear();
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    for (i2 = 0; i2 < list.size(); i2++) {
                                        list.get(i2).delete();
                                    }
                                    com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                                    list.clear();
                                    throw th;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            while (i2 < list.size()) {
                                list.get(i2).delete();
                            }
                            com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                            list.clear();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = bufferedOutputStream2;
                        th = th;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        while (i2 < list.size()) {
                            list.get(i2).delete();
                        }
                        com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                        list.clear();
                        throw th;
                    }
                }
                try {
                    bufferedOutputStream2.close();
                    fileOutputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                for (int i6 = 0; i6 < list.size(); i6++) {
                    list.get(i6).delete();
                }
                com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                list.clear();
                return true;
            } catch (Exception e7) {
                e2 = e7;
            } catch (Throwable th4) {
                th = th4;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } else if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                while (i2 < list.size()) {
                    list.get(i2).delete();
                }
                com.finogeeks.mop.plugins.a.a.a.c.a(q, "files clear", new Object[0]);
                list.clear();
                throw th;
            }
        } catch (Exception e8) {
            e2 = e8;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }
}
