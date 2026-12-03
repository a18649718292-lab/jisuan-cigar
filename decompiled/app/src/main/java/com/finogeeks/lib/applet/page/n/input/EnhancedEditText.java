package com.finogeeks.lib.applet.page.n.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import com.finogeeks.lib.applet.modules.ext.j;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.umeng.analytics.pro.f;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: EnhancedEditText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0016B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nJ\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText;", "Landroid/widget/EditText;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "callbacks", "", "Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText$EnhancedInputConnection$Callback;", "inputConnection", "Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText$EnhancedInputConnection;", "addCallback", "", "callback", "clearCallbacks", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onDetachedFromWindowByDestroy", "EnhancedInputConnection", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class EnhancedEditText extends EditText implements ViewAttachLifecycleListener {
    private a b;
    private Set<a.InterfaceC0106a> c;

    public /* synthetic */ EnhancedEditText(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void a(a.InterfaceC0106a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a aVar = this.b;
        if (aVar != null) {
            if (aVar != null) {
                aVar.a(callback);
            }
        } else {
            if (this.c == null) {
                this.c = new LinkedHashSet();
            }
            Set<a.InterfaceC0106a> set = this.c;
            if (set != null) {
                set.add(callback);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkParameterIsNotNull(outAttrs, "outAttrs");
        a aVar = new a(super.onCreateInputConnection(outAttrs), true);
        this.b = aVar;
        Set<a.InterfaceC0106a> set = this.c;
        if (set != null && (true ^ set.isEmpty())) {
            aVar.a(set);
        }
        return aVar;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        a();
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhancedEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        ViewAttachLifecycleListener.a.a(ViewAttachLifecycleListener.a, this, null, 1, null);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.a$a */
    /* JADX INFO: compiled from: EnhancedEditText.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0014\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u000bJ\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u001e\u0010\u001b\u001a\u00020\u000b2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText$EnhancedInputConnection;", "Landroid/view/inputmethod/InputConnectionWrapper;", "target", "Landroid/view/inputmethod/InputConnection;", "mutable", "", "(Landroid/view/inputmethod/InputConnection;Z)V", "callbacks", "", "Lcom/finogeeks/lib/applet/page/components/input/EnhancedEditText$EnhancedInputConnection$Callback;", "addCallback", "", "callback", "addCallbacks", "", "checkSurroundingText", "beforeLength", "", "afterLength", "(II)Ljava/lang/Boolean;", "clearCallbacks", "commitText", "text", "", "newCursorPosition", "deleteSurroundingText", "deleteSurroundingTextInCodePoints", "onCallback", "event", "Lkotlin/Function1;", "", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a extends InputConnectionWrapper {
        private Set<InterfaceC0106a> a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnhancedEditText.kt */
        public interface InterfaceC0106a {
            void a(CharSequence charSequence, int i);
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.a$a$b */
        /* JADX INFO: compiled from: EnhancedEditText.kt */
        static final class b extends Lambda implements Function1<InterfaceC0106a, Unit> {
            final /* synthetic */ CharSequence b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(CharSequence charSequence, int i) {
                super(1);
                this.b = charSequence;
                this.c = i;
            }

            public final void a(InterfaceC0106a callback) {
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                callback.a(this.b, this.c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0106a interfaceC0106a) {
                a(interfaceC0106a);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.a$a$c */
        /* JADX INFO: compiled from: EnhancedEditText.kt */
        static final class c extends Lambda implements Function1<InterfaceC0106a, Unit> {
            final /* synthetic */ Function1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Function1 function1) {
                super(1);
                this.b = function1;
            }

            public final void a(InterfaceC0106a callback) {
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                this.b.invoke(callback);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0106a interfaceC0106a) {
                a(interfaceC0106a);
                return Unit.INSTANCE;
            }
        }

        public a(InputConnection inputConnection, boolean z) {
            super(inputConnection, z);
        }

        public final void a(Set<? extends InterfaceC0106a> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            if (this.a == null) {
                this.a = new LinkedHashSet();
            }
            Set<InterfaceC0106a> set = this.a;
            if (set != null) {
                set.addAll(callback);
            }
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitText(CharSequence text, int newCursorPosition) {
            a(new b(text, newCursorPosition));
            return super.commitText(text, newCursorPosition);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int beforeLength, int afterLength) {
            Boolean boolA = a(beforeLength, afterLength);
            return boolA != null ? boolA.booleanValue() : super.deleteSurroundingText(beforeLength, afterLength);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength) {
            Boolean boolA = a(beforeLength, afterLength);
            return boolA != null ? boolA.booleanValue() : super.deleteSurroundingTextInCodePoints(beforeLength, afterLength);
        }

        public final void a(InterfaceC0106a callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            if (this.a == null) {
                this.a = new LinkedHashSet();
            }
            Set<InterfaceC0106a> set = this.a;
            if (set != null) {
                set.add(callback);
            }
        }

        public final void a() {
            Set<InterfaceC0106a> set = this.a;
            if (set != null) {
                set.clear();
            }
            this.a = null;
        }

        private final void a(Function1<? super InterfaceC0106a, ? extends Object> function1) {
            Set<InterfaceC0106a> set = this.a;
            if (set != null) {
                j.a(set, new c(function1));
            }
        }

        private final Boolean a(int i, int i2) {
            if (i == 1 && i2 == 0) {
                return Boolean.valueOf(sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67)));
            }
            return null;
        }
    }

    private final void a() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
        Set<a.InterfaceC0106a> set = this.c;
        if (set != null) {
            set.clear();
        }
        this.c = null;
    }
}
