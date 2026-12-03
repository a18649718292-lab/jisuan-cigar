package com.finogeeks.lib.applet.modules.mediaviewer;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.ext.a;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.widget.PictureClipPreview;
import com.finogeeks.lib.applet.widget.PictureClipView;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageEditeActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u0012\u0010\u001e\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\u001a\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/modules/mediaviewer/ImageEditeActivity;", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "()V", "imageClip", "Lcom/finogeeks/lib/applet/widget/PictureClipView;", "isClipEdited", "", "ivCancel", "Landroid/view/View;", "ivDone", "ivEdit", "ivImageShow", "Lcom/finogeeks/lib/applet/widget/PictureClipPreview;", "ivReset", "Landroid/widget/ImageView;", "ivRotate", "llImageEdit", "llImageShow", "tvCancel", "tvDone", "cancelEdite", "", "configStatusBar", "getFileName", "", "initData", "initStatusBarStyle", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "saveAndSendBitmap", "clipMbp", "Landroid/graphics/Bitmap;", "cacheDir", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ImageEditeActivity extends BaseActivity {
    public static final String EDITE_MODE_FIXED_CROP = "fixedCrop";
    public static final String EDITE_MODE_UNFIXED_CROP = "unFixedCrop";
    public static final String EXTRA_FILE_ABSOLUTE_PATH = "absolutePath";
    public static final String EXTRA_FILE_PATH = "filePath";
    public static final String EXTRA_IMAGE_HEIGHT = "imageHeight";
    public static final String EXTRA_IMAGE_WITH = "imageWith";
    public static final String EXTRA_IMG_CROP_SCALE = "imgCropScale";
    public static final String EXTRA_IMG_EDITE_MODE = "imgEditeMode";
    public static final String EXTRA_IMG_FILE_CACHE_DIR = "imgFileCacheDir";
    public static final String EXTRA_TEMP_FILE_PATH = "tempFilePath";
    private static final String TAG = "ImageEditeActivity";
    private HashMap _$_findViewCache;
    private PictureClipView imageClip;
    private boolean isClipEdited;
    private View ivCancel;
    private View ivDone;
    private View ivEdit;
    private PictureClipPreview ivImageShow;
    private ImageView ivReset;
    private View ivRotate;
    private View llImageEdit;
    private View llImageShow;
    private View tvCancel;
    private View tvDone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EDITE_FIXED_SIZE_16X9 = "16:9";
    public static final String EDITE_FIXED_SIZE_9X16 = "9:16";
    public static final String EDITE_FIXED_SIZE_4X3 = "4:3";
    public static final String EDITE_FIXED_SIZE_3X4 = "3:4";
    public static final String EDITE_FIXED_SIZE_5X4 = "5:4";
    public static final String EDITE_FIXED_SIZE_4X5 = "4:5";
    public static final String EDITE_FIXED_SIZE_1X1 = "1:1";
    private static final List<String> supportFixedSize = CollectionsKt.listOf((Object[]) new String[]{EDITE_FIXED_SIZE_16X9, EDITE_FIXED_SIZE_9X16, EDITE_FIXED_SIZE_4X3, EDITE_FIXED_SIZE_3X4, EDITE_FIXED_SIZE_5X4, EDITE_FIXED_SIZE_4X5, EDITE_FIXED_SIZE_1X1});

    /* JADX INFO: compiled from: ImageEditeActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/modules/mediaviewer/ImageEditeActivity$Companion;", "", "()V", "EDITE_FIXED_SIZE_16X9", "", "EDITE_FIXED_SIZE_1X1", "EDITE_FIXED_SIZE_3X4", "EDITE_FIXED_SIZE_4X3", "EDITE_FIXED_SIZE_4X5", "EDITE_FIXED_SIZE_5X4", "EDITE_FIXED_SIZE_9X16", "EDITE_MODE_FIXED_CROP", "EDITE_MODE_UNFIXED_CROP", "EXTRA_FILE_ABSOLUTE_PATH", "EXTRA_FILE_PATH", "EXTRA_IMAGE_HEIGHT", "EXTRA_IMAGE_WITH", "EXTRA_IMG_CROP_SCALE", "EXTRA_IMG_EDITE_MODE", "EXTRA_IMG_FILE_CACHE_DIR", "EXTRA_TEMP_FILE_PATH", "TAG", "supportFixedSize", "", "getSupportFixedSize", "()Ljava/util/List;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final List<String> getSupportFixedSize() {
            return ImageEditeActivity.supportFixedSize;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ PictureClipView access$getImageClip$p(ImageEditeActivity imageEditeActivity) {
        PictureClipView pictureClipView = imageEditeActivity.imageClip;
        if (pictureClipView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
        }
        return pictureClipView;
    }

    public static final /* synthetic */ PictureClipPreview access$getIvImageShow$p(ImageEditeActivity imageEditeActivity) {
        PictureClipPreview pictureClipPreview = imageEditeActivity.ivImageShow;
        if (pictureClipPreview == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivImageShow");
        }
        return pictureClipPreview;
    }

    public static final /* synthetic */ ImageView access$getIvReset$p(ImageEditeActivity imageEditeActivity) {
        ImageView imageView = imageEditeActivity.ivReset;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivReset");
        }
        return imageView;
    }

    public static final /* synthetic */ View access$getLlImageEdit$p(ImageEditeActivity imageEditeActivity) {
        View view = imageEditeActivity.llImageEdit;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llImageEdit");
        }
        return view;
    }

    public static final /* synthetic */ View access$getLlImageShow$p(ImageEditeActivity imageEditeActivity) {
        View view = imageEditeActivity.llImageShow;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llImageShow");
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelEdite() {
        setResult(0, new Intent());
        finish();
    }

    private final void configStatusBar() {
        a.a(this);
        getWindow().addFlags(67108864);
        a.c(this);
    }

    private final String getFileName() {
        return "tmp_" + b0.a("editImage" + System.currentTimeMillis()) + ".jpg";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void initData() {
        final Bitmap bitmapDecodeFile;
        String stringExtra = getIntent().getStringExtra(EXTRA_FILE_PATH);
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(EXTRA_FILE_PATH) ?: \"\"");
        final String stringExtra2 = getIntent().getStringExtra(EXTRA_IMG_FILE_CACHE_DIR);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "intent.getStringExtra(EX…IMG_FILE_CACHE_DIR) ?: \"\"");
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String strG = u.g(IntentsKt.getAppId(intent));
        String stringExtra3 = getIntent().getStringExtra(EXTRA_IMG_EDITE_MODE);
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        Intrinsics.checkExpressionValueIsNotNull(stringExtra3, "intent.getStringExtra(EXTRA_IMG_EDITE_MODE) ?: \"\"");
        final boolean zAreEqual = Intrinsics.areEqual(stringExtra3, EDITE_MODE_FIXED_CROP);
        String stringExtra4 = getIntent().getStringExtra(EXTRA_IMG_CROP_SCALE);
        String str = stringExtra4 != null ? stringExtra4 : "";
        Intrinsics.checkExpressionValueIsNotNull(str, "intent.getStringExtra(EXTRA_IMG_CROP_SCALE) ?: \"\"");
        if (stringExtra.length() == 0 || strG.length() == 0 || stringExtra2.length() == 0 || (bitmapDecodeFile = BitmapFactory.decodeFile(stringExtra)) == null) {
            return;
        }
        if (zAreEqual) {
            View view = this.llImageShow;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llImageShow");
            }
            view.setVisibility(8);
            View view2 = this.llImageEdit;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llImageEdit");
            }
            view2.setVisibility(0);
            PictureClipView pictureClipView = this.imageClip;
            if (pictureClipView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageClip");
            }
            pictureClipView.setBitmapResource(bitmapDecodeFile);
            switch (str.hashCode()) {
                case 48936:
                    if (str.equals(EDITE_FIXED_SIZE_1X1)) {
                        PictureClipView pictureClipView2 = this.imageClip;
                        if (pictureClipView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView2.a(1, 1);
                    }
                    break;
                case 50861:
                    if (str.equals(EDITE_FIXED_SIZE_3X4)) {
                        PictureClipView pictureClipView3 = this.imageClip;
                        if (pictureClipView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView3.a(3, 4);
                    }
                    break;
                case 51821:
                    if (str.equals(EDITE_FIXED_SIZE_4X3)) {
                        PictureClipView pictureClipView4 = this.imageClip;
                        if (pictureClipView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView4.a(4, 3);
                    }
                    break;
                case 51823:
                    if (str.equals(EDITE_FIXED_SIZE_4X5)) {
                        PictureClipView pictureClipView5 = this.imageClip;
                        if (pictureClipView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView5.a(4, 5);
                    }
                    break;
                case 52783:
                    if (str.equals(EDITE_FIXED_SIZE_5X4)) {
                        PictureClipView pictureClipView6 = this.imageClip;
                        if (pictureClipView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView6.a(5, 4);
                    }
                    break;
                case 1513508:
                    if (str.equals(EDITE_FIXED_SIZE_16X9)) {
                        PictureClipView pictureClipView7 = this.imageClip;
                        if (pictureClipView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView7.a(16, 9);
                    }
                    break;
                case 1755398:
                    if (str.equals(EDITE_FIXED_SIZE_9X16)) {
                        PictureClipView pictureClipView8 = this.imageClip;
                        if (pictureClipView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
                        }
                        pictureClipView8.a(9, 16);
                    }
                    break;
            }
        } else {
            PictureClipPreview pictureClipPreview = this.ivImageShow;
            if (pictureClipPreview == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivImageShow");
            }
            pictureClipPreview.setBitmapResource(bitmapDecodeFile);
        }
        View view3 = this.ivEdit;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initData.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ImageEditeActivity.access$getLlImageShow$p(ImageEditeActivity.this).setVisibility(8);
                ImageEditeActivity.access$getLlImageEdit$p(ImageEditeActivity.this).setVisibility(0);
                if (ImageEditeActivity.this.isClipEdited) {
                    return;
                }
                ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).setBitmapResource(bitmapDecodeFile);
            }
        });
        View view4 = this.tvCancel;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initData.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ImageEditeActivity.this.cancelEdite();
            }
        });
        View view5 = this.ivCancel;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initData.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ImageEditeActivity.access$getIvImageShow$p(ImageEditeActivity.this).a();
                if (zAreEqual) {
                    ImageEditeActivity.this.cancelEdite();
                    return;
                }
                ImageEditeActivity.access$getLlImageShow$p(ImageEditeActivity.this).setVisibility(0);
                ImageEditeActivity.access$getLlImageEdit$p(ImageEditeActivity.this).setVisibility(8);
                ImageEditeActivity.access$getIvReset$p(ImageEditeActivity.this).setSelected(false);
                ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).a();
            }
        });
        View view6 = this.ivDone;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDone");
        }
        view6.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initData.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) throws Throwable {
                Bitmap bitmapC = ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).c();
                if (zAreEqual) {
                    ImageEditeActivity.this.saveAndSendBitmap(bitmapC, stringExtra2);
                    return;
                }
                ImageEditeActivity.access$getLlImageShow$p(ImageEditeActivity.this).setVisibility(0);
                ImageEditeActivity.access$getLlImageEdit$p(ImageEditeActivity.this).setVisibility(8);
                ImageEditeActivity.access$getIvImageShow$p(ImageEditeActivity.this).setBitmapResource(bitmapC);
                ImageEditeActivity.this.isClipEdited = true;
            }
        });
        View view7 = this.tvDone;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDone");
        }
        view7.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initData.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) throws Throwable {
                if (!ImageEditeActivity.this.isClipEdited) {
                    ImageEditeActivity.this.saveAndSendBitmap(bitmapDecodeFile, stringExtra2);
                } else {
                    ImageEditeActivity.this.saveAndSendBitmap(ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).c(), stringExtra2);
                }
            }
        });
    }

    private final void initView() {
        TextView tv_cancel = (TextView) _$_findCachedViewById(R.id.tv_cancel);
        Intrinsics.checkExpressionValueIsNotNull(tv_cancel, "tv_cancel");
        ViewGroup.LayoutParams layoutParams = tv_cancel.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        final int iIntValue = s.a(marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.getMarginStart()) : null).intValue();
        ViewCompat.setOnApplyWindowInsetsListener((RelativeLayout) _$_findCachedViewById(R.id.rl_control), new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initView.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                int systemWindowInsetLeft = insets.getSystemWindowInsetLeft();
                int systemWindowInsetRight = insets.getSystemWindowInsetRight();
                int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                v.setPadding(systemWindowInsetLeft, v.getPaddingTop(), systemWindowInsetRight, systemWindowInsetBottom);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.leftMargin = iIntValue + systemWindowInsetLeft;
                    TextView tv_cancel2 = (TextView) ImageEditeActivity.this._$_findCachedViewById(R.id.tv_cancel);
                    Intrinsics.checkExpressionValueIsNotNull(tv_cancel2, "tv_cancel");
                    tv_cancel2.setLayoutParams(marginLayoutParams2);
                }
                RelativeLayout relativeLayout = (RelativeLayout) ImageEditeActivity.this._$_findCachedViewById(R.id.ll_image_edit);
                RelativeLayout ll_image_edit = (RelativeLayout) ImageEditeActivity.this._$_findCachedViewById(R.id.ll_image_edit);
                Intrinsics.checkExpressionValueIsNotNull(ll_image_edit, "ll_image_edit");
                relativeLayout.setPadding(systemWindowInsetLeft, ll_image_edit.getPaddingTop(), systemWindowInsetRight, systemWindowInsetBottom);
                return insets;
            }
        });
        View viewFindViewById = findViewById(R.id.ll_image_show);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.ll_image_show)");
        this.llImageShow = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.iv_image_show);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.iv_image_show)");
        this.ivImageShow = (PictureClipPreview) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_cancel);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.tv_cancel)");
        this.tvCancel = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.iv_edit);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.iv_edit)");
        this.ivEdit = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tv_done);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "findViewById(R.id.tv_done)");
        this.tvDone = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.ll_image_edit);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "findViewById(R.id.ll_image_edit)");
        this.llImageEdit = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.image_clip);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "findViewById(R.id.image_clip)");
        this.imageClip = (PictureClipView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.iv_reset);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "findViewById(R.id.iv_reset)");
        this.ivReset = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.iv_rotate);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "findViewById(R.id.iv_rotate)");
        this.ivRotate = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.iv_cancel);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById10, "findViewById(R.id.iv_cancel)");
        this.ivCancel = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.iv_done);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById11, "findViewById(R.id.iv_done)");
        this.ivDone = viewFindViewById11;
        ImageView imageView = this.ivReset;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivReset");
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).a();
                ImageEditeActivity.access$getIvReset$p(ImageEditeActivity.this).setSelected(false);
            }
        });
        View view = this.ivRotate;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRotate");
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ImageEditeActivity.access$getImageClip$p(ImageEditeActivity.this).b();
                ImageEditeActivity.access$getIvReset$p(ImageEditeActivity.this).setSelected(true);
            }
        });
        PictureClipView pictureClipView = this.imageClip;
        if (pictureClipView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageClip");
        }
        pictureClipView.setOnTouchListener(new View.OnTouchListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity.initView.4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                ImageEditeActivity.access$getIvReset$p(ImageEditeActivity.this).setSelected(true);
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveAndSendBitmap(Bitmap clipMbp, String cacheDir) throws Throwable {
        try {
            Intent intent = new Intent();
            String fileName = getFileName();
            File file = new File(cacheDir, fileName);
            com.finogeeks.lib.applet.utils.s.a(file, clipMbp, Bitmap.CompressFormat.JPEG, 100);
            intent.putExtra(EXTRA_TEMP_FILE_PATH, FinFileResourceUtil.SCHEME + fileName);
            intent.putExtra(EXTRA_FILE_ABSOLUTE_PATH, file.getAbsolutePath());
            intent.putExtra(EXTRA_IMAGE_WITH, clipMbp != null ? clipMbp.getWidth() : 0);
            intent.putExtra(EXTRA_IMAGE_HEIGHT, clipMbp != null ? clipMbp.getHeight() : 0);
            setResult(-1, intent);
            finish();
        } catch (Exception e) {
            FLog.e(TAG, "saveBitmap error", e);
            View view = this.tvCancel;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            }
            view.performClick();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    protected BaseActivity.StatusBarStyle initStatusBarStyle() {
        return BaseActivity.StatusBarStyle.DEFAULT;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        a.g(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        configStatusBar();
        super.onCreate(savedInstanceState);
        if (getApplicationInfo().targetSdkVersion >= 35 && Build.VERSION.SDK_INT >= 35) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        setContentView(R.layout.fin_applet_activity_image_edite);
        initView();
        initData();
    }
}
