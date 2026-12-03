package com.finogeeks.lib.applet.api.p003q;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.f.a.p005a.EasyPhotosRequest;
import com.finogeeks.lib.applet.h.compressor.CompressOptions;
import com.finogeeks.lib.applet.h.compressor.VideoCompressor;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.model.FileInfo;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.e0;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.u0;
import com.finogeeks.lib.applet.widget.LoadingDialog;
import com.huawei.hms.network.embedded.m0;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MediaModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001ZB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010\"\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u0011J=\u0010&\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u001aJ\u0019\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\u000f2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u00010\u000b2\u0006\u00104\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00100J\u0017\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR#\u0010I\u001a\n D*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001c\u0010K\u001a\n D*\u0004\u0018\u00010J0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0016\u0010N\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010BR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010F\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/finogeeks/lib/applet/api/media/MediaModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "", "mediaType", "count", "chooseByAlbum", "(Ljava/lang/String;Ljava/util/List;ILcom/finogeeks/lib/applet/interfaces/ICallback;)V", "maxDuration", UserMessageType.CAMERA, "chooseByCamera", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "chooseMedia", "sizeType", "chooseMediaByPicker", "(Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;Ljava/util/List;)V", "Ljava/io/File;", "file", "compressChooseImage", "(Ljava/io/File;)Ljava/io/File;", "dismissLoadingDialog", "Lcom/finogeeks/lib/applet/model/FileInfo;", "photo", "handleImage", "(Lcom/finogeeks/lib/applet/model/FileInfo;)Lorg/json/JSONObject;", "files", "handleResult", "(Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "fileInfo", "handleVideo", "textId", "showLoadingDialog", "(I)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "cameraFileInfo", "Lcom/finogeeks/lib/applet/model/FileInfo;", "chooseCount", "I", "", "compressAfterChosen", "Z", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "contentResolver$delegate", "Lkotlin/Lazy;", "getContentResolver", "()Landroid/content/ContentResolver;", "contentResolver", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isOriginal", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "loadingDialog", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "Landroid/media/MediaMetadataRetriever;", "retriever", "Landroid/media/MediaMetadataRetriever;", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MediaModule extends BaseApi {
    static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MediaModule.class), "contentResolver", "getContentResolver()Landroid/content/ContentResolver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MediaModule.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;"))};
    private final FragmentActivity a;
    private FileInfo b;
    private boolean c;
    private boolean d;
    private final ExecutorService e;
    private final Lazy f;
    private final MediaMetadataRetriever g;
    private int h;
    private final Lazy i;
    private LoadingDialog j;
    private final Host k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$a */
    /* JADX INFO: compiled from: MediaModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$b */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ICallback iCallback, String str) {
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
            this.b.onFail(CallbackHandlerKt.apiFail(this.c));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$c */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ICallback iCallback, String str) {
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
            this.b.onFail(CallbackHandlerKt.apiFail(this.c));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$d */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback, String str) {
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
            this.b.onFail(CallbackHandlerKt.apiFail(this.c));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e */
    /* JADX INFO: compiled from: MediaModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;
        final /* synthetic */ List f;
        final /* synthetic */ int g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e$a */
        /* JADX INFO: compiled from: MediaModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MediaModule.kt */
            static final class C0040a extends Lambda implements Function1<String[], Unit> {
                C0040a() {
                    super(1);
                }

                public final void a(String[] it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    e.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    e eVar = e.this;
                    CallbackHandlerKt.unauthorized(eVar.d, eVar.e, it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                    a(strArr);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e$a$b */
            /* JADX INFO: compiled from: MediaModule.kt */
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
                    e.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    e eVar = e.this;
                    CallbackHandlerKt.disableAuthorized(eVar.d, eVar.e);
                }
            }

            a() {
                super(3);
            }

            public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
                Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
                Intrinsics.checkParameterIsNotNull(permission, "permission");
                Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
                PermissionKt.askForPermissions(MediaModule.this.a, scopeBean.getDetailDesc(MediaModule.this.k), permission).onGranted(onGranted).onDenied(new C0040a()).onDisallowByApplet((Function0<Unit>) new b()).go();
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
                a(appletScopeBean, str, function0);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e$b */
        /* JADX INFO: compiled from: MediaModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Ref.ObjectRef c;
            final /* synthetic */ a d;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$e$b$a */
            /* JADX INFO: compiled from: MediaModule.kt */
            static final class a extends Lambda implements Function0<Unit> {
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
                    e.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, true);
                    EasyPhotosRequest easyPhotosRequest = new EasyPhotosRequest(MediaModule.this.a);
                    if ((e.this.f.contains("image") && e.this.f.contains("video")) || e.this.f.contains("mix")) {
                        easyPhotosRequest.a(m0.k);
                    } else if (e.this.f.contains("video")) {
                        easyPhotosRequest.a("VIDEO");
                    } else {
                        easyPhotosRequest.a("IMAGE");
                    }
                    easyPhotosRequest.a(e.this.g * 1000);
                    easyPhotosRequest.a(Intrinsics.areEqual(e.this.h, CameraParams.DEVICE_POSITION_FACING_FRONT));
                    String dir = MediaModule.this.d().getDirForWrite().getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(dir, "dir");
                    easyPhotosRequest.b(dir);
                    easyPhotosRequest.a(e.this.i, 1022);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Ref.ObjectRef objectRef, a aVar) {
                super(0);
                this.c = objectRef;
                this.d = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [T, com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Ref.ObjectRef objectRef = this.c;
                ?? bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_RECORD);
                if (bean == 0) {
                    Intrinsics.throwNpe();
                }
                objectRef.element = bean;
                this.d.a((AppletScopeBean) this.c.element, "android.permission.RECORD_AUDIO", new a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AppletScopeManager appletScopeManager, ICallback iCallback, String str, List list, int i, String str2, String str3) {
            super(1);
            this.c = appletScopeManager;
            this.d = iCallback;
            this.e = str;
            this.f = list;
            this.g = i;
            this.h = str2;
            this.i = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean] */
        public final void a(boolean z) {
            if (!z) {
                this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                CallbackHandlerKt.authDeny(this.d, this.e);
                return;
            }
            a aVar = new a();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
            if (bean == 0) {
                Intrinsics.throwNpe();
            }
            objectRef.element = bean;
            aVar.a((AppletScopeBean) objectRef.element, "android.permission.CAMERA", new b(objectRef, aVar));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$f */
    /* JADX INFO: compiled from: MediaModule.kt */
    public static final class f implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ String c;
        final /* synthetic */ List d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ List f;
        final /* synthetic */ int g;
        final /* synthetic */ String h;

        f(String str, List list, ICallback iCallback, List list2, int i, String str2) {
            this.c = str;
            this.d = list;
            this.e = iCallback;
            this.f = list2;
            this.g = i;
            this.h = str2;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            if (this.a) {
                return;
            }
            CallbackHandlerKt.cancelAsFail(this.e);
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            if (this.a) {
                return;
            }
            String strValueOf = String.valueOf(menuItem.getTitle());
            if (Intrinsics.areEqual(strValueOf, MediaModule.this.a.getString(R.string.fin_applet_album))) {
                MediaModule.this.a(this.c, (List<String>) this.d, this.e, (List<String>) this.f);
            } else if (Intrinsics.areEqual(strValueOf, MediaModule.this.a.getString(R.string.fin_applet_camera))) {
                MediaModule mediaModule = MediaModule.this;
                String str = this.c;
                List list = this.d;
                int i = this.g;
                String camera = this.h;
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                mediaModule.a(str, (List<String>) list, i, camera, this.e);
            } else {
                CallbackHandlerKt.cancelAsFail(this.e);
            }
            this.a = true;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$g */
    /* JADX INFO: compiled from: MediaModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMediaPickerAppletHandler c;
        final /* synthetic */ List d;
        final /* synthetic */ List e;
        final /* synthetic */ ICallback f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$g$a */
        /* JADX INFO: compiled from: MediaModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "isOriginal", "", "fileList", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function2<Boolean, List<? extends FileInfo>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MediaModule.kt */
            static final class RunnableC0041a implements Runnable {
                final /* synthetic */ List c;

                RunnableC0041a(List list) {
                    this.c = list;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    g gVar = g.this;
                    MediaModule.this.a((List<FileInfo>) this.c, gVar.f);
                }
            }

            a() {
                super(2);
            }

            public final void a(boolean z, List<FileInfo> list) {
                if (list == null || list.isEmpty()) {
                    g.this.f.onFail();
                } else {
                    MediaModule.this.d = z;
                    MediaModule.this.e.execute(new RunnableC0041a(list));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends FileInfo> list) {
                a(bool.booleanValue(), list);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$g$b */
        /* JADX INFO: compiled from: MediaModule.kt */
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
                CallbackHandlerKt.cancelAsFail(g.this.f);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$g$c */
        /* JADX INFO: compiled from: MediaModule.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            c() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                g gVar = g.this;
                CallbackHandlerKt.unauthorized(gVar.f, gVar.g, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(IMediaPickerAppletHandler iMediaPickerAppletHandler, List list, List list2, ICallback iCallback, String str) {
            super(0);
            this.c = iMediaPickerAppletHandler;
            this.d = list;
            this.e = list2;
            this.f = iCallback;
            this.g = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IMediaPickerAppletHandler iMediaPickerAppletHandler = this.c;
            FragmentActivity fragmentActivity = MediaModule.this.a;
            String appId = MediaModule.this.k.getAppId();
            int i = MediaModule.this.h;
            List list = this.d;
            iMediaPickerAppletHandler.chooseMedia(fragmentActivity, appId, i, list != null && list.size() == 2, this.e, new a(), new b(), new c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$h */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class h extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            CallbackHandlerKt.unauthorized(this.b, this.c, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$i */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ICallback iCallback, String str) {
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
            CallbackHandlerKt.disableAuthorized(this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$j */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class j extends Lambda implements Function0<ContentResolver> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContentResolver invoke() {
            return MediaModule.this.a.getContentResolver();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$k */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class k extends Lambda implements Function1<u0, JSONArray> {
        final /* synthetic */ List c;
        final /* synthetic */ Set d;
        final /* synthetic */ JSONArray e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(List list, Set set, JSONArray jSONArray) {
            super(1);
            this.c = list;
            this.d = set;
            this.e = jSONArray;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONArray invoke(u0 it) throws Exception {
            Intrinsics.checkParameterIsNotNull(it, "it");
            for (FileInfo fileInfo : this.c) {
                if (fileInfo != null) {
                    String path = fileInfo.getPath();
                    if (path == null || !StringsKt.endsWith$default(path, "mp4", false, 2, (Object) null)) {
                        ContentResolver contentResolverC = MediaModule.this.c();
                        Uri uri = fileInfo.getUri();
                        if (uri == null) {
                            Intrinsics.throwNpe();
                        }
                        String type = contentResolverC.getType(uri);
                        if (type == null || !StringsKt.startsWith$default(type, "video", false, 2, (Object) null)) {
                            this.d.add("image");
                            JSONObject jSONObjectA = MediaModule.this.a(fileInfo);
                            if (jSONObjectA != null) {
                                this.e.put(jSONObjectA);
                            }
                        }
                    }
                    this.d.add("video");
                    JSONObject jSONObjectB = MediaModule.this.b(fileInfo);
                    if (jSONObjectB != null) {
                        this.e.put(jSONObjectB);
                    }
                }
            }
            return this.e;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$l */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class l extends Lambda implements Function0<Unit> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MediaModule.this.a((!MediaModule.this.c || MediaModule.this.d) ? R.string.fin_applet_loading_tip : R.string.fin_applet_compress_video_tip);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$m */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class m extends Lambda implements Function1<JSONArray, Unit> {
        final /* synthetic */ Set c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Set set, ICallback iCallback) {
            super(1);
            this.c = set;
            this.d = iCallback;
        }

        public final void a(JSONArray result) throws JSONException {
            Intrinsics.checkParameterIsNotNull(result, "result");
            StringBuilder sb = new StringBuilder("handleResult onSuccess thread=");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" compressAfterChosen=");
            sb.append(MediaModule.this.c);
            FLog.d$default("MediaModule", sb.toString(), null, 4, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tempFiles", result);
            jSONObject.put("type", this.c.size() > 1 ? "mix" : (String) CollectionsKt.elementAt(this.c, 0));
            Log.v("MediaModule", "resultData=" + jSONObject);
            this.d.onSuccess(jSONObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONArray jSONArray) throws JSONException {
            a(jSONArray);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$n */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class n extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            StringBuilder sb = new StringBuilder("handleResult onError thread=");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            FLog.d$default("MediaModule", sb.toString(), null, 4, null);
            it.printStackTrace();
            FLog.e$default("MediaModule", "chooseMedia assemble result exception!", null, 4, null);
            this.b.onFail();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$o */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class o extends Lambda implements Function0<Unit> {
        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MediaModule.this.b();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$p */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class p implements Runnable {
        final /* synthetic */ List c;
        final /* synthetic */ ICallback d;

        p(List list, ICallback iCallback) {
            this.c = list;
            this.d = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaModule.this.a((List<FileInfo>) this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$q */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class q implements Runnable {
        final /* synthetic */ ICallback c;

        q(ICallback iCallback) {
            this.c = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaModule mediaModule = MediaModule.this;
            mediaModule.a((List<FileInfo>) CollectionsKt.listOf(mediaModule.b), this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.k$r */
    /* JADX INFO: compiled from: MediaModule.kt */
    static final class r extends Lambda implements Function0<AppletTempDirProvider> {
        r() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(MediaModule.this.a, MediaModule.this.k.getAppConfig());
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.k = host;
        this.a = host.getL();
        this.e = Executors.newSingleThreadExecutor();
        this.f = LazyKt.lazy(new j());
        this.g = new MediaMetadataRetriever();
        this.i = LazyKt.lazy(new r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver c() {
        Lazy lazy = this.f;
        KProperty kProperty = l[0];
        return (ContentResolver) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider d() {
        Lazy lazy = this.i;
        KProperty kProperty = l[1];
        return (AppletTempDirProvider) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"chooseMedia"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("MediaModule", "invoke event=" + event + " param=" + param + " callback=" + callback, null, 4, null);
        if (event.hashCode() == -1698152435 && event.equals("chooseMedia")) {
            a(event, param, callback);
        } else {
            callback.onFail();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        List listListOf;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (resultCode != -1) {
            CallbackHandlerKt.cancelAsFail(callback);
            return;
        }
        if (requestCode != 1021) {
            if (requestCode != 1022) {
                CallbackHandlerKt.cancelAsFail(callback);
                return;
            }
            Photo photoA = com.finogeeks.lib.applet.f.a.p005a.c.a.a(data);
            if (photoA == null) {
                callback.onFail();
                return;
            }
            File file = new File(photoA.path);
            this.b = new FileInfo(Build.VERSION.SDK_INT >= 24 ? s.a(this.a, file) : Uri.fromFile(file), file.getAbsolutePath());
            this.e.execute(new q(callback));
            return;
        }
        if (data == null) {
            callback.onFail();
            return;
        }
        ClipData clipData = data.getClipData();
        if (clipData == null) {
            Uri data2 = data.getData();
            String strE = s.e(this.a, data2);
            if (strE != null && !StringsKt.contains$default((CharSequence) strE, '.', false, 2, (Object) null)) {
                strE = strE + '.' + s.b(this.a, data2);
            }
            listListOf = CollectionsKt.listOf(new FileInfo(data.getData(), strE));
        } else {
            int itemCount = clipData.getItemCount();
            ArrayList arrayList = new ArrayList(itemCount);
            for (int i2 = 0; i2 < itemCount; i2++) {
                ClipData.Item itemAt = clipData.getItemAt(i2);
                Intrinsics.checkExpressionValueIsNotNull(itemAt, "clipData.getItemAt(it)");
                Uri uri = itemAt.getUri();
                arrayList.add(new FileInfo(uri, s.e(this.a, uri)));
            }
            listListOf = arrayList;
        }
        this.e.execute(new p(listListOf, callback));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        LoadingDialog loadingDialog = this.j;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject b(FileInfo fileInfo) throws Exception {
        boolean zA;
        String str;
        Uri uri = fileInfo.getUri();
        String path = fileInfo.getPath();
        if (uri == null || TextUtils.isEmpty(path)) {
            return null;
        }
        try {
            String strA = b0.a(UUID.randomUUID().toString());
            String str2 = "tmp_" + strA + s.d(path);
            File dirForWrite = d().getDirForWrite();
            File file = new File(dirForWrite, str2);
            com.finogeeks.lib.applet.modules.ext.n.e(file.getParentFile());
            if (this.c && !this.d) {
                VideoCompressor videoCompressor = VideoCompressor.a;
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                CompressOptions.b bVar = CompressOptions.g;
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "videoFile.absolutePath");
                zA = VideoCompressor.a(videoCompressor, context, bVar.a(context2, uri, absolutePath), null, 4, null).b();
            } else {
                zA = s.a(c().openInputStream(uri), file.getAbsolutePath());
            }
            if (zA) {
                str = FinFileResourceUtil.SCHEME + str2;
            } else {
                str = "file:" + path;
            }
            this.g.setDataSource(file.getAbsolutePath());
            Bitmap frameAtTime = this.g.getFrameAtTime(-1L);
            int iIntValue = com.finogeeks.lib.applet.modules.ext.s.a(frameAtTime != null ? Integer.valueOf(frameAtTime.getWidth()) : null).intValue();
            int iIntValue2 = com.finogeeks.lib.applet.modules.ext.s.a(frameAtTime != null ? Integer.valueOf(frameAtTime.getHeight()) : null).intValue();
            if (frameAtTime != null) {
                frameAtTime = Bitmap.createScaledBitmap(frameAtTime, iIntValue / 4, iIntValue2 / 4, false);
            }
            String str3 = "tmp_" + strA + ".png";
            s.a(new File(dirForWrite, str3), frameAtTime, Bitmap.CompressFormat.PNG, 50);
            String str4 = FinFileResourceUtil.SCHEME + str3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, str);
            jSONObject.put("thumbTempFilePath", str4);
            String strExtractMetadata = this.g.extractMetadata(9);
            jSONObject.put("duration", com.finogeeks.lib.applet.modules.ext.s.a(strExtractMetadata != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata)) : null).intValue() / 1000);
            jSONObject.put("size", s.c(file.getAbsolutePath()));
            jSONObject.put("width", iIntValue);
            jSONObject.put("height", iIntValue2);
            jSONObject.put("fileType", "video");
            return jSONObject;
        } catch (Exception e2) {
            FLog.e$default("MediaModule", "chooseVideo assemble result exception!", null, 4, null);
            throw e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.finogeeks.lib.applet.api.q.k] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        ?? ListOf;
        ?? ListOf2;
        ArrayList arrayList;
        Iterator it;
        Drawable drawable;
        Drawable drawable2 = null;
        FLog.d$default("MediaModule", "chooseMedia event=" + str + " param=" + jSONObject, null, 4, null);
        this.h = jSONObject.optInt("count", 9);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediaType");
        int i2 = 0;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            ListOf = new ArrayList(length);
            for (int i3 = 0; i3 < length; i3++) {
                ListOf.add(jSONArrayOptJSONArray.optString(i3));
            }
        } else {
            ListOf = CollectionsKt.listOf((Object[]) new String[]{"image", "video"});
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sourceType");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            ListOf2 = new ArrayList(length2);
            for (int i4 = 0; i4 < length2; i4++) {
                ListOf2.add(jSONArrayOptJSONArray2.optString(i4));
            }
        } else {
            ListOf2 = CollectionsKt.listOf((Object[]) new String[]{"album", UserMessageType.CAMERA});
        }
        int iOptInt = jSONObject.optInt("maxDuration", 10);
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("sizeType");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            arrayList = new ArrayList(length3);
            for (int i5 = 0; i5 < length3; i5++) {
                arrayList.add(jSONArrayOptJSONArray3.optString(i5));
            }
        } else {
            arrayList = null;
        }
        this.c = (arrayList != null && arrayList.size() == 1 && Intrinsics.areEqual((String) arrayList.get(0), "original")) ? false : true;
        String camera = jSONObject.optString(UserMessageType.CAMERA, CameraParams.DEVICE_POSITION_FACING_BACK);
        if (ListOf2.size() == 1) {
            if (Intrinsics.areEqual((String) ListOf2.get(0), "album")) {
                a(str, ListOf, iCallback, arrayList);
                return;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                a(str, ListOf, iOptInt, camera, iCallback);
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ListOf2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i6 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) next;
            if (Intrinsics.areEqual(str2, "album")) {
                FragmentActivity fragmentActivity = this.a;
                it = it2;
                drawable = null;
                arrayList2.add(new BottomSheetMenuItem(fragmentActivity, i2, fragmentActivity.getString(R.string.fin_applet_album), (Drawable) null));
            } else {
                it = it2;
                drawable = drawable2;
                if (Intrinsics.areEqual(str2, UserMessageType.CAMERA)) {
                    FragmentActivity fragmentActivity2 = this.a;
                    arrayList2.add(new BottomSheetMenuItem(fragmentActivity2, i2, fragmentActivity2.getString(R.string.fin_applet_camera), drawable));
                }
            }
            it2 = it;
            drawable2 = drawable;
            i2 = i6;
        }
        arrayList2.add(new BottomSheetMenuItem(this.a, ListOf2.size(), this.a.getString(R.string.fin_applet_cancel), drawable2));
        new BottomSheet.Builder(this.a, ThemeModeUtil.getBottomSheetStyle(this.k.getFinAppConfig().getUiConfig(), this.a)).setMenuItems(arrayList2).setListener(new f(str, ListOf, iCallback, arrayList, iOptInt, camera)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, List<String> list, ICallback iCallback, List<String> list2) {
        try {
            Object objNewInstance = Class.forName("com.finogeeks.mop.picker.MediaPickerAppletHandler").getConstructor(null).newInstance(null);
            if (objNewInstance != null) {
                IMediaPickerAppletHandler iMediaPickerAppletHandler = (IMediaPickerAppletHandler) objNewInstance;
                if (!iMediaPickerAppletHandler.hasImageEngineDelegate()) {
                    a(str, list, this.h, iCallback);
                    return;
                }
                String[] permissionList = PermissionConfig.getReadPermissionArray(this.a, list);
                FragmentActivity fragmentActivity = this.a;
                Intrinsics.checkExpressionValueIsNotNull(permissionList, "permissionList");
                PermissionKt.askForPermissions(fragmentActivity, null, (String[]) Arrays.copyOf(permissionList, permissionList.length)).onGranted(new g(iMediaPickerAppletHandler, list2, list, iCallback, str)).onDenied(new h(iCallback, str)).onDisallowByApplet((Function0<Unit>) new i(iCallback, str)).go();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler");
        } catch (Exception e2) {
            e2.printStackTrace();
            a(str, list, this.h, iCallback);
        }
    }

    private final void a(String str, List<String> list, int i2, ICallback iCallback) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : list) {
            int iHashCode = str2.hashCode();
            if (iHashCode != 108124) {
                if (iHashCode != 100313435) {
                    if (iHashCode == 112202875 && str2.equals("video")) {
                        linkedHashSet.add("video/*");
                    }
                } else if (str2.equals("image")) {
                    linkedHashSet.add("image/*");
                }
            } else if (str2.equals("mix")) {
                linkedHashSet.addAll(CollectionsKt.listOf((Object[]) new String[]{"image/*", "video/*"}));
            }
        }
        if (linkedHashSet.size() > 1) {
            e0.a.b(this.a, i2 > 1, PointerIconCompat.TYPE_GRABBING, null, new b(iCallback, str));
        } else {
            if (Intrinsics.areEqual((String) CollectionsKt.firstOrNull(linkedHashSet), "image/*")) {
                e0.a.a(this.a, i2 > 1, PointerIconCompat.TYPE_GRABBING, null, new c(iCallback, str));
                return;
            }
            e0.a.c(this.a, i2 > 1, PointerIconCompat.TYPE_GRABBING, null, new d(iCallback, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, List<String> list, int i2, String str2, ICallback iCallback) {
        String appId = this.k.getAppId();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, appId);
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_CAMERA);
        appletScopeManager.requestScope(this.k, scopeRequest, new e(appletScopeManager, iCallback, str, list, i2, str2, appId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<FileInfo> list, ICallback iCallback) {
        JSONArray jSONArray = new JSONArray();
        int i2 = this.h;
        if (i2 > 0) {
            list = CollectionsKt.take(list, i2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        com.finogeeks.lib.applet.utils.h.a(new k(list, linkedHashSet, jSONArray)).c(new l()).b(new m(linkedHashSet, iCallback)).a(new n(iCallback)).b(new o()).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        b();
        LoadingDialog loadingDialogA = new LoadingDialog(this.a, this.k.getAppConfig()).a(i2);
        this.j = loadingDialogA;
        if (loadingDialogA != null) {
            loadingDialogA.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    public final JSONObject a(FileInfo fileInfo) throws Throwable {
        File fileA;
        Uri uri = fileInfo.getUri();
        String path = fileInfo.getPath();
        if (uri == null || path == null || StringsKt.isBlank(path)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String strD = s.d(path);
        FLog.d$default("MediaModule", "handleResult ext: " + strD, null, 4, null);
        if (strD == null || StringsKt.isBlank(strD)) {
            String strD2 = s.d(this.a, uri);
            FLog.d$default("MediaModule", "handleResult mimeType: " + strD2, null, 4, null);
            if (strD2 != null) {
                switch (strD2.hashCode()) {
                    case -1487394660:
                        strD2.equals("image/jpeg");
                        strD = ".jpg";
                        break;
                    case -1487103447:
                        if (!strD2.equals("image/tiff")) {
                            strD = ".jpg";
                        } else {
                            strD = ".tif";
                        }
                        break;
                    case -1487018032:
                        if (!strD2.equals("image/webp")) {
                            strD = ".jpg";
                        } else {
                            strD = ".webp";
                        }
                        break;
                    case -879272239:
                        if (!strD2.equals("image/bmp")) {
                            strD = ".jpg";
                        } else {
                            strD = ".bmp";
                        }
                        break;
                    case -879267568:
                        if (!strD2.equals("image/gif")) {
                            strD = ".jpg";
                        } else {
                            strD = ".gif";
                        }
                        break;
                    case -879258763:
                        if (!strD2.equals("image/png")) {
                            strD = ".jpg";
                        } else {
                            strD = ".png";
                        }
                        break;
                    case -227171396:
                        if (!strD2.equals("image/svg+xml")) {
                            strD = ".jpg";
                        } else {
                            strD = ".svg";
                        }
                        break;
                    case 1146342924:
                        if (!strD2.equals("image/x-ico")) {
                            strD = ".jpg";
                        } else {
                            strD = ".ico";
                        }
                        break;
                    default:
                        strD = ".jpg";
                        break;
                }
            } else {
                strD = ".jpg";
            }
            FLog.d$default("MediaModule", "handleResult ext2: ".concat(strD), null, 4, null);
        }
        File file = new File(d().getDirForWrite(), "tmp_" + b0.a(UUID.randomUUID().toString()) + strD);
        boolean zA = s.a(c().openInputStream(uri), file.getAbsolutePath());
        FLog.d$default("MediaModule", "handleResult copy result=" + zA, null, 4, null);
        if (zA) {
            long length = file.length();
            FLog.d$default("MediaModule", "handleResult compressWhenChooseImage : " + this.c + ", isOriginal: " + this.d, null, 4, null);
            if (!this.c || this.d) {
                fileA = file;
            } else {
                float fC = com.finogeeks.lib.applet.modules.ext.n.c(file);
                fileA = a(file);
                String absolutePath = fileA.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "dstFile.absolutePath");
                String absolutePath2 = fileA.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "dstFile.absolutePath");
                com.finogeeks.lib.applet.modules.ext.n.a(absolutePath, absolutePath2, fC);
            }
            long length2 = fileA.length();
            FLog.d$default("MediaModule", "handleResult: file:" + file.getAbsolutePath() + " dstFile:" + fileA.getAbsolutePath(), null, 4, null);
            FLog.d$default("MediaModule", "handleResult: size:" + length + " dstSize:" + length2, null, 4, null);
            StringBuilder sb = new StringBuilder(FinFileResourceUtil.SCHEME);
            sb.append(fileA.getName());
            jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, sb.toString());
            jSONObject.put("size", s.c(fileA.getAbsolutePath()));
            jSONObject.put("fileType", "image");
        } else {
            jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, "file:" + path);
            jSONObject.put("size", s.c(path));
            jSONObject.put("fileType", "image");
        }
        return jSONObject;
    }

    private final File a(File file) throws Throwable {
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        String strB = u.b(name);
        if (StringsKt.isBlank(strB)) {
            return file;
        }
        if (StringsKt.equals(strB, "png", true)) {
            com.finogeeks.lib.applet.modules.ext.n.a(file.getAbsolutePath(), file.getAbsolutePath(), Bitmap.CompressFormat.PNG, 409600L);
        } else if (StringsKt.equals(strB, "jpg", true) || StringsKt.equals(strB, "jpeg", true)) {
            com.finogeeks.lib.applet.modules.ext.n.a(file.getAbsolutePath(), file.getAbsolutePath(), Bitmap.CompressFormat.JPEG, 409600L);
        }
        return file;
    }
}
