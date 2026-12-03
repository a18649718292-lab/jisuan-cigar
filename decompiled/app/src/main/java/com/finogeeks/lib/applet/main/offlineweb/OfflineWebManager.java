package com.finogeeks.lib.applet.main.offlineweb;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OfflineWebManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010!\u001a\u00020\nH\u0000¢\u0006\u0004\b \u0010\u0019J\u0017\u0010\"\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010(\u001a\u00020\nH\u0000¢\u0006\u0004\b'\u0010\u0019J\u0017\u0010(\u001a\u00020\n2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u0019J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0019R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R#\u00109\u001a\n 4*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00106\u001a\u0004\bG\u0010HR#\u0010N\u001a\n 4*\u0004\u0018\u00010J0J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00106\u001a\u0004\bL\u0010MR$\u0010P\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR\"\u0010Y\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Q\u001a\u0004\bZ\u0010S\"\u0004\b[\u0010UR\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010c\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010Q\u001a\u0004\bd\u0010S\"\u0004\be\u0010UR#\u0010h\u001a\n 4*\u0004\u0018\u00010O0O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u00106\u001a\u0004\bg\u0010SR\u001b\u0010m\u001a\u00020i8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bj\u00106\u001a\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/finogeeks/lib/applet/main/offlineweb/OfflineWebManager;", "Lcom/finogeeks/lib/applet/widget/OrientationListenLayout$OnOrientationChangedListener;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "appHost", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "<init>", "(Lcom/finogeeks/lib/applet/main/host/AppHost;Lcom/finogeeks/lib/applet/api/ApisManager;)V", "", "orientation", "", "onOrientationChanged", "(I)V", "Landroid/view/KeyEvent;", "event", "", "canDispatchTVKeyEvent", "(Landroid/view/KeyEvent;)Z", "wholePage", "Landroid/graphics/Bitmap;", "captureContentAsBitmap$finapplet_release", "(Z)Landroid/graphics/Bitmap;", "captureContentAsBitmap", "changeMoreMenuLayoutByOrientation", "changeMoreMenuVisibility$finapplet_release", "()V", "changeMoreMenuVisibility", "destroy$finapplet_release", "destroy", "initMoreMenu", "initView$finapplet_release", "initView", "loadContent$finapplet_release", "loadContent", "offlineWebDispatchKeyEvent", "(Landroid/view/KeyEvent;)V", "frontColor", "refreshCapsuleView", "refreshNavigationBar", "refreshStatusBar$finapplet_release", "refreshStatusBar", "setNavigationBarLayout", "updateNavigationBackBtn", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "Lcom/finogeeks/lib/applet/api/ApisManager;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "kotlin.jvm.PlatformType", "capsuleView$delegate", "Lkotlin/Lazy;", "getCapsuleView", "()Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Landroid/view/ViewGroup;", "container$delegate", "getContainer$finapplet_release", "()Landroid/view/ViewGroup;", "container", "Lcom/finogeeks/lib/applet/widget/FinMouseView;", "finMouseView", "Lcom/finogeeks/lib/applet/widget/FinMouseView;", "isMoreMenuInitialized", "Z", "isPageLoaded", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "moreMenu$delegate", "getMoreMenu", "()Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "moreMenu", "Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "navigationBar$delegate", "getNavigationBar", "()Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "navigationBar", "", "offlineWebPathForDataReport", "Ljava/lang/String;", "getOfflineWebPathForDataReport", "()Ljava/lang/String;", "setOfflineWebPathForDataReport", "(Ljava/lang/String;)V", "offlineWebPathIdForDataReport", "getOfflineWebPathIdForDataReport", "setOfflineWebPathIdForDataReport", "originUrl", "getOriginUrl", "setOriginUrl", "", "startShowTimestampForDataReport", "J", "getStartShowTimestampForDataReport", "()J", "setStartShowTimestampForDataReport", "(J)V", "startUrl", "getStartUrl", "setStartUrl", "title$delegate", "getTitle", ProtocolActivity.EXTRA_TITLE, "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "webLayout$delegate", "getWebLayout$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "webLayout", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class OfflineWebManager implements OrientationListenLayout.a {
    static final /* synthetic */ KProperty[] t = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), ProtocolActivity.EXTRA_TITLE, "getTitle()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), "container", "getContainer$finapplet_release()Landroid/view/ViewGroup;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), "navigationBar", "getNavigationBar()Lcom/finogeeks/lib/applet/page/view/NavigationBar;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), "webLayout", "getWebLayout$finapplet_release()Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), "capsuleView", "getCapsuleView()Lcom/finogeeks/lib/applet/page/view/CapsuleView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OfflineWebManager.class), "moreMenu", "getMoreMenu()Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;"))};
    private final FinAppHomeActivity b;
    private final AppConfig c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private com.finogeeks.lib.applet.widget.b g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private boolean k;
    private boolean l;
    private String m;
    private String n;
    private String o;
    private long p;
    private String q;
    private final AppHost r;
    private final com.finogeeks.lib.applet.api.c s;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$a */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$b */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class b extends Lambda implements Function0<CapsuleView> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CapsuleView invoke() {
            return (CapsuleView) OfflineWebManager.this.b.findViewById(R.id.capsuleView);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$c */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class c extends Lambda implements Function0<ViewGroup> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            View viewInflate = OfflineWebManager.this.b.getLayoutInflater().inflate(R.layout.fin_applet_offline_web, (ViewGroup) OfflineWebManager.this.r.p(), false);
            if (viewInflate == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            ((NavigationBar) viewGroup.findViewById(R.id.navigationBar)).setAdaptToCapsule(true);
            ((NavigationBar) viewGroup.findViewById(R.id.navigationBar)).setLeftButtonVisible(false);
            return viewGroup;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$d */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    public static final class d implements AbsMoreMenu.b {
        d() {
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String a() {
            return "";
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public int b() {
            return 0;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String c() {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$e */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
            if (capsuleHandler != null) {
                capsuleHandler.onMoreButtonClick(OfflineWebManager.this.b, OfflineWebManager.this.r.getAppId(), new CapsuleHandler.MoreButtonClickHandler(OfflineWebManager.this.r));
            } else {
                OfflineWebManager.this.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$f */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OfflineWebManager.this.i().h();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$g */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class g implements OnApplyWindowInsetsListener {
        g() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            if (ContextKt.isHideLandscapeStatusBar(OfflineWebManager.this.b, OfflineWebManager.this.r.getFinAppConfig().getUiConfig())) {
                systemWindowInsetTop = 0;
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), systemWindowInsetTop, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$h */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class h extends Lambda implements Function1<String, String> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(JSONObject jSONObject) {
            super(1);
            this.b = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            String strOptString = this.b.optString("queryParams");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"queryParams\")");
            return strOptString;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$i */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class i extends Lambda implements Function0<AbsMoreMenu> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AbsMoreMenu invoke() {
            return AbsMoreMenu.w.a(OfflineWebManager.this.r);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$j */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class j extends Lambda implements Function0<NavigationBar> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final NavigationBar invoke() {
            return (NavigationBar) OfflineWebManager.this.c().findViewById(R.id.navigationBar);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$k */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    static final class k extends Lambda implements Function0<String> {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OfflineWebManager.this.c.getNavigationBarTitleText(null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$l */
    /* JADX INFO: compiled from: OfflineWebManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebLayout;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class l extends Lambda implements Function0<FinHTMLWebLayout> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.k.a$l$a */
        /* JADX INFO: compiled from: OfflineWebManager.kt */
        public static final class a implements FinHTMLWebLayout.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout.a
            public void a() {
                OfflineWebManager.this.s();
            }

            @Override // com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout.a
            public void a(String title) {
                Intrinsics.checkParameterIsNotNull(title, "title");
                String strP = OfflineWebManager.this.p();
                Intrinsics.checkExpressionValueIsNotNull(strP, "this@OfflineWebManager.title");
                if (strP.length() == 0) {
                    OfflineWebManager.this.o().setTitle(title);
                }
            }
        }

        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinHTMLWebLayout invoke() {
            return new FinHTMLWebLayout(OfflineWebManager.this.r, OfflineWebManager.this.s, (com.finogeeks.lib.applet.api.f) null, (com.finogeeks.lib.applet.p009page.view.webview.h) null, new a());
        }
    }

    static {
        new a(null);
    }

    public OfflineWebManager(AppHost appHost, com.finogeeks.lib.applet.api.c apisManager) {
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        this.r = appHost;
        this.s = apisManager;
        this.b = appHost.getL();
        this.c = appHost.getAppConfig();
        this.d = LazyKt.lazy(new k());
        this.e = LazyKt.lazy(new c());
        this.f = LazyKt.lazy(new j());
        this.h = LazyKt.lazy(new l());
        this.i = LazyKt.lazy(new b());
        this.j = LazyKt.lazy(new i());
        this.p = System.currentTimeMillis();
        this.q = "https://finofflineweb.com";
    }

    private final CapsuleView m() {
        Lazy lazy = this.i;
        KProperty kProperty = t[4];
        return (CapsuleView) lazy.getValue();
    }

    private final AbsMoreMenu n() {
        Lazy lazy = this.j;
        KProperty kProperty = t[5];
        return (AbsMoreMenu) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationBar o() {
        Lazy lazy = this.f;
        KProperty kProperty = t[2];
        return (NavigationBar) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String p() {
        Lazy lazy = this.d;
        KProperty kProperty = t[0];
        return (String) lazy.getValue();
    }

    private final void q() {
        if (this.k) {
            return;
        }
        this.k = true;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12, -1);
        c().addView(n(), layoutParams);
        n().setMoreMenuListener(new d());
        a(ContextKt.screenOrientation(this.b));
    }

    private final void r() {
        boolean windowFullscreen = this.c.getWindowFullscreen();
        String windowNavigationStyle = this.c.getWindowNavigationStyle();
        if (windowFullscreen || Intrinsics.areEqual(AppConfig.NAVIGATION_STYLE_CUSTOM, windowNavigationStyle) || Intrinsics.areEqual(AppConfig.NAVIGATION_STYLE_CUSTOM_V2, windowNavigationStyle)) {
            o().setNavigationStyle(windowNavigationStyle);
            NavigationBar navigationBar = o();
            Intrinsics.checkExpressionValueIsNotNull(navigationBar, "navigationBar");
            navigationBar.setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual("default", windowNavigationStyle)) {
            o().setNavigationStyle("default");
            NavigationBar navigationBar2 = o();
            Intrinsics.checkExpressionValueIsNotNull(navigationBar2, "navigationBar");
            navigationBar2.setVisibility(0);
            return;
        }
        o().setNavigationStyle(AppConfig.NAVIGATION_STYLE_HIDE);
        NavigationBar navigationBar3 = o();
        Intrinsics.checkExpressionValueIsNotNull(navigationBar3, "navigationBar");
        navigationBar3.setVisibility(8);
        CapsuleView capsuleView = m();
        Intrinsics.checkExpressionValueIsNotNull(capsuleView, "capsuleView");
        capsuleView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        if (i().d()) {
            o().setLeftButtonVisible(true);
        } else {
            o().setLeftButtonVisible(false);
        }
    }

    public final ViewGroup c() {
        Lazy lazy = this.e;
        KProperty kProperty = t[1];
        return (ViewGroup) lazy.getValue();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getM() {
        return this.m;
    }

    public final FinHTMLWebLayout i() {
        Lazy lazy = this.h;
        KProperty kProperty = t[3];
        return (FinHTMLWebLayout) lazy.getValue();
    }

    public final void j() {
        m().setOnMoreButtonClickListener(new e());
        o().setOnLeftButtonClickListener(new f());
        ViewCompat.setOnApplyWindowInsetsListener(o(), new g());
        ViewCompat.requestApplyInsets(o());
        ((OrientationListenLayout) c().findViewById(R.id.webContainer)).setOnOrientationChangedListener(this);
        ((OrientationListenLayout) c().findViewById(R.id.webContainer)).addView(i(), -1, -1);
        if (Intrinsics.areEqual((Object) this.r.getC().getEnableAccessibility(), (Object) true)) {
            this.g = new com.finogeeks.lib.applet.widget.b(this.b);
            ((OrientationListenLayout) c().findViewById(R.id.webContainer)).addView(this.g, -1, -1);
            com.finogeeks.lib.applet.widget.b bVar = this.g;
            if (bVar != null) {
                bVar.bringToFront();
            }
        }
    }

    public final void k() {
        boolean z;
        String miniAppSourcePath = this.c.getMiniAppSourcePath(this.b);
        boolean zA = com.finogeeks.lib.applet.m.a.a.a(this.r.getAppId());
        if (zA) {
            d1.c(this.r, "web.json");
        }
        File file = new File(miniAppSourcePath + "/web.json");
        if (file.exists()) {
            this.c.initConfig(this.b, this.r, FilesKt.readText$default(file, null, 1, null));
            z = true;
        } else {
            z = false;
        }
        int iB = com.finogeeks.lib.applet.page.b.b(this.c, (String) null);
        d(iB);
        if (z) {
            r();
            c(iB);
        }
        b(iB);
        if (zA) {
            d1.c(this.r, "packageExtConfig.json");
        }
        File file2 = new File(miniAppSourcePath + "/packageExtConfig.json");
        if (!file2.exists()) {
            FLog.e$default("OfflineWebManager", "loadContent config file not exists", null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject(FilesKt.readText$default(file2, null, 1, null));
        String strOptString = jSONObject.optString("miniprogramRoot");
        String strOptString2 = jSONObject.optString("entryFile");
        FinAppInfo.StartParams startParams = this.r.getC().getStartParams();
        String strA = u.a(startParams != null ? startParams.launchParams : null, new h(jSONObject));
        try {
            String oriUrl = jSONObject.optString("originUrl", "https://finofflineweb.com");
            Intrinsics.checkExpressionValueIsNotNull(oriUrl, "oriUrl");
            if (oriUrl.length() > 0) {
                URL url = new URL(oriUrl);
                String protocol = url.getProtocol();
                if (Intrinsics.areEqual(protocol, "https") || Intrinsics.areEqual(protocol, "http")) {
                    this.q = protocol + "://" + url.getAuthority();
                } else {
                    FLog.e$default("OfflineWebManager", "originUrl protocol is not http/https", null, 4, null);
                }
            }
        } catch (Exception e2) {
            FLog.e("OfflineWebManager", "originUrl format error", e2);
        }
        FLog.d$default("OfflineWebManager", "loadContent miniprogramRoot:" + strOptString + " entryFile:" + strOptString2 + " queryParams:" + strA + " originUrl:" + this.q, null, 4, null);
        String str = this.q + "/finofflineweb" + new File(miniAppSourcePath + g4.n + strOptString, strOptString2).getAbsolutePath();
        if (strA.length() > 0) {
            str = str + '?' + strA;
        }
        i().getWebView().loadUrl(str);
        this.m = str;
        if (this.l) {
            return;
        }
        FLog.d$default("OfflineWebManager", "transitionToSuccessState, cold start", null, 4, null);
        this.l = true;
        this.r.P();
        this.r.u().h().a(EventKt.APPLET_START_TYPE_COLD, "", null);
    }

    public final void l() {
        d(com.finogeeks.lib.applet.page.b.b(this.c, (String) null));
    }

    @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
    public void onOrientationChanged(int orientation) {
        a(orientation);
    }

    private final void c(int i2) {
        com.finogeeks.lib.applet.page.b.a(this.r.getFinAppConfig(), o(), i2);
        o().setBackgroundColor(com.finogeeks.lib.applet.page.b.a(this.c, (String) null));
        o().setTitle(p());
    }

    public final void a(String str) {
        this.n = str;
    }

    public final void b(String str) {
        this.o = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getO() {
        return this.o;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getQ() {
        return this.q;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getP() {
        return this.p;
    }

    private final void d(int i2) {
        com.finogeeks.lib.applet.page.b.a(this.r, this.c.getWindowNavigationStyle(), this.c.getWindowFullscreen(), i2);
    }

    public final void a(long j2) {
        this.p = j2;
    }

    public final void b(KeyEvent keyEvent) {
        com.finogeeks.lib.applet.widget.b bVar = this.g;
        if (bVar != null) {
            bVar.a(i().getWebView(), keyEvent);
        }
    }

    private final void a(int i2) {
        if (this.k) {
            n().b(i2);
            ViewGroup.LayoutParams layoutParams = n().getLayoutParams();
            if (layoutParams != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                boolean zIsFloatMode = this.r.getFinAppConfig().isFloatMode();
                if (i2 != 1 && !zIsFloatMode) {
                    layoutParams2.removeRule(6);
                } else {
                    layoutParams2.addRule(6, R.id.webContainer);
                }
                n().setLayoutParams(layoutParams2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }

    private final void b(int i2) {
        com.finogeeks.lib.applet.page.b.a(m(), i2);
        m().a(Boolean.valueOf(!this.c.isHideNavigationBarMoreButton(null)), Boolean.valueOf(!this.c.isHideNavigationBarCloseButton(null)));
        o().a(m(), (ImageButton) null);
    }

    public final void b() {
        i().getWebView().destroy();
    }

    public final boolean a(KeyEvent keyEvent) {
        com.finogeeks.lib.applet.widget.b bVar;
        if (!Intrinsics.areEqual((Object) this.r.getC().getEnableAccessibility(), (Object) true) || (bVar = this.g) == null || bVar == null) {
            return false;
        }
        return bVar.a(keyEvent);
    }

    public final void a() {
        q();
        n().a();
    }

    public final Bitmap a(boolean z) {
        return com.finogeeks.lib.applet.modules.ext.g.a(i().getWebView(), z);
    }
}
