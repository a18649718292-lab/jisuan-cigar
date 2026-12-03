package com.finogeeks.lib.applet.g.v8;

import android.content.Context;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Object;
import com.finogeeks.lib.applet.g.v8.binding.V8Binding;
import com.finogeeks.lib.applet.g.webgl.Style;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8Style.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bRD\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001f¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/V8Style;", "Lcom/finogeeks/lib/applet/game/webgl/Style;", "Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "style", "", "changedKey", "", "onStyleChange", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/eclipsesource/v8/V8Object;", "target", "Lcom/finogeeks/lib/applet/game/v8/binding/Key;", "fieldInfo", "", "newValue", "oldValue", "onBindingChanged", "(Lcom/eclipsesource/v8/V8Object;Lcom/finogeeks/lib/applet/game/v8/binding/Key;Ljava/lang/Object;Ljava/lang/Object;)V", "width", "Ljava/lang/String;", "getWidth", "()Ljava/lang/String;", "setWidth", "(Ljava/lang/String;)V", "height", "getHeight", "setHeight", "Lkotlin/jvm/functions/Function2;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class V8Style implements Style, V8Binding {

    @com.finogeeks.lib.applet.g.v8.binding.d.a(binding = true)
    private String b;

    @com.finogeeks.lib.applet.g.v8.binding.d.a(binding = true)
    private String c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.e$a */
    /* JADX INFO: compiled from: V8Style.kt */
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

    public V8Style(Function2<? super V8Style, ? super String, Unit> onStyleChange) {
        Intrinsics.checkParameterIsNotNull(onStyleChange, "onStyleChange");
        this.b = "";
        this.c = "";
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public V8Object a(V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        return V8Binding.b.a(this, v8);
    }

    @Override // com.finogeeks.lib.applet.g.webgl.Style
    public int b(Context context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Style.a.a(this, context, i);
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public String getBindingId() {
        return V8Binding.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.g.v8.binding.V8Binding
    public String[] getCareForFieldKeys() {
        return V8Binding.b.b(this);
    }

    @Override // com.finogeeks.lib.applet.g.webgl.Style
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public String getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.g.webgl.Style
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public String getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.g.webgl.Style
    public int a(Context context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Style.a.b(this, context, i);
    }
}
