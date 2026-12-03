package com.finogeeks.lib.applet.utils.keyboard;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardHeightProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u000b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider;", "Lcom/finogeeks/lib/applet/utils/keyboard/AbsKeyboardHeightProvider;", "Landroid/app/Activity;", q2.b, "<init>", "(Landroid/app/Activity;)V", "", "onAttachedToWindow", "()V", "onDestroy", "onDetachedFromWindow", "com/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider$cursorMoveListener$1", "cursorMoveListener", "Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider$cursorMoveListener$1;", "Landroid/widget/PopupWindow;", "cursorPopWin", "Landroid/widget/PopupWindow;", "Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider$Debugger;", "debugger", "Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider$Debugger;", "Landroid/view/View;", "getDecorView", "()Landroid/view/View;", "decorView", "rulerPopWin", "Companion", "Debugger", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class KeyboardHeightProvider extends AbsKeyboardHeightProvider {
    private final b d;
    private final PopupWindow e;
    private final PopupWindow f;
    private final c g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.c$a */
    /* JADX INFO: compiled from: KeyboardHeightProvider.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.c$b */
    /* JADX INFO: compiled from: KeyboardHeightProvider.kt */
    private static final class b {
        public final PopupWindow a(Activity activity) {
            throw null;
        }

        public final void a(View view, int i, int i2) {
            throw null;
        }

        public final PopupWindow b(Activity activity) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.c$c */
    /* JADX INFO: compiled from: KeyboardHeightProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JR\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"com/finogeeks/lib/applet/utils/keyboard/KeyboardHeightProvider$cursorMoveListener$1", "Landroid/view/View$OnLayoutChangeListener;", "cursorRect", "Landroid/graphics/Rect;", "rulerRect", "onLayoutChange", "", bt.aC, "Landroid/view/View;", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements View.OnLayoutChangeListener {
        private final Rect a = new Rect();
        private final Rect b = new Rect();
        final /* synthetic */ Activity d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.c$c$a */
        /* JADX INFO: compiled from: KeyboardHeightProvider.kt */
        public static final class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view != null) {
                    KeyboardHeightProvider.this.e.getContentView().removeOnLayoutChangeListener(this);
                    KeyboardHeightProvider.this.e.getContentView().getGlobalVisibleRect(c.this.a);
                    KeyboardHeightProvider.this.f.getContentView().getGlobalVisibleRect(c.this.b);
                    int i9 = c.this.a.bottom - c.this.b.bottom;
                    c cVar = c.this;
                    KeyboardHeightProvider keyboardHeightProvider = KeyboardHeightProvider.this;
                    Resources resources = cVar.d.getResources();
                    Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
                    keyboardHeightProvider.a(i9, resources.getConfiguration().orientation, i9 > 0);
                    b bVar = KeyboardHeightProvider.this.d;
                    if (bVar == null) {
                        return;
                    }
                    bVar.a(view, c.this.b.bottom, c.this.a.bottom);
                    throw null;
                }
            }
        }

        c(Activity activity) {
            this.d = activity;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            if (v != null) {
                if (KeyboardHeightProvider.this.e.isShowing()) {
                    KeyboardHeightProvider.this.e.dismiss();
                }
                if (this.d.isFinishing() || this.d.isDestroyed() || !KeyboardHeightProvider.this.e().isAttachedToWindow()) {
                    return;
                }
                KeyboardHeightProvider.this.e.showAtLocation(KeyboardHeightProvider.this.e(), 8388691, 0, 0);
                KeyboardHeightProvider.this.e.getContentView().addOnLayoutChangeListener(new a());
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardHeightProvider(Activity activity) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        b bVar = this.d;
        if (bVar != null) {
            bVar.b(activity);
            throw null;
        }
        PopupWindow popupWindow = new PopupWindow(activity);
        popupWindow.setContentView(new View(activity));
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setWidth(1);
        popupWindow.setHeight(-1);
        popupWindow.setInputMethodMode(2);
        popupWindow.setTouchable(false);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setFocusable(false);
        this.e = popupWindow;
        b bVar2 = this.d;
        if (bVar2 != null) {
            bVar2.a(activity);
            throw null;
        }
        PopupWindow popupWindow2 = new PopupWindow(activity);
        popupWindow2.setContentView(new View(activity));
        popupWindow2.setBackgroundDrawable(null);
        popupWindow2.setWidth(1);
        popupWindow2.setHeight(-1);
        popupWindow2.setSoftInputMode(16);
        popupWindow2.setInputMethodMode(1);
        popupWindow2.setTouchable(false);
        popupWindow2.setOutsideTouchable(false);
        popupWindow2.setFocusable(false);
        this.f = popupWindow2;
        this.g = new c(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View e() {
        View contentView = this.e.getContentView();
        Intrinsics.checkExpressionValueIsNotNull(contentView, "rulerPopWin.contentView");
        Context context = contentView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "rulerPopWin.contentView.context");
        Window window = ((Activity) com.finogeeks.lib.applet.modules.ext.c.a(context)).getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "rulerPopWin.contentView.…justAs<Activity>().window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "rulerPopWin.contentView.…ivity>().window.decorView");
        return decorView;
    }

    public final void b() {
        this.f.showAtLocation(e(), 8388691, 0, 0);
        this.f.getContentView().addOnLayoutChangeListener(this.g);
    }

    public final void c() {
        d();
    }

    public final void d() {
        if (this.e.isShowing()) {
            this.e.dismiss();
        }
        this.f.dismiss();
        this.f.getContentView().removeOnLayoutChangeListener(this.g);
    }
}
