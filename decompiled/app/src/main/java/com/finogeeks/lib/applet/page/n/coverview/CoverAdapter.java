package com.finogeeks.lib.applet.page.n.coverview;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.PlayerWindow;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Label;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Style;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CoverAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001:\u0001*B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\"\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "iCover", "Landroid/widget/FrameLayout;", "cover", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/components/coverview/ICover;Landroid/widget/FrameLayout;)V", "contentView", "", "addContent", "(Landroid/widget/FrameLayout;)V", "parent", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "coverParams", "create", "(Landroid/widget/FrameLayout;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "", "value", "expandWidth", "(F)F", "", "backgroundColor", "", "borderColor", "borderWidth", "borderRadius", "Landroid/graphics/drawable/Drawable;", "getBackground", "(Ljava/lang/String;IFF)Landroid/graphics/drawable/Drawable;", "renderContent", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "update", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "getICover$finapplet_release", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class CoverAdapter {
    private final Context a;
    private final ICover<? extends CoverAdapter> b;
    private final FrameLayout c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.a$a */
    /* JADX INFO: compiled from: CoverAdapter.kt */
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

    public CoverAdapter(Context context, ICover<? extends CoverAdapter> iCover, FrameLayout cover) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(iCover, "iCover");
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        this.a = context;
        this.b = iCover;
        this.c = cover;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getA() {
        return this.a;
    }

    public abstract void a(FrameLayout frameLayout);

    public abstract void a(CoverParams coverParams);

    public final ICover<? extends CoverAdapter> b() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(FrameLayout parent, CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        this.b.setCoverParams(coverParams);
        this.c.setTag(coverParams.getViewId());
        if (parent instanceof ICover) {
            ((ICover) parent).a(this.b);
        } else {
            parent.addView(this.c, -1, -2);
        }
        a(this.b.getContentView());
        b(coverParams);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    public final void b(CoverParams coverParams) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        this.b.getCoverParams().update(coverParams);
        Position position = this.b.getCoverParams().getPosition();
        if (position != null) {
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (this instanceof CoverViewAdapter) {
                Label label = coverParams.getLabel();
                if (u.b((CharSequence) (label != null ? label.getContent() : null))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            int iA = m.a(this.a, z2 ? a(s.a(position.getWidth()).floatValue()) : s.a(position.getWidth()).floatValue());
            int iA2 = m.a(this.a, s.a(position.getHeight()).floatValue());
            if (iA != layoutParams2.width) {
                layoutParams2.width = iA;
                z = true;
            } else {
                z = false;
            }
            if (iA2 != layoutParams2.height) {
                layoutParams2.height = iA2;
                z = true;
            }
            ICover<? extends CoverAdapter> parentCover = this.b.getParentCover();
            if (position.getOffsetTop() != null) {
                this.c.setTranslationX(m.a(this.a, s.a(position.getOffsetLeft()).floatValue()));
                this.c.setTranslationY(m.a(this.a, s.a(position.getOffsetTop()).floatValue()));
            } else if (!(parentCover instanceof ICover)) {
                ViewParent parent = this.b.getContentView().getParent();
                Context context = this.a;
                if (!(context instanceof Activity)) {
                    context = null;
                }
                Activity activity = (Activity) context;
                ViewGroup viewGroup = activity != null ? (ViewGroup) activity.findViewById(R.id.fin_applet_player_window) : null;
                PlayerWindow playerWindow = (PlayerWindow) (viewGroup instanceof PlayerWindow ? viewGroup : null);
                if (playerWindow == null || !playerWindow.h()) {
                    i = 0;
                    i2 = 0;
                    Object parent2 = parent;
                    while ((parent2 instanceof View) && !(parent2 instanceof FinWebView)) {
                        View view = (View) parent2;
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                            i += marginLayoutParams.leftMargin;
                            i2 += marginLayoutParams.topMargin;
                        }
                        parent2 = view.getParent();
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                this.c.setTranslationX(m.a(this.a, s.a(position.getLeft()).floatValue()) - i);
                this.c.setTranslationY(m.a(this.a, s.a(position.getTop()).floatValue()) - i2);
            } else if (Intrinsics.areEqual((Object) this.b.getCoverParams().getInKeyboardAccessory(), (Object) true)) {
                this.c.setTranslationX(m.a(this.a, s.a(position.getLeft()).floatValue()));
                this.c.setTranslationY(m.a(this.a, s.a(position.getTop()).floatValue()));
            } else {
                Position position2 = parentCover.getCoverParams().getPosition();
                int iA3 = m.a(this.a, s.a(position2 != null ? position2.getTop() : null).floatValue());
                this.c.setTranslationX(m.a(this.a, s.a(position.getLeft()).floatValue()) - m.a(this.a, s.a(position2 != null ? position2.getLeft() : null).floatValue()));
                this.c.setTranslationY(m.a(this.a, s.a(position.getTop()).floatValue()) - iA3);
            }
        } else {
            z = false;
        }
        Style style = this.b.getCoverParams().getStyle();
        if (style != null) {
            this.c.setBackground(a(style.getBgColor(), ColorUtil.parseColor(u.a(style.getBorderColor(), "#00000000")), s.a(style.getBorderWidth()).floatValue(), s.a(style.getBorderRadius()).floatValue()));
            this.c.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            this.c.setClipToOutline(true);
            List<Double> padding = style.getPadding();
            if (padding != null && padding.size() > 3) {
                this.c.setPadding(s.a(padding.get(3), this.a), s.a(padding.get(0), this.a), s.a(padding.get(1), this.a), s.a(padding.get(2), this.a));
            }
            if (Intrinsics.areEqual(style.getScaleX(), 0.0f) || Intrinsics.areEqual(style.getScaleY(), 0.0f)) {
                this.c.setVisibility(8);
            } else {
                this.c.setVisibility(0);
            }
            Float scaleX = style.getScaleX();
            if (scaleX != null) {
                this.c.setScaleX(scaleX.floatValue());
            }
            Float scaleY = style.getScaleY();
            if (scaleY != null) {
                this.c.setScaleY(scaleY.floatValue());
            }
            Float rotate = style.getRotate();
            if (rotate != null) {
                this.c.setRotation(rotate.floatValue());
            }
            Float opacity = style.getOpacity();
            if (opacity != null) {
                this.c.setAlpha(opacity.floatValue());
            }
        }
        Integer zIndex = this.b.getCoverParams().getZIndex();
        if (zIndex != null) {
            this.c.setZ(zIndex.intValue());
        }
        a(coverParams);
        if (z) {
            this.c.requestLayout();
        }
    }

    private final Drawable a(String str, int i, float f, float f2) {
        Context context = this.a;
        int color = ColorUtil.parseColor(str);
        float fA = m.a(context, f2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fA);
        gradientDrawable.setStroke(s.a(Float.valueOf(f), context), i);
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    private final float a(float f) {
        if (f > 100) {
            return f;
        }
        Resources resources = this.a.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        float f2 = 1;
        float f3 = (0.02f + f2) * (resources.getDisplayMetrics().density / 2.75f);
        if (f3 - f2 > 0.04f) {
            f3 = f2 + 0.04f;
        }
        return f * f3;
    }
}
