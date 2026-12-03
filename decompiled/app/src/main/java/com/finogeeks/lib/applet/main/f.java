package com.finogeeks.lib.applet.main;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.TabItemInfo;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.OnPageChangeListener;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.common.internal.ImagesContract;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PageManager.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public static String k;
    private final FragmentActivity a;
    private final Host b;
    private final boolean c;
    private final AppConfig d;
    private final com.finogeeks.lib.applet.page.h e;
    public String f;
    private final com.finogeeks.lib.applet.api.f g;
    private final OnPageChangeListener h;
    private final AppService i;
    private final Map<String, Page> j = new HashMap();

    /* JADX INFO: compiled from: PageManager.java */
    class a implements Function0<Boolean> {
        final /* synthetic */ String b;

        a(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.m(this.b));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class b implements Function0<Boolean> {
        b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.m());
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class c implements Function0<Boolean> {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.h(com.finogeeks.lib.applet.modules.ext.q.a(this.b, "textStyle", "dark")));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class d implements Function0<Boolean> {
        final /* synthetic */ String b;

        d(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.k(this.b));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class e implements Runnable {
        final /* synthetic */ Page b;
        final /* synthetic */ String c;

        e(Page page, String str) {
            this.b = page;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MAX);
            this.b.C.k();
            f.this.b.c(this.c);
            this.b.setKeepPage(false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PageManager.java */
    class C0112f implements Function1<Page, Boolean> {
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;

        C0112f(f fVar, boolean z, String str) {
            this.b = z;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Page page) {
            return Boolean.valueOf(page.a(this.b, this.c));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class g implements Function1<Page, Boolean> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        g(f fVar, String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Page page) {
            return Boolean.valueOf(page.a(this.b, this.c));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class h implements Function1<Page, Boolean> {
        h(f fVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Page page) {
            return Boolean.valueOf(page.q());
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class i implements Function1<Page, Boolean> {
        i(f fVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Page page) {
            return Boolean.valueOf(page.r());
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class j implements Runnable {
        final /* synthetic */ com.finogeeks.lib.applet.page.b b;

        j(f fVar, com.finogeeks.lib.applet.page.b bVar) {
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.F();
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class k implements Function0<Boolean> {
        final /* synthetic */ String b;

        k(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.g(com.finogeeks.lib.applet.modules.ext.q.a(this.b, "backgroundColor", (String) null)));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class l implements Function0<Boolean> {
        final /* synthetic */ String b;

        l(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.j(com.finogeeks.lib.applet.modules.ext.q.a(this.b, ProtocolActivity.EXTRA_TITLE, "")));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class m implements Function0<Boolean> {
        final /* synthetic */ String b;

        m(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.i(this.b));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class n implements Function0<Boolean> {
        n() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.o());
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class o implements Function0<Boolean> {
        o() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.n());
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class p implements Function0<Boolean> {
        final /* synthetic */ String b;

        p(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.a(false, this.b));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class q implements Function0<Boolean> {
        final /* synthetic */ String b;

        q(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.a(true, this.b));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class r implements Function0<Boolean> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        r(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.d(this.b, this.c));
        }
    }

    /* JADX INFO: compiled from: PageManager.java */
    class s implements Function0<Boolean> {
        final /* synthetic */ String b;

        s(String str) {
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(f.this.l(this.b));
        }
    }

    public f(FragmentActivity fragmentActivity, Host host, com.finogeeks.lib.applet.api.f fVar, AppService appService) {
        this.a = fragmentActivity;
        this.b = host;
        this.c = host.isComponent();
        this.d = host.getAppConfig();
        this.g = fVar;
        this.i = appService;
        com.finogeeks.lib.applet.page.h hVar = new com.finogeeks.lib.applet.page.h(fragmentActivity);
        this.e = hVar;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimator(2, d(com.finogeeks.lib.applet.modules.ext.k.b(host)));
        layoutTransition.setAnimator(3, e(com.finogeeks.lib.applet.modules.ext.k.b(host)));
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setStartDelay(0, 0L);
        layoutTransition.setStartDelay(1, 0L);
        layoutTransition.setDuration(2, 300L);
        layoutTransition.setDuration(3, 300L);
        layoutTransition.setDuration(0, 300L);
        layoutTransition.setDuration(1, 300L);
        hVar.setLayoutTransition(layoutTransition);
        OnPageChangeListener onPageChangeListener = new OnPageChangeListener(host);
        this.h = onPageChangeListener;
        hVar.addOnLayoutChangeListener(onPageChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(String str) {
        String strOptString;
        int iOptInt;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString("frontColor", AppConfig.COLOR_000000);
            String strOptString3 = jSONObject.optString("backgroundColor", AppConfig.COLOR_FFFFFF);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("animation");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("duration");
                strOptString = jSONObjectOptJSONObject.optString("timingFunc");
            } else {
                strOptString = null;
                iOptInt = 0;
            }
            return a(strOptString2, strOptString3, iOptInt, strOptString);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            FLog.d("PageManager", "setNavigationBarTitle failed, title is null");
            return false;
        }
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "setNavigationBarTitle failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return true;
        }
        ((com.finogeeks.lib.applet.page.b) pageG).setNavigationBarTitle(str);
        return true;
    }

    private void k() {
        LayoutTransition layoutTransition = this.e.getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.disableTransitionType(2);
            layoutTransition.disableTransitionType(3);
            layoutTransition.disableTransitionType(0);
            layoutTransition.disableTransitionType(1);
            layoutTransition.disableTransitionType(4);
        }
    }

    private void l() {
        LayoutTransition layoutTransition = this.e.getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.enableTransitionType(2);
            layoutTransition.enableTransitionType(3);
            layoutTransition.enableTransitionType(0);
            layoutTransition.enableTransitionType(1);
            layoutTransition.enableTransitionType(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(String str) {
        return a(str, new i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "hideNavigationBarLoading failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return true;
        }
        ((com.finogeeks.lib.applet.page.b) pageG).v();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "showNavigationBarLoading failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return true;
        }
        ((com.finogeeks.lib.applet.page.b) pageG).G();
        return true;
    }

    public int h() {
        Page pageG = g();
        if (pageG != null) {
            return pageG.getWebViewId();
        }
        return 0;
    }

    private Animator e(int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, "Alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat((Object) null, "translationX", 0.0f, i2));
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "hideHomeButton failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return false;
        }
        com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageG;
        if (this.i.getD()) {
            bVar.F();
            return true;
        }
        new Handler().postDelayed(new j(this, bVar), 150L);
        return true;
    }

    public int f() {
        return this.e.getChildCount();
    }

    public Page g() {
        Page pageF = f(f() - 1);
        if (pageF == null) {
            return null;
        }
        return ((pageF instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageF).y()) ? f(pageF) : pageF;
    }

    private Page c(String str, String str2) {
        if (this.c) {
            return new com.finogeeks.lib.applet.page.c(this.a, this.b, str, this.g, this.i, str2);
        }
        Page pageB = "navigateTo".equals(str2) ? b(str, str2) : null;
        return pageB != null ? pageB : new com.finogeeks.lib.applet.page.b((FinAppHomeActivity) this.a, str, this, this.g, this.i, str2);
    }

    private Animator d(int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, "Alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat((Object) null, "translationX", i2, 0.0f));
        return animatorSet;
    }

    private Page f(Page page) {
        if (page.getVisibility() == 0) {
            return page;
        }
        int iF = f();
        for (int i2 = 0; i2 < iF; i2++) {
            Page pageF = f(i2);
            if (pageF.getVisibility() == 0) {
                return pageF;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(String str) {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "setBackgroundTextStyle failed, no pages available");
            return false;
        }
        if ("light".equals(str)) {
            pageG.setBackgroundTextStyle("#99ffffff");
            return true;
        }
        if (!"dark".equals(str)) {
            return false;
        }
        pageG.setBackgroundTextStyle(AppConfig.COLOR_DARK_GREY);
        return true;
    }

    public void b(String str, String str2, int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            int iF = f();
            for (int i2 = 0; i2 < iF; i2++) {
                Page pageF = f(i2);
                if (pageF != null) {
                    pageF.b(str, str2, iArr);
                }
            }
            return;
        }
        FLog.d("PageManager", "sendToWebJSBridge failed, viewIds is empty");
    }

    public void a(String str, String str2, int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            int iF = f();
            for (int i2 = 0; i2 < iF; i2++) {
                Page pageF = f(i2);
                if (pageF != null) {
                    pageF.a(str, str2, iArr);
                }
            }
            return;
        }
        FLog.d("PageManager", "sendToPageJSBridge failed, viewIds is empty");
    }

    public FrameLayout e() {
        return this.e;
    }

    private boolean e(ICallback iCallback, String str) {
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "webSwitchTabPage failed,url not in page list");
            a(iCallback, f(str));
            return false;
        }
        if (!this.d.isTabBarPage(str)) {
            a(iCallback, "can not switch to no-tabBar page");
            return false;
        }
        a(str, "switchTab");
        iCallback.onSuccess(null);
        return true;
    }

    public Page d() {
        Page pageF = f(0);
        if (pageF == null) {
            return null;
        }
        return ((pageF instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageF).y()) ? f(pageF) : pageF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(String str) {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "setPageOrientation failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return false;
        }
        com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageG;
        String strA = com.finogeeks.lib.applet.modules.ext.q.a(str, "orientation", (String) null);
        if (!TextUtils.isEmpty(strA)) {
            bVar.g0 = strA;
            bVar.setRequestedOrientation(strA);
        }
        String strA2 = com.finogeeks.lib.applet.modules.ext.q.a(str, "showCapsule", (String) null);
        if (TextUtils.isEmpty(strA2)) {
            return true;
        }
        if (TextUtils.equals(strA2, "false")) {
            bVar.h0 = AppConfig.NAVIGATION_STYLE_HIDE;
            bVar.f(AppConfig.NAVIGATION_STYLE_HIDE);
            return true;
        }
        bVar.h0 = "default";
        bVar.f("default");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(String str) {
        return a(str, new h(this));
    }

    private boolean c(String str, ICallback iCallback) {
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "switchTabPage failed,url not in page list");
            a(iCallback, f(str));
            return false;
        }
        if (!this.d.isTabBarPage(str)) {
            a(iCallback, "can not switch to no-tabBar page");
            return false;
        }
        a(str, "switchTab");
        a(iCallback);
        return true;
    }

    private Page f(int i2) {
        return (Page) this.e.getChildAt(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(String str) {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "setBackgroundColor failed, no pages available");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!str.startsWith("#")) {
            FLog.d("PageManager", "setBackgroundColor failed, not valid backgroundColor");
            return false;
        }
        pageG.setBackground(ColorUtil.parseRGBSafely(str));
        return true;
    }

    private String f(String str) {
        return "page \"" + u.l(str) + "\" is not found";
    }

    public void j() {
        int iF = f();
        if (iF < 1) {
            return;
        }
        for (int i2 = 0; i2 < iF; i2++) {
            ((Page) this.e.getChildAt(i2)).n();
        }
    }

    public PageCore b(int i2) {
        int iF = f();
        for (int i3 = 0; i3 < iF; i3++) {
            Page pageF = f(i3);
            if (pageF != null) {
                PageCore pageCore = pageF.getPageCore();
                if (i2 == pageCore.getPageCoreId()) {
                    return pageCore;
                }
            }
        }
        return null;
    }

    public void i() {
        com.finogeeks.lib.applet.page.h hVar = this.e;
        if (hVar != null) {
            hVar.removeOnLayoutChangeListener(this.h);
        }
    }

    private void d(String str) {
        b(true);
        if (this.d.isTabBarPage(str)) {
            a(str, Performance.EntryName.APP_LAUNCH);
        } else {
            a(str, Performance.EntryName.APP_LAUNCH, false).c(str, Performance.EntryName.APP_LAUNCH);
        }
        this.d.setShowBackToHomePage(false);
    }

    public boolean a(String str, String str2, boolean z, ICallback iCallback) {
        if (Performance.EntryName.APP_LAUNCH.equals(str)) {
            return a(c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")), z, iCallback);
        }
        if ("navigateTo".equals(str)) {
            return a(c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")), iCallback);
        }
        if ("redirectTo".equals(str)) {
            return b(c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")), iCallback);
        }
        if ("switchTab".equals(str)) {
            return c(c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")), iCallback);
        }
        if ("reLaunch".equals(str)) {
            return b(c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")), z, iCallback);
        }
        if ("navigateBack".equals(str)) {
            return a(com.finogeeks.lib.applet.modules.ext.q.a(str2, "delta", 0), iCallback);
        }
        if ("setBackgroundColor".equals(str)) {
            return a(iCallback, new k(str2));
        }
        if ("setNavigationBarTitle".equals(str)) {
            return a(iCallback, new l(str2));
        }
        if ("setNavigationBarColor".equals(str)) {
            return a(iCallback, new m(str2));
        }
        if ("showNavigationBarLoading".equals(str)) {
            return a(iCallback, new n());
        }
        if ("hideNavigationBarLoading".equals(str)) {
            return a(iCallback, new o());
        }
        if ("showToast".equals(str)) {
            return a(iCallback, new p(str2));
        }
        if ("showLoading".equals(str)) {
            return a(iCallback, new q(str2));
        }
        if (!"hideToast".equals(str) && !"hideLoading".equals(str)) {
            if ("startPullDownRefresh".equals(str)) {
                return a(iCallback, new s(str2));
            }
            if ("stopPullDownRefresh".equals(str)) {
                return a(iCallback, new a(str2));
            }
            if ("hideHomeButton".equals(str)) {
                return a(iCallback, new b());
            }
            if ("setBackgroundTextStyle".equals(str)) {
                return a(iCallback, new c(str2));
            }
            if ("setPageOrientation".equals(str)) {
                return a(iCallback, new d(str2));
            }
            return false;
        }
        return a(iCallback, new r(str, str2));
    }

    private void e(String str) {
        String str2;
        Integer numValueOf;
        PlayerWindowManager.INSTANCE.closeAllPipMode(this.b);
        Page pageG = g();
        if (pageG != null) {
            str2 = pageG.K;
            numValueOf = Integer.valueOf(pageG.getWebViewId());
        } else {
            str2 = null;
            numValueOf = null;
        }
        a("reLaunch", str, numValueOf, str2);
        b(true);
        if (!this.d.isTabBarPage(str)) {
            a(str, "reLaunch", false).c(str, "reLaunch");
        } else {
            a(str, "reLaunch");
        }
        if (this.d.isRootPath(str)) {
            this.d.setShowBackToHomePage(false);
        }
    }

    private void b(boolean z) {
        Page pageG = g();
        for (int iF = f() - 1; iF >= 0; iF--) {
            Page page = (Page) this.e.getChildAt(iF);
            if (page != null) {
                a(page, z && page == pageG);
            }
        }
    }

    public void c() {
        List<TabItemInfo> tabItemList = this.d.getTabItemList();
        int size = tabItemList == null ? 0 : tabItemList.size();
        if (size < 1) {
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            TabItemInfo tabItemInfo = tabItemList.get(i2);
            if (tabItemInfo != null) {
                String path = AppConfig.getPath(tabItemInfo.pagePath, true);
                if (a(path) == null) {
                    Page pageC = c(path, "switchTab");
                    pageC.setVisibility(8);
                    a(pageC, "switchTab", true, 0);
                }
            }
        }
    }

    private boolean d(ICallback iCallback, String str) {
        return a(str, iCallback, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str, String str2) {
        return a(str2, new g(this, str, str2));
    }

    public void d(Page page) {
        if (page == null || g() == page || !this.j.containsKey(page.K)) {
            return;
        }
        FLog.d("PageManager", "releaseKeepPage pagePath:" + page.K);
        page.j();
        this.j.remove(page.K);
        page.b(true);
        page.setKeepPage(false);
    }

    public boolean b() {
        return b(this.d.getRootPath(), true, (ICallback) null);
    }

    private boolean b(ICallback iCallback, String str) {
        return a(str, iCallback);
    }

    public boolean b(String str) {
        return a(str, (ICallback) null);
    }

    private boolean b(String str, ICallback iCallback) {
        return a(str, iCallback, false);
    }

    private boolean b(String str, boolean z, ICallback iCallback) {
        if (z) {
            e(str);
            if (this.d.containsPage(str)) {
                a(iCallback);
                return true;
            }
            FLog.d("PageManager", "reLaunchPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "reLaunchPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        e(str);
        a(iCallback);
        return true;
    }

    private void e(Page page) {
        List<OnPageDisplayListener> pageDisplayListeners = page.C.getPageDisplayListeners();
        if (pageDisplayListeners != null) {
            Iterator<OnPageDisplayListener> it = pageDisplayListeners.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    private boolean c(ICallback iCallback, String str) {
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "webReLaunchPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        a(iCallback);
        e(str);
        return true;
    }

    public void c(int i2) {
        int iF = f();
        if (iF < 1) {
            return;
        }
        for (int i3 = 0; i3 < iF; i3++) {
            ((Page) this.e.getChildAt(i3)).a(i2);
        }
    }

    public boolean b(Page page) {
        Page pageD = d();
        if (pageD == null) {
            return false;
        }
        if ((pageD instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageD).y()) {
            return ((com.finogeeks.lib.applet.page.b) page).y();
        }
        return page == pageD;
    }

    public boolean c(Page page) {
        Page pageG = g();
        if (pageG == null) {
            return false;
        }
        if ((pageG instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageG).y()) {
            return ((com.finogeeks.lib.applet.page.b) page).y();
        }
        return page == pageG;
    }

    public Page b(String str, String str2) {
        Page pageRemove = this.j.remove(str);
        if (pageRemove != null) {
            FLog.d("PageManager", "getKeepPage pagePath:" + pageRemove.K);
            ViewParent parent = pageRemove.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(pageRemove);
                FLog.e("PageManager", "keep page has parent view, remove it");
            }
            if (!TextUtils.isEmpty(str2)) {
                pageRemove.C.setOpenType(str2);
            }
        }
        return pageRemove;
    }

    public String c(String str) {
        String strReplacePluginUrl = this.d.replacePluginUrl(str);
        return (strReplacePluginUrl == null || strReplacePluginUrl.isEmpty()) ? str : strReplacePluginUrl;
    }

    private boolean a(ICallback iCallback, Function0<Boolean> function0) {
        boolean zBooleanValue = function0.invoke().booleanValue();
        a(iCallback, zBooleanValue);
        return zBooleanValue;
    }

    private void a(ICallback iCallback, boolean z) {
        if (z) {
            a(iCallback);
        } else {
            a(iCallback, "");
        }
    }

    public boolean a(ICallback iCallback, String str, String str2) {
        if ("navigateTo".equals(str)) {
            return b(iCallback, c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")));
        }
        if ("redirectTo".equals(str)) {
            return d(iCallback, c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")));
        }
        if ("switchTab".equals(str)) {
            return e(iCallback, c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")));
        }
        if ("reLaunch".equals(str)) {
            return c(iCallback, c(com.finogeeks.lib.applet.modules.ext.q.a(str2, ImagesContract.URL, "")));
        }
        if ("navigateBack".equals(str)) {
            return a(iCallback, com.finogeeks.lib.applet.modules.ext.q.a(str2, "delta", 0));
        }
        return false;
    }

    public Page a(int i2) {
        int iF = f();
        for (int i3 = 0; i3 < iF; i3++) {
            Page pageF = f(i3);
            if (pageF != null && i2 == pageF.getWebViewId()) {
                return pageF;
            }
        }
        return null;
    }

    private void a(Page page, boolean z) {
        if (z) {
            page.l();
        }
        this.e.removeView(page);
    }

    private Page a(String str, String str2, boolean z) {
        Page pageC = c(str, str2);
        a(pageC, str2, z, -1);
        return pageC;
    }

    private void a(Page page, String str, boolean z, int i2) {
        if (z || "redirectTo".equals(str) || f() == 0) {
            k();
        } else {
            l();
        }
        this.e.addView(page, i2, new FrameLayout.LayoutParams(-1, -1));
        ViewCompat.requestApplyInsets(page);
        if (page.getVisibility() == 0) {
            page.m();
        }
    }

    private void a(String str, String str2, Integer num, String str3) {
        IAppletPerformanceManager performanceManager = this.b.v().getPerformanceManager();
        Performance performance = new Performance("navigation", Performance.EntryName.ROUTE);
        performance.setTag(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        performance.setStartTime(Long.valueOf(jCurrentTimeMillis));
        performance.setNavigationType(str);
        performance.setNavigationStart(Long.valueOf(jCurrentTimeMillis));
        if (str2 != null) {
            performance.setPath(AppConfig.getPath(str2));
        }
        performance.setReferrerPageId(num);
        if (str3 != null) {
            performance.setReferrerPath(AppConfig.getPath(str3));
        }
        performanceManager.traceEventStart(performance);
    }

    private void a(String str, String str2, int i2, Integer num, String str3) {
        IAppletPerformanceManager performanceManager = this.b.v().getPerformanceManager();
        Performance performance = new Performance("navigation", Performance.EntryName.ROUTE);
        performance.setTag(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        performance.setStartTime(Long.valueOf(jCurrentTimeMillis));
        performance.setNavigationType(str);
        performance.setNavigationStart(Long.valueOf(jCurrentTimeMillis));
        if (str2 != null) {
            performance.setPath(AppConfig.getPath(str2));
        }
        performance.setPageId(Integer.valueOf(i2));
        performance.setReferrerPageId(num);
        if (str3 != null) {
            performance.setReferrerPath(AppConfig.getPath(str3));
        }
        performanceManager.traceEventEnd(performance);
    }

    private boolean a(String str, boolean z, ICallback iCallback) {
        if (z) {
            d(str);
            if (this.d.containsPage(str)) {
                a(iCallback);
                return true;
            }
            FLog.d("PageManager", "launchAppWithPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "launchAppWithPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        d(str);
        a(iCallback);
        return true;
    }

    private void a(ICallback iCallback) {
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }

    private void a(ICallback iCallback, String str) {
        if (iCallback != null) {
            CallbackHandlerKt.fail(iCallback, str);
        }
    }

    public boolean a() {
        return a(1, (ICallback) null);
    }

    private boolean a(String str, ICallback iCallback) {
        if (TextUtils.isEmpty(str)) {
            FLog.d("PageManager", "navigateToPage failed, url is null");
            a(iCallback, "url is null");
            return false;
        }
        if (this.d.isTabBarPage(str)) {
            FLog.d("PageManager", "navigateToPage failed, can not navigate to a tab bar page");
            a(iCallback, "can not navigate to a tab bar page");
            return false;
        }
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "navigateToPage failed, url not in page list");
            a(iCallback, f(str));
            return false;
        }
        Page pageG = g();
        if (pageG != null) {
            pageG.l();
        }
        a("navigateTo", str, pageG != null ? Integer.valueOf(pageG.getWebViewId()) : null, pageG != null ? pageG.K : null);
        Page pageA = a(str, "navigateTo", false);
        if (pageA.getI()) {
            a(str, pageA);
        } else {
            pageA.c(str);
        }
        a(iCallback);
        return true;
    }

    private void a(String str, Page page) {
        f1.a().postDelayed(new e(page, str), 100L);
    }

    private boolean a(String str, ICallback iCallback, boolean z) {
        if (TextUtils.isEmpty(str)) {
            FLog.d("PageManager", "doRedirectTo failed, url is null");
            a(iCallback, "url is null");
            return false;
        }
        if (this.d.isTabBarPage(str)) {
            FLog.d("PageManager", "doRedirectTo failed, can not redirectTo Tab Page!");
            a(iCallback, "can not redirectTo Tab Page!");
            return false;
        }
        if (!this.d.containsPage(str)) {
            FLog.d("PageManager", "doRedirectTo failed,url not in page list");
            a(iCallback, f(str));
            return false;
        }
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "doRedirectTo failed, no pages available");
            a(iCallback, "no pages available");
            return false;
        }
        if (z) {
            a(iCallback);
        }
        if ((pageG instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageG).y()) {
            b(true);
        } else {
            a(pageG, true);
        }
        a("redirectTo", str, Integer.valueOf(pageG.getWebViewId()), pageG.K);
        a(str, "redirectTo", false).d(str);
        if (!z) {
            a(iCallback);
        }
        return true;
    }

    public void a(String str, String str2) {
        Page pageG = g();
        a("switchTab", str, pageG != null ? Integer.valueOf(pageG.getWebViewId()) : null, pageG != null ? pageG.K : null);
        Page pageA = a(str);
        if (pageA == null) {
            if (pageG != null) {
                pageG.l();
            }
            pageA = c(str, str2);
            a(pageA, str2, true, 0);
        } else {
            if (pageG != null && pageG != pageA) {
                pageG.l();
            }
            pageA.m();
            k();
            pageA.setVisibility(0);
        }
        String path = AppConfig.getPath(str, true);
        for (int iF = f() - 1; iF >= 0; iF--) {
            Page page = (Page) this.e.getChildAt(iF);
            if (page != null && !path.equals(AppConfig.getPath(page.K, true))) {
                if ((page instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) page).y()) {
                    page.getPageCore().getD().stopRefresh();
                    page.setVisibility(8);
                } else {
                    if (PlayerWindowManager.INSTANCE.isPageNeedKeep(page)) {
                        page.setKeepPage(true);
                        a(page);
                    }
                    a(page, false);
                }
            }
        }
        if (pageA instanceof com.finogeeks.lib.applet.page.b) {
            ((com.finogeeks.lib.applet.page.b) pageA).d(str, str2);
        }
    }

    public Page a(String str) {
        if (TextUtils.isEmpty(str)) {
            FLog.d("PageManager", "getPage failed, url is null");
            return null;
        }
        int iF = f();
        if (iF < 1) {
            return null;
        }
        String path = AppConfig.getPath(str, true);
        for (int i2 = 0; i2 < iF; i2++) {
            Page page = (Page) this.e.getChildAt(i2);
            if (path.equals(AppConfig.getPath(page.K, true))) {
                return page;
            }
        }
        return null;
    }

    private boolean a(int i2, ICallback iCallback) {
        Page pageG = g();
        if (pageG.o()) {
            a(iCallback);
            return false;
        }
        if ((pageG instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) pageG).y()) {
            FLog.d("PageManager", "navigateBackPage failed, cannot navigate back at first page.");
            a(iCallback, "cannot navigate back at first page.");
            return false;
        }
        int iF = f();
        if (iF < 2) {
            FLog.d("PageManager", "navigateBackPage failed, cannot navigate back at first page.");
            a(iCallback, "cannot navigate back at first page.");
            return false;
        }
        if (i2 < 1) {
            String str = String.format("delta must be in [1, %s]", Integer.valueOf(iF - 1));
            FLog.d("PageManager", "navigateBackPage failed, " + str);
            a(iCallback, str);
            return false;
        }
        a("navigateBack", (String) null, Integer.valueOf(pageG.getWebViewId()), pageG.K);
        int i3 = i2 >= iF ? iF - 1 : i2;
        for (int i4 = iF - 1; i4 >= iF - i3; i4--) {
            Page page = (Page) this.e.getChildAt(i4);
            if (page != null) {
                if ((page instanceof com.finogeeks.lib.applet.page.b) && ((com.finogeeks.lib.applet.page.b) page).y()) {
                    break;
                }
                boolean z = page == pageG;
                if (z) {
                    e(page);
                }
                a(page, z);
            }
        }
        Page pageG2 = g();
        if (pageG2 != null) {
            if (pageG2 != pageG) {
                pageG2.m();
            }
            pageG2.k();
        }
        a(iCallback);
        a("navigateBack", pageG2 != null ? pageG2.K : null, pageG2 != null ? pageG2.getWebViewId() : 0, Integer.valueOf(pageG.getWebViewId()), pageG.K);
        return true;
    }

    private boolean a(ICallback iCallback, int i2) {
        return a(i2, iCallback);
    }

    private boolean a(String str, String str2, int i2, String str3) {
        Page pageG = g();
        if (pageG == null) {
            FLog.d("PageManager", "setNavigationBarColor failed, no pages available");
            return false;
        }
        if (!(pageG instanceof com.finogeeks.lib.applet.page.b)) {
            return true;
        }
        ((com.finogeeks.lib.applet.page.b) pageG).a(str, str2, i2, str3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, String str) {
        return a(str, new C0112f(this, z, str));
    }

    private boolean a(String str, Function1<Page, Boolean> function1) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("webviewIds");
            if ((jSONArrayOptJSONArray == null ? 0 : jSONArrayOptJSONArray.length()) < 1) {
                Page pageG = g();
                if (pageG == null) {
                    return false;
                }
                return function1.invoke(pageG).booleanValue();
            }
            int iF = f();
            for (int i2 = 0; i2 < iF; i2++) {
                Page pageF = f(i2);
                if (pageF != null) {
                    int webViewId = pageF.getWebViewId();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        if (jSONArrayOptJSONArray.optInt(i3, -1) == webViewId) {
                            function1.invoke(pageF);
                        }
                    }
                }
            }
            return true;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void a(boolean z) {
        int iF = f();
        if (iF < 1) {
            return;
        }
        for (int i2 = 0; i2 < iF; i2++) {
            ((Page) this.e.getChildAt(i2)).setCoverVisibility(z);
        }
    }

    public void a(int i2, int i3, Intent intent) {
        int iF = f();
        if (iF < 1) {
            return;
        }
        for (int i4 = 0; i4 < iF; i4++) {
            ((Page) this.e.getChildAt(i4)).a(i2, i3, intent);
        }
    }

    public void a(Page page) {
        FLog.d("PageManager", "addKeepPage pagePath:" + page.K);
        this.j.put(page.K, page);
    }

    public void a(PageCore pageCore) {
        if (pageCore == null) {
            return;
        }
        Page pageA = a(pageCore.getPageId());
        if (pageA == null) {
            if (pageCore.e()) {
                b(pageCore.getG0().K);
                return;
            } else {
                FLog.e("PageManager", "no keep page!");
                return;
            }
        }
        if (g() != pageA) {
            int iF = f();
            for (int i2 = 0; i2 < iF; i2++) {
                if (f(i2) == pageA) {
                    a((iF - 1) - i2, (ICallback) null);
                    return;
                }
            }
        }
    }
}
