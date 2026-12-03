package com.finogeeks.lib.applet.modules.feedback.utils;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.f.a.p005a.EasyPhotosRequest;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.model.FileInfo;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.e0;
import com.finogeeks.lib.applet.utils.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ImageHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001GB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020\u00102\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u0010\u000f\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J/\u0010,\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u000f\u001a\u00020$¢\u0006\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R#\u00109\u001a\n 4*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0016\u0010;\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010@\u001a\n 4*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/finogeeks/lib/applet/modules/feedback/utils/ImageHandler;", "", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/main/FinContext;Lcom/finogeeks/lib/applet/config/AppConfig;)V", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "callback", "", "chooseImage", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "chooseImageByAlbum", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", UserMessageType.CAMERA, "appId", "chooseImageByCamera", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "Lorg/json/JSONArray;", "sizeType", "chooseImageByMediaPicker", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;Ljava/lang/String;Lorg/json/JSONArray;)V", "Ljava/io/File;", "file", "compressChooseImage", "(Ljava/io/File;)Ljava/io/File;", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "photos", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "handleResult", "(Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "chooseCount", "I", "", "compressWhenChooseImage", "Z", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "contentResolver$delegate", "Lkotlin/Lazy;", "getContentResolver", "()Landroid/content/ContentResolver;", "contentResolver", "Lcom/finogeeks/lib/applet/main/FinContext;", "isOriginal", "Landroidx/fragment/app/FragmentActivity;", "mCameraImageFileInfo", "Lcom/finogeeks/lib/applet/model/FileInfo;", "Ljava/util/concurrent/ExecutorService;", "mExecutorService", "Ljava/util/concurrent/ExecutorService;", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ImageHandler {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageHandler.class), "contentResolver", "getContentResolver()Landroid/content/ContentResolver;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageHandler.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;"))};
    private FileInfo a;
    private boolean b;
    private boolean c;
    private final ExecutorService d;
    private final Lazy e;
    private int f;
    private final Lazy g;
    private final FragmentActivity h;
    private final FinContext i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$a */
    /* JADX INFO: compiled from: ImageHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$b */
    /* JADX INFO: compiled from: ImageHandler.kt */
    public static final class b implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ String c;
        final /* synthetic */ SafetyApi.b d;
        final /* synthetic */ String e;
        final /* synthetic */ JSONArray f;
        final /* synthetic */ String g;

        b(String str, SafetyApi.b bVar, String str2, JSONArray jSONArray, String str3) {
            this.c = str;
            this.d = bVar;
            this.e = str2;
            this.f = jSONArray;
            this.g = str3;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            if (this.a) {
                return;
            }
            this.d.onFail(CallbackHandlerKt.apiFail(this.c));
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            if (this.a) {
                return;
            }
            String strValueOf = String.valueOf(menuItem.getTitle());
            if (Intrinsics.areEqual(strValueOf, ImageHandler.this.h.getString(R.string.fin_applet_album))) {
                ImageHandler imageHandler = ImageHandler.this;
                String str = this.c;
                SafetyApi.b bVar = this.d;
                String appId = this.e;
                Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                imageHandler.a(str, bVar, appId, this.f);
            } else if (Intrinsics.areEqual(strValueOf, ImageHandler.this.h.getString(R.string.fin_applet_camera))) {
                ImageHandler imageHandler2 = ImageHandler.this;
                String str2 = this.c;
                String camera = this.g;
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                String appId2 = this.e;
                Intrinsics.checkExpressionValueIsNotNull(appId2, "appId");
                imageHandler2.a(str2, camera, appId2, this.d);
            } else {
                this.d.onFail(CallbackHandlerKt.apiFail(this.c));
            }
            this.a = true;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$c */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(SafetyApi.b bVar, String str) {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$d */
    /* JADX INFO: compiled from: ImageHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeBean c;
        final /* synthetic */ FinAppConfig d;
        final /* synthetic */ FinAppInfo e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ SafetyApi.b h;
        final /* synthetic */ String i;
        final /* synthetic */ AppletScopeManager j;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$d$a */
        /* JADX INFO: compiled from: ImageHandler.kt */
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
                EasyPhotosRequest easyPhotosRequest = new EasyPhotosRequest(ImageHandler.this.h);
                easyPhotosRequest.a("IMAGE");
                easyPhotosRequest.a(Intrinsics.areEqual(d.this.f, CameraParams.DEVICE_POSITION_FACING_FRONT));
                String dir = ImageHandler.this.b().getDirForWrite().getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(dir, "dir");
                easyPhotosRequest.b(dir);
                easyPhotosRequest.a(d.this.g, PointerIconCompat.TYPE_ZOOM_IN);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$d$b */
        /* JADX INFO: compiled from: ImageHandler.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                d dVar = d.this;
                CallbackHandlerKt.unauthorized(dVar.h, dVar.i, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$d$c */
        /* JADX INFO: compiled from: ImageHandler.kt */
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
                d dVar = d.this;
                CallbackHandlerKt.disableAuthorized(dVar.h, dVar.i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AppletScopeBean appletScopeBean, FinAppConfig finAppConfig, FinAppInfo finAppInfo, String str, String str2, SafetyApi.b bVar, String str3, AppletScopeManager appletScopeManager) {
            super(1);
            this.c = appletScopeBean;
            this.d = finAppConfig;
            this.e = finAppInfo;
            this.f = str;
            this.g = str2;
            this.h = bVar;
            this.i = str3;
            this.j = appletScopeManager;
        }

        public final void a(boolean z) {
            if (z) {
                PermissionKt.askForPermissions(ImageHandler.this.h, this.c.getDetailDesc(ImageHandler.this.h, this.d, this.e), "android.permission.CAMERA").onGranted(new a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new c()).go();
            } else {
                this.j.authResultCallback(AppletScopeBean.SCOPE_CAMERA, false);
                CallbackHandlerKt.authDeny(this.h, this.i);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$e */
    /* JADX INFO: compiled from: ImageHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ IMediaPickerAppletHandler c;
        final /* synthetic */ String d;
        final /* synthetic */ JSONArray e;
        final /* synthetic */ List f;
        final /* synthetic */ SafetyApi.b g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$e$a */
        /* JADX INFO: compiled from: ImageHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "isOriginal", "", "fileList", "", "Lcom/finogeeks/lib/applet/model/FileInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function2<Boolean, List<? extends FileInfo>, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImageHandler.kt */
            static final class RunnableC0163a implements Runnable {
                final /* synthetic */ List c;

                RunnableC0163a(List list) {
                    this.c = list;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e eVar = e.this;
                    ImageHandler.this.a((List<FileInfo>) this.c, eVar.g);
                }
            }

            a() {
                super(2);
            }

            public final void a(boolean z, List<FileInfo> list) {
                if (list == null || list.isEmpty()) {
                    e.this.g.onFail();
                } else {
                    ImageHandler.this.c = z;
                    ImageHandler.this.d.execute(new RunnableC0163a(list));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends FileInfo> list) {
                a(bool.booleanValue(), list);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$e$b */
        /* JADX INFO: compiled from: ImageHandler.kt */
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
                CallbackHandlerKt.cancelAsFail(e.this.g);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$e$c */
        /* JADX INFO: compiled from: ImageHandler.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            c() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                e eVar = e.this;
                CallbackHandlerKt.unauthorized(eVar.g, eVar.h, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(IMediaPickerAppletHandler iMediaPickerAppletHandler, String str, JSONArray jSONArray, List list, SafetyApi.b bVar, String str2) {
            super(0);
            this.c = iMediaPickerAppletHandler;
            this.d = str;
            this.e = jSONArray;
            this.f = list;
            this.g = bVar;
            this.h = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IMediaPickerAppletHandler iMediaPickerAppletHandler = this.c;
            FragmentActivity fragmentActivity = ImageHandler.this.h;
            String str = this.d;
            int i = ImageHandler.this.f;
            JSONArray jSONArray = this.e;
            iMediaPickerAppletHandler.chooseMedia(fragmentActivity, str, i, jSONArray != null && jSONArray.length() == 2, this.f, new a(), new b(), new c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$f */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class f extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ SafetyApi.b c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(SafetyApi.b bVar, String str) {
            super(1);
            this.c = bVar;
            this.d = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            CallbackHandlerKt.unauthorized(this.c, this.d, it);
            Toast.makeText(ImageHandler.this.h, ImageHandler.this.h.getString(R.string.fin_applet_album_permission_denied), 0).show();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$g */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(SafetyApi.b bVar, String str) {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$h */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class h extends Lambda implements Function0<ContentResolver> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContentResolver invoke() {
            return ImageHandler.this.h.getContentResolver();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$i */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class i implements Runnable {
        final /* synthetic */ ICallback b;
        final /* synthetic */ JSONObject c;

        i(ICallback iCallback, JSONObject jSONObject) {
            this.b = iCallback;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onSuccess(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$j */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class j implements Runnable {
        final /* synthetic */ ICallback b;

        j(ICallback iCallback) {
            this.b = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.onFail();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$k */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class k implements Runnable {
        final /* synthetic */ List c;
        final /* synthetic */ ICallback d;

        k(List list, ICallback iCallback) {
            this.c = list;
            this.d = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            ImageHandler.this.a((List<FileInfo>) this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$l */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class l implements Runnable {
        final /* synthetic */ ICallback c;

        l(ICallback iCallback) {
            this.c = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            ImageHandler imageHandler = ImageHandler.this;
            imageHandler.a((List<FileInfo>) CollectionsKt.listOf(imageHandler.a), this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.feedback.f.c$m */
    /* JADX INFO: compiled from: ImageHandler.kt */
    static final class m extends Lambda implements Function0<AppletTempDirProvider> {
        final /* synthetic */ AppConfig c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(AppConfig appConfig) {
            super(0);
            this.c = appConfig;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(ImageHandler.this.h, this.c);
        }
    }

    static {
        new a(null);
    }

    public ImageHandler(FragmentActivity mActivity, FinContext finContext, AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(mActivity, "mActivity");
        Intrinsics.checkParameterIsNotNull(finContext, "finContext");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        this.h = mActivity;
        this.i = finContext;
        this.d = Executors.newSingleThreadExecutor();
        this.e = LazyKt.lazy(new h());
        this.g = LazyKt.lazy(new m(appConfig));
    }

    private final ContentResolver a() {
        Lazy lazy = this.e;
        KProperty kProperty = j[0];
        return (ContentResolver) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppletTempDirProvider b() {
        Lazy lazy = this.g;
        KProperty kProperty = j[1];
        return (AppletTempDirProvider) lazy.getValue();
    }

    public final void a(int i2, int i3, Intent intent, ICallback callback) {
        List listListOf;
        Uri uriFromFile;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (i3 != -1) {
            callback.onFail();
            return;
        }
        if (i2 != 1017) {
            if (i2 != 1018) {
                CallbackHandlerKt.cancelAsFail(callback);
                return;
            }
            Photo photoA = com.finogeeks.lib.applet.f.a.p005a.c.a.a(intent);
            if (photoA == null) {
                callback.onFail();
                return;
            }
            File file = new File(photoA.path);
            if (Build.VERSION.SDK_INT >= 24) {
                uriFromFile = s.a(this.h, file);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            this.a = new FileInfo(uriFromFile, file.getAbsolutePath());
            this.d.execute(new l(callback));
            return;
        }
        if (intent == null) {
            callback.onFail();
            return;
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            listListOf = CollectionsKt.listOf(new FileInfo(intent.getData(), s.e(this.h, intent.getData())));
        } else {
            int itemCount = clipData.getItemCount();
            ArrayList arrayList = new ArrayList(itemCount);
            for (int i4 = 0; i4 < itemCount; i4++) {
                ClipData.Item itemAt = clipData.getItemAt(i4);
                Intrinsics.checkExpressionValueIsNotNull(itemAt, "clipData.getItemAt(it)");
                Uri uri = itemAt.getUri();
                arrayList.add(new FileInfo(uri, s.e(this.h, uri)));
            }
            listListOf = arrayList;
        }
        this.d.execute(new k(listListOf, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<FileInfo> list, ICallback iCallback) throws Throwable {
        ICallback iCallback2;
        File fileA;
        ImageHandler imageHandler = this;
        List<FileInfo> listTake = list;
        ICallback iCallback3 = iCallback;
        String str = "dstFile.absolutePath";
        FLog.d$default("ImageHandler", "handleResult photos: " + listTake, null, 4, null);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        int size = list.size();
        int i2 = imageHandler.f;
        boolean z = size > i2;
        if (i2 > 0) {
            listTake = CollectionsKt.take(listTake, i2);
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
                                str = str;
                                jSONArray2 = jSONArray2;
                                z = z;
                            } else {
                                JSONObject jSONObject = new JSONObject();
                                File file = new File(b().getDirForWrite(), "tmp_" + b0.a(UUID.randomUUID().toString()) + s.d(path));
                                boolean zA = s.a(a().openInputStream(uri), file.getAbsolutePath());
                                FLog.d$default("ImageHandler", "handleResult copy result=" + zA, null, 4, null);
                                if (zA) {
                                    long length = file.length();
                                    FLog.d$default("ImageHandler", "handleResult compressWhenChooseImage : " + imageHandler.b, null, 4, null);
                                    if (!imageHandler.b || imageHandler.c) {
                                        fileA = file;
                                    } else {
                                        float fC = n.c(file);
                                        fileA = imageHandler.a(file);
                                        String absolutePath = fileA.getAbsolutePath();
                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath, str);
                                        String absolutePath2 = fileA.getAbsolutePath();
                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, str);
                                        n.a(absolutePath, absolutePath2, fC);
                                    }
                                    long length2 = fileA.length();
                                    FLog.d$default("ImageHandler", "result: file:" + file.getAbsolutePath() + " dstFile:" + fileA.getAbsolutePath(), null, 4, null);
                                    FLog.d$default("ImageHandler", "result: size:" + length + " dstSize:" + length2, null, 4, null);
                                    FLog.d$default("ImageHandler", "handleResult tempFilePaths1=" + jSONArray + " destFile=" + fileA, null, 4, null);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(FinFileResourceUtil.SCHEME);
                                    sb.append(fileA.getName());
                                    jSONArray.put(sb.toString());
                                    FLog.d$default("ImageHandler", "handleResult tempFilePaths2=" + jSONArray, null, 4, null);
                                    jSONObject.put("path", FinFileResourceUtil.SCHEME + fileA.getName());
                                    jSONObject.put("size", s.c(fileA.getAbsolutePath()));
                                } else {
                                    jSONArray2 = jSONArray2;
                                    jSONArray.put("file:" + path);
                                    jSONObject.put("path", "file:" + path);
                                    jSONObject.put("size", s.c(path));
                                }
                                jSONArray2.put(jSONObject);
                            }
                            it = it;
                            iCallback3 = iCallback;
                            jSONArray2 = jSONArray2;
                            z = z;
                            str = str;
                            imageHandler = this;
                        } else {
                            imageHandler = this;
                            iCallback3 = iCallback;
                        }
                    }
                } catch (Exception unused) {
                    imageHandler = this;
                    iCallback2 = iCallback;
                    FLog.e$default("ImageHandler", "chooseImage assemble result exception!", null, 4, null);
                    imageHandler.h.runOnUiThread(new j(iCallback2));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("tempFilePaths", jSONArray);
            jSONObject2.put("tempFiles", jSONArray2);
            jSONObject2.put("isOverChoose", z);
            imageHandler = this;
            try {
                iCallback2 = iCallback;
                try {
                    imageHandler.h.runOnUiThread(new i(iCallback2, jSONObject2));
                } catch (Exception unused2) {
                    FLog.e$default("ImageHandler", "chooseImage assemble result exception!", null, 4, null);
                    imageHandler.h.runOnUiThread(new j(iCallback2));
                }
            } catch (Exception unused3) {
                iCallback2 = iCallback;
                FLog.e$default("ImageHandler", "chooseImage assemble result exception!", null, 4, null);
                imageHandler.h.runOnUiThread(new j(iCallback2));
            }
        } catch (Exception unused4) {
            iCallback2 = iCallback3;
        }
    }

    private final File a(File file) throws Throwable {
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        String strB = u.b(name);
        if (StringsKt.isBlank(strB)) {
            return file;
        }
        if (StringsKt.equals(strB, "png", true)) {
            n.a(file.getAbsolutePath(), file.getAbsolutePath(), Bitmap.CompressFormat.PNG, 409600L);
        } else if (StringsKt.equals(strB, "jpg", true) || StringsKt.equals(strB, "jpeg", true)) {
            n.a(file.getAbsolutePath(), file.getAbsolutePath(), Bitmap.CompressFormat.JPEG, 409600L);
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
        this.b = (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 1 && Intrinsics.areEqual(jSONArrayOptJSONArray2.get(0), "original")) ? false : true;
        this.f = param.optInt("count", 9);
        String camera = param.optString(UserMessageType.CAMERA, CameraParams.DEVICE_POSITION_FACING_BACK);
        String appId = param.optString("appId", "");
        if (length == 1) {
            if (Intrinsics.areEqual(jSONArrayOptJSONArray.optString(0), "album")) {
                Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                a(event, callback, appId, jSONArrayOptJSONArray2);
                return;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(camera, "camera");
                Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                a(event, camera, appId, callback);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = jSONArrayOptJSONArray.optString(i2);
            if (Intrinsics.areEqual("album", strOptString)) {
                FragmentActivity fragmentActivity = this.h;
                arrayList.add(new BottomSheetMenuItem(fragmentActivity, i2, fragmentActivity.getString(R.string.fin_applet_album), (Drawable) null));
            } else if (Intrinsics.areEqual(UserMessageType.CAMERA, strOptString)) {
                FragmentActivity fragmentActivity2 = this.h;
                arrayList.add(new BottomSheetMenuItem(fragmentActivity2, i2, fragmentActivity2.getString(R.string.fin_applet_camera), (Drawable) null));
            }
        }
        FragmentActivity fragmentActivity3 = this.h;
        arrayList.add(new BottomSheetMenuItem(fragmentActivity3, length, fragmentActivity3.getString(R.string.fin_applet_cancel), (Drawable) null));
        new BottomSheet.Builder(this.h, ThemeModeUtil.getBottomSheetStyle(this.i.getFinAppConfig().getUiConfig(), this.h)).setMenuItems(arrayList).setListener(new b(event, callback, appId, jSONArrayOptJSONArray2, camera)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, SafetyApi.b bVar, String str2, JSONArray jSONArray) {
        try {
            Object objNewInstance = Class.forName("com.finogeeks.mop.picker.MediaPickerAppletHandler").getConstructor(null).newInstance(null);
            if (objNewInstance != null) {
                IMediaPickerAppletHandler iMediaPickerAppletHandler = (IMediaPickerAppletHandler) objNewInstance;
                if (!iMediaPickerAppletHandler.hasImageEngineDelegate()) {
                    a(str, bVar);
                    return;
                }
                List listListOf = CollectionsKt.listOf("image");
                String[] permissionList = PermissionConfig.getReadPermissionArray(this.h, listListOf);
                FragmentActivity fragmentActivity = this.h;
                Intrinsics.checkExpressionValueIsNotNull(permissionList, "permissionList");
                PermissionKt.askForPermissions(fragmentActivity, null, (String[]) Arrays.copyOf(permissionList, permissionList.length)).onGranted(new e(iMediaPickerAppletHandler, str2, jSONArray, listListOf, bVar, str)).onDenied(new f(bVar, str)).onDisallowByApplet((Function0<Unit>) new g(bVar, str)).go();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IMediaPickerAppletHandler");
        } catch (Exception e2) {
            e2.printStackTrace();
            a(str, bVar);
        }
    }

    private final void a(String str, SafetyApi.b bVar) {
        e0.a.a(this.h, this.f > 1, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, null, new c(bVar, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3, SafetyApi.b bVar) {
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.h, str3);
        ScopeRequest scopeRequest = new ScopeRequest();
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean == null) {
            Intrinsics.throwNpe();
        }
        scopeRequest.addScope(bean);
        FinAppInfo finAppInfo = this.i.getFinAppInfo();
        FinAppConfig finAppConfig = this.i.getFinAppConfig();
        appletScopeManager.requestScope(this.h, finAppInfo, finAppConfig, scopeRequest, new d(bean, finAppConfig, finAppInfo, str2, str3, bVar, str, appletScopeManager));
    }
}
