package com.finogeeks.lib.applet.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OkHttp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"addProgressResponseListener", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient$Builder;", "progressListener", "Lcom/finogeeks/lib/applet/utils/ProgressResponseListener;", "chunkListener", "Lcom/finogeeks/lib/applet/utils/ChunkReceivedResponseListener;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class k0 {

    /* JADX INFO: compiled from: OkHttp.kt */
    static final class a implements com.finogeeks.lib.applet.f.c.u {
        final /* synthetic */ t0 a;
        final /* synthetic */ l b;

        a(t0 t0Var, l lVar) {
            this.a = t0Var;
            this.b = lVar;
        }

        @Override // com.finogeeks.lib.applet.f.c.u
        public final com.finogeeks.lib.applet.f.c.c0 a(com.finogeeks.lib.applet.f.c.u.a aVar) {
            com.finogeeks.lib.applet.f.c.c0 c0VarA = aVar.a(aVar.a());
            Intrinsics.checkExpressionValueIsNotNull(c0VarA, "chain.proceed(request)");
            com.finogeeks.lib.applet.f.c.d0 d0VarA = c0VarA.a();
            return (d0VarA == null || c0VarA.r()) ? c0VarA : c0VarA.u().a(new ProgressResponseBody(d0VarA, this.a, this.b)).a();
        }
    }

    public static /* synthetic */ com.finogeeks.lib.applet.f.c.x.b a(com.finogeeks.lib.applet.f.c.x.b bVar, t0 t0Var, l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            t0Var = null;
        }
        if ((i & 2) != 0) {
            lVar = null;
        }
        return a(bVar, t0Var, lVar);
    }

    public static final com.finogeeks.lib.applet.f.c.x.b a(com.finogeeks.lib.applet.f.c.x.b addProgressResponseListener, t0 t0Var, l lVar) {
        Intrinsics.checkParameterIsNotNull(addProgressResponseListener, "$this$addProgressResponseListener");
        addProgressResponseListener.a(new a(t0Var, lVar));
        return addProgressResponseListener;
    }
}
