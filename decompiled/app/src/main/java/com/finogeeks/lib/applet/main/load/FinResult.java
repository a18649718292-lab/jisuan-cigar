package com.finogeeks.lib.applet.main.load;

import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0018B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ<\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000f\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/lib/applet/main/load/FinResult;", "T", "E", "", "data", f.U, "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function1;", "", "block", "ifFailure", "(Lkotlin/jvm/functions/Function1;)Lcom/finogeeks/lib/applet/main/load/FinResult;", "Lkotlin/ParameterName;", "name", "ifSuccess", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "getError", "", "isFailure", "()Z", "isSuccess", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class FinResult<T, E> {
    private final T a;
    private final E b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.c$a */
    /* JADX INFO: compiled from: FinResult.kt */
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

    public FinResult(T t, E e) {
        this.a = t;
        this.b = e;
    }

    public final T a() {
        return this.a;
    }

    public final E b() {
        return this.b;
    }

    public final boolean c() {
        return this.a != null;
    }
}
