package com.finogeeks.lib.applet.modules.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.u;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"loadImage", "", f.X, "Landroid/content/Context;", "imageView", "Landroid/widget/ImageView;", ImagesContract.URL, "", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class ImageLoaderKt {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt$loadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/imageloader/ImageLoaderKt$loadImage$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass1 implements BitmapCallback {
        final /* synthetic */ Context $context;
        final /* synthetic */ ImageView $imageView;

        AnonymousClass1(Context context, ImageView imageView) {
            this.$context = context;
            this.$imageView = imageView;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadSuccess(final Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            d.a(this.$context, new Function1<Context, Unit>() { // from class: com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt$loadImage$1$onLoadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                    invoke2(context);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Context receiver) {
                    Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                    this.this$0.$imageView.setImageBitmap(r);
                }
            });
        }
    }

    public static final void loadImage(Context context, ImageView imageView, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(imageView, "imageView");
        ImageLoader.INSTANCE.get(context).load(u.g(str), new AnonymousClass1(context, imageView));
    }
}
