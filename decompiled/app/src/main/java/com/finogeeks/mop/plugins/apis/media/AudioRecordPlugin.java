package com.finogeeks.mop.plugins.apis.media;

import android.content.Context;
import android.util.Log;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: AudioRecordPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/finogeeks/mop/plugins/apis/media/AudioRecordPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "onDestroy", "()V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "fileDir", "Lcom/finogeeks/mop/plugins/externallibs/recorderlib/recorder/RecordConfig$RecordFormat;", "format", "getFilePath", "(Ljava/lang/String;Lcom/finogeeks/mop/plugins/externallibs/recorderlib/recorder/RecordConfig$RecordFormat;)Ljava/lang/String;", "observeScopeChange", "startRecord", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "stopRecord", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "isRecording", "Z", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "Lkotlin/Lazy;", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "", "usingId", "I", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class AudioRecordPlugin extends AppletApi {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AudioRecordPlugin.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;"))};
    private boolean a;
    private final int b;
    private final AppletScopeManager c;
    private final Lazy d;
    private final Host e;

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, ICallback iCallback) {
            super(1);
            this.b = str;
            this.c = iCallback;
        }

        public final void a(boolean z) {
            if (z) {
                AudioRecordPlugin.this.b();
                AudioRecordPlugin.this.a(this.b, this.c);
            } else {
                AudioRecordPlugin.this.c.authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
                CallbackHandlerKt.authDeny(this.c, this.b);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    public static final class c implements AppletScopeManager.AppletScopeListener {
        c() {
        }

        @Override // com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager.AppletScopeListener
        public void onScopeChanged(AppletScopeBean scopeBean) throws Throwable {
            Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
            if (Intrinsics.areEqual(scopeBean.getScope(), AppletScopeBean.SCOPE_RECORD) && scopeBean.isDisallow()) {
                AudioRecordPlugin.this.a(new JSONObject(), (ICallback) null);
            }
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ ICallback f;

        /* JADX INFO: compiled from: AudioRecordPlugin.kt */
        static final class a implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a {
            public static final a a = new a();

            a() {
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a
            public final void a(byte[] bArr) {
            }
        }

        /* JADX INFO: compiled from: AudioRecordPlugin.kt */
        static final class c implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.c {
            c() {
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.c
            public final void a(File result, long j) {
                StringBuilder sb = new StringBuilder(FinFileResourceUtil.SCHEME);
                Intrinsics.checkExpressionValueIsNotNull(result, "result");
                String absolutePath = result.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "result.absolutePath");
                sb.append(StringsKt.substringAfterLast$default(absolutePath, "/", (String) null, 2, (Object) null));
                d.this.f.onSuccess(new JSONObject().put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, sb.toString()));
                AudioRecordPlugin.this.a = false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, String str, String str2, int i2, ICallback iCallback) {
            super(0);
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = i2;
            this.f = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:18:0x004d  */
        /* JADX WARN: Code duplicated, block: B:36:0x009e  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226a;
            int i = 1;
            AudioRecordPlugin.this.c.authResultCallback(AppletScopeBean.SCOPE_RECORD, true);
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar = new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a();
            aVar.c(this.b);
            String str = this.c;
            switch (str.hashCode()) {
                case -401509030:
                    if (!str.equals("camcorder")) {
                        i = 0;
                    } else {
                        i = 5;
                    }
                    break;
                case 108103:
                    if (!str.equals("mic")) {
                        i = 0;
                    }
                    break;
                case 3005871:
                    str.equals("auto");
                    i = 0;
                    break;
                case 1059882026:
                    if (!str.equals("voice_recognition")) {
                        i = 0;
                    } else {
                        i = 6;
                    }
                    break;
                case 1611170697:
                    if (!str.equals("voice_communication")) {
                        i = 0;
                    } else {
                        i = 7;
                    }
                    break;
                default:
                    i = 0;
                    break;
            }
            aVar.a(i);
            aVar.a(AudioRecordPlugin.this.a().getDirForWrite().getAbsolutePath());
            switch (this.d) {
                case "PCM":
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.PCM;
                    break;
                case "aac":
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.AAC;
                    break;
                case "mp3":
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3;
                    break;
                case "pcm":
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.PCM;
                    break;
                case "wav":
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.WAV;
                    break;
                default:
                    enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3;
                    break;
            }
            aVar.a(enumC0226a);
            if (aVar.f() == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3) {
                aVar.b(16);
            } else {
                aVar.b(12);
            }
            aVar.a(Math.min(this.e, 1800000));
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(a.a);
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(new b());
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(new c());
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
            AudioRecordPlugin audioRecordPlugin = AudioRecordPlugin.this;
            String strI = aVar.i();
            Intrinsics.checkExpressionValueIsNotNull(strI, "config.recordDir");
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226aF = aVar.f();
            Intrinsics.checkExpressionValueIsNotNull(enumC0226aF, "config.format");
            bVarF.a(audioRecordPlugin.a(strI, enumC0226aF), aVar);
        }

        /* JADX INFO: compiled from: AudioRecordPlugin.kt */
        public static final class b implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e {
            b() {
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e
            public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVar) {
                if (AudioRecordPlugin.this.e instanceof AppHost) {
                    if (jVar == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.RECORDING) {
                        ((AppHost) AudioRecordPlugin.this.e).notifyUsingRecord(AudioRecordPlugin.this.b);
                    } else {
                        ((AppHost) AudioRecordPlugin.this.e).cancelUsing(AudioRecordPlugin.this.b, true);
                    }
                }
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e
            public void a(String str) {
                if (AudioRecordPlugin.this.e instanceof AppHost) {
                    ((AppHost) AudioRecordPlugin.this.e).cancelUsing(AudioRecordPlugin.this.b, true);
                }
                ICallback iCallback = d.this.f;
                JSONObject jSONObject = new JSONObject();
                if (str == null) {
                    str = "";
                }
                iCallback.onFail(jSONObject.put("errMsg", str));
                AudioRecordPlugin.this.a = false;
            }
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    static final class e extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AudioRecordPlugin.this.c.authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
            CallbackHandlerKt.unauthorized(this.b, this.c, it);
            AudioRecordPlugin.this.a = false;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ICallback iCallback, String str) {
            super(0);
            this.b = iCallback;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AudioRecordPlugin.this.c.authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
            CallbackHandlerKt.disableAuthorized(this.b, this.c);
            AudioRecordPlugin.this.a = false;
        }
    }

    /* JADX INFO: compiled from: AudioRecordPlugin.kt */
    static final class g extends Lambda implements Function0<AppletTempDirProvider> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            AppletTempDirProvider.Companion companion = AppletTempDirProvider.INSTANCE;
            Context context = AudioRecordPlugin.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return companion.createByAppConfig(context, AudioRecordPlugin.this.e.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.e = host;
        this.b = hashCode();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.c = new AppletScopeManager(context, host.getAppId());
        this.d = LazyKt.lazy(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider a() {
        Lazy lazy = this.d;
        KProperty kProperty = f[0];
        return (AppletTempDirProvider) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"startRecord", "stopRecord"};
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) throws Throwable {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode != -1909077165) {
            if (iHashCode == -1391995149 && event.equals("stopRecord")) {
                a(param, callback);
                return;
            }
            return;
        }
        if (event.equals("startRecord")) {
            ScopeRequest scopeRequest = new ScopeRequest();
            scopeRequest.addScope(AppletScopeBean.SCOPE_RECORD);
            this.c.requestScope(this.e, scopeRequest, new b(event, callback));
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() throws Throwable {
        super.onDestroy();
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        if (bVarF.a() != com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.IDLE) {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().d();
        }
        this.c.unregisterScopeChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.c.registerScopeChange(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, ICallback iCallback) {
        if (this.a) {
            iCallback.onFail(new JSONObject().put("errMsg", "Recording in progress..."));
            return;
        }
        this.a = true;
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD);
        if (bean == null) {
            Intrinsics.throwNpe();
        }
        PermissionKt.askForPermissions(this.e.getL(), bean.getDetailDesc(this.e), "android.permission.RECORD_AUDIO").onGranted(new d(8000, "auto", "mp3", 60000, iCallback)).onDenied(new e(iCallback, str)).onDisallowByApplet((Function0<Unit>) new f(iCallback, str)).go();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject, ICallback iCallback) throws Throwable {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().d();
        if (iCallback != null) {
            iCallback.onSuccess(new JSONObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226a) {
        if (!com.finogeeks.mop.plugins.a.a.a.b.a(str)) {
            Log.w("InnerApi", "文件夹创建失败：" + str);
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        String str2 = String.format(locale, "tmp_record_%s", Arrays.copyOf(new Object[]{com.finogeeks.mop.plugins.a.a.a.b.a(new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.SIMPLIFIED_CHINESE))}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(locale, format, *args)");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
        String str3 = String.format(locale2, "%s/%s%s", Arrays.copyOf(new Object[]{str, str2, enumC0226a.a()}, 3));
        Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(locale, format, *args)");
        return str3;
    }
}
