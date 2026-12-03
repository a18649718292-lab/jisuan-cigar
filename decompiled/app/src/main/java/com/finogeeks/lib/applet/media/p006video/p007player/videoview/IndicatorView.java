package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndicatorView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001fB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/videoview/IndicatorView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "progress", "", "setProgress", "(I)V", AppConfig.NAVIGATION_STYLE_HIDE, "()V", "icon", PlayerWindowManager.PIP_MODE_MAX, "show", "(II)V", "", "density", "F", "Landroid/widget/ImageView;", "iconView", "Landroid/widget/ImageView;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/Indicator;", "indicator", "Lcom/finogeeks/lib/applet/media/video/player/videoview/Indicator;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class IndicatorView extends LinearLayout {
    private ImageView b;
    private Indicator c;

    /* JADX INFO: compiled from: IndicatorView.kt */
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

    public IndicatorView(Context context) {
        super(context);
        setOrientation(1);
        setGravity(17);
        setVisibility(8);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        float f = resources.getDisplayMetrics().density;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_indicator_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.icon)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.indicator)");
        this.c = (Indicator) viewFindViewById2;
    }

    public final void a(int i, int i2) {
        this.b.setImageResource(i);
        this.c.setMax(i2);
        setVisibility(0);
    }

    public final void setProgress(int progress) {
        this.c.setProgress(progress);
    }

    public final void a() {
        setVisibility(8);
    }

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        setGravity(17);
        setVisibility(8);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        float f = resources.getDisplayMetrics().density;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_indicator_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.icon)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.indicator)");
        this.c = (Indicator) viewFindViewById2;
    }

    public IndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        setGravity(17);
        setVisibility(8);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        float f = resources.getDisplayMetrics().density;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_indicator_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.icon);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.icon)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.indicator)");
        this.c = (Indicator) viewFindViewById2;
    }
}
