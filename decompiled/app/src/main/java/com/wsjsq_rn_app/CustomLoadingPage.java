package com.wsjsq_rn_app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class CustomLoadingPage extends IFinAppletLoadingPage {
    private Context mContext;

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public int getFailureLayoutRes() {
        return R.layout.fin_applet_fin_applet_default_failure_layout;
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public int getLoadingLayoutRes() {
        return R.layout.fin_applet_fin_applet_default_loading_layout;
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public void onLoadingFailure(String str) {
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public void onLoadingFailure(String str, String str2) {
    }

    public CustomLoadingPage(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override // com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage
    public void onUpdate(String str, String str2) {
        View loadingLayout = getLoadingLayout();
        ((TextView) loadingLayout.findViewById(R.id.tvTitle)).setText(str);
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        new OkHttpClient().newCall(new Request.Builder().url(str2).build()).enqueue(new AnonymousClass1(loadingLayout));
    }

    /* JADX INFO: renamed from: com.wsjsq_rn_app.CustomLoadingPage$1, reason: invalid class name */
    class AnonymousClass1 implements Callback {
        final /* synthetic */ View val$loadingLayout;

        AnonymousClass1(View view) {
            this.val$loadingLayout = view;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            iOException.printStackTrace();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.wsjsq_rn_app.CustomLoadingPage$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m271lambda$onFailure$0$comwsjsq_rn_appCustomLoadingPage$1();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onFailure$0$com-wsjsq_rn_app-CustomLoadingPage$1, reason: not valid java name */
        /* synthetic */ void m271lambda$onFailure$0$comwsjsq_rn_appCustomLoadingPage$1() {
            Toast.makeText(CustomLoadingPage.this.mContext, "图片加载失败", 0).show();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            if (response.body() == null) {
                handleFailure("响应体为空");
                return;
            }
            try {
                byte[] bArrBytes = response.body().bytes();
                final Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length);
                if (bitmapDecodeByteArray == null) {
                    handleFailure("解码位图失败");
                    return;
                }
                Handler handler = new Handler(Looper.getMainLooper());
                final View view = this.val$loadingLayout;
                handler.post(new Runnable() { // from class: com.wsjsq_rn_app.CustomLoadingPage$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomLoadingPage.AnonymousClass1.lambda$onResponse$1(view, bitmapDecodeByteArray);
                    }
                });
            } catch (IOException unused) {
                handleFailure("读取响应体失败");
            }
        }

        static /* synthetic */ void lambda$onResponse$1(View view, Bitmap bitmap) {
            try {
                ((RoundedImageView) view.findViewById(R.id.ivAvatar)).setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void handleFailure(final String str) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.wsjsq_rn_app.CustomLoadingPage$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m270lambda$handleFailure$2$comwsjsq_rn_appCustomLoadingPage$1(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$handleFailure$2$com-wsjsq_rn_app-CustomLoadingPage$1, reason: not valid java name */
        /* synthetic */ void m270lambda$handleFailure$2$comwsjsq_rn_appCustomLoadingPage$1(String str) {
            Toast.makeText(CustomLoadingPage.this.mContext, str, 0).show();
        }
    }
}
