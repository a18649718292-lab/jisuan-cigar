package com.finogeeks.lib.applet.modules.appletloadinglayout;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.b;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IFinAppletLoadingPage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b&\u0018\u0000 #2\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0016H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH'J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bH&J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u0015\u0010\u001f\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b J\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001bH&R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", "Landroid/widget/FrameLayout;", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "failedNavigationBar", "Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "getFailedNavigationBar$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "failureLayout", "Landroid/view/View;", "getFailureLayout", "()Landroid/view/View;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "setFinAppInfo", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "loadingLayout", "getLoadingLayout", "getFailureLayoutRes", "", "getLoadingLayoutRes", "onLoadingFailure", "", NotificationCompat.CATEGORY_MESSAGE, "", ProtocolActivity.EXTRA_TITLE, "code", "appId", "onUpdate", "onUpdate$finapplet_release", "appTitle", "appAvatarUrl", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class IFinAppletLoadingPage extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private final NavigationBar failedNavigationBar;
    private final View failureLayout;
    public FinAppInfo finAppInfo;
    private final View loadingLayout;

    /* JADX INFO: compiled from: IFinAppletLoadingPage.kt */
    static final class a implements OnApplyWindowInsetsListener {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            if (ContextKt.isHideLandscapeStatusBar(this.a, b.b())) {
                systemWindowInsetTop = 0;
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(v.getPaddingLeft(), systemWindowInsetTop, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IFinAppletLoadingPage.kt */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x000e A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:4:0x0007, B:8:0x0014, B:10:0x002e, B:12:0x0031, B:13:0x0038, B:7:0x000e), top: B:17:0x0007 }] */
        public final IFinAppletLoadingPage a(FinAppConfig.UIConfig uIConfig, Context context) {
            String loadingLayoutCls;
            Intrinsics.checkParameterIsNotNull(context, "context");
            if (uIConfig != null) {
                try {
                    loadingLayoutCls = uIConfig.getLoadingLayoutCls();
                    if (loadingLayoutCls == null) {
                        loadingLayoutCls = FinAppletDefaultLoadingPage.class.getName();
                    }
                } catch (Exception e) {
                    FLog.e("LoadingPage", "createFinAppletLoadingPage error", e);
                    return new FinAppletDefaultLoadingPage(context);
                }
            } else {
                loadingLayoutCls = FinAppletDefaultLoadingPage.class.getName();
            }
            Object objNewInstance = Class.forName(loadingLayoutCls).getConstructor(Context.class).newInstance(context);
            if (objNewInstance != null) {
                return (IFinAppletLoadingPage) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IFinAppletLoadingPage(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setBackgroundColor(ContextCompat.getColor(context, R.color.fin_color_bg_pure_auto));
        View viewInflate = LayoutInflater.from(context).inflate(getLoadingLayoutRes(), (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "LayoutInflater.from(cont…LoadingLayoutRes(), null)");
        this.loadingLayout = viewInflate;
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        NavigationBar navigationBar = new NavigationBar(context);
        this.failedNavigationBar = navigationBar;
        navigationBar.setLeftButtonVisible(false);
        navigationBar.setVisibility(8);
        linearLayout.addView(navigationBar, new FrameLayout.LayoutParams(-1, -2));
        View viewInflate2 = LayoutInflater.from(context).inflate(getFailureLayoutRes(), (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate2, "LayoutInflater.from(cont…FailureLayoutRes(), null)");
        this.failureLayout = viewInflate2;
        viewInflate2.setVisibility(8);
        linearLayout.addView(viewInflate2, new FrameLayout.LayoutParams(-1, -1));
        ViewCompat.setOnApplyWindowInsetsListener(navigationBar, new a(context));
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: getFailedNavigationBar$finapplet_release, reason: from getter */
    public final NavigationBar getFailedNavigationBar() {
        return this.failedNavigationBar;
    }

    public final View getFailureLayout() {
        return this.failureLayout;
    }

    public abstract int getFailureLayoutRes();

    public final FinAppInfo getFinAppInfo() {
        FinAppInfo finAppInfo = this.finAppInfo;
        if (finAppInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finAppInfo");
        }
        return finAppInfo;
    }

    public final View getLoadingLayout() {
        return this.loadingLayout;
    }

    public abstract int getLoadingLayoutRes();

    @Deprecated(level = DeprecationLevel.WARNING, message = "From 2.36.3 version no callback，please use onLoadingFailure(title: String, msg: String)", replaceWith = @ReplaceWith(expression = "onLoadingFailure(title: String, msg: String)", imports = {}))
    public abstract void onLoadingFailure(String msg);

    public abstract void onLoadingFailure(String title, String msg);

    public void onLoadingFailure(String title, String msg, int code, String appId) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
    }

    public abstract void onUpdate(String appTitle, String appAvatarUrl);

    public final void onUpdate$finapplet_release(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        this.finAppInfo = finAppInfo;
        onUpdate(u.g(finAppInfo.getAppTitle()), u.g(finAppInfo.getAppAvatar()));
    }

    public final void setFinAppInfo(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "<set-?>");
        this.finAppInfo = finAppInfo;
    }
}
