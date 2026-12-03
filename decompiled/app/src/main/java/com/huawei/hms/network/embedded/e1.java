package com.huawei.hms.network.embedded;

import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 {
    public static final String b = "RequestThreadPoolMgr";
    public ExecutorService a;

    public static class b {
        public static final e1 INSTANCE = new e1();
    }

    public e1() {
        this.a = null;
        Logger.i(b, "ThreadPool init!");
        this.a = Executors.newCachedThreadPool(ExecutorsUtils.createThreadFactory(FLogCommonTag.REQUEST));
    }

    public static e1 getInstance() {
        return b.INSTANCE;
    }

    public void execute(Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException unused) {
            Logger.e(b, "the runnable task cannot be accepted for execution");
        }
    }

    public void release() {
        Logger.i(b, "ThreadPool release!");
        ExecutorService executorService = this.a;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.a.shutdown();
    }

    public Future submit(Runnable runnable) {
        try {
            return this.a.submit(runnable);
        } catch (RejectedExecutionException unused) {
            Logger.e(b, "the runnable task cannot be accepted for execution");
            return null;
        }
    }
}
