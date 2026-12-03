package com.finogeeks.lib.applet.api.network;

import android.app.Application;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundFetchModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/api/network/BackgroundFetchModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/api/network/BackgroundFetchHandler;", "backgroundFetchHandler$delegate", "Lkotlin/Lazy;", "getBackgroundFetchHandler", "()Lcom/finogeeks/lib/applet/api/network/BackgroundFetchHandler;", "backgroundFetchHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundFetchModule extends BaseApi {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundFetchModule.class), "backgroundFetchHandler", "getBackgroundFetchHandler()Lcom/finogeeks/lib/applet/api/network/BackgroundFetchHandler;"))};
    private final Lazy a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.e$a */
    /* JADX INFO: compiled from: BackgroundFetchModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.t.e$b */
    /* JADX INFO: compiled from: BackgroundFetchModule.kt */
    static final class b extends Lambda implements Function0<BackgroundFetchHandler> {
        final /* synthetic */ Host b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Host host) {
            super(0);
            this.b = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final BackgroundFetchHandler invoke() {
            Application application = this.b.getL().getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "host.activity.application");
            return new BackgroundFetchHandler(application, this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundFetchModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = LazyKt.lazy(new b(host));
    }

    private final BackgroundFetchHandler b() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (BackgroundFetchHandler) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("BackgroundFetchModule", "invoke: " + event + " ; param: " + param, null, 4, null);
        int iHashCode = event.hashCode();
        if (iHashCode != -1186483293) {
            if (iHashCode != 865788591) {
                if (iHashCode == 1208162496 && event.equals("getBackgroundFetchData")) {
                    b().a(event, param, callback);
                    return;
                }
            } else if (event.equals("setBackgroundFetchToken")) {
                b().c(event, param, callback);
                return;
            }
        } else if (event.equals("getBackgroundFetchToken")) {
            b().b(event, param, callback);
            return;
        }
        callback.onFail();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setBackgroundFetchToken", "getBackgroundFetchToken", "getBackgroundFetchData"};
    }
}
