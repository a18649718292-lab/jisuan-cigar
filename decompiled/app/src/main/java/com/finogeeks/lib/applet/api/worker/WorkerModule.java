package com.finogeeks.lib.applet.api.worker;

import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.c0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WorkerModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/api/worker/WorkerModule;", "Lcom/finogeeks/lib/applet/api/SafetyApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "", "onDestroy", "()V", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "callback", "onInvokeAsync", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "", "isWorkerManagerCreated", "Z", "Lcom/finogeeks/lib/applet/api/worker/WorkerManager;", "workerManager$delegate", "Lkotlin/Lazy;", "getWorkerManager", "()Lcom/finogeeks/lib/applet/api/worker/WorkerManager;", "workerManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WorkerModule extends SafetyApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WorkerModule.class), "workerManager", "getWorkerManager()Lcom/finogeeks/lib/applet/api/worker/WorkerManager;"))};
    private boolean b;
    private final Lazy c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.c$a */
    /* JADX INFO: compiled from: WorkerModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.c$b */
    /* JADX INFO: compiled from: WorkerModule.kt */
    public static final class b implements Worker.a {
        final /* synthetic */ SafetyApi.b a;
        final /* synthetic */ String b;

        b(SafetyApi.b bVar, String str) {
            this.a = bVar;
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.api.worker.Worker.a
        public void a() {
            this.a.onSuccess(CallbackHandlerKt.apiOk(this.b));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.h0.c$c */
    /* JADX INFO: compiled from: WorkerModule.kt */
    static final class c extends Lambda implements Function0<WorkerManager> {
        final /* synthetic */ Host c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Host host) {
            super(0);
            this.c = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final WorkerManager invoke() {
            WorkerModule.this.b = true;
            return WorkerManager.d.a(this.c);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = LazyKt.lazy(new c(host));
    }

    private final WorkerManager b() {
        Lazy lazy = this.c;
        KProperty kProperty = d[0];
        return (WorkerManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"createWorker", "postWorkerMessage", "terminateWorker"};
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        if (this.b) {
            b().a();
        }
    }

    @Override // com.finogeeks.lib.applet.api.SafetyApi
    public void a(String str, JSONObject jSONObject, SafetyApi.b callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("WorkerModule", "onInvokeAsync event=" + str + " param=" + jSONObject, null, 4, null);
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -115239447) {
                if (str.equals("postWorkerMessage")) {
                    if (q.b(jSONObject)) {
                        callback.onFail();
                        return;
                    }
                    if (jSONObject == null) {
                        Intrinsics.throwNpe();
                    }
                    if (jSONObject.opt("workerId") == null) {
                        callback.onFail(CallbackHandlerKt.apiFail("param invalid"));
                        return;
                    }
                    Worker workerA = b().a(jSONObject.optLong("workerId"));
                    if (workerA == null) {
                        callback.onFail(CallbackHandlerKt.apiFail(str, "worker not exist"));
                        return;
                    } else {
                        workerA.a(jSONObject);
                        callback.onSuccess(CallbackHandlerKt.apiOk(str));
                        return;
                    }
                }
                return;
            }
            if (iHashCode == 332919103) {
                if (str.equals("terminateWorker")) {
                    if (q.b(jSONObject)) {
                        callback.onFail();
                        return;
                    }
                    if (jSONObject == null) {
                        Intrinsics.throwNpe();
                    }
                    if (jSONObject.opt("workerId") == null) {
                        callback.onFail(CallbackHandlerKt.apiFail("param invalid"));
                        return;
                    }
                    b().b(jSONObject.optLong("workerId"));
                    callback.onSuccess(CallbackHandlerKt.apiOk(str));
                    return;
                }
                return;
            }
            if (iHashCode == 1645687706 && str.equals("createWorker")) {
                if (q.b(jSONObject)) {
                    callback.onFail(CallbackHandlerKt.apiFail("param invalid"));
                    return;
                }
                if (jSONObject == null) {
                    Intrinsics.throwNpe();
                }
                if (jSONObject.opt("workerId") == null || jSONObject.opt(c0.j) == null) {
                    callback.onFail(CallbackHandlerKt.apiFail("param invalid"));
                    return;
                }
                long jOptLong = jSONObject.optLong("workerId");
                String source = jSONObject.optString(c0.j);
                WorkerManager workerManagerB = b();
                Intrinsics.checkExpressionValueIsNotNull(source, "source");
                workerManagerB.a(jOptLong, source, new b(callback, str));
            }
        }
    }
}
