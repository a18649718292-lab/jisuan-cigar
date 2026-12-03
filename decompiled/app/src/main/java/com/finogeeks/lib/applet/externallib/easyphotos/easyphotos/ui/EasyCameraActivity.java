package com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.WindowManager;
import android.widget.Toast;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.JCameraView;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.huawei.hms.network.embedded.m0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class EasyCameraActivity extends com.finogeeks.lib.applet.modules.base.b {
    public static WeakReference<d> e;
    private JCameraView b;
    private com.finogeeks.lib.applet.f.a.p005a.b.a c;
    private String d;

    class a implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c {
        a() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c
        public void a() {
            EasyCameraActivity easyCameraActivity = EasyCameraActivity.this;
            Toast.makeText(easyCameraActivity, easyCameraActivity.getString(R.string.fin_applet_missing_audio_permission_easy_photos), 0).show();
            EasyCameraActivity.this.setResult(0, new Intent());
            EasyCameraActivity.this.finish();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.c
        public void onError() {
            EasyCameraActivity.this.setResult(0, new Intent());
            EasyCameraActivity.this.finish();
        }
    }

    class c implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b {
        c() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.b
        public void a() {
            EasyCameraActivity.this.finish();
        }
    }

    public interface d {
        void a();
    }

    private void b() {
        if (TextUtils.isEmpty(this.d)) {
            setResult(0, new Intent());
            finish();
            return;
        }
        this.b.setSaveVideoPath(this.d);
        this.b.setFeatures(a());
        this.b.setMediaQuality(this.c.d);
        this.b.setDuration(this.c.b + 800);
        this.b.setErrorListener(new a());
        this.b.setJCameraListener(new b());
        this.b.setLeftClickListener(new c());
    }

    public static boolean c() {
        return e != null;
    }

    private void d() {
        getWindow().setFlags(1024, 1024);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        setContentView(R.layout.fin_applet_activity_easy_camera);
        JCameraView jCameraView = (JCameraView) findViewById(R.id.jCameraView);
        this.b = jCameraView;
        jCameraView.a(this.c.c);
        b();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    protected BaseActivity.StatusBarStyle initStatusBarStyle() {
        return BaseActivity.StatusBarStyle.DEFAULT;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.finogeeks.lib.applet.f.a.p005a.b.a aVarD = com.finogeeks.lib.applet.f.a.p005a.b.a.d(this);
        this.c = aVarD;
        this.d = aVarD.f;
        d();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        d dVar;
        super.onDestroy();
        WeakReference<d> weakReference = e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.a();
        }
        e = null;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.b.b();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.b.c();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private int a() {
        String str = this.c.a;
        str.hashCode();
        if (str.equals("IMAGE")) {
            return 257;
        }
        return !str.equals(m0.k) ? 258 : 259;
    }

    public static void a(d dVar) {
        e = new WeakReference<>(dVar);
    }

    class b implements com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d {
        b() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d
        public void a(Bitmap bitmap) {
            String strA = com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.d.a(EasyCameraActivity.this.d, bitmap);
            Intent intent = new Intent();
            intent.putExtra("extraResultCaptureImagePath", strA);
            EasyCameraActivity.this.setResult(-1, intent);
            EasyCameraActivity.this.finish();
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.e.d
        public void a(String str) {
            Intent intent = new Intent();
            intent.putExtra("extraResultCaptureVideoPath", str);
            EasyCameraActivity.this.setResult(-1, intent);
            EasyCameraActivity.this.finish();
        }
    }
}
