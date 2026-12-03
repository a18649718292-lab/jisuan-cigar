package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f3 implements t6 {
    public static final String a = "AbstractConnectCall";
    public static Method b;
    public q7 client;
    public v8 exchange;
    public List<n7> interceptors = new ArrayList();
    public t7 request;
    public d9 transmitter;

    static {
        try {
            Class cls = Boolean.TYPE;
            b = d9.class.getDeclaredMethod("exchangeMessageDone", v8.class, cls, cls, IOException.class);
        } catch (NoSuchMethodException e) {
            Logger.w(a, "Get Transmitter exchangeMessageDone error ", e);
        }
    }

    public f3(q7 q7Var, t7 t7Var) {
        this.client = q7Var;
        this.request = t7Var;
        this.transmitter = new d9(q7Var, this);
    }

    public static /* synthetic */ Object a(Method method) {
        method.setAccessible(true);
        return null;
    }

    public static synchronized Method a() {
        try {
            if (b == null) {
                Class cls = Boolean.TYPE;
                b = d9.class.getDeclaredMethod("exchangeMessageDone", v8.class, cls, cls, IOException.class);
            }
        } catch (NoSuchMethodException e) {
            Logger.w(a, "Get Transmitter exchangeMessageDone error ", e);
        }
        return b;
    }

    public static /* synthetic */ Object b(Method method) {
        method.setAccessible(false);
        return null;
    }

    public abstract void addResponseInterceptor();

    @Override // com.huawei.hms.network.embedded.t6
    public void cancel() {
        this.transmitter.cancel();
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract t6 mo238clone();

    @Override // com.huawei.hms.network.embedded.t6
    public void enqueue(u6 u6Var) {
    }

    @Override // com.huawei.hms.network.embedded.t6
    public v7 execute() throws IOException {
        try {
            this.transmitter.callStart();
            this.interceptors.add(new n9(this.client));
            this.interceptors.add(new t8(this.client));
            addResponseInterceptor();
            v7 v7VarA = new k9(this.interceptors, this.transmitter, null, 0, this.request, this, this.client.e(), this.client.A(), this.client.E()).a(this.request);
            this.transmitter.noMoreExchanges(null);
            final Method methodA = a();
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.network.embedded.f3$$ExternalSyntheticLambda0
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return f3.a(methodA);
                }
            });
            methodA.invoke(this.transmitter, this.exchange, true, true, null);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.network.embedded.f3$$ExternalSyntheticLambda1
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return f3.b(methodA);
                }
            });
            return v7VarA;
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            throw new IOException("connect host error", th);
        }
    }

    @Override // com.huawei.hms.network.embedded.t6
    public boolean isCanceled() {
        return this.transmitter.isCanceled();
    }

    @Override // com.huawei.hms.network.embedded.t6
    public synchronized boolean isExecuted() {
        return false;
    }

    @Override // com.huawei.hms.network.embedded.t6
    public t7 request() {
        return this.request;
    }

    @Override // com.huawei.hms.network.embedded.t6
    public ac timeout() {
        return this.transmitter.timeout();
    }
}
