package com.finogeeks.lib.applet.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler;
import com.finogeeks.lib.applet.model.TabItemInfo;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu;
import com.finogeeks.lib.applet.p009page.view.vconsole.VConsoleManager;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletProcessHandler;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.AnimationUtil;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.o;
import com.finogeeks.lib.applet.utils.z;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppPage.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Page implements com.finogeeks.lib.applet.page.view.d.b {
    private final FinAppHomeActivity N;
    private final CapsuleView O;
    private final NavigationBar P;
    private FrameLayout Q;
    private FrameLayout R;
    private com.finogeeks.lib.applet.p009page.view.d S;
    private final AbsMoreMenu T;
    private final com.finogeeks.lib.applet.main.f U;
    private com.finogeeks.lib.applet.p009page.view.c V;
    private boolean W;
    private com.finogeeks.lib.applet.i.n.b a0;
    private boolean b0;
    private ValueAnimator c0;
    private boolean d0;
    private boolean e0;
    private boolean f0;
    public String g0;
    public String h0;
    private String i0;
    private com.finogeeks.lib.applet.widget.e j0;

    /* JADX INFO: compiled from: AppPage.java */
    class a implements Animator.AnimatorListener {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (b.this.D) {
                return;
            }
            if (AppConfig.COLOR_FFFFFF.equals(this.a)) {
                b.this.O.setButtonStyle("light");
            } else {
                b.this.O.setButtonStyle("dark");
            }
            b.this.E();
            b bVar = b.this;
            bVar.q(bVar.K);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppPage.java */
    class C0101b extends AnimatorListenerAdapter {
        C0101b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.S.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup.LayoutParams layoutParams = b.this.Q.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                b.this.Q.requestLayout();
            }
            b.this.S.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class d implements Animation.AnimationListener {
        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            b.this.S.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class e implements Function1<Host.a, Unit> {
        final /* synthetic */ String b;

        e(String str) {
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Host.a aVar) {
            aVar.a(this.b, b.this);
            return null;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class f implements OnApplyWindowInsetsListener {
        final /* synthetic */ FinAppHomeActivity a;
        final /* synthetic */ com.finogeeks.lib.applet.main.f b;

        f(FinAppHomeActivity finAppHomeActivity, com.finogeeks.lib.applet.main.f fVar) {
            this.a = finAppHomeActivity;
            this.b = fVar;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            if (ContextKt.isHideLandscapeStatusBar(this.a, b.this.w.getUiConfig())) {
                systemWindowInsetTop = 0;
            }
            view.setPadding(view.getPaddingLeft(), (ContextKt.isTablet(this.a) && b.this.J.getF() == 1 && AppConfig.PAGE_ORIENTATION_LANDSCAPE.equals(this.b.f)) ? 0 : systemWindowInsetTop, view.getPaddingRight(), view.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class g implements com.finogeeks.lib.applet.i.n.a.b {
        g() {
        }

        @Override // com.finogeeks.lib.applet.i.n.a.b
        public void a() {
            b.this.C.r();
        }

        @Override // com.finogeeks.lib.applet.i.n.a.b
        public boolean b() {
            return b.this.C.getN();
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class h implements FinHTMLWebLayout.a {
        final /* synthetic */ String a;

        h(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout.a
        public void a() {
            b.this.a((Integer) null);
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout.a
        public void a(String str) {
            if (b.this.x.isNavigationBarTitleFixed(this.a)) {
                return;
            }
            b bVar = b.this;
            bVar.E = str;
            if (Objects.equals(bVar.C.getPageWebView().getTag(), this.a)) {
                b.this.P.setTitle(str);
            }
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class i implements AbsMoreMenu.b {
        i() {
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String a() {
            FinHTMLWebLayout j = b.this.C.getJ();
            if (j.getVisibility() != 0) {
                return null;
            }
            return j.getUrl();
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public int b() {
            return b.this.getWebViewId();
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String c() {
            return b.this.K;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class j implements FinAppletApiEventHandler {
        final /* synthetic */ String a;

        j(String str) {
            this.a = str;
        }

        @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
        public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b bVar) {
            b.this.U.a(this.a, "switchTab");
            return FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class k implements Function1<Boolean, Unit> {
        final /* synthetic */ String b;

        k(String str) {
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            b.this.U.a(this.b, "switchTab");
            return null;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class l implements FinAppletApiEventHandler {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ TabItemInfo c;

        l(String str, int i, TabItemInfo tabItemInfo) {
            this.a = str;
            this.b = i;
            this.c = tabItemInfo;
        }

        @Override // com.finogeeks.lib.applet.main.queue.FinAppletApiEventHandler
        public FinAppletApiEventHandler.a a(com.finogeeks.lib.applet.main.queue.b bVar) {
            b.this.U.a(this.a, "switchTab");
            b.this.b(this.b, this.c);
            return FinAppletApiEventHandler.a.WAIT_FOR_SIGNAL;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class m implements Function1<Boolean, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ TabItemInfo d;

        m(String str, int i, TabItemInfo tabItemInfo) {
            this.b = str;
            this.c = i;
            this.d = tabItemInfo;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            if (bool.booleanValue()) {
                return null;
            }
            b.this.U.a(this.b, "switchTab");
            b.this.b(this.c, this.d);
            return null;
        }
    }

    /* JADX INFO: compiled from: AppPage.java */
    class n implements ValueAnimator.AnimatorUpdateListener {
        n() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Integer num = (Integer) valueAnimator.getAnimatedValue("titleTextColor");
            num.intValue();
            ((Integer) valueAnimator.getAnimatedValue("backgroundColor")).intValue();
            b bVar = b.this;
            if (bVar.D || ContextKt.screenOrientation(bVar.N) != 1) {
                return;
            }
            com.finogeeks.lib.applet.modules.ext.a.a(b.this.N, num, (Integer) null);
        }
    }

    public b(FinAppHomeActivity finAppHomeActivity, String str, com.finogeeks.lib.applet.main.f fVar, com.finogeeks.lib.applet.api.f fVar2, AppService appService, String str2) {
        super(finAppHomeActivity, finAppHomeActivity.b, str, fVar2, appService);
        this.e0 = false;
        this.f0 = false;
        this.i0 = null;
        this.j0 = null;
        this.N = finAppHomeActivity;
        CapsuleView capsuleViewZ = ((AppHost) this.J).Z();
        this.O = capsuleViewZ;
        this.U = fVar;
        this.T = AbsMoreMenu.a((AppHost) this.J);
        FrameLayout.inflate(finAppHomeActivity, R.layout.fin_applet_page, this);
        this.z = (ViewGroup) findViewById(R.id.pageLayout);
        this.A = (ViewGroup) findViewById(R.id.webLayout);
        this.A.setClipChildren(false);
        this.A.setClipToPadding(false);
        this.B = (ViewGroup) findViewById(R.id.coverLayout);
        NavigationBar navigationBar = (NavigationBar) findViewById(R.id.navigationBar);
        this.P = navigationBar;
        navigationBar.setAdaptToCapsule(true);
        ViewCompat.setOnApplyWindowInsetsListener(navigationBar, new f(finAppHomeActivity, fVar));
        capsuleViewZ.a(Boolean.valueOf(!this.x.isHideNavigationBarMoreButton(str)), Boolean.valueOf(!this.x.isHideNavigationBarCloseButton(str)));
        navigationBar.a(capsuleViewZ, (ImageButton) null);
        l(str2);
        m(str);
        L();
        setSwipeBackInterceptCallback(new g());
    }

    private void I() {
        this.U.c();
    }

    private void J() {
        com.finogeeks.lib.applet.p009page.view.e currentTabItemView;
        if (this.S == null || this.b0) {
            return;
        }
        this.b0 = true;
        if (getVisibility() == 0 && (currentTabItemView = this.S.getCurrentTabItemView()) != null) {
            String pagePath = currentTabItemView.getPagePath();
            if (AppConfig.getPath(pagePath, true).equals(AppConfig.getPath(this.K, true))) {
                return;
            }
            Page pageA = this.U.a(pagePath);
            if (pageA != null) {
                pagePath = pageA.K;
            }
            this.J.a(new com.finogeeks.lib.applet.main.queue.b("switchTab", pagePath, false, false, new j(pagePath)), new k(pagePath));
        }
    }

    private void K() {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12, -1);
        this.z.addView(this.T, layoutParams);
        this.T.setMoreMenuListener(new i());
        b(ContextKt.screenOrientation(getContext()));
    }

    private void L() {
        setContentView(this.z);
        com.finogeeks.lib.applet.i.n.b bVar = new com.finogeeks.lib.applet.i.n.b(this);
        this.a0 = bVar;
        a(bVar);
    }

    private boolean M() {
        return this.x.isCustomTabBar();
    }

    private void N() {
        if (y()) {
            this.S.a();
        }
    }

    private void O() {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        dVar.setTabBarListener(null);
        a(this.S);
    }

    private void g(String str) {
        if (isAttachedToWindow() && !TextUtils.isEmpty(str) && y()) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
                if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.optString("eventName").equals("__DOMReady")) {
                    return;
                }
                I();
                J();
                N();
            } catch (JSONException e2) {
                FLog.e("AppPage", "", e2);
            }
        }
    }

    private TimeInterpolator h(String str) {
        if ("easeInOut".equals(str)) {
            return new AccelerateDecelerateInterpolator();
        }
        if ("easeIn".equals(str)) {
            return new AccelerateInterpolator();
        }
        return "easeOut".equals(str) ? new DecelerateInterpolator() : new LinearInterpolator();
    }

    private int j(String str) {
        com.finogeeks.lib.applet.p009page.view.c cVar = this.V;
        int iB = cVar != null ? cVar.b() : -2147483647;
        return iB == -2147483647 ? b(this.x, str) : iB;
    }

    private void l(String str) {
        this.C = e(this.K, str);
        this.A.addView(this.C, -1, -1);
    }

    private void m(String str) {
        this.Q = (FrameLayout) findViewById(R.id.topLayout);
        this.R = (FrameLayout) findViewById(R.id.bottomLayout);
        if (this.x.isTabBarPage(this.K)) {
            this.S = ((AppHost) this.J).e0();
            if (!z()) {
                this.Q.setVisibility(8);
                this.R.setVisibility(0);
            } else {
                this.z.setBackgroundColor(-1);
                this.R.setVisibility(8);
                setTopLayout(str);
            }
        }
    }

    private Boolean n(String str) {
        return Boolean.valueOf("default".equals(k(str)));
    }

    private void o(String str) {
        a(this.O, j(str));
        Boolean hideMoreMenuBtnTemp = getG();
        Boolean hideCloseBtnTemp = getH();
        CapsuleView capsuleView = this.O;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(hideMoreMenuBtnTemp == null ? !this.x.isHideNavigationBarMoreButton(str) : !hideMoreMenuBtnTemp.booleanValue());
        if (hideCloseBtnTemp == null ? !this.x.isHideNavigationBarCloseButton(str) : !hideCloseBtnTemp.booleanValue()) {
            z = true;
        }
        capsuleView.a(boolValueOf, Boolean.valueOf(z));
        f(k(str));
        this.P.a(this.O, (ImageButton) null);
    }

    private void p(String str) {
        a(str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str) {
        int iJ = j(str);
        if (TextUtils.equals(k(str), "default") && !this.x.isRootPath(str) && this.S == null && (this.U.b(this) || this.x.isEnableHomeButton(str))) {
            setHomeButtonVisible(iJ);
        } else {
            F();
        }
    }

    private void setHomeButtonVisible(int i2) {
        this.P.a(null, true, Integer.valueOf(i2));
    }

    private void setNavigationBarBackgroundColor(String str) {
        this.P.setBackgroundColor(i(str));
    }

    private void setNavigationBarLayout(String str) {
        String navigationStyle = this.P.getD();
        String strK = k(str);
        if (TextUtils.isEmpty(navigationStyle) || !navigationStyle.equals(strK)) {
            if (AppConfig.NAVIGATION_STYLE_CUSTOM.equals(strK) || AppConfig.NAVIGATION_STYLE_CUSTOM_V2.equals(strK)) {
                this.P.setNavigationStyle(strK);
                if (z()) {
                    this.P.setVisibility(4);
                } else {
                    this.P.setVisibility(8);
                }
            } else if ("default".equals(strK)) {
                this.P.setNavigationStyle("default");
                this.P.setVisibility(0);
            } else {
                this.P.setNavigationStyle(AppConfig.NAVIGATION_STYLE_HIDE);
                this.P.setVisibility(8);
                this.O.setVisibility(8);
            }
            if (this.Q.getVisibility() != 0 && z()) {
                this.Q.setVisibility(0);
            }
            if (this.y) {
                VConsoleManager vConsoleManagerJ = this.J.J();
                if (vConsoleManagerJ.b().getParent() == this.z) {
                    vConsoleManagerJ.a((String) Objects.requireNonNull(this.P.getD()));
                }
            }
        }
    }

    private void setTopLayout(String str) {
        if (this.x.isTopTabBar()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.Q.getLayoutParams();
            if (AppConfig.NAVIGATION_STYLE_HIDE.equals(k(str))) {
                layoutParams.removeRule(3);
            } else {
                layoutParams.addRule(3, R.id.navigationBar);
            }
            this.Q.setLayoutParams(layoutParams);
        }
    }

    public boolean A() {
        return this.i0 != null;
    }

    public void B() {
        z.a(this.N, null);
        CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
        boolean zA = o.a.a(capsuleHandler, "onMoreButtonClick");
        if (capsuleHandler != null && zA) {
            capsuleHandler.onMoreButtonClick(this.N, this.x.getAppId(), new CapsuleHandler.MoreButtonClickHandler(this.J));
            return;
        }
        IAppletProcessHandler appletProcessHandler = FinAppProcessClient.INSTANCE.getAppletProcessHandler();
        if (appletProcessHandler == null) {
            s();
        } else {
            if (appletProcessHandler.onNavigationBarMoreButtonClicked(this.N, this.x.getAppId())) {
                return;
            }
            s();
        }
    }

    public void C() {
        o(this.K);
    }

    public void D() {
        p(this.K);
    }

    public void E() {
        a(this.N, this.w, this.x, k(this.K), this.e0, this.f0, this.K, j(this.K));
    }

    public void F() {
        this.P.a(null, false, null);
    }

    public void G() {
        this.W = true;
        this.P.c();
    }

    public void H() {
        this.P.a(false, null, Integer.valueOf(j(this.K)));
    }

    public String getPageOrientation() {
        return this.x.getPageOrientation(this.K);
    }

    public int getRealTabBarHeight() {
        if (!y()) {
            return 0;
        }
        if (this.x.isTopTabBar()) {
            if (this.Q.getVisibility() != 0) {
                return 0;
            }
        } else if (this.R.getVisibility() != 0) {
            return 0;
        }
        if (this.S.getVisibility() != 0) {
            return 0;
        }
        return getTabBarHeight();
    }

    public int getTabBarHeight() {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return 0;
        }
        return dVar.getMeasuredHeight();
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public boolean i() {
        if (!this.T.isShown()) {
            return super.i();
        }
        s();
        return true;
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void k() {
        super.k();
        E();
        setRequestedOrientation(this.K);
    }

    @Override // com.finogeeks.lib.applet.page.Page, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.U.b(this)) {
            this.P.a();
        }
        t();
    }

    @Override // com.finogeeks.lib.applet.page.Page, com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        super.onDetachedFromWindowByDestroy();
        b(this.a0);
        O();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.J.r() == this) {
            E();
        }
    }

    public void s() {
        K();
        this.T.a();
    }

    public void setNavigationBarTitle(String str) {
        this.E = str;
        this.P.setTitle(str);
    }

    public void setRequestedOrientation(String str) {
        if (!this.U.c(this)) {
            FLog.d("AppPage", "setRequestedOrientation isTopPage false");
            return;
        }
        String pageOrientation = TextUtils.isEmpty(this.g0) ? this.x.getPageOrientation(str) : this.g0;
        if (TextUtils.equals(pageOrientation, this.U.f)) {
            return;
        }
        this.U.f = pageOrientation;
        com.finogeeks.lib.applet.main.f.k = pageOrientation;
        this.J.b(new e(pageOrientation));
    }

    public void t() {
        if (this.U.b(this)) {
            setEnableGesture(false);
        } else {
            setEnableGesture(!x());
        }
    }

    public void u() {
        this.i0 = null;
    }

    public void v() {
        this.W = false;
        this.P.b();
    }

    public Boolean w() {
        return n(this.K);
    }

    public boolean x() {
        return this.x.isPageDisableBackForwardGesture(this.K);
    }

    public boolean y() {
        return this.S != null;
    }

    public boolean z() {
        return this.x.isTopTabBar() && y();
    }

    private void c(boolean z) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        if (dVar.getVisibility() == 0 && z) {
            return;
        }
        if (this.S.getVisibility() == 0 || z) {
            TranslateAnimation translateAnimationA = AnimationUtil.a.a(200L);
            TranslateAnimation translateAnimationB = AnimationUtil.a.b(200L);
            com.finogeeks.lib.applet.p009page.view.d dVar2 = this.S;
            if (!z) {
                translateAnimationA = translateAnimationB;
            }
            dVar2.startAnimation(translateAnimationA);
            this.S.setVisibility(z ? 0 : 4);
            translateAnimationB.setAnimationListener(new d());
        }
    }

    private PageCore e(String str, String str2) {
        return new PageCore(this.N, this.J, this.M, this.L, this, str, str2, this, new h(str));
    }

    @Override // com.finogeeks.lib.applet.i.n.a
    public boolean b() {
        return this.U.b(this);
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void d(String str) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar != null) {
            dVar.setVisibility(8);
        }
        super.d(str);
    }

    public void f(String str) {
        if (TextUtils.isEmpty(this.h0)) {
            if (AppConfig.NAVIGATION_STYLE_HIDE.equals(str)) {
                this.O.setVisibility(8);
                return;
            } else {
                this.O.setVisibility(0);
                return;
            }
        }
        if (AppConfig.NAVIGATION_STYLE_HIDE.equals(this.h0)) {
            this.O.setVisibility(8);
        } else {
            this.O.setVisibility(0);
        }
    }

    public static int b(AppConfig appConfig, String str) {
        String navigationBarTextStyle = appConfig.getNavigationBarTextStyle(str);
        if (AppConfig.BLACK.equals(navigationBarTextStyle)) {
            navigationBarTextStyle = AppConfig.COLOR_000000;
        } else if (AppConfig.WHITE.equals(navigationBarTextStyle)) {
            navigationBarTextStyle = AppConfig.COLOR_FFFFFF;
        }
        return ColorUtil.parseColor(navigationBarTextStyle);
    }

    public void e(String str) {
        if (this.U.b(this)) {
            this.i0 = null;
        } else {
            this.i0 = str;
        }
    }

    private String k(String str) {
        String navigationStyle = this.x.getNavigationStyle(str);
        if (this.C.d() && AppConfig.NAVIGATION_STYLE_CUSTOM.equals(navigationStyle)) {
            return "default";
        }
        return this.C.getV() ? AppConfig.NAVIGATION_STYLE_HIDE : navigationStyle;
    }

    public static void a(CapsuleView capsuleView, int i2) {
        if (ColorUtil.isLightColor(i2)) {
            capsuleView.setButtonStyle("light");
        } else {
            capsuleView.setButtonStyle("dark");
        }
    }

    private int i(String str) {
        com.finogeeks.lib.applet.p009page.view.c cVar = this.V;
        int iA = cVar != null ? cVar.a() : -2147483647;
        return iA == -2147483647 ? a(this.x, str) : iA;
    }

    public void d(String str, String str2) {
        String path = AppConfig.getPath(str, true);
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar != null) {
            dVar.setTabBarListener(this);
            this.S.a(path);
            a(this.S);
            if (z()) {
                this.Q.addView(this.S, new FrameLayout.LayoutParams(-1, -2));
                setTopLayout(str);
            } else {
                this.R.addView(this.S, new FrameLayout.LayoutParams(-1, -2));
            }
        }
        if (this.y) {
            a(this.J.J());
        }
        if (TextUtils.isEmpty(this.C.i.getUrl())) {
            c(str, str2);
            return;
        }
        this.K = str;
        this.C.setPath(str);
        this.C.setOpenType(str2);
        setBackground(this.x.getBackgroundColor(getContext(), str));
        setBackgroundTextStyle(this.x.getBackgroundTextStyle(getContext(), str));
        E();
        p(str);
        o(str);
        setRequestedOrientation(str);
        this.C.k();
        if (this.C.i.a()) {
            this.J.c(str);
        }
    }

    private void a(com.finogeeks.lib.applet.p009page.view.d dVar) {
        ViewParent parent = dVar.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(dVar);
        }
    }

    private static int b(FinAppConfig finAppConfig, boolean z) {
        FinAppConfig.UIConfig uiConfig = finAppConfig.getUiConfig();
        if (z) {
            Integer navigationBarTitleLightColor = uiConfig.getNavigationBarTitleLightColor();
            if (navigationBarTitleLightColor != null) {
                return navigationBarTitleLightColor.intValue();
            }
            return -1;
        }
        Integer navigationBarTitleDarkColor = uiConfig.getNavigationBarTitleDarkColor();
        if (navigationBarTitleDarkColor != null) {
            return navigationBarTitleDarkColor.intValue();
        }
        return -16777216;
    }

    @Override // com.finogeeks.lib.applet.i.n.a
    public boolean a() {
        return (!super.a() || e() || this.J.t().a()) ? false : true;
    }

    public void a(com.finogeeks.lib.applet.widget.e.f fVar) {
        a(fVar, (View.OnClickListener) null, (DialogInterface.OnDismissListener) null);
    }

    public void a(com.finogeeks.lib.applet.widget.e.f fVar, View.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        if (A()) {
            com.finogeeks.lib.applet.widget.e eVar = this.j0;
            if (eVar == null || !eVar.isShowing()) {
                com.finogeeks.lib.applet.widget.e eVar2 = new com.finogeeks.lib.applet.widget.e(this.N);
                this.j0 = eVar2;
                eVar2.setCancelable(false);
                this.j0.a(this.i0);
                this.j0.a(R.string.fin_applet_confirm, fVar);
                this.j0.a(R.string.fin_applet_cancel, onClickListener);
                this.j0.setOnDismissListener(onDismissListener);
                this.j0.show();
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void m() {
        super.m();
        d();
        o(this.K);
        a(this.P.getD());
    }

    @Override // com.finogeeks.lib.applet.page.Page, com.finogeeks.lib.applet.page.PageCore.g
    public void b(PageCore pageCore, String str, String str2, String str3) {
        super.b(pageCore, str, str2, str3);
        if ("custom_event_DOMContentLoaded".equals(str)) {
            if (!Performance.EntryName.APP_LAUNCH.equals(pageCore.getI0()) || ContextKt.isTablet(this.N)) {
                return;
            }
            setRequestedOrientation(this.K);
            return;
        }
        if ("custom_event_PAGE_EVENT".equals(str)) {
            g(str2);
        }
    }

    private void a(String str, boolean z) {
        setNavigationBarLayout(str);
        int iJ = j(str);
        a(this.w, this.P, iJ);
        setNavigationBarBackgroundColor(str);
        if (z) {
            q(str);
        }
        a(Integer.valueOf(iJ));
        NavigationBar navigationBar = this.P;
        String navigationBarTitleText = this.E;
        if (navigationBarTitleText == null) {
            navigationBarTitleText = this.x.getNavigationBarTitleText(str);
        }
        navigationBar.setTitle(navigationBarTitleText);
        if (this.W) {
            this.P.c();
        } else {
            this.P.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, TabItemInfo tabItemInfo) {
        JSONObject jSONObject = new JSONObject();
        String strRemoveSuffix = StringsKt.removeSuffix(tabItemInfo.pagePath, (CharSequence) ".html");
        try {
            jSONObject.put("index", i2);
            jSONObject.put("pagePath", strRemoveSuffix);
            jSONObject.put("text", tabItemInfo.text);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a("onTabItemTap", jSONObject.toString(), getWebViewId());
    }

    private void d(boolean z) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        if (dVar.getVisibility() == 0 && z) {
            return;
        }
        if (this.S.getVisibility() == 0 || z) {
            int i2 = -this.S.getHeight();
            if (z) {
                ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
                    this.Q.requestLayout();
                }
                AnimationUtil.a.b(this.Q, i2, 200L, new C0101b());
                return;
            }
            AnimationUtil.a.a(this.Q, i2, 200L, new c());
        }
    }

    public static void a(FinAppConfig finAppConfig, NavigationBar navigationBar, int i2) {
        if (ColorUtil.isLightColor(i2)) {
            navigationBar.setTitleTextColor(b(finAppConfig, true));
            navigationBar.setLeftBtnColor(a(finAppConfig, true));
        } else {
            navigationBar.setTitleTextColor(b(finAppConfig, false));
            navigationBar.setLeftBtnColor(a(finAppConfig, false));
        }
    }

    @Override // com.finogeeks.lib.applet.page.Page
    protected void b(String str, String str2) {
        E();
        p(str);
        o(str);
        if (!Performance.EntryName.APP_LAUNCH.equals(str2) || ContextKt.isTablet(this.N)) {
            setRequestedOrientation(str);
        }
        super.b(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    public static int a(AppConfig appConfig, String str) {
        String navigationBarBackgroundColor = appConfig.getNavigationBarBackgroundColor(str);
        if (AppConfig.BLACK.equals(navigationBarBackgroundColor)) {
            navigationBarBackgroundColor = AppConfig.COLOR_000000;
        } else if (AppConfig.WHITE.equals(navigationBarBackgroundColor)) {
            navigationBarBackgroundColor = AppConfig.COLOR_FFFFFF;
        } else if (navigationBarBackgroundColor != null && !navigationBarBackgroundColor.startsWith("#")) {
            navigationBarBackgroundColor = AppConfig.COLOR_000000;
        }
        return ColorUtil.composeColor(ColorUtil.parseRGBA(navigationBarBackgroundColor), -1);
    }

    private static int a(FinAppConfig finAppConfig, boolean z) {
        FinAppConfig.UIConfig uiConfig = finAppConfig.getUiConfig();
        if (z) {
            Integer navigationBarBackBtnLightColor = uiConfig.getNavigationBarBackBtnLightColor();
            if (navigationBarBackBtnLightColor != null) {
                return navigationBarBackBtnLightColor.intValue();
            }
            return -1;
        }
        Integer navigationBarBackBtnDarkColor = uiConfig.getNavigationBarBackBtnDarkColor();
        if (navigationBarBackBtnDarkColor != null) {
            return navigationBarBackBtnDarkColor.intValue();
        }
        return -16777216;
    }

    public void b(boolean z, boolean z2) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        if (z2) {
            if (z()) {
                d(z);
                return;
            } else {
                c(z);
                return;
            }
        }
        dVar.setVisibility(z ? 0 : 8);
    }

    public void a(boolean z, boolean z2) {
        this.e0 = z;
        this.f0 = z2;
        if (y()) {
            if (z) {
                b(false, false);
            } else {
                b(!M(), false);
            }
        }
        E();
    }

    private void b(int i2) {
        if (this.d0) {
            this.T.b(i2);
        }
    }

    public static void a(Activity activity, FinAppConfig finAppConfig, AppConfig appConfig, String str, boolean z, boolean z2, String str2, int i2) {
        if (finAppConfig.isFloatMode()) {
            return;
        }
        if ("default".equals(str)) {
            if (z) {
                com.finogeeks.lib.applet.modules.ext.a.a(activity, Integer.valueOf(i2), (Integer) null, z2);
                return;
            } else {
                com.finogeeks.lib.applet.modules.ext.a.a(activity, finAppConfig.getUiConfig(), Integer.valueOf(i2), (Integer) null);
                return;
            }
        }
        int backgroundColor = appConfig.getBackgroundColor(activity, str2);
        if (z) {
            com.finogeeks.lib.applet.modules.ext.a.a(activity, Integer.valueOf(i2), Integer.valueOf(backgroundColor), z2);
        } else {
            com.finogeeks.lib.applet.modules.ext.a.a(activity, finAppConfig.getUiConfig(), Integer.valueOf(i2), Integer.valueOf(backgroundColor));
        }
    }

    public static void a(Host host, String str, boolean z, int i2) {
        a(host.getL(), host.getFinAppConfig(), host.getAppConfig(), str, z, z, null, i2);
    }

    @Override // com.finogeeks.lib.applet.page.Page, com.finogeeks.lib.applet.page.PageCore.g
    public void a(PageCore pageCore, String str, String str2, String str3) {
        super.a(pageCore, str, str2, str3);
        if ("insertHTMLWebView".equals(str)) {
            E();
            a(this.K, false);
            o(this.K);
            setTopLayout(this.K);
            return;
        }
        if ("removeHTMLWebView".equals(str)) {
            setNavigationBarLayout(this.K);
            f(k(this.K));
            setTopLayout(this.K);
        }
    }

    @Override // com.finogeeks.lib.applet.page.view.d.b
    public void a(int i2, TabItemInfo tabItemInfo) {
        com.finogeeks.lib.applet.p009page.view.d dVar;
        if (tabItemInfo == null || (dVar = this.S) == null) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.e currentTabItemView = dVar.getCurrentTabItemView();
        if (currentTabItemView != null && currentTabItemView.getInfo() == tabItemInfo) {
            b(i2, tabItemInfo);
            return;
        }
        String str = tabItemInfo.pagePath;
        if (!this.b0) {
            this.S.a(str);
            b(i2, tabItemInfo);
        } else {
            Page pageA = this.U.a(str);
            if (pageA != null) {
                str = pageA.K;
            }
            this.J.a(new com.finogeeks.lib.applet.main.queue.b("switchTab", str, false, true, new l(str, i2, tabItemInfo)), new m(str, i2, tabItemInfo));
        }
    }

    private void a(String str, String str2, int i2) {
        this.J.A.sendToServiceJSBridge(str, str2, Integer.valueOf(i2), null);
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void a(String str, String str2, int[] iArr) {
        super.a(str, str2, iArr);
        if (!"custom_event_pageonshow".equals(str) || iArr == null || iArr.length == 0) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.webview.h pageWebView = this.C.getPageWebView();
        for (int i2 : iArr) {
            if (i2 == pageWebView.getViewId()) {
                H();
                return;
            }
        }
    }

    public void a(String str, String str2, int i2, String str3) {
        int rgba;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int color = ColorUtil.parseColor(str);
        boolean zIsLightColor = ColorUtil.isLightColor(color);
        int iB = b(this.w, zIsLightColor);
        int iA = a(this.w, zIsLightColor);
        int iB2 = -1;
        int iComposeColor = ColorUtil.composeColor(ColorUtil.parseRGBA(str2), -1);
        if (n(this.K).booleanValue() && i2 > 0) {
            com.finogeeks.lib.applet.p009page.view.c cVar = this.V;
            this.V = new com.finogeeks.lib.applet.p009page.view.c(color, iComposeColor);
            if (cVar != null) {
                iB2 = cVar.b();
            } else if (!AppConfig.WHITE.equals(this.x.getNavigationBarTextStyle(this.K))) {
                iB2 = -16777216;
            }
            boolean zIsLightColor2 = ColorUtil.isLightColor(iB2);
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("titleTextColor", b(this.w, zIsLightColor2), iB);
            propertyValuesHolderOfInt.setEvaluator(new ArgbEvaluator());
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("leftBtnColor", a(this.w, zIsLightColor2), iA);
            propertyValuesHolderOfInt2.setEvaluator(new ArgbEvaluator());
            if (cVar != null) {
                rgba = cVar.a();
            } else {
                rgba = ColorUtil.parseRGBA(this.x.getNavigationBarBackgroundColor(this.K));
            }
            PropertyValuesHolder propertyValuesHolderOfInt3 = PropertyValuesHolder.ofInt("backgroundColor", rgba, iComposeColor);
            propertyValuesHolderOfInt3.setEvaluator(new ArgbEvaluator());
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.P, propertyValuesHolderOfInt, propertyValuesHolderOfInt2, propertyValuesHolderOfInt3);
            this.c0 = objectAnimatorOfPropertyValuesHolder;
            objectAnimatorOfPropertyValuesHolder.setDuration(i2);
            this.c0.setInterpolator(h(str3));
            this.c0.addUpdateListener(new n());
            this.c0.addListener(new a(str));
            this.c0.start();
            return;
        }
        this.P.setTitleTextColor(iB);
        this.P.setLeftBtnColor(iA);
        this.P.setBackgroundColor(iComposeColor);
        if (AppConfig.COLOR_FFFFFF.equals(str)) {
            this.O.setButtonStyle("light");
        } else {
            this.O.setButtonStyle("dark");
        }
        this.V = new com.finogeeks.lib.applet.p009page.view.c(color, iComposeColor);
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Integer num) {
        FinAppConfig.UIConfig uiConfig = this.w.getUiConfig();
        if (uiConfig == null || !uiConfig.isAlwaysShowBackInDefaultNavigationBar()) {
            if (this.U.b(this) && !e()) {
                this.P.a();
            } else {
                this.P.a(getContext(), num != null ? Integer.valueOf(a(this.w, ColorUtil.isLightColor(num.intValue()))) : null);
            }
        }
    }

    public void a(int i2, String str) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        dVar.a(i2, str);
    }

    public void a(int i2, boolean z) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        dVar.a(i2, z);
    }

    public void a(String str, String str2, String str3, String str4) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        dVar.a(str, str2, str3, str4);
    }

    public void a(int i2, String str, String str2, String str3) {
        com.finogeeks.lib.applet.p009page.view.d dVar = this.S;
        if (dVar == null) {
            return;
        }
        dVar.a(i2, str, str2, str3);
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void a(int i2) {
        super.a(i2);
        b(i2);
    }
}
