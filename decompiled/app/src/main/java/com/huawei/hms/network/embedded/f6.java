package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.util.TypeUtils;
import com.huawei.hms.network.httpclient.Callback;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.restclient.RestClient;
import com.huawei.hms.network.restclient.SubmitAdapter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class f6 extends SubmitAdapter.Factory {
    public Executor a;

    public class a extends SubmitAdapter<Object, Object> {
        public final /* synthetic */ Type a;

        public a(Type type) {
            this.a = type;
        }

        @Override // com.huawei.hms.network.restclient.SubmitAdapter
        /* JADX INFO: renamed from: adapt */
        public Object adapt2(Submit<Object> submit) {
            f6 f6Var = f6.this;
            return f6Var.new b(submit, f6Var.a);
        }

        @Override // com.huawei.hms.network.restclient.SubmitAdapter
        public Type responseType() {
            return this.a;
        }
    }

    public class b<T> extends Submit<T> {
        public static final String d = "ExecutorSubmit";
        public Submit<T> a;
        public Executor b;

        public class a extends Callback<T> {
            public final /* synthetic */ Callback a;

            /* JADX INFO: renamed from: com.huawei.hms.network.embedded.f6$b$a$a, reason: collision with other inner class name */
            public class RunnableC0241a implements Runnable {
                public final /* synthetic */ Submit a;
                public final /* synthetic */ Response b;

                public RunnableC0241a(Submit submit, Response response) {
                    this.a = submit;
                    this.b = response;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.isCanceled()) {
                        a.this.a.onFailure(this.a, t0.a("Canceled"));
                        return;
                    }
                    try {
                        a.this.a.onResponse(this.a, this.b);
                    } catch (IOException unused) {
                        Logger.w(b.d, "ExecutorSubmit callback onResponse catch IOException");
                    }
                }
            }

            /* JADX INFO: renamed from: com.huawei.hms.network.embedded.f6$b$a$b, reason: collision with other inner class name */
            public class RunnableC0242b implements Runnable {
                public final /* synthetic */ Submit a;
                public final /* synthetic */ Throwable b;

                public RunnableC0242b(Submit submit, Throwable th) {
                    this.a = submit;
                    this.b = th;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a.onFailure(this.a, this.b);
                }
            }

            public a(Callback callback) {
                this.a = callback;
            }

            @Override // com.huawei.hms.network.httpclient.Callback
            public void onFailure(Submit<T> submit, Throwable th) {
                b.this.b.execute(new RunnableC0242b(submit, th));
            }

            @Override // com.huawei.hms.network.httpclient.Callback
            public void onResponse(Submit<T> submit, Response<T> response) {
                b.this.b.execute(new RunnableC0241a(submit, response));
            }
        }

        public b(Submit<T> submit, Executor executor) {
            this.a = submit;
            this.b = executor;
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public void cancel() {
            this.a.cancel();
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        /* JADX INFO: renamed from: clone */
        public Submit mo239clone() {
            return f6.this.new b(this.a, this.b);
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public void enqueue(Callback<T> callback) {
            this.a.enqueue(new a(callback));
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public Response<T> execute() throws IOException {
            return this.a.execute();
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public RequestFinishedInfo getRequestFinishedInfo() {
            return this.a.getRequestFinishedInfo();
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public boolean isCanceled() {
            return this.a.isCanceled();
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public boolean isExecuted() {
            return this.a.isExecuted();
        }

        @Override // com.huawei.hms.network.httpclient.Submit
        public Request request() throws IOException {
            return this.a.request();
        }
    }

    public f6(Executor executor) {
        this.a = executor;
    }

    @Override // com.huawei.hms.network.restclient.SubmitAdapter.Factory
    public SubmitAdapter<?, ?> get(Type type, Annotation[] annotationArr, RestClient restClient) {
        return new a(TypeUtils.getSubmitResponseType(type));
    }
}
