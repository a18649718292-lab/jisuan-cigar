package com.finogeeks.lib.applet.page.n.input;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditorEditText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0004rstuB1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J1\u00101\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0019H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u0010\u0011J\u000f\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u0010\u0011J\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\u0011J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u0010'J\r\u00107\u001a\u00020\n¢\u0006\u0004\b7\u0010'J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u0010'J\u0015\u00109\u001a\u00020\n2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b9\u0010+J\r\u0010:\u001a\u00020\u000f¢\u0006\u0004\b:\u0010\u0011J\r\u0010;\u001a\u00020\u000f¢\u0006\u0004\b;\u0010\u0011J\r\u0010<\u001a\u00020\u000f¢\u0006\u0004\b<\u0010\u0011J\u0017\u0010?\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010\u0011J\u0013\u0010B\u001a\u00020\u000f*\u00020(H\u0002¢\u0006\u0004\bB\u0010CR$\u0010\u000b\u001a\u00020\n2\u0006\u0010D\u001a\u00020\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u000b\u0010E\"\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bO\u0010PR\"\u0010Q\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010E\u001a\u0004\bQ\u0010'\"\u0004\bR\u0010GR$\u0010T\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR*\u0010Z\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010K\"\u0004\b]\u0010!R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010ER\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010q¨\u0006v"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "", "inputId", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "type", "", "isEmbedded", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/PageCore;JLcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;Z)V", "(Landroid/content/Context;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindowByDestroy", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "focused", "", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "visibility", "setVisibility", "(I)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "performLongClick", "()Z", "Landroid/view/MotionEvent;", "event", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "text", "start", "lengthBefore", "lengthAfter", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "drawByEmbedded", "fixCursorDisplayMisalignment", "hideSelectHandleAndCursor", "isActive", "isPreShowState", "isShowState", "onEmbeddedTouchEvent", "onKeyboardComplete", "onKeyboardPreShow", "onKeyboardShow", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Callback;", "callback", "setCallback", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Callback;)V", "showSelectHandleAndCursor", "performTouchEventOnUIThread", "(Landroid/view/MotionEvent;)V", "value", "Z", "setEmbedded", "(Z)V", "touchSlop$delegate", "Lkotlin/Lazy;", "getTouchSlop", "()I", "touchSlop", "<set-?>", "J", "getInputId", "()J", "isCustomKeyboard", "setCustomKeyboard", "", "textEditorInputType", "Ljava/lang/String;", "getTextEditorInputType", "()Ljava/lang/String;", "setTextEditorInputType", "(Ljava/lang/String;)V", "maxLength", "I", "getMaxLength", "setMaxLength", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Callback;", "", "embeddedDownEventX", "Ljava/lang/Float;", "embeddedDownEventY", "isContentScrolled", "Ljava/lang/Boolean;", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "setPageCore", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$State;", "state", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$State;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "getType", "()Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;", "setType", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Type;)V", "Callback", "Companion", "State", "Type", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TextEditorEditText extends EnhancedEditText {
    static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditorEditText.class), "touchSlop", "getTouchSlop()I"))};
    public PageCore d;
    private long e;
    public d f;
    private c g;
    private boolean h;
    private String i;
    private int j;
    private boolean k;
    private a l;
    private boolean m;
    private final Lazy n;
    private Boolean o;
    private Float p;
    private Float q;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$a */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    public interface a {
        void a(Function1<? super Canvas, Unit> function1);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$b */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$c */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    public enum c {
        IDLE,
        PRE_SHOW,
        SHOW,
        COMPLETE
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$d */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    public enum d {
        INPUT,
        TEXTAREA
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$e */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    static final class e extends Lambda implements Function1<Canvas, Unit> {
        e() {
            super(1);
        }

        public final void a(Canvas canvas) {
            if (canvas == null) {
                return;
            }
            canvas.translate(-TextEditorEditText.this.getScrollX(), -TextEditorEditText.this.getScrollY());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            TextEditorEditText.super.draw(canvas);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$f */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditorEditText.this.setScrollY(0);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$g */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    static final class g extends Lambda implements Function1<Boolean, Unit> {
        g() {
            super(1);
        }

        public final void a(boolean z) {
            if (TextEditorEditText.this.o == null) {
                TextEditorEditText.this.o = Boolean.valueOf(z);
            }
            TextEditorEditText.this.m = false;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$h */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    static final class h extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ MotionEvent c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(MotionEvent motionEvent) {
            super(1);
            this.c = motionEvent;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            TextEditorEditText.this.onTouchEvent(this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.j$i */
    /* JADX INFO: compiled from: TextEditorEditText.kt */
    static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context context) {
            super(0);
            this.b = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(this.b);
            Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
            return viewConfiguration.getScaledTouchSlop();
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextEditorEditText(Context context) {
        super(context, null, 2, 0 == true ? 1 : 0);
        this.e = -1L;
        this.g = c.IDLE;
        this.j = -1;
        this.m = true;
        this.n = LazyKt.lazy(new i(context));
    }

    private final int getTouchSlop() {
        Lazy lazy = this.n;
        KProperty kProperty = r[0];
        return ((Number) lazy.getValue()).intValue();
    }

    private final void h() {
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(new e());
        }
    }

    private final void i() {
        if (length() <= 0 && getScrollY() == 0) {
            postDelayed(new f(), 200L);
        }
    }

    private final void j() {
        if (this.k && Build.VERSION.SDK_INT >= 29) {
            Drawable textSelectHandle = getTextSelectHandle();
            if (textSelectHandle != null) {
                textSelectHandle.setAlpha(0);
            }
            Drawable textSelectHandleLeft = getTextSelectHandleLeft();
            if (textSelectHandleLeft != null) {
                textSelectHandleLeft.setAlpha(0);
            }
            Drawable textSelectHandleRight = getTextSelectHandleRight();
            if (textSelectHandleRight != null) {
                textSelectHandleRight.setAlpha(0);
            }
            Drawable textCursorDrawable = getTextCursorDrawable();
            if (textCursorDrawable != null) {
                textCursorDrawable.setAlpha(0);
            }
        }
    }

    private final void k() {
        if (this.k && Build.VERSION.SDK_INT >= 29) {
            Drawable textSelectHandle = getTextSelectHandle();
            if (textSelectHandle != null) {
                textSelectHandle.setAlpha(255);
            }
            Drawable textSelectHandleLeft = getTextSelectHandleLeft();
            if (textSelectHandleLeft != null) {
                textSelectHandleLeft.setAlpha(255);
            }
            Drawable textSelectHandleRight = getTextSelectHandleRight();
            if (textSelectHandleRight != null) {
                textSelectHandleRight.setAlpha(255);
            }
            Drawable textCursorDrawable = getTextCursorDrawable();
            if (textCursorDrawable != null) {
                textCursorDrawable.setAlpha(255);
            }
        }
    }

    private final void setEmbedded(boolean z) {
        if (z) {
            setAlpha(0.0f);
        }
        this.k = z;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public final boolean c() {
        return this.g == c.PRE_SHOW;
    }

    public final boolean d() {
        return this.g == c.SHOW;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (!this.k || hasFocus()) {
            return super.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        FLog.d$default("TextEditorEditText", "draw " + canvas, null, 4, null);
        if (this.k) {
            h();
        } else {
            super.draw(canvas);
        }
    }

    public final void e() {
        this.g = c.COMPLETE;
    }

    public final void f() {
        this.g = c.PRE_SHOW;
    }

    public final void g() {
        this.g = c.SHOW;
    }

    /* JADX INFO: renamed from: getInputId, reason: from getter */
    public final long getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: getMaxLength, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    public final PageCore getPageCore() {
        PageCore pageCore = this.d;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore;
    }

    /* JADX INFO: renamed from: getTextEditorInputType, reason: from getter */
    public final String getI() {
        return this.i;
    }

    public final d getType() {
        d dVar = this.f;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        return dVar;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.EnhancedEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkParameterIsNotNull(outAttrs, "outAttrs");
        d dVar = this.f;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        if (dVar == d.INPUT) {
            return super.onCreateInputConnection(outAttrs);
        }
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        outAttrs.imeOptions &= -1073741825;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.EnhancedEditText, com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        super.onDetachedFromWindowByDestroy();
        setCallback(null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        FLog.d$default("TextEditorEditText", "onFocusChanged " + focused, null, 4, null);
        if (focused) {
            k();
        } else if (this.k) {
            j();
            h();
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        i();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        if (this.m) {
            return super.performLongClick();
        }
        return true;
    }

    public final void setCallback(a aVar) {
        FLog.d$default("TextEditorEditText", "setCallback " + aVar, null, 4, null);
        this.l = aVar;
    }

    public final void setCustomKeyboard(boolean z) {
        this.h = z;
    }

    public final void setMaxLength(int i2) {
        if (i2 > 0) {
            setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i2)});
        }
        this.j = i2;
    }

    public final void setPageCore(PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(pageCore, "<set-?>");
        this.d = pageCore;
    }

    public final void setTextEditorInputType(String str) {
        this.i = str;
    }

    public final void setType(d dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f = dVar;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        if (this.k) {
            super.setVisibility(0);
        } else {
            super.setVisibility(visibility);
        }
    }

    private final void b(MotionEvent motionEvent) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        com.finogeeks.lib.applet.modules.ext.d.a(context, new h(motionEvent));
    }

    public final boolean a() {
        return this.e != -1;
    }

    public final boolean a(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        int action = event.getAction();
        FLog.d$default("TextEditorEditText", "onEmbeddedTouchEvent " + action, null, 4, null);
        if (hasFocus()) {
            b(event);
            return true;
        }
        if (action == 0) {
            this.p = Float.valueOf(event.getX());
            this.q = Float.valueOf(event.getY());
            this.o = null;
            this.m = true;
            b(event);
        } else {
            if (action == 1) {
                Boolean bool = this.o;
                if (bool != null) {
                    return Intrinsics.areEqual((Object) bool, (Object) true);
                }
                b(event);
                return true;
            }
            if (action == 2) {
                if (this.p != null && this.q != null) {
                    g gVar = new g();
                    float x = event.getX();
                    Float f2 = this.p;
                    if (f2 == null) {
                        Intrinsics.throwNpe();
                    }
                    float fFloatValue = x - f2.floatValue();
                    float y = event.getY();
                    Float f3 = this.q;
                    if (f3 == null) {
                        Intrinsics.throwNpe();
                    }
                    float fFloatValue2 = y - f3.floatValue();
                    if (Math.abs(fFloatValue) > Math.abs(fFloatValue2)) {
                        if (fFloatValue > getTouchSlop()) {
                            gVar.invoke(Boolean.valueOf(canScrollHorizontally(-1)));
                        } else if (fFloatValue < (-getTouchSlop())) {
                            gVar.invoke(Boolean.valueOf(canScrollHorizontally(1)));
                        }
                    } else if (fFloatValue2 > getTouchSlop()) {
                        gVar.invoke(Boolean.valueOf(canScrollVertically(-1)));
                    } else if (fFloatValue2 < (-getTouchSlop())) {
                        gVar.invoke(Boolean.valueOf(canScrollVertically(1)));
                    }
                }
                if (!Intrinsics.areEqual((Object) this.o, (Object) true)) {
                    return false;
                }
                b(event);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextEditorEditText(Context context, PageCore pageCore, long j, d type, boolean z) {
        this(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.d = pageCore;
        this.e = j;
        this.f = type;
        setEmbedded(z);
    }
}
