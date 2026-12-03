package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.i.favorite.AppletFavoriteManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.MenuShareContent;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.ext.v;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.shortcut.CustomShortcutInfo;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IShareAppletHandler;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.utils.a0;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoreMenuHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J-\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007JA\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u0017H\u0007JR\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u0017H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0015\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#J\u0095\u0001\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u00042y\u0010\u0016\u001au\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b()\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(*\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00070&H\u0007J\u0018\u0010-\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0004H\u0007J5\u0010.\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0018\u00010\u0017H\u0000¢\u0006\u0002\b5J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J-\u0010.\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0018\u00010\u0017H\u0000¢\u0006\u0002\b5J \u00106\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004H\u0007J\u0010\u00108\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007JE\u00108\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010:\u001a\u00020\u0004H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0004\u0018\u0001042\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010>J\u0017\u0010=\u001a\u0004\u0018\u0001042\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010?J\u0010\u0010@\u001a\u0002042\u0006\u0010\b\u001a\u00020\tH\u0007J\u0015\u0010@\u001a\u0002042\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\bAJ]\u0010B\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010:\u001a\u00020\u00042\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\bD\u0010EJ\u0018\u0010F\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010*\u001a\u000201H\u0002J\u0010\u0010G\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0015\u0010G\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\bHJ\u0018\u0010I\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010J\u001a\u000204H\u0007J\u001d\u0010I\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010J\u001a\u000204H\u0000¢\u0006\u0002\bKJ\u001d\u0010L\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010M\u001a\u00020\u0004H\u0000¢\u0006\u0002\bNJ(\u0010O\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010P\u001a\u0002042\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010QH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuHelper;", "", "()V", "KET_MINI_PROGRAM_TYPE_MENU_DATA_CALLBACK_ID", "", "TAG", "addToDesktop", "", f.X, "Landroid/content/Context;", "shortcutInfo", "Lcom/finogeeks/lib/applet/modules/shortcut/CustomShortcutInfo;", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "pagePath", "addToDesktop$finapplet_release", "changeAppletFavoriteState", "changeAppletFavoriteState$finapplet_release", "changeMoreMenuVisibility", "checkMenus", "menuIds", "", "callback", "Lkotlin/Function1;", "Lorg/json/JSONArray;", "Lkotlin/ParameterName;", "name", WiseOpenHianalyticsData.UNION_RESULT, "pageWebViewId", "", "checkMenus$finapplet_release", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "clearAppletCache", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "clearAppletCache$finapplet_release", "getMiniProgramTypeMenuData", "menuId", "Lkotlin/Function5;", "appId", "path", "menuItemId", Performance.EntryName.APP_INFO, "Landroid/graphics/Bitmap;", "bitmap", "goToAboutPage", "goToFeedbackPage", "Landroid/app/Activity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "block", "Landroid/os/Bundle;", "", "goToFeedbackPage$finapplet_release", "goToSettingPage", "appTitle", "invokeForwardMenuAction", "htmlWebViewUrl", TypedValues.TransitionType.S_FROM, "invokeForwardMenuAction$finapplet_release", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "isAppletFavorite", "(Landroid/content/Context;)Ljava/lang/Boolean;", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)Ljava/lang/Boolean;", "isEnableAppletDebug", "isEnableAppletDebug$finapplet_release", "miniProgramTypeMenuItemClick", "getMiniProgramTypeMenuDataCallbackId", "miniProgramTypeMenuItemClick$finapplet_release", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "recordAppletShareEvent", "restartApplet", "restartApplet$finapplet_release", "setEnableAppletDebug", "enableAppletDebug", "setEnableAppletDebug$finapplet_release", "showShareAppletDialog", "appletPagePath", "showShareAppletDialog$finapplet_release", "updateAppletFavoriteState", "favorite", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MoreMenuHelper {
    public static final MoreMenuHelper INSTANCE = new MoreMenuHelper();
    public static final String KET_MINI_PROGRAM_TYPE_MENU_DATA_CALLBACK_ID = "miniProgramTypeMenuDataCallbackId";
    private static final String TAG = "MoreMenuHelper";

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    public static final class a extends FinSimpleCallback<Object> {
        final /* synthetic */ FinAppHomeActivity a;

        a(FinAppHomeActivity finAppHomeActivity) {
            this.a = finAppHomeActivity;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FinAppHomeActivity finAppHomeActivity = this.a;
            String string = finAppHomeActivity.getString(R.string.fin_applet_more_menu_cancel_favorite_fail);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…enu_cancel_favorite_fail)");
            v.b(finAppHomeActivity, string);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            FinAppHomeActivity finAppHomeActivity = this.a;
            String string = finAppHomeActivity.getString(R.string.fin_applet_more_menu_cancel_favorite_success);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…_cancel_favorite_success)");
            v.b(finAppHomeActivity, string);
        }
    }

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    public static final class b extends FinSimpleCallback<Object> {
        final /* synthetic */ FinAppHomeActivity a;

        b(FinAppHomeActivity finAppHomeActivity) {
            this.a = finAppHomeActivity;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FinAppHomeActivity finAppHomeActivity = this.a;
            String string = finAppHomeActivity.getString(R.string.fin_applet_more_menu_favorite_fail);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…_more_menu_favorite_fail)");
            v.b(finAppHomeActivity, string);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            FinAppHomeActivity finAppHomeActivity = this.a;
            String string = finAppHomeActivity.getString(R.string.fin_applet_more_menu_favorite_success);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…re_menu_favorite_success)");
            v.b(finAppHomeActivity, string);
        }
    }

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    static final class c<T> implements ValueCallback<String> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ FinAppHomeActivity b;

        c(Function1 function1, FinAppHomeActivity finAppHomeActivity) {
            this.a = function1;
            this.b = finAppHomeActivity;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005d  */
        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) throws JSONException {
            JSONArray jSONArray;
            PageCore pageCore;
            Boolean a0;
            if (str == null || StringsKt.isBlank(str)) {
                this.a.invoke(new JSONArray());
                return;
            }
            try {
                jSONArray = new JSONArray(str);
            } catch (Exception e) {
                e.printStackTrace();
                jSONArray = new JSONArray();
            }
            int length = jSONArray.length();
            if (length < 1) {
                this.a.invoke(jSONArray);
                return;
            }
            if (this.b.a().getC().isGame()) {
                GameManager gameManagerB = GameManager.r.b(this.b);
                if (gameManagerB != null) {
                    a0 = gameManagerB.getM();
                } else {
                    a0 = null;
                }
            } else {
                Page pageR = this.b.a().r();
                if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
                    a0 = null;
                } else {
                    a0 = pageCore.getA0();
                }
            }
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (Intrinsics.areEqual("onShareAppMessage", jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("eventName") : null)) {
                    if (Intrinsics.areEqual((Object) a0, (Object) true)) {
                        jSONObjectOptJSONObject.put("value", true);
                    } else if (Intrinsics.areEqual((Object) a0, (Object) false)) {
                        jSONObjectOptJSONObject.put("value", false);
                    }
                }
            }
            this.a.invoke(jSONArray);
        }
    }

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onConfirm"}, k = 3, mv = {1, 1, 16})
    static final class d implements com.finogeeks.lib.applet.widget.e.f {
        final /* synthetic */ Host a;

        /* JADX INFO: compiled from: MoreMenuHelper.kt */
        static final class a extends Lambda implements Function1<h, Unit> {
            a() {
                super(1);
            }

            public final void a(h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.removeUsedApplet(d.this.a.getAppId());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        d(Host host) {
            this.a = host;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public final void a(String str, boolean z) {
            this.a.a("removeUsedApplet", new a());
        }
    }

    /* JADX INFO: compiled from: MoreMenuHelper.kt */
    static final class e implements Runnable {
        final /* synthetic */ FinAppHomeActivity b;

        e(FinAppHomeActivity finAppHomeActivity) {
            this.b = finAppHomeActivity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.finish();
        }
    }

    private MoreMenuHelper() {
    }

    @JvmStatic
    public static final void addToDesktop(Context context) {
        addToDesktop$default(context, null, 2, null);
    }

    @JvmStatic
    public static final void addToDesktop(Context context, CustomShortcutInfo shortcutInfo) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!(context instanceof FinAppHomeActivity)) {
            context = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) context;
        if (finAppHomeActivity != null) {
            INSTANCE.addToDesktop$finapplet_release(finAppHomeActivity, null, shortcutInfo);
        }
    }

    public static /* synthetic */ void addToDesktop$default(Context context, CustomShortcutInfo customShortcutInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            customShortcutInfo = null;
        }
        addToDesktop(context, customShortcutInfo);
    }

    public static /* synthetic */ void addToDesktop$finapplet_release$default(MoreMenuHelper moreMenuHelper, FinAppHomeActivity finAppHomeActivity, String str, CustomShortcutInfo customShortcutInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            customShortcutInfo = null;
        }
        moreMenuHelper.addToDesktop$finapplet_release(finAppHomeActivity, str, customShortcutInfo);
    }

    @JvmStatic
    public static final void changeMoreMenuVisibility(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!(context instanceof FinAppHomeActivity)) {
            context = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) context;
        if (finAppHomeActivity != null) {
            new CapsuleHandler.MoreButtonClickHandler(finAppHomeActivity.a()).changeDefaultMoreMenuVisibility();
        }
    }

    @JvmStatic
    public static final void checkMenus(Context context, List<String> menuIds, Function1<? super JSONArray, Unit> callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(menuIds, "menuIds");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        INSTANCE.checkMenus$finapplet_release((FinAppHomeActivity) context, null, menuIds, callback);
    }

    @JvmStatic
    public static final void clearAppletCache(Context context) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!(context instanceof FinAppHomeActivity)) {
            context = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) context;
        if (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null) {
            return;
        }
        INSTANCE.clearAppletCache$finapplet_release(appHostA);
    }

    @JvmStatic
    public static final void getMiniProgramTypeMenuData(Context context, String menuId, Function5<? super String, ? super String, ? super String, ? super String, ? super Bitmap, Unit> callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strValueOf = String.valueOf(callback.hashCode());
        com.finogeeks.lib.applet.p009page.view.moremenu.e.a().put(strValueOf, callback);
        miniProgramTypeMenuItemClick$finapplet_release$default(INSTANCE, (FinAppHomeActivity) context, menuId, null, null, null, null, strValueOf, 60, null);
    }

    @JvmStatic
    public static final void goToAboutPage(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IntentsKt.b(context, appId);
    }

    @JvmStatic
    public static final void goToFeedbackPage(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (context instanceof FinAppHomeActivity) {
            goToFeedbackPage$finapplet_release$default(INSTANCE, ((FinAppHomeActivity) context).a(), null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void goToFeedbackPage$finapplet_release$default(MoreMenuHelper moreMenuHelper, Host host, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        moreMenuHelper.goToFeedbackPage$finapplet_release(host, function1);
    }

    @JvmStatic
    public static final void goToSettingPage(Context context, String appId, String appTitle) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appTitle, "appTitle");
        IntentsKt.a(context, appId, appTitle);
    }

    @JvmStatic
    public static final void invokeForwardMenuAction(Context context) throws JSONException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        invokeForwardMenuAction$finapplet_release$default(INSTANCE, ((FinAppHomeActivity) context).a(), null, null, null, null, 30, null);
    }

    public static /* synthetic */ void invokeForwardMenuAction$finapplet_release$default(MoreMenuHelper moreMenuHelper, Host host, String str, Integer num, String str2, String str3, int i, Object obj) throws JSONException {
        String str4 = (i & 2) != 0 ? null : str;
        Integer num2 = (i & 4) != 0 ? null : num;
        String str5 = (i & 8) != 0 ? null : str2;
        if ((i & 16) != 0) {
            str3 = "menu";
        }
        moreMenuHelper.invokeForwardMenuAction$finapplet_release(host, str4, num2, str5, str3);
    }

    private final Boolean isAppletFavorite(FinAppHomeActivity activity) {
        AppletFavoriteManager appletFavoriteManagerA = AppletFavoriteManager.c.a();
        AppHost appHostA = activity.a();
        return appletFavoriteManagerA.a(appHostA.getFinAppConfig().getUserId(), appHostA.getAppId());
    }

    @JvmStatic
    public static final boolean isEnableAppletDebug(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return INSTANCE.isEnableAppletDebug$finapplet_release((FinAppHomeActivity) context);
    }

    public static /* synthetic */ void miniProgramTypeMenuItemClick$finapplet_release$default(MoreMenuHelper moreMenuHelper, FinAppHomeActivity finAppHomeActivity, String str, String str2, Integer num, String str3, String str4, String str5, int i, Object obj) throws JSONException {
        moreMenuHelper.miniProgramTypeMenuItemClick$finapplet_release(finAppHomeActivity, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? "menu" : str4, (i & 64) == 0 ? str5 : null);
    }

    private final void recordAppletShareEvent(FinAppHomeActivity activity, FinAppInfo appInfo) {
        IEventRecorder.a.b(CommonKt.getEventRecorder(), u.g(appInfo.getAppId()), appInfo.getAppVersion(), appInfo.getSequence(), appInfo.isGrayVersion(), appInfo.getFrameworkVersion(), appInfo.getGroupId(), activity.a().x().getApiServer(), System.currentTimeMillis(), appInfo.getFrom(), null, 512, null);
    }

    @JvmStatic
    public static final void restartApplet(Context context) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!(context instanceof FinAppHomeActivity)) {
            context = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) context;
        if (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null) {
            return;
        }
        Host.a(appHostA, null, null, null, 7, null);
    }

    @JvmStatic
    public static final void setEnableAppletDebug(Context context, boolean enableAppletDebug) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        INSTANCE.setEnableAppletDebug$finapplet_release((FinAppHomeActivity) context, enableAppletDebug);
    }

    @JvmStatic
    public static final void updateAppletFavoriteState(Context context, boolean favorite, FinCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        AppletFavoriteManager appletFavoriteManagerA = AppletFavoriteManager.c.a();
        AppHost appHostA = ((FinAppHomeActivity) context).a();
        if (favorite) {
            appletFavoriteManagerA.b(appHostA, callback);
        } else {
            appletFavoriteManagerA.a(appHostA, callback);
        }
    }

    public final /* synthetic */ void addToDesktop$finapplet_release(FinAppHomeActivity activity, String pagePath, CustomShortcutInfo shortcutInfo) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        AppHost appHostA = activity.a();
        FinAppInfo c2 = appHostA.getC();
        if (pagePath == null) {
            Page pageR = appHostA.r();
            pagePath = u.g(pageR != null ? pageR.K : null);
        }
        com.finogeeks.lib.applet.modules.shortcut.a.a(activity, c2, pagePath, shortcutInfo);
    }

    public final /* synthetic */ void changeAppletFavoriteState$finapplet_release(FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        AppletFavoriteManager appletFavoriteManagerA = AppletFavoriteManager.c.a();
        AppHost appHostA = activity.a();
        Boolean boolA = appletFavoriteManagerA.a(appHostA.getFinAppConfig().getUserId(), appHostA.getAppId());
        if (boolA != null) {
            if (boolA.booleanValue()) {
                appletFavoriteManagerA.a(appHostA, new a(activity));
            } else {
                appletFavoriteManagerA.b(appHostA, new b(activity));
            }
        }
    }

    public final /* synthetic */ void checkMenus$finapplet_release(FinAppHomeActivity activity, Integer pageWebViewId, List<String> menuIds, Function1<? super JSONArray, Unit> callback) throws JSONException {
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(menuIds, "menuIds");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        JSONObject jSONObjectPut = new JSONObject().put("menuIds", new JSONArray((Collection) menuIds));
        if (pageWebViewId != null) {
            iIntValue = pageWebViewId.intValue();
        } else {
            Page pageR = activity.a().r();
            iIntValue = s.a(pageR != null ? Integer.valueOf(pageR.getWebViewId()) : null).intValue();
        }
        activity.a().sendToServiceJSBridge("onMenuButtonList", jSONObjectPut.toString(), Integer.valueOf(iIntValue), new c(callback, activity));
    }

    public final /* synthetic */ void clearAppletCache$finapplet_release(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FragmentActivity f0 = host.getL();
        com.finogeeks.lib.applet.widget.e eVar = new com.finogeeks.lib.applet.widget.e(f0);
        eVar.setCancelable(false);
        eVar.setCanceledOnTouchOutside(false);
        eVar.a(f0.getString(R.string.fat_confirm_clear_cache_and_exit));
        eVar.a(f0.getString(R.string.fin_applet_confirm), new d(host));
        eVar.a(f0.getString(R.string.fin_applet_cancel), (View.OnClickListener) null);
        eVar.show();
    }

    public final /* synthetic */ void goToFeedbackPage$finapplet_release(Host host, Function1<? super Bundle, Boolean> block) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        goToFeedbackPage$finapplet_release(host.getL(), host.getC(), block);
    }

    public final /* synthetic */ void invokeForwardMenuAction$finapplet_release(Host host, String pagePath, Integer pageWebViewId, String htmlWebViewUrl, String from) throws JSONException {
        String strG;
        int iIntValue;
        String url;
        PageCore pageCore;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(from, "from");
        FinAppInfo c2 = host.getC();
        Page pageR = host.r();
        boolean zIsGame = c2.isGame();
        if (pagePath != null) {
            strG = pagePath;
        } else {
            strG = u.g(pageR != null ? pageR.K : null);
        }
        if (pageWebViewId != null) {
            iIntValue = pageWebViewId.intValue();
        } else {
            iIntValue = s.a(pageR != null ? Integer.valueOf(pageR.getWebViewId()) : null).intValue();
        }
        JSONObject jSONObject = new JSONObject();
        String appTitle = c2.getAppTitle();
        if (appTitle == null) {
            appTitle = "";
        }
        jSONObject.put(ProtocolActivity.EXTRA_TITLE, appTitle);
        String appDescription = c2.getAppDescription();
        if (appDescription == null) {
            appDescription = "";
        }
        jSONObject.put("desc", appDescription);
        String appThumbnail = c2.getAppThumbnail();
        jSONObject.put("imageUrl", appThumbnail != null ? appThumbnail : "");
        if (!zIsGame) {
            jSONObject.put("path", StringsKt.replace$default(strG, ".html", "", false, 4, (Object) null));
        }
        jSONObject.put(TypedValues.TransitionType.S_FROM, from);
        if (!zIsGame) {
            FinHTMLWebLayout j = (pageR == null || (pageCore = pageR.getPageCore()) == null) ? null : pageCore.getJ();
            if (htmlWebViewUrl != null) {
                url = htmlWebViewUrl;
            } else {
                url = (j == null || !w.b(j)) ? null : j.getUrl();
            }
            if (URLUtil.isNetworkUrl(url)) {
                jSONObject.put("webViewUrl", url);
            }
        }
        host.sendToServiceJSBridge("onShareAppMessage", jSONObject.toString(), Integer.valueOf(iIntValue), null);
    }

    public final /* synthetic */ boolean isEnableAppletDebug$finapplet_release(FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        return new com.finogeeks.lib.applet.i.a.a(activity, activity.a().getAppId()).a();
    }

    public final /* synthetic */ void miniProgramTypeMenuItemClick$finapplet_release(FinAppHomeActivity activity, String menuId, String pagePath, Integer pageWebViewId, String htmlWebViewUrl, String from, String getMiniProgramTypeMenuDataCallbackId) throws JSONException {
        String strG;
        int iIntValue;
        String url;
        PageCore pageCore;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(from, "from");
        FinAppInfo c2 = activity.a().getC();
        if (pagePath != null) {
            strG = pagePath;
        } else {
            Page pageR = activity.a().r();
            strG = u.g(pageR != null ? pageR.K : null);
        }
        if (pageWebViewId != null) {
            iIntValue = pageWebViewId.intValue();
        } else {
            Page pageR2 = activity.a().r();
            iIntValue = s.a(pageR2 != null ? Integer.valueOf(pageR2.getWebViewId()) : null).intValue();
        }
        int i = iIntValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("menuId", menuId != null ? menuId : "");
        String appTitle = c2.getAppTitle();
        if (appTitle == null) {
            appTitle = "";
        }
        jSONObject.put(ProtocolActivity.EXTRA_TITLE, appTitle);
        String appDescription = c2.getAppDescription();
        if (appDescription == null) {
            appDescription = "";
        }
        jSONObject.put("desc", appDescription);
        String appThumbnail = c2.getAppThumbnail();
        jSONObject.put("imageUrl", appThumbnail != null ? appThumbnail : "");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strG, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            iLastIndexOf$default = strG.length();
        }
        if (strG == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = strG.substring(0, iLastIndexOf$default);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        jSONObject.put("path", strSubstring);
        jSONObject.put(TypedValues.TransitionType.S_FROM, from);
        Page pageR3 = activity.a().r();
        FinHTMLWebLayout j = (pageR3 == null || (pageCore = pageR3.getPageCore()) == null) ? null : pageCore.getJ();
        if (htmlWebViewUrl != null) {
            url = htmlWebViewUrl;
        } else {
            url = (j == null || !w.b(j)) ? null : j.getUrl();
        }
        if (URLUtil.isNetworkUrl(url)) {
            jSONObject.put("webViewUrl", url);
        }
        if (getMiniProgramTypeMenuDataCallbackId != null) {
            jSONObject.put(KET_MINI_PROGRAM_TYPE_MENU_DATA_CALLBACK_ID, getMiniProgramTypeMenuDataCallbackId);
        }
        activity.a().sendToServiceJSBridge("onMenuButtonList", jSONObject.toString(), Integer.valueOf(i), null);
    }

    public final /* synthetic */ void restartApplet$finapplet_release(FinAppHomeActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Host.a(activity.a(), null, null, null, 7, null);
    }

    public final /* synthetic */ void setEnableAppletDebug$finapplet_release(FinAppHomeActivity activity, boolean enableAppletDebug) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        AppHost appHostA = activity.a();
        if (appHostA.getFinAppConfig().getAppletDebugMode() == FinAppConfig.AppletDebugMode.appletDebugModeEnable || appHostA.getFinAppConfig().getAppletDebugMode() == FinAppConfig.AppletDebugMode.appletDebugModeForbidden) {
            return;
        }
        com.finogeeks.lib.applet.i.a.a aVar = new com.finogeeks.lib.applet.i.a.a(activity, u.g(appHostA.getC().getAppId()));
        aVar.a(enableAppletDebug);
        if (aVar.a()) {
            String string = activity.getString(R.string.fin_applet_debug_mode, new Object[]{activity.getString(R.string.fin_applet_debug_mode_enable)});
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(\n    …enable)\n                )");
            v.b(activity, string);
        } else {
            String string2 = activity.getString(R.string.fin_applet_debug_mode, new Object[]{activity.getString(R.string.fin_applet_debug_mode_disable)});
            Intrinsics.checkExpressionValueIsNotNull(string2, "activity.getString(\n    …isable)\n                )");
            v.b(activity, string2);
        }
        f1.a().postDelayed(new e(activity), 1500L);
    }

    public final /* synthetic */ void showShareAppletDialog$finapplet_release(FinAppHomeActivity activity, String appletPagePath) {
        IShareAppletHandler iShareAppletHandler;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appletPagePath, "appletPagePath");
        try {
            AppHost appHostA = activity.a();
            FinAppInfo c2 = appHostA.getC();
            String shareAppletHandlerClass = FinAppEnv.INSTANCE.getFinAppConfig().getShareAppletHandlerClass();
            try {
                if (shareAppletHandlerClass == null || shareAppletHandlerClass.length() == 0) {
                    Object objNewInstance = Class.forName("com.finogeeks.mop.share.ShareAppletHandler").getConstructor(Host.class).newInstance(appHostA);
                    if (objNewInstance == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IShareAppletHandler");
                    }
                    iShareAppletHandler = (IShareAppletHandler) objNewInstance;
                } else {
                    Object objNewInstance2 = Class.forName(shareAppletHandlerClass).newInstance();
                    if (objNewInstance2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IShareAppletHandler");
                    }
                    iShareAppletHandler = (IShareAppletHandler) objNewInstance2;
                }
                recordAppletShareEvent(activity, c2);
                String apiServer = c2.getFinStoreConfig().getApiServer();
                String strEncode = URLEncoder.encode(u.n(appletPagePath), Charsets.UTF_8.name());
                Intrinsics.checkExpressionValueIsNotNull(strEncode, "URLEncoder.encode(query, Charsets.UTF_8.name())");
                String strL = u.l(u.m(appletPagePath));
                String string = activity.getString(R.string.fin_applet_router_url_scheme);
                Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…applet_router_url_scheme)");
                FinAppInfo.StartParams startParams = c2.getStartParams();
                String str = string + "://applet/appid/" + u.g(c2.getAppId()) + "?path=" + strL + "&query=" + strEncode + "&scene=1007&shareDepth=" + ((startParams != null ? startParams.shareDepth : 0) + 1);
                String appId = c2.getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                String appTitle = c2.getAppTitle();
                Intrinsics.checkExpressionValueIsNotNull(appTitle, "finAppInfo.appTitle");
                String appDescription = c2.getAppDescription();
                Intrinsics.checkExpressionValueIsNotNull(appDescription, "finAppInfo.appDescription");
                String appAvatar = c2.getAppAvatar();
                Intrinsics.checkExpressionValueIsNotNull(appAvatar, "finAppInfo.appAvatar");
                iShareAppletHandler.onShareApplet(activity, c2, new MenuShareContent(apiServer, appId, appTitle, appDescription, appAvatar, strL, strEncode, str));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void goToFeedbackPage$finapplet_release$default(MoreMenuHelper moreMenuHelper, Activity activity, FinAppInfo finAppInfo, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        moreMenuHelper.goToFeedbackPage$finapplet_release(activity, finAppInfo, function1);
    }

    @JvmStatic
    public static final Boolean isAppletFavorite(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return INSTANCE.isAppletFavorite((FinAppHomeActivity) context);
    }

    public final /* synthetic */ void goToFeedbackPage$finapplet_release(Activity activity, FinAppInfo finAppInfo, Function1<? super Bundle, Boolean> block) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        String strB = com.finogeeks.lib.applet.utils.f.b(activity);
        String appVersion = finAppInfo.getAppVersion();
        String androidSystemVersion = CommonKt.getAndroidSystemVersion();
        String str = Build.BRAND;
        String str2 = Build.MODEL;
        String appAvatar = finAppInfo.getAppAvatar();
        String strSubstringAfterLast$default = appAvatar != null ? StringsKt.substringAfterLast$default(appAvatar, "/", (String) null, 2, (Object) null) : null;
        String language = a0.a.b().getLanguage();
        if (block != null) {
            Bundle bundle = new Bundle();
            bundle.putString(MLApplicationSetting.BundleKeyConstants.AppInfo.APP_NAME, strB);
            bundle.putString("appVersion", appVersion);
            bundle.putString("sdkVersion", "2.54.3");
            bundle.putString("sysType", androidSystemVersion);
            bundle.putString("deviceBrand", str);
            bundle.putString("deviceModel", str2);
            bundle.putString("appLogo", strSubstringAfterLast$default);
            bundle.putString("lang", language);
            if (block.invoke(bundle).booleanValue()) {
                return;
            }
        }
        IntentsKt.d(activity, u.g(finAppInfo.getAppId()));
    }
}
