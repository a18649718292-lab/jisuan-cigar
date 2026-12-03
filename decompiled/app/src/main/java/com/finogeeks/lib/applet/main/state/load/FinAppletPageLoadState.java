package com.finogeeks.lib.applet.main.state.load;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletPageLoadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/load/FinAppletPageLoadState;", "Lcom/finogeeks/lib/applet/main/state/load/FinAppletLoadState;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "isHotStart", "", "(Lcom/finogeeks/lib/applet/main/host/Host;Z)V", "loadPage", "", "Lcom/google/gson/JsonObject;", "hotStart", "loadPageOnColdStart", "loadPageOnHotStart", "needReLaunchOnHotStart", "onCreate", "onHotStartDirectlyEnd", "path", "", "onPageEvent", "event", ImagesContract.URL, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppletPageLoadState extends com.finogeeks.lib.applet.main.state.load.b {
    private final boolean g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.d$a */
    /* JADX INFO: compiled from: FinAppletPageLoadState.kt */
    static final class a extends Lambda implements Function1<h, Unit> {
        a() {
            super(1);
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.onActive(FinAppletPageLoadState.this.g().getAppId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.d$b */
    /* JADX INFO: compiled from: FinAppletPageLoadState.kt */
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (PlayerWindowManager.INSTANCE.isInFullscreenMode()) {
                PlayerWindowManager.INSTANCE.stopFullscreenMode(FinAppletPageLoadState.this.getE());
            }
            FinContext finContextK = FinAppletPageLoadState.this.k();
            FinAppInfo.StartParams startParams = FinAppletPageLoadState.this.g().getStartParams();
            finContextK.setStartParams(startParams != null ? startParams.deepCopy() : null);
            JsonObject jsonObjectA = FinAppletPageLoadState.this.a(true);
            if (jsonObjectA.entrySet().size() > 0) {
                JSEventListener.a.a((JSEventListener) FinAppletPageLoadState.this.i(), "onServiceReadyDone", jsonObjectA.toString(), (Integer) 0, (ValueCallback) null, 8, (Object) null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletPageLoadState(Host host, boolean z) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.g = z;
    }

    private final void s() {
        if (this.g) {
            u();
        } else {
            t();
            getE().a("onActive", new a());
        }
    }

    private final void t() {
        JsonObject jsonObjectA;
        FinAppInfo.StartParams startParams = g().getStartParams();
        if (startParams == null) {
            k().setStartParams(null);
            String rootPath = b().getRootPath();
            Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
            a(Performance.EntryName.APP_LAUNCH, rootPath);
            jsonObjectA = null;
        } else {
            k().setStartParams(startParams.deepCopy());
            jsonObjectA = a(false);
        }
        i().a(jsonObjectA != null ? jsonObjectA.toString() : null, false);
    }

    private final void u() {
        b bVar = new b();
        f fVarO = o();
        if ((fVarO != null ? fVarO.g() : null) == null) {
            bVar.invoke2();
            a((String) null);
        } else if (!v()) {
            a((String) null);
        } else {
            bVar.invoke2();
            a((String) null);
        }
    }

    private final boolean v() {
        String str;
        String reLaunchMode = g().getReLaunchMode();
        Intrinsics.checkExpressionValueIsNotNull(reLaunchMode, "finAppInfo.reLaunchMode");
        int i = c.a[IFinAppletRequest.ReLaunchMode.valueOf(reLaunchMode).ordinal()];
        if (i == 1) {
            FinAppInfo.StartParams startParams = g().getStartParams();
            if (startParams == null) {
                return false;
            }
            String str2 = startParams.pageURL;
            return ((str2 == null || StringsKt.isBlank(str2)) && ((str = startParams.launchParams) == null || StringsKt.isBlank(str)) && q.a(startParams.referrerInfo)) ? false : true;
        }
        if (i != 2) {
            if (i == 3) {
                return true;
            }
            if (i == 4) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        FinAppInfo.StartParams startParams2 = g().getStartParams();
        if (startParams2 == null) {
            return false;
        }
        String str3 = startParams2.pageURL;
        String str4 = startParams2.launchParams;
        JsonElement jsonElement = startParams2.referrerInfo;
        if ((str3 == null || StringsKt.isBlank(str3)) && ((str4 == null || StringsKt.isBlank(str4)) && q.a(jsonElement))) {
            return false;
        }
        FinAppInfo.StartParams startParams3 = k().getStartParams();
        return (startParams3 != null && Intrinsics.areEqual(str3, startParams3.pageURL) && Intrinsics.areEqual(str4, startParams3.launchParams) && Objects.equals(jsonElement, startParams3.referrerInfo)) ? false : true;
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    public final JsonObject a(boolean z) {
        String str;
        FinAppInfo.StartParams startParams = g().getStartParams();
        String rootPath = startParams != null ? startParams.pageURL : null;
        JsonObject jsonObject = new JsonObject();
        if (rootPath == null || StringsKt.isBlank(rootPath)) {
            rootPath = b().getRootPath();
        } else {
            if (StringsKt.startsWith$default(rootPath, "/", false, 2, (Object) null)) {
                if (rootPath == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                rootPath = rootPath.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(rootPath, "(this as java.lang.String).substring(startIndex)");
            }
            if (!StringsKt.endsWith$default(rootPath, ".html", false, 2, (Object) null)) {
                rootPath = rootPath + ".html";
            }
            jsonObject.addProperty("path", StringsKt.removeSuffix(rootPath, (CharSequence) ".html"));
            b().setShowBackToHomePage(!b().isRootPath(rootPath));
        }
        String str2 = startParams != null ? startParams.launchParams : null;
        StringBuilder sb = new StringBuilder();
        sb.append(rootPath);
        if (str2 != null) {
            str = "?" + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        String string = sb.toString();
        if (z) {
            a("reLaunch", string);
        } else {
            a(Performance.EntryName.APP_LAUNCH, string);
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            Object[] array = new Regex(ContainerUtils.FIELD_DELIMITER).split(str2, 0).toArray(new String[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            JsonObject jsonObject2 = new JsonObject();
            for (String str3 : (String[]) array) {
                if (StringsKt.indexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null) > 0) {
                    List<String> listSplit = new Regex("=").split(str3, 0);
                    jsonObject2.addProperty(listSplit.get(0), listSplit.get(1));
                }
            }
            jsonObject.add(SearchIntents.EXTRA_QUERY, jsonObject2);
        }
        JsonElement jsonElement = startParams != null ? startParams.referrerInfo : null;
        if (jsonElement != null) {
            jsonObject.add("referrerInfo", jsonElement);
        }
        return jsonObject;
    }

    private final void a(String str) {
        Page pageG;
        f fVarO = o();
        if (fVarO != null) {
            fVarO.a(false);
        }
        f fVarO2 = o();
        PageCore pageCore = (fVarO2 == null || (pageG = fVarO2.g()) == null) ? null : pageG.getPageCore();
        Error o = pageCore != null ? pageCore.getO() : null;
        if (o == null) {
            IFinAppletStateManager iFinAppletStateManagerJ = j();
            if (str == null) {
                str = "";
            }
            iFinAppletStateManagerJ.a(EventKt.APPLET_START_TYPE_HOT, str, pageCore != null ? Integer.valueOf(pageCore.getPageId()) : null);
            return;
        }
        j().a(pageCore, o);
        getE().e(true);
    }

    private final void a(String str, String str2) {
        Host e = getE();
        String string = new JSONObject().put(ImagesContract.URL, str2).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(\"url\", url).toString()");
        e.a(str, string, true, (ICallback) null);
    }
}
