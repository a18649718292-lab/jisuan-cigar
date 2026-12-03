package com.wsjsq_rn_app.customapi;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.modules.barcode.zxing.integration.android.IntentIntegrator;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.OnErrorCallback;
import com.huawei.hms.hmsscankit.OnResultCallback;
import com.huawei.hms.hmsscankit.RemoteView;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanFrame;
import com.huawei.hms.ml.scan.HmsScanFrameOptions;
import com.huawei.hms.ml.scan.HmsScanResult;
import com.huawei.hms.network.ai.a0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ScanCodeActivity extends AppCompatActivity {
    private static final String CAMERA_PERMISSION = "android.permission.CAMERA";
    private static final int COLOR_SCAN_ACCENT = Color.rgb(38, 210, 161);
    public static final String EXTRA_ERROR_MESSAGE = "scan.error";
    public static final String EXTRA_ONLY_FROM_CAMERA = "scan.onlyFromCamera";
    public static final String EXTRA_RESULT_JSON = "scan.result";
    public static final String EXTRA_SCAN_TYPES = "scan.scanType";
    private static final int REQUEST_ALBUM_IMAGE = 8962;
    private static final int REQUEST_CAMERA_PERMISSION = 8961;
    private static final String TAG = "ScanCodeActivity";
    private boolean activityResumed;
    private boolean activityStarted;
    private FrameLayout cameraContainer;
    private ScanCandidateOverlayView candidateOverlay;
    private boolean completed;
    private ScannerIconView flashIcon;
    private TextView flashLabel;
    private boolean handlingScanResult;
    private boolean onlyFromCamera;
    private RemoteView remoteView;
    private boolean remoteViewCreated;
    private FrameLayout scannerRoot;
    private final ExecutorService imageDecodeExecutor = Executors.newSingleThreadExecutor();
    private final List<Integer> scanFormats = new ArrayList();

    private interface CandidateSelectionListener {
        void onCancel();

        void onSelected(HmsScan hmsScan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface PreviewFrameCallback {
        void onCaptured(Bitmap bitmap);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(final Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.addFlags(128);
        this.onlyFromCamera = getIntent().getBooleanExtra(EXTRA_ONLY_FROM_CAMERA, false);
        if (!resolveScanFormats(getIntent().getStringArrayExtra(EXTRA_SCAN_TYPES))) {
            finishWithError("scanCode:fail invalid scanType");
            return;
        }
        createScannerUi();
        if (ContextCompat.checkSelfPermission(this, CAMERA_PERMISSION) == 0) {
            this.cameraContainer.post(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m298lambda$onCreate$0$comwsjsq_rn_appcustomapiScanCodeActivity(bundle);
                }
            });
        } else {
            ActivityCompat.requestPermissions(this, new String[]{CAMERA_PERMISSION}, REQUEST_CAMERA_PERMISSION);
        }
    }

    private boolean resolveScanFormats(String[] strArr) {
        List<String> listAsList;
        if (strArr == null || strArr.length == 0) {
            listAsList = Arrays.asList("barCode", "qrCode");
        } else {
            listAsList = Arrays.asList(strArr);
        }
        for (String str : listAsList) {
            String lowerCase = str != null ? str.replace("_", "").replace(a0.n, "").trim().toLowerCase(Locale.ROOT) : "";
            if ("barcode".equals(lowerCase)) {
                addFormats(HmsScan.CODABAR_SCAN_TYPE, HmsScan.CODE39_SCAN_TYPE, HmsScan.CODE93_SCAN_TYPE, HmsScan.CODE128_SCAN_TYPE, HmsScan.EAN8_SCAN_TYPE, HmsScan.EAN13_SCAN_TYPE, HmsScan.ITF14_SCAN_TYPE, HmsScan.UPCCODE_A_SCAN_TYPE, HmsScan.UPCCODE_E_SCAN_TYPE);
            } else if ("qrcode".equals(lowerCase)) {
                addFormats(HmsScan.QRCODE_SCAN_TYPE, HmsScan.AZTEC_SCAN_TYPE);
            } else if ("datamatrix".equals(lowerCase)) {
                addFormats(HmsScan.DATAMATRIX_SCAN_TYPE);
            } else if ("pdf417".equals(lowerCase)) {
                addFormats(HmsScan.PDF417_SCAN_TYPE);
            }
        }
        return !this.scanFormats.isEmpty();
    }

    private void addFormats(int... iArr) {
        for (int i : iArr) {
            if (!this.scanFormats.contains(Integer.valueOf(i))) {
                this.scanFormats.add(Integer.valueOf(i));
            }
        }
    }

    private void createScannerUi() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.scannerRoot = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        FrameLayout frameLayout2 = new FrameLayout(this);
        this.cameraContainer = frameLayout2;
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(new ScanOverlayView(this), new FrameLayout.LayoutParams(-1, -1));
        final FrameLayout frameLayout3 = new FrameLayout(this);
        FrameLayout frameLayoutCreateIconButton = createIconButton(0, "关闭扫码");
        frameLayoutCreateIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m283lambda$createScannerUi$1$comwsjsq_rn_appcustomapiScanCodeActivity(view);
            }
        });
        final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(44.0f), dp(44.0f), 8388627);
        layoutParams.leftMargin = dp(16.0f);
        frameLayout3.addView(frameLayoutCreateIconButton, layoutParams);
        TextView textView = new TextView(this);
        textView.setText("扫一扫");
        textView.setTextColor(-1);
        textView.setTextSize(19.0f);
        textView.setTypeface(Typeface.DEFAULT, 1);
        textView.setGravity(17);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, dp(60.0f));
        layoutParams2.leftMargin = dp(68.0f);
        layoutParams2.rightMargin = dp(68.0f);
        frameLayout3.addView(textView, layoutParams2);
        final FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, dp(60.0f), 48);
        frameLayout.addView(frameLayout3, layoutParams3);
        final LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        TextView textView2 = new TextView(this);
        textView2.setText("对准二维码或条码");
        textView2.setTextColor(-1);
        textView2.setTextSize(17.0f);
        textView2.setTypeface(Typeface.DEFAULT, 1);
        textView2.setGravity(17);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        TextView textView3 = new TextView(this);
        textView3.setText("码进入画面即可自动识别");
        textView3.setTextColor(-637534209);
        textView3.setTextSize(14.0f);
        textView3.setGravity(17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = dp(8.0f);
        linearLayout.addView(textView3, layoutParams4);
        final FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2, 49);
        layoutParams5.topMargin = dp(86.0f);
        frameLayout.addView(linearLayout, layoutParams5);
        final LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(dp(8.0f), dp(6.0f), dp(8.0f), dp(6.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1206247643);
        gradientDrawable.setCornerRadius(dp(24.0f));
        gradientDrawable.setStroke(dp(1.0f), 872415231);
        linearLayout2.setBackground(gradientDrawable);
        if (!this.onlyFromCamera) {
            linearLayout2.addView(createActionButton(1, "相册", new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.openAlbum();
                }
            }), new LinearLayout.LayoutParams(dp(104.0f), dp(78.0f)));
        }
        LinearLayout linearLayoutCreateActionButton = createActionButton(2, "手电筒", new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m284lambda$createScannerUi$2$comwsjsq_rn_appcustomapiScanCodeActivity();
            }
        });
        this.flashIcon = (ScannerIconView) linearLayoutCreateActionButton.getTag();
        this.flashLabel = (TextView) linearLayoutCreateActionButton.getChildAt(1);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(dp(104.0f), dp(78.0f));
        if (!this.onlyFromCamera) {
            layoutParams6.leftMargin = dp(6.0f);
        }
        linearLayout2.addView(linearLayoutCreateActionButton, layoutParams6);
        final FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, dp(90.0f), 81);
        layoutParams7.bottomMargin = dp(20.0f);
        frameLayout.addView(linearLayout2, layoutParams7);
        setContentView(frameLayout);
        ViewCompat.setOnApplyWindowInsetsListener(frameLayout, new OnApplyWindowInsetsListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return this.f$0.m285lambda$createScannerUi$3$comwsjsq_rn_appcustomapiScanCodeActivity(layoutParams, layoutParams3, layoutParams5, layoutParams7, frameLayout3, linearLayout, linearLayout2, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(frameLayout);
    }

    /* JADX INFO: renamed from: lambda$createScannerUi$1$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m283lambda$createScannerUi$1$comwsjsq_rn_appcustomapiScanCodeActivity(View view) {
        finishWithError("scanCode:fail cancel");
    }

    /* JADX INFO: renamed from: lambda$createScannerUi$3$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m285lambda$createScannerUi$3$comwsjsq_rn_appcustomapiScanCodeActivity(FrameLayout.LayoutParams layoutParams, FrameLayout.LayoutParams layoutParams2, FrameLayout.LayoutParams layoutParams3, FrameLayout.LayoutParams layoutParams4, FrameLayout frameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        layoutParams.leftMargin = insets.left + dp(16.0f);
        layoutParams2.topMargin = insets.top + dp(6.0f);
        layoutParams3.topMargin = insets.top + dp(86.0f);
        layoutParams4.bottomMargin = insets.bottom + dp(20.0f);
        frameLayout.setLayoutParams(layoutParams2);
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout2.setLayoutParams(layoutParams4);
        return windowInsetsCompat;
    }

    private FrameLayout createIconButton(int i, String str) {
        FrameLayout frameLayout = new FrameLayout(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(1712658976);
        gradientDrawable.setStroke(dp(1.0f), 1157627903);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setContentDescription(str);
        ScannerIconView scannerIconView = new ScannerIconView(this, i);
        frameLayout.addView(scannerIconView, new FrameLayout.LayoutParams(dp(22.0f), dp(22.0f), 17));
        frameLayout.setTag(scannerIconView);
        return frameLayout;
    }

    private LinearLayout createActionButton(int i, String str, final Runnable runnable) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription(str);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp(18.0f));
        linearLayout.setBackground(new RippleDrawable(ColorStateList.valueOf(1090519039), null, gradientDrawable));
        ScannerIconView scannerIconView = new ScannerIconView(this, i);
        linearLayout.addView(scannerIconView, new LinearLayout.LayoutParams(dp(24.0f), dp(24.0f)));
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = dp(6.0f);
        linearLayout.addView(textView, layoutParams);
        linearLayout.setTag(scannerIconView);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                runnable.run();
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createRemoteView, reason: merged with bridge method [inline-methods] */
    public void m298lambda$onCreate$0$comwsjsq_rn_appcustomapiScanCodeActivity(Bundle bundle) {
        if (this.remoteView != null || isFinishing()) {
            return;
        }
        try {
            ScanUtil.setOperationTrackingEnabled(false);
            int[] intArray = toIntArray(this.scanFormats);
            RemoteView remoteViewBuild = new RemoteView.Builder().setContext(this).setBoundingBox(getScanBoundingBox()).setContinuouslyScan(false).setFormat(intArray[0], Arrays.copyOfRange(intArray, 1, intArray.length)).enableReturnBitmap().build();
            this.remoteView = remoteViewBuild;
            remoteViewBuild.setOnResultCallback(new AnonymousClass1());
            this.remoteView.setOnErrorCallback(new AnonymousClass2());
            this.remoteView.onCreate(bundle);
            this.cameraContainer.addView(this.remoteView, 0, new FrameLayout.LayoutParams(-1, -1));
            this.remoteViewCreated = true;
            if (this.activityStarted) {
                this.remoteView.onStart();
            }
            if (this.activityResumed) {
                this.remoteView.onResume();
            }
        } catch (RuntimeException unused) {
            finishWithError("scanCode:fail camera error");
        }
    }

    /* JADX INFO: renamed from: com.wsjsq_rn_app.customapi.ScanCodeActivity$1, reason: invalid class name */
    class AnonymousClass1 implements OnResultCallback {
        AnonymousClass1() {
        }

        /* JADX INFO: renamed from: lambda$onResult$0$com-wsjsq_rn_app-customapi-ScanCodeActivity$1, reason: not valid java name */
        /* synthetic */ void m301lambda$onResult$0$comwsjsq_rn_appcustomapiScanCodeActivity$1(HmsScan[] hmsScanArr) {
            ScanCodeActivity.this.handleCameraScanResults(hmsScanArr);
        }

        @Override // com.huawei.hms.hmsscankit.OnResultCallback
        public void onResult(final HmsScan[] hmsScanArr) {
            ScanCodeActivity.this.runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m301lambda$onResult$0$comwsjsq_rn_appcustomapiScanCodeActivity$1(hmsScanArr);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wsjsq_rn_app.customapi.ScanCodeActivity$2, reason: invalid class name */
    class AnonymousClass2 implements OnErrorCallback {
        AnonymousClass2() {
        }

        @Override // com.huawei.hms.hmsscankit.OnErrorCallback
        public void onError(final int i) {
            Log.e(ScanCodeActivity.TAG, "Scan Kit error: " + i);
            ScanCodeActivity.this.runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m302lambda$onError$0$comwsjsq_rn_appcustomapiScanCodeActivity$2(i);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onError$0$com-wsjsq_rn_app-customapi-ScanCodeActivity$2, reason: not valid java name */
        /* synthetic */ void m302lambda$onError$0$comwsjsq_rn_appcustomapiScanCodeActivity$2(int i) {
            if (ScanCodeActivity.this.completed) {
                return;
            }
            Toast.makeText(ScanCodeActivity.this, "扫码服务初始化失败（" + i + "）", 1).show();
        }
    }

    private Rect getScanBoundingBox() {
        int[] iArr = new int[2];
        this.cameraContainer.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.cameraContainer.getWidth() + i, iArr[1] + this.cameraContainer.getHeight());
    }

    private int[] toIntArray(List<Integer> list) {
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = list.get(i).intValue();
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCameraScanResults(HmsScan[] hmsScanArr) {
        if (this.completed || this.handlingScanResult) {
            return;
        }
        final List<HmsScan> listUniqueScans = uniqueScans(hmsScanArr);
        if (listUniqueScans.isEmpty()) {
            return;
        }
        final HmsScan hmsScan = listUniqueScans.get(0);
        if (listUniqueScans.size() > 1) {
            capturePreviewFrame(hmsScan, new PreviewFrameCallback() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda12
                @Override // com.wsjsq_rn_app.customapi.ScanCodeActivity.PreviewFrameCallback
                public final void onCaptured(Bitmap bitmap) {
                    this.f$0.m292lambda$handleCameraScanResults$5$comwsjsq_rn_appcustomapiScanCodeActivity(listUniqueScans, bitmap);
                }
            });
        } else {
            capturePreviewFrame(hmsScan, new PreviewFrameCallback() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda13
                @Override // com.wsjsq_rn_app.customapi.ScanCodeActivity.PreviewFrameCallback
                public final void onCaptured(Bitmap bitmap) {
                    this.f$0.m293lambda$handleCameraScanResults$6$comwsjsq_rn_appcustomapiScanCodeActivity(hmsScan, listUniqueScans, bitmap);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$handleCameraScanResults$5$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m292lambda$handleCameraScanResults$5$comwsjsq_rn_appcustomapiScanCodeActivity(List list, Bitmap bitmap) {
        if (bitmap == null) {
            showScanCandidates(list, null);
        } else {
            decodeCameraFrame(bitmap, list);
        }
    }

    /* JADX INFO: renamed from: lambda$handleCameraScanResults$6$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m293lambda$handleCameraScanResults$6$comwsjsq_rn_appcustomapiScanCodeActivity(HmsScan hmsScan, List list, Bitmap bitmap) {
        if (bitmap == null) {
            finishWithResult(hmsScan);
        } else {
            decodeCameraFrame(bitmap, list);
        }
    }

    private void capturePreviewFrame(final HmsScan hmsScan, final PreviewFrameCallback previewFrameCallback) {
        this.handlingScanResult = true;
        Bitmap bitmapCaptureTexturePreview = captureTexturePreview();
        if (bitmapCaptureTexturePreview != null) {
            pauseScanningForSelection();
            previewFrameCallback.onCaptured(bitmapCaptureTexturePreview);
            return;
        }
        SurfaceView surfaceView = (SurfaceView) findPreviewSurface(this.remoteView, SurfaceView.class);
        if (Build.VERSION.SDK_INT >= 24 && surfaceView != null && surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0) {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            try {
                PixelCopy.request(surfaceView, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda20
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        this.f$0.m282lambda$capturePreviewFrame$7$comwsjsq_rn_appcustomapiScanCodeActivity(previewFrameCallback, bitmapCreateBitmap, hmsScan, i);
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (RuntimeException e) {
                Log.w(TAG, "Unable to capture Scan Kit surface preview", e);
                pauseScanningForSelection();
                if (!bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                previewFrameCallback.onCaptured(copyFallbackScanBitmap(hmsScan));
                return;
            }
        }
        pauseScanningForSelection();
        previewFrameCallback.onCaptured(copyFallbackScanBitmap(hmsScan));
    }

    /* JADX INFO: renamed from: lambda$capturePreviewFrame$7$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m282lambda$capturePreviewFrame$7$comwsjsq_rn_appcustomapiScanCodeActivity(PreviewFrameCallback previewFrameCallback, Bitmap bitmap, HmsScan hmsScan, int i) {
        pauseScanningForSelection();
        if (i == 0) {
            previewFrameCallback.onCaptured(bitmap);
        } else {
            bitmap.recycle();
            previewFrameCallback.onCaptured(copyFallbackScanBitmap(hmsScan));
        }
    }

    private Bitmap captureTexturePreview() {
        TextureView textureView = (TextureView) findPreviewSurface(this.remoteView, TextureView.class);
        if (textureView != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            try {
                return textureView.getBitmap(textureView.getWidth(), textureView.getHeight());
            } catch (RuntimeException e) {
                Log.w(TAG, "Unable to capture Scan Kit texture preview", e);
            }
        }
        return null;
    }

    private <T extends View> T findPreviewSurface(View view, Class<T> cls) {
        if (view == null) {
            return null;
        }
        if (cls.isInstance(view)) {
            return cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                T t = (T) findPreviewSurface(viewGroup.getChildAt(i), cls);
                if (t != null) {
                    return t;
                }
            }
        }
        return null;
    }

    private Bitmap copyFallbackScanBitmap(HmsScan hmsScan) {
        Bitmap originalBitmap = hmsScan.getOriginalBitmap();
        if (originalBitmap != null && !originalBitmap.isRecycled()) {
            try {
                return originalBitmap.copy(Bitmap.Config.ARGB_8888, false);
            } catch (RuntimeException e) {
                Log.w(TAG, "Unable to copy Scan Kit result image", e);
            }
        }
        return null;
    }

    private void decodeCameraFrame(final Bitmap bitmap, final List<HmsScan> list) {
        final HmsScan hmsScan = list.get(0);
        this.imageDecodeExecutor.execute(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m289lambda$decodeCameraFrame$13$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, list, hmsScan);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x006e, blocks: (B:9:0x0021, B:17:0x0035, B:33:0x0065), top: B:53:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0070 A[Catch: all -> 0x0085, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0085, blocks: (B:31:0x0058, B:37:0x0070), top: B:51:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: lambda$decodeCameraFrame$13$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m289lambda$decodeCameraFrame$13$comwsjsq_rn_appcustomapiScanCodeActivity(final Bitmap bitmap, final List list, final HmsScan hmsScan) throws Throwable {
        Throwable e;
        boolean z;
        boolean z2 = true;
        try {
            try {
                HmsScanResult hmsScanResultDecode = ScanUtil.decode(this, new HmsScanFrame(bitmap), buildMultiScanFrameOptions());
                final List<HmsScan> listUniqueScans = uniqueScans(hmsScanResultDecode == null ? null : hmsScanResultDecode.getHmsScans());
                try {
                    if (listUniqueScans.size() <= 1) {
                        if (list.size() > 1) {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda14
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m291lambda$decodeCameraFrame$9$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, list);
                                }
                            });
                        } else {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda15
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m286lambda$decodeCameraFrame$10$comwsjsq_rn_appcustomapiScanCodeActivity(listUniqueScans, hmsScan);
                                }
                            });
                            z2 = false;
                        }
                        if (z2 || bitmap.isRecycled()) {
                        }
                        bitmap.recycle();
                        return;
                    }
                    runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda11
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m290lambda$decodeCameraFrame$8$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, listUniqueScans);
                        }
                    });
                    if (z2) {
                    }
                } catch (OutOfMemoryError | RuntimeException e2) {
                    e = e2;
                    z = true;
                    try {
                        Log.w(TAG, "Multi-code frame decode failed; using camera callback results", e);
                        if (list.size() > 1) {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m287lambda$decodeCameraFrame$11$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, list);
                                }
                            });
                        } else {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda17
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m288lambda$decodeCameraFrame$12$comwsjsq_rn_appcustomapiScanCodeActivity(hmsScan);
                                }
                            });
                            z2 = z;
                        }
                        if (z2 || bitmap.isRecycled()) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        z2 = z;
                        if (!z2 && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (!z2) {
                    bitmap.recycle();
                }
                throw th;
            }
        } catch (OutOfMemoryError e3) {
            e = e3;
            e = e;
            z = false;
            Log.w(TAG, "Multi-code frame decode failed; using camera callback results", e);
            if (list.size() > 1) {
                runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m287lambda$decodeCameraFrame$11$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, list);
                    }
                });
            } else {
                runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m288lambda$decodeCameraFrame$12$comwsjsq_rn_appcustomapiScanCodeActivity(hmsScan);
                    }
                });
                z2 = z;
            }
            if (z2) {
            }
        } catch (RuntimeException e4) {
            e = e4;
            e = e;
            z = false;
            Log.w(TAG, "Multi-code frame decode failed; using camera callback results", e);
            if (list.size() > 1) {
                runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m287lambda$decodeCameraFrame$11$comwsjsq_rn_appcustomapiScanCodeActivity(bitmap, list);
                    }
                });
            } else {
                runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m288lambda$decodeCameraFrame$12$comwsjsq_rn_appcustomapiScanCodeActivity(hmsScan);
                    }
                });
                z2 = z;
            }
            if (z2) {
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
            if (!z2) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: lambda$decodeCameraFrame$8$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m290lambda$decodeCameraFrame$8$comwsjsq_rn_appcustomapiScanCodeActivity(Bitmap bitmap, List list) {
        this.handlingScanResult = false;
        if (!this.completed) {
            showScanCandidates(list, bitmap);
        } else {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: lambda$decodeCameraFrame$9$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m291lambda$decodeCameraFrame$9$comwsjsq_rn_appcustomapiScanCodeActivity(Bitmap bitmap, List list) {
        this.handlingScanResult = false;
        if (!this.completed) {
            showScanCandidates(list, bitmap);
        } else {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: lambda$decodeCameraFrame$10$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m286lambda$decodeCameraFrame$10$comwsjsq_rn_appcustomapiScanCodeActivity(List list, HmsScan hmsScan) {
        this.handlingScanResult = false;
        if (this.completed) {
            return;
        }
        if (list.size() == 1) {
            finishWithResult((HmsScan) list.get(0));
        } else {
            finishWithResult(hmsScan);
        }
    }

    /* JADX INFO: renamed from: lambda$decodeCameraFrame$11$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m287lambda$decodeCameraFrame$11$comwsjsq_rn_appcustomapiScanCodeActivity(Bitmap bitmap, List list) {
        this.handlingScanResult = false;
        if (!this.completed) {
            showScanCandidates(list, bitmap);
        } else {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: lambda$decodeCameraFrame$12$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m288lambda$decodeCameraFrame$12$comwsjsq_rn_appcustomapiScanCodeActivity(HmsScan hmsScan) {
        this.handlingScanResult = false;
        if (this.completed) {
            return;
        }
        finishWithResult(hmsScan);
    }

    private HmsScanFrameOptions buildMultiScanFrameOptions() {
        int[] intArray = toIntArray(this.scanFormats);
        return new HmsScanFrameOptions.Creator().setHmsScanTypes(intArray[0], Arrays.copyOfRange(intArray, 1, intArray.length)).setPhotoMode(true).setMultiMode(true).setParseResult(true).create();
    }

    private List<HmsScan> uniqueScans(HmsScan[] hmsScanArr) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (hmsScanArr == null) {
            return arrayList;
        }
        for (HmsScan hmsScan : hmsScanArr) {
            if (hmsScan != null) {
                String originalValue = hmsScan.getOriginalValue();
                if (originalValue == null || originalValue.isEmpty()) {
                    byte[] originValueByte = hmsScan.getOriginValueByte();
                    originalValue = originValueByte == null ? "" : Base64.encodeToString(originValueByte, 2);
                }
                if (!originalValue.isEmpty()) {
                    if (hashSet.add(hmsScan.getScanType() + ":" + originalValue)) {
                        arrayList.add(hmsScan);
                    }
                }
            }
        }
        return arrayList;
    }

    private void pauseScanningForSelection() {
        this.handlingScanResult = true;
        RemoteView remoteView = this.remoteView;
        if (remoteView != null) {
            remoteView.pauseContinuouslyScan();
        }
    }

    private void showScanCandidates(List<HmsScan> list, Bitmap bitmap) {
        if (this.completed || list.isEmpty() || this.scannerRoot == null) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
            return;
        }
        this.handlingScanResult = true;
        removeCandidateOverlay();
        ScanCandidateOverlayView scanCandidateOverlayView = new ScanCandidateOverlayView(this, bitmap, list, new CandidateSelectionListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity.3
            @Override // com.wsjsq_rn_app.customapi.ScanCodeActivity.CandidateSelectionListener
            public void onSelected(HmsScan hmsScan) {
                ScanCodeActivity.this.removeCandidateOverlay();
                ScanCodeActivity.this.finishWithResult(hmsScan);
            }

            @Override // com.wsjsq_rn_app.customapi.ScanCodeActivity.CandidateSelectionListener
            public void onCancel() {
                ScanCodeActivity.this.removeCandidateOverlay();
                ScanCodeActivity.this.resumeScanning();
            }
        });
        this.candidateOverlay = scanCandidateOverlayView;
        this.scannerRoot.addView(scanCandidateOverlayView, new FrameLayout.LayoutParams(-1, -1));
        ViewCompat.setOnApplyWindowInsetsListener(this.candidateOverlay, new OnApplyWindowInsetsListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda6
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return this.f$0.m300lambda$showScanCandidates$14$comwsjsq_rn_appcustomapiScanCodeActivity(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(this.candidateOverlay);
    }

    /* JADX INFO: renamed from: lambda$showScanCandidates$14$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m300lambda$showScanCandidates$14$comwsjsq_rn_appcustomapiScanCodeActivity(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        this.candidateOverlay.setSafeInsets(insets.left, insets.top, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCandidateOverlay() {
        ScanCandidateOverlayView scanCandidateOverlayView = this.candidateOverlay;
        if (scanCandidateOverlayView != null) {
            this.candidateOverlay = null;
            this.scannerRoot.removeView(scanCandidateOverlayView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toggleLight, reason: merged with bridge method [inline-methods] */
    public void m284lambda$createScannerUi$2$comwsjsq_rn_appcustomapiScanCodeActivity() {
        RemoteView remoteView = this.remoteView;
        if (remoteView == null) {
            return;
        }
        remoteView.switchLight();
        boolean lightStatus = this.remoteView.getLightStatus();
        this.flashLabel.setText(lightStatus ? "关闭手电筒" : "手电筒");
        this.flashIcon.setActive(lightStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAlbum() {
        if (this.onlyFromCamera || this.completed) {
            return;
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            RemoteView remoteView = this.remoteView;
            if (remoteView != null) {
                remoteView.pauseContinuouslyScan();
            }
            startActivityForResult(Intent.createChooser(intent, "选择图片"), REQUEST_ALBUM_IMAGE);
        } catch (RuntimeException unused) {
            resumeScanning();
            Toast.makeText(this, "无法打开相册", 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != REQUEST_ALBUM_IMAGE) {
            return;
        }
        final Uri data = intent == null ? null : intent.getData();
        if (i2 != -1 || data == null) {
            resumeScanning();
        } else {
            this.imageDecodeExecutor.execute(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m297lambda$onActivityResult$18$comwsjsq_rn_appcustomapiScanCodeActivity(data);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onActivityResult$18$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m297lambda$onActivityResult$18$comwsjsq_rn_appcustomapiScanCodeActivity(Uri uri) throws Throwable {
        Throwable th;
        final Bitmap bitmapDecodeBitmap;
        Bitmap bitmap = null;
        HmsScan[] hmsScans = null;
        bitmap = null;
        boolean z = false;
        try {
            try {
                bitmapDecodeBitmap = decodeBitmap(uri);
                try {
                    try {
                        if (bitmapDecodeBitmap == null) {
                            throw new IOException("Unable to decode selected image");
                        }
                        HmsScanResult hmsScanResultDecode = ScanUtil.decode(this, new HmsScanFrame(bitmapDecodeBitmap), buildMultiScanFrameOptions());
                        if (hmsScanResultDecode != null) {
                            hmsScans = hmsScanResultDecode.getHmsScans();
                        }
                        final List<HmsScan> listUniqueScans = uniqueScans(hmsScans);
                        if (listUniqueScans.size() <= 1) {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m295lambda$onActivityResult$16$comwsjsq_rn_appcustomapiScanCodeActivity(listUniqueScans);
                                }
                            });
                            if (bitmapDecodeBitmap == null || bitmapDecodeBitmap.isRecycled()) {
                                return;
                            }
                            bitmapDecodeBitmap.recycle();
                            return;
                        }
                        try {
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m294lambda$onActivityResult$15$comwsjsq_rn_appcustomapiScanCodeActivity(bitmapDecodeBitmap, listUniqueScans);
                                }
                            });
                        } catch (Exception | OutOfMemoryError unused) {
                            bitmap = bitmapDecodeBitmap;
                            z = true;
                            runOnUiThread(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m296lambda$onActivityResult$17$comwsjsq_rn_appcustomapiScanCodeActivity();
                                }
                            });
                            if (z || bitmap == null || bitmap.isRecycled()) {
                                return;
                            }
                            bitmap.recycle();
                        } catch (Throwable th2) {
                            th = th2;
                            z = true;
                            if (!z && bitmapDecodeBitmap != null && !bitmapDecodeBitmap.isRecycled()) {
                                bitmapDecodeBitmap.recycle();
                            }
                            throw th;
                        }
                    } catch (Exception | OutOfMemoryError unused2) {
                        bitmap = bitmapDecodeBitmap;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception | OutOfMemoryError unused3) {
            }
        } catch (Throwable th4) {
            Bitmap bitmap2 = bitmap;
            th = th4;
            bitmapDecodeBitmap = bitmap2;
        }
    }

    /* JADX INFO: renamed from: lambda$onActivityResult$15$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m294lambda$onActivityResult$15$comwsjsq_rn_appcustomapiScanCodeActivity(Bitmap bitmap, List list) {
        if (this.completed) {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
            return;
        }
        showScanCandidates(list, bitmap);
    }

    /* JADX INFO: renamed from: lambda$onActivityResult$16$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m295lambda$onActivityResult$16$comwsjsq_rn_appcustomapiScanCodeActivity(List list) {
        if (list.size() == 1) {
            finishWithResult((HmsScan) list.get(0));
        } else {
            Toast.makeText(this, "未识别到条码，请选择其他图片", 0).show();
            resumeScanning();
        }
    }

    /* JADX INFO: renamed from: lambda$onActivityResult$17$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m296lambda$onActivityResult$17$comwsjsq_rn_appcustomapiScanCodeActivity() {
        Toast.makeText(this, "图片识别失败，请重试", 0).show();
        resumeScanning();
    }

    private Bitmap decodeBitmap(Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        try {
            if (inputStreamOpenInputStream == null) {
                throw new IOException("Unable to open selected image");
            }
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new IOException("Invalid image");
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = 1;
            while (true) {
                if (options.outWidth / options2.inSampleSize <= 1920 && options.outHeight / options2.inSampleSize <= 1080) {
                    break;
                }
                options2.inSampleSize *= 2;
            }
            InputStream inputStreamOpenInputStream2 = getContentResolver().openInputStream(uri);
            try {
                if (inputStreamOpenInputStream2 == null) {
                    throw new IOException("Unable to open selected image");
                }
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
                return bitmapDecodeStream;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream2 != null) {
                    try {
                        inputStreamOpenInputStream2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeScanning() {
        RemoteView remoteView = this.remoteView;
        if (remoteView == null || this.completed || !this.activityResumed) {
            return;
        }
        this.handlingScanResult = false;
        remoteView.resumeContinuouslyScan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishWithResult(HmsScan hmsScan) {
        if (this.completed || hmsScan == null) {
            return;
        }
        try {
            byte[] originValueByte = hmsScan.getOriginValueByte();
            if (originValueByte == null) {
                String originalValue = hmsScan.getOriginalValue();
                originValueByte = originalValue == null ? new byte[0] : originalValue.getBytes(StandardCharsets.UTF_8);
            }
            Charset charsetDetectCharset = detectCharset(originValueByte);
            String originalValue2 = hmsScan.getOriginalValue();
            if (originalValue2 == null || originalValue2.isEmpty()) {
                originalValue2 = new String(originValueByte, charsetDetectCharset);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(WiseOpenHianalyticsData.UNION_RESULT, originalValue2);
            jSONObject.put("scanType", toWxScanType(hmsScan.getScanType()));
            jSONObject.put("charSet", charsetDetectCharset.name().toLowerCase(Locale.ROOT));
            jSONObject.put("rawData", Base64.encodeToString(originValueByte, 2));
            this.completed = true;
            Intent intent = new Intent();
            intent.putExtra(EXTRA_RESULT_JSON, jSONObject.toString());
            setResult(-1, intent);
            finish();
        } catch (JSONException unused) {
            finishWithError("scanCode:fail parse result");
        }
    }

    private Charset detectCharset(byte[] bArr) {
        if (canDecode(bArr, StandardCharsets.UTF_8)) {
            return StandardCharsets.UTF_8;
        }
        Charset charsetForName = Charset.forName("GBK");
        return canDecode(bArr, charsetForName) ? charsetForName : StandardCharsets.ISO_8859_1;
    }

    private boolean canDecode(byte[] bArr, Charset charset) {
        try {
            charset.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr));
            return true;
        } catch (CharacterCodingException unused) {
            return false;
        }
    }

    private String toWxScanType(int i) {
        if (i == HmsScan.QRCODE_SCAN_TYPE) {
            return IntentIntegrator.QR_CODE;
        }
        if (i == HmsScan.AZTEC_SCAN_TYPE) {
            return IntentIntegrator.AZTEC;
        }
        if (i == HmsScan.CODABAR_SCAN_TYPE) {
            return IntentIntegrator.CODABAR;
        }
        if (i == HmsScan.CODE39_SCAN_TYPE) {
            return IntentIntegrator.CODE_39;
        }
        if (i == HmsScan.CODE93_SCAN_TYPE) {
            return IntentIntegrator.CODE_93;
        }
        if (i == HmsScan.CODE128_SCAN_TYPE) {
            return IntentIntegrator.CODE_128;
        }
        if (i == HmsScan.DATAMATRIX_SCAN_TYPE) {
            return IntentIntegrator.DATA_MATRIX;
        }
        if (i == HmsScan.EAN8_SCAN_TYPE) {
            return IntentIntegrator.EAN_8;
        }
        if (i == HmsScan.EAN13_SCAN_TYPE) {
            return IntentIntegrator.EAN_13;
        }
        if (i == HmsScan.ITF14_SCAN_TYPE) {
            return IntentIntegrator.ITF;
        }
        if (i == HmsScan.PDF417_SCAN_TYPE) {
            return IntentIntegrator.PDF_417;
        }
        if (i == HmsScan.UPCCODE_A_SCAN_TYPE) {
            return IntentIntegrator.UPC_A;
        }
        return i == HmsScan.UPCCODE_E_SCAN_TYPE ? IntentIntegrator.UPC_E : "UNKNOWN";
    }

    private void finishWithError(String str) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        Intent intent = new Intent();
        intent.putExtra(EXTRA_ERROR_MESSAGE, str);
        setResult(0, intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != REQUEST_CAMERA_PERMISSION) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            this.cameraContainer.post(new Runnable() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m299lambda$onRequestPermissionsResult$19$comwsjsq_rn_appcustomapiScanCodeActivity();
                }
            });
        } else {
            finishWithError("scanCode:fail auth deny");
        }
    }

    /* JADX INFO: renamed from: lambda$onRequestPermissionsResult$19$com-wsjsq_rn_app-customapi-ScanCodeActivity, reason: not valid java name */
    /* synthetic */ void m299lambda$onRequestPermissionsResult$19$comwsjsq_rn_appcustomapiScanCodeActivity() {
        m298lambda$onCreate$0$comwsjsq_rn_appcustomapiScanCodeActivity(null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.candidateOverlay != null) {
            removeCandidateOverlay();
            resumeScanning();
        } else {
            finishWithError("scanCode:fail cancel");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.activityStarted = true;
        if (this.remoteViewCreated) {
            this.remoteView.onStart();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.activityResumed = true;
        if (this.remoteViewCreated) {
            this.remoteView.onResume();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        if (this.remoteViewCreated) {
            this.remoteView.onPause();
        }
        this.activityResumed = false;
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        if (this.remoteViewCreated) {
            this.remoteView.onStop();
        }
        this.activityStarted = false;
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.remoteViewCreated) {
            this.remoteView.onDestroy();
        }
        this.imageDecodeExecutor.shutdownNow();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final class ScanOverlayView extends View {
        private final Paint paint;

        ScanOverlayView(Activity activity) {
            super(activity);
            this.paint = new Paint(1);
            setClickable(false);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            this.paint.setStyle(Paint.Style.FILL);
            float fMin = Math.min(0.34f * height, ScanCodeActivity.this.dp(300.0f));
            this.paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, fMin, -1207959552, 0, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, width, fMin, this.paint);
            float fMin2 = height - Math.min(0.36f * height, ScanCodeActivity.this.dp(320.0f));
            this.paint.setShader(new LinearGradient(0.0f, fMin2, 0.0f, height, 0, -922746880, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, fMin2, width, height, this.paint);
            this.paint.setShader(null);
        }
    }

    private final class ScannerIconView extends View {
        static final int ICON_ALBUM = 1;
        static final int ICON_CLOSE = 0;
        static final int ICON_FLASH = 2;
        private boolean active;
        private final Paint iconPaint;
        private final int iconType;

        ScannerIconView(Activity activity, int i) {
            super(activity);
            Paint paint = new Paint(1);
            this.iconPaint = paint;
            this.iconType = i;
            paint.setStrokeWidth(ScanCodeActivity.this.dp(1.8f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }

        void setActive(boolean z) {
            this.active = z;
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float fMin = Math.min(getWidth(), getHeight()) / 24.0f;
            canvas.save();
            float f = 24.0f * fMin;
            canvas.translate((getWidth() - f) / 2.0f, (getHeight() - f) / 2.0f);
            canvas.scale(fMin, fMin);
            this.iconPaint.setColor((this.iconType == 2 && this.active) ? ScanCodeActivity.COLOR_SCAN_ACCENT : -1);
            this.iconPaint.setStyle(Paint.Style.STROKE);
            int i = this.iconType;
            if (i == 0) {
                canvas.drawLine(6.0f, 6.0f, 18.0f, 18.0f, this.iconPaint);
                canvas.drawLine(18.0f, 6.0f, 6.0f, 18.0f, this.iconPaint);
            } else if (i == 1) {
                canvas.drawRoundRect(new RectF(3.5f, 5.0f, 20.5f, 19.0f), 2.0f, 2.0f, this.iconPaint);
                canvas.drawCircle(9.0f, 10.0f, 1.4f, this.iconPaint);
                Path path = new Path();
                path.moveTo(5.0f, 17.0f);
                path.lineTo(9.0f, 13.0f);
                path.lineTo(11.5f, 15.5f);
                path.lineTo(14.5f, 11.5f);
                path.lineTo(19.0f, 17.0f);
                canvas.drawPath(path, this.iconPaint);
            } else {
                this.iconPaint.setStyle(Paint.Style.FILL);
                Path path2 = new Path();
                path2.moveTo(13.5f, 2.5f);
                path2.lineTo(6.5f, 13.2f);
                path2.lineTo(11.1f, 13.2f);
                path2.lineTo(10.3f, 21.5f);
                path2.lineTo(17.5f, 10.4f);
                path2.lineTo(13.1f, 10.4f);
                path2.close();
                canvas.drawPath(path2, this.iconPaint);
            }
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class ScanCandidateOverlayView extends View {
        private final Paint bitmapPaint;
        private boolean closePressed;
        private final Bitmap frameBitmap;
        private final RectF[] frameBounds;
        private final CandidateSelectionListener listener;
        private final PointF[] markers;
        private int pressedCandidate;
        private final ValueAnimator pulseAnimator;
        private float pulsePhase;
        private int safeBottom;
        private int safeLeft;
        private int safeTop;
        private final List<HmsScan> scans;
        private final Paint shapePaint;
        private final Paint textPaint;
        private final RectF[] viewBounds;

        ScanCandidateOverlayView(Activity activity, Bitmap bitmap, List<HmsScan> list, CandidateSelectionListener candidateSelectionListener) {
            super(activity);
            this.bitmapPaint = new Paint(3);
            this.shapePaint = new Paint(1);
            this.textPaint = new Paint(1);
            this.pressedCandidate = -1;
            this.frameBitmap = bitmap;
            this.scans = new ArrayList(list);
            this.listener = candidateSelectionListener;
            this.frameBounds = new RectF[list.size()];
            this.viewBounds = new RectF[list.size()];
            this.markers = new PointF[list.size()];
            for (int i = 0; i < list.size(); i++) {
                this.frameBounds[i] = getFrameBounds(list.get(i));
            }
            this.bitmapPaint.setFilterBitmap(true);
            setBackgroundColor(-16777216);
            setClickable(true);
            setFocusable(true);
            setContentDescription("检测到多个码，请点击对应亮点选择");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.pulseAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(900L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.wsjsq_rn_app.customapi.ScanCodeActivity$ScanCandidateOverlayView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.m303lambda$new$0$comwsjsq_rn_appcustomapiScanCodeActivity$ScanCandidateOverlayView(valueAnimator);
                }
            });
            valueAnimatorOfFloat.start();
        }

        /* JADX INFO: renamed from: lambda$new$0$com-wsjsq_rn_app-customapi-ScanCodeActivity$ScanCandidateOverlayView, reason: not valid java name */
        /* synthetic */ void m303lambda$new$0$comwsjsq_rn_appcustomapiScanCodeActivity$ScanCandidateOverlayView(ValueAnimator valueAnimator) {
            this.pulsePhase = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            invalidate();
        }

        private RectF getFrameBounds(HmsScan hmsScan) {
            Point[] cornerPoints;
            Bitmap bitmap = this.frameBitmap;
            if (bitmap == null || bitmap.isRecycled() || (cornerPoints = hmsScan.getCornerPoints()) == null || cornerPoints.length == 0) {
                return null;
            }
            float fMax = -3.4028235E38f;
            float fMax2 = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            for (Point point : cornerPoints) {
                if (point != null) {
                    fMin = Math.min(fMin, point.x);
                    fMin2 = Math.min(fMin2, point.y);
                    fMax = Math.max(fMax, point.x);
                    fMax2 = Math.max(fMax2, point.y);
                }
            }
            if (fMin == Float.MAX_VALUE || fMax <= fMin || fMax2 <= fMin2) {
                return null;
            }
            RectF rectF = new RectF(fMin, fMin2, fMax, fMax2);
            if (rectF.intersect(new RectF(0.0f, 0.0f, this.frameBitmap.getWidth(), this.frameBitmap.getHeight()))) {
                return rectF;
            }
            return null;
        }

        void setSafeInsets(int i, int i2, int i3) {
            this.safeLeft = i;
            this.safeTop = i2;
            this.safeBottom = i3;
            updateViewBounds();
            invalidate();
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            updateViewBounds();
        }

        private void updateViewBounds() {
            float f;
            float height;
            RectF rectF;
            Bitmap bitmap;
            float width = getWidth();
            float height2 = getHeight();
            float f2 = 0.0f;
            if (width <= 0.0f || height2 <= 0.0f) {
                return;
            }
            Bitmap bitmap2 = this.frameBitmap;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                f = 1.0f;
                height = 0.0f;
            } else {
                float fMin = Math.min(width / this.frameBitmap.getWidth(), height2 / this.frameBitmap.getHeight());
                float width2 = (width - (this.frameBitmap.getWidth() * fMin)) / 2.0f;
                height = (height2 - (this.frameBitmap.getHeight() * fMin)) / 2.0f;
                f = fMin;
                f2 = width2;
            }
            for (int i = 0; i < this.scans.size(); i++) {
                RectF rectF2 = this.frameBounds[i];
                if (rectF2 == null || (bitmap = this.frameBitmap) == null || bitmap.isRecycled()) {
                    float fMin2 = Math.min(Math.max(this.safeTop + ScanCodeActivity.this.dp(150.0f), 0.35f * height2) + (ScanCodeActivity.this.dp(70.0f) * i), (height2 - this.safeBottom) - ScanCodeActivity.this.dp(150.0f));
                    float f3 = width / 2.0f;
                    rectF = new RectF(f3 - ScanCodeActivity.this.dp(30.0f), fMin2 - ScanCodeActivity.this.dp(30.0f), f3 + ScanCodeActivity.this.dp(30.0f), fMin2 + ScanCodeActivity.this.dp(30.0f));
                } else {
                    rectF = new RectF((rectF2.left * f) + f2, (rectF2.top * f) + height, (rectF2.right * f) + f2, (rectF2.bottom * f) + height);
                }
                this.viewBounds[i] = rectF;
                this.markers[i] = new PointF(rectF.centerX(), rectF.centerY());
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            canvas.drawColor(-16777216);
            Bitmap bitmap = this.frameBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                float fMin = Math.min(width / this.frameBitmap.getWidth(), height / this.frameBitmap.getHeight());
                float width2 = this.frameBitmap.getWidth() * fMin;
                float height2 = this.frameBitmap.getHeight() * fMin;
                float f = (width - width2) / 2.0f;
                float f2 = (height - height2) / 2.0f;
                RectF rectF = new RectF(f, f2, width2 + f, height2 + f2);
                canvas.drawBitmap(this.frameBitmap, (Rect) null, rectF, this.bitmapPaint);
                this.shapePaint.setStyle(Paint.Style.FILL);
                this.shapePaint.setColor(436207616);
                canvas.drawRect(rectF, this.shapePaint);
            }
            drawSystemScrims(canvas, width, height);
            drawHeader(canvas, width);
            drawMarkers(canvas);
            drawFooter(canvas, width, height);
        }

        private void drawSystemScrims(Canvas canvas, float f, float f2) {
            this.shapePaint.setStyle(Paint.Style.FILL);
            this.shapePaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.safeTop + ScanCodeActivity.this.dp(128.0f), -587202560, 0, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, f, this.safeTop + ScanCodeActivity.this.dp(128.0f), this.shapePaint);
            this.shapePaint.setShader(new LinearGradient(0.0f, (f2 - this.safeBottom) - ScanCodeActivity.this.dp(160.0f), 0.0f, f2, 0, -436207616, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, (f2 - this.safeBottom) - ScanCodeActivity.this.dp(160.0f), f, f2, this.shapePaint);
            this.shapePaint.setShader(null);
        }

        private void drawHeader(Canvas canvas, float f) {
            float fDp = this.safeLeft + ScanCodeActivity.this.dp(36.0f);
            float fDp2 = this.safeTop + ScanCodeActivity.this.dp(30.0f);
            this.shapePaint.setStyle(Paint.Style.FILL);
            this.shapePaint.setColor(1713383213);
            canvas.drawCircle(fDp, fDp2, ScanCodeActivity.this.dp(22.0f), this.shapePaint);
            this.shapePaint.setStyle(Paint.Style.STROKE);
            this.shapePaint.setStrokeWidth(ScanCodeActivity.this.dp(1.8f));
            this.shapePaint.setStrokeCap(Paint.Cap.ROUND);
            this.shapePaint.setColor(-1);
            canvas.drawLine(fDp - ScanCodeActivity.this.dp(5.0f), fDp2 - ScanCodeActivity.this.dp(5.0f), fDp + ScanCodeActivity.this.dp(5.0f), fDp2 + ScanCodeActivity.this.dp(5.0f), this.shapePaint);
            canvas.drawLine(fDp + ScanCodeActivity.this.dp(5.0f), fDp2 - ScanCodeActivity.this.dp(5.0f), fDp - ScanCodeActivity.this.dp(5.0f), fDp2 + ScanCodeActivity.this.dp(5.0f), this.shapePaint);
            this.textPaint.setColor(-1);
            this.textPaint.setTextAlign(Paint.Align.CENTER);
            this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
            this.textPaint.setTextSize(ScanCodeActivity.this.dp(18.0f));
            float f2 = f / 2.0f;
            canvas.drawText("选择要识别的码", f2, this.safeTop + ScanCodeActivity.this.dp(31.0f), this.textPaint);
            this.textPaint.setTextSize(ScanCodeActivity.this.dp(13.0f));
            this.textPaint.setTypeface(Typeface.DEFAULT);
            this.textPaint.setColor(-419430401);
            canvas.drawText("检测到 " + this.scans.size() + " 个码，点击闪烁亮点", f2, this.safeTop + ScanCodeActivity.this.dp(56.0f), this.textPaint);
        }

        private void drawMarkers(Canvas canvas) {
            for (int i = 0; i < this.scans.size(); i++) {
                RectF rectF = this.viewBounds[i];
                PointF pointF = this.markers[i];
                if (rectF != null && pointF != null) {
                    this.shapePaint.setStyle(Paint.Style.FILL);
                    this.shapePaint.setColor(540463777);
                    canvas.drawRoundRect(rectF, ScanCodeActivity.this.dp(8.0f), ScanCodeActivity.this.dp(8.0f), this.shapePaint);
                    this.shapePaint.setStyle(Paint.Style.STROKE);
                    this.shapePaint.setStrokeWidth(ScanCodeActivity.this.dp(2.0f));
                    this.shapePaint.setColor(-433663327);
                    canvas.drawRoundRect(rectF, ScanCodeActivity.this.dp(8.0f), ScanCodeActivity.this.dp(8.0f), this.shapePaint);
                    float fDp = ScanCodeActivity.this.dp(19.0f) + (ScanCodeActivity.this.dp(13.0f) * this.pulsePhase);
                    this.shapePaint.setStyle(Paint.Style.STROKE);
                    this.shapePaint.setStrokeWidth(ScanCodeActivity.this.dp(2.0f));
                    this.shapePaint.setColor(-869870943);
                    this.shapePaint.setAlpha((int) ((1.0f - this.pulsePhase) * 180.0f));
                    canvas.drawCircle(pointF.x, pointF.y, fDp, this.shapePaint);
                    this.shapePaint.setAlpha(255);
                    this.shapePaint.setStyle(Paint.Style.FILL);
                    this.shapePaint.setColor(-265891167);
                    canvas.drawCircle(pointF.x, pointF.y, ScanCodeActivity.this.dp(17.0f), this.shapePaint);
                    this.shapePaint.setStyle(Paint.Style.STROKE);
                    this.shapePaint.setStrokeWidth(ScanCodeActivity.this.dp(2.0f));
                    this.shapePaint.setColor(-1);
                    canvas.drawCircle(pointF.x, pointF.y, ScanCodeActivity.this.dp(17.0f), this.shapePaint);
                    this.textPaint.setColor(-1);
                    this.textPaint.setTextAlign(Paint.Align.CENTER);
                    this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                    this.textPaint.setTextSize(ScanCodeActivity.this.dp(15.0f));
                    canvas.drawText(String.valueOf(i + 1), pointF.x, pointF.y - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f), this.textPaint);
                }
            }
        }

        private void drawFooter(Canvas canvas, float f, float f2) {
            this.textPaint.setColor(-218103809);
            this.textPaint.setTextAlign(Paint.Align.CENTER);
            this.textPaint.setTypeface(Typeface.DEFAULT);
            this.textPaint.setTextSize(ScanCodeActivity.this.dp(14.0f));
            canvas.drawText("点击对应亮点，选择要返回的内容", f / 2.0f, (f2 - this.safeBottom) - ScanCodeActivity.this.dp(34.0f), this.textPaint);
        }

        private int hitCandidate(float f, float f2) {
            float f3 = Float.MAX_VALUE;
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            while (true) {
                PointF[] pointFArr = this.markers;
                if (i2 >= pointFArr.length) {
                    break;
                }
                PointF pointF = pointFArr[i2];
                if (pointF != null) {
                    float f4 = pointF.x - f;
                    float f5 = pointF.y - f2;
                    float f6 = (f4 * f4) + (f5 * f5);
                    if (f6 <= ScanCodeActivity.this.dp(42.0f) * ScanCodeActivity.this.dp(42.0f) && f6 < f3) {
                        i3 = i2;
                        f3 = f6;
                    }
                }
                i2++;
            }
            if (i3 >= 0) {
                return i3;
            }
            while (true) {
                RectF[] rectFArr = this.viewBounds;
                if (i >= rectFArr.length) {
                    return -1;
                }
                RectF rectF = rectFArr[i];
                if (rectF != null) {
                    RectF rectF2 = new RectF(rectF);
                    rectF2.inset(-ScanCodeActivity.this.dp(14.0f), -ScanCodeActivity.this.dp(14.0f));
                    if (rectF2.contains(f, f2)) {
                        return i;
                    }
                }
                i++;
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            boolean z = false;
            if (actionMasked == 0) {
                if (x <= this.safeLeft + ScanCodeActivity.this.dp(72.0f) && y <= this.safeTop + ScanCodeActivity.this.dp(66.0f)) {
                    z = true;
                }
                this.closePressed = z;
                this.pressedCandidate = hitCandidate(x, y);
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return true;
                }
                this.closePressed = false;
                this.pressedCandidate = -1;
                return true;
            }
            if (this.closePressed && x <= this.safeLeft + ScanCodeActivity.this.dp(84.0f) && y <= this.safeTop + ScanCodeActivity.this.dp(72.0f)) {
                performClick();
                this.listener.onCancel();
            } else {
                int iHitCandidate = hitCandidate(x, y);
                if (iHitCandidate >= 0 && iHitCandidate == this.pressedCandidate) {
                    performClick();
                    this.listener.onSelected(this.scans.get(iHitCandidate));
                }
            }
            this.closePressed = false;
            this.pressedCandidate = -1;
            return true;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return true;
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            this.pulseAnimator.cancel();
            Bitmap bitmap = this.frameBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.frameBitmap.recycle();
            }
            super.onDetachedFromWindow();
        }
    }
}
