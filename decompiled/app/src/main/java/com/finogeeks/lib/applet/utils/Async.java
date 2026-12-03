package com.finogeeks.lib.applet.utils;

import android.os.AsyncTask;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserver;
import com.finogeeks.lib.applet.main.host.Host;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Async.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u001e\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0003B6\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012'\u0010\u0006\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\u000bJ\b\u0010 \u001a\u00020\u0013H\u0002J#\u0010!\u001a\u0004\u0018\u00018\u00012\u0012\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000#\"\u00028\u0000H\u0014¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020'J \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010(\u001a\u00020\u0013H\u0015J \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J5\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00130\u0016J\u0017\u0010)\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00018\u0001H\u0015¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0013H\u0015J&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0016J%\u0010,\u001a\u00020\u00132\u0016\u0010-\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040#\"\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0002\u0010.J \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J5\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00130\u0016J\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000R2\u0010\u0006\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0005\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/utils/Async;", "I", "O", "Landroid/os/AsyncTask;", "", "input", "block", "Lkotlin/Function2;", "Lcom/finogeeks/lib/applet/utils/ProgressUpdater;", "Lkotlin/ParameterName;", "name", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getBlock", "()Lkotlin/jvm/functions/Function2;", "Ljava/lang/Object;", "isExecuting", "", "onCancel", "Lkotlin/Function0;", "", "onComplete", "onError", "Lkotlin/Function1;", "", "e", "onProgress", "onStart", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "progressUpdater", "com/finogeeks/lib/applet/utils/Async$progressUpdater$1", "Lcom/finogeeks/lib/applet/utils/Async$progressUpdater$1;", "clear", "doInBackground", "params", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "liveWith", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "onCancelled", "onPostExecute", "(Ljava/lang/Object;)V", "onPreExecute", "onProgressUpdate", com.huawei.hms.network.embedded.q0.j, "([Ljava/lang/Integer;)V", "start", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Async<I, O> extends AsyncTask<I, Integer, O> {
    private Function0<Unit> a;
    private Function1<? super Integer, Unit> b;
    private Function1<? super O, Unit> c;
    private Function1<? super Throwable, Unit> d;
    private Function0<Unit> e;
    private Function0<Unit> f;
    private boolean g;
    private final d h;
    private final I i;
    private final Function2<u0, I, O> j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.g$a */
    /* JADX INFO: compiled from: Async.kt */
    static final class a implements Runnable {
        final /* synthetic */ Throwable c;

        a(Throwable th) {
            this.c = th;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 function1 = Async.this.d;
            if (function1 != null) {
            }
            Function0 function0 = Async.this.f;
            if (function0 != null) {
            }
            Async.this.g = false;
            Async.this.b();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.g$b */
    /* JADX INFO: compiled from: Async.kt */
    public static final class b implements LifecycleObserver {
        b() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onCreate() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            if (Async.this.g) {
                Async.this.cancel(true);
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStart() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStop() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.g$c */
    /* JADX INFO: compiled from: Async.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0 function0 = Async.this.a;
            if (function0 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.g$d */
    /* JADX INFO: compiled from: Async.kt */
    public static final class d implements u0 {
        d() {
        }

        @Override // com.finogeeks.lib.applet.utils.u0
        public void a(int i) {
            Async.this.publishProgress(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Async(I i, Function2<? super u0, ? super I, ? extends O> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.i = i;
        this.j = block;
        this.h = new d();
    }

    @Override // android.os.AsyncTask
    protected O doInBackground(I... params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        try {
            return this.j.invoke(this.h, params[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            f1.a().post(new a(th));
            return null;
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.g = false;
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
        Function0<Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke();
        }
        b();
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(O result) {
        this.g = false;
        if (result != null) {
            Function1<? super O, Unit> function1 = this.c;
            if (function1 != null) {
                function1.invoke(result);
            }
            Function0<Unit> function0 = this.f;
            if (function0 != null) {
                function0.invoke();
            }
            b();
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        this.g = true;
        f1.a().post(new c());
    }

    public final Async<I, O> b(Function1<? super O, Unit> onSuccess) {
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        this.c = onSuccess;
        return this;
    }

    public final Async<I, O> c(Function0<Unit> onStart) {
        Intrinsics.checkParameterIsNotNull(onStart, "onStart");
        this.a = onStart;
        return this;
    }

    public final Async<I, O> b(Function0<Unit> onComplete) {
        Intrinsics.checkParameterIsNotNull(onComplete, "onComplete");
        this.f = onComplete;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... values) {
        Intrinsics.checkParameterIsNotNull(values, "values");
        Integer num = values[0];
        if (num != null) {
            int iIntValue = num.intValue();
            Function1<? super Integer, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iIntValue));
            }
        }
    }

    public final Async<I, O> a(Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        this.d = onError;
        return this;
    }

    public final Async<I, O> a(Function0<Unit> onCancel) {
        Intrinsics.checkParameterIsNotNull(onCancel, "onCancel");
        this.e = onCancel;
        return this;
    }

    public final Async<I, O> a() {
        execute(this.i);
        return this;
    }

    public final Async<I, O> a(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        host.getLifecycleRegistry().addObserver(new b());
        return this;
    }
}
