package com.finogeeks.lib.applet.g.v8.binding;

import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Object;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: V8Binding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\u0001\u001dJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;", "", "", "getBindingId", "()Ljava/lang/String;", "", "getCareForFieldKeys", "()[Ljava/lang/String;", "Lcom/eclipsesource/v8/V8;", "v8", "Lcom/eclipsesource/v8/V8Object;", "getMyBinding", "(Lcom/eclipsesource/v8/V8;)Lcom/eclipsesource/v8/V8Object;", "target", "Lcom/finogeeks/lib/applet/game/v8/binding/Key;", "fieldInfo", "newValue", "oldValue", "", "onBindingChanged", "(Lcom/eclipsesource/v8/V8Object;Lcom/finogeeks/lib/applet/game/v8/binding/Key;Ljava/lang/Object;Ljava/lang/Object;)V", "value", "onBindingCreated", "(Lcom/eclipsesource/v8/V8Object;Lcom/finogeeks/lib/applet/game/v8/binding/Key;Lcom/eclipsesource/v8/V8Object;)Lcom/finogeeks/lib/applet/game/v8/binding/V8Binding;", "onBindingDestroyed", "(Lcom/eclipsesource/v8/V8Object;Lcom/finogeeks/lib/applet/game/v8/binding/Key;)V", "key", "onCareForFieldChanged", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface V8Binding {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.a$a */
    /* JADX INFO: compiled from: V8Binding.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.g.f.h.a$b */
    /* JADX INFO: compiled from: V8Binding.kt */
    public static final class b {
        public static String a(V8Binding v8Binding) {
            return String.valueOf(v8Binding.hashCode());
        }

        public static String[] b(V8Binding v8Binding) {
            return new String[0];
        }

        public static V8Object a(V8Binding v8Binding, V8 v8) {
            Intrinsics.checkParameterIsNotNull(v8, "v8");
            V8Manager v8ManagerA = V8Manager.f.a(v8);
            return !v8ManagerA.b(v8Binding.getBindingId()) ? v8ManagerA.a(v8Binding) : v8ManagerA.a(v8Binding.getBindingId());
        }
    }

    static {
        a aVar = a.a;
    }

    V8Object a(V8 v8);

    String getBindingId();

    String[] getCareForFieldKeys();
}
