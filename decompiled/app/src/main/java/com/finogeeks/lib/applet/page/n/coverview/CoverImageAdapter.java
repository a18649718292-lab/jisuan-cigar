package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.GifImageView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.g;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.FileCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.utils.j;
import com.finogeeks.lib.applet.utils.s;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CoverImageAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/CoverImageAdapter;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;", "coverImage", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;)V", "Landroid/widget/FrameLayout;", "contentView", "", "addContent", "(Landroid/widget/FrameLayout;)V", "", ImagesContract.URL, "onLoadFailure", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "coverParams", "renderContent", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "", "width", "height", "updateImageViewLayout", "(II)V", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;", "Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView;", "imageView$delegate", "Lkotlin/Lazy;", "getImageView", "()Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView;", "imageView", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CoverImageAdapter extends CoverAdapter {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CoverImageAdapter.class), "imageView", "getImageView()Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView;"))};
    private final Lazy d;
    private final CoverImage e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$a */
    /* JADX INFO: compiled from: CoverImageAdapter.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$b */
    /* JADX INFO: compiled from: CoverImageAdapter.kt */
    static final class b extends Lambda implements Function0<GifImageView> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GifImageView invoke() {
            GifImageView gifImageView = new GifImageView(this.b, null, 2, null);
            gifImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return gifImageView;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$c */
    /* JADX INFO: compiled from: CoverImageAdapter.kt */
    static final class c extends Lambda implements Function1<Context, Unit> {
        c() {
            super(1);
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            CoverImageAdapter.this.a(0, 0);
            CoverImageAdapter.this.c().setImageBitmap(null);
            CoverImageAdapter.this.c().a();
            CoverImageAdapter.this.e.a(0, 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$d */
    /* JADX INFO: compiled from: CoverImageAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/page/components/coverview/CoverImageAdapter$renderContent$1", "Lcom/finogeeks/lib/applet/modules/imageloader/FileCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Ljava/io/File;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements FileCallback {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ Host c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$d$a */
        /* JADX INFO: compiled from: CoverImageAdapter.kt */
        static final class a extends Lambda implements Function1<Context, Unit> {
            final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(File file) {
                super(1);
                this.c = file;
            }

            public final void a(Context receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                CoverImageAdapter.this.a(-1, -1);
                CoverImageAdapter.this.c().setImageBitmap(null);
                GifImageView gifImageViewC = CoverImageAdapter.this.c();
                byte[] bArrB = s.b(this.c);
                Intrinsics.checkExpressionValueIsNotNull(bArrB, "FileUtil.getByte(r)");
                gifImageViewC.setGif(bArrB);
                CoverImageAdapter.this.c().b();
                CoverImageAdapter.this.e.a(CoverImageAdapter.this.c().getGifWidth(), CoverImageAdapter.this.c().getGifHeight());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                a(context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$d$b */
        /* JADX INFO: compiled from: CoverImageAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/page/components/coverview/CoverImageAdapter$renderContent$1$onLoadSuccess$2", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class b implements BitmapCallback {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.c$d$b$a */
            /* JADX INFO: compiled from: CoverImageAdapter.kt */
            static final class a extends Lambda implements Function1<Context, Unit> {
                final /* synthetic */ Bitmap c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Bitmap bitmap) {
                    super(1);
                    this.c = bitmap;
                }

                public final void a(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    CoverImageAdapter.this.a(-1, -1);
                    CoverImageAdapter.this.c().a();
                    CoverImageAdapter.this.c().setImageBitmap(this.c);
                    CoverImageAdapter.this.e.a(this.c.getWidth(), this.c.getHeight());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    a(context);
                    return Unit.INSTANCE;
                }
            }

            b() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onLoadSuccess(Bitmap r) {
                Intrinsics.checkParameterIsNotNull(r, "r");
                FLog.d$default("CoverImageAdapter", "onLoadSuccess " + ((String) d.this.b.element), null, 4, null);
                try {
                    com.finogeeks.lib.applet.modules.ext.d.a(CoverImageAdapter.this.getA(), new a(g.a(r, 26214400)));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
            public void onLoadFailure() {
                d dVar = d.this;
                CoverImageAdapter.this.a((String) dVar.b.element);
            }
        }

        d(Ref.ObjectRef objectRef, Host host) {
            this.b = objectRef;
            this.c = host;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(File r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            if (s.j(r.getAbsolutePath())) {
                FLog.d$default("CoverImageAdapter", "onLoadSuccess " + ((String) this.b.element), null, 4, null);
                com.finogeeks.lib.applet.modules.ext.d.a(CoverImageAdapter.this.getA(), new a(r));
                return;
            }
            ImageLoader imageLoader = ImageLoader.INSTANCE.get(CoverImageAdapter.this.getA());
            String str = (String) this.b.element;
            Host host = this.c;
            imageLoader.loadWithReferer(str, host != null ? host.getC() : null, new b());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            CoverImageAdapter.this.a((String) this.b.element);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverImageAdapter(Context context, CoverImage coverImage) {
        super(context, coverImage, coverImage);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(coverImage, "coverImage");
        this.e = coverImage;
        this.d = LazyKt.lazy(new b(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GifImageView c() {
        Lazy lazy = this.d;
        KProperty kProperty = f[0];
        return (GifImageView) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(FrameLayout contentView) {
        Intrinsics.checkParameterIsNotNull(contentView, "contentView");
        contentView.addView(c(), -1, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = b().getCoverParams().getUrl();
        if (((String) objectRef.element) != null) {
            Host k = this.e.getK();
            if (k != null && !URLUtil.isNetworkUrl((String) objectRef.element) && !j.a((String) objectRef.element)) {
                objectRef.element = k.getAppConfig().getLocalFileAbsolutePath(getA(), (String) objectRef.element);
            }
            ImageLoader.INSTANCE.get(getA()).loadWithReferer((String) objectRef.element, k != null ? k.getC() : null, new d(objectRef, k));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FLog.d$default("CoverImageAdapter", "onLoadFailure " + str, null, 4, null);
        com.finogeeks.lib.applet.modules.ext.d.a(getA(), new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = c().getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
    }
}
