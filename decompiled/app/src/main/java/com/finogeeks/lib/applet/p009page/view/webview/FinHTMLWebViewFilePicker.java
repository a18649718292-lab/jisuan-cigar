package com.finogeeks.lib.applet.p009page.view.webview;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.MenuItem;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.f.a.p005a.EasyPhotosRequest;
import com.finogeeks.lib.applet.f.a.p005a.c.a;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0001.B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0002J#\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001a\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J \u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J3\u0010\u001c\u001a\u00020\r2\u0010\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010!J&\u0010\"\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b\u0018\u00010\b2\u0006\u0010$\u001a\u00020%J\u001c\u0010&\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010'\u001a\u00020\u0005J(\u0010(\u001a\u00020\r2\u001e\u0010)\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0+0*0\u001eH\u0002J\b\u0010,\u001a\u00020\rH\u0002J\b\u0010-\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/webview/FinHTMLWebViewFilePicker;", "", q2.b, "Landroid/app/Activity;", "appId", "", "(Landroid/app/Activity;Ljava/lang/String;)V", "valueCallback", "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "valueCallbackAboveL", "", "cancelFilePathCallback", "", "chooseFile", "mimeTypes", "allowMultiple", "", "([Ljava/lang/String;Z)V", "getTempDirPath", "handleCameraResult", "resultCode", "", "data", "Landroid/content/Intent;", "handleFileChooserResult", "onActivityResult", "requestCode", "onFileChooser", "acceptTypes", "", "isMultiple", "isCaptureEnabled", "(Ljava/util/List;ZLjava/lang/Boolean;)V", "onShowFileChooser", "filePathCallback", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "acceptType", "showBottomSheet", "items", "Lkotlin/Pair;", "Lkotlin/Function0;", "takePhoto", "takeVideo", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinHTMLWebViewFilePicker {
    private static final int REQ_CODE_FILE_CHOOSER = 1;
    private static final int REQ_CODE_TAKE_PHOTO = 2;
    private static final int REQ_CODE_TAKE_VIDEO = 3;
    private static final String TAG = "FinHTMLWebViewFilePicker";
    private final Activity activity;
    private final String appId;
    private ValueCallback<Uri> valueCallback;
    private ValueCallback<Uri[]> valueCallbackAboveL;

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ String[] c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String[] strArr, boolean z) {
            super(0);
            this.c = strArr;
            this.d = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.chooseFile(this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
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
            FinHTMLWebViewFilePicker.this.takePhoto();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.takeVideo();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ String[] c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String[] strArr, boolean z) {
            super(0);
            this.c = strArr;
            this.d = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.chooseFile(this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class f extends Lambda implements Function0<Unit> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.takePhoto();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ String[] c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String[] strArr, boolean z) {
            super(0);
            this.c = strArr;
            this.d = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.chooseFile(this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class h extends Lambda implements Function0<Unit> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinHTMLWebViewFilePicker.this.takeVideo();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    public static final class i implements BottomSheetListener {
        private boolean a;
        final /* synthetic */ String c;
        final /* synthetic */ List d;

        i(String str, List list) {
            this.c = str;
            this.d = list;
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            if (this.a) {
                return;
            }
            FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            if (Intrinsics.areEqual(String.valueOf(menuItem.getTitle()), this.c)) {
                FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
            } else {
                if (this.a) {
                    return;
                }
                ((Function0) ((Pair) this.d.get(menuItem.getItemId())).getSecond()).invoke();
                this.a = true;
            }
        }

        @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
        public void onSheetShown(BottomSheet bottomSheet, Object obj) {
            Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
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
            new EasyPhotosRequest(FinHTMLWebViewFilePicker.this.activity).a("IMAGE").b(FinHTMLWebViewFilePicker.this.getTempDirPath()).a(FinHTMLWebViewFilePicker.this.appId, 2);
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    static final class k extends Lambda implements Function1<String[], Unit> {
        k() {
            super(1);
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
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
            FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"requestPermission", "", "scopeBean", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "permission", "", "onGranted", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class m extends Lambda implements Function3<AppletScopeBean, String, Function0<? extends Unit>, Unit> {

        /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
        static final class a extends Lambda implements Function1<String[], Unit> {
            a() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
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
                FinHTMLWebViewFilePicker.this.cancelFilePathCallback();
            }
        }

        m() {
            super(3);
        }

        public final void a(AppletScopeBean scopeBean, String permission, Function0<Unit> onGranted) {
            Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
            Intrinsics.checkParameterIsNotNull(permission, "permission");
            Intrinsics.checkParameterIsNotNull(onGranted, "onGranted");
            PermissionKt.askForPermissions(FinHTMLWebViewFilePicker.this.activity, FinHTMLWebViewFilePicker.this.activity instanceof FinAppHomeActivity ? scopeBean.getDetailDesc(((FinAppHomeActivity) FinHTMLWebViewFilePicker.this.activity).a()) : null, permission).onGranted(onGranted).onDenied(new a()).onDisallowByApplet((Function0<Unit>) new b()).go();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AppletScopeBean appletScopeBean, String str, Function0<? extends Unit> function0) {
            a(appletScopeBean, str, function0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ m d;

        /* JADX INFO: compiled from: FinHTMLWebViewFilePicker.kt */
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
                new EasyPhotosRequest(FinHTMLWebViewFilePicker.this.activity).a("VIDEO").b(FinHTMLWebViewFilePicker.this.getTempDirPath()).a(FinHTMLWebViewFilePicker.this.appId, 3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Ref.ObjectRef objectRef, m mVar) {
            super(0);
            this.c = objectRef;
            this.d = mVar;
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

    public FinHTMLWebViewFilePicker(Activity activity, String appId) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.activity = activity;
        this.appId = appId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelFilePathCallback() {
        ValueCallback<Uri> valueCallback = this.valueCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.valueCallback = null;
        ValueCallback<Uri[]> valueCallback2 = this.valueCallbackAboveL;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        this.valueCallbackAboveL = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTempDirPath() {
        Activity activity = this.activity;
        if (activity instanceof FinAppHomeActivity) {
            String absolutePath = AppletTempDirProvider.INSTANCE.createByAppConfig(activity, ((FinAppHomeActivity) activity).a().getAppConfig()).getDirForWrite().getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "tempDirProvider.getDirForWrite().absolutePath");
            return absolutePath;
        }
        File fileD = c1.d(activity);
        Intrinsics.checkExpressionValueIsNotNull(fileD, "StorageUtil.getFinAppletTempDir(activity)");
        String absolutePath2 = fileD.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "StorageUtil.getFinApplet…ir(activity).absolutePath");
        return absolutePath2;
    }

    private final void handleCameraResult(int resultCode, Intent data) {
        if (resultCode != -1) {
            cancelFilePathCallback();
            return;
        }
        Photo photoA = a.a(data);
        if (photoA == null) {
            cancelFilePathCallback();
            return;
        }
        File file = new File(photoA.path);
        Uri uriA = Build.VERSION.SDK_INT >= 24 ? s.a(this.activity, file) : Uri.fromFile(file);
        if (uriA == null) {
            cancelFilePathCallback();
            return;
        }
        ValueCallback<Uri[]> valueCallback = this.valueCallbackAboveL;
        if (valueCallback != null) {
            if (valueCallback == null) {
                Intrinsics.throwNpe();
            }
            valueCallback.onReceiveValue(new Uri[]{uriA});
            this.valueCallbackAboveL = null;
            return;
        }
        ValueCallback<Uri> valueCallback2 = this.valueCallback;
        if (valueCallback2 != null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(uriA);
            }
            this.valueCallback = null;
        }
    }

    private final void handleFileChooserResult(int resultCode, Intent data) {
        Uri[] uriArr;
        Uri data2 = (data == null || resultCode != -1) ? null : data.getData();
        if (this.valueCallbackAboveL == null) {
            ValueCallback<Uri> valueCallback = this.valueCallback;
            if (valueCallback != null) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(data2);
                }
                this.valueCallback = null;
                return;
            }
            return;
        }
        if (data != null) {
            String dataString = data.getDataString();
            ClipData clipData = data.getClipData();
            if (clipData != null) {
                uriArr = new Uri[clipData.getItemCount()];
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    ClipData.Item item = clipData.getItemAt(i2);
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    uriArr[i2] = item.getUri();
                }
            } else {
                uriArr = null;
            }
            if (dataString != null) {
                uriArr = new Uri[]{Uri.parse(dataString)};
            }
            ValueCallback<Uri[]> valueCallback2 = this.valueCallbackAboveL;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(uriArr);
            }
            this.valueCallbackAboveL = null;
        }
    }

    private final void onFileChooser(List<String> acceptTypes, boolean isMultiple, Boolean isCaptureEnabled) {
        boolean z;
        boolean z2;
        List<String> listEmptyList;
        if (acceptTypes == null || acceptTypes.isEmpty()) {
            chooseFile(new String[]{"*/*"}, isMultiple);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : acceptTypes) {
            if (str == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else if (StringsKt.startsWith$default(str, ".", false, 2, (Object) null)) {
                String strSubstring = str.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                List<String> listD = com.finogeeks.lib.applet.modules.ext.n.d(strSubstring);
                listEmptyList = listD != null ? listD : CollectionsKt.listOfNotNull(MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
            } else if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "/", false, 2, (Object) null)) {
                listEmptyList = CollectionsKt.emptyList();
            } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "*", false, 2, (Object) null)) {
                listEmptyList = CollectionsKt.listOf(str);
            } else {
                listEmptyList = com.finogeeks.lib.applet.modules.ext.n.a(str);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            }
            CollectionsKt.addAll(arrayList, listEmptyList);
        }
        Object[] array = CollectionsKt.toSet(arrayList).toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        if (strArr.length != 0) {
            for (String str2 : strArr) {
                if (!Intrinsics.areEqual(str2, "*/*")) {
                }
            }
            String string = this.activity.getString(R.string.fin_applet_album);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.string.fin_applet_album)");
            String string2 = this.activity.getString(R.string.fin_applet_take_photo);
            Intrinsics.checkExpressionValueIsNotNull(string2, "activity.getString(R.string.fin_applet_take_photo)");
            String string3 = this.activity.getString(R.string.fin_applet_take_video);
            Intrinsics.checkExpressionValueIsNotNull(string3, "activity.getString(R.string.fin_applet_take_video)");
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                } else {
                    if (StringsKt.startsWith$default(strArr[i2], "image/", false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            int length2 = strArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    z2 = false;
                    break;
                } else {
                    if (StringsKt.startsWith$default(strArr[i3], "video/", false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                    i3++;
                }
            }
            if (z && z2) {
                showBottomSheet(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(string, new b(strArr, isMultiple)), TuplesKt.to(string2, new c()), TuplesKt.to(string3, new d())}));
                return;
            }
            if (z) {
                if (Intrinsics.areEqual((Object) isCaptureEnabled, (Object) true)) {
                    takePhoto();
                    return;
                } else {
                    showBottomSheet(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(string, new e(strArr, isMultiple)), TuplesKt.to(string2, new f())}));
                    return;
                }
            }
            if (z2) {
                showBottomSheet(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(string, new g(strArr, isMultiple)), TuplesKt.to(string3, new h())}));
                return;
            } else {
                chooseFile(strArr, isMultiple);
                return;
            }
        }
        chooseFile(new String[]{"*/*"}, isMultiple);
    }

    static /* synthetic */ void onFileChooser$default(FinHTMLWebViewFilePicker finHTMLWebViewFilePicker, List list, boolean z, Boolean bool, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            bool = null;
        }
        finHTMLWebViewFilePicker.onFileChooser(list, z, bool);
    }

    private final void showBottomSheet(List<? extends Pair<String, ? extends Function0<Unit>>> items) {
        FinAppConfig.UIConfig uiConfig;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        int i2 = 0;
        while (true) {
            uiConfig = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new BottomSheetMenuItem(this.activity, i2, (CharSequence) ((Pair) next).getFirst(), (Drawable) null));
            i2 = i3;
        }
        List<MenuItem> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        String string = this.activity.getString(R.string.fin_applet_cancel);
        Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.string.fin_applet_cancel)");
        mutableList.add(new BottomSheetMenuItem(this.activity, items.size(), string, (Drawable) null));
        if (this.activity instanceof FinAppHomeActivity) {
            uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
        } else {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if (finAppConfig != null) {
                uiConfig = finAppConfig.getUiConfig();
            }
        }
        new BottomSheet.Builder(this.activity, ThemeModeUtil.getBottomSheetStyle(uiConfig, this.activity)).setMenuItems(mutableList).setListener(new i(string, items)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void takePhoto() {
        String detailDesc;
        if (this.activity instanceof FinAppHomeActivity) {
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            detailDesc = bean.getDetailDesc(((FinAppHomeActivity) this.activity).a());
        } else {
            detailDesc = null;
        }
        PermissionKt.askForPermissions(this.activity, detailDesc, "android.permission.CAMERA").onGranted(new j()).onDenied(new k()).onDisallowByApplet((Function0<Unit>) new l()).go();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean] */
    public final void takeVideo() {
        m mVar = new m();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_CAMERA);
        if (bean == 0) {
            Intrinsics.throwNpe();
        }
        objectRef.element = bean;
        mVar.a((AppletScopeBean) objectRef.element, "android.permission.CAMERA", new n(objectRef, mVar));
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.valueCallback == null && this.valueCallbackAboveL == null) {
            return;
        }
        if (resultCode == 0) {
            cancelFilePathCallback();
            return;
        }
        if (requestCode == 1) {
            handleFileChooserResult(resultCode, data);
        } else if (requestCode == 2) {
            handleCameraResult(resultCode, data);
        } else {
            if (requestCode != 3) {
                return;
            }
            handleCameraResult(resultCode, data);
        }
    }

    public final boolean onShowFileChooser(ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
        this.valueCallbackAboveL = filePathCallback;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        onFileChooser(acceptTypes != null ? ArraysKt.toList(acceptTypes) : null, fileChooserParams.getMode() == 1, Boolean.valueOf(fileChooserParams.isCaptureEnabled()));
        return true;
    }

    public final void openFileChooser(ValueCallback<Uri> valueCallback, String acceptType) {
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        Intrinsics.checkParameterIsNotNull(acceptType, "acceptType");
        this.valueCallback = valueCallback;
        onFileChooser$default(this, CollectionsKt.listOf(acceptType), false, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void chooseFile(String[] mimeTypes, boolean allowMultiple) {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        int length = mimeTypes.length;
        if (length > 1) {
            intent.setType((String) ArraysKt.first(mimeTypes));
            Intrinsics.checkExpressionValueIsNotNull(intent.putExtra("android.intent.extra.MIME_TYPES", mimeTypes), "intent.putExtra(Intent.E…RA_MIME_TYPES, mimeTypes)");
        } else if (length > 0) {
            intent.setType((String) ArraysKt.first(mimeTypes));
        } else {
            intent.setType("*/*");
        }
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", allowMultiple);
        try {
            this.activity.startActivityForResult(intent, 1);
        } catch (Throwable th) {
            th.printStackTrace();
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.OPEN_DOCUMENT")) {
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                intent2.setType(intent.getType());
                intent2.putExtra("android.intent.extra.MIME_TYPES", mimeTypes);
                intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", allowMultiple);
                try {
                    this.activity.startActivityForResult(intent2, 1);
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    cancelFilePathCallback();
                }
            }
            cancelFilePathCallback();
        }
    }
}
