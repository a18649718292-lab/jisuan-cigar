package com.finogeeks.lib.applet.canvas.context;

import com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint;
import com.finogeeks.lib.applet.canvas._2d.paint.d;
import com.finogeeks.lib.applet.canvas.image.IWebImage;
import com.finogeeks.lib.applet.canvas.image.ImageData;
import org.json.JSONObject;

/* JADX INFO: compiled from: IWebCanvasContext2D.kt */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IWebPaint {
    ImageData a(int i, int i2, int i3, int i4);

    String a(JSONObject jSONObject);

    void a();

    void a(float f);

    void a(float f, float f2);

    void a(float f, float f2, float f3, float f4);

    void a(float f, float f2, float f3, float f4, float f5);

    void a(float f, float f2, float f3, float f4, float f5, float f6);

    void a(float f, float f2, float f3, float f4, float f5, boolean z);

    void a(IWebImage iWebImage, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    void a(ImageData imageData, int i, int i2, int i3, int i4, int i5, int i6);

    void a(String str, float f, float f2);

    void b(float f, float f2);

    void b(float f, float f2, float f3, float f4);

    void b(float f, float f2, float f3, float f4, float f5, float f6);

    void b(String str, float f, float f2);

    void c();

    void c(float f, float f2);

    void c(float f, float f2, float f3, float f4);

    void c(float f, float f2, float f3, float f4, float f5, float f6);

    d d(String str);

    void d();

    void d(float f, float f2);

    void d(float f, float f2, float f3, float f4);

    void e();

    void e(float f, float f2, float f3, float f4);

    void f();

    void g();

    void h();

    void i();
}
