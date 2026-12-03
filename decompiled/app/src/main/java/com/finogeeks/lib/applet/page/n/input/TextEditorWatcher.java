package com.finogeeks.lib.applet.page.n.input;

import android.text.Editable;
import android.text.TextWatcher;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditorWatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextEditorWatcher;", "Landroid/text/TextWatcher;", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "textEditor", "<init>", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditor;)V", "", bt.az, "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "unwatch", "()V", "watch", "Lcom/finogeeks/lib/applet/page/components/input/TextEditor;", "", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TextEditorWatcher implements TextWatcher {
    private boolean b;
    private final TextEditor c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.l$a */
    /* JADX INFO: compiled from: TextEditorWatcher.kt */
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

    public TextEditorWatcher(TextEditor textEditor) {
        Intrinsics.checkParameterIsNotNull(textEditor, "textEditor");
        this.c = textEditor;
    }

    public final void a() {
        this.b = false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Intrinsics.checkParameterIsNotNull(s, "s");
        FLog.d$default("TextEditorWatcher", "afterTextChanged " + ((Object) s), null, 4, null);
        if (this.b) {
            this.c.a(s.toString(), false);
            this.c.n();
        }
    }

    public final void b() {
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        Intrinsics.checkParameterIsNotNull(s, "s");
        FLog.d$default("TextEditorWatcher", "beforeTextChanged " + s + ", " + start + ", " + count + ", " + after, null, 4, null);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        Intrinsics.checkParameterIsNotNull(s, "s");
        FLog.d$default("TextEditorWatcher", "onTextChanged " + s + ", " + start + ", " + before + ", " + count, null, 4, null);
        if (this.c.getO()) {
            this.c.n();
        }
    }
}
