package com.finogeeks.mop.plugins.apis.media;

import android.content.Context;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.google.gson.JsonObject;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: RecordManagerPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010,R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000200038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/finogeeks/mop/plugins/apis/media/RecordManagerPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "fileDir", "Lcom/finogeeks/mop/plugins/externallibs/recorderlib/recorder/RecordConfig$RecordFormat;", "format", "getFilePath", "(Ljava/lang/String;Lcom/finogeeks/mop/plugins/externallibs/recorderlib/recorder/RecordConfig$RecordFormat;)Ljava/lang/String;", "", "nFrameSize", "", "minFrameSize", "getPushDataFrameSize", "(JI)J", "method", "Lcom/google/gson/JsonObject;", "data", "onEvent", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "pause", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lkotlin/Function0;", "block", "requestRecordScopeThenInvoke", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function0;)V", "resume", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "start", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "stop", "Lcom/finogeeks/mop/plugins/apis/media/AudioFrameManager;", "audioFrameManager", "Lcom/finogeeks/mop/plugins/apis/media/AudioFrameManager;", "Ljava/util/ArrayList;", "audioFrameManagers", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "invokeByJSSDK", "Z", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager$delegate", "Lkotlin/Lazy;", "getScopeManager", "()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "usingId", "I", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class RecordManagerPlugin extends AppletApi {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecordManagerPlugin.class), "scopeManager", "getScopeManager()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RecordManagerPlugin.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;"))};
    private AudioFrameManager a;
    private final ArrayList<AudioFrameManager> b;
    private final int c;
    private final Lazy d;
    private final Lazy e;
    private boolean f;
    private final Host g;

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.b = str;
            this.c = jSONObject;
            this.d = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecordManagerPlugin.this.a(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0 b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function0 function0, ICallback iCallback) {
            super(1);
            this.b = function0;
            this.c = iCallback;
        }

        public final void a(boolean z) {
            if (z) {
                this.b.invoke();
                return;
            }
            RecordManagerPlugin.this.a().authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
            CallbackHandlerKt.fail(this.c, "auth deny");
            RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("errMsg", "operateRecorder:fail auth deny");
            jsonObject.addProperty("errno", (Number) 103);
            recordManagerPlugin.a("onError", jsonObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback) {
            super(0);
            this.b = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().c();
            this.b.onSuccess(new JSONObject());
            RecordManagerPlugin.this.a("onResume", new JsonObject());
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class e extends Lambda implements Function0<AppletScopeManager> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletScopeManager invoke() {
            Context context = RecordManagerPlugin.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return new AppletScopeManager(context, RecordManagerPlugin.this.g.getAppId());
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;
        final /* synthetic */ Ref.LongRef g;
        final /* synthetic */ ICallback h;

        /* JADX INFO: compiled from: RecordManagerPlugin.kt */
        static final class a implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a {
            final /* synthetic */ long b;

            a(long j) {
                this.b = j;
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.a
            public final void a(byte[] bArr) {
                if (f.this.g.element <= 0) {
                    return;
                }
                com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
                Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
                if (bVarF.a() != com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.FINISH) {
                    RecordManagerPlugin.a(RecordManagerPlugin.this).a(bArr, this.b, false);
                }
            }
        }

        /* JADX INFO: compiled from: RecordManagerPlugin.kt */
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
                String string = sb.toString();
                RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, string);
                jsonObject.addProperty("duration", Long.valueOf(j));
                jsonObject.addProperty("fileSize", Long.valueOf(result.length()));
                recordManagerPlugin.a("onStop", jsonObject);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i, String str, String str2, int i2, int i3, Ref.LongRef longRef, ICallback iCallback) {
            super(0);
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = i2;
            this.f = i3;
            this.g = longRef;
            this.h = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:21:0x0051  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i;
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226a;
            RecordManagerPlugin.this.a().authResultCallback(AppletScopeBean.SCOPE_RECORD, true);
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a aVar = new com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a();
            aVar.c(this.b);
            String str = this.c;
            if (str != null) {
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
                        } else {
                            i = 1;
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
            } else {
                i = 0;
            }
            aVar.a(i);
            aVar.a(RecordManagerPlugin.this.b().getDirForWrite().getAbsolutePath());
            String str2 = this.d;
            if (str2 != null) {
                switch (str2) {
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
            } else {
                enumC0226a = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a.MP3;
            }
            aVar.a(enumC0226a);
            if (this.e == 1) {
                aVar.b(16);
            } else {
                aVar.b(12);
            }
            aVar.a(Math.min(this.f, 1800000));
            RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
            recordManagerPlugin.a = new AudioFrameManager(recordManagerPlugin.g, RecordManagerPlugin.this.f);
            RecordManagerPlugin.this.b.add(RecordManagerPlugin.a(RecordManagerPlugin.this));
            RecordManagerPlugin.a(RecordManagerPlugin.this).a();
            long jA = RecordManagerPlugin.this.a(this.g.element, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(aVar));
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(new a(jA));
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(new b(jA));
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().a(new c());
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
            RecordManagerPlugin recordManagerPlugin2 = RecordManagerPlugin.this;
            String strI = aVar.i();
            Intrinsics.checkExpressionValueIsNotNull(strI, "config.recordDir");
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226aF = aVar.f();
            Intrinsics.checkExpressionValueIsNotNull(enumC0226aF, "config.format");
            bVarF.a(recordManagerPlugin2.a(strI, enumC0226aF), aVar);
            this.h.onSuccess(new JSONObject());
            RecordManagerPlugin.this.a("onStart", new JsonObject());
        }

        /* JADX INFO: compiled from: RecordManagerPlugin.kt */
        public static final class b implements com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e {
            final /* synthetic */ long b;

            b(long j) {
                this.b = j;
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e
            public void a(com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVar) {
                if (RecordManagerPlugin.this.g instanceof AppHost) {
                    if (jVar == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.RECORDING) {
                        ((AppHost) RecordManagerPlugin.this.g).notifyUsingRecord(RecordManagerPlugin.this.c);
                    } else {
                        ((AppHost) RecordManagerPlugin.this.g).cancelUsing(RecordManagerPlugin.this.c, true);
                    }
                }
                if (jVar == com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.FINISH) {
                    RecordManagerPlugin.a(RecordManagerPlugin.this).a((byte[]) null, this.b, true);
                }
            }

            @Override // com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.d.e
            public void a(String str) {
                if (RecordManagerPlugin.this.g instanceof AppHost) {
                    ((AppHost) RecordManagerPlugin.this.g).cancelUsing(RecordManagerPlugin.this.c, true);
                }
                RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("errCode", (Number) 10001);
                jsonObject.addProperty("errMsg", str);
                recordManagerPlugin.a("onError", jsonObject);
            }
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class g extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecordManagerPlugin.this.a().authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
            CallbackHandlerKt.unauthorized(this.b, this.c, it);
            RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("errMsg", CallbackHandlerKt.unauthorizedMsg("operateRecorder", it));
            recordManagerPlugin.a("onError", jsonObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ICallback iCallback, String str) {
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
            RecordManagerPlugin.this.a().authResultCallback(AppletScopeBean.SCOPE_RECORD, false);
            CallbackHandlerKt.disableAuthorized(this.b, this.c);
            RecordManagerPlugin recordManagerPlugin = RecordManagerPlugin.this;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("errMsg", CallbackHandlerKt.disableAuthorizedMsg("operateRecorder"));
            recordManagerPlugin.a("onError", jsonObject);
        }
    }

    /* JADX INFO: compiled from: RecordManagerPlugin.kt */
    static final class i extends Lambda implements Function0<AppletTempDirProvider> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            AppletTempDirProvider.Companion companion = AppletTempDirProvider.INSTANCE;
            Context context = RecordManagerPlugin.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return companion.createByAppConfig(context, RecordManagerPlugin.this.g.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordManagerPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.g = host;
        this.b = new ArrayList<>();
        this.c = hashCode();
        this.d = LazyKt.lazy(new e());
        this.e = LazyKt.lazy(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletScopeManager a() {
        Lazy lazy = this.d;
        KProperty kProperty = h[0];
        return (AppletScopeManager) lazy.getValue();
    }

    public static final /* synthetic */ AudioFrameManager a(RecordManagerPlugin recordManagerPlugin) {
        AudioFrameManager audioFrameManager = recordManagerPlugin.a;
        if (audioFrameManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioFrameManager");
        }
        return audioFrameManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider b() {
        Lazy lazy = this.e;
        KProperty kProperty = h[1];
        return (AppletTempDirProvider) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"recorderManager"};
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) throws Throwable {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.f = param.optBoolean("invokeByJSSDK");
        String strOptString = param.optString("method");
        JSONObject jSONObjectOptJSONObject = param.optJSONObject("data");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -934426579) {
                if (iHashCode != 3540994) {
                    if (iHashCode != 106440182) {
                        if (iHashCode == 109757538 && strOptString.equals("start")) {
                            a(callback, new b(event, jSONObjectOptJSONObject, callback));
                            return;
                        }
                    } else if (strOptString.equals("pause")) {
                        a(param, callback);
                        return;
                    }
                } else if (strOptString.equals("stop")) {
                    b(callback);
                    return;
                }
            } else if (strOptString.equals("resume")) {
                a(callback);
                return;
            }
        }
        callback.onFail();
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() throws Throwable {
        super.onDestroy();
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        if (bVarF.a() != com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j.IDLE) {
            com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().d();
        }
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((AudioFrameManager) it.next()).b();
        }
        Host host = this.g;
        if (host instanceof AppHost) {
            ((AppHost) host).cancelUsing(this.c, true);
        }
    }

    private final void b(ICallback iCallback) throws Throwable {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVarA = bVarF.a();
        if (jVarA != null) {
            int i2 = com.finogeeks.mop.plugins.apis.media.b.b[jVarA.ordinal()];
            if (i2 == 1 || i2 == 2) {
                com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().d();
                iCallback.onSuccess(new JSONObject());
                return;
            } else if (i2 == 3) {
                CallbackHandlerKt.fail(iCallback, "audio is stop, don't stop record again");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("errMsg", "operateRecorder:fail audio is stop, don't stop record again");
                a("onError", jsonObject);
                return;
            }
        }
        iCallback.onFail();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("errMsg", "operateRecorder:fail stop record fail");
        a("onError", jsonObject2);
    }

    private final void a(ICallback iCallback, Function0<Unit> function0) {
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_RECORD);
        a().requestScope(this.g, scopeRequest, new c(function0, iCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long a(long j, int i2) {
        int iMax = Math.max(1, i2);
        return ((long) Math.ceil((j * ((long) 1024)) / ((double) iMax))) * ((long) iMax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject == null) {
            CallbackHandlerKt.fail(iCallback, "start record fail");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("errMsg", "operateRecorder:fail start record fail");
            a("onError", jsonObject);
            return;
        }
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVarA = bVarF.a();
        if (jVarA != null) {
            int i2 = com.finogeeks.mop.plugins.apis.media.b.a[jVarA.ordinal()];
            if (i2 == 1) {
                int iOptInt = jSONObject.optInt("duration", 60000);
                if (iOptInt <= 0) {
                    CallbackHandlerKt.fail(iCallback, "start record fail");
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("errMsg", "operateRecorder:fail start record fail");
                    a("onError", jsonObject2);
                    return;
                }
                int iOptInt2 = jSONObject.optInt("sampleRate", 8000);
                int iOptInt3 = jSONObject.optInt("numberOfChannels", 2);
                String strOptString = jSONObject.optString("format", "mp3");
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = jSONObject.optLong("frameSize", 0L);
                if (longRef.element > Integer.MAX_VALUE) {
                    CallbackHandlerKt.fail(iCallback, "start record fail frameSize is greater than 2147483647");
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("errMsg", "operateRecorder:fail frameSize is greater than 2147483647");
                    a("onError", jsonObject3);
                    return;
                }
                String strOptString2 = jSONObject.optString("audioSource", "auto");
                AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD);
                if (bean == null) {
                    Intrinsics.throwNpe();
                }
                PermissionKt.askForPermissions(this.g.getL(), bean.getDetailDesc(this.g), "android.permission.RECORD_AUDIO").onGranted(new f(iOptInt2, strOptString2, strOptString, iOptInt3, iOptInt, longRef, iCallback)).onDenied(new g(iCallback, str)).onDisallowByApplet((Function0<Unit>) new h(iCallback, str)).go();
                return;
            }
            if (i2 == 2) {
                CallbackHandlerKt.fail(iCallback, "audio is recording, don't start record again");
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("errMsg", "operateRecorder:fail audio is recording, don't start record again");
                a("onError", jsonObject4);
                return;
            }
        }
        CallbackHandlerKt.fail(iCallback, "start record fail");
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("errMsg", "operateRecorder:fail start record fail");
        a("onError", jsonObject5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str, com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.a.EnumC0226a enumC0226a) {
        if (!com.finogeeks.mop.plugins.a.a.a.b.a(str)) {
            FLog.w$default("RecordManagerPlugin", "文件夹创建失败：" + str, null, 4, null);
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

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVarA = bVarF.a();
        if (jVarA != null) {
            int i2 = com.finogeeks.mop.plugins.apis.media.b.c[jVarA.ordinal()];
            if (i2 == 1) {
                com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f().b();
                iCallback.onSuccess(new JSONObject());
                a("onPause", new JsonObject());
                return;
            } else if (i2 == 2) {
                CallbackHandlerKt.fail(iCallback, "audio is pause, don't pause record again");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("errMsg", "operateRecorder:fail audio is pause, don't pause record again");
                a("onError", jsonObject);
                return;
            }
        }
        if (jSONObject.has("type") && Intrinsics.areEqual(jSONObject.optString("type"), "onAppEnterBackground")) {
            return;
        }
        iCallback.onFail();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("errMsg", "operateRecorder:fail pause record fail");
        a("onError", jsonObject2);
    }

    private final void a(ICallback iCallback) {
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b bVarF = com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.f();
        Intrinsics.checkExpressionValueIsNotNull(bVarF, "RecordHelper.getInstance()");
        com.finogeeks.mop.plugins.externallibs.recorderlib.recorder.b.j jVarA = bVarF.a();
        if (jVarA != null) {
            int i2 = com.finogeeks.mop.plugins.apis.media.b.d[jVarA.ordinal()];
            if (i2 == 1) {
                CallbackHandlerKt.fail(iCallback, "audio is recording, don't resume record again");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("errMsg", "operateRecorder:fail audio is recording, don't resume record again");
                a("onError", jsonObject);
                return;
            }
            if (i2 == 2) {
                a(iCallback, new d(iCallback));
                return;
            }
        }
        iCallback.onFail();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("errMsg", "operateRecorder:fail resume record fail");
        a("onError", jsonObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("method", str);
        jsonObject2.add("data", jsonObject);
        String string = jsonObject2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JsonObject().apply {\n   …ata)\n        }.toString()");
        if (this.f) {
            HostBase.sendToWebJSBridge$default(this.g, "onRecorderManager", string, -1, null, 8, null);
        } else {
            HostBase.sendToServiceJSBridge$default(this.g, "onRecorderManager", string, null, null, 12, null);
        }
    }
}
