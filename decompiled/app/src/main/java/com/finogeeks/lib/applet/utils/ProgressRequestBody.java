package com.finogeeks.lib.applet.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.q0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OkHttp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ProgressRequestBody;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;", "requestBody", "progressListener", "Lcom/finogeeks/lib/applet/utils/ProgressRequestListener;", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/RequestBody;Lcom/finogeeks/lib/applet/utils/ProgressRequestListener;)V", "contentLength", "", "contentType", "Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;", "sink", "Lcom/finogeeks/lib/applet/externallib/okio/Sink;", "writeTo", "", "Lcom/finogeeks/lib/applet/externallib/okio/BufferedSink;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ProgressRequestBody extends com.finogeeks.lib.applet.f.c.b0 {
    private final com.finogeeks.lib.applet.f.c.b0 a;
    private final r0 b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.q0$a */
    /* JADX INFO: compiled from: OkHttp.kt */
    public static final class a extends com.finogeeks.lib.applet.f.d.h {
        private long c;
        private long d;

        a(com.finogeeks.lib.applet.f.d.t tVar, com.finogeeks.lib.applet.f.d.t tVar2) {
            super(tVar2);
        }

        @Override // com.finogeeks.lib.applet.f.d.h, com.finogeeks.lib.applet.f.d.t
        public void b(com.finogeeks.lib.applet.f.d.c source, long j) {
            Intrinsics.checkParameterIsNotNull(source, "source");
            super.b(source, j);
            if (this.d == 0) {
                this.d = ProgressRequestBody.this.a();
            }
            this.c += j;
            r0 r0Var = ProgressRequestBody.this.b;
            long j2 = this.c;
            long j3 = this.d;
            r0Var.a(j2, j3, j2 == j3);
        }
    }

    public ProgressRequestBody(com.finogeeks.lib.applet.f.c.b0 requestBody, r0 progressListener) {
        Intrinsics.checkParameterIsNotNull(requestBody, "requestBody");
        Intrinsics.checkParameterIsNotNull(progressListener, "progressListener");
        this.a = requestBody;
        this.b = progressListener;
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public com.finogeeks.lib.applet.f.c.v b() {
        return this.a.b();
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public long a() {
        return this.a.a();
    }

    @Override // com.finogeeks.lib.applet.f.c.b0
    public void a(com.finogeeks.lib.applet.f.d.d sink) {
        Intrinsics.checkParameterIsNotNull(sink, "sink");
        com.finogeeks.lib.applet.f.d.d dVarA = com.finogeeks.lib.applet.f.d.n.a(a((com.finogeeks.lib.applet.f.d.t) sink));
        this.a.a(dVarA);
        dVarA.flush();
    }

    private final com.finogeeks.lib.applet.f.d.t a(com.finogeeks.lib.applet.f.d.t tVar) {
        return new a(tVar, tVar);
    }
}
