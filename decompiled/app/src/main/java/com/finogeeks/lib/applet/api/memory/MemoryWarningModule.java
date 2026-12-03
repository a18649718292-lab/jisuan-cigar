package com.finogeeks.lib.applet.api.memory;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.k;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.r.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MemoryWarningModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001f\u001a\u00060\u001aR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/api/memory/MemoryWarningModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "registerComponentCallbacks", "unregisterComponentCallbacks", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "isRegistered", "Z", "Lcom/finogeeks/lib/applet/api/memory/MemoryWarningModule$MemoryWarningCallbacks;", "memoryWarningCallbacks$delegate", "Lkotlin/Lazy;", "getMemoryWarningCallbacks", "()Lcom/finogeeks/lib/applet/api/memory/MemoryWarningModule$MemoryWarningCallbacks;", "memoryWarningCallbacks", "Companion", "MemoryWarningCallbacks", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MemoryWarningModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MemoryWarningModule.class), "memoryWarningCallbacks", "getMemoryWarningCallbacks()Lcom/finogeeks/lib/applet/api/memory/MemoryWarningModule$MemoryWarningCallbacks;"))};
    private final Lazy a;
    private boolean b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.r.b$a */
    /* JADX INFO: compiled from: MemoryWarningModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.r.b$b */
    /* JADX INFO: compiled from: MemoryWarningModule.kt */
    private final class b extends com.finogeeks.lib.applet.api.memory.a {
        public b() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) throws JSONException {
            FLog.d$default("MemoryWarningModule", "onTrimMemory: " + i, null, 4, null);
            int i2 = 5;
            if (i > 5) {
                i2 = 10;
                if (i > 10) {
                    i2 = 15;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", i2);
            HostBase.sendToServiceJSBridge$default(MemoryWarningModule.this.c, "onMemoryWarningCallback", jSONObject.toString(), 0, null, 8, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.r.b$c */
    /* JADX INFO: compiled from: MemoryWarningModule.kt */
    static final class c extends Lambda implements Function0<b> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return MemoryWarningModule.this.new b();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryWarningModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = LazyKt.lazy(new c());
    }

    private final b b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (b) lazy.getValue();
    }

    private final void c() {
        if (this.b) {
            return;
        }
        this.c.getL().registerComponentCallbacks(b());
        this.b = true;
    }

    private final void d() {
        if (this.b) {
            this.c.getL().unregisterComponentCallbacks(b());
            this.b = false;
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"onMemoryWarning"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("MemoryWarningModule", "event: " + event + "   param: " + param + ' ', null, 4, null);
        if (event.hashCode() == -515048516 && event.equals("onMemoryWarning")) {
            if (param.optBoolean(k.g)) {
                c();
            } else {
                d();
            }
            callback.onSuccess(null);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        d();
    }
}
