package com.finogeeks.lib.applet.api.p003q;

import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.AnalyticsConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: InnerAudioContextModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00061"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "create", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "destroy", "innerAudio", "pause", "play", "seek", "setInnerAudioOption", "stop", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;", "innerAudioContextManager$delegate", "Lkotlin/Lazy;", "getInnerAudioContextManager", "()Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;", "innerAudioContextManager", "Lkotlin/Lazy;", "innerAudioContextManagerDelegate", "", "mixWithOther", "Z", "getMixWithOther", "()Z", "setMixWithOther", "(Z)V", "speakerOn", "getSpeakerOn", "setSpeakerOn", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class InnerAudioContextModule extends BaseApi {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InnerAudioContextModule.class), "innerAudioContextManager", "getInnerAudioContextManager()Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;"))};
    private final Lazy<InnerAudioContextManager> a;
    private final Lazy b;
    private boolean c;
    private boolean d;
    private final Host e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.h$a */
    /* JADX INFO: compiled from: InnerAudioContextModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.h$b */
    /* JADX INFO: compiled from: InnerAudioContextModule.kt */
    static final class b extends Lambda implements Function0<InnerAudioContextManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final InnerAudioContextManager invoke() {
            InnerAudioContextModule innerAudioContextModule = InnerAudioContextModule.this;
            return new InnerAudioContextManager(innerAudioContextModule, innerAudioContextModule.e);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerAudioContextModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.e = host;
        Lazy<InnerAudioContextManager> lazy = LazyKt.lazy(new b());
        this.a = lazy;
        this.b = lazy;
        this.c = true;
        this.d = true;
    }

    private final InnerAudioContextManager d() {
        Lazy lazy = this.b;
        KProperty kProperty = f[0];
        return (InnerAudioContextManager) lazy.getValue();
    }

    private final void d(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString != null && !StringsKt.isBlank(strOptString)) {
            d().c(strOptString);
            iCallback.onSuccess(null);
        } else {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
        }
    }

    private final void e(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || q.a(jSONObjectOptJSONObject)) {
            iCallback.onFail(new JSONObject().put("errMsg", "data is " + jSONObjectOptJSONObject));
            return;
        }
        String src = jSONObjectOptJSONObject.optString("src");
        Intrinsics.checkExpressionValueIsNotNull(src, "src");
        if ((!StringsKt.isBlank(src)) && !URLUtil.isNetworkUrl(src)) {
            src = this.e.getAppConfig().getLocalFileAbsolutePath(getContext(), src);
        }
        String src2 = src;
        double dOptDouble = jSONObjectOptJSONObject.optDouble(AnalyticsConfig.RTD_START_TIME, 0.0d);
        boolean zOptBoolean = jSONObjectOptJSONObject.has("isPlayMethod") ? jSONObjectOptJSONObject.optBoolean("isPlayMethod", false) : true;
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("autoplay");
        boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("loop");
        double dOptDouble2 = jSONObjectOptJSONObject.optDouble("volume", 1.0d);
        double dCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(jSONObjectOptJSONObject.optDouble("playbackRate", 1.0d), 0.5d), 2.0d);
        InnerAudioContextManager innerAudioContextManagerD = d();
        Intrinsics.checkExpressionValueIsNotNull(src2, "src");
        innerAudioContextManagerD.a(strOptString, src2, zOptBoolean, zOptBoolean2, dOptDouble, zOptBoolean3, (float) dOptDouble2, (float) dCoerceAtMost, (256 & 256) != 0 ? null : null);
        iCallback.onSuccess(null);
    }

    private final void f(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && !q.a(jSONObjectOptJSONObject)) {
            d().a(strOptString, jSONObjectOptJSONObject.optDouble("position", 0.0d));
            iCallback.onSuccess(null);
        } else {
            iCallback.onFail(new JSONObject().put("errMsg", "data is " + jSONObjectOptJSONObject));
        }
    }

    private final void g(JSONObject jSONObject, ICallback iCallback) {
        this.c = jSONObject.optBoolean("speakerOn", true);
        this.d = jSONObject.optBoolean("mixWithOther", true);
        if (!this.c) {
            this.d = false;
        }
        iCallback.onSuccess(null);
    }

    private final void h(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString != null && !StringsKt.isBlank(strOptString)) {
            d().e(strOptString);
            iCallback.onSuccess(null);
        } else {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"innerAudio", "setInnerAudioOption"};
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("InnerAudioContextModule", "invoke " + event + ", " + param, null, 4, null);
        int iHashCode = event.hashCode();
        if (iHashCode == 795927328) {
            if (event.equals("innerAudio")) {
                c(param, callback);
            }
        } else if (iHashCode == 2009496631 && event.equals("setInnerAudioOption")) {
            g(param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        if (this.a.isInitialized()) {
            d().a();
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || q.a(jSONObjectOptJSONObject)) {
            iCallback.onFail(new JSONObject().put("errMsg", "data is " + jSONObjectOptJSONObject));
            return;
        }
        String src = jSONObjectOptJSONObject.optString("src");
        Intrinsics.checkExpressionValueIsNotNull(src, "src");
        if (src.length() > 0 && !URLUtil.isNetworkUrl(src)) {
            src = this.e.getAppConfig().getLocalFileAbsolutePath(getContext(), src);
        }
        String src2 = src;
        double dCoerceAtLeast = RangesKt.coerceAtLeast(jSONObjectOptJSONObject.optDouble(AnalyticsConfig.RTD_START_TIME, 0.0d), 0.0d);
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("autoplay");
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("loop");
        double dOptDouble = jSONObjectOptJSONObject.optDouble("volume", 1.0d);
        double dCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(jSONObjectOptJSONObject.optDouble("playbackRate", 1.0d), 0.5d), 2.0d);
        InnerAudioContextManager innerAudioContextManagerD = d();
        Intrinsics.checkExpressionValueIsNotNull(src2, "src");
        innerAudioContextManagerD.a(strOptString, src2, dCoerceAtLeast, zOptBoolean, zOptBoolean2, (float) dOptDouble, (float) dCoerceAtMost, (384 & 128) != 0 ? null : null, (384 & 256) != 0 ? null : null);
        iCallback.onSuccess(null);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("innerAudioContextId");
        if (strOptString != null && !StringsKt.isBlank(strOptString)) {
            d().a(strOptString);
            iCallback.onSuccess(null);
        } else {
            iCallback.onFail(new JSONObject().put("errMsg", "innerAudioContextId is " + strOptString));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void c(JSONObject jSONObject, ICallback iCallback) {
        if (q.a(jSONObject)) {
            iCallback.onFail();
            return;
        }
        String strOptString = jSONObject.optString("method");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1352294148:
                    if (strOptString.equals("create")) {
                        a(jSONObject, iCallback);
                        return;
                    }
                    break;
                case 3443508:
                    if (strOptString.equals("play")) {
                        e(jSONObject, iCallback);
                        return;
                    }
                    break;
                case 3526264:
                    if (strOptString.equals("seek")) {
                        f(jSONObject, iCallback);
                        return;
                    }
                    break;
                case 3540994:
                    if (strOptString.equals("stop")) {
                        h(jSONObject, iCallback);
                        return;
                    }
                    break;
                case 106440182:
                    if (strOptString.equals("pause")) {
                        d(jSONObject, iCallback);
                        return;
                    }
                    break;
                case 1557372922:
                    if (strOptString.equals("destroy")) {
                        b(jSONObject, iCallback);
                        return;
                    }
                    break;
            }
        }
        iCallback.onFail();
    }
}
