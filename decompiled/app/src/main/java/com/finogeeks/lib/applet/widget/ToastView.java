package com.finogeeks.lib.applet.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.ext.g;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ToastView extends FrameLayout implements ViewAttachLifecycleListener {
    private static final String TAG = "ToastView";
    private AppConfig appConfig;
    private Handler mHandler;
    private ImageView mImage;
    private LinearLayout mLayout;
    private ProgressBar mLoading;
    private final Runnable mRunnable;
    private TextView mText;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastView.this.setVisibility(8);
        }
    }

    class b implements View.OnTouchListener {
        b(ToastView toastView) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public ToastView(Context context) {
        super(context);
        this.mRunnable = new a();
        init(context);
    }

    private void changeLayout(boolean z) {
        int iA = m.a((View) this, 12);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mText.getLayoutParams();
        if (!z) {
            int iA2 = m.a((View) this, 14);
            layoutParams.topMargin = iA2;
            layoutParams.bottomMargin = iA2;
            layoutParams.leftMargin = iA;
            layoutParams.rightMargin = iA;
            int iA3 = m.a((View) this, 48);
            this.mLayout.setMinimumWidth(iA3);
            this.mLayout.setMinimumHeight(iA3);
            this.mLayout.setGravity(17);
            return;
        }
        layoutParams.topMargin = iA;
        layoutParams.bottomMargin = m.a((View) this, 8);
        layoutParams.leftMargin = iA;
        layoutParams.rightMargin = iA;
        int iA4 = m.a((View) this, 120);
        this.mLayout.setMinimumWidth(iA4);
        this.mLayout.setMinimumHeight(iA4);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mLoading.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.mImage.getLayoutParams();
        if (this.mText.getVisibility() != 0) {
            layoutParams2.topMargin = 0;
            layoutParams3.topMargin = 0;
            this.mLayout.setGravity(17);
        } else {
            int iA5 = m.a((View) this, 24);
            layoutParams2.topMargin = iA5;
            layoutParams3.topMargin = iA5;
            this.mLayout.setGravity(1);
        }
    }

    private void init(Context context) {
        setVisibility(8);
        FrameLayout.inflate(context, R.layout.fin_applet_toast_view, this);
        ViewAttachLifecycleListener.a.a(this, null);
        this.mLayout = (LinearLayout) findViewById(R.id.toast_layout);
        this.mImage = (ImageView) findViewById(R.id.toast_image);
        this.mLoading = (ProgressBar) findViewById(R.id.toast_loading);
        this.mText = (TextView) findViewById(R.id.toast_text);
        this.mHandler = new Handler();
    }

    private boolean isIcon(String str) {
        return Arrays.asList("success", f.U, "loading", "none").contains(str);
    }

    private void setIcon(String str) {
        if ("success".equals(str)) {
            this.mLoading.setVisibility(8);
            this.mImage.setVisibility(0);
            this.mImage.setImageResource(R.drawable.fin_applet_toast_success);
            changeLayout(true);
            return;
        }
        if (f.U.equals(str)) {
            this.mLoading.setVisibility(8);
            this.mImage.setVisibility(0);
            this.mImage.setImageResource(R.drawable.fin_applet_public_toast_error);
            changeLayout(true);
            return;
        }
        if ("loading".equals(str)) {
            this.mLoading.setVisibility(0);
            this.mImage.setVisibility(8);
            changeLayout(true);
        } else if ("none".equals(str)) {
            this.mLoading.setVisibility(8);
            this.mImage.setVisibility(8);
            changeLayout(false);
        }
    }

    private void setImage(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.mLoading.setVisibility(8);
            this.mImage.setVisibility(8);
            changeLayout(false);
            return;
        }
        if (isIcon(str)) {
            setIcon(str);
            return;
        }
        this.mLoading.setVisibility(8);
        Bitmap bitmapA = g.a(new File(str), (BitmapFactory.Options) null);
        if (bitmapA != null) {
            this.mImage.setVisibility(0);
            this.mImage.setImageBitmap(bitmapA);
            changeLayout(true);
        } else if (TextUtils.isEmpty(str2)) {
            this.mImage.setVisibility(8);
            changeLayout(false);
        } else if (isIcon(str2)) {
            setIcon(str2);
        } else {
            setIcon("success");
        }
    }

    private void setMask(boolean z) {
        if (z) {
            setOnTouchListener(new b(this));
        } else {
            setOnTouchListener(null);
        }
    }

    public void clearCallbacks() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mRunnable);
        }
    }

    public void hide() {
        setVisibility(8);
        clearCallbacks();
    }

    public void hideWithoutConflict(boolean z) {
        boolean zIsLoading = isLoading();
        if (z && zIsLoading) {
            setVisibility(8);
            clearCallbacks();
        } else {
            if (z || zIsLoading) {
                return;
            }
            setVisibility(8);
            clearCallbacks();
        }
    }

    public boolean isLoading() {
        return this.mLoading.getVisibility() == 0;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        clearCallbacks();
    }

    public void releaseKeepView(boolean z) {
        ViewAttachLifecycleListener.b.a(this, z);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public void show(boolean z, String str) {
        Exception exc;
        String str2;
        String strOptString;
        String str3;
        boolean zOptBoolean;
        String str4;
        AppConfig appConfig;
        clearCallbacks();
        String localFileAbsolutePath = null;
        long jOptLong = 1500;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString(ProtocolActivity.EXTRA_TITLE);
            try {
                strOptString = jSONObject.optString("icon");
                try {
                    localFileAbsolutePath = jSONObject.optString("image");
                    jOptLong = jSONObject.optLong("duration", 1500L);
                    zOptBoolean = jSONObject.optBoolean("mask", false);
                    str3 = strOptString;
                    str4 = strOptString2;
                } catch (Exception e) {
                    exc = e;
                    str2 = localFileAbsolutePath;
                    localFileAbsolutePath = strOptString2;
                    FLog.e(TAG, exc.getMessage());
                    str3 = strOptString;
                    zOptBoolean = false;
                    str4 = localFileAbsolutePath;
                    localFileAbsolutePath = str2;
                }
            } catch (Exception e2) {
                strOptString = null;
                localFileAbsolutePath = strOptString2;
                exc = e2;
                str2 = null;
            }
        } catch (Exception e3) {
            exc = e3;
            str2 = null;
            strOptString = null;
        }
        if (localFileAbsolutePath != null && !localFileAbsolutePath.isEmpty() && (appConfig = this.appConfig) != null) {
            localFileAbsolutePath = appConfig.getLocalFileAbsolutePath(getContext(), localFileAbsolutePath);
        }
        show(z, str4, str3, localFileAbsolutePath, Long.valueOf(jOptLong), zOptBoolean);
    }

    public void showForever(String str, String str2) {
        show(false, str, str2, "", -1L, false);
    }

    public void showLoading(String str, boolean z) {
        show(true, str, null, null, null, z);
    }

    public void showToast(String str, String str2, String str3, Long l, boolean z) {
        show(false, str, str2, str3, l, z);
    }

    public void hide(String str, String str2) {
        if (str2 != null && str != null) {
            try {
                if (new JSONObject(str2).optBoolean("noConflict")) {
                    if (TextUtils.equals(str, "hideLoading")) {
                        hideWithoutConflict(true);
                    } else if (TextUtils.equals(str, "hideToast")) {
                        hideWithoutConflict(false);
                    }
                } else {
                    hide();
                }
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                hide();
                return;
            }
        }
        hide();
    }

    public ToastView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRunnable = new a();
        init(context);
    }

    private void show(boolean z, String str, String str2, String str3, Long l, boolean z2) {
        BigDecimal bigDecimalValueOf;
        clearCallbacks();
        if (TextUtils.isEmpty(str)) {
            this.mText.setText("");
            this.mText.setVisibility(8);
        } else {
            double lineHeight = this.mText.getLineHeight();
            double dMeasureText = this.mText.getPaint().measureText("测");
            if (!z && ((TextUtils.isEmpty(str2) || str2.equals("none")) && (TextUtils.isEmpty(str3) || str3.equals("none")))) {
                bigDecimalValueOf = BigDecimal.valueOf(12.0d / (lineHeight / dMeasureText));
            } else {
                bigDecimalValueOf = BigDecimal.valueOf(8.0d / (lineHeight / dMeasureText));
            }
            this.mText.setMaxEms(bigDecimalValueOf.setScale(0, RoundingMode.UP).intValue());
            this.mText.setText(str);
            this.mText.setVisibility(0);
        }
        setMask(z2);
        if (z) {
            setImage("loading", null);
        } else {
            if (!TextUtils.isEmpty(str3)) {
                setImage(str3, str2);
            } else {
                setImage(str2, null);
            }
            if (l != null && l.longValue() >= 0) {
                this.mHandler.postDelayed(this.mRunnable, l.longValue());
            }
        }
        setVisibility(0);
    }

    public ToastView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRunnable = new a();
        init(context);
    }

    public ToastView(Context context, AppConfig appConfig) {
        super(context);
        this.mRunnable = new a();
        this.appConfig = appConfig;
        init(context);
    }
}
