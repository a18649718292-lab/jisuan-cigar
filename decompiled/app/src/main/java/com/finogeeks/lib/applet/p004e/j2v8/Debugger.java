package com.finogeeks.lib.applet.p004e.j2v8;

import android.os.Handler;
import com.finogeeks.lib.applet.f.c.g0;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.f.i.c;
import com.huawei.hms.network.embedded.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Debugger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\nJ\u0017\u0010!\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\nJ%\u0010%\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0002¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0002¢\u0006\u0004\b'\u0010&J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b-\u0010\nJ\u0017\u0010.\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b.\u0010\nJ\u0017\u0010/\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b/\u0010\nJ\u0017\u00100\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b0\u0010\nJ\u0017\u00101\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b1\u0010\nJ\u0017\u00102\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b2\u0010\nJ\u0017\u00103\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u0010\nJ\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\fR\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020(058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010ER\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010F¨\u0006H"}, d2 = {"Lcom/finogeeks/lib/applet/debugger/j2v8/Debugger;", "", "Lcom/finogeeks/lib/applet/debugger/j2v8/ScriptSourceProvider;", "scriptSourceProvider", "<init>", "(Lcom/finogeeks/lib/applet/debugger/j2v8/ScriptSourceProvider;)V", "Lorg/json/JSONObject;", "params", "", "disable", "(Lorg/json/JSONObject;)V", k.g, "()V", "Lcom/finogeeks/lib/applet/debugger/inspector/jsonrpc/JsonRpcResult;", "evaluateOnCallFrame", "(Lorg/json/JSONObject;)Lcom/finogeeks/lib/applet/debugger/inspector/jsonrpc/JsonRpcResult;", "getPossibleBreakpoints", "getScriptSource", "Landroid/os/Handler;", "v8Executor", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;", "v8Messenger", "initialize", "(Landroid/os/Handler;Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "socket", "onConnected", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;)V", "onDisconnect", "onScriptsChanged$finapplet_release", "onScriptsChanged", "pause", "removeBreakpoint", "resume", "T", "Lkotlin/Function0;", com.umeng.ccg.a.z, "runStethoAndV8Safely", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runStethoSafely", "", "method", "paramsObject", "sendMessageToV8", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "setBreakpointByUrl", "setBreakpointsActive", "setScriptSource", "setSkipAllPauses", "stepInto", "stepOut", "stepOver", "validateV8Initialized", "", "breakpointsAdded", "Ljava/util/List;", "Lcom/finogeeks/lib/applet/debugger/inspector/jsonrpc/JsonRpcPeer;", "connectedPeer", "Lcom/finogeeks/lib/applet/debugger/inspector/jsonrpc/JsonRpcPeer;", "connectedSocket", "Lcom/finogeeks/lib/applet/externallib/okhttp3/WebSocket;", "Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "dtoMapper", "Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "getDtoMapper", "()Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "setDtoMapper", "(Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;)V", "Lcom/finogeeks/lib/applet/debugger/j2v8/ScriptSourceProvider;", "Landroid/os/Handler;", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class Debugger {
    private com.finogeeks.lib.applet.p004e.h.a a;
    private Handler b;
    private V8Messenger c;
    private c d;
    private final List<String> e;
    private final h f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.a$a */
    /* JADX INFO: compiled from: Debugger.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.a$b */
    /* JADX INFO: compiled from: Debugger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.a$b$a */
        /* JADX INFO: compiled from: Debugger.kt */
        static final class a implements Runnable {
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            a(String str, b bVar) {
                this.b = str;
                this.c = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                V8Messenger v8Messenger = Debugger.this.c;
                if (v8Messenger != null) {
                    V8Messenger.a(v8Messenger, c.j.d(), new JSONObject().put("breakpointId", this.b), false, 4, null);
                }
            }
        }

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            for (String str : Debugger.this.e) {
                Handler handler = Debugger.this.b;
                if (handler != null) {
                    handler.post(new a(str, this));
                }
            }
            Debugger.this.e.clear();
            V8Messenger v8Messenger = Debugger.this.c;
            if (v8Messenger == null) {
                return null;
            }
            v8Messenger.a(false);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public Debugger(h scriptSourceProvider) {
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        this.f = scriptSourceProvider;
        this.a = new com.finogeeks.lib.applet.p004e.h.a();
        this.e = new ArrayList();
    }

    public final void a(g0 socket) {
        Intrinsics.checkParameterIsNotNull(socket, "socket");
    }

    public final void a(Handler v8Executor, V8Messenger v8Messenger) {
        Intrinsics.checkParameterIsNotNull(v8Executor, "v8Executor");
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
        this.b = v8Executor;
        this.c = v8Messenger;
    }

    public final void b() {
        FLog.d$default("Debugger", "Disconnecting from Chrome", null, 4, null);
        a(new b());
    }

    public final void c() {
        Collection<String> collectionA = this.f.a();
        ArrayList<f> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionA, 10));
        Iterator<T> it = collectionA.iterator();
        while (it.hasNext()) {
            arrayList.add(new f((String) it.next(), null, 2, null));
        }
        for (f fVar : arrayList) {
            c cVar = this.d;
            if (cVar != null) {
                cVar.a(c.j.g(), fVar, null);
            }
        }
    }

    public final void a() {
        V8Messenger v8Messenger = this.c;
        if (v8Messenger != null) {
            v8Messenger.a(true);
        }
    }

    public final void b(JSONObject jSONObject) {
        i request = (i) this.a.a((Object) (jSONObject != null ? jSONObject.optJSONObject("params") : null), i.class);
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        j jVar = new j(request);
        if (this.e.contains(jVar.breakpointId)) {
            return;
        }
        this.e.add(jVar.breakpointId);
    }

    public final void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("params") : null;
        List<String> list = this.e;
        String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.getString("breakpointId") : null;
        if (list == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
        TypeIntrinsics.asMutableCollection(list).remove(string);
    }

    private final <T> T a(Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (Throwable th) {
            FLog.w("Debugger", "Unable to perform ", th);
            return null;
        }
    }
}
