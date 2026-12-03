package com.finogeeks.lib.applet.modules.appletloadinglayout;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FinAppletDefaultLoadingPage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/modules/appletloadinglayout/FinAppletDefaultLoadingPage;", "Lcom/finogeeks/lib/applet/modules/appletloadinglayout/IFinAppletLoadingPage;", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "orientation", "", "getFailureLayoutRes", "getLoadingLayoutRes", "hideTechSupport", "", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "onLoadingFailure", NotificationCompat.CATEGORY_MESSAGE, "", ProtocolActivity.EXTRA_TITLE, "onUpdate", "appTitle", "appAvatarUrl", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class FinAppletDefaultLoadingPage extends IFinAppletLoadingPage {
    private HashMap _$_findViewCache;
    private int orientation;

    /* JADX INFO: compiled from: FinAppletDefaultLoadingPage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/appletloadinglayout/FinAppletDefaultLoadingPage$onUpdate$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a implements BitmapCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.appletloadinglayout.FinAppletDefaultLoadingPage$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppletDefaultLoadingPage.kt */
        static final class C0148a extends Lambda implements Function1<Context, Unit> {
            final /* synthetic */ Bitmap c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0148a(Bitmap bitmap) {
                super(1);
                this.c = bitmap;
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                ((RoundedImageView) FinAppletDefaultLoadingPage.this.getLoadingLayout().findViewById(R.id.ivAvatar)).setImageBitmap(this.c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        a() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            Context context = FinAppletDefaultLoadingPage.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            d.a(context, new C0148a(r));
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletDefaultLoadingPage(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        this.orientation = resources.getConfiguration().orientation;
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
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

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public final int getFailureLayoutRes() {
        return R.layout.fin_applet_fin_applet_default_failure_layout;
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public final int getLoadingLayoutRes() {
        return R.layout.fin_applet_fin_applet_default_loading_layout;
    }

    public boolean hideTechSupport() {
        return false;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = this.orientation;
        int i2 = newConfig.orientation;
        if (i != i2) {
            this.orientation = i2;
            TextView textView = (TextView) getFailureLayout().findViewById(R.id.btnFailReload);
            ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : null);
            if (marginLayoutParams != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                marginLayoutParams.topMargin = (int) context.getResources().getDimension(R.dimen.fin_btn_fail_reload_margin);
                textView.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    @Deprecated(level = DeprecationLevel.WARNING, message = "from 2.36.3 version not callback this", replaceWith = @ReplaceWith(expression = "onLoadingFailure(title: String, msg: String)", imports = {}))
    public final void onLoadingFailure(String msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        if (hideTechSupport()) {
            View viewFindViewById = getFailureLayout().findViewById(R.id.ivTechSupport);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "failureLayout.findViewBy…View>(R.id.ivTechSupport)");
            ((ImageView) viewFindViewById).setVisibility(8);
        } else {
            View viewFindViewById2 = getFailureLayout().findViewById(R.id.ivTechSupport);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "failureLayout.findViewBy…View>(R.id.ivTechSupport)");
            ((ImageView) viewFindViewById2).setVisibility(0);
        }
        TextView textView = (TextView) getFailureLayout().findViewById(R.id.tvLoadingFailed);
        Intrinsics.checkExpressionValueIsNotNull(textView, "failureLayout.tvLoadingFailed");
        textView.setText(msg);
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public final void onUpdate(String appTitle, String appAvatarUrl) {
        Intrinsics.checkParameterIsNotNull(appTitle, "appTitle");
        Intrinsics.checkParameterIsNotNull(appAvatarUrl, "appAvatarUrl");
        if (hideTechSupport()) {
            View viewFindViewById = getLoadingLayout().findViewById(R.id.ivTechSupport);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "loadingLayout.findViewBy…View>(R.id.ivTechSupport)");
            ((ImageView) viewFindViewById).setVisibility(8);
        } else {
            View viewFindViewById2 = getLoadingLayout().findViewById(R.id.ivTechSupport);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "loadingLayout.findViewBy…View>(R.id.ivTechSupport)");
            ((ImageView) viewFindViewById2).setVisibility(0);
        }
        TextView textView = (TextView) getLoadingLayout().findViewById(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "loadingLayout.tvTitle");
        textView.setText(appTitle);
        if (u.b((CharSequence) appAvatarUrl)) {
            ImageLoader.Companion companion = ImageLoader.INSTANCE;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            companion.get(context).load(appAvatarUrl, getFinAppInfo(), new a());
        }
        View viewFindViewById3 = getLoadingLayout().findViewById(R.id.ivTechSupport);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "loadingLayout.findViewBy…View>(R.id.ivTechSupport)");
        ((ImageView) viewFindViewById3).setVisibility(8);
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public final void onLoadingFailure(String title, String msg) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        TextView textView = (TextView) getFailureLayout().findViewById(R.id.tvLoadingFailedTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "failureLayout.tvLoadingFailedTitle");
        textView.setText(title);
        TextView textView2 = (TextView) getFailureLayout().findViewById(R.id.tvLoadingFailed);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "failureLayout.tvLoadingFailed");
        textView2.setText(msg);
    }
}
