package com.finogeeks.lib.applet.api.p003q;

import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AudioModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0013R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/AudioModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getAvailableSources", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "path", "getSrc", "(Ljava/lang/String;)Ljava/lang/String;", "pauseVoice", "playVoice", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "stopVoice", "currentSrc", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;", "innerAudioContextManager$delegate", "Lkotlin/Lazy;", "getInnerAudioContextManager", "()Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;", "innerAudioContextManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AudioModule extends BaseApi {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AudioModule.class), "innerAudioContextManager", "getInnerAudioContextManager()Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;"))};
    private String a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.a$a */
    /* JADX INFO: compiled from: AudioModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.a$b */
    /* JADX INFO: compiled from: AudioModule.kt */
    static final class b extends Lambda implements Function0<InnerAudioContextManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final InnerAudioContextManager invoke() {
            return new InnerAudioContextManager(null, AudioModule.this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.a$c */
    /* JADX INFO: compiled from: AudioModule.kt */
    public static final class c implements InnerAudioContext.a {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.api.p003q.InnerAudioContext.a
        public void a() {
            AudioModule.this.b().d(this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.b = LazyKt.lazy(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InnerAudioContextManager b() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (InnerAudioContextManager) lazy.getValue();
    }

    private final void c(ICallback iCallback) {
        String str = this.a;
        if (str == null || StringsKt.isBlank(str)) {
            iCallback.onFail();
            return;
        }
        b().d(str);
        this.a = null;
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"playVoice", "pauseVoice", "stopVoice", "getAvailableAudioSources"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -1885976994) {
            if (event.equals("playVoice")) {
                a(param, callback);
            }
        } else if (iHashCode == -1618442571) {
            if (event.equals("getAvailableAudioSources")) {
                a(callback);
            }
        } else if (iHashCode == -55634724) {
            if (event.equals("pauseVoice")) {
                b(callback);
            }
        } else if (iHashCode == 1621662288 && event.equals("stopVoice")) {
            c(callback);
        }
    }

    private final void a(ICallback iCallback) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("auto");
        jSONArray.put("mic");
        jSONArray.put("camcorder");
        jSONArray.put("voice_recognition");
        jSONArray.put("voice_communication");
        jSONObject.put("audioSources", jSONArray);
        jSONObject.put("errMsg", "getAvailableAudioSources:ok");
        iCallback.onSuccess(jSONObject);
    }

    private final void b(ICallback iCallback) {
        String str = this.a;
        if (str == null || StringsKt.isBlank(str)) {
            iCallback.onFail();
        } else {
            b().c(str);
            iCallback.onSuccess(null);
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        String strA = a(jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH));
        if (strA == null || StringsKt.isBlank(strA)) {
            iCallback.onFail();
            return;
        }
        long jOptLong = jSONObject.optLong("duration");
        if (jOptLong <= 0) {
            CallbackHandlerKt.fail(iCallback, "duration invalid");
            return;
        }
        InnerAudioContext innerAudioContextB = b().b(strA);
        if (innerAudioContextB == null) {
            String str = this.a;
            if (str != null) {
                b().d(str);
            }
            this.a = strA;
            b().a(strA, strA, 0.0d, false, false, 1.0f, 1.0f, Long.valueOf(jOptLong), (InnerAudioContext.a) new c(strA));
            b().a(strA, strA, true, false, 0.0d, false, 1.0f, 1.0f, Long.valueOf(jOptLong));
            iCallback.onSuccess(null);
            return;
        }
        this.a = strA;
        innerAudioContextB.a(strA, true, false, 0.0d, false, 1.0f, 1.0f, Long.valueOf(jOptLong));
        iCallback.onSuccess(null);
    }

    private final String a(String str) {
        if (str == null || StringsKt.isBlank(str) || URLUtil.isNetworkUrl(str) || !StringsKt.startsWith$default(str, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
            return null;
        }
        return this.c.getAppConfig().getLocalFileAbsolutePath(getContext(), str);
    }
}
