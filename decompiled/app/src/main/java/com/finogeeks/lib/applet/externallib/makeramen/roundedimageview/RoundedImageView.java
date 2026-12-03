package com.finogeeks.lib.applet.externallib.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import com.finogeeks.lib.applet.R;

/* JADX INFO: loaded from: classes.dex */
public class RoundedImageView extends ImageView {
    public static final Shader.TileMode q = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] r = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    static final /* synthetic */ boolean s = true;
    private final float[] b;
    private Drawable c;
    private ColorStateList d;
    private float e;
    private ColorFilter f;
    private boolean g;
    private Drawable h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private ImageView.ScaleType n;
    private Shader.TileMode o;
    private Shader.TileMode p;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.b = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.d = ColorStateList.valueOf(-16777216);
        this.e = 0.0f;
        this.f = null;
        this.g = false;
        this.i = false;
        this.j = false;
        this.k = false;
        Shader.TileMode tileMode = q;
        this.o = tileMode;
        this.p = tileMode;
    }

    private static Shader.TileMode a(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    private Drawable b() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.m;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.m, e);
                this.m = 0;
            }
        }
        return com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a.b(drawable);
    }

    private Drawable c() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.l;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.l, e);
                this.l = 0;
            }
        }
        return com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a.b(drawable);
    }

    private void d() {
        a(this.h, this.n);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.d.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.d;
    }

    public float getBorderWidth() {
        return this.e;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.b) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.n;
    }

    public Shader.TileMode getTileModeX() {
        return this.o;
    }

    public Shader.TileMode getTileModeY() {
        return this.p;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.c = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.c = drawable;
        a(true);
        super.setBackgroundDrawable(this.c);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.m != i) {
            this.m = i;
            Drawable drawableB = b();
            this.c = drawableB;
            setBackgroundDrawable(drawableB);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f != colorFilter) {
            this.f = colorFilter;
            this.i = true;
            this.g = true;
            a();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        a(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        a(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.l = 0;
        this.h = com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a.a(bitmap);
        d();
        super.setImageDrawable(this.h);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.l = 0;
        this.h = com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a.b(drawable);
        d();
        super.setImageDrawable(this.h);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.l != i) {
            this.l = i;
            this.h = c();
            d();
            super.setImageDrawable(this.h);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.j = z;
        d();
        a(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!s && scaleType == null) {
            throw new AssertionError();
        }
        if (this.n != scaleType) {
            this.n = scaleType;
            switch (a.a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            d();
            a(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.o == tileMode) {
            return;
        }
        this.o = tileMode;
        d();
        a(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.p == tileMode) {
            return;
        }
        this.p = tileMode;
        d();
        a(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.d.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.d = colorStateList;
        d();
        a(false);
        if (this.e > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.e == f) {
            return;
        }
        this.e = f;
        d();
        a(false);
        invalidate();
    }

    private void a(boolean z) {
        if (this.k) {
            if (z) {
                this.c = com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a.b(this.c);
            }
            a(this.c, ImageView.ScaleType.FIT_XY);
        }
    }

    private void a() {
        Drawable drawable = this.h;
        if (drawable == null || !this.g) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.h = drawableMutate;
        if (this.i) {
            drawableMutate.setColorFilter(this.f);
        }
    }

    private void a(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a) {
            com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a aVar = (com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.a) drawable;
            aVar.a(scaleType).a(this.e).a(this.d).a(this.j).a(this.o).b(this.p);
            float[] fArr = this.b;
            if (fArr != null) {
                aVar.a(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            a();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                a(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.b = fArr;
        this.d = ColorStateList.valueOf(-16777216);
        this.e = 0.0f;
        this.f = null;
        this.g = false;
        this.i = false;
        this.j = false;
        this.k = false;
        Shader.TileMode tileMode = q;
        this.o = tileMode;
        this.p = tileMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FinAppletRoundedImageView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.FinAppletRoundedImageView_android_scaleType, -1);
        if (i2 >= 0) {
            setScaleType(r[i2]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_corner_radius, -1);
        fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_corner_radius_top_left, -1);
        fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_corner_radius_top_right, -1);
        fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_corner_radius_bottom_right, -1);
        fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_corner_radius_bottom_left, -1);
        int length = fArr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            float[] fArr2 = this.b;
            if (fArr2[i3] < 0.0f) {
                fArr2[i3] = 0.0f;
            } else {
                z = true;
            }
        }
        if (!z) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.b.length;
            for (int i4 = 0; i4 < length2; i4++) {
                this.b[i4] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FinAppletRoundedImageView_fin_applet_riv_border_width, -1);
        this.e = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.e = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.FinAppletRoundedImageView_fin_applet_riv_border_color);
        this.d = colorStateList;
        if (colorStateList == null) {
            this.d = ColorStateList.valueOf(-16777216);
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinAppletRoundedImageView_fin_applet_riv_mutate_background, false);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinAppletRoundedImageView_fin_applet_riv_oval, false);
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.FinAppletRoundedImageView_fin_applet_riv_tile_mode, -2);
        if (i5 != -2) {
            setTileModeX(a(i5));
            setTileModeY(a(i5));
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.FinAppletRoundedImageView_fin_applet_riv_tile_mode_x, -2);
        if (i6 != -2) {
            setTileModeX(a(i6));
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.FinAppletRoundedImageView_fin_applet_riv_tile_mode_y, -2);
        if (i7 != -2) {
            setTileModeY(a(i7));
        }
        d();
        a(true);
        if (this.k) {
            super.setBackgroundDrawable(this.c);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a(float f, float f2, float f3, float f4) {
        float[] fArr = this.b;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        d();
        a(false);
        invalidate();
    }
}
