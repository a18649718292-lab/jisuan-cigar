package com.finogeeks.lib.applet.p004e.j2v8;

import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.inspector.V8Inspector;
import com.eclipsesource.v8.inspector.V8InspectorDelegate;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8Messenger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003KLMB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u0014\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u000eJ!\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\nJ#\u0010 \u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b \u0010\u001dJ5\u0010$\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J+\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010&J\u0015\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\"¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b*\u0010\u0016R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R8\u0010;\u001a&\u0012\f\u0012\n 9*\u0004\u0018\u00010808 9*\u0012\u0012\f\u0012\n 9*\u0004\u0018\u00010808\u0018\u00010:078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R0\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0=j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R#\u0010F\u001a\n 9*\u0004\u0018\u00010A0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ERH\u0010I\u001a6\u0012\f\u0012\n 9*\u0004\u0018\u00010\u000b0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0012 9*\u001a\u0012\f\u0012\n 9*\u0004\u0018\u00010\u000b0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger;", "Lcom/eclipsesource/v8/inspector/V8InspectorDelegate;", "Lcom/eclipsesource/v8/V8;", "v8", "Landroid/os/Handler;", "handler", "<init>", "(Lcom/eclipsesource/v8/V8;Landroid/os/Handler;)V", "", "waitFrontendMessageOnPause", "()V", "", "p0", "onResponse", "(Ljava/lang/String;)V", "", "id", "method", "Lorg/json/JSONObject;", "params", "dispatchMessage", "(Ljava/lang/Long;Ljava/lang/String;Lorg/json/JSONObject;)V", "(Ljava/lang/String;Lorg/json/JSONObject;)V", NotificationCompat.CATEGORY_MESSAGE, "getV8Result", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "responseParams", "responseMethod", "handleDebuggerPausedEvent", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "handleDebuggerResumedEvent", "content", "handleScriptParsedEvent", "message", "", "runOnlyWhenPaused", "sendMessage", "(Ljava/lang/Long;Ljava/lang/String;Lorg/json/JSONObject;Z)V", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "isConnected", "setDebuggerConnected", "(Z)V", "setScriptSource$finapplet_release", "setScriptSource", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger$DebuggerState;", "debuggerState", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger$DebuggerState;", "Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "dtoMapper", "Lcom/finogeeks/lib/applet/debugger/json/ObjectMapper;", "mainHandler", "Landroid/os/Handler;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextDispatchId", "Ljava/util/concurrent/atomic/AtomicInteger;", "", "Lcom/finogeeks/lib/applet/debugger/j2v8/V8Messenger$PendingResponse;", "kotlin.jvm.PlatformType", "", "pendingMessageQueue", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "scriptUriToIdMap", "Ljava/util/HashMap;", "Lcom/eclipsesource/v8/inspector/V8Inspector;", "v8Inspector$delegate", "Lkotlin/Lazy;", "getV8Inspector", "()Lcom/eclipsesource/v8/inspector/V8Inspector;", "v8Inspector", "", "", "v8MessageQueue", "Ljava/util/Map;", "Companion", "DebuggerState", "PendingResponse", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8Messenger implements V8InspectorDelegate {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(V8Messenger.class), "v8Inspector", "getV8Inspector()Lcom/eclipsesource/v8/inspector/V8Inspector;"))};
    private Handler a;
    private final com.finogeeks.lib.applet.p004e.h.a b;
    private final Map<String, JSONObject> c;
    private final List<c> d;
    private final AtomicInteger e;
    private b f;
    private final Lazy g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.l$a */
    /* JADX INFO: compiled from: V8Messenger.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.l$b */
    /* JADX INFO: compiled from: V8Messenger.kt */
    public enum b {
        Disconnected,
        Paused,
        Connected
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.l$c */
    /* JADX INFO: compiled from: V8Messenger.kt */
    private static final class c {
        private boolean a;
        private final String b;
        private int c;

        public final int a() {
            return this.c;
        }

        public final String b() {
            return this.b;
        }

        public final boolean c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.b, cVar.b) && this.c == cVar.c;
        }

        public int hashCode() {
            String str = this.b;
            return ((str != null ? str.hashCode() : 0) * 31) + this.c;
        }

        public String toString() {
            return "PendingResponse(method=" + this.b + ", messageId=" + this.c + ")";
        }

        public final void a(boolean z) {
            this.a = z;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.g.l$d */
    /* JADX INFO: compiled from: V8Messenger.kt */
    static final class d extends Lambda implements Function0<V8Inspector> {
        final /* synthetic */ V8 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(V8 v8) {
            super(0);
            this.c = v8;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final V8Inspector invoke() {
            return V8Inspector.createV8Inspector(this.c, V8Messenger.this, "V8Messenger");
        }
    }

    static {
        new a(null);
    }

    public V8Messenger(V8 v8, Handler handler) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        this.b = new com.finogeeks.lib.applet.p004e.h.a();
        new HashMap();
        this.c = Collections.synchronizedMap(new LinkedHashMap());
        this.d = Collections.synchronizedList(new ArrayList());
        this.e = new AtomicInteger(0);
        this.f = b.Disconnected;
        this.a = handler;
        this.g = LazyKt.lazy(new d(v8));
    }

    private final V8Inspector a() {
        Lazy lazy = this.g;
        KProperty kProperty = h[0];
        return (V8Inspector) lazy.getValue();
    }

    private final void a(JSONObject jSONObject, String str) throws JSONException {
        if (this.f == b.Disconnected) {
            a(this, com.finogeeks.lib.applet.p004e.j2v8.c.j.e(), null, 2, null);
        } else if (jSONObject != null) {
            this.f = b.Paused;
            k.i.a(str, jSONObject);
        }
    }

    private final void b() {
        if (this.f == b.Paused) {
            this.f = b.Connected;
        }
    }

    public void onResponse(String p0) throws JSONException {
        Message messageObtainMessage;
        Handler handler;
        Message messageObtainMessage2;
        Handler handler2;
        Message messageObtainMessage3;
        Handler handler3;
        FLog.d$default("V8Messenger", "onResponse " + p0, null, 4, null);
        V8Response v8Response = (V8Response) this.b.a((Object) new JSONObject(p0), V8Response.class);
        String string = ((JSONObject) this.b.a(new com.finogeeks.lib.applet.p004e.client.d.c(new com.finogeeks.lib.applet.p004e.client.d.a("runtime", new JSONObject(p0))), JSONObject.class)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "dtoMapper.convertValue(p…t::class.java).toString()");
        if (v8Response.a()) {
            Handler handler4 = this.a;
            if (handler4 == null || (messageObtainMessage3 = handler4.obtainMessage(2, string)) == null || (handler3 = this.a) == null) {
                return;
            }
            handler3.sendMessage(messageObtainMessage3);
            return;
        }
        JSONObject jSONObject = v8Response.params;
        String str = v8Response.method;
        if (Intrinsics.areEqual(str, com.finogeeks.lib.applet.p004e.j2v8.c.j.b())) {
            k.i.b();
            return;
        }
        if (Intrinsics.areEqual(str, com.finogeeks.lib.applet.p004e.j2v8.c.j.g())) {
            b(jSONObject, p0);
            return;
        }
        if (Intrinsics.areEqual(str, com.finogeeks.lib.applet.p004e.j2v8.c.j.c())) {
            a(jSONObject, str);
            return;
        }
        if (!Intrinsics.areEqual(str, com.finogeeks.lib.applet.p004e.j2v8.c.j.f())) {
            Handler handler5 = this.a;
            if (handler5 == null || (messageObtainMessage = handler5.obtainMessage(2, string)) == null || (handler = this.a) == null) {
                return;
            }
            handler.sendMessage(messageObtainMessage);
            return;
        }
        b();
        Handler handler6 = this.a;
        if (handler6 == null || (messageObtainMessage2 = handler6.obtainMessage(2, string)) == null || (handler2 = this.a) == null) {
            return;
        }
        handler2.sendMessage(messageObtainMessage2);
    }

    public void waitFrontendMessageOnPause() throws JSONException {
        if (this.f != b.Paused) {
            FLog.d$default("V8Messenger", "Debugger paused without connection.  Resuming J2V8", null, 4, null);
            a(this, com.finogeeks.lib.applet.p004e.j2v8.c.j.e(), null, 2, null);
            return;
        }
        Map<String, JSONObject> v8MessageQueue = this.c;
        Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
        if (MapsKt.any(v8MessageQueue)) {
            Map<String, JSONObject> v8MessageQueue2 = this.c;
            Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue2, "v8MessageQueue");
            for (Map.Entry<String, JSONObject> entry : v8MessageQueue2.entrySet()) {
                String k = entry.getKey();
                JSONObject value = entry.getValue();
                FLog.d$default("V8Messenger", "Sending v8 " + k + " with " + value, null, 4, null);
                Long lValueOf = value != null ? Long.valueOf(value.optLong("id")) : null;
                if (value != null) {
                    value.remove("id");
                }
                if (lValueOf != null) {
                    Intrinsics.checkExpressionValueIsNotNull(k, "k");
                    a(lValueOf, k, value);
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(k, "k");
                    a(k, value);
                }
            }
            this.c.clear();
        }
    }

    private final void b(JSONObject jSONObject, String str) {
        Message messageObtainMessage;
        Handler handler;
        g gVar = (g) this.b.a((Object) jSONObject, g.class);
        if (gVar.url.length() > 0) {
            k.i.a(gVar.scriptId, gVar.url);
        }
        String string = ((JSONObject) this.b.a(new com.finogeeks.lib.applet.p004e.client.d.c(new com.finogeeks.lib.applet.p004e.client.d.a("runtime", new JSONObject(str))), JSONObject.class)).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "dtoMapper.convertValue(p…t::class.java).toString()");
        Handler handler2 = this.a;
        if (handler2 == null || (messageObtainMessage = handler2.obtainMessage(2, string)) == null || (handler = this.a) == null) {
            return;
        }
        handler.sendMessage(messageObtainMessage);
    }

    public static /* synthetic */ void a(V8Messenger v8Messenger, String str, JSONObject jSONObject, boolean z, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        v8Messenger.a(str, jSONObject, z);
    }

    public final void a(String message, JSONObject jSONObject, boolean z) throws JSONException {
        Intrinsics.checkParameterIsNotNull(message, "message");
        if (this.f == b.Paused) {
            Map<String, JSONObject> v8MessageQueue = this.c;
            Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
            v8MessageQueue.put(message, jSONObject);
        } else {
            if (z) {
                return;
            }
            a(message, jSONObject);
        }
    }

    public static /* synthetic */ void a(V8Messenger v8Messenger, Long l, String str, JSONObject jSONObject, boolean z, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        v8Messenger.a(l, str, jSONObject, z);
    }

    public final void a(Long l, String message, JSONObject jSONObject, boolean z) throws JSONException {
        Intrinsics.checkParameterIsNotNull(message, "message");
        if (this.f != b.Paused) {
            if (z) {
                return;
            }
            a(l, message, jSONObject);
        } else {
            Map<String, JSONObject> v8MessageQueue = this.c;
            Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
            v8MessageQueue.put(message, jSONObject);
            if (jSONObject != null) {
                jSONObject.put("id", l);
            }
        }
    }

    public final void a(boolean z) {
        this.f = z ? b.Connected : b.Disconnected;
    }

    static /* synthetic */ void a(V8Messenger v8Messenger, String str, JSONObject jSONObject, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        v8Messenger.a(str, jSONObject);
    }

    private final void a(String str, JSONObject jSONObject) throws JSONException {
        Object next;
        int iIncrementAndGet;
        List<c> pendingMessageQueue = this.d;
        Intrinsics.checkExpressionValueIsNotNull(pendingMessageQueue, "pendingMessageQueue");
        Iterator<T> it = pendingMessageQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c cVar = (c) next;
            if (Intrinsics.areEqual(cVar.b(), str) && !cVar.c()) {
                break;
            }
        }
        c cVar2 = (c) next;
        if (cVar2 != null) {
            cVar2.a(true);
            iIncrementAndGet = cVar2.a();
        } else {
            iIncrementAndGet = this.e.incrementAndGet();
        }
        JSONObject jSONObjectPut = new JSONObject().put("id", iIncrementAndGet).put("method", str).put("params", jSONObject);
        FLog.d$default("V8Messenger", "dispatching " + jSONObjectPut, null, 4, null);
        V8Inspector v8InspectorA = a();
        if (v8InspectorA != null) {
            v8InspectorA.dispatchProtocolMessage(jSONObjectPut.toString());
        }
    }

    private final void a(Long l, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", l).put("method", str).put("params", jSONObject);
        FLog.d$default("V8Messenger", "dispatching " + jSONObjectPut, null, 4, null);
        V8Inspector v8InspectorA = a();
        if (v8InspectorA != null) {
            v8InspectorA.dispatchProtocolMessage(jSONObjectPut.toString());
        }
    }

    public final void a(String str) {
        V8Inspector v8InspectorA = a();
        if (v8InspectorA != null) {
            v8InspectorA.dispatchProtocolMessage(String.valueOf(str));
        }
    }
}
