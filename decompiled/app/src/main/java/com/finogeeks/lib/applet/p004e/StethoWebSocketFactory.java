package com.finogeeks.lib.applet.p004e;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.f.c.h0;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.f.d.f;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.p004e.f.j.k;
import com.finogeeks.lib.applet.p004e.f.j.l;
import com.finogeeks.lib.applet.p004e.f.j.u;
import com.finogeeks.lib.applet.p004e.f.j.v;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.e.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: StethoWebSocketFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/debugger/StethoWebSocketFactory;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket$Factory;", "httpClient", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;)V", "reporter", "Lcom/finogeeks/lib/applet/debugger/inspector/network/NetworkEventReporter;", "kotlin.jvm.PlatformType", "newWebSocket", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocketListener;", "StethoWebSocket", "StethoWebSocketListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class StethoWebSocketFactory implements g0.a {
    private final k b;
    private final x c;

    public StethoWebSocketFactory(x httpClient) {
        Intrinsics.checkParameterIsNotNull(httpClient, "httpClient");
        this.c = httpClient;
        this.b = l.b();
    }

    public g0 a(a0 request, h0 listener) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        String requestId = this.b.a();
        Intrinsics.checkExpressionValueIsNotNull(requestId, "requestId");
        g0 wrappedSocket = this.c.a(request, new b(this, listener, requestId));
        Intrinsics.checkExpressionValueIsNotNull(wrappedSocket, "wrappedSocket");
        return new a(this, wrappedSocket, requestId);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.c$b */
    /* JADX INFO: compiled from: StethoWebSocketFactory.kt */
    public final class b extends h0 {
        private final h0 a;
        private final String b;
        final /* synthetic */ StethoWebSocketFactory c;

        public b(StethoWebSocketFactory stethoWebSocketFactory, h0 listener, String requestId) {
            Intrinsics.checkParameterIsNotNull(listener, "listener");
            Intrinsics.checkParameterIsNotNull(requestId, "requestId");
            this.c = stethoWebSocketFactory;
            this.a = listener;
            this.b = requestId;
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, c0 response) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(response, "response");
            this.a.a(webSocket, response);
            k reporter = this.c.b;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.c.b.a(this.b, webSocket.a().g().toString());
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void b(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            this.a.b(webSocket, i, reason);
            if (i == 1000) {
                try {
                    webSocket.a(i, reason);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, int i, String reason) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(reason, "reason");
            this.a.a(webSocket, i, reason);
            k reporter = this.c.b;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.c.b.a(this.b);
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, Throwable t, c0 c0Var) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(t, "t");
            this.a.a(webSocket, t, c0Var);
            k reporter = this.c.b;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.c.b.d(this.b, t.getMessage());
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, f bytes) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            this.a.a(webSocket, bytes);
            k reporter = this.c.b;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.c.b.b(new u(this.b, bytes.g()));
            }
        }

        @Override // com.finogeeks.lib.applet.f.c.h0
        public void a(g0 webSocket, String text) {
            Intrinsics.checkParameterIsNotNull(webSocket, "webSocket");
            Intrinsics.checkParameterIsNotNull(text, "text");
            this.a.a(webSocket, text);
            k reporter = this.c.b;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.c.b.b(new v(this.b, text));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.c$a */
    /* JADX INFO: compiled from: StethoWebSocketFactory.kt */
    public final class a implements g0 {
        private final k a;
        private final g0 b;
        private final String c;

        public a(StethoWebSocketFactory stethoWebSocketFactory, g0 wrappedSocket, String requestId) {
            Intrinsics.checkParameterIsNotNull(wrappedSocket, "wrappedSocket");
            Intrinsics.checkParameterIsNotNull(requestId, "requestId");
            this.b = wrappedSocket;
            this.c = requestId;
            this.a = l.b();
        }

        @Override // com.finogeeks.lib.applet.f.c.g0
        public boolean a(String text) {
            Intrinsics.checkParameterIsNotNull(text, "text");
            k reporter = this.a;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.a.a(new v(this.c, text));
            }
            return this.b.a(text);
        }

        @Override // com.finogeeks.lib.applet.f.c.g0
        public boolean a(f bytes) {
            Intrinsics.checkParameterIsNotNull(bytes, "bytes");
            k reporter = this.a;
            Intrinsics.checkExpressionValueIsNotNull(reporter, "reporter");
            if (reporter.isEnabled()) {
                this.a.a(new u(this.c, bytes.g()));
            }
            return this.b.a(bytes);
        }

        @Override // com.finogeeks.lib.applet.f.c.g0
        public boolean a(int i, String str) {
            return this.b.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.f.c.g0
        public a0 a() {
            return this.b.a();
        }
    }
}
