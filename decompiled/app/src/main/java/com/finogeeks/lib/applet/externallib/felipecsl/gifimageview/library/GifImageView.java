package com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: GifImageView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u000223B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u0019R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00101¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView;", "Landroid/widget/ImageView;", "Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/IGif;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "data", "", "setGif", "([B)V", "", "getGifWidth", "()I", "getGifHeight", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onDetachedFromWindowByDestroy", "()V", "clearGif", "Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView$OnTapListener;", "onTapListener", "setOnTapListener", "(Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView$OnTapListener;)V", "startAnimation", "stopAnimation", "", "scaledTouchSlop$delegate", "Lkotlin/Lazy;", "getScaledTouchSlop", "()F", "scaledTouchSlop", "downEventX", "F", "downEventY", "Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifAdapter;", "gifAdapter$delegate", "getGifAdapter", "()Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifAdapter;", "gifAdapter", "isTapped", "Z", "Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifImageView$OnTapListener;", "Companion", "OnTapListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class GifImageView extends ImageView implements f, ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GifImageView.class), "gifAdapter", "getGifAdapter()Lcom/finogeeks/lib/applet/externallib/felipecsl/gifimageview/library/GifAdapter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GifImageView.class), "scaledTouchSlop", "getScaledTouchSlop()F"))};
    private final Lazy b;
    private c c;
    private float d;
    private float e;
    private final Lazy f;
    private boolean g;

    /* JADX INFO: compiled from: GifImageView.kt */
    static final class a implements com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a.f {
        a() {
        }

        @Override // com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a.f
        public final void a(Bitmap bitmap) {
            GifImageView.this.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: compiled from: GifImageView.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: GifImageView.kt */
    public interface c {
        void onTap();
    }

    /* JADX INFO: compiled from: GifImageView.kt */
    static final class d extends Lambda implements Function0<com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a> {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a invoke() {
            return new com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a();
        }
    }

    /* JADX INFO: compiled from: GifImageView.kt */
    static final class e extends Lambda implements Function0<Float> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final float invoke2() {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(GifImageView.this.getContext());
            Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(getContext())");
            return viewConfiguration.getScaledTouchSlop();
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GifImageView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ GifImageView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a getGifAdapter() {
        Lazy lazy = this.b;
        KProperty kProperty = h[0];
        return (com.finogeeks.lib.applet.externallib.felipecsl.gifimageview.library.a) lazy.getValue();
    }

    private final float getScaledTouchSlop() {
        Lazy lazy = this.f;
        KProperty kProperty = h[1];
        return ((Number) lazy.getValue()).floatValue();
    }

    public void a() {
        getGifAdapter().a();
    }

    public void b() {
        getGifAdapter().e();
    }

    public int getGifHeight() {
        return getGifAdapter().b();
    }

    public int getGifWidth() {
        return getGifAdapter().c();
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        getGifAdapter().d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        c cVar;
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.c == null) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.g = true;
            this.d = event.getX();
            this.e = event.getY();
        } else if (action != 1) {
            if (action == 2 && (Math.abs(event.getX() - this.d) > getScaledTouchSlop() || Math.abs(event.getY() - this.e) > getScaledTouchSlop())) {
                this.g = false;
            }
        } else if (event.getEventTime() - event.getDownTime() < 200 && this.g && (cVar = this.c) != null) {
            cVar.onTap();
        }
        return super.onTouchEvent(event);
    }

    public void setGif(byte[] data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        getGifAdapter().a(data);
    }

    public final void setOnTapListener(c onTapListener) {
        Intrinsics.checkParameterIsNotNull(onTapListener, "onTapListener");
        this.c = onTapListener;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(d.b);
        this.f = LazyKt.lazy(new e());
        getGifAdapter().a(new a());
    }
}
