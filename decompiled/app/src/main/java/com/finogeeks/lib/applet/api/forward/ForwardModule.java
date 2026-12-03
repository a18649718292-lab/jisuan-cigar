package com.finogeeks.lib.applet.api.forward;

import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.n.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ForwardModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/api/forward/ForwardModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "hideShareMenu", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "visible", "setForwardMenuVisible", "(Z)V", "showShareMenu", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ForwardModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.n.a$a */
    /* JADX INFO: compiled from: ForwardModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("shareAppMessage", "shareTimeline");
        if (!q.a(jSONObject) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("menus")) != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            arrayListArrayListOf.clear();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (Intrinsics.areEqual(strOptString, "shareAppMessage") || Intrinsics.areEqual(strOptString, "shareTimeline")) {
                    arrayListArrayListOf.add(strOptString);
                }
            }
        }
        if (!arrayListArrayListOf.contains("shareAppMessage") && !arrayListArrayListOf.contains("shareTimeline")) {
            arrayListArrayListOf.add("shareAppMessage");
            arrayListArrayListOf.add("shareTimeline");
        }
        if (arrayListArrayListOf.contains("shareAppMessage")) {
            a(false);
        }
        iCallback.onSuccess(null);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("shareAppMessage");
        if (!q.a(jSONObject) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("menus")) != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            arrayListArrayListOf.clear();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (Intrinsics.areEqual(strOptString, "shareAppMessage") || Intrinsics.areEqual(strOptString, "shareTimeline")) {
                    arrayListArrayListOf.add(strOptString);
                }
            }
        }
        if (arrayListArrayListOf.contains("shareAppMessage") || arrayListArrayListOf.contains("shareTimeline")) {
            a(true);
        }
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"showShareMenu", "hideShareMenu"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1333141828) {
            if (event.equals("hideShareMenu")) {
                a(param, callback);
            }
        } else if (iHashCode == 2071405409 && event.equals("showShareMenu")) {
            b(param, callback);
        }
    }

    private final void a(boolean z) {
        PageCore pageCore;
        if (this.a.getC().isGame()) {
            GameManager.c cVar = GameManager.r;
            FragmentActivity l = this.a.getL();
            if (l == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            GameManager gameManagerB = cVar.b((FinAppHomeActivity) l);
            if (gameManagerB != null) {
                gameManagerB.a(Boolean.valueOf(z));
                return;
            }
            return;
        }
        Page pageR = this.a.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        pageCore.setShowForwardMenuByAppletApi(Boolean.valueOf(z));
    }
}
