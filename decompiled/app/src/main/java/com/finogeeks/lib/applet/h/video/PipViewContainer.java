package com.finogeeks.lib.applet.h.video;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.MeasureManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PipViewContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/PipViewContainer;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "dockToEdge", "()V", "", "dockEdge", "I", "getDockEdge", "()I", "Lcom/finogeeks/lib/applet/main/host/Host;", "isDragging", "Z", "", "lastX", "F", "lastY", "startX", "startY", "touchSlop", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class PipViewContainer extends FrameLayout {
    private float b;
    private float c;
    private float d;
    private float e;
    private boolean f;
    private final int g;
    private final int h;
    private final Host i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.b$a */
    /* JADX INFO: compiled from: PipViewContainer.kt */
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
    public PipViewContainer(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.i = host;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
        this.g = viewConfiguration.getScaledTouchSlop();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.h = s.a((Number) 16, context);
    }

    private final void a() {
        float bottom;
        MeasureManager c0;
        Object parent = getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        View view = (View) parent;
        float width = getWidth() * getScaleX();
        float height = getHeight() * getScaleY();
        float right = ((double) (getTranslationX() + (width / ((float) 2)))) > ((double) view.getRight()) / 2.0d ? (view.getRight() - width) - this.h : this.h;
        Host host = this.i;
        int iE = (!(host instanceof AppHost) || (c0 = ((AppHost) host).getC0()) == null) ? 0 : c0.e();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int statusBarHeightInPixel = ContextKt.getStatusBarHeightInPixel(context);
        if (PlayerWindowManager.INSTANCE.isInFullscreenMode()) {
            statusBarHeightInPixel = 0;
        }
        if (getTranslationY() < this.h + iE + statusBarHeightInPixel) {
            bottom = iE + statusBarHeightInPixel;
        } else {
            bottom = getTranslationY() > (((float) view.getBottom()) - height) - ((float) this.h) ? (view.getBottom() - height) - this.h : getTranslationY();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "translationX", getTranslationX(), right), ObjectAnimator.ofFloat(this, "translationY", getTranslationY(), bottom));
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        animatorSet.setDuration(context2.getResources().getInteger(R.integer.config_shortAnimTime));
        animatorSet.start();
    }

    /* JADX INFO: renamed from: getDockEdge, reason: from getter */
    public final int getH() {
        return this.h;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return super.onTouchEvent(event);
        }
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        int action = event.getAction();
        if (action == 0) {
            this.d = rawX;
            this.e = rawY;
            this.b = rawX;
            this.c = rawY;
            return super.onTouchEvent(event);
        }
        if (action != 1) {
            if (action == 2) {
                if (this.f) {
                    float f = rawX - this.d;
                    float f2 = rawY - this.e;
                    Log.v("PipViewContainer", "translationX=" + getTranslationX() + " ; translationY=" + getTranslationY() + "  ;  deltaX=" + f + " ;deltaY=" + f2);
                    setTranslationX(getTranslationX() + f);
                    setTranslationY(getTranslationY() + f2);
                } else {
                    this.f = Math.abs(rawX - this.b) >= ((float) this.g) || Math.abs(rawY - this.c) >= ((float) this.g);
                }
                this.d = rawX;
                this.e = rawY;
                if (this.f) {
                    return true;
                }
                return super.onTouchEvent(event);
            }
        } else {
            if (this.f) {
                a();
                this.f = false;
                return true;
            }
            this.b = 0.0f;
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = false;
        }
        return super.onTouchEvent(event);
    }
}
