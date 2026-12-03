package com.finogeeks.lib.applet.utils.keyboard;

import android.app.Activity;
import android.content.res.Resources;
import com.finogeeks.lib.applet.modules.ext.j;
import com.finogeeks.lib.applet.page.KeyboardHeightObserver;
import com.huawei.hms.network.embedded.q2;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsKeyboardHeightProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nR\u0016\u0010\u0013\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/utils/keyboard/AbsKeyboardHeightProvider;", "Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;", "Landroid/app/Activity;", q2.b, "<init>", "(Landroid/app/Activity;)V", "Lcom/finogeeks/lib/applet/page/KeyboardHeightObserver;", "observer", "", "addObserver", "(Lcom/finogeeks/lib/applet/page/KeyboardHeightObserver;)V", "", "height", "orientation", "", "isOpen", "onKeyboardHeightChanged", "(IIZ)V", "removeObserver", "currentHeight", "I", "getCurrentKeyboardHeight", "()I", "currentKeyboardHeight", "currentOrientation", "Ljava/util/LinkedList;", "observers", "Ljava/util/LinkedList;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsKeyboardHeightProvider implements com.finogeeks.lib.applet.utils.keyboard.b {
    private final LinkedList<KeyboardHeightObserver> a;
    private int b;
    private int c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.a$a */
    /* JADX INFO: compiled from: AbsKeyboardHeightProvider.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.a$b */
    /* JADX INFO: compiled from: AbsKeyboardHeightProvider.kt */
    static final class b extends Lambda implements Function1<KeyboardHeightObserver, Unit> {
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i) {
            super(1);
            this.c = i;
        }

        public final void a(KeyboardHeightObserver it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.a(AbsKeyboardHeightProvider.this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(KeyboardHeightObserver keyboardHeightObserver) {
            a(keyboardHeightObserver);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.a$c */
    /* JADX INFO: compiled from: AbsKeyboardHeightProvider.kt */
    static final class c extends Lambda implements Function1<KeyboardHeightObserver, Unit> {
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, int i2, boolean z) {
            super(1);
            this.b = i;
            this.c = i2;
            this.d = z;
        }

        public final void a(KeyboardHeightObserver it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.a(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(KeyboardHeightObserver keyboardHeightObserver) {
            a(keyboardHeightObserver);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public AbsKeyboardHeightProvider(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.a = new LinkedList<>();
        Resources resources = activity.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "activity.resources");
        this.b = resources.getConfiguration().orientation;
        this.c = -1;
    }

    @Override // com.finogeeks.lib.applet.utils.keyboard.b
    public void b(KeyboardHeightObserver observer) {
        Intrinsics.checkParameterIsNotNull(observer, "observer");
        if (this.a.contains(observer)) {
            return;
        }
        this.a.add(observer);
    }

    @Override // com.finogeeks.lib.applet.utils.keyboard.b
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.utils.keyboard.b
    public void a(KeyboardHeightObserver observer) {
        Intrinsics.checkParameterIsNotNull(observer, "observer");
        if (this.a.contains(observer)) {
            this.a.remove(observer);
        }
    }

    public void a(int i, int i2, boolean z) {
        if (i2 != this.b) {
            j.a(this.a, new b(i2));
            this.b = i2;
        }
        if (this.c != i) {
            j.a(this.a, new c(i, i2, z));
            this.c = i;
        }
    }
}
