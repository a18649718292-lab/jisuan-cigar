package com.finogeeks.lib.applet.page.n.input;

import android.app.Activity;
import android.util.LongSparseArray;
import android.view.View;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.model.ShowInputParams;
import com.finogeeks.lib.applet.model.ShowTextAreaParams;
import com.finogeeks.lib.applet.model.UpdateInputParams;
import com.finogeeks.lib.applet.model.UpdateTextAreaParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.z;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditorManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001jB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ#\u0010\u0013\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\fJ\u001b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\"\u0010!J'\u0010'\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\fJ\u001b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u0004\u0018\u0001012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b2\u00103J#\u00104\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b4\u0010\u0019J#\u00105\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b5\u0010\u0019J<\u0010<\u001a\u00020\n2\u0019\u00109\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0004\u0012\u00020\n06¢\u0006\u0002\b82\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J#\u0010>\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b>\u0010\u0019J#\u0010?\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b?\u0010\u0019J+\u0010@\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b@\u0010AJ#\u0010@\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b@\u0010\u0019J\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u000207H\u0016¢\u0006\u0004\bC\u0010DJ+\u0010E\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bE\u0010AJ#\u0010E\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bE\u0010\u0019J#\u0010F\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bF\u0010\u0019J#\u0010G\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bG\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\"\u0010I\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010O\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR!\u0010a\u001a\b\u0012\u0004\u0012\u00020\\0[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010bR!\u0010f\u001a\b\u0012\u0004\u0012\u00020c0[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010`R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010g\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextEditorManager;", "Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "Landroid/app/Activity;", q2.b, "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "textEditorsLayout", "<init>", "(Landroid/app/Activity;Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;)V", "", "onResume", "()V", "onPause", "onDestroy", "", "translationY", "", "scrollYBy", "adjustPosition", "(Ljava/lang/Float;Ljava/lang/Integer;)V", "", WiseOpenHianalyticsData.UNION_API_NAME, "callbackId", "callbackFailure", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Pair;", "getSelectedTextRange", "()Lkotlin/Pair;", "hideKeyboard", "params", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "insertInputEmbeddedWidget", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "insertTextAreaEmbeddedWidget", "height", "orientation", "", "isOpen", "onKeyboardHeightChanged", "(IIZ)V", "oldOrientation", "newOrientation", "onOrientationChanged", "(II)V", "onTextAreaConfirmBarClicked", "Lcom/finogeeks/lib/applet/model/ShowInputParams;", "parseShowInputParams", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/ShowInputParams;", "Lcom/finogeeks/lib/applet/model/ShowTextAreaParams;", "parseShowTextAreaParams", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/ShowTextAreaParams;", "removeNativeInput", "removeNativeTextArea", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "Lkotlin/ExtensionFunctionType;", com.umeng.ccg.a.z, "Lkotlin/Function0;", "fallback", "runTextEditorAction", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "showKeyboard", "textareaShowKeyboard", "textareaUpdateInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "textEditor", "updateCurrentTextEditor", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditor;)V", "updateInput", "updateNativeInput", "updateNativeTextArea", "Landroid/app/Activity;", "adjustByScrollYBy", "I", "getAdjustByScrollYBy", "()I", "setAdjustByScrollYBy", "(I)V", "adjustByTranslationY", "F", "getAdjustByTranslationY", "()F", "setAdjustByTranslationY", "(F)V", "", "getCurrentInputId", "()J", "currentInputId", "currentTextEditor", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "Landroid/util/LongSparseArray;", "Lcom/finogeeks/lib/applet/page/components/input/Input;", "inputs$delegate", "Lkotlin/Lazy;", "getInputs", "()Landroid/util/LongSparseArray;", "inputs", "Lcom/finogeeks/lib/applet/page/PageCore;", "Lcom/finogeeks/lib/applet/page/components/input/TextArea;", "textAreas$delegate", "getTextAreas", "textAreas", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "getTextEditorsLayout", "()Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TextEditorManager implements com.finogeeks.lib.applet.page.n.input.c {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditorManager.class), "inputs", "getInputs()Landroid/util/LongSparseArray;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextEditorManager.class), "textAreas", "getTextAreas()Landroid/util/LongSparseArray;"))};
    private float a;
    private int b;
    private TextEditor c;
    private final Lazy d;
    private final Lazy e;
    private final Activity f;
    private final PageCore g;
    private final TextEditorsLayout h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$a */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$b */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class b extends Lambda implements Function0<LongSparseArray<Input>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LongSparseArray<Input> invoke() {
            return new LongSparseArray<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$c */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class c extends Lambda implements Function1<TextEditor, Unit> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i) {
            super(1);
            this.b = i;
        }

        public final void a(TextEditor textEditor) {
            if (textEditor != null) {
                textEditor.a(this.b);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextEditor textEditor) {
            a(textEditor);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$d */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i) {
            super(0);
            this.c = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.c == 0) {
                FLog.d$default("TextEditorManager", "onKeyboardHeightChanged adjustByTranslationY:" + TextEditorManager.this.getA() + " adjustByScrollYBy:" + TextEditorManager.this.getB(), null, 4, null);
                TextEditorManager textEditorManager = TextEditorManager.this;
                textEditorManager.a(textEditorManager.getA() == 0.0f ? null : Float.valueOf(0.0f), TextEditorManager.this.getB() != 0 ? Integer.valueOf(-TextEditorManager.this.getB()) : null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$e */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class e extends Lambda implements Function1<TextEditor, Unit> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i) {
            super(1);
            this.b = i;
        }

        public final void a(TextEditor textEditor) {
            if (textEditor != null) {
                textEditor.b(this.b);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextEditor textEditor) {
            a(textEditor);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$f */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class f implements Runnable {
        final /* synthetic */ Input c;

        f(Input input) {
            this.c = input;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditorManager.this.getH().removeView(this.c.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$g */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class g implements Runnable {
        final /* synthetic */ TextArea c;

        g(TextArea textArea) {
            this.c = textArea;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditorManager.this.getH().removeView(this.c.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.k$h */
    /* JADX INFO: compiled from: TextEditorManager.kt */
    static final class h extends Lambda implements Function0<LongSparseArray<TextArea>> {
        public static final h b = new h();

        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LongSparseArray<TextArea> invoke() {
            return new LongSparseArray<>();
        }
    }

    static {
        new a(null);
    }

    public TextEditorManager(Activity activity, PageCore pageCore, TextEditorsLayout textEditorsLayout) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(textEditorsLayout, "textEditorsLayout");
        this.f = activity;
        this.g = pageCore;
        this.h = textEditorsLayout;
        this.d = LazyKt.lazy(b.b);
        this.e = LazyKt.lazy(h.b);
    }

    private final ShowTextAreaParams d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return (ShowTextAreaParams) CommonKt.getGSon().fromJson(str, ShowTextAreaParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private final LongSparseArray<Input> h() {
        Lazy lazy = this.d;
        KProperty kProperty = i[0];
        return (LongSparseArray) lazy.getValue();
    }

    private final LongSparseArray<TextArea> i() {
        Lazy lazy = this.e;
        KProperty kProperty = i[1];
        return (LongSparseArray) lazy.getValue();
    }

    private final void i(String str, String str2) {
        if (StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        this.g.b(str2, CallbackHandlerKt.apiFailString(str));
    }

    public void a(float f2) {
        this.a = f2;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public long b() {
        TextEditorEditText textEditorEditTextC;
        TextEditor textEditor = this.c;
        if (textEditor == null || (textEditorEditTextC = textEditor.c()) == null) {
            return -1L;
        }
        return textEditorEditTextC.getE();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    /* JADX INFO: renamed from: e, reason: from getter */
    public TextEditorsLayout getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void f(String str, String str2) {
        b("updateInput", str, str2);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public float getA() {
        return this.a;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void h(String str, String str2) {
        a("textarea_updateInput", str, str2);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void onDestroy() {
        a();
        this.g.getKeyboardHeightProvider().a(this);
        h().clear();
        i().clear();
        this.c = null;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void onPause() {
        this.g.getKeyboardHeightProvider().a(this);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void onResume() {
        this.g.getKeyboardHeightProvider().b(this);
    }

    private final ShowInputParams c(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            return (ShowInputParams) CommonKt.getGSon().fromJson(str, ShowInputParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void a(int i2) {
        this.b = i2;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void b(String str, String str2) {
        ShowInputParams showInputParamsC = c(str);
        Long inputId = showInputParamsC != null ? showInputParamsC.getInputId() : null;
        if (inputId == null) {
            i("showKeyboard", str2);
            return;
        }
        Input input = h().get(inputId.longValue());
        if (input == null) {
            input = new Input(this.g, getH(), TextEditorEditText.d.INPUT, inputId.longValue(), false);
            h().put(inputId.longValue(), input);
        }
        input.d(showInputParamsC);
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", inputId.longValue());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.g.b(str2, jSONObject.toString());
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void e(String str, String str2) {
        ShowTextAreaParams showTextAreaParamsD = d(str);
        Long inputId = showTextAreaParamsD != null ? showTextAreaParamsD.getInputId() : null;
        if (inputId == null) {
            i("textarea_showKeyboard", str2);
            return;
        }
        TextArea textArea = i().get(inputId.longValue());
        if (textArea == null) {
            textArea = new TextArea(this.g, getH(), TextEditorEditText.d.TEXTAREA, inputId.longValue(), false);
            i().put(inputId.longValue(), textArea);
        }
        textArea.d(showTextAreaParamsD);
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inputId", inputId.longValue());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.g.b(str2, jSONObject.toString());
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void f() {
        TextEditor textEditor = this.c;
        if (!(textEditor instanceof TextArea)) {
            textEditor = null;
        }
        TextArea textArea = (TextArea) textEditor;
        if (textArea != null) {
            textArea.p();
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void g(String str, String str2) {
        Long lValueOf;
        if (str == null || StringsKt.isBlank(str)) {
            i("removeNativeTextArea", str2);
            return;
        }
        try {
            lValueOf = Long.valueOf(new JSONObject(str).optLong("inputId"));
        } catch (Exception e2) {
            e2.printStackTrace();
            i("removeNativeTextArea", str2);
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            TextArea textArea = i().get(jLongValue);
            if (textArea == null) {
                i("removeNativeTextArea", str2);
                return;
            }
            this.f.runOnUiThread(new g(textArea));
            i().remove(jLongValue);
            if (Intrinsics.areEqual(this.c, textArea)) {
                this.c = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(TextEditorManager textEditorManager, Function1 function1, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        textEditorManager.a((Function1<? super TextEditor, Unit>) function1, (Function0<Unit>) function0);
    }

    private final void a(Function1<? super TextEditor, Unit> function1, Function0<Unit> function0) {
        TextEditorEditText textEditorEditTextC;
        TextEditor textEditor = this.c;
        if (textEditor != null && (textEditorEditTextC = textEditor.c()) != null && textEditorEditTextC.a()) {
            function1.invoke(this.c);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void a(Float f2, Integer num) {
        View innerView = this.g.getPageWebView().getInnerView();
        if (f2 != null) {
            getH().setTranslationY(f2.floatValue());
            innerView.setTranslationY(f2.floatValue());
            a(f2.floatValue());
        }
        if (num != null) {
            getH().scrollBy(0, num.intValue());
            innerView.scrollBy(0, num.intValue());
            a(getB() + num.intValue());
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void d(String str, String str2) {
        a("updateNativeTextArea", str, str2);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void c(String str, String str2) {
        Long lValueOf;
        if (str == null || StringsKt.isBlank(str)) {
            i("removeNativeInput", str2);
            return;
        }
        try {
            lValueOf = Long.valueOf(new JSONObject(str).optLong("inputId"));
        } catch (Exception e2) {
            e2.printStackTrace();
            i("removeNativeInput", str2);
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            Input input = h().get(jLongValue);
            if (input == null) {
                i("removeNativeInput", str2);
                return;
            }
            this.f.runOnUiThread(new f(input));
            h().remove(jLongValue);
            if (Intrinsics.areEqual(this.c, input)) {
                this.c = null;
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public Pair<Integer, Integer> d() {
        TextEditorEditText textEditorEditTextC;
        TextEditor textEditor = this.c;
        if (textEditor == null || (textEditorEditTextC = textEditor.c()) == null || !textEditorEditTextC.hasFocus()) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(textEditorEditTextC.getSelectionStart()), Integer.valueOf(textEditorEditTextC.getSelectionEnd()));
    }

    @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
    public void a(int i2, int i3) {
        FLog.d$default("TextEditorManager", "onOrientationChanged " + i2 + ", " + i3, null, 4, null);
        a(this, new e(i3), null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
    public void a(int i2, int i3, boolean z) {
        FLog.d$default("TextEditorManager", "onKeyboardHeightChanged " + i2 + ", " + i3 + ", " + z, null, 4, null);
        a(new c(i2), new d(i2));
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void a(TextEditor textEditor) {
        Intrinsics.checkParameterIsNotNull(textEditor, "textEditor");
        this.c = textEditor;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public TextEditorEditText a(String str) {
        Long inputId;
        ShowInputParams showInputParamsC = c(str);
        if (showInputParamsC == null || (inputId = showInputParamsC.getInputId()) == null) {
            return null;
        }
        long jLongValue = inputId.longValue();
        Input input = h().get(jLongValue);
        if (input == null) {
            input = new Input(this.g, getH(), TextEditorEditText.d.INPUT, jLongValue, true);
            h().put(jLongValue, input);
            input.a(showInputParamsC);
        }
        return input.c();
    }

    private final void b(String str, String str2, String str3) {
        UpdateInputParams updateInputParams;
        if (str2 == null || StringsKt.isBlank(str2)) {
            i(str, str3);
            return;
        }
        try {
            updateInputParams = (UpdateInputParams) CommonKt.getGSon().fromJson(str2, UpdateInputParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            i(str, str3);
            updateInputParams = null;
        }
        if (updateInputParams != null) {
            Input input = h().get(updateInputParams.getInputId());
            if (input == null) {
                i(str, str3);
            } else {
                input.b(str2, str3);
            }
        }
    }

    private final void a(String str, String str2, String str3) {
        UpdateTextAreaParams updateTextAreaParams;
        if (str2 == null || StringsKt.isBlank(str2)) {
            i(str, str3);
            return;
        }
        try {
            updateTextAreaParams = (UpdateTextAreaParams) CommonKt.getGSon().fromJson(str2, UpdateTextAreaParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            i(str, str3);
            updateTextAreaParams = null;
        }
        if (updateTextAreaParams != null) {
            TextArea textArea = i().get(updateTextAreaParams.getInputId());
            if (textArea == null) {
                i(str, str3);
            } else {
                textArea.b(str2, str3);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public TextEditorEditText b(String str) {
        Long inputId;
        ShowTextAreaParams showTextAreaParamsD = d(str);
        if (showTextAreaParamsD == null || (inputId = showTextAreaParamsD.getInputId()) == null) {
            return null;
        }
        long jLongValue = inputId.longValue();
        TextArea textArea = i().get(jLongValue);
        if (textArea == null) {
            textArea = new TextArea(this.g, getH(), TextEditorEditText.d.TEXTAREA, jLongValue, true);
            i().put(jLongValue, textArea);
            textArea.a(showTextAreaParamsD);
        }
        return textArea.c();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void a(String str, String str2) {
        b("updateNativeInput", str, str2);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.c
    public void a() {
        TextEditorEditText textEditorEditTextC;
        TextEditor textEditor = this.c;
        if (textEditor == null || (textEditorEditTextC = textEditor.c()) == null || textEditorEditTextC.c()) {
            return;
        }
        if (textEditorEditTextC.getH()) {
            this.g.getE0().y().a();
        } else {
            z.a(this.f, null, 2, null);
        }
    }
}
