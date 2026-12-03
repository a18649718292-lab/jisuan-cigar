package com.finogeeks.lib.applet.utils;

import com.dothantech.data.DzTagObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.s0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OkHttp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/utils/ProgressResponseBody;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/ResponseBody;", "responseBody", "progressListener", "Lcom/finogeeks/lib/applet/utils/ProgressResponseListener;", "chunkListener", "Lcom/finogeeks/lib/applet/utils/ChunkReceivedResponseListener;", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/ResponseBody;Lcom/finogeeks/lib/applet/utils/ProgressResponseListener;Lcom/finogeeks/lib/applet/utils/ChunkReceivedResponseListener;)V", "bufferedSource", "Lcom/finogeeks/lib/applet/externallib/okio/BufferedSource;", "contentLength", "", "contentType", "Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;", com.huawei.hms.network.embedded.c0.j, "Lcom/finogeeks/lib/applet/externallib/okio/Source;", "isEventStream", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ProgressResponseBody extends com.finogeeks.lib.applet.f.c.d0 {
    private com.finogeeks.lib.applet.f.d.e c;
    private final com.finogeeks.lib.applet.f.c.d0 d;
    private final t0 e;
    private final l f;

    public ProgressResponseBody(com.finogeeks.lib.applet.f.c.d0 responseBody, t0 t0Var, l lVar) {
        Intrinsics.checkParameterIsNotNull(responseBody, "responseBody");
        this.d = responseBody;
        this.e = t0Var;
        this.f = lVar;
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public long d() {
        return this.d.d();
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public com.finogeeks.lib.applet.f.c.v e() {
        return this.d.e();
    }

    @Override // com.finogeeks.lib.applet.f.c.d0
    public com.finogeeks.lib.applet.f.d.e q() {
        if (this.c == null) {
            com.finogeeks.lib.applet.f.d.e eVarQ = this.d.q();
            Intrinsics.checkExpressionValueIsNotNull(eVarQ, "responseBody.source()");
            this.c = com.finogeeks.lib.applet.f.d.n.a(a(eVarQ, m0.a(e())));
        }
        com.finogeeks.lib.applet.f.d.e eVar = this.c;
        if (eVar == null) {
            Intrinsics.throwNpe();
        }
        return eVar;
    }

    private final com.finogeeks.lib.applet.f.d.u a(com.finogeeks.lib.applet.f.d.u uVar, boolean z) {
        return new a(z, uVar, uVar);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.s0$a */
    /* JADX INFO: compiled from: OkHttp.kt */
    public static final class a extends com.finogeeks.lib.applet.f.d.i {
        private final com.finogeeks.lib.applet.f.d.f c;
        private final com.finogeeks.lib.applet.f.d.f d;
        private long e;
        private com.finogeeks.lib.applet.f.d.c f;
        final /* synthetic */ boolean h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, com.finogeeks.lib.applet.f.d.u uVar, com.finogeeks.lib.applet.f.d.u uVar2) {
            super(uVar2);
            this.h = z;
            this.c = com.finogeeks.lib.applet.f.d.f.c(DzTagObject.XmlSerializerNewLine);
            this.d = com.finogeeks.lib.applet.f.d.f.c("\n\n");
            this.f = new com.finogeeks.lib.applet.f.d.c();
        }

        private final void a(boolean z, long j, long j2, boolean z2, com.finogeeks.lib.applet.f.d.c cVar) {
            l lVar = ProgressResponseBody.this.f;
            if (lVar != null) {
                if (z) {
                    a(lVar, z2, j2, cVar, j);
                } else {
                    b(lVar, z2, j2, cVar, j);
                }
            }
        }

        private final void b(l lVar, boolean z, long j, com.finogeeks.lib.applet.f.d.c cVar, long j2) {
            if (z) {
                lVar.a(null, j, true);
                return;
            }
            com.finogeeks.lib.applet.f.d.c cVar2 = new com.finogeeks.lib.applet.f.d.c();
            cVar.a(cVar2, this.e, j2);
            lVar.a(cVar2.k(), j, false);
        }

        @Override // com.finogeeks.lib.applet.f.d.i, com.finogeeks.lib.applet.f.d.u
        public long c(com.finogeeks.lib.applet.f.d.c sink, long j) {
            Intrinsics.checkParameterIsNotNull(sink, "sink");
            long jC = super.c(sink, j);
            boolean z = jC == -1;
            long jD = ProgressResponseBody.this.d.d();
            a(this.h, jC, jD, z, sink);
            if (!z) {
                this.e += jC;
            }
            t0 t0Var = ProgressResponseBody.this.e;
            if (t0Var != null) {
                t0Var.a(this.e, jD, z);
            }
            return jC;
        }

        private final void a(l lVar, boolean z, long j, com.finogeeks.lib.applet.f.d.c cVar, long j2) {
            if (z) {
                if (this.f.v() > 0) {
                    lVar.a(this.f.k(), j, false);
                    this.f.e();
                    lVar.a(null, j, true);
                    return;
                }
                lVar.a(null, j, true);
                return;
            }
            this.f.b(cVar, j2);
            while (true) {
                long jB = this.f.b(this.c);
                if (jB == -1) {
                    jB = this.f.b(this.d);
                }
                if (jB == -1) {
                    break;
                }
                com.finogeeks.lib.applet.f.d.c cVar2 = new com.finogeeks.lib.applet.f.d.c();
                this.f.c(cVar2, jB + ((long) 2));
                lVar.a(cVar2.k(), j, false);
            }
            if (this.f.v() >= 1048576) {
                lVar.a(this.f.k(), j, false);
                this.f.e();
            }
        }
    }
}
