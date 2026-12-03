package com.finogeeks.lib.applet.modules.mediaviewer;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.externallib.bottomsheet.menu.BottomSheetMenuItem;
import com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.GifImageView;
import com.finogeeks.lib.applet.externallib.subscaleview.SubsamplingScaleTapImageView;
import com.finogeeks.lib.applet.externallib.subscaleview.b;
import com.finogeeks.lib.applet.externallib.subscaleview.c;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.a;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.imageloader.FileCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.media.AbsVideoPlayer;
import com.finogeeks.lib.applet.modules.permission.PermissionConfig;
import com.finogeeks.lib.applet.sdk.api.AppletInteractionHandler;
import com.finogeeks.lib.applet.sdk.model.FinMediaInfo;
import com.finogeeks.lib.applet.sdk.model.FinMediaType;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d0;
import com.finogeeks.lib.applet.utils.e1;
import com.finogeeks.lib.applet.utils.o;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaViewerAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\bH\u0002J\u0018\u0010 \u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\bH\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0003J \u0010'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010(\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", q2.b, "Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerActivity;", "appId", "", "mediaViewerData", "", "Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerData;", MediaViewerActivity.EXTRA_MEDIA_FILE_CACHE_DIR, "(Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerActivity;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "bottomSheet", "Lcom/finogeeks/lib/applet/externallib/bottomsheet/BottomSheet;", "mLatestPrimaryItemPosition", "", "mVideoPlayer", "Lcom/finogeeks/lib/applet/modules/mediaviewer/VideoPlayer;", "videoFileCacheDir", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "object", "", "getCount", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "saveImage", "saveMediaViewerData", "saveVideo", "scaleAndDisplayImage", "imageView", "Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleImageView;", "file", "Ljava/io/File;", "setPrimaryItem", "showBottomSheet", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MediaViewerAdapter extends PagerAdapter {
    private static final String LOG_TAG = "MediaViewerAdapter";
    private static final float PICTURE_ASPECT_RATIO_THRESHOLD = 2.2f;
    public static final float PICTURE_MAX_SCALE = 8.0f;
    private final MediaViewerActivity activity;
    private final String appId;
    private BottomSheet bottomSheet;
    private int mLatestPrimaryItemPosition;
    private VideoPlayer mVideoPlayer;
    private final List<MediaViewerData> mediaViewerData;
    private final String videoFileCacheDir;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$instantiateItem$6, reason: invalid class name */
    /* JADX INFO: compiled from: MediaViewerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/mediaviewer/MediaViewerAdapter$instantiateItem$6", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Ljava/io/File;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass6 implements FileCallback {
        final /* synthetic */ SubsamplingScaleTapImageView $imageView;
        final /* synthetic */ GifImageView $imageViewGif;
        final /* synthetic */ ProgressBar $progressBar;

        AnonymousClass6(ProgressBar progressBar, SubsamplingScaleTapImageView subsamplingScaleTapImageView, GifImageView gifImageView) {
            this.$progressBar = progressBar;
            this.$imageView = subsamplingScaleTapImageView;
            this.$imageViewGif = gifImageView;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            MediaViewerAdapter.this.activity.runOnUiThread(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$instantiateItem$6$onLoadFailure$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.d(MediaViewerAdapter.this.activity)) {
                        return;
                    }
                    SubsamplingScaleTapImageView imageView = this.this$0.$imageView;
                    Intrinsics.checkExpressionValueIsNotNull(imageView, "imageView");
                    imageView.setZoomEnabled(true);
                    ProgressBar progressBar = this.this$0.$progressBar;
                    Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
                    progressBar.setVisibility(8);
                    MediaViewerAdapter.AnonymousClass6 anonymousClass6 = this.this$0;
                    MediaViewerAdapter mediaViewerAdapter = MediaViewerAdapter.this;
                    SubsamplingScaleTapImageView imageView2 = anonymousClass6.$imageView;
                    Intrinsics.checkExpressionValueIsNotNull(imageView2, "imageView");
                    mediaViewerAdapter.scaleAndDisplayImage(imageView2, null);
                }
            });
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadSuccess(final File r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            MediaViewerAdapter.this.activity.runOnUiThread(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$instantiateItem$6$onLoadSuccess$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.d(MediaViewerAdapter.this.activity)) {
                        return;
                    }
                    ProgressBar progressBar = this.this$0.$progressBar;
                    Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
                    progressBar.setVisibility(8);
                    byte[] bytes = FilesKt.readBytes(r);
                    if (s.c(bytes)) {
                        SubsamplingScaleTapImageView imageView = this.this$0.$imageView;
                        Intrinsics.checkExpressionValueIsNotNull(imageView, "imageView");
                        imageView.setVisibility(8);
                        GifImageView imageViewGif = this.this$0.$imageViewGif;
                        Intrinsics.checkExpressionValueIsNotNull(imageViewGif, "imageViewGif");
                        imageViewGif.setVisibility(0);
                        this.this$0.$imageViewGif.setGif(bytes);
                        this.this$0.$imageViewGif.b();
                        return;
                    }
                    GifImageView imageViewGif2 = this.this$0.$imageViewGif;
                    Intrinsics.checkExpressionValueIsNotNull(imageViewGif2, "imageViewGif");
                    imageViewGif2.setVisibility(8);
                    SubsamplingScaleTapImageView imageView2 = this.this$0.$imageView;
                    Intrinsics.checkExpressionValueIsNotNull(imageView2, "imageView");
                    imageView2.setVisibility(0);
                    SubsamplingScaleTapImageView imageView3 = this.this$0.$imageView;
                    Intrinsics.checkExpressionValueIsNotNull(imageView3, "imageView");
                    imageView3.setZoomEnabled(true);
                    MediaViewerAdapter.AnonymousClass6 anonymousClass6 = this.this$0;
                    MediaViewerAdapter mediaViewerAdapter = MediaViewerAdapter.this;
                    SubsamplingScaleTapImageView imageView4 = anonymousClass6.$imageView;
                    Intrinsics.checkExpressionValueIsNotNull(imageView4, "imageView");
                    mediaViewerAdapter.scaleAndDisplayImage(imageView4, r);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$saveImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaViewerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"doSaveImage", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03211 extends Lambda implements Function0<Unit> {
        final /* synthetic */ MediaViewerData $mediaViewerData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03211(MediaViewerData mediaViewerData) {
            super(0);
            this.$mediaViewerData = mediaViewerData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader imageLoader = ImageLoader.INSTANCE.get(MediaViewerAdapter.this.activity);
            String url = this.$mediaViewerData.getUrl();
            FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
            imageLoader.loadWithReferer(url, finContext != null ? finContext.getFinAppInfo() : null, new FileCallback() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveImage.1.1
                @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
                public void onLoadFailure() {
                    ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                }

                @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
                public void onLoadSuccess(File r) {
                    Intrinsics.checkParameterIsNotNull(r, "r");
                    Uri uriA = d0.a(r, MediaViewerAdapter.this.activity, (12 & 2) != 0 ? null : e1.IMAGE, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0 ? null : c1.a());
                    if (uriA == null) {
                        ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        return;
                    }
                    MediaViewerActivity mediaViewerActivity = MediaViewerAdapter.this.activity;
                    String string = MediaViewerAdapter.this.activity.getString(R.string.fin_applet_saved_into_directory, new Object[]{MediaViewerAdapter.this.activity.getString(R.string.fin_applet_image), s.e(MediaViewerAdapter.this.activity, uriA)});
                    Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(\n    …                        )");
                    ContextKt.toastOnUiThread(mediaViewerActivity, string);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$saveVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaViewerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"doSaveVideo", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03231 extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03231(View view) {
            super(0);
            this.$view = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((VideoPlayer) this.$view.findViewById(R.id.video_Player)).getVideoFile(new AbsVideoPlayer.b() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveVideo.1.1
                @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer.b
                public void onFailure() {
                    ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                }

                @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer.b
                public void onSuccess(File file) throws Throwable {
                    Uri uriFromFile;
                    Intrinsics.checkParameterIsNotNull(file, "file");
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = s.a(MediaViewerAdapter.this.activity, file);
                        Intrinsics.checkExpressionValueIsNotNull(uriFromFile, "FileUtil.toContentUri(\n …                        )");
                    } else {
                        uriFromFile = Uri.fromFile(file);
                        Intrinsics.checkExpressionValueIsNotNull(uriFromFile, "Uri.fromFile(file)");
                    }
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    if (strExtractMetadata == null || StringsKt.isBlank(strExtractMetadata) || !StringsKt.startsWith$default(strExtractMetadata, "video/", false, 2, (Object) null)) {
                        strExtractMetadata = s.d(MediaViewerAdapter.this.activity, uriFromFile);
                    }
                    if (strExtractMetadata == null || StringsKt.isBlank(strExtractMetadata) || !StringsKt.startsWith$default(strExtractMetadata, "video/", false, 2, (Object) null)) {
                        strExtractMetadata = "video/mp4";
                    }
                    File externalFilesDir = MediaViewerAdapter.this.activity.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
                    if (externalFilesDir == null || !externalFilesDir.exists()) {
                        ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        return;
                    }
                    String strA = s.a(MediaViewerAdapter.this.activity, file, externalFilesDir, String.valueOf(System.currentTimeMillis()) + s.d(file.getAbsolutePath()), strExtractMetadata);
                    if (strA == null) {
                        ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        return;
                    }
                    File file2 = new File(strA);
                    MediaViewerActivity mediaViewerActivity = MediaViewerAdapter.this.activity;
                    String string = MediaViewerAdapter.this.activity.getString(R.string.fin_applet_saved_into_directory, new Object[]{MediaViewerAdapter.this.activity.getString(R.string.fin_applet_video), file2.getParent()});
                    Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(\n    …                        )");
                    ContextKt.toastOnUiThread(mediaViewerActivity, string);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$scaleAndDisplayImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaViewerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"loadOnSuccess", "", "imageSource", "Lcom/finogeeks/lib/applet/externallib/subscaleview/ImageSource;", "imageViewState", "Lcom/finogeeks/lib/applet/externallib/subscaleview/ImageViewState;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03251 extends Lambda implements Function2<com.finogeeks.lib.applet.externallib.subscaleview.a, b, Unit> {
        final /* synthetic */ File $file;
        final /* synthetic */ c $imageView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03251(File file, c cVar) {
            super(2);
            this.$file = file;
            this.$imageView = cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.externallib.subscaleview.a aVar, b bVar) {
            invoke2(aVar, bVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(com.finogeeks.lib.applet.externallib.subscaleview.a imageSource, b bVar) {
            String absolutePath;
            Intrinsics.checkParameterIsNotNull(imageSource, "imageSource");
            File file = this.$file;
            if (file != null && (absolutePath = file.getAbsolutePath()) != null && s.h(absolutePath)) {
                FLog.d$default(MediaViewerAdapter.LOG_TAG, "isBMP", null, 4, null);
                imageSource.i();
            }
            this.$imageView.a(imageSource, bVar);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter$scaleAndDisplayImage$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaViewerAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"optsToImageViewSourceAndState", "Lkotlin/Pair;", "Lcom/finogeeks/lib/applet/externallib/subscaleview/ImageSource;", "Lcom/finogeeks/lib/applet/externallib/subscaleview/ImageViewState;", "file", "Ljava/io/File;", "opts", "Landroid/graphics/BitmapFactory$Options;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03273 extends Lambda implements Function2<File, BitmapFactory.Options, Pair<? extends com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b>> {
        final /* synthetic */ c $imageView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03273(c cVar) {
            super(2);
            this.$imageView = cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Pair<com.finogeeks.lib.applet.externallib.subscaleview.a, b> invoke(File file, BitmapFactory.Options opts) {
            float f;
            float fCoerceAtLeast;
            float fCoerceAtLeast2;
            float fCoerceAtMost;
            b bVar;
            Intrinsics.checkParameterIsNotNull(file, "file");
            Intrinsics.checkParameterIsNotNull(opts, "opts");
            float f2 = opts.outWidth;
            float f3 = opts.outHeight;
            com.finogeeks.lib.applet.externallib.subscaleview.a aVarA = com.finogeeks.lib.applet.externallib.subscaleview.a.a(s.a(MediaViewerAdapter.this.activity, file)).a((int) f2, (int) f3);
            Intrinsics.checkExpressionValueIsNotNull(aVarA, "ImageSource.uri(FileUtil…Int(), bmpHeight.toInt())");
            int i = 0;
            float f4 = 0;
            if (f2 > f4 || f3 > f4) {
                float fB = k.b(MediaViewerAdapter.this.activity);
                float fA = k.a(MediaViewerAdapter.this.activity);
                float f5 = fA / fB;
                float f6 = f3 / f2;
                if (f6 > MediaViewerAdapter.PICTURE_ASPECT_RATIO_THRESHOLD) {
                    f = fB / f2;
                    float f7 = 1;
                    fCoerceAtLeast2 = f > f7 ? 8.0f * f : RangesKt.coerceAtLeast(8.0f, f7 / f);
                    fCoerceAtMost = RangesKt.coerceAtMost(f, fA / f3);
                } else {
                    if (f6 > f5) {
                        f = fA / f3;
                        float f8 = 1;
                        if (f > f8) {
                            fCoerceAtLeast2 = 8.0f * f;
                        } else {
                            fCoerceAtLeast = RangesKt.coerceAtLeast(8.0f, f8 / f);
                        }
                        fCoerceAtMost = f;
                    } else {
                        f = fB / f2;
                        float f9 = 1;
                        fCoerceAtLeast = f > f9 ? RangesKt.coerceAtLeast(8.0f * f, fA / f3) : RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(8.0f, f9 / f), fA / f3);
                    }
                    fCoerceAtLeast2 = fCoerceAtLeast;
                    fCoerceAtMost = f;
                }
                Log.d(MediaViewerAdapter.LOG_TAG, "bitmap : " + f2 + ", " + f3 + ", scale : " + f);
                this.$imageView.setZoomEnabled(true);
                this.$imageView.setMaxScale(fCoerceAtLeast2);
                this.$imageView.setMinScale(fCoerceAtMost);
                this.$imageView.setDoubleTapZoomScale(fCoerceAtLeast2);
                int iA = new com.finogeeks.lib.applet.externallib.subscaleview.d.a(file.getAbsolutePath()).a("Orientation", 1);
                if (iA == 3) {
                    i = 180;
                } else if (iA == 6) {
                    i = 90;
                } else if (iA == 8) {
                    i = 270;
                }
                bVar = new b(f, new PointF(f4, f4), i);
            } else {
                bVar = null;
            }
            return TuplesKt.to(aVarA, bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaViewerAdapter(MediaViewerActivity activity, String appId, List<? extends MediaViewerData> mediaViewerData, String mediaFileCacheDir) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(mediaViewerData, "mediaViewerData");
        Intrinsics.checkParameterIsNotNull(mediaFileCacheDir, "mediaFileCacheDir");
        this.activity = activity;
        this.appId = appId;
        this.mediaViewerData = mediaViewerData;
        this.videoFileCacheDir = mediaFileCacheDir + "video" + File.separator;
        this.mLatestPrimaryItemPosition = -1;
    }

    private final void saveImage(MediaViewerData mediaViewerData) {
        final C03211 c03211 = new C03211(mediaViewerData);
        final String[] strArr = {PermissionConfig.WRITE_EXTERNAL_STORAGE};
        final AppletScopeManager appletScopeManager = new AppletScopeManager(this.activity, this.appId);
        appletScopeManager.preRequestAuth((String[]) Arrays.copyOf(strArr, 1), new Function1<Boolean, Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveImage.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    a.a((Activity) MediaViewerAdapter.this.activity, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveImage.2.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C03222 c03222 = C03222.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            String[] strArr2 = strArr;
                            appletScopeManager2.authResultCallback(true, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            try {
                                c03211.invoke2();
                            } catch (Exception e) {
                                e.printStackTrace();
                                Log.e(MediaViewerAdapter.LOG_TAG, "doSaveImage catch Exception", e);
                                ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                            }
                        }
                    }, (Function1<? super String[], Unit>) new Function1<String[], Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveImage.2.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr2) {
                            invoke2(strArr2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String[] it) {
                            Intrinsics.checkParameterIsNotNull(it, "it");
                            C03222 c03222 = C03222.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            Object[] array = ArraysKt.subtract(strArr, ArraysKt.toSet(it)).toArray(new String[0]);
                            if (array == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            String[] strArr2 = (String[]) array;
                            appletScopeManager2.authResultCallback(true, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            appletScopeManager.authResultCallback(false, (String[]) Arrays.copyOf(it, it.length));
                            ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        }
                    }, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveImage.2.3
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C03222 c03222 = C03222.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            String[] strArr2 = strArr;
                            appletScopeManager2.authResultCallback(false, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        }
                    });
                    return;
                }
                AppletScopeManager appletScopeManager2 = appletScopeManager;
                String[] strArr2 = strArr;
                appletScopeManager2.authResultCallback(false, (String[]) Arrays.copyOf(strArr2, strArr2.length));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveMediaViewerData(View view, MediaViewerData mediaViewerData) {
        if (mediaViewerData.getType() == 2) {
            saveVideo(view);
        } else {
            saveImage(mediaViewerData);
        }
    }

    private final void saveVideo(View view) {
        final C03231 c03231 = new C03231(view);
        final String[] strArr = {PermissionConfig.WRITE_EXTERNAL_STORAGE};
        final AppletScopeManager appletScopeManager = new AppletScopeManager(this.activity, this.appId);
        appletScopeManager.preRequestAuth((String[]) Arrays.copyOf(strArr, 1), new Function1<Boolean, Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveVideo.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    a.a((Activity) MediaViewerAdapter.this.activity, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveVideo.2.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C03242 c03242 = C03242.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            String[] strArr2 = strArr;
                            appletScopeManager2.authResultCallback(true, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            c03231.invoke2();
                        }
                    }, (Function1<? super String[], Unit>) new Function1<String[], Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveVideo.2.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr2) {
                            invoke2(strArr2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String[] it) {
                            Intrinsics.checkParameterIsNotNull(it, "it");
                            C03242 c03242 = C03242.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            Object[] array = ArraysKt.subtract(strArr, ArraysKt.toSet(it)).toArray(new String[0]);
                            if (array == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            String[] strArr2 = (String[]) array;
                            appletScopeManager2.authResultCallback(true, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            appletScopeManager.authResultCallback(false, (String[]) Arrays.copyOf(it, it.length));
                            ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        }
                    }, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.saveVideo.2.3
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C03242 c03242 = C03242.this;
                            AppletScopeManager appletScopeManager2 = appletScopeManager;
                            String[] strArr2 = strArr;
                            appletScopeManager2.authResultCallback(false, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                            ContextKt.toastOnUiThread(MediaViewerAdapter.this.activity, R.string.fin_applet_save_failed);
                        }
                    });
                    return;
                }
                AppletScopeManager appletScopeManager2 = appletScopeManager;
                String[] strArr2 = strArr;
                appletScopeManager2.authResultCallback(false, (String[]) Arrays.copyOf(strArr2, strArr2.length));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleAndDisplayImage(final c cVar, final File file) {
        final C03251 c03251 = new C03251(file, cVar);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.scaleAndDisplayImage.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                cVar.setImage(com.finogeeks.lib.applet.externallib.subscaleview.a.a(R.drawable.fin_applet_image_loading_fail));
            }
        };
        final C03273 c03273 = new C03273(cVar);
        if (file == null) {
            function0.invoke2();
        } else {
            new AsyncTask<Object, Object, Pair<? extends com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b>>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.scaleAndDisplayImage.4
                @Override // android.os.AsyncTask
                public /* bridge */ /* synthetic */ void onPostExecute(Pair<? extends com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b> pair) {
                    onPostExecute2((Pair<com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b>) pair);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Pair<? extends com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b> doInBackground(Object... params) {
                    Intrinsics.checkParameterIsNotNull(params, "params");
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    try {
                        BitmapFactory.decodeStream(new FileInputStream(file), null, options);
                    } catch (OutOfMemoryError e) {
                        e.printStackTrace();
                        System.gc();
                    }
                    return c03273.invoke(file, options);
                }

                /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
                protected void onPostExecute2(Pair<com.finogeeks.lib.applet.externallib.subscaleview.a, ? extends b> pair) {
                    Intrinsics.checkParameterIsNotNull(pair, "pair");
                    c03251.invoke2(pair.getFirst(), pair.getSecond());
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBottomSheet(final View view, final MediaViewerData mediaViewerData) {
        if (!a.d(this.activity) && mediaViewerData.isShowMenu()) {
            AppletInteractionHandler appletInteractionHandler = FinAppProcessClient.INSTANCE.getAppletInteractionHandler();
            if (appletInteractionHandler != null && o.a.a(appletInteractionHandler, "mediaLongPressed")) {
                FinMediaType finMediaType = mediaViewerData.getType() == 2 ? FinMediaType.VIDEO : FinMediaType.IMAGE;
                String mediaUrl = mediaViewerData.getUrl();
                Intrinsics.checkExpressionValueIsNotNull(mediaUrl, "mediaUrl");
                if (appletInteractionHandler.mediaLongPressed(this.activity, this.appId, new FinMediaInfo(finMediaType, mediaUrl))) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            boolean z = mediaViewerData.getType() == 2;
            MediaViewerActivity mediaViewerActivity = this.activity;
            arrayList.add(new BottomSheetMenuItem(mediaViewerActivity, 0, mediaViewerActivity.getString(z ? R.string.fin_applet_save_video : R.string.fin_applet_save_image), (Drawable) null));
            MediaViewerActivity mediaViewerActivity2 = this.activity;
            arrayList.add(new BottomSheetMenuItem(mediaViewerActivity2, 1, mediaViewerActivity2.getString(R.string.fin_applet_cancel), (Drawable) null));
            BottomSheet bottomSheetCreate = new BottomSheet.Builder(this.activity, ThemeModeUtil.getBottomSheetStyle(FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig(), this.activity)).setMenuItems(arrayList).setListener(new BottomSheetListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.showBottomSheet.1
                @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
                public void onSheetDismissed(BottomSheet bottomSheet, Object o, int i) {
                    Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
                }

                @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
                public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object o) {
                    Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
                    Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
                    if (menuItem.getItemId() != 0) {
                        return;
                    }
                    MediaViewerAdapter.this.saveMediaViewerData(view, mediaViewerData);
                }

                @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
                public void onSheetShown(BottomSheet bottomSheet, Object o) {
                    Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
                }
            }).create();
            bottomSheetCreate.show();
            this.bottomSheet = bottomSheetCreate;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        VideoPlayer videoPlayer = (VideoPlayer) LayoutInflater.from(container.getContext()).inflate(R.layout.fin_applet_item_midia_viewer, container, false).findViewById(R.id.video_Player);
        if (videoPlayer != null) {
            videoPlayer.release();
        }
        BottomSheet bottomSheet = this.bottomSheet;
        if (bottomSheet != null) {
            bottomSheet.dismiss();
        }
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mediaViewerData.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        final View view = LayoutInflater.from(container.getContext()).inflate(R.layout.fin_applet_item_midia_viewer, container, false);
        SubsamplingScaleTapImageView imageView = (SubsamplingScaleTapImageView) view.findViewById(R.id.image);
        GifImageView imageViewGif = (GifImageView) view.findViewById(R.id.imageGif);
        VideoPlayer videoPlayer = (VideoPlayer) view.findViewById(R.id.video_Player);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress);
        final MediaViewerData mediaViewerData = this.mediaViewerData.get(position);
        if (mediaViewerData.getType() == 2) {
            Intrinsics.checkExpressionValueIsNotNull(imageView, "imageView");
            imageView.setZoomEnabled(false);
            imageView.setVisibility(8);
            Intrinsics.checkExpressionValueIsNotNull(imageViewGif, "imageViewGif");
            imageViewGif.setVisibility(8);
            Intrinsics.checkExpressionValueIsNotNull(videoPlayer, "videoPlayer");
            videoPlayer.setVisibility(0);
            videoPlayer.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.instantiateItem.1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MediaViewerAdapter mediaViewerAdapter = MediaViewerAdapter.this;
                    View view3 = view;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "view");
                    mediaViewerAdapter.showBottomSheet(view3, mediaViewerData);
                    return true;
                }
            });
        } else {
            Intrinsics.checkExpressionValueIsNotNull(imageView, "imageView");
            imageView.setZoomEnabled(false);
            imageView.setVisibility(0);
            Intrinsics.checkExpressionValueIsNotNull(videoPlayer, "videoPlayer");
            videoPlayer.setVisibility(8);
            imageViewGif.setOnTapListener(new GifImageView.c() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.instantiateItem.2
                @Override // com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.GifImageView.c
                public void onTap() {
                    MediaViewerAdapter.this.activity.onBackPressed();
                }
            });
            imageView.setOnTapListener(new SubsamplingScaleTapImageView.b() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.instantiateItem.3
                @Override // com.finogeeks.lib.applet.externallib.subscaleview.SubsamplingScaleTapImageView.b
                public void onTap() {
                    MediaViewerAdapter.this.activity.onBackPressed();
                }
            });
            imageViewGif.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.instantiateItem.4
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MediaViewerAdapter mediaViewerAdapter = MediaViewerAdapter.this;
                    View view3 = view;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "view");
                    mediaViewerAdapter.showBottomSheet(view3, mediaViewerData);
                    return true;
                }
            });
            imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.instantiateItem.5
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MediaViewerAdapter mediaViewerAdapter = MediaViewerAdapter.this;
                    View view3 = view;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "view");
                    mediaViewerAdapter.showBottomSheet(view3, mediaViewerData);
                    return true;
                }
            });
            imageView.setMaxScale(8.0f);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setVisibility(0);
            ImageLoader imageLoader = ImageLoader.INSTANCE.get(this.activity);
            String url = mediaViewerData.getUrl();
            FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
            imageLoader.loadWithReferer(url, finContext != null ? finContext.getFinAppInfo() : null, new AnonymousClass6(progressBar, imageView, imageViewGif));
        }
        container.addView(view, 0);
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        super.setPrimaryItem(container, position, object);
        if (this.mLatestPrimaryItemPosition != position) {
            this.mLatestPrimaryItemPosition = position;
            VideoPlayer videoPlayer = this.mVideoPlayer;
            if (videoPlayer != null) {
                videoPlayer.stop();
            }
            MediaViewerData mediaViewerData = this.mediaViewerData.get(position);
            String url = mediaViewerData.getUrl();
            if (url == null || url.length() == 0 || mediaViewerData.getType() != 2) {
                return;
            }
            VideoPlayer videoPlayer2 = (VideoPlayer) ((View) object).findViewById(R.id.video_Player);
            ViewCompat.setOnApplyWindowInsetsListener(videoPlayer2, new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerAdapter.setPrimaryItem.1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
                    Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                    view.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(), insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
                    return insets;
                }
            });
            ViewCompat.requestApplyInsets(videoPlayer2);
            videoPlayer2.setVideoFileCacheDir(this.videoFileCacheDir);
            videoPlayer2.setVideoSource(new com.finogeeks.lib.applet.modules.media.c("finapplet", mediaViewerData), mediaViewerData.isAutoPlay(), true, true);
            this.mVideoPlayer = videoPlayer2;
        }
    }
}
