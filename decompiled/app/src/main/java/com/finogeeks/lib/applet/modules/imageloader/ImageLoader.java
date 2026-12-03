package com.finogeeks.lib.applet.modules.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.LruCache;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebViewClient;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.ApiResponseKt;
import com.finogeeks.lib.applet.rest.request.FinRequestManager;
import com.finogeeks.lib.applet.rest.request.a;
import com.finogeeks.lib.applet.sdk.api.NetWorkAPI;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.j;
import com.finogeeks.lib.applet.utils.m0;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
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

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 72\u00020\u0001:\u00017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0003J\b\u0010#\u001a\u00020\u001fH\u0002J\u0016\u0010$\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J*\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0002J\u000e\u0010-\u001a\u00020'2\u0006\u0010 \u001a\u00020\u0010J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0002J\n\u0010/\u001a\u0004\u0018\u000100H\u0002J\u0010\u00101\u001a\u00020)2\u0006\u0010 \u001a\u00020\u0010H\u0002J\"\u00102\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u000203J\"\u00102\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\"J\u0018\u00102\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u000203J\u0018\u00102\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020\"J,\u00104\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u000203H\u0002J,\u00105\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\"H\u0002J\"\u0010(\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u000203J\"\u0010(\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\"J\u000e\u00106\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0010R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR#\u0010\u0002\u001a\n \u0007*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R'\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u00068"}, d2 = {"Lcom/finogeeks/lib/applet/modules/imageloader/ImageLoader;", "", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", "context$delegate", "diskCacheDirPath", "", "getDiskCacheDirPath", "()Ljava/lang/String;", "diskCacheDirPath$delegate", "memoryCache", "Landroid/util/LruCache;", "Landroid/graphics/Bitmap;", "getMemoryCache", "()Landroid/util/LruCache;", "memoryCache$delegate", "memoryCacheMaxSize", "", "getMemoryCacheMaxSize", "()I", "base64ToFile", "", ImagesContract.URL, "callback", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "checkDiskCacheDir", FLogCommonTag.DOWNLOAD, "finRequest", "Lcom/finogeeks/lib/applet/rest/request/FinRequest;", "Ljava/io/File;", "loadWithReferer", "", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "generateCacheKey", "getDiskCacheFile", "getDiskCacheFileName", "getFinAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "isDiskCached", "load", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "loadBitmap", "loadFile", "removeMemoryCache", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ImageLoader {
    private static volatile ImageLoader INSTANCE = null;
    private static final String TAG = "ImageLoader";

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private final Lazy client;

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final Lazy context;

    /* JADX INFO: renamed from: diskCacheDirPath$delegate, reason: from kotlin metadata */
    private final Lazy diskCacheDirPath;

    /* JADX INFO: renamed from: memoryCache$delegate, reason: from kotlin metadata */
    private final Lazy memoryCache;
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageLoader.class), f.X, "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageLoader.class), "diskCacheDirPath", "getDiskCacheDirPath()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageLoader.class), "memoryCache", "getMemoryCache()Landroid/util/LruCache;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImageLoader.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/imageloader/ImageLoader$Companion;", "", "()V", "INSTANCE", "Lcom/finogeeks/lib/applet/modules/imageloader/ImageLoader;", "TAG", "", "lock", "get", f.X, "Landroid/content/Context;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ ImageLoader access$getINSTANCE$li(Companion companion) {
            return ImageLoader.INSTANCE;
        }

        public final ImageLoader get(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            if (access$getINSTANCE$li(this) == null) {
                synchronized (ImageLoader.lock) {
                    if (access$getINSTANCE$li(ImageLoader.INSTANCE) == null) {
                        ImageLoader.INSTANCE = new ImageLoader(context, null);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            ImageLoader imageLoader = ImageLoader.INSTANCE;
            if (imageLoader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            }
            return imageLoader;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$download$3, reason: invalid class name */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"onSuccess", "", "file", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class AnonymousClass3 extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ a $finRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(a aVar) {
            super(1);
            this.$finRequest = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            invoke2(file);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            FinRequestManager.a(FinRequestManager.c, this.$finRequest, file, 0L, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$download$4, reason: invalid class name */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"onFailure", "", "code", "", f.U, "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class AnonymousClass4 extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ a $finRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(a aVar) {
            super(2);
            this.$finRequest = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String error) {
            Intrinsics.checkParameterIsNotNull(error, "error");
            FinRequestManager.c.a(i, error, this.$finRequest, new Function1<a<File>, Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.download.4.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(a<File> aVar) {
                    invoke2(aVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(a<File> nextFinRequest) {
                    Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
                    ImageLoader.this.download(nextFinRequest);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"getCachedBitmap", "Landroid/graphics/Bitmap;", ImagesContract.URL, "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03081 extends Lambda implements Function1<String, Bitmap> {
        C03081() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Bitmap invoke(String url) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Bitmap bitmap = (Bitmap) ImageLoader.this.getMemoryCache().get(ImageLoader.this.generateCacheKey(url));
            if (bitmap == null) {
                return null;
            }
            if (!bitmap.isRecycled()) {
                return bitmap;
            }
            ImageLoader.this.getMemoryCache().remove(ImageLoader.this.generateCacheKey(url));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"load", "", "diskCacheFilePath", "", "useCache", "", "onDiskCacheFileNotExist", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03092 extends Lambda implements Function3<String, Boolean, Function0<? extends Unit>, Unit> {
        final /* synthetic */ BitmapCallback $callback;
        final /* synthetic */ C03081 $getCachedBitmap$1;
        final /* synthetic */ String $url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03092(C03081 c03081, String str, BitmapCallback bitmapCallback) {
            super(3);
            this.$getCachedBitmap$1 = c03081;
            this.$url = str;
            this.$callback = bitmapCallback;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, Function0<? extends Unit> function0) {
            invoke(str, bool.booleanValue(), (Function0<Unit>) function0);
            return Unit.INSTANCE;
        }

        public final void invoke(String diskCacheFilePath, boolean z, Function0<Unit> onDiskCacheFileNotExist) {
            Bitmap bitmapInvoke;
            Intrinsics.checkParameterIsNotNull(diskCacheFilePath, "diskCacheFilePath");
            Intrinsics.checkParameterIsNotNull(onDiskCacheFileNotExist, "onDiskCacheFileNotExist");
            if (z && (bitmapInvoke = this.$getCachedBitmap$1.invoke(this.$url)) != null) {
                this.$callback.onLoadSuccess(bitmapInvoke);
                return;
            }
            if (!new File(diskCacheFilePath).exists()) {
                onDiskCacheFileNotExist.invoke();
                return;
            }
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(diskCacheFilePath);
                if (bitmapDecodeFile == null) {
                    FLog.w$default(ImageLoader.TAG, "load decodeFile bitmap is null", null, 4, null);
                    this.$callback.onLoadFailure();
                } else {
                    ImageLoader.this.getMemoryCache().put(ImageLoader.this.generateCacheKey(this.$url), bitmapDecodeFile);
                    this.$callback.onLoadSuccess(bitmapDecodeFile);
                }
            } catch (Exception e) {
                FLog.w(ImageLoader.TAG, "load decodeFile error", e);
                this.$callback.onLoadFailure();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03103 extends Lambda implements Function0<Unit> {
        final /* synthetic */ BitmapCallback $callback;
        final /* synthetic */ FinAppInfo $finAppInfo;
        final /* synthetic */ C03092 $load$2;
        final /* synthetic */ boolean $loadWithReferer;
        final /* synthetic */ String $url;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: ImageLoader.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/imageloader/ImageLoader$loadBitmap$3$1", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Ljava/io/File;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class AnonymousClass1 implements FileCallback {
            AnonymousClass1() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                C03103.this.$callback.onLoadFailure();
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadSuccess(File r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                C03092 c03092 = C03103.this.$load$2;
                String absolutePath = r.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "r.absolutePath");
                c03092.invoke(absolutePath, true, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$3$1$onLoadSuccess$1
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
                        ImageLoader.C03103.this.$callback.onLoadFailure();
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03103(String str, boolean z, FinAppInfo finAppInfo, C03092 c03092, BitmapCallback bitmapCallback) {
            super(0);
            this.$url = str;
            this.$loadWithReferer = z;
            this.$finAppInfo = finAppInfo;
            this.$load$2 = c03092;
            this.$callback = bitmapCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.this.download(this.$url, this.$loadWithReferer, this.$finAppInfo, new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C03114 extends Lambda implements Function0<Unit> {
        final /* synthetic */ BitmapCallback $callback;
        final /* synthetic */ C03092 $load$2;
        final /* synthetic */ String $url;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: ImageLoader.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/imageloader/ImageLoader$loadBitmap$4$1", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Ljava/io/File;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class AnonymousClass1 implements FileCallback {
            AnonymousClass1() {
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                C03114.this.$callback.onLoadFailure();
            }

            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadSuccess(File r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                C03092 c03092 = C03114.this.$load$2;
                String absolutePath = r.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "r.absolutePath");
                c03092.invoke(absolutePath, true, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$loadBitmap$4$1$onLoadSuccess$1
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
                        ImageLoader.C03114.this.$callback.onLoadFailure();
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03114(String str, C03092 c03092, BitmapCallback bitmapCallback) {
            super(0);
            this.$url = str;
            this.$load$2 = c03092;
            this.$callback = bitmapCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImageLoader.this.base64ToFile(j.b(this.$url), new AnonymousClass1());
        }
    }

    private ImageLoader(final Context context) {
        this.context = LazyKt.lazy(new Function0<Context>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$context$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Context invoke() {
                return context.getApplicationContext();
            }
        });
        this.diskCacheDirPath = LazyKt.lazy(new Function0<String>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$diskCacheDirPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return c1.f(this.this$0.getContext());
            }
        });
        this.memoryCache = LazyKt.lazy(new Function0<ImageLoader$memoryCache$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$memoryCache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.imageloader.ImageLoader$memoryCache$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new LruCache<String, Bitmap>(this.this$0.getMemoryCacheMaxSize()) { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$memoryCache$2.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.util.LruCache
                    public int sizeOf(String key, Bitmap value) {
                        return value == null ? super.sizeOf(key, value) : value.getRowBytes() * value.getHeight();
                    }
                };
            }
        });
        this.client = LazyKt.lazy(new Function0<x>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$client$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final x invoke() {
                x.b bVarD = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
                FinAppConfig finAppConfig = this.this$0.getFinAppConfig();
                StringBuilder sb = new StringBuilder("finAppConfig is not null:");
                sb.append(finAppConfig != null);
                FLog.d$default("ImageLoader", sb.toString(), null, 4, null);
                if (finAppConfig != null) {
                    t.a(bVarD, finAppConfig.isDebugMode(), null, 2, null);
                    m0.a(bVarD, finAppConfig, NetWorkAPI.ImageLoad);
                }
                Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …          }\n            }");
                return t.b(bVarD).a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void base64ToFile(final String url, final FileCallback callback) {
        new AsyncTask<Object, Object, File>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.base64ToFile.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public File doInBackground(Object... params) {
                Intrinsics.checkParameterIsNotNull(params, "params");
                ImageLoader.this.checkDiskCacheDir();
                return j.a(url, ImageLoader.this.getDiskCacheDirPath() + ImageLoader.this.getDiskCacheFileName(url));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(File file) {
                if (file != null) {
                    callback.onLoadSuccess(file);
                } else {
                    FLog.w$default(ImageLoader.TAG, "base64ToFile file is null", null, 4, null);
                    callback.onLoadFailure();
                }
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkDiskCacheDir() {
        File file = new File(getDiskCacheDirPath());
        if (file.exists()) {
            return;
        }
        try {
            file.mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void download(String url, boolean loadWithReferer, FinAppInfo finAppInfo, final FileCallback callback) {
        try {
            a0.a builder = new a0.a().b(url);
            if (loadWithReferer) {
                if (finAppInfo != null) {
                    String strA = RefererUtil.a(finAppInfo);
                    Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
                    t.a(builder, "Referer", strA);
                }
                if (StringsKt.contains$default((CharSequence) url, (CharSequence) FinHTMLWebViewClient.URL_FROM_WXGZH_IMG, false, 2, (Object) null)) {
                    builder.a("Referer", "https://servicewechat.com");
                }
            }
            if (finAppInfo != null) {
                Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
                FinStoreConfig finStoreConfig = finAppInfo.getFinStoreConfig();
                String sdkKey = finStoreConfig != null ? finStoreConfig.getSdkKey() : null;
                FinStoreConfig finStoreConfig2 = finAppInfo.getFinStoreConfig();
                String fingerprint = finStoreConfig2 != null ? finStoreConfig2.getFingerprint() : null;
                FinStoreConfig finStoreConfig3 = finAppInfo.getFinStoreConfig();
                t.a(builder, sdkKey, fingerprint, finStoreConfig3 != null ? finStoreConfig3.getCryptType() : null);
            }
            a0 request = builder.a();
            Intrinsics.checkExpressionValueIsNotNull(request, "request");
            final a<?> aVar = new a<>(url, request, new FinSimpleCallback<File>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader$download$finRequest$1
                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int code, String error) {
                    callback.onLoadFailure();
                }

                @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                public void onSuccess(File result) {
                    Intrinsics.checkParameterIsNotNull(result, "result");
                    callback.onLoadSuccess(result);
                }
            });
            FinRequestManager.c.a(aVar, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.download.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ImageLoader.this.download(aVar);
                }
            });
        } catch (Exception e) {
            FLog.w(TAG, "download error", e);
            callback.onLoadFailure();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateCacheKey(String url) {
        try {
            if (!URLUtil.isNetworkUrl(url) && !j.a(url)) {
                FLog.d$default(TAG, "need generateCacheKey:" + url, null, 4, null);
                File file = new File(url);
                if (file.exists()) {
                    return url + file.lastModified();
                }
                return url;
            }
            return url;
        } catch (Exception e) {
            FLog.e(TAG, "generateCacheKey error", e);
        }
    }

    private final x getClient() {
        Lazy lazy = this.client;
        KProperty kProperty = $$delegatedProperties[3];
        return (x) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        Lazy lazy = this.context;
        KProperty kProperty = $$delegatedProperties[0];
        return (Context) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDiskCacheDirPath() {
        Lazy lazy = this.diskCacheDirPath;
        KProperty kProperty = $$delegatedProperties[1];
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDiskCacheFileName(String url) {
        String strA = b0.a(url);
        Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(url)");
        return strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig getFinAppConfig() {
        return FinAppEnv.INSTANCE.isAppletProcess() ? FinAppEnv.INSTANCE.getFinAppConfig() : FinAppClient.INSTANCE.getFinAppConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LruCache<String, Bitmap> getMemoryCache() {
        Lazy lazy = this.memoryCache;
        KProperty kProperty = $$delegatedProperties[2];
        return (LruCache) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMemoryCacheMaxSize() {
        return ((int) Runtime.getRuntime().maxMemory()) / 8;
    }

    private final boolean isDiskCached(String url) {
        return getDiskCacheFile(url).exists();
    }

    private final void loadBitmap(String url, boolean loadWithReferer, FinAppInfo finAppInfo, final BitmapCallback callback) {
        if (url == null || StringsKt.isBlank(url)) {
            callback.onLoadFailure();
            return;
        }
        C03081 c03081 = new C03081();
        Bitmap bitmapInvoke = c03081.invoke(url);
        if (bitmapInvoke != null) {
            callback.onLoadSuccess(bitmapInvoke);
            return;
        }
        C03092 c03092 = new C03092(c03081, url, callback);
        if (URLUtil.isNetworkUrl(url)) {
            c03092.invoke(getDiskCacheDirPath() + getDiskCacheFileName(url), false, (Function0<Unit>) new C03103(url, loadWithReferer, finAppInfo, c03092, callback));
            return;
        }
        if (!j.a(url)) {
            c03092.invoke(url, false, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.loadBitmap.5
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
                    callback.onLoadFailure();
                }
            });
            return;
        }
        c03092.invoke(getDiskCacheDirPath() + getDiskCacheFileName(url), false, (Function0<Unit>) new C03114(url, c03092, callback));
    }

    private final void loadFile(final String url, final boolean loadWithReferer, final FinAppInfo finAppInfo, final FileCallback callback) {
        if (url == null || StringsKt.isBlank(url)) {
            callback.onLoadFailure();
            return;
        }
        Function2<String, Function0<? extends Unit>, Unit> function2 = new Function2<String, Function0<? extends Unit>, Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.loadFile.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Function0<? extends Unit> function0) {
                invoke2(str, (Function0<Unit>) function0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String diskCacheFilePath, Function0<Unit> onDiskCacheFileNotExist) {
                Intrinsics.checkParameterIsNotNull(diskCacheFilePath, "diskCacheFilePath");
                Intrinsics.checkParameterIsNotNull(onDiskCacheFileNotExist, "onDiskCacheFileNotExist");
                File file = new File(diskCacheFilePath);
                if (file.exists()) {
                    callback.onLoadSuccess(file);
                } else {
                    onDiskCacheFileNotExist.invoke();
                }
            }
        };
        if (URLUtil.isNetworkUrl(url)) {
            function2.invoke2(getDiskCacheDirPath() + getDiskCacheFileName(url), new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.loadFile.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ImageLoader.this.download(url, loadWithReferer, finAppInfo, callback);
                }
            });
            return;
        }
        if (!j.a(url)) {
            function2.invoke2(url, new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.loadFile.4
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
                    callback.onLoadFailure();
                }
            });
            return;
        }
        function2.invoke2(getDiskCacheDirPath() + getDiskCacheFileName(url), new Function0<Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.loadFile.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ImageLoader.this.base64ToFile(j.b(url), callback);
            }
        });
    }

    public final File getDiskCacheFile(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        return new File(getDiskCacheDirPath() + b0.a(url));
    }

    public final void load(String url, FileCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadFile(url, false, null, callback);
    }

    public final void loadWithReferer(String url, FinAppInfo finAppInfo, FileCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadFile(url, true, finAppInfo, callback);
    }

    public final void removeMemoryCache(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        getMemoryCache().remove(generateCacheKey(url));
    }

    public final void load(String url, FinAppInfo finAppInfo, FileCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadFile(url, false, finAppInfo, callback);
    }

    public final void loadWithReferer(String url, FinAppInfo finAppInfo, BitmapCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadBitmap(url, true, finAppInfo, callback);
    }

    public final void load(String url, BitmapCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadBitmap(url, false, null, callback);
    }

    public final void load(String url, FinAppInfo finAppInfo, BitmapCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        loadBitmap(url, false, finAppInfo, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void download(a<File> aVar) {
        final String strB = aVar.b();
        FLog.d$default(TAG, "download url:" + strB, null, 4, null);
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3(aVar);
        final AnonymousClass4 anonymousClass4 = new AnonymousClass4(aVar);
        getClient().a(aVar.c()).a(new com.finogeeks.lib.applet.f.c.f() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoader.download.5
            @Override // com.finogeeks.lib.applet.f.c.f
            public void onFailure(e call, IOException e) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(e, "e");
                FLog.w(ImageLoader.TAG, "download onFailure", e);
                anonymousClass4.invoke(-1, u.g(e.getLocalizedMessage()));
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
            @Override // com.finogeeks.lib.applet.f.c.f
            public void onResponse(e call, c0 response) throws Throwable {
                String strG;
                FileOutputStream fileOutputStream;
                InputStream inputStream;
                IOException e;
                InputStream inputStreamA;
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                int iD = response.d();
                InputStream inputStream2 = null;
                FLog.d$default(ImageLoader.TAG, "download onResponse code:" + iD, null, 4, null);
                if (iD != 200) {
                    d0 d0VarA = response.a();
                    ApiResponse<Object> responseError = ApiResponseKt.getResponseError(d0VarA != null ? d0VarA.r() : null);
                    if (responseError == null || (strG = responseError.getError()) == null) {
                        strG = u.g(response.t());
                    }
                    FLog.w$default(ImageLoader.TAG, "download onResponse error, code:" + iD + " message:" + strG, null, 4, null);
                    anonymousClass4.invoke(iD, strG);
                    return;
                }
                ImageLoader.this.checkDiskCacheDir();
                File file = new File(ImageLoader.this.getDiskCacheDirPath() + ImageLoader.this.getDiskCacheFileName(strB));
                try {
                    d0 d0VarA2 = response.a();
                    if (d0VarA2 == null) {
                        Intrinsics.throwNpe();
                    }
                    inputStreamA = d0VarA2.a();
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            Ref.IntRef intRef = new Ref.IntRef();
                            while (true) {
                                int i = inputStreamA.read(bArr);
                                intRef.element = i;
                                if (i < 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, intRef.element);
                                }
                            }
                            fileOutputStream.flush();
                            com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                        } catch (IOException e2) {
                            e = e2;
                            try {
                                FLog.w(ImageLoader.TAG, "download onResponse error", e);
                                file.delete();
                                com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                            } catch (Throwable th) {
                                th = th;
                                inputStream2 = inputStreamA;
                                inputStreamA = inputStream2;
                                com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                            throw th;
                        }
                    } catch (IOException e3) {
                        inputStream = inputStreamA;
                        e = e3;
                        e = e;
                        inputStreamA = inputStream;
                        fileOutputStream = null;
                        FLog.w(ImageLoader.TAG, "download onResponse error", e);
                        file.delete();
                        com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                        if (file.exists()) {
                            anonymousClass3.invoke2(file);
                        } else {
                            anonymousClass4.invoke(iD, "File does not exist");
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        inputStream2 = inputStreamA;
                        inputStreamA = inputStream2;
                        com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                        throw th;
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                    inputStreamA = inputStream2;
                    com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                    throw th;
                }
                if (file.exists()) {
                    anonymousClass3.invoke2(file);
                } else {
                    anonymousClass4.invoke(iD, "File does not exist");
                }
            }
        });
    }

    public /* synthetic */ ImageLoader(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }
}
