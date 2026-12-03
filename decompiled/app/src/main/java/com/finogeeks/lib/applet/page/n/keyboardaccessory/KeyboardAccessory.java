package com.finogeeks.lib.applet.page.n.keyboardaccessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.model.KeyboardAccessoryParams;
import com.finogeeks.lib.applet.model.KeyboardAccessoryStyle;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardAccessory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u001b¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/keyboardaccessory/KeyboardAccessory;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/components/keyboard/IKeyboardExtension;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;", "params", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;)V", "", "onAttachedToWindow", "()V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onKeyboardHide", "", "height", "onKeyboardShow", "(I)V", "keyboardAccessoryParams", "update", "(Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;)V", "Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;", "style", "updateLayout", "(Lcom/finogeeks/lib/applet/model/KeyboardAccessoryStyle;)V", "Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;", "getParams", "()Lcom/finogeeks/lib/applet/model/KeyboardAccessoryParams;", "setParams", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class KeyboardAccessory extends FrameLayout implements com.finogeeks.lib.applet.p009page.components.keyboard.a {
    public KeyboardAccessoryParams b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.e.b$a */
    /* JADX INFO: compiled from: KeyboardAccessory.kt */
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

    public /* synthetic */ KeyboardAccessory(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public void a(int i) {
        KeyboardAccessoryParams keyboardAccessoryParams = this.b;
        if (keyboardAccessoryParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        }
        setVisibility(keyboardAccessoryParams.getHide() ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i;
        requestLayout();
    }

    public final KeyboardAccessoryParams getParams() {
        KeyboardAccessoryParams keyboardAccessoryParams = this.b;
        if (keyboardAccessoryParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        }
        return keyboardAccessoryParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyboardAccessoryParams keyboardAccessoryParams = this.b;
        if (keyboardAccessoryParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        }
        a(keyboardAccessoryParams.getStyle());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return true;
    }

    public final void setParams(KeyboardAccessoryParams keyboardAccessoryParams) {
        Intrinsics.checkParameterIsNotNull(keyboardAccessoryParams, "<set-?>");
        this.b = keyboardAccessoryParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardAccessory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public KeyboardAccessory(Context context, KeyboardAccessoryParams params) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        this.b = params;
        setTag(params.getId());
    }

    public void a() {
        setVisibility(8);
    }

    public final void a(KeyboardAccessoryParams keyboardAccessoryParams) {
        Intrinsics.checkParameterIsNotNull(keyboardAccessoryParams, "keyboardAccessoryParams");
        FLog.d$default("KeyboardAccessory", "update\r\nkeyboardAccessoryParams : " + keyboardAccessoryParams + "\r\nparams: " + keyboardAccessoryParams, null, 4, null);
        KeyboardAccessoryParams keyboardAccessoryParams2 = this.b;
        if (keyboardAccessoryParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        }
        if (Intrinsics.areEqual(keyboardAccessoryParams, keyboardAccessoryParams2)) {
            return;
        }
        KeyboardAccessoryParams keyboardAccessoryParams3 = this.b;
        if (keyboardAccessoryParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        }
        KeyboardAccessoryStyle style = keyboardAccessoryParams3.getStyle();
        KeyboardAccessoryStyle style2 = keyboardAccessoryParams.getStyle();
        if (style2 == null || !(!Intrinsics.areEqual(style2, style))) {
            KeyboardAccessoryParams keyboardAccessoryParams4 = this.b;
            if (keyboardAccessoryParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            }
            if (keyboardAccessoryParams4.getHide() == keyboardAccessoryParams.getHide()) {
                return;
            }
        }
        this.b = keyboardAccessoryParams;
        a(style2);
    }

    private final void a(KeyboardAccessoryStyle keyboardAccessoryStyle) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            layoutParams2.height = m.a(context, RangesKt.coerceAtMost(s.a(keyboardAccessoryStyle != null ? keyboardAccessoryStyle.getHeight() : null).floatValue(), 200.0f));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }
}
