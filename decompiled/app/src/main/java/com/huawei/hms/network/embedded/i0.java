package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class i0 implements Callable<m0> {
    public static final String c = "DnsCallable";
    public final String a;
    public final ExecutorService b;

    public static class a implements Runnable {
        public final String a;
        public final h0 b;
        public final BlockingQueue c;

        public a(String str, h0 h0Var, BlockingQueue blockingQueue) {
            this.a = str;
            this.b = h0Var;
            this.c = blockingQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.v(i0.c, (this.b == h0.b ? "LocalDNS" : "HttpDNS").concat(" do look up"));
            m0 m0VarLookup = this.b.lookup(this.a);
            if (m0VarLookup.j()) {
                if (this.b != h0.b) {
                    Logger.w(i0.c, "HttpDNS do look up result is empty");
                    return;
                }
                Logger.w(i0.c, "LocalDNS do look up result is empty");
            }
            this.c.add(m0VarLookup);
        }
    }

    public i0(String str, ExecutorService executorService) {
        this.a = str;
        this.b = executorService;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public m0 call() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        m0 m0Var = new m0();
        try {
            if (t.m().k()) {
                this.b.execute(new a(this.a, h0.d, linkedBlockingQueue));
            }
            this.b.execute(new a(this.a, h0.b, linkedBlockingQueue));
            m0 m0Var2 = (m0) linkedBlockingQueue.poll(y.a(), TimeUnit.MILLISECONDS);
            if (m0Var2 == null) {
                return m0Var;
            }
            t.m().a(this.a, m0Var2.f());
            try {
                Logger.i(c, (m0Var2.f() == 3 ? "HttpDNS" : "LocalDNS").concat(" finish loop up"));
                return m0Var2;
            } catch (InterruptedException | RuntimeException e) {
                e = e;
                m0Var = m0Var2;
            }
        } catch (InterruptedException e2) {
            e = e2;
        } catch (RuntimeException e3) {
            e = e3;
        }
        Logger.w(c, "Dns loop Exception ", e);
        return m0Var;
    }
}
