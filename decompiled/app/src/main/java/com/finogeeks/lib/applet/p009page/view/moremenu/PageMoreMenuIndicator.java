package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.finogeeks.lib.applet.R;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageMoreMenuIndicator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 ¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenuIndicator;", "Landroid/view/View;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "count", "setPageCount", "(I)V", "index", "setPageIndex", "pageCount", "I", "pageIndex", "", "radius", "F", "selectColor", "Landroid/graphics/Paint;", "selectPaint", "Landroid/graphics/Paint;", "space", "unSelectColor", "unSelectPaint", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PageMoreMenuIndicator extends View {
    private float b;
    private float c;
    private int d;
    private int e;
    private final Paint f;
    private final Paint g;
    private int h;
    private int i;

    /* JADX INFO: compiled from: PageMoreMenuIndicator.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageMoreMenuIndicator(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ PageMoreMenuIndicator(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null || this.h < 2) {
            return;
        }
        float f = 2 * this.b;
        float width = getWidth();
        int i = this.h;
        float f2 = ((width - (i * f)) - (this.c * (i - 1))) / 2.0f;
        int i2 = 0;
        while (i2 < i) {
            float f3 = f2 + ((this.c + f) * i2);
            canvas.drawOval(f3, (getHeight() / 2.0f) - this.b, f3 + f, (getHeight() / 2.0f) + this.b, i2 == this.i ? this.f : this.g);
            i2++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), (int) (2 * this.b));
    }

    public final void setPageCount(int count) {
        this.h = count;
        invalidate();
    }

    public final void setPageIndex(int index) {
        this.i = index;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageMoreMenuIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = 30.0f;
        this.c = 30.0f;
        this.d = -16776961;
        this.e = -7829368;
        Paint paint = new Paint();
        this.f = paint;
        Paint paint2 = new Paint();
        this.g = paint2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PageMoreMenuIndicator);
        Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.PageMoreMenuIndicator)");
        this.b = typedArrayObtainStyledAttributes.getDimension(R.styleable.PageMoreMenuIndicator_fin_page_more_menu_indicator_dot_radius, 12.0f);
        this.c = typedArrayObtainStyledAttributes.getDimension(R.styleable.PageMoreMenuIndicator_fin_page_more_menu_indicator_dot_space, 30.0f);
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.PageMoreMenuIndicator_fin_page_more_menu_indicator_dot_select_color, -16776961);
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.PageMoreMenuIndicator_fin_page_more_menu_indicator_dot_unselect_color, -7829368);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.d);
        paint2.setColor(this.e);
    }
}
