package com.finogeeks.lib.applet.api.load;

import android.content.Context;
import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.game.IGameContainer;
import com.finogeeks.lib.applet.main.game.WebViewContainer;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LoadModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\r\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u000eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0018J/\u0010&\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'JC\u0010)\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0018R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/RG\u00107\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010100j\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u000101`28BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106RF\u00109\u001a4\u00120\u0012.\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010100j\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u000101`2088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00104¨\u0006;"}, d2 = {"Lcom/finogeeks/lib/applet/api/load/LoadModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "createLoadSubpackageTask", "moduleName", "loadAppletSubpackage", "(Ljava/lang/String;)V", "Ljava/io/File;", "jsFile", "loadGameJsFile", "(Ljava/io/File;)V", "loadGameSubpackage", "loadGameSubpackageJs", "(Ljava/io/File;Ljava/lang/String;)V", "loadJSFile", "onLoadSubpackageFail", "", "progress", "totalBytesWritten", "totalBytesExpectedToWrite", "onLoadSubpackageProgressChange", "(Ljava/lang/String;III)V", "state", "onLoadSubpackageStateChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "onLoadSubpackageSuccess", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "loadSubPackageTaskQueue$delegate", "Lkotlin/Lazy;", "getLoadSubPackageTaskQueue", "()Ljava/util/LinkedHashMap;", "loadSubPackageTaskQueue", "Lkotlin/Lazy;", "loadSubPackageTaskQueueDelegate", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LoadModule extends SyncApi {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LoadModule.class), "loadSubPackageTaskQueue", "getLoadSubPackageTaskQueue()Ljava/util/LinkedHashMap;"))};
    private final FragmentActivity a;
    private final Lazy<LinkedHashMap<String, Function0<Unit>>> b;
    private final Lazy c;
    private final Host d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$a */
    /* JADX INFO: compiled from: LoadModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$b */
    /* JADX INFO: compiled from: LoadModule.kt */
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = LoadModule.this.b().entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Function0 function0 = (Function0) entry.getValue();
                if (function0 != null) {
                    LoadModule.this.b().put(entry.getKey(), null);
                    function0.invoke();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$c */
    /* JADX INFO: compiled from: LoadModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u000f"}, d2 = {"com/finogeeks/lib/applet/api/load/LoadModule$loadAppletSubpackage$2", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "onError", "", "code", "", f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements FinCallback<List<? extends Package>> {
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$c$a */
        /* JADX INFO: compiled from: LoadModule.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (com.finogeeks.lib.applet.modules.ext.a.d(LoadModule.this.a)) {
                    return;
                }
                c cVar = c.this;
                LoadModule.this.c(cVar.b);
                LoadModule.this.b().remove(c.this.b);
                c.this.c.invoke2();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$c$b */
        /* JADX INFO: compiled from: LoadModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class b implements Runnable {
            final /* synthetic */ List c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$c$b$a */
            /* JADX INFO: compiled from: LoadModule.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class a extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LoadModule.kt */
                static final class C0034a<T> implements ValueCallback<String> {
                    C0034a() {
                    }

                    @Override // android.webkit.ValueCallback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void onReceiveValue(String str) throws JSONException {
                        FLog.d$default("LoadModule", "loadSubpackage(" + c.this.b + ") loadPackageJS", null, 4, null);
                        c cVar = c.this;
                        LoadModule.this.d(cVar.b);
                        LoadModule.this.b().remove(c.this.b);
                        c.this.c.invoke2();
                    }
                }

                a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FLog.d$default("LoadModule", "loadSubpackage(" + c.this.b + ") loadPackageJS...", null, 4, null);
                    LoadModule.this.d.u().m().a(b.this.c, new C0034a());
                }
            }

            b(List list) {
                this.c = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (com.finogeeks.lib.applet.modules.ext.a.d(LoadModule.this.a)) {
                    return;
                }
                LoadModule.this.b().put(c.this.b, new a());
                c.this.c.invoke2();
            }
        }

        c(String str, b bVar) {
            this.b = str;
            this.c = bVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Package> result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("LoadModule", "loadSubpackage(" + this.b + ") getPackages onSuccess", null, 4, null);
            LoadModule.this.a.runOnUiThread(new b(result));
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FLog.d$default("LoadModule", "loadSubpackage(" + this.b + ") getPackages onError(" + code + ", " + error + g4.l, null, 4, null);
            LoadModule.this.a.runOnUiThread(new a());
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$d */
    /* JADX INFO: compiled from: LoadModule.kt */
    public static final class d implements FinCallback<File> {
        final /* synthetic */ String b;
        final /* synthetic */ PackageManager.b c;
        final /* synthetic */ Ref.IntRef d;

        d(String str, PackageManager.b bVar, Ref.IntRef intRef) {
            this.b = str;
            this.c = bVar;
            this.d = intRef;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(File result) throws JSONException {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("LoadModule", "loadSubpackage(" + this.b + ") getPackages onSuccess", null, 4, null);
            if (com.finogeeks.lib.applet.modules.ext.a.d(LoadModule.this.a)) {
                return;
            }
            LoadModule.this.a(result, this.b);
            LoadModule.this.d(this.b);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) throws JSONException {
            FLog.d$default("LoadModule", "loadSubpackage(" + this.b + ") getPackages onError(" + i + ", " + str + g4.l, null, 4, null);
            if (com.finogeeks.lib.applet.modules.ext.a.d(LoadModule.this.a)) {
                return;
            }
            LoadModule.this.c(this.b);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) throws JSONException {
            if (com.finogeeks.lib.applet.modules.ext.a.d(LoadModule.this.a)) {
                return;
            }
            boolean zA = com.finogeeks.lib.applet.modules.ext.c.a(Integer.valueOf(i), 103, 104);
            if (this.c.getA() != 2 || zA) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i2 = jSONObject.getInt("totalLen");
                int i3 = jSONObject.getInt("writtenLen");
                int i4 = (i3 * 100) / i2;
                Ref.IntRef intRef = this.d;
                if (intRef.element == i4) {
                    return;
                }
                intRef.element = i4;
                LoadModule.this.a(this.b, i4, i3, i2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.o.a$e */
    /* JADX INFO: compiled from: LoadModule.kt */
    static final class e extends Lambda implements Function0<LinkedHashMap<String, Function0<? extends Unit>>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedHashMap<String, Function0<? extends Unit>> invoke() {
            return new LinkedHashMap<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.d = host;
        this.a = host.getL();
        Lazy<LinkedHashMap<String, Function0<Unit>>> lazy = LazyKt.lazy(e.b);
        this.b = lazy;
        this.c = lazy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkedHashMap<String, Function0<Unit>> b() {
        Lazy lazy = this.c;
        KProperty kProperty = e[0];
        return (LinkedHashMap) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) throws JSONException {
        a(this, str, "success", null, null, null, 28, null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"loadJsFiles", "createLoadSubPackageTask"};
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (Intrinsics.areEqual(event, "loadJsFiles")) {
            return a(event, param);
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        if (this.b.isInitialized()) {
            b().clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) throws JSONException {
        a(this, str, "fail", null, null, null, 28, null);
    }

    private final void b(String str) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        PackageManager.b bVar = new PackageManager.b(0, 0);
        PackageManager.b bVarA = this.d.v().getPackageManager().a(str, new d(str, bVar, intRef));
        bVar.a(bVarA.getA());
        bVar.b(bVarA.getB());
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (Intrinsics.areEqual(event, "createLoadSubPackageTask")) {
            a(event, param, callback);
        }
    }

    private final String a(String str, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("paths");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            AppService appServiceM = this.d.u().m();
            String strOptString = jSONArrayOptJSONArray.optString(i);
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "paths.optString(i)");
            String strA = appServiceM.a(strOptString);
            if (strA != null) {
                jSONArray.put(strA);
            }
        }
        JSONObject successRes = getSuccessRes(str);
        if (jSONArray.length() != 0) {
            successRes.put("scripts", jSONArray);
        }
        return successRes.toString();
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String string = jSONObject.getString("moduleName");
        if (string == null || string.length() == 0) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "moduleName is empty"));
            return;
        }
        iCallback.onSuccess(CallbackHandlerKt.apiOk(str).put("loadTaskId", string.hashCode()));
        if (!this.d.getC().isGame()) {
            b().put(string, null);
            a(string);
        } else {
            b(string);
        }
    }

    private final void a(String str) {
        this.d.v().getPackageManager().a(str, (FinCallback<List<Package>>) new c(str, new b()), true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(File file, String str) {
        File file2;
        if (file.isFile()) {
            String name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "jsFile.name");
            if (StringsKt.endsWith(name, ".js", true)) {
                a(file);
                return;
            }
        }
        if (!file.isDirectory()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "jsFile.absolutePath");
            String STREAMPACKAGE_FILE_SUFFIX = c1.a;
            Intrinsics.checkExpressionValueIsNotNull(STREAMPACKAGE_FILE_SUFFIX, "STREAMPACKAGE_FILE_SUFFIX");
            if (!StringsKt.endsWith$default(absolutePath, STREAMPACKAGE_FILE_SUFFIX, false, 2, (Object) null)) {
                return;
            }
        }
        if (com.finogeeks.lib.applet.m.a.a.a(this.d.getAppId())) {
            List<Package> packages = this.d.getC().getPackages();
            if (packages != null) {
                for (Package r0 : packages) {
                    if (Intrinsics.areEqual(r0 != null ? r0.getRoot() : null, str)) {
                        a(d1.a(this.a, StringsKt.endsWith(str, ".js", true) ? str : str + File.separator + "game.js", this.d.getAppConfig(), r0));
                    }
                }
                return;
            }
            return;
        }
        if (StringsKt.endsWith(str, ".js", true)) {
            file2 = new File(file, str);
        } else {
            file2 = new File(file, "game.js");
        }
        a(file2);
    }

    private final void a(File file) {
        if (file != null && file.exists() && file.isFile()) {
            GameManager.c cVar = GameManager.r;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            IGameContainer iGameContainerI = cVar.a((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(context)).i();
            if (iGameContainerI instanceof WebViewContainer) {
                IJSExecutor.a.a(((WebViewContainer) iGameContainerI).c(), FilesKt.readText$default(file, null, 1, null), null, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) throws JSONException {
        a(str, "progressUpdate", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    static /* synthetic */ void a(LoadModule loadModule, String str, String str2, Integer num, Integer num2, Integer num3, int i, Object obj) throws JSONException {
        loadModule.a(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3);
    }

    private final void a(String str, String str2, Integer num, Integer num2, Integer num3) throws JSONException {
        int iHashCode = str.hashCode();
        Host host = this.d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("taskId", iHashCode);
        jSONObject.put("moduleName", str);
        jSONObject.put("state", str2);
        jSONObject.put("progress", num);
        jSONObject.put("totalBytesWritten", num2);
        jSONObject.put("totalBytesExpectedToWrite", num3);
        HostBase.sendToServiceJSBridge$default(host, "onLoadSubPackageTaskStateChange", jSONObject.toString(), 0, null, 8, null);
    }
}
