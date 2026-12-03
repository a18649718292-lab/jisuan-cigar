package com.finogeeks.lib.applet.api.p003q;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.file.FileDescriptorHandler;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.f.a.p005a.EasyPhotosRequest;
import com.finogeeks.lib.applet.h.compressor.CompressOptions;
import com.finogeeks.lib.applet.h.compressor.VideoCompressor;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.model.FileInfo;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerData;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.e0;
import com.finogeeks.lib.applet.utils.u0;
import com.finogeeks.lib.applet.widget.LoadingDialog;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0011J'\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0011J'\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010!J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010!J9\u0010/\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010A\u001a\n @*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010D\u001a\n @*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR'\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00109\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u00109\u001a\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00109\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u00109\u001a\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/VideoModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "chooseVideo", "chooseVideoByAlbum", "chooseVideoByCamera", "chooseVideoByMediaPicker", "params", "compressVideo", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "dismissLoadingDialog", "exitPictureInPicture", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getVideoInfo", "Lcom/finogeeks/lib/applet/model/FileInfo;", "fileInfo", "handleResult", "(Lcom/finogeeks/lib/applet/model/FileInfo;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "previewVideo", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "scopeRequest", "saveVideoToPhotosAlbum", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "textId", "showLoadingDialog", "(I)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig$delegate", "Lkotlin/Lazy;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "cameraVideoFileInfo", "Lcom/finogeeks/lib/applet/model/FileInfo;", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "contentResolver", "Landroid/content/ContentResolver;", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ExecutorService;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "loadingDialog", "Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "", "orientationMap$delegate", "getOrientationMap", "()Ljava/util/Map;", "orientationMap", "Landroid/media/MediaMetadataRetriever;", "retriever$delegate", "getRetriever", "()Landroid/media/MediaMetadataRetriever;", "retriever", "", "shouldCompressVideoForChoosingVideo", "Z", "Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider$delegate", "getStoreDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoModule extends BaseApi {
    static final /* synthetic */ KProperty[] m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoModule.class), "retriever", "getRetriever()Landroid/media/MediaMetadataRetriever;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoModule.class), "orientationMap", "getOrientationMap()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoModule.class), "appConfig", "getAppConfig()Lcom/finogeeks/lib/applet/config/AppConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoModule.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoModule.class), "storeDirProvider", "getStoreDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;"))};
    private final FragmentActivity a;
    private final ContentResolver b;
    private FileInfo c;
    private final ExecutorService d;
    private final Lazy e;
    private boolean f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private LoadingDialog k;
    private final Host l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$a */
    /* JADX INFO: compiled from: VideoModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$a0 */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class a0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback, String str) {
            super(0);
            this.b = appletScopeManager;
            this.c = scopeRequest;
            this.d = iCallback;
            this.e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) this.c.getRequestScopeList())).getScope(), false);
            CallbackHandlerKt.disableAuthorized(this.d, this.e);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$b */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class b extends Lambda implements Function0<AppConfig> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppConfig invoke() {
            return VideoModule.this.l.getAppConfig();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$b0 */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class b0 extends Lambda implements Function0<AppletStoreDirProvider> {
        b0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletStoreDirProvider invoke() {
            return AppletStoreDirProvider.INSTANCE.createByAppConfig(VideoModule.this.a, VideoModule.this.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$c */
    /* JADX INFO: compiled from: VideoModule.kt */
    public static final class c implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ String c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ ICallback e;

        c(String str, JSONObject jSONObject, ICallback iCallback) {
            this.c = str;
            this.d = jSONObject;
            this.e = iCallback;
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
            if (Intrinsics.areEqual(strValueOf, VideoModule.this.a.getString(R.string.fin_applet_album))) {
                VideoModule.this.d(this.c, this.d, this.e);
            } else if (Intrinsics.areEqual(strValueOf, VideoModule.this.a.getString(R.string.fin_applet_camera))) {
                VideoModule.this.c(this.c, this.d, this.e);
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$c0 */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class c0 extends Lambda implements Function0<AppletTempDirProvider> {
        c0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(VideoModule.this.a, VideoModule.this.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$d */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(JSONObject jSONObject) {
            super(0);
            this.c = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VideoModule.this.f = this.c.optBoolean("compressed");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$e */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ICallback iCallback, String str) {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f */
    /* JADX INFO: compiled from: VideoModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;
        final /* synthetic */ JSONObject f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f$a */
        /* JADX INFO: compiled from: VideoModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: VideoModule.kt */
            static final class C0042a extends Lambda implements Function1<String[], Unit> {
                C0042a() {
                    super(1);
                }

                public final void a(String[] it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    f.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    f fVar = f.this;
                    CallbackHandlerKt.unauthorized(fVar.d, fVar.e, it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                    a(strArr);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f$a$b */
            /* JADX INFO: compiled from: VideoModule.kt */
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
                    f.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                    f fVar = f.this;
                    CallbackHandlerKt.disableAuthorized(fVar.d, fVar.e);
                }
            }

            a() {
                super(3);
            }

            public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
                Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
                Intrinsics.checkParameterIsNotNull(permission, "permission");
                Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
                PermissionKt.askForPermissions(VideoModule.this.a, scopeBean.getDetailDesc(VideoModule.this.l), permission).onGranted(onGranted).onDenied(new C0042a()).onDisallowByApplet((Function0<Unit>) new b()).go();
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
                a(appletScopeBean, str, function0);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f$b */
        /* JADX INFO: compiled from: VideoModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Ref.ObjectRef c;
            final /* synthetic */ a d;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$f$b$a */
            /* JADX INFO: compiled from: VideoModule.kt */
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
                    f.this.c.authResultCallback(AppletScopeBean.SCOPE_CAMERA, true);
                    String strOptString = f.this.f.optString(UserMessageType.CAMERA, CameraParams.DEVICE_POSITION_FACING_BACK);
                    int iOptInt = f.this.f.optInt("maxDuration", 60);
                    f fVar = f.this;
                    VideoModule.this.f = fVar.f.optBoolean("compressed");
                    EasyPhotosRequest easyPhotosRequest = new EasyPhotosRequest(VideoModule.this.a);
                    easyPhotosRequest.a("VIDEO");
                    easyPhotosRequest.a(Intrinsics.areEqual(strOptString, CameraParams.DEVICE_POSITION_FACING_FRONT));
                    easyPhotosRequest.a(iOptInt * 1000);
                    String dir = VideoModule.this.g().getDirForWrite().getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(dir, "dir");
                    easyPhotosRequest.b(dir);
                    easyPhotosRequest.a(f.this.g, PointerIconCompat.TYPE_GRAB);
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
        f(AppletScopeManager appletScopeManager, ICallback iCallback, String str, JSONObject jSONObject, String str2) {
            super(1);
            this.c = appletScopeManager;
            this.d = iCallback;
            this.e = str;
            this.f = jSONObject;
            this.g = str2;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$g */
    /* JADX INFO: compiled from: VideoModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMediaPickerAppletHandler c;
        final /* synthetic */ List d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ JSONObject f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$g$a */
        /* JADX INFO: compiled from: VideoModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "isOriginal", "", "fileList", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function2<Boolean, List<? extends FileInfo>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: VideoModule.kt */
            static final class RunnableC0043a implements Runnable {
                final /* synthetic */ FileInfo c;

                RunnableC0043a(FileInfo fileInfo) {
                    this.c = fileInfo;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    g gVar = g.this;
                    VideoModule.this.a(this.c, gVar.e);
                }
            }

            a() {
                super(2);
            }

            public final void a(boolean z, List<FileInfo> list) {
                if (list == null || list.isEmpty()) {
                    g.this.e.onFail();
                    return;
                }
                FileInfo fileInfo = (FileInfo) CollectionsKt.first((List) list);
                g gVar = g.this;
                VideoModule.this.f = gVar.f.optBoolean("compressed");
                VideoModule.this.d.execute(new RunnableC0043a(fileInfo));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends FileInfo> list) {
                a(bool.booleanValue(), list);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$g$b */
        /* JADX INFO: compiled from: VideoModule.kt */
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
                CallbackHandlerKt.cancelAsFail(g.this.e);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$g$c */
        /* JADX INFO: compiled from: VideoModule.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            c() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                g gVar = g.this;
                CallbackHandlerKt.unauthorized(gVar.e, gVar.g, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(IMediaPickerAppletHandler iMediaPickerAppletHandler, List list, ICallback iCallback, JSONObject jSONObject, String str) {
            super(0);
            this.c = iMediaPickerAppletHandler;
            this.d = list;
            this.e = iCallback;
            this.f = jSONObject;
            this.g = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.c.chooseMedia(VideoModule.this.a, VideoModule.this.l.getAppId(), 1, false, this.d, new a(), new b(), new c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$h */
    /* JADX INFO: compiled from: VideoModule.kt */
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$i */
    /* JADX INFO: compiled from: VideoModule.kt */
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$j */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class j extends Lambda implements Function0<Unit> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VideoModule.this.a(R.string.fin_applet_compress_video_tip);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$k */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class k extends Lambda implements Function1<VideoCompressor.a, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(VideoCompressor.a compressResult) throws JSONException {
            Intrinsics.checkParameterIsNotNull(compressResult, "compressResult");
            ICallback iCallback = this.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + compressResult.a().getName());
            jSONObject.put("size", compressResult.a().length() / ((long) 1024));
            iCallback.onSuccess(jSONObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VideoCompressor.a aVar) throws JSONException {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$l */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class l extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(Throwable throwable) {
            Intrinsics.checkParameterIsNotNull(throwable, "throwable");
            this.b.onFail(CallbackHandlerKt.apiFail("compressVideo", throwable));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$m */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class m extends Lambda implements Function0<Unit> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VideoModule.this.b();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$n */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class n extends Lambda implements Function1<u0, JSONObject> {
        final /* synthetic */ String c;
        final /* synthetic */ Uri d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, Uri uri) {
            super(1);
            this.c = str;
            this.d = uri;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke(u0 it) throws Throwable {
            boolean zA;
            String str;
            Intrinsics.checkParameterIsNotNull(it, "it");
            String strA = com.finogeeks.lib.applet.utils.b0.a(UUID.randomUUID().toString());
            String str2 = "tmp_" + strA + com.finogeeks.lib.applet.utils.s.d(this.c);
            File dirForWrite = VideoModule.this.g().getDirForWrite();
            File file = new File(dirForWrite, str2);
            try {
                if (VideoModule.this.f) {
                    VideoCompressor videoCompressor = VideoCompressor.a;
                    Context context = VideoModule.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    CompressOptions.b bVar = CompressOptions.g;
                    Context context2 = VideoModule.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    Uri uri = this.d;
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "videoFile.absolutePath");
                    zA = VideoCompressor.a(videoCompressor, context, bVar.b(context2, uri, absolutePath), null, 4, null).b();
                } else {
                    zA = com.finogeeks.lib.applet.utils.s.a(VideoModule.this.b.openInputStream(this.d), file.getAbsolutePath());
                }
                if (zA) {
                    str = FinFileResourceUtil.SCHEME + str2;
                } else {
                    str = "file:" + this.c;
                }
                VideoModule.this.e().setDataSource(file.getAbsolutePath());
                Bitmap frameAtTime = VideoModule.this.e().getFrameAtTime(-1L);
                int iIntValue = com.finogeeks.lib.applet.modules.ext.s.a(frameAtTime != null ? Integer.valueOf(frameAtTime.getWidth()) : null).intValue();
                int iIntValue2 = com.finogeeks.lib.applet.modules.ext.s.a(frameAtTime != null ? Integer.valueOf(frameAtTime.getHeight()) : null).intValue();
                if (frameAtTime != null) {
                    frameAtTime = Bitmap.createScaledBitmap(frameAtTime, iIntValue / 4, iIntValue2 / 4, false);
                }
                String str3 = "tmp_" + strA + ".png";
                com.finogeeks.lib.applet.utils.s.a(new File(dirForWrite, str3), frameAtTime, Bitmap.CompressFormat.PNG, 50);
                String str4 = FinFileResourceUtil.SCHEME + str3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, str);
                    jSONObject.put("coverImagePath", str4);
                    String strExtractMetadata = VideoModule.this.e().extractMetadata(9);
                    jSONObject.put("duration", com.finogeeks.lib.applet.modules.ext.s.a(strExtractMetadata != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata)) : null).intValue() / 1000);
                    jSONObject.put("size", com.finogeeks.lib.applet.utils.s.c(file.getAbsolutePath()));
                    jSONObject.put("width", iIntValue);
                    jSONObject.put("height", iIntValue2);
                    return jSONObject;
                } catch (Throwable th) {
                    throw new IllegalStateException(th);
                }
            } catch (FileNotFoundException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$o */
    /* JADX INFO: compiled from: VideoModule.kt */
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
            VideoModule.this.a(VideoModule.this.f ? R.string.fin_applet_compress_video_tip : R.string.fin_applet_loading_tip);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$p */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class p extends Lambda implements Function1<JSONObject, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(JSONObject result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.b.onSuccess(result);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
            a(jSONObject);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$q */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class q extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.printStackTrace();
            this.b.onFail();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$r */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class r extends Lambda implements Function0<Unit> {
        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VideoModule.this.b();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$s */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class s extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ AppletScopeManager e;
        final /* synthetic */ ScopeRequest f;
        final /* synthetic */ ICallback g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, JSONObject jSONObject, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback) {
            super(1);
            this.c = str;
            this.d = jSONObject;
            this.e = appletScopeManager;
            this.f = scopeRequest;
            this.g = iCallback;
        }

        public final void a(boolean z) {
            if (z) {
                VideoModule.this.a(this.c, this.d, this.e, this.f, this.g);
            } else {
                this.e.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, false);
                CallbackHandlerKt.authDeny(this.g, this.c);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$t */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class t implements Runnable {
        final /* synthetic */ FileInfo c;
        final /* synthetic */ ICallback d;

        t(FileInfo fileInfo, ICallback iCallback) {
            this.c = fileInfo;
            this.d = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoModule.this.a(this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$u */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class u implements Runnable {
        final /* synthetic */ ICallback c;

        u(ICallback iCallback) {
            this.c = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoModule videoModule = VideoModule.this;
            FileInfo fileInfo = videoModule.c;
            if (fileInfo == null) {
                Intrinsics.throwNpe();
            }
            videoModule.a(fileInfo, this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$v */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class v extends Lambda implements Function0<Map<String, String>> {
        public static final v b = new v();

        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, String> invoke() {
            return MapsKt.mutableMapOf(TuplesKt.to("0", com.umeng.analytics.pro.f.R), TuplesKt.to("90", "right"), TuplesKt.to("180", "down"), TuplesKt.to("270", "left"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$w */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class w extends Lambda implements Function0<MediaMetadataRetriever> {
        public static final w b = new w();

        w() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MediaMetadataRetriever invoke() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$x */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(JSONObject jSONObject, ICallback iCallback) {
            super(0);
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
            JSONObject jSONObject = this.c;
            if (jSONObject == null || com.finogeeks.lib.applet.modules.ext.q.a(jSONObject)) {
                this.d.onFail();
                return;
            }
            String filePath = this.c.optString(ImageEditeActivity.EXTRA_FILE_PATH);
            if (TextUtils.isEmpty(filePath)) {
                this.d.onFail();
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
            if (!StringsKt.startsWith$default(filePath, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                this.d.onFail();
                return;
            }
            File localFile = VideoModule.this.c().getLocalFile(VideoModule.this.a, filePath);
            if (!localFile.exists()) {
                this.d.onFail();
                return;
            }
            String strD = com.finogeeks.lib.applet.utils.s.d(VideoModule.this.a, Uri.fromFile(localFile));
            if (strD == null || strD.length() == 0 || !StringsKt.startsWith$default(strD, "video/", false, 2, (Object) null)) {
                this.d.onFail();
                return;
            }
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory.mkdirs();
            }
            if (com.finogeeks.lib.applet.utils.s.a(VideoModule.this.a, localFile, externalStoragePublicDirectory, String.valueOf(System.currentTimeMillis()) + com.finogeeks.lib.applet.utils.s.d(filePath), strD) != null) {
                this.d.onSuccess(null);
            } else {
                this.d.onFail();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$y */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class y extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ x d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, x xVar) {
            super(0);
            this.b = appletScopeManager;
            this.c = scopeRequest;
            this.d = xVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) this.c.getRequestScopeList())).getScope(), true);
            this.d.invoke2();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.m$z */
    /* JADX INFO: compiled from: VideoModule.kt */
    static final class z extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback, String str) {
            super(1);
            this.b = appletScopeManager;
            this.c = scopeRequest;
            this.d = iCallback;
            this.e = str;
        }

        public final void a(String[] deniedPermissions) {
            Intrinsics.checkParameterIsNotNull(deniedPermissions, "deniedPermissions");
            this.b.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) this.c.getRequestScopeList())).getScope(), false);
            CallbackHandlerKt.unauthorized(this.d, this.e, deniedPermissions);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.l = host;
        FragmentActivity l2 = host.getL();
        this.a = l2;
        this.b = l2.getContentResolver();
        this.d = Executors.newSingleThreadExecutor();
        this.e = LazyKt.lazy(w.b);
        this.g = LazyKt.lazy(v.b);
        this.h = LazyKt.lazy(new b());
        this.i = LazyKt.lazy(new c0());
        this.j = LazyKt.lazy(new b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig c() {
        Lazy lazy = this.h;
        KProperty kProperty = m[2];
        return (AppConfig) lazy.getValue();
    }

    private final Map<String, String> d() {
        Lazy lazy = this.g;
        KProperty kProperty = m[1];
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaMetadataRetriever e() {
        Lazy lazy = this.e;
        KProperty kProperty = m[0];
        return (MediaMetadataRetriever) lazy.getValue();
    }

    private final AppletStoreDirProvider f() {
        Lazy lazy = this.j;
        KProperty kProperty = m[4];
        return (AppletStoreDirProvider) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider g() {
        Lazy lazy = this.i;
        KProperty kProperty = m[3];
        return (AppletTempDirProvider) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Page pageR;
        PageCore pageCore;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("VideoModule", "invoke event=" + event + " param=" + param, null, 4, null);
        if (Intrinsics.areEqual("exitPictureInPicture", event)) {
            a(callback);
            return;
        }
        if (Intrinsics.areEqual("chooseVideo", event)) {
            a(event, param, callback);
            return;
        }
        if (Intrinsics.areEqual("previewVideo", event)) {
            c(param, callback);
            return;
        }
        if (Intrinsics.areEqual("saveVideoToPhotosAlbum", event)) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.l.getAppId());
            ScopeRequest scopeRequest = new ScopeRequest();
            scopeRequest.addScope(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM);
            appletScopeManager.requestScope(this.l, scopeRequest, new s(event, param, appletScopeManager, scopeRequest, callback));
            return;
        }
        if (Intrinsics.areEqual("compressVideo", event)) {
            a(param, callback);
            return;
        }
        if (Intrinsics.areEqual("getVideoInfo", event)) {
            b(param, callback);
            return;
        }
        if (!Intrinsics.areEqual("operateVideoPlayer", event) || (pageR = this.l.r()) == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        String string = param.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "param.toString()");
        pageCore.d(string, callback);
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        Uri uri;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (resultCode != -1) {
            CallbackHandlerKt.cancelAsFail(callback);
            return;
        }
        if (requestCode != 1019) {
            if (requestCode != 1020) {
                return;
            }
            Photo photoA = com.finogeeks.lib.applet.f.a.p005a.c.a.a(data);
            if (photoA == null) {
                callback.onFail();
                return;
            }
            File file = new File(photoA.path);
            this.c = new FileInfo(Build.VERSION.SDK_INT >= 24 ? com.finogeeks.lib.applet.utils.s.a(this.a, file) : Uri.fromFile(file), file.getAbsolutePath());
            this.d.execute(new u(callback));
            return;
        }
        if (data == null) {
            callback.onFail();
            return;
        }
        ClipData clipData = data.getClipData();
        if (clipData == null) {
            uri = data.getData();
        } else {
            int itemCount = clipData.getItemCount();
            if (itemCount < 1) {
                callback.onFail();
                return;
            }
            ClipData.Item itemAt = null;
            for (int i2 = 0; i2 < itemCount; i2++) {
                itemAt = clipData.getItemAt(i2);
                if (itemAt != null) {
                    break;
                }
            }
            if (itemAt == null) {
                callback.onFail();
                return;
            }
            uri = itemAt.getUri();
        }
        String strE = com.finogeeks.lib.applet.utils.s.e(this.a, uri);
        if (uri == null || TextUtils.isEmpty(strE)) {
            callback.onFail();
            return;
        }
        if (strE != null && !StringsKt.contains$default((CharSequence) strE, '.', false, 2, (Object) null)) {
            strE = strE + '.' + com.finogeeks.lib.applet.utils.s.b(this.a, uri);
        }
        this.d.execute(new t(new FileInfo(uri, strE), callback));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str, JSONObject jSONObject, ICallback iCallback) {
        String appId = this.l.getAppId();
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.a, appId);
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_CAMERA);
        appletScopeManager.requestScope(this.l, scopeRequest, new f(appletScopeManager, iCallback, str, jSONObject, appId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str, JSONObject jSONObject, ICallback iCallback) {
        try {
            Object objNewInstance = Class.forName("com.finogeeks.mop.picker.MediaPickerAppletHandler").getConstructor(null).newInstance(null);
            if (objNewInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler");
            }
            IMediaPickerAppletHandler iMediaPickerAppletHandler = (IMediaPickerAppletHandler) objNewInstance;
            boolean zHasImageEngineDelegate = iMediaPickerAppletHandler.hasImageEngineDelegate();
            List listListOf = CollectionsKt.listOf("video");
            if (!zHasImageEngineDelegate) {
                b(str, jSONObject, iCallback);
                return;
            }
            String[] permissionList = PermissionConfig.getReadPermissionArray(this.a, listListOf);
            FragmentActivity fragmentActivity = this.a;
            Intrinsics.checkExpressionValueIsNotNull(permissionList, "permissionList");
            PermissionKt.askForPermissions(fragmentActivity, null, (String[]) Arrays.copyOf(permissionList, permissionList.length)).onGranted(new g(iMediaPickerAppletHandler, listListOf, iCallback, jSONObject, str)).onDenied(new h(iCallback, str)).onDisallowByApplet((Function0<Unit>) new i(iCallback, str)).go();
        } catch (Exception e2) {
            e2.printStackTrace();
            b(str, jSONObject, iCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        LoadingDialog loadingDialog = this.k;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.k = null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    private final void b(JSONObject jSONObject, ICallback iCallback) {
        boolean z2;
        if (jSONObject != null && !jSONObject.has("src")) {
            iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "getVideoInfo:fail parameter error: parameter.src should be String instead of Undefined"));
        }
        String strValueOf = String.valueOf(jSONObject != null ? jSONObject.opt("src") : null);
        if (TextUtils.isEmpty(strValueOf)) {
            iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "src path not be supported"));
        }
        if (URLUtil.isNetworkUrl(strValueOf)) {
            iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "src path not be supported"));
        }
        if (!FileDescriptorHandler.c.c(strValueOf) && !FileDescriptorHandler.c.b(strValueOf) && !FileDescriptorHandler.c.a(strValueOf)) {
            iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "src path not be supported"));
            return;
        }
        String localPath = c().getLocalFileAbsolutePath(getContext(), strValueOf);
        Intrinsics.checkExpressionValueIsNotNull(localPath, "localPath");
        if (localPath.length() == 0) {
            iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "src path not be supported"));
            return;
        }
        File file = new File(localPath);
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.exists() && file.exists()) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(localPath);
                JSONObject jSONObject2 = new JSONObject();
                String strValueOf2 = String.valueOf(mediaMetadataRetriever.extractMetadata(24));
                if (TextUtils.isEmpty(strValueOf2)) {
                    z2 = true;
                } else {
                    String str = d().get(strValueOf2);
                    if (Intrinsics.areEqual(str, "left") || Intrinsics.areEqual(str, "right")) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                jSONObject2.put("orientation", com.umeng.analytics.pro.f.R);
                jSONObject2.put("type", mediaMetadataRetriever.extractMetadata(12));
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                Float fValueOf = strExtractMetadata != null ? Float.valueOf(Float.parseFloat(strExtractMetadata)) : null;
                if (fValueOf != null) {
                    String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fValueOf.floatValue() / 1000)}, 1));
                    Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(this, *args)");
                    jSONObject2.put("duration", Float.valueOf(Float.parseFloat(str2)));
                }
                jSONObject2.put("size", MathKt.roundToInt(file.length() / 1024.0f));
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(z2 ? 19 : 18);
                if (strExtractMetadata2 != null) {
                    jSONObject2.put("height", Integer.parseInt(strExtractMetadata2));
                } else {
                    jSONObject2.put("height", 0);
                }
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(z2 ? 18 : 19);
                if (strExtractMetadata3 != null) {
                    jSONObject2.put("width", Integer.parseInt(strExtractMetadata3));
                } else {
                    jSONObject2.put("width", 0);
                }
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(localPath);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i2 = 0; i2 < trackCount; i2++) {
                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                            Intrinsics.checkExpressionValueIsNotNull(trackFormat, "extractor.getTrackFormat(i)");
                            String string = trackFormat.getString("mime");
                            if (string != null && StringsKt.startsWith$default(string, "video", false, 2, (Object) null) && trackFormat.containsKey("frame-rate")) {
                                jSONObject2.put("fps", trackFormat.getInteger("frame-rate"));
                            }
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    mediaExtractor.release();
                    if (!jSONObject2.has("fps")) {
                        jSONObject2.put("fps", 0);
                    }
                    String it = mediaMetadataRetriever.extractMetadata(20);
                    if (it != null) {
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        jSONObject2.put("bitrate", Integer.parseInt(it) / 1000);
                    }
                    jSONObject2.put("errMsg", "getVideoInfo:ok");
                    mediaMetadataRetriever.release();
                    iCallback.onSuccess(jSONObject2);
                    return;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            } catch (Throwable unused) {
                iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "can‘t get info from video File"));
                return;
            }
        }
        iCallback.onFail(CallbackHandlerKt.apiFail("getVideoInfo", "fail can‘t get info from video File"));
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"chooseVideo", "previewVideo", "saveVideoToPhotosAlbum", "compressVideo", "exitPictureInPicture", "getVideoInfo", "operateVideoPlayer"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FileInfo fileInfo, ICallback iCallback) {
        Uri uri = fileInfo.getUri();
        String path = fileInfo.getPath();
        if (uri != null && !TextUtils.isEmpty(path)) {
            com.finogeeks.lib.applet.utils.h.a(new n(path, uri)).c(new o()).b(new p(iCallback)).a(new q(iCallback)).b(new r()).a();
        } else {
            iCallback.onFail();
        }
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject != null && !com.finogeeks.lib.applet.modules.ext.q.a(jSONObject)) {
            String url = jSONObject.optString(ImagesContract.URL, "");
            if (TextUtils.isEmpty(url)) {
                FLog.w$default("VideoModule", "urls is null", null, 4, null);
                iCallback.onFail();
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("autoplay", false);
            Intrinsics.checkExpressionValueIsNotNull(url, "url");
            if (StringsKt.startsWith$default(url, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                String strConvertFinFilePath = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.a, c(), url, true);
                if (strConvertFinFilePath == null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail("previewVideo", "url not exist"));
                    return;
                }
                if (!new File(strConvertFinFilePath).exists()) {
                    FLog.d$default("VideoModule", "The url(" + url + ") is not exists.", null, 4, null);
                    iCallback.onFail(CallbackHandlerKt.apiFail("previewVideo", "url not exist"));
                    return;
                }
                url = strConvertFinFilePath;
            } else if (!com.finogeeks.lib.applet.modules.ext.u.f(url)) {
                File sourceFile = c().getMiniAppSourcePendingFile(this.a, url);
                if (sourceFile.exists()) {
                    Intrinsics.checkExpressionValueIsNotNull(sourceFile, "sourceFile");
                    url = sourceFile.getAbsolutePath();
                } else {
                    File file = new File(url);
                    url = file.exists() ? file.getAbsolutePath() : null;
                }
                if (url == null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail("previewVideo", "url not exist"));
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            MediaViewerData mediaViewerData = new MediaViewerData(2, url);
            mediaViewerData.setAutoPlay(zOptBoolean);
            mediaViewerData.setThumbnailFromVideo(true);
            arrayList.add(mediaViewerData);
            FragmentActivity fragmentActivity = this.a;
            String appId = this.l.getAppId();
            String absolutePath = f().getDirForWrite().getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "storeDirProvider.getDirForWrite().absolutePath");
            IntentsKt.a(fragmentActivity, appId, arrayList, 0, absolutePath, (View) null, 16, (Object) null);
            iCallback.onSuccess(null);
            return;
        }
        iCallback.onFail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        b();
        LoadingDialog loadingDialogA = new LoadingDialog(this.a, this.l.getAppConfig()).a(i2);
        this.k = loadingDialogA;
        if (loadingDialogA != null) {
            loadingDialogA.show();
        }
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject != null && !com.finogeeks.lib.applet.modules.ext.q.a(jSONObject)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sourceType");
            if (jSONArrayOptJSONArray == null) {
                iCallback.onFail();
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            if (length < 1) {
                iCallback.onFail();
                return;
            }
            if (length == 1) {
                if (Intrinsics.areEqual("album", jSONArrayOptJSONArray.optString(0))) {
                    d(str, jSONObject, iCallback);
                    return;
                } else {
                    c(str, jSONObject, iCallback);
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < length; i2++) {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                if (Intrinsics.areEqual("album", strOptString)) {
                    arrayList.add(new BottomSheetMenuItem(getContext(), i2, this.a.getString(R.string.fin_applet_album), (Drawable) null));
                } else if (Intrinsics.areEqual(UserMessageType.CAMERA, strOptString)) {
                    arrayList.add(new BottomSheetMenuItem(getContext(), i2, this.a.getString(R.string.fin_applet_camera), (Drawable) null));
                }
            }
            arrayList.add(new BottomSheetMenuItem(getContext(), length, this.a.getString(R.string.fin_applet_cancel), (Drawable) null));
            new BottomSheet.Builder(this.a, ThemeModeUtil.getBottomSheetStyle(this.l.getFinAppConfig().getUiConfig(), this.a)).setMenuItems(arrayList).setListener(new c(str, jSONObject, iCallback)).show();
            return;
        }
        iCallback.onFail();
    }

    private final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        e0.a.c(this.a, false, PointerIconCompat.TYPE_ZOOM_OUT, new d(jSONObject), new e(iCallback, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JSONObject jSONObject, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback) {
        com.finogeeks.lib.applet.modules.ext.a.a(this.a, new y(appletScopeManager, scopeRequest, new x(jSONObject, iCallback)), new z(appletScopeManager, scopeRequest, iCallback, str), new a0(appletScopeManager, scopeRequest, iCallback, str));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x010b A[Catch: all -> 0x01fc, TryCatch #0 {all -> 0x01fc, blocks: (B:3:0x000a, B:6:0x0022, B:8:0x003a, B:11:0x0042, B:17:0x0083, B:24:0x0097, B:26:0x009f, B:63:0x01ac, B:27:0x00ba, B:29:0x00c2, B:30:0x00e3, B:32:0x00eb, B:33:0x010b, B:34:0x0126, B:37:0x0130, B:39:0x0136, B:41:0x013c, B:43:0x0143, B:45:0x0158, B:47:0x0167, B:52:0x0180, B:54:0x018a, B:56:0x0199, B:58:0x01a0, B:59:0x01a3, B:61:0x01a8, B:64:0x01f2), top: B:69:0x000a }] */
    private final void a(JSONObject jSONObject, ICallback iCallback) {
        CompressOptions.a aVarB;
        try {
            String src = jSONObject.getString("src");
            String strOptString = jSONObject.optString("quality");
            Intrinsics.checkExpressionValueIsNotNull(src, "src");
            File file = null;
            if (StringsKt.startsWith$default(src, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                AbsAppletDirProvider.Companion companion = AbsAppletDirProvider.INSTANCE;
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                file = new File(companion.convertFinFilePath(context, c(), src));
            }
            if (file != null && file.exists()) {
                File file2 = new File(g().getDirForWrite(), "tmp_" + com.finogeeks.lib.applet.utils.b0.a(file.getAbsolutePath()) + "." + FilesKt.getExtension(file));
                if (TextUtils.isEmpty(strOptString)) {
                    if (!jSONObject.has("bitrate") && !jSONObject.has("fps") && !jSONObject.has("resolution")) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + file.getName());
                        jSONObject2.put("size", file.length() / ((long) 1024));
                        iCallback.onSuccess(jSONObject2);
                        return;
                    }
                    int iOptInt = jSONObject.optInt("bitrate", -1);
                    int iOptInt2 = jSONObject.optInt("fps", -1);
                    float fOptDouble = (float) jSONObject.optDouble("resolution", -1.0d);
                    if (iOptInt <= 0 && iOptInt2 <= 0 && fOptDouble <= 0.0f) {
                        iCallback.onFail(CallbackHandlerKt.apiFail("compressVideo", "Invalid data"));
                        return;
                    }
                    CompressOptions.b bVar = CompressOptions.g;
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "srcFile.absolutePath");
                    CompressOptions.a aVarA = bVar.a(absolutePath);
                    if (iOptInt > 0) {
                        aVarA.a(iOptInt * 1000);
                    }
                    if (iOptInt2 > 0) {
                        aVarA.b(iOptInt2);
                    }
                    if (fOptDouble > 0) {
                        aVarA.b(fOptDouble);
                    }
                    aVarB = aVarA;
                } else if (strOptString != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1078030475) {
                        if (iHashCode != 107348) {
                            if (iHashCode == 3202466 && strOptString.equals("high")) {
                                CompressOptions.b bVar2 = CompressOptions.g;
                                String absolutePath2 = file.getAbsolutePath();
                                Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "srcFile.absolutePath");
                                aVarB = bVar2.b(absolutePath2).b(0.8f).a(1280000).b(25);
                            } else {
                                CompressOptions.b bVar3 = CompressOptions.g;
                                String absolutePath3 = file.getAbsolutePath();
                                Intrinsics.checkExpressionValueIsNotNull(absolutePath3, "srcFile.absolutePath");
                                aVarB = bVar3.b(absolutePath3).b(0.8f).a(1280000).b(25);
                            }
                        } else if (strOptString.equals("low")) {
                            CompressOptions.b bVar4 = CompressOptions.g;
                            String absolutePath4 = file.getAbsolutePath();
                            Intrinsics.checkExpressionValueIsNotNull(absolutePath4, "srcFile.absolutePath");
                            aVarB = bVar4.b(absolutePath4).b(0.3f).a(650000).b(25);
                        } else {
                            CompressOptions.b bVar5 = CompressOptions.g;
                            String absolutePath5 = file.getAbsolutePath();
                            Intrinsics.checkExpressionValueIsNotNull(absolutePath5, "srcFile.absolutePath");
                            aVarB = bVar5.b(absolutePath5).b(0.8f).a(1280000).b(25);
                        }
                    } else if (strOptString.equals("medium")) {
                        CompressOptions.b bVar6 = CompressOptions.g;
                        String absolutePath6 = file.getAbsolutePath();
                        Intrinsics.checkExpressionValueIsNotNull(absolutePath6, "srcFile.absolutePath");
                        aVarB = bVar6.b(absolutePath6).b(0.5f).a(DurationKt.NANOS_IN_MILLIS).b(25);
                    } else {
                        CompressOptions.b bVar7 = CompressOptions.g;
                        String absolutePath7 = file.getAbsolutePath();
                        Intrinsics.checkExpressionValueIsNotNull(absolutePath7, "srcFile.absolutePath");
                        aVarB = bVar7.b(absolutePath7).b(0.8f).a(1280000).b(25);
                    }
                } else {
                    CompressOptions.b bVar8 = CompressOptions.g;
                    String absolutePath8 = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath8, "srcFile.absolutePath");
                    aVarB = bVar8.b(absolutePath8).b(0.8f).a(1280000).b(25);
                }
                VideoCompressor videoCompressor = VideoCompressor.a;
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                String absolutePath9 = file2.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath9, "dstFile.absolutePath");
                videoCompressor.a(context2, aVarB.a(absolutePath9).a()).c(new j()).b(new k(iCallback)).a(new l(iCallback)).b(new m()).a();
                return;
            }
            iCallback.onFail(CallbackHandlerKt.apiFail("compressVideo", "src path not be supported"));
        } catch (Throwable th) {
            th.printStackTrace();
            iCallback.onFail(CallbackHandlerKt.apiFail("compressVideo", th));
        }
    }

    private final void a(ICallback iCallback) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (PlayerWindowManager.INSTANCE.isInPipMode(this.l)) {
            PlayerWindowManager.INSTANCE.closeAllPipMode(this.l);
            jSONObject.put("errMsg", "exitPictureInPicture:ok");
            jSONObject.put("errno", 0);
            iCallback.onSuccess(jSONObject);
            return;
        }
        jSONObject.put("errMsg", "exitPictureInPicture:fail:not in picture in picture mode now");
        jSONObject.put("errno", 1107007);
        iCallback.onFail(jSONObject);
    }
}
