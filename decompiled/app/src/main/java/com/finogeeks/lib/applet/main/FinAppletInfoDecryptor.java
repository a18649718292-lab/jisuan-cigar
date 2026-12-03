package com.finogeeks.lib.applet.main;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.StartAppletDecryptInfo;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.sdk.model.StartAppletDecryptRequest;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002./B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0015J;\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00120\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001d0\rH\u0002¢\u0006\u0004\b \u0010!R#\u0010(\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R'\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001f0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor;", "", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "<init>", "(Lcom/finogeeks/lib/applet/client/FinAppConfig;)V", "", "cancelAllDecryptRequest", "()V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "qrCode", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/model/StartAppletDecryptInfo;", "callback", "decryptStartAppletDecryptInfo", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/sdk/model/StartAppletDecryptRequest;", "startAppletDecryptRequest", "Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor$DecryptResult;", "(Lcom/finogeeks/lib/applet/sdk/model/StartAppletDecryptRequest;)Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor$DecryptResult;", "", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfigs", "decryptStartAppletDecryptRequest", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "encodeQRCode", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "originalUri", "Ljava/util/concurrent/Future;", "requestAppletUriAsync", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)Ljava/util/concurrent/Future;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "client$delegate", "Lkotlin/Lazy;", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client", "", "requests$delegate", "getRequests", "()Ljava/util/List;", "requests", "Companion", "DecryptResult", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletInfoDecryptor {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletInfoDecryptor.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletInfoDecryptor.class), "requests", "getRequests()Ljava/util/List;"))};
    private final Lazy a;
    private final Lazy b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$a */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$b */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    public static final class b {
        private final StartAppletDecryptInfo a;
        private final Integer b;
        private final Integer c;

        public b(StartAppletDecryptInfo startAppletDecryptInfo, Integer num, Integer num2) {
            this.a = startAppletDecryptInfo;
            this.b = num;
            this.c = num2;
        }

        public final StartAppletDecryptInfo a() {
            return this.a;
        }

        public final Integer b() {
            return this.c;
        }

        public final Integer c() {
            return this.b;
        }

        public final boolean d() {
            return this.a != null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$c */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    static final class c extends Lambda implements Function0<x> {
        final /* synthetic */ FinAppConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinAppConfig finAppConfig) {
            super(0);
            this.b = finAppConfig;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            x.b bVarD = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            return t.b(t.a(bVarD, this.b.isDebugMode(), null, 2, null)).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$d */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    public static final class d extends FinSimpleCallback<StartAppletDecryptRequest> {
        final /* synthetic */ FinCallback b;
        final /* synthetic */ Context c;
        final /* synthetic */ FinAppConfig d;

        d(FinCallback finCallback, Context context, FinAppConfig finAppConfig) {
            this.b = finCallback;
            this.c = context;
            this.d = finAppConfig;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.b.onError(i, str);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(StartAppletDecryptRequest result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            b bVarA = FinAppletInfoDecryptor.this.a(result);
            if (bVarA.d()) {
                StartAppletDecryptInfo startAppletDecryptInfoA = bVarA.a();
                if (startAppletDecryptInfoA == null) {
                    Intrinsics.throwNpe();
                }
                this.b.onSuccess(startAppletDecryptInfoA);
                return;
            }
            Context context = this.c;
            Integer numC = bVarA.c();
            if (numC == null) {
                Intrinsics.throwNpe();
            }
            String localResString = ContextKt.getLocalResString(context, numC.intValue(), new Object[0]);
            FinAppConfig finAppConfig = this.d;
            if (finAppConfig != null) {
                localResString = u.b(localResString, finAppConfig.getAppletText());
            }
            FinCallback finCallback = this.b;
            Integer numB = bVarA.b();
            finCallback.onError(numB != null ? numB.intValue() : Error.ErrorCodeUnknown, localResString);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$e */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    public static final class e extends FinSimpleCallback<Uri> {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ FinCallback c;
        final /* synthetic */ Context d;
        final /* synthetic */ Ref.ObjectRef e;

        e(Ref.ObjectRef objectRef, FinCallback finCallback, Context context, Ref.ObjectRef objectRef2) {
            this.b = objectRef;
            this.c = finCallback;
            this.d = context;
            this.e = objectRef2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Uri result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.b.element = result.getQueryParameter("info");
            String str = (String) this.b.element;
            if (str == null || StringsKt.isBlank(str)) {
                this.c.onError(Error.ErrorCodeEncryptAppInfoEmpty, ContextKt.getLocalResString(this.d, R.string.fin_applet_app_encrypt_info_is_empty, new Object[0]));
            } else {
                FinCallback finCallback = this.c;
                String str2 = (String) this.b.element;
                if (str2 == null) {
                    Intrinsics.throwNpe();
                }
                finCallback.onSuccess(new StartAppletDecryptRequest(str2));
            }
            List listC = FinAppletInfoDecryptor.this.c();
            Future future = (Future) this.e.element;
            if (listC == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            TypeIntrinsics.asMutableCollection(listC).remove(future);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.c.onError(i, str);
            List listC = FinAppletInfoDecryptor.this.c();
            Future future = (Future) this.e.element;
            if (listC == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            TypeIntrinsics.asMutableCollection(listC).remove(future);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppletInfoDecryptor>, Unit> {
        final /* synthetic */ Uri c;
        final /* synthetic */ Context d;
        final /* synthetic */ FinCallback e;
        final /* synthetic */ List f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$a */
        /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
        static final class a extends Lambda implements Function1<Context, Unit> {
            a() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                f fVar = f.this;
                fVar.e.onError(Error.ErrorCodeQRApiServerMismatched, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_qr_apiserver_mismatched, new Object[0]));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$b */
        /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
        static final class b extends Lambda implements Function1<Context, Unit> {
            b() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                f fVar = f.this;
                fVar.e.onError(Error.ErrorCodeQRCodeInvalid, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_qr_invalid, new Object[0]));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$c */
        /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
        static final class c extends Lambda implements Function1<Context, Unit> {
            c() {
                super(1);
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                f fVar = f.this;
                fVar.e.onError(Error.ErrorCodeQRCodeInvalid, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_qr_invalid, new Object[0]));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d */
        /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/main/FinAppletInfoDecryptor$requestAppletUriAsync$request$1$3", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class d implements com.finogeeks.lib.applet.f.c.f {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d$a */
            /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
            static final class a extends Lambda implements Function1<Context, Unit> {
                a() {
                    super(1);
                }

                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    f fVar = f.this;
                    fVar.e.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d$b */
            /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
            static final class b extends Lambda implements Function1<Context, Unit> {
                b() {
                    super(1);
                }

                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    f fVar = f.this;
                    fVar.e.onError(Error.ErrorCodeResponseDataInvalid, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_response_data_invalid, new Object[0]));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d$c */
            /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
            static final class c extends Lambda implements Function1<Context, Unit> {
                c() {
                    super(1);
                }

                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    f fVar = f.this;
                    fVar.e.onError(Error.ErrorCodeResponseDataInvalid, ContextKt.getLocalResString(fVar.d, R.string.fin_applet_error_code_response_data_invalid, new Object[0]));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
            static final class C0111d extends Lambda implements Function1<Context, Unit> {
                final /* synthetic */ Ref.ObjectRef c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0111d(Ref.ObjectRef objectRef) {
                    super(1);
                    this.c = objectRef;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    f.this.e.onSuccess((Uri) this.c.element);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$f$d$e */
            /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
            static final class e extends Lambda implements Function1<Context, Unit> {
                final /* synthetic */ ApiError c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(ApiError apiError) {
                    super(1);
                    this.c = apiError;
                }

                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    f fVar = f.this;
                    fVar.e.onError(this.c.getErrorLocalCode(fVar.d), this.c.getErrorMsg(f.this.d));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            d() {
            }

            @Override // com.finogeeks.lib.applet.f.c.f
            public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e2) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(e2, "e");
                com.finogeeks.lib.applet.modules.ext.d.a(f.this.d, new a());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v11, types: [T, android.net.Uri] */
            /* JADX WARN: Type inference failed for: r2v21, types: [T, android.net.Uri] */
            @Override // com.finogeeks.lib.applet.f.c.f
            public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                String strOptString;
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (!response.s()) {
                    com.finogeeks.lib.applet.modules.ext.d.a(f.this.d, new e(ApiError.INSTANCE.convert(response)));
                    return;
                }
                d0 d0VarA = response.a();
                String strA = null;
                try {
                    jSONObject = new JSONObject(u.g(d0VarA != null ? d0VarA.r() : null));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && (strOptString = jSONObjectOptJSONObject.optString(ImagesContract.URL)) != null) {
                    strA = FinAppletInfoDecryptor.this.a(strOptString);
                }
                String strG = u.g(strA);
                if (strG.length() == 0) {
                    com.finogeeks.lib.applet.modules.ext.d.a(f.this.d, new b());
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = Uri.parse(strG);
                Uri openUri = (Uri) objectRef.element;
                Intrinsics.checkExpressionValueIsNotNull(openUri, "openUri");
                String fragment = openUri.getFragment();
                if (fragment != null && !StringsKt.isBlank(fragment)) {
                    objectRef.element = Uri.parse(fragment);
                }
                if (((Uri) objectRef.element) == null) {
                    com.finogeeks.lib.applet.modules.ext.d.a(f.this.d, new c());
                } else {
                    com.finogeeks.lib.applet.modules.ext.d.a(f.this.d, new C0111d(objectRef));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Uri uri, Context context, FinCallback finCallback, List list) {
            super(1);
            this.c = uri;
            this.d = context;
            this.e = finCallback;
            this.f = list;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppletInfoDecryptor> receiver) {
            Object next;
            List listSplit$default;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String host = this.c.getHost();
            if (host == null) {
                host = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(host, "originalUri.host ?: \"\"");
            if (StringsKt.isBlank(host)) {
                com.finogeeks.lib.applet.modules.ext.d.a(this.d, new b());
                return;
            }
            String path = this.c.getPath();
            String upperCase = null;
            String str = (path == null || (listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.lastOrNull(listSplit$default);
            if (str == null || StringsKt.isBlank(str)) {
                com.finogeeks.lib.applet.modules.ext.d.a(this.d, new c());
                return;
            }
            List list = this.f;
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default((CharSequence) ((FinStoreConfig) next).getApiServer(), (CharSequence) host, false, 2, (Object) null));
                FinStoreConfig finStoreConfig = (FinStoreConfig) next;
                if (finStoreConfig != null) {
                    String sdkSecret = finStoreConfig.getSdkSecret();
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str2 = "infoid=" + str + "&timestamp=" + jCurrentTimeMillis + "&uuid=" + string + "&secret=" + sdkSecret;
                    String cryptType = finStoreConfig.getCryptType();
                    String strMessageDigestBySM = (cryptType.hashCode() == 2650 && cryptType.equals(FinAppConfig.ENCRYPTION_TYPE_SM)) ? FinClipSDKCoreUtil.b.a().messageDigestBySM(str2) : b0.a(str2);
                    if (strMessageDigestBySM != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                        if (strMessageDigestBySM == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        upperCase = strMessageDigestBySM.toUpperCase(locale);
                        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    }
                    FinAppletInfoDecryptor.this.b().a(t.a(new a0.a(), finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), cryptType).a(new URL(this.c + "?uuid=" + string + "&timestamp=" + jCurrentTimeMillis + "&sign=" + upperCase)).a()).a(new d());
                    return;
                }
            }
            com.finogeeks.lib.applet.modules.ext.d.a(this.d, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppletInfoDecryptor> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.c$g */
    /* JADX INFO: compiled from: FinAppletInfoDecryptor.kt */
    static final class g extends Lambda implements Function0<List<Future<Unit>>> {
        public static final g b = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Future<Unit>> invoke() {
            return new ArrayList();
        }
    }

    static {
        new a(null);
    }

    public FinAppletInfoDecryptor(FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        this.a = LazyKt.lazy(new c(finAppConfig));
        this.b = LazyKt.lazy(g.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x b() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (x) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Future<Unit>> c() {
        Lazy lazy = this.b;
        KProperty kProperty = c[1];
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        return StringsKt.replace$default(StringsKt.replaceFirst$default(str, "#", "%23", false, 4, (Object) null), "+", "%2B", false, 4, (Object) null);
    }

    private final Future<Unit> a(Context context, Uri uri, List<FinStoreConfig> list, FinCallback<Uri> finCallback) {
        Future<Unit> futureA = com.finogeeks.lib.applet.modules.ext.d.a(this, null, new f(uri, context, finCallback, list), 1, null);
        c().add(futureA);
        return futureA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.concurrent.Future] */
    public final void a(Context context, String qrCode, List<FinStoreConfig> list, FinCallback<StartAppletDecryptRequest> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (!StringsKt.contains$default((CharSequence) qrCode, (CharSequence) "/runtime/applet/", false, 2, (Object) null)) {
            callback.onError(Error.ErrorCodeQRCodeInvalid, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_qr_invalid, new Object[0]));
            return;
        }
        if (!URLUtil.isNetworkUrl(qrCode)) {
            callback.onError(Error.ErrorCodeQRCodeInvalid, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_qr_invalid, new Object[0]));
            return;
        }
        Uri uri = Uri.parse(a(qrCode));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = uri.getQueryParameter("info");
        String str = (String) objectRef.element;
        if (str == null || StringsKt.isBlank(str)) {
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = null;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            objectRef2.element = a(context, uri, list, new e(objectRef, callback, context, objectRef2));
            return;
        }
        String str2 = (String) objectRef.element;
        if (str2 == null) {
            Intrinsics.throwNpe();
        }
        callback.onSuccess(new StartAppletDecryptRequest(str2));
    }

    public final void a(Context context, FinAppConfig finAppConfig, String qrCode, FinCallback<StartAppletDecryptInfo> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(context, qrCode, finAppConfig != null ? finAppConfig.getFinStoreConfigs() : null, new d(callback, context, finAppConfig));
    }

    public final b a(StartAppletDecryptRequest startAppletDecryptRequest) {
        StartAppletDecryptInfo startAppletDecryptInfo;
        Intrinsics.checkParameterIsNotNull(startAppletDecryptRequest, "startAppletDecryptRequest");
        String info = startAppletDecryptRequest.getInfo();
        FLog.d$default("FinAppletInfoDecryptor", "decryptStartAppletDecryptInfo requestInfo:" + info, null, 4, null);
        if (info.length() == 0) {
            return new b(null, Integer.valueOf(R.string.fin_applet_app_encrypt_info_is_empty), Integer.valueOf(Error.ErrorCodeEncryptAppInfoEmpty));
        }
        String strDecodeContentByAES = FinClipSDKCoreUtil.b.a().decodeContentByAES(info);
        FLog.d$default("FinAppletInfoDecryptor", "decryptStartAppletDecryptInfo decodedInfo:" + strDecodeContentByAES, null, 4, null);
        if (strDecodeContentByAES == null || StringsKt.isBlank(strDecodeContentByAES)) {
            return new b(null, Integer.valueOf(R.string.fin_applet_decrypt_app_info_is_empty), Integer.valueOf(Error.ErrorCodeDecryptAppInfoEmpty));
        }
        try {
            startAppletDecryptInfo = (StartAppletDecryptInfo) CommonKt.getGSon().fromJson(strDecodeContentByAES, StartAppletDecryptInfo.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            startAppletDecryptInfo = null;
        }
        if (startAppletDecryptInfo == null) {
            return new b(null, Integer.valueOf(R.string.fin_applet_app_data_error), Integer.valueOf(Error.ErrorCodeAppInfoTypeNoMatch));
        }
        return new b(startAppletDecryptInfo, null, null);
    }

    public final void a() {
        Iterator<T> it = c().iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        c().clear();
    }
}
