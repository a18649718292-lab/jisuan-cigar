package com.finogeeks.lib.applet.api.trace;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.sdk.api.AppletTraceHandler;
import com.finogeeks.lib.applet.utils.c1;
import com.huawei.hms.network.embedded.k;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.c0.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletTraceModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/trace/AppletTraceModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "setTraceEnable", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", f.ax, "updateTraceEvents", "(Ljava/lang/String;)V", "", "enableTrace", "Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "Ljava/io/File;", "traceLogFile", "Ljava/io/File;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletTraceModule extends BaseApi {
    private boolean a;
    private File b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.c0.a$a */
    /* JADX INFO: compiled from: AppletTraceModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.c0.a$b */
    /* JADX INFO: compiled from: AppletTraceModule.kt */
    public static final class b implements AppletTraceHandler.Callback {
        final /* synthetic */ ICallback b;

        b(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.AppletTraceHandler.Callback
        public void allowAuthorization(boolean z) {
            if (z) {
                AppletTraceModule.this.a = true;
                this.b.onSuccess(null);
            } else {
                AppletTraceModule.this.a = false;
                CallbackHandlerKt.fail(this.b, "The user declined to enable the backtracking feature.");
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.c0.a$c */
    /* JADX INFO: compiled from: AppletTraceModule.kt */
    static final class c extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<AppletTraceModule>, Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.c = str;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<AppletTraceModule> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            synchronized (AppletTraceModule.this.c.getAppId()) {
                File file = AppletTraceModule.this.b;
                if (file == null) {
                    File file2 = new File(c1.a(AppletTraceModule.this.getContext(), AppletTraceModule.this.c.x().getStoreName(), AppletTraceModule.this.c.getAppId(), AppletTraceModule.this.c.getFinAppConfig().getUserId(), String.valueOf(System.currentTimeMillis())));
                    AppletTraceModule.this.b = file2;
                    file = file2;
                }
                try {
                    FilesKt.appendText$default(file, this.c, null, 2, null);
                } catch (Exception e) {
                    e.printStackTrace();
                    File file3 = new File(c1.a(AppletTraceModule.this.getContext(), AppletTraceModule.this.c.x().getStoreName(), AppletTraceModule.this.c.getAppId(), AppletTraceModule.this.c.getFinAppConfig().getUserId(), String.valueOf(System.currentTimeMillis())));
                    AppletTraceModule.this.b = file3;
                    try {
                        FilesKt.appendText$default(file3, this.c, null, 2, null);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<AppletTraceModule> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletTraceModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setTraceEnable"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (Intrinsics.areEqual(event, "setTraceEnable")) {
            a(param, callback);
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject.optBoolean(k.g)) {
            if (this.a) {
                CallbackHandlerKt.fail(iCallback, "Already enabled, failed to enable again.");
                return;
            }
            AppletTraceHandler appletTraceHandler = FinAppProcessClient.INSTANCE.getAppletTraceHandler();
            if (appletTraceHandler == null) {
                this.a = true;
                iCallback.onSuccess(null);
                return;
            } else {
                appletTraceHandler.requestUserAuthorization(this.c.getL(), this.c.getAppId(), new b(iCallback));
                return;
            }
        }
        if (!this.a) {
            CallbackHandlerKt.fail(iCallback, "Not yet enabled, failed to close.");
            return;
        }
        this.a = false;
        this.b = null;
        iCallback.onSuccess(null);
    }

    public final void a(String events) {
        Intrinsics.checkParameterIsNotNull(events, "events");
        if (this.a) {
            d.a(this, null, new c(events), 1, null);
        }
    }
}
