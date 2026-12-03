package com.finogeeks.lib.applet.modules.report;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Base64;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.report.model.CommonAppInfo;
import com.finogeeks.lib.applet.modules.report.model.CommonReportRecord;
import com.finogeeks.lib.applet.modules.report.model.DeviceInfo;
import com.finogeeks.lib.applet.net.FinHttpManager;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.f1;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CommonReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/CommonReporter;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "checkReport", "()V", "Lcom/finogeeks/lib/applet/modules/report/model/CommonReportRecord;", "getCommonInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/CommonReportRecord;", "", "obfuscationText", "getOriginText", "(Ljava/lang/String;)Ljava/lang/String;", "commonReportRecord", "reportCommonInfo", "(Lcom/finogeeks/lib/applet/modules/report/model/CommonReportRecord;)V", "Landroid/app/Application;", "Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager$delegate", "Lkotlin/Lazy;", "getDeviceManager", "()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager", "", "<set-?>", "lastReportTime$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "getLastReportTime", "()J", "setLastReportTime", "(J)V", "lastReportTime", "Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;", "mediaTypeJson$delegate", "getMediaTypeJson", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;", "mediaTypeJson", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CommonReporter {
    static final /* synthetic */ KProperty[] e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonReporter.class), "lastReportTime", "getLastReportTime()J")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonReporter.class), "deviceManager", "getDeviceManager()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonReporter.class), "mediaTypeJson", "getMediaTypeJson()Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;"))};
    private final PrefDelegate a;
    private final Lazy b;
    private final Lazy c;
    private final Application d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$a */
    /* JADX INFO: compiled from: CommonReporter.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$b */
    /* JADX INFO: compiled from: CommonReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class b implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$b$a */
        /* JADX INFO: compiled from: CommonReporter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "queueIdle"}, k = 3, mv = {1, 1, 16})
        static final class a implements MessageQueue.IdleHandler {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommonReporter.kt */
            static final class C0171a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<CommonReporter>, Unit> {
                C0171a() {
                    super(1);
                }

                public final void a(com.finogeeks.lib.applet.modules.ext.b<CommonReporter> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    CommonReporter.this.a(CommonReporter.this.b());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<CommonReporter> bVar) {
                    a(bVar);
                    return Unit.INSTANCE;
                }
            }

            a() {
            }

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                com.finogeeks.lib.applet.modules.ext.d.a(CommonReporter.this, null, new C0171a(), 1, null);
                return false;
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Looper.myQueue().addIdleHandler(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$c */
    /* JADX INFO: compiled from: CommonReporter.kt */
    static final class c extends Lambda implements Function0<DeviceManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DeviceManager invoke() {
            return new DeviceManager(CommonReporter.this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$d */
    /* JADX INFO: compiled from: CommonReporter.kt */
    static final class d extends Lambda implements Function0<v> {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final v invoke() {
            return v.b("application/json; charset=utf-8");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.b$e */
    /* JADX INFO: compiled from: CommonReporter.kt */
    public static final class e implements com.finogeeks.lib.applet.f.c.f {
        e() {
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
        }
    }

    static {
        new a(null);
    }

    public CommonReporter(Application application) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        this.d = application;
        this.a = new PrefDelegate(application, "lastCommonReportTime", 0L, null, 8, null);
        this.b = LazyKt.lazy(new c());
        this.c = LazyKt.lazy(d.b);
    }

    private final void a(long j) {
        this.a.setValue(this, e[0], Long.valueOf(j));
    }

    private final DeviceManager c() {
        Lazy lazy = this.b;
        KProperty kProperty = e[1];
        return (DeviceManager) lazy.getValue();
    }

    private final long d() {
        return ((Number) this.a.getValue(this, e[0])).longValue();
    }

    private final v e() {
        Lazy lazy = this.c;
        KProperty kProperty = e[2];
        return (v) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommonReportRecord b() {
        CommonAppInfo commonAppInfo = new CommonAppInfo(u.g(com.finogeeks.lib.applet.utils.f.a(this.d)), u.g(com.finogeeks.lib.applet.utils.f.b(this.d)), u.g(com.finogeeks.lib.applet.utils.f.c(this.d)), "2.54.3");
        String strA = c().a();
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
        String str2 = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str2, "Build.BRAND");
        String str3 = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MODEL");
        StringBuilder sb = new StringBuilder();
        sb.append(ContextKt.windowHeight(this.d));
        sb.append('*');
        sb.append(ContextKt.windowWidth(this.d));
        return new CommonReportRecord(commonAppInfo, new DeviceInfo(strA, "Android", str, str2, str3, sb.toString()), System.currentTimeMillis());
    }

    public final void a() {
        if (d() <= 0 || System.currentTimeMillis() - d() >= 604800000) {
            f1.a().postDelayed(new b(), ((long) RangesKt.random(new IntRange(2, 10), Random.INSTANCE)) * 1000);
        }
    }

    private final String a(String str) {
        if (!StringsKt.startsWith$default(str, "[Obfu]->", false, 2, (Object) null)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(StringsKt.replace$default(str, "[Obfu]->", "", false, 4, (Object) null), 0);
        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(base64Text, Base64.DEFAULT)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonReportRecord commonReportRecord) {
        String strA = a("[Obfu]->aHR0cHM6Ly9hcG0uZmluY2xpcC5jb20=");
        if (strA != null) {
            String json = CommonKt.getGSon().toJson(commonReportRecord);
            FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
            String strMessageDigestBySM = finClipSDKCoreManagerA.messageDigestBySM(json);
            Intrinsics.checkExpressionValueIsNotNull(strMessageDigestBySM, "service.messageDigestBySM(bodyString)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            if (strMessageDigestBySM != null) {
                String upperCase = strMessageDigestBySM.toUpperCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                String string = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strMessageDigestBySM2 = finClipSDKCoreManagerA.messageDigestBySM("nonce=" + string + "&timestamp=" + jCurrentTimeMillis + "&apiKey=" + upperCase);
                Intrinsics.checkExpressionValueIsNotNull(strMessageDigestBySM2, "service.messageDigestBySM(message)");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
                if (strMessageDigestBySM2 != null) {
                    String upperCase2 = strMessageDigestBySM2.toUpperCase(locale2);
                    Intrinsics.checkExpressionValueIsNotNull(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
                    a0 a0VarA = new a0.a().b(strA + "/api/v1/teamwork/data/common/collect?nonce=" + string + "&timestamp=" + jCurrentTimeMillis + "&sign=" + upperCase2).b(b0.a(e(), CommonKt.getGSon().toJson(commonReportRecord))).a();
                    a(System.currentTimeMillis());
                    FinHttpManager.INSTANCE.getInstance().getOkhttpClient().a(a0VarA).a(new e());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }
}
