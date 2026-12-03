package com.finogeeks.lib.applet.p009page.components.canvas._2d.style;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.Canvas2DContext;
import com.finogeeks.lib.applet.p009page.components.canvas._2d.MyPaint;
import com.finogeeks.lib.applet.utils.f1;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PatternStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJc\u0010\u0015\u001a\u00020\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00160\u001826\u0010\u001d\u001a2\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00160\u001eH\u0002J\b\u0010!\u001a\u00020\u0016H\u0016J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0014*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/PatternStyle;", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/style/Style;", "canvasContext", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;", "type", "", "path", "mode", "(Lcom/finogeeks/lib/applet/page/components/canvas/_2d/Canvas2DContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "bitmap", "Landroid/graphics/Bitmap;", "bitmapShader", "Landroid/graphics/BitmapShader;", "isRequesting", "", "getMode", "()Ljava/lang/String;", "placeholderBitmap", "placeholderShader", "realPath", "kotlin.jvm.PlatformType", "loadResource", "", "onPreload", "Lkotlin/Function1;", "Landroid/graphics/Shader;", "Lkotlin/ParameterName;", "name", "placeholder", "callback", "Lkotlin/Function2;", "shader", "firstLoad", "recycle", "setFillStyle", f.X, "Landroid/content/Context;", "paint", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/MyPaint;", "setStrokeStyle", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PatternStyle extends Style {
    private static final String TAG = "PatternStyle";
    private Bitmap bitmap;
    private BitmapShader bitmapShader;
    private boolean isRequesting;
    private final String mode;
    private Bitmap placeholderBitmap;
    private BitmapShader placeholderShader;
    private final String realPath;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle$loadResource$1, reason: invalid class name */
    /* JADX INFO: compiled from: PatternStyle.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"createBitmapShader", "Landroid/graphics/BitmapShader;", "bitmap", "Landroid/graphics/Bitmap;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class AnonymousClass1 extends Lambda implements Function1<Bitmap, BitmapShader> {
        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final BitmapShader invoke(Bitmap bitmap) {
            Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
            String mode = PatternStyle.this.getMode();
            int iHashCode = mode.hashCode();
            if (iHashCode != -934531685) {
                if (iHashCode != -724648153) {
                    if (iHashCode != -436782906) {
                        if (iHashCode == -436782905 && mode.equals("repeat-y")) {
                            return new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT);
                        }
                    } else if (mode.equals("repeat-x")) {
                        return new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
                    }
                } else if (mode.equals("no-repeat")) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    return new BitmapShader(bitmap, tileMode, tileMode);
                }
            } else if (mode.equals("repeat")) {
                Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
                return new BitmapShader(bitmap, tileMode2, tileMode2);
            }
            throw new IllegalArgumentException("Unknown mode when create PatternStyle");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle$loadResource$3, reason: invalid class name */
    /* JADX INFO: compiled from: PatternStyle.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/page/components/canvas/_2d/style/PatternStyle$loadResource$3", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass3 implements BitmapCallback {
        final /* synthetic */ Function2 $callback;
        final /* synthetic */ AnonymousClass1 $createBitmapShader$1;

        AnonymousClass3(AnonymousClass1 anonymousClass1, Function2 function2) {
            this.$createBitmapShader$1 = anonymousClass1;
            this.$callback = function2;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            PatternStyle.this.isRequesting = false;
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            PatternStyle.this.isRequesting = false;
            final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(r, r.getWidth(), r.getHeight(), false);
            PatternStyle.this.bitmap = bitmapCreateScaledBitmap;
            f1.a().post(new Runnable() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle$loadResource$3$onLoadSuccess$1
                @Override // java.lang.Runnable
                public final void run() {
                    PatternStyle.this.isRequesting = false;
                    PatternStyle.AnonymousClass3 anonymousClass3 = this.this$0;
                    PatternStyle patternStyle = PatternStyle.this;
                    PatternStyle.AnonymousClass1 anonymousClass1 = anonymousClass3.$createBitmapShader$1;
                    Bitmap scaledBmp = bitmapCreateScaledBitmap;
                    Intrinsics.checkExpressionValueIsNotNull(scaledBmp, "scaledBmp");
                    patternStyle.bitmapShader = anonymousClass1.invoke(scaledBmp);
                    PatternStyle.AnonymousClass3 anonymousClass4 = this.this$0;
                    Function2 function2 = anonymousClass4.$callback;
                    BitmapShader bitmapShader = PatternStyle.this.bitmapShader;
                    if (bitmapShader == null) {
                        Intrinsics.throwNpe();
                    }
                    function2.invoke(bitmapShader, true);
                    PatternStyle.this.placeholderShader = null;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternStyle(Canvas2DContext canvasContext, String type, String path, String mode) {
        super(canvasContext, type);
        Intrinsics.checkParameterIsNotNull(canvasContext, "canvasContext");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        this.mode = mode;
        this.placeholderBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        if (!URLUtil.isNetworkUrl(path)) {
            Context context = canvasContext.getContext();
            if (context == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            path = ((FinAppHomeActivity) context).a().getAppConfig().getLocalFileAbsolutePath(canvasContext.getContext(), path);
        }
        this.realPath = path;
    }

    private final void loadResource(Function1<? super Shader, Unit> onPreload, Function2<? super Shader, ? super Boolean, Unit> callback) {
        BitmapShader bitmapShader = this.bitmapShader;
        if (bitmapShader != null) {
            if (bitmapShader == null) {
                Intrinsics.throwNpe();
            }
            callback.invoke(bitmapShader, false);
        } else {
            if (this.isRequesting) {
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            this.isRequesting = true;
            Bitmap bitmap = this.placeholderBitmap;
            if (bitmap != null) {
                BitmapShader bitmapShaderInvoke = anonymousClass1.invoke(bitmap);
                this.placeholderShader = bitmapShaderInvoke;
                if (bitmapShaderInvoke == null) {
                    Intrinsics.throwNpe();
                }
                onPreload.invoke(bitmapShaderInvoke);
            }
            ImageLoader.INSTANCE.get(getCanvasContext().getContext()).load(this.realPath, new AnonymousClass3(anonymousClass1, callback));
        }
    }

    public final String getMode() {
        return this.mode;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void recycle() {
        this.placeholderShader = null;
        Bitmap bitmap = this.placeholderBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.placeholderBitmap = null;
        this.bitmap = null;
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setFillStyle(Context context, final MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        loadResource(new Function1<Shader, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle.setFillStyle.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shader shader) {
                invoke2(shader);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Shader placeholder) {
                Intrinsics.checkParameterIsNotNull(placeholder, "placeholder");
                paint.setFillStyle(placeholder);
            }
        }, new Function2<Shader, Boolean, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle.setFillStyle.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Shader shader, Boolean bool) {
                invoke(shader, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Shader shader, boolean z) {
                Intrinsics.checkParameterIsNotNull(shader, "shader");
                paint.setFillStyle(shader);
                if (z) {
                    PatternStyle.this.getCanvasContext().invalidate();
                }
            }
        });
    }

    @Override // com.finogeeks.lib.applet.p009page.components.canvas._2d.style.Style
    public void setStrokeStyle(Context context, final MyPaint paint) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        loadResource(new Function1<Shader, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle.setStrokeStyle.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shader shader) {
                invoke2(shader);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Shader placeholder) {
                Intrinsics.checkParameterIsNotNull(placeholder, "placeholder");
                paint.setStrokeStyle(placeholder);
            }
        }, new Function2<Shader, Boolean, Unit>() { // from class: com.finogeeks.lib.applet.page.components.canvas._2d.style.PatternStyle.setStrokeStyle.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Shader shader, Boolean bool) {
                invoke(shader, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Shader shader, boolean z) {
                Intrinsics.checkParameterIsNotNull(shader, "shader");
                paint.setStrokeStyle(shader);
                if (z) {
                    PatternStyle.this.getCanvasContext().invalidate();
                }
            }
        });
    }
}
