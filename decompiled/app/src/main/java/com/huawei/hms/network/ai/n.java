package com.huawei.hms.network.ai;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.huawei.hms.network.inner.api.RequestContext;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class n implements i {
    public static final String t = "DomainRelationModel";
    public long a;
    public int b;
    public long c;
    public long j;
    public Map<String, List<Map.Entry<String, Integer>>> l;
    public Map<String, Map<String, Integer>> m;
    public Timer r;
    public int d = 50;
    public float e = 0.75f;
    public float f = 0.8f;
    public float g = 0.2f;
    public int h = 10;
    public int i = 50;
    public int k = 600000;
    public List<q> n = new ArrayList();
    public List<p> o = new ArrayList();
    public int p = 0;
    public int q = 0;
    public Map<String, m> s = new ConcurrentHashMap();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.g();
            n.this.f();
            n.this.e();
            n.this.i();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.d();
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ RequestContext a;

        public c(RequestContext requestContext) {
            this.a = requestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.b(this.a);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ l a;

        public d(l lVar) {
            this.a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.d(this.a);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ l a;

        public e(l lVar) {
            this.a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.e(this.a);
            n.this.c(this.a);
            n.k(n.this);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ Map.Entry a;

        public f(Map.Entry entry) {
            this.a = entry;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.o.add(new p((String) this.a.getKey(), System.currentTimeMillis(), false));
        }
    }

    public class g extends TimerTask {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.huawei.hms.network.ai.g gVarB = com.huawei.hms.network.ai.d.c().b(com.huawei.hms.network.ai.b.b);
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (int size = n.this.n.size() - 1; size >= 0; size--) {
                    if (jCurrentTimeMillis - ((q) n.this.n.get(size)).b() > n.this.a) {
                        n nVar = n.this;
                        nVar.a((q) nVar.n.get(size));
                        n.this.n.remove(size);
                    }
                }
                gVarB.a(n.this.s);
                n.this.s.clear();
                n.this.h();
            }
        }

        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            com.huawei.hms.network.ai.e.a().a(new a());
        }
    }

    private float a(q qVar, String str) {
        float f2 = this.d;
        long jLongValue = qVar.a.get(str).getKey().longValue() - qVar.b();
        float f3 = 100 - this.d;
        float f4 = this.f * f3;
        long j = this.a;
        return f2 + (f4 * ((j - jLongValue) / j)) + (((f3 * this.g) * Math.min(qVar.a.get(str).getValue().intValue(), this.h)) / this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00e8  */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x00e8, please report this as an issue */
    public void a(q qVar) {
        Map<String, m> map;
        String str;
        m mVar;
        if (this.m == null) {
            f();
        }
        if (qVar.a.isEmpty()) {
            return;
        }
        if (this.m.get(qVar.a()) != null) {
            for (Map.Entry<String, Integer> entry : this.m.get(qVar.a()).entrySet()) {
                int iA = (int) (((qVar.a.containsKey(entry.getKey()) ? a(qVar, entry.getKey()) : 0.0f) * (1.0f - this.e)) + (entry.getValue().intValue() * this.e));
                entry.setValue(Integer.valueOf(iA));
                if (this.s.containsKey(qVar.a() + entry.getKey())) {
                    if (this.s.get(qVar.a() + entry.getKey()).d() == 0) {
                        map = this.s;
                        str = qVar.a() + entry.getKey();
                        mVar = new m(qVar.a(), entry.getKey(), iA, 0);
                    } else {
                        map = this.s;
                        str = qVar.a() + entry.getKey();
                        mVar = new m(qVar.a(), entry.getKey(), iA, 1);
                    }
                } else {
                    map = this.s;
                    str = qVar.a() + entry.getKey();
                    mVar = new m(qVar.a(), entry.getKey(), iA, 1);
                }
                map.put(str, mVar);
            }
        }
        for (Map.Entry<String, Map.Entry<Long, Integer>> entry2 : qVar.a.entrySet()) {
            if (this.m.get(qVar.a()) == null) {
                HashMap map2 = new HashMap();
                float fA = a(qVar, entry2.getKey());
                float f2 = this.e;
                int i = (int) ((fA * (1.0f - f2)) + (this.d * f2));
                map2.put(entry2.getKey(), Integer.valueOf(i));
                this.m.put(qVar.a(), map2);
                this.s.put(qVar.a() + entry2.getKey(), new m(qVar.a(), entry2.getKey(), i, 0));
            } else if (!this.m.get(qVar.a()).containsKey(entry2.getKey())) {
                float fA2 = a(qVar, entry2.getKey());
                float f3 = this.e;
                int i2 = (int) ((fA2 * (1.0f - f3)) + (this.d * f3));
                this.m.get(qVar.a()).put(entry2.getKey(), Integer.valueOf(i2));
                this.s.put(qVar.a() + entry2.getKey(), new m(qVar.a(), entry2.getKey(), i2, 0));
            }
        }
    }

    private boolean a(long j, long j2) {
        return j - j2 > this.a;
    }

    private void b(l lVar) {
        this.n.add(0, new q(lVar.a(), lVar.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(RequestContext requestContext) {
        if (requestContext.requestFinishedInfo().getMetricsRealTime().getConnectEndTime() - requestContext.requestFinishedInfo().getMetricsRealTime().getConnectStartTime() == 0) {
            this.q++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(l lVar) {
        if (this.o.isEmpty()) {
            return;
        }
        for (int size = this.o.size() - 1; size >= 0; size--) {
            p pVar = this.o.get(size);
            if (lVar.b() - pVar.c() >= this.a) {
                return;
            }
            if (pVar.a().equals(lVar.a())) {
                pVar.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Timer timer = this.r;
        if (timer != null) {
            timer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(l lVar) {
        if (System.currentTimeMillis() - this.j < this.c) {
            return;
        }
        if (this.l == null) {
            e();
            if (this.l == null) {
                return;
            }
        }
        if (lVar != null && this.l.containsKey(lVar.a())) {
            int iMin = Math.min(this.l.get(lVar.a()).size(), this.b);
            Logger.i(t, "prefetch size:" + this.l.get(lVar.a()).subList(0, iMin).size());
            for (Map.Entry<String, Integer> entry : this.l.get(lVar.a()).subList(0, iMin)) {
                if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue().intValue() >= this.i) {
                    Logger.d(t, "prefetch domain : " + entry.getKey());
                    PreConnectManager.getInstance().connect(entry.getKey(), new PreConnectManager.ConnectCallBack());
                    com.huawei.hms.network.ai.e.a().a(new f(entry));
                }
            }
        }
        this.j = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        com.huawei.hms.network.ai.g gVarB = com.huawei.hms.network.ai.d.c().b(com.huawei.hms.network.ai.b.b);
        if (gVarB != null && (gVarB.a() instanceof Map)) {
            this.l = (Map) gVarB.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(l lVar) {
        int size = this.n.size();
        if (this.n.size() <= 0 || !this.n.get(0).a().equals(lVar.a()) || a(lVar.b(), this.n.get(0).b())) {
            int i = -1;
            for (int i2 = 0; i2 < this.n.size(); i2++) {
                q qVar = this.n.get(i2);
                if (a(lVar.b(), qVar.b())) {
                    size = i2;
                    break;
                }
                if (lVar.a().equals(qVar.a())) {
                    i = i2;
                } else {
                    if (!qVar.a.containsKey(lVar.a())) {
                        qVar.a.put(lVar.a(), new AbstractMap.SimpleEntry(Long.valueOf(lVar.b()), 0));
                    }
                    qVar.a.get(lVar.a()).setValue(Integer.valueOf(qVar.a.get(lVar.a()).getValue().intValue() + 1));
                }
            }
            for (int i3 = size; i3 < this.n.size(); i3++) {
                a(this.n.get(i3));
            }
            if (size < this.n.size()) {
                this.n = this.n.subList(0, size);
            }
            if (i > 0) {
                a(this.n.get(i));
                this.n.remove(i);
            }
            b(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.huawei.hms.network.ai.g gVarB = com.huawei.hms.network.ai.d.c().b(com.huawei.hms.network.ai.b.b);
        if (gVarB != null && (gVarB.b() instanceof Map)) {
            this.m = (Map) gVarB.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.a = 60000L;
        this.b = 1;
        this.c = 30000L;
        this.d = 50;
        this.h = 10;
        this.f = 0.8f;
        this.g = 0.2f;
        this.k = 600000;
        this.i = 50;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.o.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        int i2 = 0;
        for (p pVar : this.o) {
            if (jCurrentTimeMillis - pVar.c() > this.a) {
                i++;
                if (pVar.b()) {
                    i2++;
                }
            }
        }
        List<p> list = this.o;
        this.o = list.subList(i, list.size());
        HashMap map = new HashMap();
        map.put(j.h, com.huawei.hms.network.ai.b.b);
        float f2 = (i2 / i) * 100.0f;
        map.put(j.d, String.valueOf(Math.round(f2) / 100.0f));
        map.put(j.f, String.valueOf(i));
        map.put(j.e, String.valueOf(Math.round(f2) / 100.0f));
        map.put(j.g, String.valueOf(i));
        int i3 = this.p;
        map.put(j.k, i3 == 0 ? "0" : String.valueOf(Math.round((this.q / i3) * 100.0f) / 100.0f));
        j.a(map);
        this.q = 0;
        this.p = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.r = new Timer("NetworkKit_AIModel_DomainRelationModel_Timer");
        g gVar = new g();
        Timer timer = this.r;
        long j = this.k;
        timer.schedule(gVar, j, j);
    }

    public static /* synthetic */ int k(n nVar) {
        int i = nVar.p;
        nVar.p = i + 1;
        return i;
    }

    @Override // com.huawei.hms.network.ai.i
    public void a() {
        com.huawei.hms.network.ai.e.a().a(new a());
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(l lVar) {
        com.huawei.hms.network.ai.e.a().b(new d(lVar));
        com.huawei.hms.network.ai.e.a().a(new e(lVar));
    }

    @Override // com.huawei.hms.network.ai.i
    public void a(RequestContext requestContext) {
        if (requestContext.throwable() != null) {
            return;
        }
        com.huawei.hms.network.ai.e.a().a(new c(requestContext));
    }

    @Override // com.huawei.hms.network.ai.i
    public void b() {
        com.huawei.hms.network.ai.e.a().a(new b());
    }

    @Override // com.huawei.hms.network.ai.i
    public void c() {
        this.l = new HashMap();
        this.m = new HashMap();
        this.n.clear();
        this.o.clear();
    }
}
