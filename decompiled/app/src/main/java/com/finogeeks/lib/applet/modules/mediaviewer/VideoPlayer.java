package com.finogeeks.lib.applet.modules.mediaviewer;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.media.AbsVideoPlayer;
import com.finogeeks.lib.applet.modules.media.c;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.j;
import com.finogeeks.lib.applet.utils.x;
import com.umeng.analytics.pro.f;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010#\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u001cH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/modules/mediaviewer/VideoPlayer;", "Lcom/finogeeks/lib/applet/modules/media/AbsVideoPlayer;", "Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerData;", f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "client", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "isDownloadingVideoFile", "", "videoFileCacheDir", "", "getVideoFileCacheDir", "()Ljava/lang/String;", "setVideoFileCacheDir", "(Ljava/lang/String;)V", "downloadVideo", "", "callback", "Lcom/finogeeks/lib/applet/modules/media/AbsVideoPlayer$VideoPlayerCallback;", "getRemoteFileName", "remoteUrl", "getVideoFile", "getVideoFilePath", "viewerData", "loadThumbnail", "loadVideo", "onClose", "release", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class VideoPlayer extends AbsVideoPlayer<MediaViewerData> {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoPlayer.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    private static final String LOG_TAG = "VideoPlayer";
    private HashMap _$_findViewCache;
    private e call;

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private final Lazy client;
    private boolean isDownloadingVideoFile;
    private String videoFileCacheDir;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$downloadVideo$1, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/modules/mediaviewer/VideoPlayer$downloadVideo$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass1 implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ AbsVideoPlayer.b $callback;
        final /* synthetic */ MediaViewerData $mediaViewerData;

        AnonymousClass1(AbsVideoPlayer.b bVar, MediaViewerData mediaViewerData) {
            this.$callback = bVar;
            this.$mediaViewerData = mediaViewerData;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            FLog.d$default(VideoPlayer.LOG_TAG, "onFailure : " + e.getLocalizedMessage(), null, 4, null);
            VideoPlayer.this.isDownloadingVideoFile = false;
            this.$callback.onFailure();
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00bb A[Catch: all -> 0x00d7, TryCatch #1 {all -> 0x00d7, blocks: (B:27:0x007c, B:28:0x0083, B:30:0x008b, B:31:0x0091, B:44:0x00b0, B:46:0x00bb, B:47:0x00be), top: B:57:0x0048 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r10v0, types: [com.finogeeks.lib.applet.f.c.c0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v11, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v5 */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e call, c0 response) throws Throwable {
            Throwable th;
            ?? r2;
            IOException e;
            FileOutputStream fileOutputStream;
            File videoFile;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            Object obj = null;
            FLog.d$default(VideoPlayer.LOG_TAG, "statusCode : " + iD, null, 4, null);
            if (iD == 200) {
                String videoFileCacheDir = VideoPlayer.this.getVideoFileCacheDir();
                if (videoFileCacheDir == null) {
                    Intrinsics.throwNpe();
                }
                File file = new File(videoFileCacheDir);
                if (!file.exists()) {
                    try {
                        file.mkdirs();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                try {
                    try {
                        d0 d0VarA = response.a();
                        if (d0VarA == null) {
                            Intrinsics.throwNpe();
                        }
                        response = d0VarA.a();
                        try {
                            VideoPlayer videoPlayer = VideoPlayer.this;
                            String videoFilePath = videoPlayer.getVideoFilePath(this.$mediaViewerData);
                            if (videoFilePath == null) {
                                videoFilePath = "";
                            }
                            videoPlayer.setVideoFile(new File(videoFilePath));
                            File videoFile2 = VideoPlayer.this.getVideoFile();
                            if (videoFile2 == null) {
                                Intrinsics.throwNpe();
                            }
                            fileOutputStream = new FileOutputStream(videoFile2);
                            try {
                                byte[] bArr = new byte[4096];
                                Ref.IntRef intRef = new Ref.IntRef();
                                while (true) {
                                    int i = response.read(bArr);
                                    intRef.element = i;
                                    if (i < 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, intRef.element);
                                    }
                                }
                                fileOutputStream.flush();
                                x.a(new Closeable[]{response, fileOutputStream});
                            } catch (IOException e3) {
                                e = e3;
                                e.printStackTrace();
                                videoFile = VideoPlayer.this.getVideoFile();
                                if (videoFile != null) {
                                    videoFile.delete();
                                }
                                VideoPlayer.this.setVideoFile(null);
                                x.a(new Closeable[]{response, fileOutputStream});
                            }
                        } catch (IOException e4) {
                            r2 = response;
                            e = e4;
                            e = e;
                            response = r2;
                            fileOutputStream = null;
                            e.printStackTrace();
                            videoFile = VideoPlayer.this.getVideoFile();
                            if (videoFile != null) {
                                videoFile.delete();
                            }
                            VideoPlayer.this.setVideoFile(null);
                            x.a(new Closeable[]{response, fileOutputStream});
                            VideoPlayer.this.post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$downloadVideo$1$onResponse$2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (VideoPlayer.this.getVideoFile() == null) {
                                        this.this$0.$callback.onFailure();
                                        return;
                                    }
                                    VideoPlayer.AnonymousClass1 anonymousClass1 = this.this$0;
                                    AbsVideoPlayer.b bVar = anonymousClass1.$callback;
                                    File videoFile3 = VideoPlayer.this.getVideoFile();
                                    if (videoFile3 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    bVar.onSuccess(videoFile3);
                                }
                            });
                            VideoPlayer.this.isDownloadingVideoFile = false;
                        } catch (Throwable th2) {
                            th = th2;
                            x.a(new Closeable[]{response, obj});
                            throw th;
                        }
                    } catch (Throwable th3) {
                        obj = VideoPlayer.LOG_TAG;
                        th = th3;
                    }
                } catch (IOException e5) {
                    e = e5;
                    r2 = 0;
                } catch (Throwable th4) {
                    th = th4;
                    response = 0;
                }
                VideoPlayer.this.post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$downloadVideo$1$onResponse$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (VideoPlayer.this.getVideoFile() == null) {
                            this.this$0.$callback.onFailure();
                            return;
                        }
                        VideoPlayer.AnonymousClass1 anonymousClass1 = this.this$0;
                        AbsVideoPlayer.b bVar = anonymousClass1.$callback;
                        File videoFile3 = VideoPlayer.this.getVideoFile();
                        if (videoFile3 == null) {
                            Intrinsics.throwNpe();
                        }
                        bVar.onSuccess(videoFile3);
                    }
                });
            } else {
                VideoPlayer.this.post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$downloadVideo$1$onResponse$3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.$callback.onFailure();
                    }
                });
            }
            VideoPlayer.this.isDownloadingVideoFile = false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$loadThumbnail$2, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/mediaviewer/VideoPlayer$loadThumbnail$2", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass2 implements BitmapCallback {
        AnonymousClass2() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            Context context = VideoPlayer.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            d.a(context, new Function1<Context, Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$loadThumbnail$2$onLoadFailure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context2) {
                    invoke2(context2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    VideoPlayer.this.getIvThumbnail().setVisibility(8);
                }
            });
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadSuccess(final Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            Context context = VideoPlayer.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            d.a(context, new Function1<Context, Unit>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$loadThumbnail$2$onLoadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context2) {
                    invoke2(context2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    VideoPlayer.this.getIvThumbnail().setImageBitmap(r);
                }
            });
        }
    }

    public VideoPlayer(Context context) {
        this(context, null, 0, 6, null);
    }

    public VideoPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ VideoPlayer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final com.finogeeks.lib.applet.f.c.x getClient() {
        Lazy lazy = this.client;
        KProperty kProperty = $$delegatedProperties[0];
        return (com.finogeeks.lib.applet.f.c.x) lazy.getValue();
    }

    private final String getRemoteFileName(String remoteUrl) {
        String strA = b0.a(remoteUrl);
        Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(remoteUrl)");
        return strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getVideoFilePath(MediaViewerData viewerData) {
        if (viewerData == null) {
            return null;
        }
        String remoteUrl = viewerData.getUrl();
        if (TextUtils.isEmpty(remoteUrl)) {
            return null;
        }
        if (!URLUtil.isHttpUrl(remoteUrl) && !URLUtil.isHttpsUrl(remoteUrl)) {
            return remoteUrl;
        }
        Intrinsics.checkExpressionValueIsNotNull(remoteUrl, "remoteUrl");
        return Intrinsics.stringPlus(this.videoFileCacheDir, getRemoteFileName(remoteUrl));
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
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

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void downloadVideo(AbsVideoPlayer.b callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        c<MediaViewerData> source = getSource();
        if (source == null) {
            Intrinsics.throwNpe();
        }
        MediaViewerData mediaViewerDataA = source.a();
        String remoteUrl = mediaViewerDataA.getUrl();
        String str = this.videoFileCacheDir;
        if (str == null || StringsKt.isBlank(str)) {
            FLog.d$default(LOG_TAG, "videoFileCacheDir : " + this.videoFileCacheDir, null, 4, null);
            callback.onFailure();
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(remoteUrl, "remoteUrl");
        if (StringsKt.isBlank(remoteUrl)) {
            FLog.d$default(LOG_TAG, "remoteUrl is blank", null, 4, null);
            callback.onFailure();
            return;
        }
        this.isDownloadingVideoFile = true;
        e eVar = this.call;
        if (eVar != null) {
            eVar.cancel();
        }
        a0.a aVarB = new a0.a().b(remoteUrl);
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        FinAppInfo finAppInfo = finContext != null ? finContext.getFinAppInfo() : null;
        if (finAppInfo != null) {
            String strA = RefererUtil.a(finAppInfo);
            if (strA.length() > 0) {
                aVarB.a("Referer", strA);
            }
        }
        e eVarA = getClient().a(aVarB.a());
        this.call = eVarA;
        if (eVarA == null) {
            Intrinsics.throwNpe();
        }
        eVarA.a(new AnonymousClass1(callback, mediaViewerDataA));
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void getVideoFile(AbsVideoPlayer.b callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        c<MediaViewerData> source = getSource();
        MediaViewerData mediaViewerDataA = source != null ? source.a() : null;
        if (mediaViewerDataA == null) {
            callback.onFailure();
            return;
        }
        String videoFilePath = getVideoFilePath(mediaViewerDataA);
        if (videoFilePath == null) {
            videoFilePath = "";
        }
        setVideoFile(new File(videoFilePath));
        File videoFile = getVideoFile();
        if (videoFile == null || !videoFile.exists()) {
            downloadVideo(callback);
            return;
        }
        File videoFile2 = getVideoFile();
        if (videoFile2 == null) {
            Intrinsics.throwNpe();
        }
        callback.onSuccess(videoFile2);
    }

    public final String getVideoFileCacheDir() {
        return this.videoFileCacheDir;
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void loadThumbnail() {
        final MediaViewerData mediaViewerDataA;
        FinContext finContext;
        AppConfig appConfig;
        AppConfig appConfig2;
        Integer intOrNull;
        super.loadThumbnail();
        c<MediaViewerData> source = getSource();
        if (source == null || (mediaViewerDataA = source.a()) == null) {
            return;
        }
        if (mediaViewerDataA.isThumbnailFromVideo()) {
            String url = mediaViewerDataA.getUrl();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                if (URLUtil.isNetworkUrl(url)) {
                    mediaMetadataRetriever.setDataSource(url, MapsKt.emptyMap());
                } else {
                    FinContext finContext2 = FinAppEnv.INSTANCE.getFinContext();
                    String localFileAbsolutePath = (finContext2 == null || (appConfig2 = finContext2.getAppConfig()) == null) ? null : appConfig2.getLocalFileAbsolutePath(getContext(), url);
                    if (localFileAbsolutePath != null) {
                        mediaMetadataRetriever.setDataSource(getContext(), Uri.parse(localFileAbsolutePath));
                    }
                }
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                if (strExtractMetadata != null && (intOrNull = StringsKt.toIntOrNull(strExtractMetadata)) != null) {
                    getVideoSeekBar().setMax(intOrNull.intValue());
                }
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                if (frameAtTime != null) {
                    getIvThumbnail().setImageBitmap(frameAtTime);
                }
                try {
                    mediaMetadataRetriever.release();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            } catch (Throwable th) {
                try {
                    FLog.w$default(LOG_TAG, "loadThumbnail fail " + th.getMessage(), null, 4, null);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th2) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused3) {
                    }
                    throw th2;
                }
            }
        }
        String poster = mediaViewerDataA.getPoster();
        if (poster == null || StringsKt.isBlank(poster)) {
            getIvThumbnail().setVisibility(8);
            return;
        }
        String poster2 = mediaViewerDataA.getPoster();
        if (!URLUtil.isNetworkUrl(poster2) && !j.a(poster2) && ((finContext = FinAppEnv.INSTANCE.getFinContext()) == null || (appConfig = finContext.getAppConfig()) == null || (poster2 = appConfig.getLocalFileAbsolutePath(getContext(), poster2)) == null)) {
            poster2 = "";
        }
        ImageLoader.Companion companion = ImageLoader.INSTANCE;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        ImageLoader imageLoader = companion.get(context);
        String strA = u.a(poster2, new Function1<String, String>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer.loadThumbnail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final String invoke(String str) {
                String poster3 = mediaViewerDataA.getPoster();
                Intrinsics.checkExpressionValueIsNotNull(poster3, "mediaViewerData.poster");
                return poster3;
            }
        });
        FinContext finContext3 = FinAppEnv.INSTANCE.getFinContext();
        imageLoader.loadWithReferer(strA, finContext3 != null ? finContext3.getFinAppInfo() : null, new AnonymousClass2());
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void loadVideo() {
        c<MediaViewerData> source = getSource();
        MediaViewerData mediaViewerDataA = source != null ? source.a() : null;
        if (mediaViewerDataA == null) {
            Toast.makeText(getContext(), R.string.fin_applet_get_video_failed, 0).show();
            return;
        }
        String videoFilePath = getVideoFilePath(mediaViewerDataA);
        if (videoFilePath == null) {
            videoFilePath = "";
        }
        setVideoFile(new File(videoFilePath));
        StringBuilder sb = new StringBuilder("loadVideo ");
        File videoFile = getVideoFile();
        sb.append(videoFile != null ? Boolean.valueOf(videoFile.exists()) : null);
        FLog.d$default(LOG_TAG, sb.toString(), null, 4, null);
        File videoFile2 = getVideoFile();
        if (videoFile2 != null && videoFile2.exists()) {
            startOnVideoFileExist();
            return;
        }
        downloadVideo(new AbsVideoPlayer.b() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer.loadVideo.1
            @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer.b
            public void onFailure() {
                FLog.d$default(VideoPlayer.LOG_TAG, "loadVideo downloadVideo onFailure", null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer.b
            public void onSuccess(File file) {
                Intrinsics.checkParameterIsNotNull(file, "file");
                FLog.d$default(VideoPlayer.LOG_TAG, "loadVideo downloadVideo onSuccess", null, 4, null);
            }
        });
        String url = mediaViewerDataA.getUrl();
        start(url != null ? url : "");
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void onClose() {
        super.onClose();
        Context context = getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        Activity activity = (Activity) context;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.media.AbsVideoPlayer
    public void release() {
        File videoFile;
        super.release();
        FLog.d$default(LOG_TAG, "release " + this.isDownloadingVideoFile, null, 4, null);
        e eVar = this.call;
        if (eVar != null) {
            eVar.cancel();
        }
        if (!this.isDownloadingVideoFile || (videoFile = getVideoFile()) == null) {
            return;
        }
        videoFile.delete();
    }

    public final void setVideoFileCacheDir(String str) {
        this.videoFileCacheDir = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.client = LazyKt.lazy(new Function0<com.finogeeks.lib.applet.f.c.x>() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.VideoPlayer$client$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final com.finogeeks.lib.applet.f.c.x invoke() {
                com.finogeeks.lib.applet.f.c.x.b bVarD = new com.finogeeks.lib.applet.f.c.x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
                Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
                return t.b(t.a(bVarD, FinAppEnv.INSTANCE.getFinAppConfig().isDebugMode(), null, 2, null)).a();
            }
        });
    }
}
