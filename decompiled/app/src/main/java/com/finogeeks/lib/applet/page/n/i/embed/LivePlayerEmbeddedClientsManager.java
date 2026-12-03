package com.finogeeks.lib.applet.page.n.i.embed;

import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.page.PageCore;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.HashMap;
import java.util.Map;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePlayerEmbeddedClientsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR7\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u000ej\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b`\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClientsManager;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "", "params", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "widget", "Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClient;", "createLivePlayerEmbeddedClient", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)Lcom/finogeeks/lib/applet/page/components/video/embed/LivePlayerEmbeddedClient;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "clientsMap$delegate", "Lkotlin/Lazy;", "getClientsMap", "()Ljava/util/HashMap;", "clientsMap", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LivePlayerEmbeddedClientsManager {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LivePlayerEmbeddedClientsManager.class), "clientsMap", "getClientsMap()Ljava/util/HashMap;"))};
    private final Lazy a = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.b$a */
    /* JADX INFO: compiled from: LivePlayerEmbeddedClientsManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.i.a.b$b */
    /* JADX INFO: compiled from: LivePlayerEmbeddedClientsManager.kt */
    static final class b extends Lambda implements Function0<HashMap<String, LivePlayerEmbeddedClient>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, LivePlayerEmbeddedClient> invoke() {
            return new HashMap<>();
        }
    }

    static {
        new a(null);
    }

    private final HashMap<String, LivePlayerEmbeddedClient> a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (HashMap) lazy.getValue();
    }

    public final LivePlayerEmbeddedClient a(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        try {
            ShowNativeViewParams showNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(params.get("data"), ShowNativeViewParams.class);
            LivePlayerEmbeddedClient livePlayerEmbeddedClient = a().get(showNativeViewParams.getNativeViewId());
            if (livePlayerEmbeddedClient != null) {
                return livePlayerEmbeddedClient;
            }
            LivePlayerEmbeddedClient livePlayerEmbeddedClient2 = new LivePlayerEmbeddedClient(pageCore, params, widget);
            a().put(showNativeViewParams.getNativeViewId(), livePlayerEmbeddedClient2);
            return livePlayerEmbeddedClient2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
