package com.finogeeks.lib.applet.main;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import java.util.HashMap;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletUpdateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nR'\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/main/AppletUpdateManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "hasNewVersion", "", "onCheckForUpdate", "(Z)V", "hasDownloadedApplet", "success", "onDownloadApplet", "(ZZ)V", "onGetAppletInfo", "onLaunchCalled", "()V", "onUpdate", "Ljava/util/HashMap;", "", "appletUpdateStatus$delegate", "Lkotlin/Lazy;", "getAppletUpdateStatus", "()Ljava/util/HashMap;", "appletUpdateStatus", "Lcom/finogeeks/lib/applet/main/host/Host;", "isLaunchCalled", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletUpdateManager {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletUpdateManager.class), "appletUpdateStatus", "getAppletUpdateStatus()Ljava/util/HashMap;"))};
    private boolean a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.a$a */
    /* JADX INFO: compiled from: AppletUpdateManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.a$b */
    /* JADX INFO: compiled from: AppletUpdateManager.kt */
    static final class b extends Lambda implements Function0<HashMap<String, Boolean>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, Boolean> invoke() {
            return new HashMap<>();
        }
    }

    static {
        new a(null);
    }

    public AppletUpdateManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.b = LazyKt.lazy(b.b);
    }

    private final HashMap<String, Boolean> b() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (HashMap) lazy.getValue();
    }

    public final void a() {
        this.a = true;
        Boolean boolRemove = b().remove("hasNewVersion");
        if (boolRemove != null) {
            a(boolRemove.booleanValue());
        }
        Boolean boolRemove2 = b().remove("updateSuccess");
        if (boolRemove2 != null) {
            b(boolRemove2.booleanValue());
        }
    }

    public final void b(boolean z, boolean z2) {
        if (z) {
            if (!this.a) {
                b().put("hasNewVersion", Boolean.valueOf(z2));
            } else {
                b().remove("hasNewVersion");
                a(z2);
            }
        }
    }

    private final void b(boolean z) {
        String string = new JSONObject().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().toString()");
        HostBase.sendToServiceJSBridge$default(this.c, z ? "onUpdateReady" : "onUpdateFailed", string, 0, null, 8, null);
    }

    private final void a(boolean z) {
        String string = new JSONObject().put("hasUpdate", z).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(UPDATE_…hasNewVersion).toString()");
        HostBase.sendToServiceJSBridge$default(this.c, "onCheckForUpdate", string, 0, null, 8, null);
    }

    public final void a(boolean z, boolean z2) {
        if (z) {
            if (this.a) {
                b().remove("updateSuccess");
                b(z2);
            } else {
                b().put("updateSuccess", Boolean.valueOf(z2));
            }
        }
    }
}
