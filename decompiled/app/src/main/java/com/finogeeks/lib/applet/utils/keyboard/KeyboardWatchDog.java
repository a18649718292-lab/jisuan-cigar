package com.finogeeks.lib.applet.utils.keyboard;

import com.finogeeks.lib.applet.page.KeyboardHeightObserver;
import com.finogeeks.lib.applet.utils.f1;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardWatchDog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/utils/keyboard/KeyboardWatchDog;", "Lcom/finogeeks/lib/applet/page/KeyboardHeightObserver;", "<init>", "()V", "", "height", "", "onKeyboardClosed", "(I)V", "orientation", "", "isOpen", "onKeyboardHeightChanged", "(IIZ)V", "onKeyboardOpen", "unwatch", "Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;", f.M, "watch", "(Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;)V", "currentHeight", "I", "isWatching", "Z", "Ljava/lang/Runnable;", "notifyTask", "Ljava/lang/Runnable;", "Lcom/finogeeks/lib/applet/utils/keyboard/IKeyboardHeightProvider;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class KeyboardWatchDog implements KeyboardHeightObserver {
    private com.finogeeks.lib.applet.utils.keyboard.b a;
    private boolean b;
    private int c;
    private final Runnable d = new b();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.d$a */
    /* JADX INFO: compiled from: KeyboardWatchDog.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.o1.d$b */
    /* JADX INFO: compiled from: KeyboardWatchDog.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (KeyboardWatchDog.this.c > 0) {
                KeyboardWatchDog keyboardWatchDog = KeyboardWatchDog.this;
                keyboardWatchDog.b(keyboardWatchDog.c);
            } else if (KeyboardWatchDog.this.c == 0) {
                KeyboardWatchDog keyboardWatchDog2 = KeyboardWatchDog.this;
                keyboardWatchDog2.a(keyboardWatchDog2.c);
            }
            KeyboardWatchDog.this.b = false;
        }
    }

    static {
        new a(null);
    }

    public void a(int i) {
        throw null;
    }

    public void b(int i) {
        throw null;
    }

    public final void g() {
        com.finogeeks.lib.applet.utils.keyboard.b bVar = this.a;
        if (bVar != null) {
            bVar.a(this);
        }
        this.a = null;
    }

    @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
    public void a(int i, int i2) {
        KeyboardHeightObserver.a.a(this, i, i2);
    }

    @Override // com.finogeeks.lib.applet.page.KeyboardHeightObserver
    public void a(int i, int i2, boolean z) {
        if (this.c == i) {
            return;
        }
        if (this.b) {
            f1.a().removeCallbacks(this.d);
        }
        f1.a().postDelayed(this.d, 50L);
        this.b = true;
        this.c = i;
    }

    public final void a(com.finogeeks.lib.applet.utils.keyboard.b provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        this.a = provider;
        provider.b(this);
    }
}
