package com.finogeeks.lib.applet.api;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.model.Event;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SafetyApi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\u0002J'\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0086\u0002J$\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u000eH&J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\u0010\u001a\u00020\u000e*\u0004\u0018\u00010\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/api/SafetyApi;", "Lcom/finogeeks/lib/applet/api/SyncApi;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "invoke", "", "event", "param", "Lorg/json/JSONObject;", "", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "onInvokeAsync", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "onInvokeSync", "toSafe", "ActivityLifecycleCallbacksAdapter", "ActivityResultOperator", "OnActivityResult", "SafeCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class SafetyApi extends SyncApi {
    private final FragmentActivity a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$a */
    /* JADX INFO: compiled from: SafetyApi.kt */
    private static class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b */
    /* JADX INFO: compiled from: SafetyApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u000e\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J!\u0010\u0010\u001a\u00020\u00112\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001b\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u001a\u0010\u001f\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "callback", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getCallback", "()Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callbackRef", "Ljava/lang/ref/WeakReference;", "isRecycled", "", "()Z", "lifecycleObserver", "com/finogeeks/lib/applet/api/SafetyApi$SafeCallback$lifecycleObserver$1", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback$lifecycleObserver$1;", "actionWithDrop", "", com.umeng.ccg.a.z, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getEvent", "Lcom/finogeeks/lib/applet/model/Event;", "onCancel", WiseOpenHianalyticsData.UNION_RESULT, "Lorg/json/JSONObject;", "onFail", "onSuccess", "startActivity", "intent", "Landroid/content/Intent;", "startActivityForResult", "requestCode", "", "onResult", "Lcom/finogeeks/lib/applet/api/SafetyApi$OnActivityResult;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b implements ICallback {
        private WeakReference<ICallback> a;
        private final a b;
        private final FragmentActivity c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$a */
        /* JADX INFO: compiled from: SafetyApi.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/finogeeks/lib/applet/api/SafetyApi$SafeCallback$lifecycleObserver$1", "Lcom/finogeeks/lib/applet/api/SafetyApi$ActivityLifecycleCallbacksAdapter;", "onActivityDestroyed", "", q2.b, "Landroid/app/Activity;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SafetyApi.kt */
            static final class C0015a extends Lambda implements Function1<ICallback, Unit> {
                public static final C0015a b = new C0015a();

                C0015a() {
                    super(1);
                }

                public final void a(ICallback receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    receiver.onCancel();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                    a(iCallback);
                    return Unit.INSTANCE;
                }
            }

            a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkParameterIsNotNull(activity, "activity");
                if (!Intrinsics.areEqual(activity, b.this.c) || b.this.b()) {
                    return;
                }
                b.this.a(C0015a.b);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafetyApi.kt */
        static final class C0016b extends Lambda implements Function1<ICallback, Unit> {
            public static final C0016b b = new C0016b();

            C0016b() {
                super(1);
            }

            public final void a(ICallback receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.onCancel();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                a(iCallback);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$c */
        /* JADX INFO: compiled from: SafetyApi.kt */
        static final class c extends Lambda implements Function1<ICallback, Unit> {
            final /* synthetic */ JSONObject b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(JSONObject jSONObject) {
                super(1);
                this.b = jSONObject;
            }

            public final void a(ICallback receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.onCancel(this.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                a(iCallback);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$d */
        /* JADX INFO: compiled from: SafetyApi.kt */
        static final class d extends Lambda implements Function1<ICallback, Unit> {
            public static final d b = new d();

            d() {
                super(1);
            }

            public final void a(ICallback receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.onFail();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                a(iCallback);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$e */
        /* JADX INFO: compiled from: SafetyApi.kt */
        static final class e extends Lambda implements Function1<ICallback, Unit> {
            final /* synthetic */ JSONObject b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(JSONObject jSONObject) {
                super(1);
                this.b = jSONObject;
            }

            public final void a(ICallback receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.onFail(this.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                a(iCallback);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.e$b$f */
        /* JADX INFO: compiled from: SafetyApi.kt */
        static final class f extends Lambda implements Function1<ICallback, Unit> {
            final /* synthetic */ JSONObject b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(JSONObject jSONObject) {
                super(1);
                this.b = jSONObject;
            }

            public final void a(ICallback receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.onSuccess(this.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ICallback iCallback) {
                a(iCallback);
                return Unit.INSTANCE;
            }
        }

        public b(FragmentActivity activity, ICallback iCallback) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            this.c = activity;
            this.a = new WeakReference<>(iCallback);
            a aVar = new a();
            this.b = aVar;
            activity.getApplication().registerActivityLifecycleCallbacks(aVar);
        }

        public final boolean b() {
            WeakReference<ICallback> weakReference = this.a;
            if (weakReference != null) {
                if ((weakReference != null ? weakReference.get() : null) != null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public Event getEvent() {
            ICallback iCallbackA = a();
            Event event = iCallbackA != null ? iCallbackA.getEvent() : null;
            if (event == null) {
                Intrinsics.throwNpe();
            }
            return event;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel() {
            a(C0016b.b);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail() {
            a(d.b);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onSuccess(JSONObject result) {
            a(new f(result));
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivity(Intent intent) {
            WeakReference<ICallback> weakReference;
            ICallback iCallback;
            if (b() || (weakReference = this.a) == null || (iCallback = weakReference.get()) == null) {
                return;
            }
            iCallback.startActivity(intent);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivityForResult(Intent intent, int requestCode) {
            throw new UnsupportedOperationException("Do not use this method, use startActivityForResult(Intent, Int, OnActivityResult).");
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel(JSONObject result) {
            a(new c(result));
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail(JSONObject result) {
            a(new e(result));
        }

        public final ICallback a() {
            WeakReference<ICallback> weakReference = this.a;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Function1<? super ICallback, Unit> function1) {
            ICallback iCallback;
            if (b()) {
                return;
            }
            WeakReference<ICallback> weakReference = this.a;
            if (weakReference != null && (iCallback = weakReference.get()) != null) {
                function1.invoke(iCallback);
            }
            WeakReference<ICallback> weakReference2 = this.a;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            this.a = null;
            this.c.getApplication().unregisterActivityLifecycleCallbacks(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyApi(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.a = activity;
    }

    private final b a(ICallback iCallback, FragmentActivity fragmentActivity) {
        return new b(fragmentActivity, iCallback);
    }

    public String a(String str, JSONObject jSONObject) {
        return null;
    }

    public abstract void a(String str, JSONObject jSONObject, b bVar);

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public final String invoke(String event, JSONObject param) {
        return a(event, param);
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public final void invoke(String event, JSONObject param, ICallback callback) {
        a(event, param, a(callback, this.a));
    }
}
