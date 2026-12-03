package com.finogeeks.lib.applet.api.ui;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.page.Page;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TabBarModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ/\u0010 \u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/api/ui/TabBarModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lkotlin/Function1;", "", com.umeng.ccg.a.z, "doWithIndex", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/page/AppPage;", "page", "removeTabBarBadge", "(Lcom/finogeeks/lib/applet/page/AppPage;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "setTabBarBadge", "setTabBarItem", "setTabBarStyle", "", "show", "showTabBar", "(Lcom/finogeeks/lib/applet/page/AppPage;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;Z)V", "showTabBarRedDot", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TabBarModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g$a */
    /* JADX INFO: compiled from: TabBarModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g$b */
    /* JADX INFO: compiled from: TabBarModule.kt */
    static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.page.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.finogeeks.lib.applet.page.b bVar) {
            super(1);
            this.b = bVar;
        }

        public final void a(int i) {
            this.b.a(i, (String) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g$c */
    /* JADX INFO: compiled from: TabBarModule.kt */
    static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ com.finogeeks.lib.applet.page.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(JSONObject jSONObject, com.finogeeks.lib.applet.page.b bVar) {
            super(1);
            this.b = jSONObject;
            this.c = bVar;
        }

        public final void a(int i) {
            this.c.a(i, this.b.optString("text"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g$d */
    /* JADX INFO: compiled from: TabBarModule.kt */
    static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ com.finogeeks.lib.applet.page.b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(JSONObject jSONObject, com.finogeeks.lib.applet.page.b bVar) {
            super(1);
            this.b = jSONObject;
            this.c = bVar;
        }

        public final void a(int i) {
            this.c.a(i, this.b.has("text") ? this.b.optString("text") : null, this.b.optString("iconPath"), this.b.optString("selectedIconPath"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.g$e */
    /* JADX INFO: compiled from: TabBarModule.kt */
    static final class e extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.page.b b;
        final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.finogeeks.lib.applet.page.b bVar, boolean z) {
            super(1);
            this.b = bVar;
            this.c = z;
        }

        public final void a(int i) {
            this.b.a(i, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        a(jSONObject, iCallback, new b(bVar));
    }

    private final void b(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        a(jSONObject, iCallback, new c(jSONObject, bVar));
    }

    private final void c(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        a(jSONObject, iCallback, new d(jSONObject, bVar));
    }

    private final void d(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback) {
        bVar.a(jSONObject.optString(TypedValues.Custom.S_COLOR), jSONObject.optString("selectedColor"), jSONObject.optString("backgroundColor"), jSONObject.optString("borderStyle"));
        iCallback.onSuccess(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        f b2 = this.a.getB();
        Page pageG = b2 != null ? b2.g() : null;
        if (pageG == null) {
            CallbackHandlerKt.fail(callback, "not TabBar page");
        }
        com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageG;
        if (pageG.x.isCustomTabBar()) {
            CallbackHandlerKt.fail(callback, "custom TabBar");
            return;
        }
        if (!bVar.y()) {
            CallbackHandlerKt.fail(callback, "not TabBar page");
            return;
        }
        switch (event.hashCode()) {
            case -822886285:
                if (event.equals("showTabBarRedDot")) {
                    b(bVar, param, callback, true);
                }
                break;
            case -746243005:
                if (event.equals("setTabBarBadge")) {
                    b(bVar, param, callback);
                }
                break;
            case -729956783:
                if (event.equals("setTabBarStyle")) {
                    d(bVar, param, callback);
                }
                break;
            case -604604703:
                if (event.equals("removeTabBarBadge")) {
                    a(bVar, param, callback);
                }
                break;
            case -36928712:
                if (event.equals("hideTabBarRedDot")) {
                    b(bVar, param, callback, false);
                }
                break;
            case 253249139:
                if (event.equals("setTabBarItem")) {
                    c(bVar, param, callback);
                }
                break;
            case 361623584:
                if (event.equals("hideTabBar")) {
                    a(bVar, param, callback, false);
                }
                break;
            case 793671067:
                if (event.equals("showTabBar")) {
                    a(bVar, param, callback, true);
                }
                break;
        }
    }

    private final void a(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback, boolean z) {
        bVar.b(z, jSONObject.optBoolean("animation"));
        iCallback.onSuccess(null);
    }

    private final void b(com.finogeeks.lib.applet.page.b bVar, JSONObject jSONObject, ICallback iCallback, boolean z) throws JSONException {
        a(jSONObject, iCallback, new e(bVar, z));
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setTabBarBadge", "removeTabBarBadge", "showTabBarRedDot", "hideTabBarRedDot", "showTabBar", "hideTabBar", "setTabBarStyle", "setTabBarItem"};
    }

    private final void a(JSONObject jSONObject, ICallback iCallback, Function1<? super Integer, Unit> function1) throws JSONException {
        if (jSONObject.has("index")) {
            int i = jSONObject.getInt("index");
            if (i < 0) {
                iCallback.onFail();
                return;
            } else {
                function1.invoke(Integer.valueOf(i));
                iCallback.onSuccess(null);
                return;
            }
        }
        iCallback.onFail();
    }
}
