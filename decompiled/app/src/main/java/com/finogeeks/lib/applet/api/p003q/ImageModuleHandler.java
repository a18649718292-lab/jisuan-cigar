package com.finogeeks.lib.applet.api.p003q;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletUsrDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.f.a.p005a.EasyPhotosRequest;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.model.Event;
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
import com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.d0;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.e0;
import com.finogeeks.lib.applet.utils.e1;
import com.finogeeks.lib.applet.utils.y;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ImageModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b$\u0010\u001eJ'\u0010(\u001a\u00020\f2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%2\u0006\u0010\u000b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010)J/\u0010/\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b1\u0010\u001eJ\u001d\u00102\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b2\u0010\u001eJ5\u00107\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR#\u0010P\u001a\n L*\u0004\u0018\u00010K0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010>\u001a\u0004\bN\u0010OR\u001c\u0010R\u001a\n L*\u0004\u0018\u00010Q0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010TR\u0016\u0010U\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010JR\u0016\u0010V\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010>\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010>\u001a\u0004\b^\u0010_R\u001b\u0010e\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010>\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "callback", "", "chooseImage", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "chooseImageByAlbum", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", UserMessageType.CAMERA, "chooseImageByCamera", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "Lorg/json/JSONArray;", "sizeType", "chooseImageByMediaPicker", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;Lorg/json/JSONArray;)V", "Ljava/io/File;", "file", "compressChooseImage", "(Ljava/io/File;)Ljava/io/File;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "compressImage", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "destroy", "()V", "editeMode", "editImage", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getLocalImgData", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "photos", "handleResult", "(Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "previewImage", "previewMedia", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "scopeRequest", "saveImageToPhotosAlbum", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig$delegate", "Lkotlin/Lazy;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "appId", "Ljava/lang/String;", "cameraImageFileInfo", "Lcom/finogeeks/lib/applet/model/FileInfo;", "chooseCount", "I", "", "compressWhenChooseImage", "Z", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "contentResolver$delegate", "getContentResolver", "()Landroid/content/ContentResolver;", "contentResolver", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isDestroy", "isOriginal", "Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider$delegate", "getStoreDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider$delegate", "getUsrDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ImageModuleHandler {
    static final /* synthetic */ KProperty[] n = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageModuleHandler.class), "contentResolver", "getContentResolver()Landroid/content/ContentResolver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageModuleHandler.class), "appConfig", "getAppConfig()Lcom/finogeeks/lib/applet/config/AppConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageModuleHandler.class), "usrDirProvider", "getUsrDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageModuleHandler.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageModuleHandler.class), "storeDirProvider", "getStoreDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;"))};
    private final FragmentActivity a;
    private final String b;
    private FileInfo c;
    private boolean d;
    private boolean e;
    private final ExecutorService f;
    private final Lazy g;
    private int h;
    private boolean i;
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;
    private final Host m;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$a */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$b */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class b extends Lambda implements Function0<AppConfig> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppConfig invoke() {
            return ImageModuleHandler.this.m.getAppConfig();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$c */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    public static final class c implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ String c;
        final /* synthetic */ SafetyApi.b d;
        final /* synthetic */ JSONArray e;
        final /* synthetic */ String f;

        c(String str, SafetyApi.b bVar, JSONArray jSONArray, String str2) {
            this.c = str;
            this.d = bVar;
            this.e = jSONArray;
            this.f = str2;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            if (this.a) {
                return;
            }
            CallbackHandlerKt.cancelAsFail(this.d);
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            if (this.a) {
                return;
            }
            String strValueOf = String.valueOf(menuItem.getTitle());
            if (Intrinsics.areEqual(strValueOf, ImageModuleHandler.this.a.getString(R.string.fin_applet_album))) {
                ImageModuleHandler.this.a(this.c, this.d, this.e);
            } else if (Intrinsics.areEqual(strValueOf, ImageModuleHandler.this.a.getString(R.string.fin_applet_camera))) {
                ImageModuleHandler imageModuleHandler = ImageModuleHandler.this;
                String str = this.c;
                String camera = this.f;
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                imageModuleHandler.a(str, camera, this.d);
            } else {
                CallbackHandlerKt.cancelAsFail(this.d);
            }
            this.a = true;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$d */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(SafetyApi.b bVar, String str) {
            super(0);
            this.b = bVar;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$e */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeBean c;
        final /* synthetic */ AppletScopeManager d;
        final /* synthetic */ String e;
        final /* synthetic */ SafetyApi.b f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$e$a */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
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
                e.this.d.authResultCallback(AppletScopeBean.SCOPE_CAMERA, true);
                EasyPhotosRequest easyPhotosRequest = new EasyPhotosRequest(ImageModuleHandler.this.a);
                easyPhotosRequest.a("IMAGE");
                easyPhotosRequest.a(Intrinsics.areEqual(e.this.e, CameraParams.DEVICE_POSITION_FACING_FRONT));
                String dir = ImageModuleHandler.this.e().getDirForWrite().getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(dir, "dir");
                easyPhotosRequest.b(dir);
                easyPhotosRequest.a(ImageModuleHandler.this.b, PointerIconCompat.TYPE_ZOOM_IN);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$e$b */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                e.this.d.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                e eVar = e.this;
                CallbackHandlerKt.unauthorized(eVar.f, eVar.g, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$e$c */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
        static final class c extends Lambda implements Function0<Unit> {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                e.this.d.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                e eVar = e.this;
                CallbackHandlerKt.disableAuthorized(eVar.f, eVar.g);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AppletScopeBean appletScopeBean, AppletScopeManager appletScopeManager, String str, SafetyApi.b bVar, String str2) {
            super(1);
            this.c = appletScopeBean;
            this.d = appletScopeManager;
            this.e = str;
            this.f = bVar;
            this.g = str2;
        }

        public final void a(boolean z) {
            if (z) {
                PermissionKt.askForPermissions(ImageModuleHandler.this.a, this.c.getDetailDesc(ImageModuleHandler.this.m), "android.permission.CAMERA").onGranted(new a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new c()).go();
            } else {
                this.d.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                CallbackHandlerKt.authDeny(this.f, this.g);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$f */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMediaPickerAppletHandler c;
        final /* synthetic */ JSONArray d;
        final /* synthetic */ List e;
        final /* synthetic */ SafetyApi.b f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$f$a */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "isOriginal", "", "fileList", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function2<Boolean, List<? extends FileInfo>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImageModuleHandler.kt */
            static final class RunnableC0037a implements Runnable {
                final /* synthetic */ List c;

                RunnableC0037a(List list) {
                    this.c = list;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    f fVar = f.this;
                    ImageModuleHandler.this.a((List<FileInfo>) this.c, fVar.f);
                }
            }

            a() {
                super(2);
            }

            public final void a(boolean z, List<FileInfo> list) {
                if (list == null || list.isEmpty()) {
                    f.this.f.onFail();
                } else {
                    ImageModuleHandler.this.e = z;
                    ImageModuleHandler.this.f.execute(new RunnableC0037a(list));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends FileInfo> list) {
                a(bool.booleanValue(), list);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$f$b */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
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
                CallbackHandlerKt.cancelAsFail(f.this.f);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$f$c */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            c() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                f fVar = f.this;
                CallbackHandlerKt.unauthorized(fVar.f, fVar.g, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(IMediaPickerAppletHandler iMediaPickerAppletHandler, JSONArray jSONArray, List list, SafetyApi.b bVar, String str) {
            super(0);
            this.c = iMediaPickerAppletHandler;
            this.d = jSONArray;
            this.e = list;
            this.f = bVar;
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
            FragmentActivity fragmentActivity = ImageModuleHandler.this.a;
            String str = ImageModuleHandler.this.b;
            int i = ImageModuleHandler.this.h;
            JSONArray jSONArray = this.d;
            iMediaPickerAppletHandler.chooseMedia(fragmentActivity, str, i, jSONArray != null && jSONArray.length() == 2, this.e, new a(), new b(), new c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$g */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class g extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(SafetyApi.b bVar, String str) {
            super(1);
            this.b = bVar;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$h */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(SafetyApi.b bVar, String str) {
            super(0);
            this.b = bVar;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$i */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler>, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Ref.IntRef e;
        final /* synthetic */ Ref.IntRef f;
        final /* synthetic */ Bitmap.CompressFormat g;
        final /* synthetic */ int h;
        final /* synthetic */ ICallback i;
        final /* synthetic */ String j;
        final /* synthetic */ int k;
        final /* synthetic */ int l;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$i$a */
        /* JADX INFO: compiled from: ImageModuleHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class a implements Runnable {
            final /* synthetic */ com.finogeeks.lib.applet.modules.ext.b c;
            final /* synthetic */ Ref.BooleanRef d;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImageModuleHandler.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class C0038a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler>>, Unit> {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$i$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ImageModuleHandler.kt */
                static final class RunnableC0039a implements Runnable {
                    RunnableC0039a() {
                    }

                    @Override // java.lang.Runnable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void run() {
                        if (ImageModuleHandler.this.i) {
                            return;
                        }
                        a aVar = a.this;
                        if (aVar.d.element) {
                            i.this.i.onSuccess(new JSONObject().put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, i.this.j));
                        } else {
                            CallbackHandlerKt.fail(i.this.i, "decode image fail");
                        }
                    }
                }

                C0038a() {
                    super(1);
                }

                public final void a(com.finogeeks.lib.applet.modules.ext.b<com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler>> receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    a aVar = a.this;
                    Ref.BooleanRef booleanRef = aVar.d;
                    i iVar = i.this;
                    String str = iVar.c;
                    String saveFilePath = iVar.d;
                    Intrinsics.checkExpressionValueIsNotNull(saveFilePath, "saveFilePath");
                    i iVar2 = i.this;
                    booleanRef.element = y.a(str, saveFilePath, iVar2.k, iVar2.l, iVar2.g, iVar2.h);
                    ImageModuleHandler.this.a.runOnUiThread(new RunnableC0039a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler>> bVar) {
                    a(bVar);
                    return Unit.INSTANCE;
                }
            }

            a(com.finogeeks.lib.applet.modules.ext.b bVar, Ref.BooleanRef booleanRef) {
                this.c = bVar;
                this.d = booleanRef;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (ImageModuleHandler.this.i) {
                    return;
                }
                if (this.d.element) {
                    i.this.i.onSuccess(new JSONObject().put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, i.this.j));
                    return;
                }
                i iVar = i.this;
                if (iVar.e.element == iVar.k && iVar.f.element == iVar.l) {
                    CallbackHandlerKt.fail(iVar.i, "decode image fail");
                } else {
                    FLog.d$default("ImageModuleHandler", "compressImage error, try original width/height compress again", null, 4, null);
                    com.finogeeks.lib.applet.modules.ext.d.a(this.c, null, new C0038a(), 1, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, String str2, Ref.IntRef intRef, Ref.IntRef intRef2, Bitmap.CompressFormat compressFormat, int i, ICallback iCallback, String str3, int i2, int i3) {
            super(1);
            this.c = str;
            this.d = str2;
            this.e = intRef;
            this.f = intRef2;
            this.g = compressFormat;
            this.h = i;
            this.i = iCallback;
            this.j = str3;
            this.k = i2;
            this.l = i3;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            String str = this.c;
            String saveFilePath = this.d;
            Intrinsics.checkExpressionValueIsNotNull(saveFilePath, "saveFilePath");
            booleanRef.element = y.a(str, saveFilePath, this.e.element, this.f.element, this.g, this.h);
            ImageModuleHandler.this.a.runOnUiThread(new a(receiver, booleanRef));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<ImageModuleHandler> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$j */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class j extends Lambda implements Function0<ContentResolver> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContentResolver invoke() {
            return ImageModuleHandler.this.a.getContentResolver();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$k */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class k implements Runnable {
        final /* synthetic */ ICallback b;
        final /* synthetic */ JSONObject c;

        k(ICallback iCallback, JSONObject jSONObject) {
            this.b = iCallback;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onSuccess(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$l */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class l implements Runnable {
        final /* synthetic */ ICallback b;

        l(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onFail();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$m */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class m implements Runnable {
        final /* synthetic */ List c;
        final /* synthetic */ ICallback d;

        m(List list, ICallback iCallback) {
            this.c = list;
            this.d = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            ImageModuleHandler.this.a((List<FileInfo>) this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$n */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class n implements Runnable {
        final /* synthetic */ ICallback c;

        n(ICallback iCallback) {
            this.c = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            ImageModuleHandler imageModuleHandler = ImageModuleHandler.this;
            imageModuleHandler.a((List<FileInfo>) CollectionsKt.listOf(imageModuleHandler.c), this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$o */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(JSONObject jSONObject, ICallback iCallback) {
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
            if (com.finogeeks.lib.applet.modules.ext.q.a(this.c)) {
                this.d.onFail();
                return;
            }
            String strOptString = this.c.optString(ImageEditeActivity.EXTRA_FILE_PATH);
            if (strOptString == null || StringsKt.isBlank(strOptString)) {
                this.d.onFail();
                return;
            }
            File localFile = ImageModuleHandler.this.b().getLocalFile(ImageModuleHandler.this.a, strOptString);
            if (localFile == null || !localFile.exists()) {
                this.d.onFail();
                return;
            }
            String strD = com.finogeeks.lib.applet.utils.s.d(ImageModuleHandler.this.a, Uri.fromFile(localFile));
            if (strD == null || StringsKt.isBlank(strD) || !StringsKt.startsWith$default(strD, "image/", false, 2, (Object) null)) {
                this.d.onFail();
                return;
            }
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "/Camera");
            if (!file.exists()) {
                file.mkdirs();
            }
            if (d0.a(localFile, ImageModuleHandler.this.a, e1.IMAGE, String.valueOf(System.currentTimeMillis()) + com.finogeeks.lib.applet.utils.s.d(strOptString), Environment.DIRECTORY_DCIM, "Camera") != null) {
                this.d.onSuccess(null);
            } else {
                this.d.onFail();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$p */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ o d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, o oVar) {
            super(0);
            this.b = appletScopeManager;
            this.c = scopeRequest;
            this.d = oVar;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$q */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class q extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback, String str) {
            super(1);
            this.b = appletScopeManager;
            this.c = scopeRequest;
            this.d = iCallback;
            this.e = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.b.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) this.c.getRequestScopeList())).getScope(), false);
            CallbackHandlerKt.unauthorized(this.d, this.e, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$r */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ ScopeRequest c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, ICallback iCallback, String str) {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$s */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class s extends Lambda implements Function0<AppletStoreDirProvider> {
        s() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletStoreDirProvider invoke() {
            return AppletStoreDirProvider.INSTANCE.createByAppConfig(ImageModuleHandler.this.a, ImageModuleHandler.this.b());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$t */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class t extends Lambda implements Function0<AppletTempDirProvider> {
        t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(ImageModuleHandler.this.a, ImageModuleHandler.this.b());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.e$u */
    /* JADX INFO: compiled from: ImageModuleHandler.kt */
    static final class u extends Lambda implements Function0<AppletUsrDirProvider> {
        u() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletUsrDirProvider invoke() {
            return AppletUsrDirProvider.INSTANCE.createByAppConfig(ImageModuleHandler.this.a, ImageModuleHandler.this.b());
        }
    }

    static {
        new a(null);
    }

    public ImageModuleHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.m = host;
        this.a = host.getL();
        this.b = host.getAppId();
        this.f = Executors.newSingleThreadExecutor();
        this.g = LazyKt.lazy(new j());
        this.j = LazyKt.lazy(new b());
        LazyKt.lazy(new u());
        this.k = LazyKt.lazy(new t());
        this.l = LazyKt.lazy(new s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig b() {
        Lazy lazy = this.j;
        KProperty kProperty = n[1];
        return (AppConfig) lazy.getValue();
    }

    private final ContentResolver c() {
        Lazy lazy = this.g;
        KProperty kProperty = n[0];
        return (ContentResolver) lazy.getValue();
    }

    private final AppletStoreDirProvider d() {
        Lazy lazy = this.l;
        KProperty kProperty = n[4];
        return (AppletStoreDirProvider) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider e() {
        Lazy lazy = this.k;
        KProperty kProperty = n[3];
        return (AppletTempDirProvider) lazy.getValue();
    }

    public final void b(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString("path");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            callback.onFail();
            return;
        }
        File file = b().getLocalFile(this.a, strOptString);
        if (!file.exists()) {
            callback.onFail(new JSONObject().put("errMsg", "The picture doesn't exist, path:" + strOptString));
            return;
        }
        String strB = com.finogeeks.lib.applet.modules.ext.u.b(strOptString);
        if (StringsKt.isBlank(strB)) {
            strB = "*";
        }
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = new StringBuilder("data:image/");
        sb.append(strB);
        sb.append(";base64,");
        Intrinsics.checkExpressionValueIsNotNull(file, "file");
        sb.append(com.finogeeks.lib.applet.modules.ext.n.g(file));
        callback.onSuccess(jSONObject.put("localData", sb.toString()));
    }

    public final void c(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString("current", "");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            FLog.w$default("ImageModuleHandler", "urls is null", null, 4, null);
            callback.onFail();
            return;
        }
        boolean zOptBoolean = param.optBoolean("showmenu", true);
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String uriString = jSONArrayOptJSONArray.optString(i3);
            if (!TextUtils.isEmpty(uriString)) {
                if (Intrinsics.areEqual(uriString, strOptString)) {
                    i2 = i3;
                }
                Intrinsics.checkExpressionValueIsNotNull(uriString, "uriString");
                if (StringsKt.startsWith$default(uriString, "finfile://usr/", false, 2, (Object) null)) {
                    uriString = b().getLocalFileAbsolutePath(this.a, uriString);
                } else if (StringsKt.startsWith$default(uriString, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                    uriString = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.a, b(), uriString);
                } else if (com.finogeeks.lib.applet.utils.j.a(uriString)) {
                    StringBuilder sb = new StringBuilder("tmp_");
                    sb.append(b0.a("previewImage_" + uriString));
                    File fileA = com.finogeeks.lib.applet.utils.j.a(com.finogeeks.lib.applet.utils.j.b(uriString), new File(e().getDirForWrite(), sb.toString()).getAbsolutePath());
                    uriString = fileA != null ? fileA.getAbsolutePath() : null;
                } else if (!com.finogeeks.lib.applet.modules.ext.u.f(uriString)) {
                    File sourceFile = b().getMiniAppSourcePendingFile(this.a, uriString);
                    if (sourceFile.exists()) {
                        Intrinsics.checkExpressionValueIsNotNull(sourceFile, "sourceFile");
                        uriString = sourceFile.getAbsolutePath();
                    } else if (com.finogeeks.lib.applet.m.a.a.a(this.b)) {
                        File sourceFile2 = d1.c(this.m, uriString);
                        if (sourceFile2.exists()) {
                            Intrinsics.checkExpressionValueIsNotNull(sourceFile2, "sourceFile");
                            uriString = sourceFile2.getAbsolutePath();
                        } else {
                            File file = new File(uriString);
                            if (file.exists()) {
                                uriString = file.getAbsolutePath();
                            }
                        }
                    } else {
                        File file2 = new File(uriString);
                        if (file2.exists()) {
                            uriString = file2.getAbsolutePath();
                        }
                    }
                }
                if (uriString != null && (com.finogeeks.lib.applet.modules.ext.u.f(uriString) || new File(uriString).exists())) {
                    arrayList.add(uriString);
                }
            }
        }
        if (arrayList.isEmpty()) {
            callback.onFail(CallbackHandlerKt.apiFail("previewImage", "No medias, sources may not exist."));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new MediaViewerData(1, (String) it.next(), zOptBoolean));
        }
        FragmentActivity fragmentActivity = this.a;
        String str = this.b;
        String absolutePath = d().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "storeDirProvider.getDirForWrite().absolutePath");
        IntentsKt.a(fragmentActivity, str, arrayList2, i2, absolutePath, (View) null, 16, (Object) null);
        callback.onSuccess(null);
    }

    public final void d(JSONObject param, ICallback callback) throws JSONException {
        int i2;
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("sources");
        if (jSONArrayOptJSONArray == null) {
            callback.onFail();
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        if (length < 1) {
            callback.onFail();
            return;
        }
        boolean zOptBoolean = param.optBoolean("showmenu", true);
        int iOptInt = param.optInt("current");
        boolean z = false;
        if (iOptInt < 0) {
            i2 = 0;
        } else {
            int i3 = length - 1;
            i2 = iOptInt > i3 ? i3 : iOptInt;
        }
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (true) {
            String absolutePath = null;
            if (i4 >= length) {
                break;
            }
            Object obj = jSONArrayOptJSONArray.get(i4);
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null) {
                String url = jSONObject.optString(ImagesContract.URL);
                String strOptString = jSONObject.optString("type", "image");
                String strOptString2 = jSONObject.optString("poster");
                Intrinsics.checkExpressionValueIsNotNull(url, "url");
                if (StringsKt.startsWith$default(url, FinFileResourceUtil.SCHEME, z, 2, (Object) null)) {
                    absolutePath = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.a, b(), url);
                } else if (com.finogeeks.lib.applet.utils.j.a(url)) {
                    StringBuilder sb = new StringBuilder("tmp_");
                    sb.append(b0.a("previewMedia_" + url));
                    File fileA = com.finogeeks.lib.applet.utils.j.a(com.finogeeks.lib.applet.utils.j.b(url), new File(e().getDirForWrite(), sb.toString()).getAbsolutePath());
                    absolutePath = com.finogeeks.lib.applet.modules.ext.u.g(fileA != null ? fileA.getAbsolutePath() : null);
                } else if (url.length() != 0) {
                    if (com.finogeeks.lib.applet.modules.ext.u.f(url)) {
                        absolutePath = url;
                    } else {
                        File sourceFile = b().getMiniAppSourcePendingFile(this.a, url);
                        if (!sourceFile.exists() && com.finogeeks.lib.applet.m.a.a.a(this.b)) {
                            sourceFile = d1.c(this.m, url);
                        }
                        if (sourceFile.exists()) {
                            Intrinsics.checkExpressionValueIsNotNull(sourceFile, "sourceFile");
                            absolutePath = sourceFile.getAbsolutePath();
                        } else {
                            File file = new File(url);
                            if (file.exists()) {
                                absolutePath = file.getAbsolutePath();
                            }
                        }
                    }
                }
                if (absolutePath != null && (com.finogeeks.lib.applet.modules.ext.u.f(absolutePath) || new File(absolutePath).exists())) {
                    arrayList.add(new MediaViewerData(Intrinsics.areEqual(strOptString, "image") ? 1 : 2, absolutePath, strOptString2, zOptBoolean));
                }
            }
            i4++;
            z = false;
        }
        if (arrayList.isEmpty()) {
            callback.onFail(CallbackHandlerKt.apiFail("previewMedia", "No medias, sources may not exist."));
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        String str = this.b;
        String absolutePath2 = d().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "storeDirProvider.getDirForWrite().absolutePath");
        IntentsKt.a(fragmentActivity, str, arrayList, i2, absolutePath2, (View) null, 16, (Object) null);
        callback.onSuccess(null);
    }

    public final void a(int i2, int i3, Intent intent, ICallback callback) {
        List listListOf;
        Uri uriFromFile;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (i3 != -1) {
            CallbackHandlerKt.cancelAsFail(callback);
        }
        switch (i2) {
            case PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW /* 1017 */:
                if (intent == null) {
                    callback.onFail();
                } else {
                    ClipData clipData = intent.getClipData();
                    if (clipData == null) {
                        listListOf = CollectionsKt.listOf(new FileInfo(intent.getData(), com.finogeeks.lib.applet.utils.s.e(this.a, intent.getData())));
                    } else {
                        int itemCount = clipData.getItemCount();
                        ArrayList arrayList = new ArrayList(itemCount);
                        for (int i4 = 0; i4 < itemCount; i4++) {
                            ClipData.Item itemAt = clipData.getItemAt(i4);
                            Intrinsics.checkExpressionValueIsNotNull(itemAt, "clipData.getItemAt(it)");
                            Uri uri = itemAt.getUri();
                            arrayList.add(new FileInfo(uri, com.finogeeks.lib.applet.utils.s.e(this.a, uri)));
                        }
                        listListOf = arrayList;
                    }
                    this.f.execute(new m(listListOf, callback));
                }
                break;
            case PointerIconCompat.TYPE_ZOOM_IN /* 1018 */:
                Photo photoA = com.finogeeks.lib.applet.f.a.p005a.c.a.a(intent);
                if (photoA == null) {
                    callback.onFail();
                } else {
                    File file = new File(photoA.path);
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = com.finogeeks.lib.applet.utils.s.a(this.a, file);
                    } else {
                        uriFromFile = Uri.fromFile(file);
                    }
                    this.c = new FileInfo(uriFromFile, file.getAbsolutePath());
                    this.f.execute(new n(callback));
                }
                break;
            case PointerIconCompat.TYPE_ZOOM_OUT /* 1019 */:
                if (intent == null) {
                    callback.onFail();
                } else {
                    String stringExtra = intent.getStringExtra(ImageEditeActivity.EXTRA_TEMP_FILE_PATH);
                    if (stringExtra != null && !StringsKt.isBlank(stringExtra)) {
                        callback.onSuccess(new JSONObject().put(ImageEditeActivity.EXTRA_TEMP_FILE_PATH, stringExtra));
                    } else {
                        callback.onFail();
                    }
                }
                break;
            default:
                CallbackHandlerKt.cancelAsFail(callback);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(List<FileInfo> list, ICallback iCallback) throws Throwable {
        ICallback iCallback2;
        JSONArray jSONArray;
        File fileA;
        List<FileInfo> listTake = list;
        ICallback iCallback3 = iCallback;
        String str = "dstFile.absolutePath";
        int i2 = 4;
        FLog.d$default("ImageModuleHandler", "handleResult photos: " + listTake, null, 4, null);
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        int i3 = this.h;
        if (i3 > 0) {
            listTake = CollectionsKt.take(listTake, i3);
        }
        try {
            Iterator<FileInfo> it = listTake.iterator();
            while (it.hasNext()) {
                try {
                    FileInfo next = it.next();
                    if (next != null) {
                        Uri uri = next.getUri();
                        String path = next.getPath();
                        if (uri != null) {
                            if (path == null || StringsKt.isBlank(path)) {
                                it = it;
                                str = str;
                                jSONArray = jSONArray3;
                            } else {
                                JSONObject jSONObject = new JSONObject();
                                String strD = com.finogeeks.lib.applet.utils.s.d(path);
                                FLog.d$default("ImageModuleHandler", "handleResult ext: " + strD, null, i2, null);
                                if (strD == null || StringsKt.isBlank(strD)) {
                                    String strD2 = com.finogeeks.lib.applet.utils.s.d(this.a, uri);
                                    FLog.d$default("ImageModuleHandler", "handleResult mimeType: " + strD2, null, i2, null);
                                    if (strD2 != null) {
                                        switch (strD2.hashCode()) {
                                            case -1487394660:
                                                strD2.equals("image/jpeg");
                                                break;
                                            case -1487103447:
                                                if (strD2.equals("image/tiff")) {
                                                    strD = ".tif";
                                                }
                                                break;
                                            case -1487018032:
                                                if (strD2.equals("image/webp")) {
                                                    strD = ".webp";
                                                }
                                                break;
                                            case -879272239:
                                                if (strD2.equals("image/bmp")) {
                                                    strD = ".bmp";
                                                }
                                                break;
                                            case -879267568:
                                                if (strD2.equals("image/gif")) {
                                                    strD = ".gif";
                                                }
                                                break;
                                            case -879258763:
                                                if (strD2.equals("image/png")) {
                                                    strD = ".png";
                                                }
                                                break;
                                            case -227171396:
                                                if (strD2.equals("image/svg+xml")) {
                                                    strD = ".svg";
                                                }
                                                break;
                                            case 1146342924:
                                                if (strD2.equals("image/x-ico")) {
                                                    strD = ".ico";
                                                }
                                                break;
                                        }
                                    }
                                    strD = ".jpg";
                                }
                                File file = new File(e().getDirForWrite(), "tmp_" + b0.a(UUID.randomUUID().toString()) + strD);
                                boolean zA = com.finogeeks.lib.applet.utils.s.a(c().openInputStream(uri), file.getAbsolutePath());
                                FLog.d$default("ImageModuleHandler", "handleResult copy result=" + zA, null, i2, null);
                                if (zA) {
                                    long length = file.length();
                                    FLog.d$default("ImageModuleHandler", "handleResult compressWhenChooseImage : " + this.d + ", isOriginal: " + this.e, null, 4, null);
                                    if (!this.d || this.e) {
                                        fileA = file;
                                    } else {
                                        float fC = com.finogeeks.lib.applet.modules.ext.n.c(file);
                                        fileA = a(file);
                                        String absolutePath = fileA.getAbsolutePath();
                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath, str);
                                        String absolutePath2 = fileA.getAbsolutePath();
                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, str);
                                        com.finogeeks.lib.applet.modules.ext.n.a(absolutePath, absolutePath2, fC);
                                    }
                                    long length2 = fileA.length();
                                    FLog.d$default("ImageModuleHandler", "handleResult: file:" + file.getAbsolutePath() + " dstFile:" + fileA.getAbsolutePath(), null, 4, null);
                                    FLog.d$default("ImageModuleHandler", "handleResult: size:" + length + " dstSize:" + length2, null, 4, null);
                                    FLog.d$default("ImageModuleHandler", "handleResult tempFilePaths1=" + jSONArray2 + " destFile=" + fileA, null, 4, null);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(FinFileResourceUtil.SCHEME);
                                    sb.append(fileA.getName());
                                    jSONArray2.put(sb.toString());
                                    FLog.d$default("ImageModuleHandler", "handleResult tempFilePaths2=" + jSONArray2, null, 4, null);
                                    jSONObject.put("path", FinFileResourceUtil.SCHEME + fileA.getName());
                                    jSONObject.put("size", com.finogeeks.lib.applet.utils.s.c(fileA.getAbsolutePath()));
                                } else {
                                    jSONArray2.put("file:" + path);
                                    jSONObject.put("path", "file:" + path);
                                    jSONObject.put("size", com.finogeeks.lib.applet.utils.s.c(path));
                                }
                                jSONArray = jSONArray3;
                                jSONArray.put(jSONObject);
                            }
                            iCallback3 = iCallback;
                            jSONArray3 = jSONArray;
                            str = str;
                            i2 = 4;
                            it = it;
                        } else {
                            iCallback3 = iCallback;
                        }
                    }
                } catch (Exception unused) {
                    iCallback2 = iCallback;
                    FLog.e$default("ImageModuleHandler", "chooseImage assemble result exception!", null, 4, null);
                    this.a.runOnUiThread(new l(iCallback2));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("tempFilePaths", jSONArray2);
            jSONObject2.put("tempFiles", jSONArray3);
            iCallback2 = iCallback;
            try {
                this.a.runOnUiThread(new k(iCallback2, jSONObject2));
            } catch (Exception unused2) {
                FLog.e$default("ImageModuleHandler", "chooseImage assemble result exception!", null, 4, null);
                this.a.runOnUiThread(new l(iCallback2));
            }
        } catch (Exception unused3) {
            iCallback2 = iCallback3;
        }
    }

    private final File a(File file) throws Throwable {
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        String strB = com.finogeeks.lib.applet.modules.ext.u.b(name);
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

    public final void a(String event, JSONObject param, SafetyApi.b callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("sourceType");
        if (jSONArrayOptJSONArray == null) {
            callback.onFail();
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        if (length < 1) {
            callback.onFail();
            return;
        }
        JSONArray jSONArrayOptJSONArray2 = param.optJSONArray("sizeType");
        this.d = (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 1 && Intrinsics.areEqual(jSONArrayOptJSONArray2.get(0), "original")) ? false : true;
        this.h = param.optInt("count", 9);
        String camera = param.optString(UserMessageType.CAMERA, CameraParams.DEVICE_POSITION_FACING_BACK);
        if (length == 1) {
            if (Intrinsics.areEqual(jSONArrayOptJSONArray.optString(0), "album")) {
                a(event, callback, jSONArrayOptJSONArray2);
                return;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                a(event, camera, callback);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = jSONArrayOptJSONArray.optString(i2);
            if (Intrinsics.areEqual("album", strOptString)) {
                FragmentActivity fragmentActivity = this.a;
                arrayList.add(new BottomSheetMenuItem(fragmentActivity, i2, fragmentActivity.getString(R.string.fin_applet_album), (Drawable) null));
            } else if (Intrinsics.areEqual(UserMessageType.CAMERA, strOptString)) {
                FragmentActivity fragmentActivity2 = this.a;
                arrayList.add(new BottomSheetMenuItem(fragmentActivity2, i2, fragmentActivity2.getString(R.string.fin_applet_camera), (Drawable) null));
            }
        }
        FragmentActivity fragmentActivity3 = this.a;
        arrayList.add(new BottomSheetMenuItem(fragmentActivity3, length, fragmentActivity3.getString(R.string.fin_applet_cancel), (Drawable) null));
        new BottomSheet.Builder(this.a, ThemeModeUtil.getBottomSheetStyle(this.m.getFinAppConfig().getUiConfig(), this.a)).setMenuItems(arrayList).setListener(new c(event, callback, jSONArrayOptJSONArray2, camera)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, SafetyApi.b bVar, JSONArray jSONArray) {
        try {
            Object objNewInstance = Class.forName("com.finogeeks.mop.picker.MediaPickerAppletHandler").getConstructor(null).newInstance(null);
            if (objNewInstance != null) {
                IMediaPickerAppletHandler iMediaPickerAppletHandler = (IMediaPickerAppletHandler) objNewInstance;
                boolean zHasImageEngineDelegate = iMediaPickerAppletHandler.hasImageEngineDelegate();
                List listListOf = CollectionsKt.listOf("image");
                if (!zHasImageEngineDelegate) {
                    a(str, bVar);
                    return;
                }
                String[] permissionList = PermissionConfig.getReadPermissionArray(this.a, listListOf);
                FragmentActivity fragmentActivity = this.a;
                Intrinsics.checkExpressionValueIsNotNull(permissionList, "permissionList");
                PermissionKt.askForPermissions(fragmentActivity, null, (String[]) Arrays.copyOf(permissionList, permissionList.length)).onGranted(new f(iMediaPickerAppletHandler, jSONArray, listListOf, bVar, str)).onDenied(new g(bVar, str)).onDisallowByApplet((Function0<Unit>) new h(bVar, str)).go();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler");
        } catch (Exception e2) {
            e2.printStackTrace();
            a(str, bVar);
        }
    }

    private final void a(String str, SafetyApi.b bVar) {
        e0.a.a(this.a, this.h > 1, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, null, new d(bVar, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, SafetyApi.b bVar) {
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.a, this.b);
        ScopeRequest scopeRequest = new ScopeRequest();
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean == null) {
            Intrinsics.throwNpe();
        }
        scopeRequest.addScope(bean);
        appletScopeManager.requestScope(this.m, scopeRequest, new e(bean, appletScopeManager, str2, bVar, str));
    }

    public final void a(String editeMode, JSONObject param, ICallback callback) {
        String strConvertFinFilePath;
        String strOptString;
        Intrinsics.checkParameterIsNotNull(editeMode, "editeMode");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String src = param.optString("src");
        Intrinsics.checkExpressionValueIsNotNull(src, "src");
        if (src.length() == 0) {
            Event event = callback.getEvent();
            Intrinsics.checkExpressionValueIsNotNull(event, "callback.event");
            String name = event.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "callback.event.name");
            callback.onFail(CallbackHandlerKt.apiFail(name, "parameter error: parameter.src should be not empty string"));
            return;
        }
        if (com.finogeeks.lib.applet.modules.ext.u.f(src)) {
            Event event2 = callback.getEvent();
            Intrinsics.checkExpressionValueIsNotNull(event2, "callback.event");
            String name2 = event2.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "callback.event.name");
            callback.onFail(CallbackHandlerKt.apiFail(name2, ":Parse imageUrl fail, maybe imageUrl is illegal?"));
            return;
        }
        if (StringsKt.startsWith$default(src, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
            strConvertFinFilePath = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.a, b(), src);
        } else {
            strConvertFinFilePath = b().getMiniAppSourcePath(this.a) + StringsKt.removePrefix(src, (CharSequence) "/");
        }
        String str = strConvertFinFilePath;
        File file = new File(str);
        if (!file.exists() && com.finogeeks.lib.applet.m.a.a.a(this.b)) {
            file = d1.c(this.m, str);
            Intrinsics.checkExpressionValueIsNotNull(file, "StreamLoadUtil.getStream…etResPath(host, filePath)");
        }
        if (!file.exists()) {
            Event event3 = callback.getEvent();
            Intrinsics.checkExpressionValueIsNotNull(event3, "callback.event");
            String name3 = event3.getName();
            Intrinsics.checkExpressionValueIsNotNull(name3, "callback.event.name");
            callback.onFail(CallbackHandlerKt.apiFail(name3, ":Parse imageUrl fail, maybe imageUrl is illegal?"));
            return;
        }
        if (!com.finogeeks.lib.applet.utils.s.i(str)) {
            Event event4 = callback.getEvent();
            Intrinsics.checkExpressionValueIsNotNull(event4, "callback.event");
            String name4 = event4.getName();
            Intrinsics.checkExpressionValueIsNotNull(name4, "callback.event.name");
            callback.onFail(CallbackHandlerKt.apiFail(name4, "image invalid"));
            return;
        }
        FLog.d$default("ImageModuleHandler", "editImage filePath:" + str, null, 4, null);
        if (Intrinsics.areEqual(editeMode, ImageEditeActivity.EDITE_MODE_FIXED_CROP)) {
            strOptString = param.optString("cropScale");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "param.optString(\"cropScale\")");
            if (strOptString.length() == 0) {
                strOptString = ImageEditeActivity.EDITE_FIXED_SIZE_1X1;
            }
            if (!ImageEditeActivity.INSTANCE.getSupportFixedSize().contains(strOptString)) {
                Event event5 = callback.getEvent();
                Intrinsics.checkExpressionValueIsNotNull(event5, "callback.event");
                String name5 = event5.getName();
                Intrinsics.checkExpressionValueIsNotNull(name5, "callback.event.name");
                callback.onFail(CallbackHandlerKt.apiFail(name5, "invalid cropScale"));
                return;
            }
        } else {
            strOptString = "";
        }
        String str2 = strOptString;
        FragmentActivity fragmentActivity = this.a;
        String str3 = this.b;
        String absolutePath = e().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "tempDirProvider.getDirForWrite().absolutePath");
        IntentsKt.a(fragmentActivity, PointerIconCompat.TYPE_ZOOM_OUT, str3, str, absolutePath, editeMode, str2);
    }

    public final void a(JSONObject param, ICallback callback) throws JSONException {
        String strConvertFinFilePath;
        String lowerCase;
        String str;
        Bitmap.CompressFormat compressFormat;
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String src = param.optString("src");
        Intrinsics.checkExpressionValueIsNotNull(src, "src");
        if (StringsKt.startsWith$default(src, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
            strConvertFinFilePath = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.a, b(), src);
        } else {
            strConvertFinFilePath = b().getMiniAppSourcePath(this.a) + StringsKt.removePrefix(src, (CharSequence) "/");
        }
        File file = new File(strConvertFinFilePath);
        if (!file.exists() && com.finogeeks.lib.applet.m.a.a.a(this.b)) {
            file = d1.c(this.m, strConvertFinFilePath);
            Intrinsics.checkExpressionValueIsNotNull(file, "StreamLoadUtil.getStream…etResPath(host, filePath)");
        }
        if (!file.exists()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errMsg", "compressImage:fail:file doesn't exist");
            callback.onFail(jSONObject);
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(strConvertFinFilePath, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 > 0 && i3 > 0) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = i2;
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = i3;
            int iMax = Math.max(param.optInt("compressedWidth"), 0);
            int iMax2 = Math.max(param.optInt("compressedHeight"), 0);
            if (iMax == 0 && iMax2 == 0) {
                intRef.element = i2;
                intRef2.element = i3;
            } else if (iMax > 0 && iMax2 > 0) {
                intRef.element = iMax;
                intRef2.element = iMax2;
            } else if (iMax > 0) {
                intRef.element = iMax;
                intRef2.element = (int) Math.ceil((intRef.element * i3) / i2);
            } else if (iMax2 > 0) {
                intRef2.element = iMax2;
                intRef.element = (int) Math.ceil((intRef2.element * i2) / i3);
            }
            StringBuilder sb = new StringBuilder("tmp_");
            sb.append(b0.a("compressImage_" + strConvertFinFilePath + '_' + System.currentTimeMillis()));
            String string = sb.toString();
            String str2 = options.outMimeType;
            if (str2 != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                if (str2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (!Intrinsics.areEqual(lowerCase, "image/png") && !Intrinsics.areEqual(lowerCase, "image/gif")) {
                str = string + ".jpg";
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                str = string + ".png";
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            Bitmap.CompressFormat compressFormat2 = compressFormat;
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new i(strConvertFinFilePath, new File(e().getDirForWrite(), str).getAbsolutePath(), intRef, intRef2, compressFormat2, param.optInt("quality", 80), callback, FinFileResourceUtil.SCHEME + str, i2, i3), 1, null);
            return;
        }
        FLog.w$default("ImageModuleHandler", "compressImage error, image width:" + i2 + " height:" + i3, null, 4, null);
        CallbackHandlerKt.fail(callback, "decode image fail");
    }

    public final void a(String event, JSONObject param, AppletScopeManager scopeManager, ScopeRequest scopeRequest, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(scopeManager, "scopeManager");
        Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.modules.ext.a.a(this.a, new p(scopeManager, scopeRequest, new o(param, callback)), new q(scopeManager, scopeRequest, callback, event), new r(scopeManager, scopeRequest, callback, event));
    }

    public final void a() {
        this.i = true;
    }
}
