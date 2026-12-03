package com.finogeeks.lib.applet.i.framework;

import android.app.Application;
import android.content.Context;
import android.webkit.URLUtil;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.DecryptInfo;
import com.finogeeks.lib.applet.p012rest.model.EncryptInfo;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.rest.request.FinRequestManager;
import com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchFrameworkInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FrameworkManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001YB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJP\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0097\u0001\u0010'\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u000e2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010#2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u0099\u0001\u0010-\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\b-\u0010.J_\u00101\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u001c2\u0006\u00100\u001a\u00020\u001c2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010#2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\b1\u00102JG\u00106\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\b6\u00107J?\u00108\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010%¢\u0006\u0004\b:\u0010;J\u0099\u0001\u0010:\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u000e2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010#2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010%H\u0002¢\u0006\u0004\b:\u0010<J \u0001\u0010:\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000e2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0001\u0018\u00010#2!\u0010?\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00150\u001126\u0010C\u001a2\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(A\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0004\b:\u0010DJ\u0015\u0010E\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bE\u0010FJs\u0010H\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u00105\u001a\u0004\u0018\u00010\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bH\u0010IJ?\u0010L\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010K\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\bL\u0010MJ?\u0010N\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010K\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%H\u0002¢\u0006\u0004\bN\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR#\u0010V\u001a\n Q*\u0004\u0018\u00010P0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010X¨\u0006Z"}, d2 = {"Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "", "isStreamLoad", "needTransitionAppletState", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "needUpdate", "", "onComplete", "checkFrameworkNeedUpdate", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;ZZLkotlin/jvm/functions/Function1;)V", "", TypedValues.TransitionType.S_FROM, "isLocalInterfaceApplet", "", "appletId", "appletVersion", "appletSequence", "appletType", "isGrayVersion", "organId", "", "extraData", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "callback", "checkUpdateFramework", "(ILcom/finogeeks/lib/applet/client/FinStoreConfig;ZLcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/util/Map;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", ImagesContract.URL, "Lcom/finogeeks/lib/applet/rest/request/FinRequest;", "", "finRequest", "downloadAndUnzipFramework", "(ILcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZZLcom/finogeeks/lib/applet/rest/request/FinRequest;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "appType", "appId", "downloadAndUnzipLocalInterfaceFramework", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "response", "frameworkVersion", "downloadAndUnzipStreamFramework", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;Ljava/lang/String;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "downloadAndUnzipZipFramework", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "getFramework", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "(ILcom/finogeeks/lib/applet/client/FinStoreConfig;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "onSuccess", "Lkotlin/Function2;", "failureInfo", "errorCode", "onFailure", "(ILcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/client/FinStoreConfig;ZLjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "preloadFramework", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;)V", "desc", "recordAccessExceptionEvent", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Ljava/io/File;", "archiveFile", "unzipFrameworkSync", "(Lcom/finogeeks/lib/applet/client/FinStoreConfig;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Ljava/io/File;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "unzipFtpkgFrameworkSync", "Landroid/app/Application;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "client$delegate", "Lkotlin/Lazy;", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FrameworkManager {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FrameworkManager.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};

    @Deprecated
    public static final a f = new a(null);
    private final Lazy a;
    private final Application b;
    private final FinAppConfig c;
    private final IFinAppletEventCallback d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$a */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$b */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FrameworkManager>, Unit> {
        final /* synthetic */ FinStoreConfig c;
        final /* synthetic */ FrameworkInfo d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$b$a */
        /* JADX INFO: compiled from: FrameworkManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"checkNeedUpdate", "", "archiveFile", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<File, Unit> {
            final /* synthetic */ String c;
            final /* synthetic */ String d;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FrameworkManager.kt */
            public static final class C0091a extends FinSimpleCallback {
                C0091a() {
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Void r2) {
                    b.this.e.invoke(false);
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int i, String str) {
                    b.this.e.invoke(true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, String str2) {
                super(1);
                this.c = str;
                this.d = str2;
            }

            public final void a(File file) {
                if (c1.p(FrameworkManager.this.b, this.c, this.d)) {
                    b.this.e.invoke(false);
                    return;
                }
                if (b.this.f) {
                    a unused = FrameworkManager.f;
                    FLog.d$default("FrameworkManager", "checkFrameworkNeedUpdate stream framework not exists", null, 4, null);
                    b.this.e.invoke(true);
                    return;
                }
                a unused2 = FrameworkManager.f;
                FLog.d$default("FrameworkManager", "checkFrameworkNeedUpdate zip framework not exists, unzip...", null, 4, null);
                b bVar = b.this;
                FrameworkManager frameworkManager = FrameworkManager.this;
                FinStoreConfig finStoreConfig = bVar.c;
                FrameworkInfo frameworkInfo = bVar.d;
                if (file == null) {
                    Intrinsics.throwNpe();
                }
                frameworkManager.a(finStoreConfig, frameworkInfo, file, b.this.g, new C0091a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(File file) {
                a(file);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, Function1 function1, boolean z, boolean z2) {
            super(1);
            this.c = finStoreConfig;
            this.d = frameworkInfo;
            this.e = function1;
            this.f = z;
            this.g = z2;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<FrameworkManager> receiver) {
            String ftpkgSha256;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String storeName = this.c.getStoreName();
            String version = this.d.getVersion();
            String downMd5 = this.d.getDownMd5();
            a unused = FrameworkManager.f;
            FLog.d$default("FrameworkManager", "checkFrameworkNeedUpdate:" + version, null, 4, null);
            a aVar = new a(storeName, version);
            if (this.f) {
                String ftpkgUrl = this.d.getFtpkgUrl();
                if (ftpkgUrl == null || StringsKt.isBlank(ftpkgUrl)) {
                    ftpkgSha256 = "";
                } else {
                    ftpkgSha256 = this.d.getFtpkgSha256();
                    if (ftpkgSha256 == null) {
                        Intrinsics.throwNpe();
                    }
                }
                File fileJ = c1.j(FrameworkManager.this.b, storeName);
                if (fileJ != null && fileJ.exists()) {
                    try {
                        FrameworkInfo frameworkInfo = (FrameworkInfo) CommonKt.getGSon().fromJson(FilesKt.readText$default(fileJ, null, 1, null), FrameworkInfo.class);
                        if (frameworkInfo != null && (Intrinsics.areEqual(ftpkgSha256, frameworkInfo.getFtpkgSha256()) || Intrinsics.areEqual(downMd5, frameworkInfo.getDownMd5()))) {
                            aVar.a(null);
                            return;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                this.e.invoke(true);
                return;
            }
            File[] fileArrListFiles = c1.e(FrameworkManager.this.b, storeName).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File framework : fileArrListFiles) {
                    FrameworkUtils frameworkUtils = FrameworkUtils.a;
                    Intrinsics.checkExpressionValueIsNotNull(framework, "framework");
                    String name = framework.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "framework.name");
                    if (frameworkUtils.a(name, version)) {
                        if (downMd5.length() == 0) {
                            a unused2 = FrameworkManager.f;
                            FLog.d$default("FrameworkManager", "downMd5 is empty, no need to check md5", null, 4, null);
                            aVar.a(framework);
                            return;
                        } else if (Intrinsics.areEqual(s.c(framework), downMd5)) {
                            a unused3 = FrameworkManager.f;
                            FLog.d$default("FrameworkManager", "A framework with the same version already exists!", null, 4, null);
                            aVar.a(framework);
                            return;
                        } else {
                            a unused4 = FrameworkManager.f;
                            FLog.e$default("FrameworkManager", "A framework with the same version md5 check failed", null, 4, null);
                            this.e.invoke(true);
                            return;
                        }
                    }
                }
            }
            this.e.invoke(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FrameworkManager> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$c */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "needUpdated", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ FrameworkInfo d;
        final /* synthetic */ String e;
        final /* synthetic */ FinStoreConfig f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;
        final /* synthetic */ String i;
        final /* synthetic */ Ref.BooleanRef j;
        final /* synthetic */ boolean k;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ Map n;
        final /* synthetic */ int o;
        final /* synthetic */ String p;
        final /* synthetic */ Integer q;
        final /* synthetic */ Boolean r;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$c$a */
        /* JADX INFO: compiled from: FrameworkManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ com.finogeeks.lib.applet.rest.request.a c;
            final /* synthetic */ Ref.ObjectRef d;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FrameworkManager.kt */
            public static final class C0092a extends FinSimpleCallback {
                C0092a() {
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Void r8) {
                    FinRequestManager.a(FinRequestManager.c, a.this.c, r8, 0L, 4, null);
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int i, String str) {
                    FinRequestManager.a(FinRequestManager.c, i, u.g(str), a.this.c, null, 8, null);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$c$a$b */
            /* JADX INFO: compiled from: FrameworkManager.kt */
            public static final class b extends FinSimpleCallback {
                b() {
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Void r8) {
                    FinRequestManager.a(FinRequestManager.c, a.this.c, r8, 0L, 4, null);
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int i, String str) {
                    FinRequestManager.a(FinRequestManager.c, i, u.g(str), a.this.c, null, 8, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(com.finogeeks.lib.applet.rest.request.a aVar, Ref.ObjectRef objectRef) {
                super(0);
                this.c = aVar;
                this.d = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                c cVar = c.this;
                if (cVar.k) {
                    FrameworkManager.this.a(cVar.f, cVar.d, cVar.l, cVar.m, (Map<String, ? extends Object>) cVar.n, cVar.h, new C0092a());
                } else {
                    FrameworkManager.this.a(cVar.o, cVar.f, cVar.d, (String) this.d.element, cVar.m, cVar.p, cVar.q, cVar.l, cVar.r, cVar.i, cVar.j.element, cVar.h, this.c, new b());
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$c$b */
        /* JADX INFO: compiled from: FrameworkManager.kt */
        public static final class b extends FinSimpleCallback {
            b() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r4) {
                a unused = FrameworkManager.f;
                FLog.d$default("FrameworkManager", "downloadFramework onSuccess", null, 4, null);
                c cVar = c.this;
                FinSimpleCallback finSimpleCallback = cVar.c;
                if (finSimpleCallback != null) {
                    finSimpleCallback.onSuccess(cVar.d);
                }
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                a unused = FrameworkManager.f;
                FLog.e$default("FrameworkManager", "downloadFramework onError code:" + i + " error:" + str, null, 4, null);
                c cVar = c.this;
                FinSimpleCallback finSimpleCallback = cVar.c;
                if (finSimpleCallback != null) {
                    if (str == null) {
                        str = ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]);
                    }
                    finSimpleCallback.onError(i, str);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinSimpleCallback finSimpleCallback, FrameworkInfo frameworkInfo, String str, FinStoreConfig finStoreConfig, String str2, boolean z, String str3, Ref.BooleanRef booleanRef, boolean z2, String str4, String str5, Map map, int i, String str6, Integer num, Boolean bool) {
            super(1);
            this.c = finSimpleCallback;
            this.d = frameworkInfo;
            this.e = str;
            this.f = finStoreConfig;
            this.g = str2;
            this.h = z;
            this.i = str3;
            this.j = booleanRef;
            this.k = z2;
            this.l = str4;
            this.m = str5;
            this.n = map;
            this.o = i;
            this.p = str6;
            this.q = num;
            this.r = bool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
        public final void a(boolean z) {
            if (!z) {
                FinSimpleCallback finSimpleCallback = this.c;
                if (finSimpleCallback != null) {
                    finSimpleCallback.onSuccess(this.d);
                    return;
                }
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = this.d.getDownUrl();
            String str = this.e;
            if (str != null && !StringsKt.isBlank(str)) {
                objectRef.element = this.e;
            }
            if (!URLUtil.isNetworkUrl((String) objectRef.element)) {
                objectRef.element = this.f.getApiServer() + ((String) objectRef.element);
            }
            if (StringsKt.isBlank((String) objectRef.element)) {
                FinSimpleCallback finSimpleCallback2 = this.c;
                if (finSimpleCallback2 != null) {
                    finSimpleCallback2.onError(Error.ErrorCodeFrameworkLinkInvalid, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_link_invalid, new Object[0]));
                    return;
                }
                return;
            }
            FrameworkUtils frameworkUtils = FrameworkUtils.a;
            Application application = FrameworkManager.this.b;
            String storeName = this.g;
            Intrinsics.checkExpressionValueIsNotNull(storeName, "storeName");
            frameworkUtils.a(application, storeName, this.d.getVersion());
            IFinAppletEventCallback iFinAppletEventCallback = FrameworkManager.this.d;
            if (iFinAppletEventCallback != null) {
                IFinAppletEventCallback.a.a(iFinAppletEventCallback, "download_framework_start", this.h, null, 4, null);
            }
            a0 request = t.a(new a0.a(), this.f.getSdkKey(), this.f.getFingerprint(), this.f.getCryptType()).a("organId", u.g(this.i)).b((String) objectRef.element).a();
            StringBuilder sb = new StringBuilder();
            sb.append(this.g);
            sb.append(this.j.element ? u.g(this.d.getFtpkgSha256()) : this.d.getDownMd5());
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(request, "request");
            com.finogeeks.lib.applet.rest.request.a<?> aVar = new com.finogeeks.lib.applet.rest.request.a<>(string, request, new b());
            FinRequestManager.c.a(aVar, new a(aVar, objectRef));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$d */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    static final class d extends Lambda implements Function0<x> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            x.b bVarD = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            return t.b(t.a(bVarD, FrameworkManager.this.c.isDebugMode(), null, 2, null)).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$e */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    public static final class e implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ FinStoreConfig b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ FrameworkInfo e;
        final /* synthetic */ boolean f;
        final /* synthetic */ FinSimpleCallback g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ Integer j;
        final /* synthetic */ String k;
        final /* synthetic */ Boolean l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ int o;

        e(FinStoreConfig finStoreConfig, boolean z, String str, FrameworkInfo frameworkInfo, boolean z2, FinSimpleCallback finSimpleCallback, String str2, String str3, Integer num, String str4, Boolean bool, String str5, String str6, int i) {
            this.b = finStoreConfig;
            this.c = z;
            this.d = str;
            this.e = frameworkInfo;
            this.f = z2;
            this.g = finSimpleCallback;
            this.h = str2;
            this.i = str3;
            this.j = num;
            this.k = str4;
            this.l = bool;
            this.m = str5;
            this.n = str6;
            this.o = i;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            String strG = u.g(e.getMessage());
            a unused = FrameworkManager.f;
            FLog.d("FrameworkManager", "downloadAndUnzipFramework error", e);
            this.g.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
            FrameworkManager.this.a(this.b, this.h, this.i, this.j, this.k, this.l, this.d, this.m, this.n, strG, this.o);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            a unused = FrameworkManager.f;
            FLog.d$default("FrameworkManager", "downloadAndUnzipFramework statusCode:" + iD, null, 4, null);
            if (iD != 200) {
                ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(ApiError.INSTANCE.convert(response), Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]), FrameworkManager.this.b, 0, 8, null);
                String errorMsg = apiErrorTranslateSpecificError$default.getErrorMsg(FrameworkManager.this.b);
                a unused2 = FrameworkManager.f;
                FLog.e$default("FrameworkManager", "downloadAndUnzipFramework " + apiErrorTranslateSpecificError$default.getErrorMsg(FrameworkManager.this.b), null, 4, null);
                this.g.onError(apiErrorTranslateSpecificError$default.getErrorLocalCode(FrameworkManager.this.b), errorMsg);
                FrameworkManager.this.a(this.b, this.h, this.i, this.j, this.k, this.l, this.d, this.m, this.n, errorMsg, this.o);
                return;
            }
            String storeName = this.b.getStoreName();
            String strM = this.c ? c1.m(FrameworkManager.this.b, storeName, this.d) : c1.b((Context) FrameworkManager.this.b, storeName, this.e.getVersion(), Integer.valueOf(this.e.getSequence()), (Boolean) false);
            Intrinsics.checkExpressionValueIsNotNull(strM, "if (isStreamLoad) {\n    …                        }");
            if (strM == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strIntern = strM.intern();
            Intrinsics.checkExpressionValueIsNotNull(strIntern, "(this as java.lang.String).intern()");
            synchronized (strIntern) {
                if (this.c) {
                    FrameworkManager.this.a(this.b, this.e, response, this.d, this.f, this.g);
                } else {
                    FrameworkManager.this.a(this.b, this.e, response, this.f, this.g);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$f */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    public static final class f extends FinSimpleCallback<String> {
        final /* synthetic */ File b;
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ String d;
        final /* synthetic */ FrameworkInfo e;
        final /* synthetic */ FinStoreConfig f;
        final /* synthetic */ boolean g;

        f(File file, FinSimpleCallback finSimpleCallback, String str, FrameworkInfo frameworkInfo, FinStoreConfig finStoreConfig, boolean z) {
            this.b = file;
            this.c = finSimpleCallback;
            this.d = str;
            this.e = frameworkInfo;
            this.f = finStoreConfig;
            this.g = z;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) throws Throwable {
            if (this.b.length() <= 0) {
                a unused = FrameworkManager.f;
                FLog.e$default("FrameworkManager", "downloadAndUnzipLocalInterfaceFramework fail! length:" + this.b.length(), null, 4, null);
                this.b.delete();
                this.c.onError(Error.ErrorCodeFileNotExist, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fat_file_not_exist, new Object[0]));
                return;
            }
            if (this.d.length() > 0) {
                String strC = s.c(this.b);
                if (!Intrinsics.areEqual(strC, this.d)) {
                    a unused2 = FrameworkManager.f;
                    FLog.e$default("FrameworkManager", "downloadAndUnzipLocalInterfaceFramework fail! archiveFileMd5:" + strC + " downMd5:" + this.d, null, 4, null);
                    this.b.delete();
                    this.c.onError(Error.ErrorCodeFrameworkCheckMd5Failed, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_md5_failed, new Object[0]));
                    return;
                }
            }
            this.e.setPassword(str);
            FrameworkManager frameworkManager = FrameworkManager.this;
            FinStoreConfig finStoreConfig = this.f;
            FrameworkInfo frameworkInfo = this.e;
            File file = this.b;
            if (file == null) {
                Intrinsics.throwNpe();
            }
            frameworkManager.a(finStoreConfig, frameworkInfo, file, this.g, this.c);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            a unused = FrameworkManager.f;
            FLog.d$default("FrameworkManager", "downloadAndUnzipLocalInterfaceFramework fail code:" + i + " error:" + str, null, 4, null);
            this.b.delete();
            this.c.onError(i, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$g */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ FinSimpleCallback d;
        final /* synthetic */ FrameworkInfo e;
        final /* synthetic */ boolean f;
        final /* synthetic */ FinStoreConfig g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref.ObjectRef objectRef, FinSimpleCallback finSimpleCallback, FrameworkInfo frameworkInfo, boolean z, FinStoreConfig finStoreConfig) {
            super(0);
            this.c = objectRef;
            this.d = finSimpleCallback;
            this.e = frameworkInfo;
            this.f = z;
            this.g = finStoreConfig;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Throwable {
            File file = (File) this.c.element;
            if (file != null) {
                if (file == null) {
                    Intrinsics.throwNpe();
                }
                if (file.length() > 0) {
                    if (this.e.getDownMd5().length() > 0) {
                        String strC = s.c((File) this.c.element);
                        if (!Intrinsics.areEqual(strC, this.e.getDownMd5())) {
                            a unused = FrameworkManager.f;
                            FLog.e$default("FrameworkManager", "downloadAndUnzipFramework fail! archiveFileMd5:" + strC + " downMd5:" + this.e.getDownMd5(), null, 4, null);
                            File file2 = (File) this.c.element;
                            if (file2 != null) {
                                file2.delete();
                            }
                            this.d.onError(Error.ErrorCodeFrameworkCheckMd5Failed, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_md5_failed, new Object[0]));
                            return;
                        }
                    }
                    IFinAppletEventCallback iFinAppletEventCallback = FrameworkManager.this.d;
                    if (iFinAppletEventCallback != null) {
                        boolean z = this.f;
                        File file3 = (File) this.c.element;
                        if (file3 == null) {
                            Intrinsics.throwNpe();
                        }
                        iFinAppletEventCallback.a("download_framework_done", z, MapsKt.mapOf(TuplesKt.to("packageSize", Long.valueOf(file3.length()))));
                    }
                    FrameworkManager frameworkManager = FrameworkManager.this;
                    FinStoreConfig finStoreConfig = this.g;
                    FrameworkInfo frameworkInfo = this.e;
                    File file4 = (File) this.c.element;
                    if (file4 == null) {
                        Intrinsics.throwNpe();
                    }
                    frameworkManager.a(finStoreConfig, frameworkInfo, file4, this.f, this.d);
                    return;
                }
            }
            a unused2 = FrameworkManager.f;
            StringBuilder sb = new StringBuilder("downloadAndUnzipFramework fail! length:");
            File file5 = (File) this.c.element;
            sb.append(file5 != null ? Long.valueOf(file5.length()) : null);
            FLog.e$default("FrameworkManager", sb.toString(), null, 4, null);
            File file6 = (File) this.c.element;
            if (file6 != null) {
                file6.delete();
            }
            this.d.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$h */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class h implements com.finogeeks.lib.applet.f.e.d<ApiResponse<EncryptInfo<FrameworkInfo>>> {
        final /* synthetic */ boolean b;
        final /* synthetic */ FinStoreConfig c;
        final /* synthetic */ String d;
        final /* synthetic */ k e;
        final /* synthetic */ FinSimpleCallback f;
        final /* synthetic */ l g;

        public h(boolean z, FinStoreConfig finStoreConfig, String str, k kVar, FinSimpleCallback finSimpleCallback, l lVar) {
            this.b = z;
            this.c = finStoreConfig;
            this.d = str;
            this.e = kVar;
            this.f = finSimpleCallback;
            this.g = lVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<FrameworkInfo>>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.g.a(t, null, true);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<FrameworkInfo>>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<EncryptInfo<FrameworkInfo>>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.d()) {
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                this.g.a(new Throwable(errorMsg), apiErrorConvert, true);
                return;
            }
            ApiResponse<EncryptInfo<FrameworkInfo>> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.EncryptInfo<com.finogeeks.lib.applet.rest.model.FrameworkInfo>>");
            }
            ApiResponse<EncryptInfo<FrameworkInfo>> apiResponse = apiResponseA;
            IFinAppletEventCallback iFinAppletEventCallback = FrameworkManager.this.d;
            if (iFinAppletEventCallback != null) {
                IFinAppletEventCallback.a.a(iFinAppletEventCallback, "get_framework_info_done", this.b, null, 4, null);
            }
            EncryptInfo<FrameworkInfo> data = apiResponse.getData();
            DecryptInfo<FrameworkInfo> decryptInfo = data != null ? data.decryptInfo(this.c.getSdkSecret(), FrameworkInfo.class) : null;
            if (Intrinsics.areEqual(decryptInfo != null ? decryptInfo.getUuid() : null, this.d)) {
                this.e.a(decryptInfo.getData());
                return;
            }
            FinSimpleCallback finSimpleCallback = this.f;
            if (finSimpleCallback != null) {
                finSimpleCallback.onError(Error.ErrorCodeGetFrameworkInfoDecryptFail, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_error_code_framework_info_decrypt_failed, new Object[0]));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$i */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class i implements com.finogeeks.lib.applet.f.e.d<ApiResponse<FrameworkInfo>> {
        final /* synthetic */ boolean b;
        final /* synthetic */ k c;
        final /* synthetic */ l d;

        public i(boolean z, k kVar, l lVar) {
            this.b = z;
            this.c = kVar;
            this.d = lVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FrameworkInfo>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            this.d.a(t, null, false);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FrameworkInfo>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<FrameworkInfo>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<FrameworkInfo> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.FrameworkInfo>");
                }
                ApiResponse<FrameworkInfo> apiResponse = apiResponseA;
                IFinAppletEventCallback iFinAppletEventCallback = FrameworkManager.this.d;
                if (iFinAppletEventCallback != null) {
                    IFinAppletEventCallback.a.a(iFinAppletEventCallback, "get_framework_info_done", this.b, null, 4, null);
                }
                this.c.a(apiResponse.getData());
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            this.d.a(new Throwable(errorMsg), apiErrorConvert, false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$j */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    public static final class j extends FinSimpleCallback<FrameworkInfo> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Function2 b;

        j(Function1 function1, Function2 function2) {
            this.a = function1;
            this.b = function2;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.b.invoke(u.g(str), Integer.valueOf(i));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(FrameworkInfo result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.a.invoke(result);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$k */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    static final class k extends Lambda implements Function1<FrameworkInfo, Unit> {
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ int d;
        final /* synthetic */ FinStoreConfig e;
        final /* synthetic */ boolean f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ Integer i;
        final /* synthetic */ String j;
        final /* synthetic */ Boolean k;
        final /* synthetic */ String l;
        final /* synthetic */ boolean m;
        final /* synthetic */ Map n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(FinSimpleCallback finSimpleCallback, int i, FinStoreConfig finStoreConfig, boolean z, String str, String str2, Integer num, String str3, Boolean bool, String str4, boolean z2, Map map) {
            super(1);
            this.c = finSimpleCallback;
            this.d = i;
            this.e = finStoreConfig;
            this.f = z;
            this.g = str;
            this.h = str2;
            this.i = num;
            this.j = str3;
            this.k = bool;
            this.l = str4;
            this.m = z2;
            this.n = map;
        }

        public final void a(FrameworkInfo frameworkInfo) {
            String ftpkgUrl;
            if (frameworkInfo == null || StringsKt.isBlank(frameworkInfo.getVersion())) {
                FinSimpleCallback finSimpleCallback = this.c;
                if (finSimpleCallback != null) {
                    finSimpleCallback.onError(Error.ErrorCodeFrameworkVersionInvalid, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_version_invalid, new Object[0]));
                    return;
                }
                return;
            }
            if (!StringsKt.isBlank(frameworkInfo.getDownUrl()) || ((ftpkgUrl = frameworkInfo.getFtpkgUrl()) != null && !StringsKt.isBlank(ftpkgUrl))) {
                FrameworkManager.this.a(this.d, this.e, this.f, frameworkInfo, this.g, this.h, this.i, this.j, this.k, this.l, this.m, (Map<String, ? extends Object>) this.n, (FinSimpleCallback<FrameworkInfo>) this.c);
                return;
            }
            FinSimpleCallback finSimpleCallback2 = this.c;
            if (finSimpleCallback2 != null) {
                finSimpleCallback2.onError(Error.ErrorCodeFrameworkLinkInvalid, ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_link_invalid, new Object[0]));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
            a(frameworkInfo);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$l */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    static final class l extends Lambda implements Function3<Throwable, ApiError, Boolean, Unit> {
        final /* synthetic */ FinSimpleCallback c;
        final /* synthetic */ FinStoreConfig d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ Integer g;
        final /* synthetic */ String h;
        final /* synthetic */ Boolean i;
        final /* synthetic */ String j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(FinSimpleCallback finSimpleCallback, FinStoreConfig finStoreConfig, String str, String str2, Integer num, String str3, Boolean bool, String str4, String str5, String str6, int i) {
            super(3);
            this.c = finSimpleCallback;
            this.d = finStoreConfig;
            this.e = str;
            this.f = str2;
            this.g = num;
            this.h = str3;
            this.i = bool;
            this.j = str4;
            this.k = str5;
            this.l = str6;
            this.m = i;
        }

        public final void a(Throwable throwable, ApiError apiError, boolean z) {
            Intrinsics.checkParameterIsNotNull(throwable, "throwable");
            a unused = FrameworkManager.f;
            FLog.e("FrameworkManager", "getFramework error", throwable);
            FinSimpleCallback finSimpleCallback = this.c;
            if (finSimpleCallback != null) {
                String localResString = ContextKt.getLocalResString(FrameworkManager.this.b, R.string.fin_applet_framework_info_failed, new Object[0]);
                int errorLocalCode = Error.ErrorCodeGetFrameworkInfoFail;
                if (apiError != null) {
                    ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(apiError, Error.ErrorCodeGetFrameworkInfoFail, localResString, FrameworkManager.this.b, 0, 8, null);
                    errorLocalCode = apiErrorTranslateSpecificError$default.getErrorLocalCode(FrameworkManager.this.b);
                    localResString = apiErrorTranslateSpecificError$default.getErrorMsg(FrameworkManager.this.b);
                }
                finSimpleCallback.onError(errorLocalCode, localResString);
            }
            String str = z ? FinStoreConfig.API_PREFIX_V2 : FinStoreConfig.API_PREFIX;
            FrameworkManager.this.a(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l + str + "runtime/latest-basic-pack", u.g(throwable.getMessage()), this.m);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th, ApiError apiError, Boolean bool) {
            a(th, apiError, bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.e.a$m */
    /* JADX INFO: compiled from: FrameworkManager.kt */
    public static final class m extends FinSimpleCallback<FetchFrameworkInfo> {
        final /* synthetic */ boolean b;
        final /* synthetic */ k c;
        final /* synthetic */ FinSimpleCallback d;

        m(boolean z, k kVar, FinSimpleCallback finSimpleCallback) {
            this.b = z;
            this.c = kVar;
            this.d = finSimpleCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(FetchFrameworkInfo result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            IFinAppletEventCallback iFinAppletEventCallback = FrameworkManager.this.d;
            if (iFinAppletEventCallback != null) {
                IFinAppletEventCallback.a.a(iFinAppletEventCallback, "get_framework_info_done", this.b, null, 4, null);
            }
            this.c.a(new FrameworkInfo(null, null, result.getVersion(), result.getDownUrl(), result.getDownMd5(), 0, result.getFtpkgUrl(), result.getFtpkgSha256(), 35, null));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            a unused = FrameworkManager.f;
            FLog.d$default("FrameworkManager", "getFramework fail code:" + i + " error:" + str, null, 4, null);
            FinSimpleCallback finSimpleCallback = this.d;
            if (finSimpleCallback != null) {
                finSimpleCallback.onError(i, str);
            }
        }
    }

    public FrameworkManager(Application application, FinAppConfig finAppConfig, IFinAppletEventCallback iFinAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        this.b = application;
        this.c = finAppConfig;
        this.d = iFinAppletEventCallback;
        this.a = LazyKt.lazy(new d());
    }

    private final x b() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (x) lazy.getValue();
    }

    private final void b(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, File file, boolean z, FinSimpleCallback finSimpleCallback) throws IOException {
        IFinAppletEventCallback iFinAppletEventCallback = this.d;
        if (iFinAppletEventCallback != null) {
            IFinAppletEventCallback.a.a(iFinAppletEventCallback, "unzip_framework_start", z, null, 4, null);
        }
        File ftpkgFrameworkFile = c1.n(this.b, finStoreConfig.getStoreName(), frameworkInfo.getVersion());
        FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(ftpkgFrameworkFile, "ftpkgFrameworkFile");
        if (finClipSDKCoreManagerB.makeDecompress(absolutePath, ftpkgFrameworkFile.getAbsolutePath()) != 0) {
            finSimpleCallback.onError(Error.ErrorCodeFrameworkUnZipError, ContextKt.getLocalResString(this.b, R.string.fin_applet_framework_unzip_failed, new Object[0]));
            return;
        }
        IFinAppletEventCallback iFinAppletEventCallback2 = this.d;
        if (iFinAppletEventCallback2 != null) {
            iFinAppletEventCallback2.a("unzip_framework_done", z, MapsKt.mapOf(TuplesKt.to("packageSize", 0L)));
        }
        FrameworkUtils frameworkUtils = FrameworkUtils.a;
        Application application = this.b;
        String storeName = finStoreConfig.getStoreName();
        Intrinsics.checkExpressionValueIsNotNull(storeName, "finStoreConfig.storeName");
        frameworkUtils.a(application, storeName, frameworkInfo.getVersion(), (String) null);
        FrameworkUtils frameworkUtils2 = FrameworkUtils.a;
        Application application2 = this.b;
        String storeName2 = finStoreConfig.getStoreName();
        Intrinsics.checkExpressionValueIsNotNull(storeName2, "finStoreConfig.storeName");
        frameworkUtils2.a(application2, storeName2, frameworkInfo);
        finSimpleCallback.onSuccess(null);
    }

    public /* synthetic */ FrameworkManager(Application application, FinAppConfig finAppConfig, IFinAppletEventCallback iFinAppletEventCallback, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, finAppConfig, (i2 & 4) != 0 ? null : iFinAppletEventCallback);
    }

    public final void a(FinStoreConfig finStoreConfig) {
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        FrameworkUtils frameworkUtils = FrameworkUtils.a;
        Application application = this.b;
        String storeName = finStoreConfig.getStoreName();
        Intrinsics.checkExpressionValueIsNotNull(storeName, "finStoreConfig.storeName");
        if (frameworkUtils.a(application, storeName) != null) {
            return;
        }
        a(this, finStoreConfig, (FinSimpleCallback) null, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(FrameworkManager frameworkManager, FinStoreConfig finStoreConfig, FinSimpleCallback finSimpleCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            finSimpleCallback = null;
        }
        frameworkManager.a(finStoreConfig, finSimpleCallback);
    }

    public final void a(FinStoreConfig finStoreConfig, FinSimpleCallback<FrameworkInfo> finSimpleCallback) {
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        a(0, finStoreConfig, false, "", (String) null, (Integer) null, (String) null, (Boolean) null, (String) null, (String) null, false, (Map<String, ? extends Object>) null, finSimpleCallback);
    }

    public final void a(int i2, FinApplet finApplet, FinStoreConfig finStoreConfig, boolean z, Map<String, ? extends Object> map, Function1<? super FrameworkInfo, Unit> onSuccess, Function2<? super String, ? super Integer, Unit> onFailure) {
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onFailure, "onFailure");
        a(i2, finStoreConfig, finApplet.isLocalInterfaceApplet(), u.g(finApplet.getId()), finApplet.getVersion(), Integer.valueOf(finApplet.getSequence()), finApplet.getAppletType(), Boolean.valueOf(finApplet.getInGrayRelease()), finApplet.getGroupId(), finApplet.getFrameworkVersion(), z, map, new j(onSuccess, onFailure));
    }

    private final void a(int i2, FinStoreConfig finStoreConfig, boolean z, String str, String str2, Integer num, String str3, Boolean bool, String str4, String str5, boolean z2, Map<String, ? extends Object> map, FinSimpleCallback<FrameworkInfo> finSimpleCallback) {
        String apiServer = finStoreConfig.getApiServer();
        k kVar = new k(finSimpleCallback, i2, finStoreConfig, z, str, str2, num, str3, bool, str4, z2, map);
        l lVar = new l(finSimpleCallback, finStoreConfig, str, str2, num, str3, bool, str5, str4, apiServer, i2);
        IFinAppletEventCallback iFinAppletEventCallback = this.d;
        if (iFinAppletEventCallback != null) {
            IFinAppletEventCallback.a.a(iFinAppletEventCallback, "get_framework_info_start", z2, null, 4, null);
        }
        if (z) {
            com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
            String localInterfaceAppletHandlerClass = this.c.getLocalInterfaceAppletHandlerClass();
            Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "finAppConfig.localInterfaceAppletHandlerClass");
            ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
            if (iLocalInterfaceAppletHandlerA == null) {
                if (finSimpleCallback != null) {
                    finSimpleCallback.onError(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_local_interface_applet_handler_is_null, new Object[0]));
                    return;
                }
                return;
            } else {
                LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(apiServer, str);
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    localInterfaceFinAppletRequestFromLocalInterface.setAppType(FinAppletType.INSTANCE.parse(str3));
                }
                localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map);
                iLocalInterfaceAppletHandlerA.getFrameworkInfo(this.b, localInterfaceFinAppletRequestFromLocalInterface, new m(z2, kVar, finSimpleCallback));
                return;
            }
        }
        if (finStoreConfig.getEncryptServerData()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
            AppletApi appletApiB = com.finogeeks.lib.applet.rest.api.b.b();
            String json = CommonKt.getGSon().toJson(finStoreConfig);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            AppletApi.a.b(appletApiB, json, "", u.g(str4), null, "2.54.3", 0L, string, null, 168, null).a(new h(z2, finStoreConfig, string, kVar, finSimpleCallback, lVar));
            return;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json2 = CommonKt.getGSon().toJson(finStoreConfig);
        Intrinsics.checkExpressionValueIsNotNull(json2, "gSon.toJson(finStoreConfig)");
        AppletApi.a.a(appletApiA, json2, "", u.g(str4), (String) null, "2.54.3", 0L, (String) null, (String) null, 232, (Object) null).a(new i(z2, kVar, lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, FinStoreConfig finStoreConfig, boolean z, FrameworkInfo frameworkInfo, String str, String str2, Integer num, String str3, Boolean bool, String str4, boolean z2, Map<String, ? extends Object> map, FinSimpleCallback<FrameworkInfo> finSimpleCallback) {
        String storeName = finStoreConfig.getStoreName();
        String ftpkgUrl = frameworkInfo.getFtpkgUrl();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        if (ftpkgUrl != null && !StringsKt.isBlank(ftpkgUrl)) {
            booleanRef.element = true;
        }
        a(finStoreConfig, frameworkInfo, booleanRef.element, z2, new c(finSimpleCallback, frameworkInfo, ftpkgUrl, finStoreConfig, storeName, z2, str4, booleanRef, z, str3, str, map, i2, str2, num, bool));
    }

    public final void a(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, boolean z, boolean z2, Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
        Intrinsics.checkParameterIsNotNull(onComplete, "onComplete");
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new b(finStoreConfig, frameworkInfo, onComplete, z, z2), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, String str, String str2, Map<String, ? extends Object> map, boolean z, FinSimpleCallback finSimpleCallback) {
        String string;
        com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
        String localInterfaceAppletHandlerClass = this.c.getLocalInterfaceAppletHandlerClass();
        Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "finAppConfig.localInterfaceAppletHandlerClass");
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
        if (iLocalInterfaceAppletHandlerA == null) {
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_local_interface_applet_handler_is_null)) == null) {
                string = "LocalInterfaceAppletHandler object not set";
            }
            finSimpleCallback.onError(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, string);
            return;
        }
        LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(finStoreConfig.getApiServer(), str2);
        if (str != null && !StringsKt.isBlank(str)) {
            localInterfaceFinAppletRequestFromLocalInterface.setAppType(FinAppletType.INSTANCE.parse(str));
        }
        localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map);
        String storeName = finStoreConfig.getStoreName();
        String version = frameworkInfo.getVersion();
        String downMd5 = frameworkInfo.getDownMd5();
        FetchFrameworkInfo fetchFrameworkInfo = new FetchFrameworkInfo(version, frameworkInfo.getDownUrl(), downMd5, "", "");
        File archiveFile = c1.a((Context) this.b, storeName, frameworkInfo.getVersion(), Integer.valueOf(frameworkInfo.getSequence()), (Boolean) false);
        Application application = this.b;
        Intrinsics.checkExpressionValueIsNotNull(archiveFile, "archiveFile");
        iLocalInterfaceAppletHandlerA.downloadFramework(application, localInterfaceFinAppletRequestFromLocalInterface, fetchFrameworkInfo, archiveFile, new f(archiveFile, finSimpleCallback, downMd5, frameworkInfo, finStoreConfig, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, boolean z, boolean z2, com.finogeeks.lib.applet.rest.request.a aVar, FinSimpleCallback finSimpleCallback) {
        try {
            b().a(aVar.c()).a(new e(finStoreConfig, z, frameworkInfo.getVersion(), frameworkInfo, z2, finSimpleCallback, str2, str3, num, str4, bool, str5, str, i2));
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.e("FrameworkManager", "downloadAndUnzipFramework error", th);
            finSimpleCallback.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:74:0x019f  */
    public final void a(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, c0 c0Var, String str, boolean z, FinSimpleCallback finSimpleCallback) throws IOException {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        d0 d0VarA = c0Var.a();
        FileLock fileLock = null;
        if (d0VarA != null) {
            Intrinsics.checkExpressionValueIsNotNull(d0VarA, "response.body() ?: run {…         return\n        }");
            File archiveFile = c1.a((Context) this.b, finStoreConfig.getStoreName(), frameworkInfo.getVersion(), Integer.valueOf(frameworkInfo.getSequence()), (Boolean) true);
            try {
                StringBuilder sb = new StringBuilder();
                Intrinsics.checkExpressionValueIsNotNull(archiveFile, "archiveFile");
                sb.append(archiveFile.getAbsolutePath());
                sb.append(".lock");
                randomAccessFile = new RandomAccessFile(new File(sb.toString()), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        FLog.e("FrameworkManager", "downloadAndUnzipFtpkgFramework fileLock error", th);
                        com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                        fileLockLock = null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            FLog.e("FrameworkManager", "downloadAndUncompress Ftpkg Framework error", th);
                            archiveFile.delete();
                            finSimpleCallback.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
                            if (fileLock != null) {
                                fileLock.close();
                            }
                            com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                        } catch (Throwable th3) {
                            if (fileLock != null) {
                                fileLock.close();
                            }
                            com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                            throw th3;
                        }
                    }
                }
                try {
                    boolean zP = c1.p(this.b, finStoreConfig.getStoreName(), frameworkInfo.getVersion());
                    if (archiveFile.exists() && zP) {
                        finSimpleCallback.onSuccess(null);
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                        return;
                    }
                    InputStream inputStreamA = d0VarA.a();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(archiveFile);
                        try {
                            byte[] bArr = new byte[8192];
                            Ref.IntRef intRef = new Ref.IntRef();
                            while (true) {
                                int i2 = inputStreamA.read(bArr);
                                intRef.element = i2;
                                if (i2 == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, intRef.element);
                                }
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(inputStreamA, th);
                                    throw th4;
                                }
                            }
                            fileOutputStream.flush();
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamA, null);
                            if (archiveFile.exists() && archiveFile.length() > 0) {
                                if (u.b((CharSequence) frameworkInfo.getFtpkgSha256())) {
                                    String strD = s.d(archiveFile);
                                    if (!Intrinsics.areEqual(strD, frameworkInfo.getFtpkgSha256())) {
                                        FLog.e$default("FrameworkManager", "downloadAndUnzip ftpkg Framework fail! sha256 invalid. Expected: " + frameworkInfo.getFtpkgSha256() + ", Got: " + strD, null, 4, null);
                                        archiveFile.delete();
                                        finSimpleCallback.onError(Error.ErrorCodeFrameworkCheckMd5Failed, ContextKt.getLocalResString(this.b, R.string.fin_applet_framework_md5_failed, new Object[0]));
                                        if (fileLockLock != null) {
                                            fileLockLock.close();
                                        }
                                        com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                                        return;
                                    }
                                }
                                b(finStoreConfig, frameworkInfo, archiveFile, z, finSimpleCallback);
                                if (fileLockLock != null) {
                                    fileLockLock.close();
                                }
                                com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                                return;
                            }
                            FLog.e$default("FrameworkManager", "downloadAndUnzip Ftpkg Framework fail! File is empty or does not exist", null, 4, null);
                            archiveFile.delete();
                            finSimpleCallback.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
                            if (fileLockLock != null) {
                                fileLockLock.close();
                            }
                            com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(fileOutputStream, th5);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    fileLock = fileLockLock;
                    FLog.e("FrameworkManager", "downloadAndUncompress Ftpkg Framework error", th);
                    archiveFile.delete();
                    finSimpleCallback.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
                    if (fileLock != null) {
                        fileLock.close();
                    }
                    com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                }
            } catch (Throwable th9) {
                th = th9;
                randomAccessFile = null;
            }
        } else {
            FLog.e$default("FrameworkManager", "downloadAndUnzipStreamFramework fail: response body is null", null, 4, null);
            finSimpleCallback.onError(Error.ErrorCodeDownloadFrameworkFileFailed, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_framework_file_failed, new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[Catch: all -> 0x0102, TryCatch #2 {all -> 0x0102, blocks: (B:38:0x00db, B:40:0x00e9, B:41:0x00ec), top: B:55:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable[]] */
    public final void a(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, c0 c0Var, boolean z, FinSimpleCallback finSimpleCallback) throws IOException {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        InputStream inputStreamA;
        ?? fileOutputStream;
        File file;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        g gVar = new g(objectRef, finSimpleCallback, frameworkInfo, z, finStoreConfig);
        try {
            objectRef.element = c1.a((Context) this.b, finStoreConfig.getStoreName(), frameworkInfo.getVersion(), Integer.valueOf(frameworkInfo.getSequence()), (Boolean) false);
            StringBuilder sb = new StringBuilder();
            File archiveFile = (File) objectRef.element;
            Intrinsics.checkExpressionValueIsNotNull(archiveFile, "archiveFile");
            sb.append(archiveFile.getAbsolutePath());
            sb.append(".lock");
            randomAccessFile = new RandomAccessFile(new File(sb.toString()), "rw");
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    FLog.e("FrameworkManager", "downloadAndUnzipFramework fileLock error", th);
                    com.finogeeks.lib.applet.utils.x.a(randomAccessFile);
                    fileLockLock = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileLockLock = null;
                    inputStreamA = null;
                    fileOutputStream = 0;
                    try {
                        th.printStackTrace();
                        FLog.e("FrameworkManager", "downloadAndUnzipFramework error", th);
                        file = (File) objectRef.element;
                        if (file != null) {
                            file.delete();
                        }
                        objectRef.element = null;
                        gVar.invoke2();
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                    } catch (Throwable th3) {
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                        throw th3;
                    }
                }
            }
            try {
                d0 d0VarA = c0Var.a();
                if (d0VarA == null) {
                    try {
                        Intrinsics.throwNpe();
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamA = null;
                        fileOutputStream = inputStreamA;
                        th.printStackTrace();
                        FLog.e("FrameworkManager", "downloadAndUnzipFramework error", th);
                        file = (File) objectRef.element;
                        if (file != null) {
                            file.delete();
                        }
                        objectRef.element = null;
                        gVar.invoke2();
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                    }
                }
                inputStreamA = d0VarA.a();
                try {
                    fileOutputStream = new FileOutputStream((File) objectRef.element);
                    try {
                        byte[] bArr = new byte[4096];
                        Ref.IntRef intRef = new Ref.IntRef();
                        while (true) {
                            int i2 = inputStreamA.read(bArr);
                            intRef.element = i2;
                            if (i2 < 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, intRef.element);
                            }
                        }
                        fileOutputStream.flush();
                        gVar.invoke2();
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                    } catch (Throwable th5) {
                        th = th5;
                        th.printStackTrace();
                        FLog.e("FrameworkManager", "downloadAndUnzipFramework error", th);
                        file = (File) objectRef.element;
                        if (file != null) {
                            file.delete();
                        }
                        objectRef.element = null;
                        gVar.invoke2();
                        if (fileLockLock != null) {
                            fileLockLock.close();
                        }
                        com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = 0;
                    th.printStackTrace();
                    FLog.e("FrameworkManager", "downloadAndUnzipFramework error", th);
                    file = (File) objectRef.element;
                    if (file != null) {
                        file.delete();
                    }
                    objectRef.element = null;
                    gVar.invoke2();
                    if (fileLockLock != null) {
                        fileLockLock.close();
                    }
                    com.finogeeks.lib.applet.utils.x.a(new Closeable[]{inputStreamA, fileOutputStream, randomAccessFile});
                }
            } catch (Throwable th7) {
                th = th7;
                inputStreamA = null;
            }
        } catch (Throwable th8) {
            th = th8;
            randomAccessFile = null;
            fileLockLock = null;
            inputStreamA = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinStoreConfig finStoreConfig, FrameworkInfo frameworkInfo, File file, boolean z, FinSimpleCallback finSimpleCallback) {
        IFinAppletEventCallback iFinAppletEventCallback = this.d;
        if (iFinAppletEventCallback != null) {
            IFinAppletEventCallback.a.a(iFinAppletEventCallback, "unzip_framework_start", z, null, 4, null);
        }
        if (FrameworkUtils.a.a(this.b, finStoreConfig, file, frameworkInfo)) {
            IFinAppletEventCallback iFinAppletEventCallback2 = this.d;
            if (iFinAppletEventCallback2 != null) {
                iFinAppletEventCallback2.a("unzip_framework_done", z, MapsKt.mapOf(TuplesKt.to("packageSize", 0L)));
            }
            finSimpleCallback.onSuccess(null);
            return;
        }
        finSimpleCallback.onError(Error.ErrorCodeFrameworkUnZipError, ContextKt.getLocalResString(this.b, R.string.fin_applet_framework_unzip_failed, new Object[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinStoreConfig finStoreConfig, String str, String str2, Integer num, String str3, Boolean bool, String str4, String str5, String str6, String str7, int i2) {
        if (!Intrinsics.areEqual(str3, "release")) {
            return;
        }
        if (finStoreConfig.isOffline()) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if ((finAppConfig != null ? finAppConfig.getEventReportHandler() : null) == null) {
                return;
            }
        }
        CommonKt.getEventRecorder().b(str, str2, num, bool, str4, str5, finStoreConfig.getApiServer(), str6, str7, System.currentTimeMillis(), i2, IEventRecorder.c.APPLET_RUNNING_DEFAULT_OR_DIRECT);
    }
}
