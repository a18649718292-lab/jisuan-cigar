package com.finogeeks.lib.applet.modules.barcode;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.ext.w;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Result;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: CaptureActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\bJ-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/finogeeks/lib/applet/modules/barcode/CaptureActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "initStatusBarStyle", "()Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "onResume", "onPause", "onDestroy", "outState", "onSaveInstanceState", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "checkSetBtnCenterHorizontal", "Lcom/finogeeks/lib/applet/modules/barcode/Decoder;", "createDecoder", "()Lcom/finogeeks/lib/applet/modules/barcode/Decoder;", "selectImage", "Lcom/finogeeks/lib/applet/modules/barcode/CaptureManager;", "capture", "Lcom/finogeeks/lib/applet/modules/barcode/CaptureManager;", "Landroid/view/GestureDetector;", "gestureDetector$delegate", "Lkotlin/Lazy;", "getGestureDetector", "()Landroid/view/GestureDetector;", "gestureDetector", "Landroid/os/Handler;", "resultHandler$delegate", "getResultHandler", "()Landroid/os/Handler;", "resultHandler", "Landroid/view/ScaleGestureDetector;", "scaleGestureDetector$delegate", "getScaleGestureDetector", "()Landroid/view/ScaleGestureDetector;", "scaleGestureDetector", "torchOn", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CaptureActivity extends com.finogeeks.lib.applet.modules.base.b {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CaptureActivity.class), "scaleGestureDetector", "getScaleGestureDetector()Landroid/view/ScaleGestureDetector;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CaptureActivity.class), "gestureDetector", "getGestureDetector()Landroid/view/GestureDetector;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CaptureActivity.class), "resultHandler", "getResultHandler()Landroid/os/Handler;"))};
    public static final a i = new a(null);
    private com.finogeeks.lib.applet.modules.barcode.d b;
    private boolean c;
    private final Lazy d = LazyKt.lazy(new i());
    private final Lazy e = LazyKt.lazy(new b());
    private final Lazy f = LazyKt.lazy(new h());
    private HashMap g;

    /* JADX INFO: compiled from: CaptureActivity.kt */
    public static final class a {
        private a() {
        }

        public final void a(Activity activity, Result result) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(result, "result");
            Intent intent = new Intent();
            intent.putExtra(WiseOpenHianalyticsData.UNION_RESULT, result.getText());
            intent.putExtra("scanType", result.getBarcodeFormat().toString());
            activity.setResult(-1, intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/GestureDetector;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<GestureDetector> {

        /* JADX INFO: compiled from: CaptureActivity.kt */
        public static final class a extends GestureDetector.SimpleOnGestureListener {
            a() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
                DecoratedBarcodeView barcodeScannerView = (DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView);
                Intrinsics.checkExpressionValueIsNotNull(barcodeScannerView, "barcodeScannerView");
                barcodeScannerView.getBarcodeView().i();
                return true;
            }
        }

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            return new GestureDetector(CaptureActivity.this, new a());
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    static final class c implements OnApplyWindowInsetsListener {
        final /* synthetic */ ViewGroup.MarginLayoutParams b;
        final /* synthetic */ int c;
        final /* synthetic */ ViewGroup.MarginLayoutParams d;
        final /* synthetic */ int e;

        c(ViewGroup.MarginLayoutParams marginLayoutParams, int i, ViewGroup.MarginLayoutParams marginLayoutParams2, int i2) {
            this.b = marginLayoutParams;
            this.c = i;
            this.d = marginLayoutParams2;
            this.e = i2;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            int paddingLeft = v.getPaddingLeft();
            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
            v.setPadding(paddingLeft, insets.getSystemWindowInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
            int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
            ViewGroup.MarginLayoutParams marginLayoutParams = this.b;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = this.c + systemWindowInsetBottom;
                ImageView flashlightIv = (ImageView) CaptureActivity.this._$_findCachedViewById(R.id.flashlightIv);
                Intrinsics.checkExpressionValueIsNotNull(flashlightIv, "flashlightIv");
                flashlightIv.setLayoutParams(marginLayoutParams);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.d;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = this.e + systemWindowInsetBottom;
                ImageView selectImageIv = (ImageView) CaptureActivity.this._$_findCachedViewById(R.id.selectImageIv);
                Intrinsics.checkExpressionValueIsNotNull(selectImageIv, "selectImageIv");
                selectImageIv.setLayoutParams(marginLayoutParams2);
            }
            return insets;
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CaptureActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    static final class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            CaptureActivity.this.c().onTouchEvent(motionEvent);
            return CaptureActivity.this.e().onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CaptureActivity captureActivity = CaptureActivity.this;
            captureActivity.c = !captureActivity.c;
            if (CaptureActivity.this.c) {
                ((DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView)).e();
            } else {
                ((DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView)).d();
            }
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CaptureActivity.this.f();
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<Handler> {

        /* JADX INFO: compiled from: CaptureActivity.kt */
        static final class a implements Handler.Callback {
            a() {
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                com.finogeeks.lib.applet.modules.barcode.u.a.a.b bVarC;
                Intrinsics.checkParameterIsNotNull(it, "it");
                if (CaptureActivity.this.isFinishing()) {
                    return true;
                }
                int i = it.what;
                if (i == 1004) {
                    try {
                        a aVar = CaptureActivity.i;
                        CaptureActivity captureActivity = CaptureActivity.this;
                        Object obj = it.obj;
                        if (obj == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.google.zxing.Result");
                        }
                        aVar.a(captureActivity, (Result) obj);
                        CaptureActivity.this.finish();
                        com.finogeeks.lib.applet.modules.barcode.d dVar = CaptureActivity.this.b;
                        if (dVar != null && (bVarC = dVar.c()) != null) {
                            bVarC.b();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (i == 1003) {
                    Toast.makeText(CaptureActivity.this, R.string.fin_applet_scan_image_failed, 0).show();
                }
                return true;
            }
        }

        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(new a());
        }
    }

    /* JADX INFO: compiled from: CaptureActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/ScaleGestureDetector;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function0<ScaleGestureDetector> {

        /* JADX INFO: compiled from: CaptureActivity.kt */
        public static final class a implements ScaleGestureDetector.OnScaleGestureListener {
            a() {
            }

            private final double a(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                float f = 1;
                if (scaleFactor > f) {
                    return ((double) scaleFactor) * 1.8d;
                }
                if (scaleFactor < f) {
                    return ((double) scaleFactor) / 1.8d;
                }
                return 1.0d;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkParameterIsNotNull(detector, "detector");
                double dA = a(detector);
                DecoratedBarcodeView barcodeScannerView = (DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView);
                Intrinsics.checkExpressionValueIsNotNull(barcodeScannerView, "barcodeScannerView");
                barcodeScannerView.getBarcodeView().a(dA, false);
                return false;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkParameterIsNotNull(detector, "detector");
                double dA = a(detector);
                DecoratedBarcodeView barcodeScannerView = (DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView);
                Intrinsics.checkExpressionValueIsNotNull(barcodeScannerView, "barcodeScannerView");
                barcodeScannerView.getBarcodeView().a(dA, true);
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkParameterIsNotNull(detector, "detector");
                double dA = a(detector);
                DecoratedBarcodeView barcodeScannerView = (DecoratedBarcodeView) CaptureActivity.this._$_findCachedViewById(R.id.barcodeScannerView);
                Intrinsics.checkExpressionValueIsNotNull(barcodeScannerView, "barcodeScannerView");
                barcodeScannerView.getBarcodeView().a(dA, false);
            }
        }

        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ScaleGestureDetector invoke() {
            return new ScaleGestureDetector(CaptureActivity.this, new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GestureDetector c() {
        Lazy lazy = this.e;
        KProperty kProperty = h[1];
        return (GestureDetector) lazy.getValue();
    }

    private final Handler d() {
        Lazy lazy = this.f;
        KProperty kProperty = h[2];
        return (Handler) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScaleGestureDetector e() {
        Lazy lazy = this.d;
        KProperty kProperty = h[0];
        return (ScaleGestureDetector) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        startActivityForResult(intent, 30030);
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i2) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) this.g.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.g.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    protected BaseActivity.StatusBarStyle initStatusBarStyle() {
        return BaseActivity.StatusBarStyle.TRANSPARENT_FRONT_LIGHT;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 30030) {
            new j(this, data != null ? data.getData() : null, b(), d()).a();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        com.finogeeks.lib.applet.modules.ext.a.a(this);
        super.onCreate(savedInstanceState);
        if (getApplicationInfo().targetSdkVersion >= 35 && Build.VERSION.SDK_INT >= 35) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        setContentView(R.layout.fin_applet_activity_barcode_capture);
        ImageView flashlightIv = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
        Intrinsics.checkExpressionValueIsNotNull(flashlightIv, "flashlightIv");
        ViewGroup.LayoutParams layoutParams = flashlightIv.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iIntValue = com.finogeeks.lib.applet.modules.ext.s.a(marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.bottomMargin) : null).intValue();
        ImageView selectImageIv = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
        Intrinsics.checkExpressionValueIsNotNull(selectImageIv, "selectImageIv");
        ViewGroup.LayoutParams layoutParams2 = selectImageIv.getLayoutParams();
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams2 = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        ViewCompat.setOnApplyWindowInsetsListener((ImageView) _$_findCachedViewById(R.id.backIv), new c(marginLayoutParams, iIntValue, marginLayoutParams2, com.finogeeks.lib.applet.modules.ext.s.a(marginLayoutParams2 != null ? Integer.valueOf(marginLayoutParams2.bottomMargin) : null).intValue()));
        ((ImageView) _$_findCachedViewById(R.id.backIv)).setOnClickListener(new d());
        ((DecoratedBarcodeView) _$_findCachedViewById(R.id.barcodeScannerView)).setOnTouchListener(new e());
        if (com.finogeeks.lib.applet.modules.barcode.t.b.a(this)) {
            ImageView flashlightIv2 = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
            Intrinsics.checkExpressionValueIsNotNull(flashlightIv2, "flashlightIv");
            flashlightIv2.setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.flashlightIv)).setOnClickListener(new f());
        }
        if (!getIntent().getBooleanExtra("onlyFromCamera", false)) {
            ImageView selectImageIv2 = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
            Intrinsics.checkExpressionValueIsNotNull(selectImageIv2, "selectImageIv");
            selectImageIv2.setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.selectImageIv)).setOnClickListener(new g());
        }
        a();
        com.finogeeks.lib.applet.modules.barcode.d dVar = new com.finogeeks.lib.applet.modules.barcode.d(this, (DecoratedBarcodeView) _$_findCachedViewById(R.id.barcodeScannerView));
        dVar.a(getIntent(), savedInstanceState);
        dVar.b();
        this.b = dVar;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.finogeeks.lib.applet.modules.barcode.d dVar = this.b;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return ((DecoratedBarcodeView) _$_findCachedViewById(R.id.barcodeScannerView)).onKeyDown(keyCode, event) || super.onKeyDown(keyCode, event);
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.finogeeks.lib.applet.modules.barcode.d dVar = this.b;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        Intrinsics.checkParameterIsNotNull(grantResults, "grantResults");
        com.finogeeks.lib.applet.modules.barcode.d dVar = this.b;
        if (dVar != null) {
            dVar.a(requestCode, permissions, grantResults);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.finogeeks.lib.applet.modules.barcode.d dVar = this.b;
        if (dVar != null) {
            dVar.g();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        super.onSaveInstanceState(outState);
        com.finogeeks.lib.applet.modules.barcode.d dVar = this.b;
        if (dVar != null) {
            dVar.a(outState);
        }
    }

    private final com.finogeeks.lib.applet.modules.barcode.e b() {
        DecoratedBarcodeView barcodeScannerView = (DecoratedBarcodeView) _$_findCachedViewById(R.id.barcodeScannerView);
        Intrinsics.checkExpressionValueIsNotNull(barcodeScannerView, "barcodeScannerView");
        com.finogeeks.lib.applet.modules.barcode.f decoderFactory = barcodeScannerView.getDecoderFactory();
        com.finogeeks.lib.applet.modules.barcode.g gVar = new com.finogeeks.lib.applet.modules.barcode.g();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, gVar);
        com.finogeeks.lib.applet.modules.barcode.e decoder = decoderFactory.a(enumMap);
        gVar.a(decoder);
        Intrinsics.checkExpressionValueIsNotNull(decoder, "decoder");
        return decoder;
    }

    private final void a() {
        ImageView flashlightIv = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
        Intrinsics.checkExpressionValueIsNotNull(flashlightIv, "flashlightIv");
        if (w.b(flashlightIv)) {
            ImageView selectImageIv = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
            Intrinsics.checkExpressionValueIsNotNull(selectImageIv, "selectImageIv");
            if (w.b(selectImageIv)) {
                return;
            }
        }
        ImageView flashlightIv2 = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
        Intrinsics.checkExpressionValueIsNotNull(flashlightIv2, "flashlightIv");
        if (w.b(flashlightIv2)) {
            ImageView flashlightIv3 = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
            Intrinsics.checkExpressionValueIsNotNull(flashlightIv3, "flashlightIv");
            ViewGroup.LayoutParams layoutParams = flashlightIv3.getLayoutParams();
            if (layoutParams != null) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.removeRule(16);
                layoutParams2.addRule(14);
                ImageView flashlightIv4 = (ImageView) _$_findCachedViewById(R.id.flashlightIv);
                Intrinsics.checkExpressionValueIsNotNull(flashlightIv4, "flashlightIv");
                flashlightIv4.setLayoutParams(layoutParams2);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
        }
        ImageView selectImageIv2 = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
        Intrinsics.checkExpressionValueIsNotNull(selectImageIv2, "selectImageIv");
        if (w.b(selectImageIv2)) {
            ImageView selectImageIv3 = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
            Intrinsics.checkExpressionValueIsNotNull(selectImageIv3, "selectImageIv");
            ViewGroup.LayoutParams layoutParams3 = selectImageIv3.getLayoutParams();
            if (layoutParams3 != null) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.removeRule(17);
                layoutParams4.addRule(14);
                ImageView selectImageIv4 = (ImageView) _$_findCachedViewById(R.id.selectImageIv);
                Intrinsics.checkExpressionValueIsNotNull(selectImageIv4, "selectImageIv");
                selectImageIv4.setLayoutParams(layoutParams4);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }
}
