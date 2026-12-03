package com.finogeeks.lib.applet.modules.mediaviewer;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.base.b;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.a;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaViewerActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/modules/mediaviewer/MediaViewerActivity;", "Lcom/finogeeks/lib/applet/modules/base/SwipeBackBaseActivity;", "()V", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "configStatusBar", "", "initStatusBarStyle", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MediaViewerActivity extends b {
    public static final String EXTRA_INDEX = "index";
    public static final String EXTRA_MEDIA_DATA = "mediaData";
    public static final String EXTRA_MEDIA_FILE_CACHE_DIR = "mediaFileCacheDir";
    private HashMap _$_findViewCache;
    private ViewPager viewPager;

    private final void configStatusBar() {
        a.a(this);
        getWindow().addFlags(67108864);
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.b, com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    protected BaseActivity.StatusBarStyle initStatusBarStyle() {
        return BaseActivity.StatusBarStyle.TRANSPARENT_FRONT_LIGHT;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        a.g(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ViewPager viewPager = this.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        }
        viewPager.requestLayout();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        configStatusBar();
        super.onCreate(savedInstanceState);
        if (getApplicationInfo().targetSdkVersion >= 35 && Build.VERSION.SDK_INT >= 35) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        setContentView(R.layout.fin_applet_activity_media_viewer);
        Intent intent = getIntent();
        final ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(EXTRA_MEDIA_DATA);
        FLog.d$default("MediaViewer", "data = " + CommonKt.getGSon().toJson(parcelableArrayListExtra), null, 4, null);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            finish();
            return;
        }
        final int iMin = Math.min(Math.max(intent.getIntExtra("index", 0), 0), parcelableArrayListExtra.size() - 1);
        final String stringExtra = intent.getStringExtra(EXTRA_MEDIA_FILE_CACHE_DIR);
        if (stringExtra == null) {
            finish();
            return;
        }
        final TextView tvIndicator = (TextView) findViewById(R.id.tv_indicator);
        ViewCompat.setOnApplyWindowInsetsListener(tvIndicator, new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity.onCreate.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                int paddingLeft = v.getPaddingLeft();
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                v.setPadding(paddingLeft, insets.getStableInsetTop(), v.getPaddingRight(), v.getPaddingBottom());
                return insets;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        final String appId = IntentsKt.getAppId(intent);
        if (appId == null) {
            Intrinsics.throwNpe();
        }
        final int size = parcelableArrayListExtra.size();
        Intrinsics.checkExpressionValueIsNotNull(tvIndicator, "tvIndicator");
        String str = (iMin + 1) + "/" + size;
        Intrinsics.checkExpressionValueIsNotNull(str, "StringBuilder().apply(builderAction).toString()");
        tvIndicator.setText(str);
        View viewFindViewById = findViewById(R.id.view_pager);
        ViewPager viewPager = (ViewPager) viewFindViewById;
        viewPager.setAdapter(new MediaViewerAdapter(this, appId, parcelableArrayListExtra, stringExtra));
        viewPager.setCurrentItem(iMin);
        viewPager.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity$onCreate$$inlined$apply$lambda$1
            @Override // java.lang.Runnable
            public final void run() {
                a.c(this.this$0);
            }
        }, 2000L);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerActivity$onCreate$$inlined$apply$lambda$2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                TextView tvIndicator2 = tvIndicator;
                Intrinsics.checkExpressionValueIsNotNull(tvIndicator2, "tvIndicator");
                String str2 = (position + 1) + "/" + size;
                Intrinsics.checkExpressionValueIsNotNull(str2, "StringBuilder().apply(builderAction).toString()");
                tvIndicator2.setText(str2);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById<ViewPager>(…\n            })\n        }");
        this.viewPager = viewPager;
    }
}
