package com.finogeeks.lib.applet.h.video.player.danmu.h;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Controller.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private com.finogeeks.lib.applet.h.video.player.danmu.d a;
    private Queue<com.finogeeks.lib.applet.h.video.player.danmu.i.a> b;
    private Queue<com.finogeeks.lib.applet.h.video.player.danmu.i.a> c;
    private int d;
    private int e;
    private float f;
    private int g;
    private int h;
    private float i;
    private int j;
    private float k;
    private boolean l;
    private ExecutorService m;
    private com.finogeeks.lib.applet.h.video.player.danmu.g.a n;
    private Handler o;
    private com.finogeeks.lib.applet.h.video.player.danmu.h.b p;
    private long q;
    private SparseArray<LinkedList<com.finogeeks.lib.applet.h.video.player.danmu.i.a>> r;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.h.e.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Controller.java */
    class C0088a implements com.finogeeks.lib.applet.h.d.h.e.h.b.a {
        C0088a() {
        }

        @Override // com.finogeeks.lib.applet.h.d.h.e.h.b.a
        public void onDraw(Canvas canvas) {
            a.this.a(canvas);
        }
    }

    /* JADX INFO: compiled from: Controller.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.n.a();
        }
    }

    /* JADX INFO: compiled from: Controller.java */
    class c implements Runnable {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.player.danmu.g.b b;

        c(com.finogeeks.lib.applet.h.video.player.danmu.g.b bVar) {
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(new com.finogeeks.lib.applet.h.video.player.danmu.i.a(this.b.a()));
        }
    }

    /* JADX INFO: compiled from: Controller.java */
    class d implements Runnable {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.player.danmu.i.a b;

        d(com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar) {
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.n.a(this.b);
        }
    }

    /* JADX INFO: compiled from: Controller.java */
    static /* synthetic */ class e {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.finogeeks.lib.applet.h.video.player.danmu.d.values().length];
            a = iArr;
            try {
                iArr[com.finogeeks.lib.applet.h.video.player.danmu.d.RIGHT_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.finogeeks.lib.applet.h.video.player.danmu.d.LEFT_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.finogeeks.lib.applet.h.video.player.danmu.d.UP_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.finogeeks.lib.applet.h.video.player.danmu.d.DOWN_UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Controller.java */
    public static class f {
        private com.finogeeks.lib.applet.h.video.player.danmu.h.c a;
        private com.finogeeks.lib.applet.h.video.player.danmu.d b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private com.finogeeks.lib.applet.h.video.player.danmu.g.a j;

        public f a(com.finogeeks.lib.applet.h.video.player.danmu.h.c cVar) {
            this.a = cVar;
            return this;
        }

        public f b(int i) {
            this.d = i;
            return this;
        }

        public f c(int i) {
            this.c = i;
            return this;
        }

        public f d(int i) {
            this.e = i;
            return this;
        }

        public f e(int i) {
            this.h = i;
            return this;
        }

        public f f(int i) {
            this.g = i;
            return this;
        }

        public f g(int i) {
            this.f = i;
            return this;
        }

        public f a(com.finogeeks.lib.applet.h.video.player.danmu.d dVar) {
            this.b = dVar;
            return this;
        }

        public f a(int i) {
            this.i = i;
            return this;
        }

        public a a() {
            a aVar = new a(null);
            aVar.a(this.a);
            aVar.a(this.b);
            aVar.a(this.c);
            int i = this.e;
            if (i == 0) {
                i = this.d;
            }
            aVar.b(i);
            aVar.d(this.f);
            aVar.c(this.g);
            aVar.a(this.h, this.i);
            aVar.a(this.j);
            return aVar;
        }
    }

    /* synthetic */ a(C0088a c0088a) {
        this();
    }

    private synchronized void b(com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar) {
        if (aVar == null) {
            return;
        }
        this.b.remove(aVar);
        this.c.add(aVar);
        this.r.clear();
        if (this.n != null) {
            h().post(new d(aVar));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:77:0x019c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205  */
    /* JADX WARN: Code duplicated, block: B:99:0x007d A[SYNTHETIC] */
    private boolean g() {
        float f2;
        float f3;
        float f4;
        float f5;
        com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar;
        int i;
        RectF rectF;
        RectF rectF2;
        LinkedList<com.finogeeks.lib.applet.h.video.player.danmu.i.a> linkedList;
        com.finogeeks.lib.applet.h.video.player.danmu.i.a first;
        RectF rectF3;
        RectF rectF4;
        float f6;
        float f7;
        RectF rectF5;
        int i2;
        com.finogeeks.lib.applet.h.video.player.danmu.i.a aVarPeek = this.b.peek();
        if (aVarPeek == null) {
            return false;
        }
        int i3 = e.a[this.a.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    f4 = this.f;
                    i2 = this.e;
                } else if (i3 != 4) {
                    f5 = 0.0f;
                    f4 = 0.0f;
                } else {
                    f2 = this.e;
                    f3 = this.f;
                }
                if (this.c.size() == 0) {
                    b(aVarPeek);
                    return true;
                }
                if (this.l) {
                    for (com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar2 : this.c) {
                        if (this.r.get((int) aVar2.b.top) == null) {
                            this.r.put((int) aVar2.b.top, new LinkedList<>());
                        }
                        this.r.get((int) aVar2.b.top).addFirst(aVar2);
                    }
                } else {
                    for (com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar3 : this.c) {
                        if (this.r.get((int) aVar3.b.left) == null) {
                            this.r.put((int) aVar3.b.left, new LinkedList<>());
                        }
                        this.r.get((int) aVar3.b.left).addFirst(aVar3);
                    }
                }
                aVar = null;
                for (i = 0; i < this.r.size(); i++) {
                    SparseArray<LinkedList<com.finogeeks.lib.applet.h.video.player.danmu.i.a>> sparseArray = this.r;
                    linkedList = sparseArray.get(sparseArray.keyAt(i));
                    if (linkedList.size() != 0) {
                        first = linkedList.getFirst();
                        if (this.l) {
                            if (aVar == null) {
                                rectF5 = first.b;
                                if (rectF5.top >= rectF5.height() + this.h) {
                                    aVarPeek.b.offsetTo(f4, 0.0f);
                                    b(aVarPeek);
                                    return true;
                                }
                            }
                        } else if (aVar == null) {
                            rectF3 = first.b;
                            if (rectF3.left >= rectF3.width() + this.g) {
                                aVarPeek.b.offsetTo(0.0f, f4);
                                b(aVarPeek);
                                return true;
                            }
                        }
                        if (this.l) {
                            if (aVar != null && aVar.b.bottom + first.b.height() < first.b.top) {
                                aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                                b(aVarPeek);
                                return true;
                            }
                        } else if (aVar != null && aVar.b.right + first.b.width() < first.b.left) {
                            aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                            b(aVarPeek);
                            return true;
                        }
                        if (this.l) {
                            f7 = first.b.right;
                            if (f7 < f5) {
                                aVarPeek.b.offsetTo(Math.max(f7, f4) + this.g, first.b.top);
                                b(aVarPeek);
                                return true;
                            }
                        } else {
                            rectF4 = first.b;
                            f6 = rectF4.bottom;
                            if (f6 < f5) {
                                aVarPeek.b.offsetTo(rectF4.left, Math.max(f6, f4) + this.h);
                                b(aVarPeek);
                                return true;
                            }
                        }
                        aVar = first;
                    }
                }
                if (aVar == null) {
                    throw new RuntimeException("lastDm can not null");
                }
                if (this.l) {
                    rectF2 = aVar.b;
                    if (rectF2.bottom < this.e - rectF2.height()) {
                        aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                        b(aVarPeek);
                        return true;
                    }
                } else {
                    rectF = aVar.b;
                    if (rectF.right < this.d - rectF.width()) {
                        aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                        b(aVarPeek);
                        return true;
                    }
                }
                return false;
            }
            f4 = this.f;
            i2 = this.d;
            f2 = i2;
            f5 = f2 + f4;
            if (this.c.size() == 0) {
                b(aVarPeek);
                return true;
            }
            if (this.l) {
                while (r6.hasNext()) {
                    if (this.r.get((int) aVar2.b.top) == null) {
                        this.r.put((int) aVar2.b.top, new LinkedList<>());
                    }
                    this.r.get((int) aVar2.b.top).addFirst(aVar2);
                }
            } else {
                while (r6.hasNext()) {
                    if (this.r.get((int) aVar3.b.left) == null) {
                        this.r.put((int) aVar3.b.left, new LinkedList<>());
                    }
                    this.r.get((int) aVar3.b.left).addFirst(aVar3);
                }
            }
            aVar = null;
            while (i < this.r.size()) {
                SparseArray<LinkedList<com.finogeeks.lib.applet.h.video.player.danmu.i.a>> sparseArray2 = this.r;
                linkedList = sparseArray2.get(sparseArray2.keyAt(i));
                if (linkedList.size() != 0) {
                    first = linkedList.getFirst();
                    if (this.l) {
                        if (aVar == null) {
                            rectF5 = first.b;
                            if (rectF5.top >= rectF5.height() + this.h) {
                                aVarPeek.b.offsetTo(f4, 0.0f);
                                b(aVarPeek);
                                return true;
                            }
                        }
                    } else if (aVar == null) {
                        rectF3 = first.b;
                        if (rectF3.left >= rectF3.width() + this.g) {
                            aVarPeek.b.offsetTo(0.0f, f4);
                            b(aVarPeek);
                            return true;
                        }
                    }
                    if (this.l) {
                        if (aVar != null) {
                            aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                            b(aVarPeek);
                            return true;
                        }
                    } else if (aVar != null) {
                        aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                        b(aVarPeek);
                        return true;
                    }
                    if (this.l) {
                        f7 = first.b.right;
                        if (f7 < f5) {
                            aVarPeek.b.offsetTo(Math.max(f7, f4) + this.g, first.b.top);
                            b(aVarPeek);
                            return true;
                        }
                    } else {
                        rectF4 = first.b;
                        f6 = rectF4.bottom;
                        if (f6 < f5) {
                            aVarPeek.b.offsetTo(rectF4.left, Math.max(f6, f4) + this.h);
                            b(aVarPeek);
                            return true;
                        }
                    }
                    aVar = first;
                }
            }
            if (aVar == null) {
                throw new RuntimeException("lastDm can not null");
            }
            if (this.l) {
                rectF2 = aVar.b;
                if (rectF2.bottom < this.e - rectF2.height()) {
                    aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                    b(aVarPeek);
                    return true;
                }
            } else {
                rectF = aVar.b;
                if (rectF.right < this.d - rectF.width()) {
                    aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                    b(aVarPeek);
                    return true;
                }
            }
            return false;
        }
        f2 = this.d;
        f3 = this.f;
        f4 = f2 - f3;
        f5 = f2 + f4;
        if (this.c.size() == 0) {
            b(aVarPeek);
            return true;
        }
        if (this.l) {
            while (r6.hasNext()) {
                if (this.r.get((int) aVar2.b.top) == null) {
                    this.r.put((int) aVar2.b.top, new LinkedList<>());
                }
                this.r.get((int) aVar2.b.top).addFirst(aVar2);
            }
        } else {
            while (r6.hasNext()) {
                if (this.r.get((int) aVar3.b.left) == null) {
                    this.r.put((int) aVar3.b.left, new LinkedList<>());
                }
                this.r.get((int) aVar3.b.left).addFirst(aVar3);
            }
        }
        aVar = null;
        while (i < this.r.size()) {
            SparseArray<LinkedList<com.finogeeks.lib.applet.h.video.player.danmu.i.a>> sparseArray3 = this.r;
            linkedList = sparseArray3.get(sparseArray3.keyAt(i));
            if (linkedList.size() != 0) {
                first = linkedList.getFirst();
                if (this.l) {
                    if (aVar == null) {
                        rectF5 = first.b;
                        if (rectF5.top >= rectF5.height() + this.h) {
                            aVarPeek.b.offsetTo(f4, 0.0f);
                            b(aVarPeek);
                            return true;
                        }
                    }
                } else if (aVar == null) {
                    rectF3 = first.b;
                    if (rectF3.left >= rectF3.width() + this.g) {
                        aVarPeek.b.offsetTo(0.0f, f4);
                        b(aVarPeek);
                        return true;
                    }
                }
                if (this.l) {
                    if (aVar != null) {
                        aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                        b(aVarPeek);
                        return true;
                    }
                } else if (aVar != null) {
                    aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                    b(aVarPeek);
                    return true;
                }
                if (this.l) {
                    f7 = first.b.right;
                    if (f7 < f5) {
                        aVarPeek.b.offsetTo(Math.max(f7, f4) + this.g, first.b.top);
                        b(aVarPeek);
                        return true;
                    }
                } else {
                    rectF4 = first.b;
                    f6 = rectF4.bottom;
                    if (f6 < f5) {
                        aVarPeek.b.offsetTo(rectF4.left, Math.max(f6, f4) + this.h);
                        b(aVarPeek);
                        return true;
                    }
                }
                aVar = first;
            }
        }
        if (aVar == null) {
            throw new RuntimeException("lastDm can not null");
        }
        if (this.l) {
            rectF2 = aVar.b;
            if (rectF2.bottom < this.e - rectF2.height()) {
                aVarPeek.b.offsetTo(f4, aVar.b.bottom + this.h);
                b(aVarPeek);
                return true;
            }
        } else {
            rectF = aVar.b;
            if (rectF.right < this.d - rectF.width()) {
                aVarPeek.b.offsetTo(aVar.b.right + this.g, f4);
                b(aVarPeek);
                return true;
            }
        }
        return false;
    }

    private Handler h() {
        Handler handler = this.o;
        return handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }

    private void i() {
        int i = this.j;
        if (i > 0) {
            float f2 = this.i;
            if (f2 != 0.0f) {
                this.k = f2 / i;
            }
        }
    }

    public void c() {
        int i = e.a[this.a.ordinal()];
        if (i == 1) {
            this.f = this.d;
            float f2 = this.i;
            if (f2 > 0.0f) {
                this.i = -f2;
            }
        } else if (i == 2 || i == 3) {
            this.f = 0.0f;
            float f3 = this.i;
            if (f3 < 0.0f) {
                this.i = -f3;
            }
        } else if (i == 4) {
            this.f = this.e;
            float f4 = this.i;
            if (f4 > 0.0f) {
                this.i = -f4;
            }
        }
        i();
    }

    public void d() {
        this.p.a(false);
    }

    public void e() {
        this.p.a(true);
    }

    public void f() {
        if (this.p.b()) {
            return;
        }
        this.p.a(new C0088a());
        this.p.start();
    }

    private a() {
        this.a = com.finogeeks.lib.applet.h.video.player.danmu.d.RIGHT_LEFT;
        this.b = new ConcurrentLinkedQueue();
        this.c = new ConcurrentLinkedQueue();
        this.g = 20;
        this.h = 20;
        this.i = 5.0f;
        this.j = 0;
        this.k = 0.0f;
        this.m = Executors.newCachedThreadPool();
        this.q = 0L;
        this.r = new SparseArray<>();
    }

    public void a(com.finogeeks.lib.applet.h.video.player.danmu.h.c cVar) {
        this.p = new com.finogeeks.lib.applet.h.video.player.danmu.h.b(cVar);
    }

    public void d(int i) {
        this.h = i;
    }

    public void a(int i, int i2) {
        this.d = i;
        this.e = i2;
        c();
    }

    public void a(Canvas canvas) {
        if (this.j > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.q;
            long j2 = jUptimeMillis - j;
            if (j != 0 && j2 < 100) {
                this.f += this.k * j2;
            }
            com.finogeeks.lib.applet.h.video.player.danmu.e.a("disTime = " + j2 + ", offset = " + this.f + ", speed = " + this.k);
            this.q = jUptimeMillis;
        } else {
            this.f += this.i;
        }
        a(canvas, this.f, false);
        if (!g() && this.c.size() == 0) {
            this.p.a(false);
            if (this.n != null) {
                h().post(new b());
            }
        }
    }

    public void b() {
        a();
        this.o = null;
        this.p.b(false);
        this.p.interrupt();
    }

    public void b(int i) {
        this.j = i;
        i();
    }

    private void a(Canvas canvas, float f2, boolean z) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        if (z) {
            return;
        }
        canvas.save();
        if (this.l) {
            canvas.translate(f2, 0.0f);
        } else {
            canvas.translate(0.0f, f2);
        }
        Iterator<com.finogeeks.lib.applet.h.video.player.danmu.i.a> it = this.c.iterator();
        while (it.hasNext()) {
            com.finogeeks.lib.applet.h.video.player.danmu.i.a next = it.next();
            int i = e.a[this.a.ordinal()];
            if (i == 1 ? this.f < (-next.b.right) : !(i == 2 ? this.f <= this.d + next.b.right : i == 3 ? this.f <= this.e + next.b.bottom : i != 4 || this.f >= (-next.b.bottom))) {
                it.remove();
            }
            int i2 = e.a[this.a.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    Bitmap bitmap = next.a;
                    RectF rectF = next.b;
                    canvas.drawBitmap(bitmap, (-rectF.left) - rectF.width(), next.b.top, (Paint) null);
                } else if (i2 == 3) {
                    Bitmap bitmap2 = next.a;
                    RectF rectF2 = next.b;
                    canvas.drawBitmap(bitmap2, rectF2.left, (-rectF2.top) - rectF2.height(), (Paint) null);
                } else if (i2 != 4) {
                }
            }
            Bitmap bitmap3 = next.a;
            RectF rectF3 = next.b;
            canvas.drawBitmap(bitmap3, rectF3.left, rectF3.top, (Paint) null);
        }
        canvas.restore();
    }

    public void c(int i) {
        this.g = i;
    }

    public void a(com.finogeeks.lib.applet.h.video.player.danmu.g.b bVar) {
        this.m.execute(new c(bVar));
    }

    public void a(com.finogeeks.lib.applet.h.video.player.danmu.i.a aVar) {
        if (aVar != null) {
            this.b.add(aVar);
            if (this.p.a()) {
                return;
            }
            c();
            this.p.a(true);
            return;
        }
        throw new RuntimeException("entity cannot null");
    }

    public void a(com.finogeeks.lib.applet.h.video.player.danmu.g.a aVar) {
        this.n = aVar;
    }

    public void a() {
        this.b.clear();
        this.c.clear();
        this.p.a(false);
        c();
    }

    public void a(com.finogeeks.lib.applet.h.video.player.danmu.d dVar) {
        this.a = dVar;
        this.l = dVar == com.finogeeks.lib.applet.h.video.player.danmu.d.LEFT_RIGHT || dVar == com.finogeeks.lib.applet.h.video.player.danmu.d.RIGHT_LEFT;
    }

    public void a(int i) {
        if (i == 0) {
            i = 2;
        }
        if (this.i < 0.0f) {
            i = -i;
        }
        this.i = i;
        i();
    }
}
