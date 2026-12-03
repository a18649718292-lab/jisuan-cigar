package com.finogeeks.lib.applet.modules.base;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.i.n.c;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwipeBackBaseActivity.kt */
/* JADX INFO: loaded from: classes.dex */
public class b extends BaseActivity implements com.finogeeks.lib.applet.i.n.a.c {
    private HashMap _$_findViewCache;
    private Drawable backgroundDrawable;
    public com.finogeeks.lib.applet.i.n.a finSwipeBackLayout;
    private boolean isSwipeBack;

    private final com.finogeeks.lib.applet.i.n.a configFinSwipeBackLayout(View view) {
        com.finogeeks.lib.applet.i.n.a aVar = new com.finogeeks.lib.applet.i.n.a(this);
        this.finSwipeBackLayout = aVar;
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        com.finogeeks.lib.applet.i.n.a aVar2 = this.finSwipeBackLayout;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        aVar2.a(this);
        com.finogeeks.lib.applet.i.n.a aVar3 = this.finSwipeBackLayout;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        aVar3.setEnableGesture(true);
        com.finogeeks.lib.applet.i.n.a aVar4 = this.finSwipeBackLayout;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        aVar4.setContentView(view);
        com.finogeeks.lib.applet.i.n.a aVar5 = this.finSwipeBackLayout;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        aVar5.addView(view);
        com.finogeeks.lib.applet.i.n.a aVar6 = this.finSwipeBackLayout;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        return aVar6;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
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

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.isSwipeBack) {
            overridePendingTransition(0, 0);
        }
    }

    public final com.finogeeks.lib.applet.i.n.a getFinSwipeBackLayout() {
        com.finogeeks.lib.applet.i.n.a aVar = this.finSwipeBackLayout;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finSwipeBackLayout");
        }
        return aVar;
    }

    @Override // com.finogeeks.lib.applet.i.n.a.c
    public void onContentViewSwipedBack() {
        this.isSwipeBack = true;
        onBackPressed();
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onEdgeTouch(int i) {
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
        this.backgroundDrawable = decorView.getBackground();
        com.finogeeks.lib.applet.modules.ext.a.f(this);
        c.b(this);
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onScrollOverThreshold() {
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onScrollStateChange(int i, float f) {
        if (i == 0) {
            Window window = getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "window");
            View decorView = window.getDecorView();
            Intrinsics.checkExpressionValueIsNotNull(decorView, "window.decorView");
            decorView.setBackground(this.backgroundDrawable);
            c.a(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        View contentView = getLayoutInflater().inflate(i, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(contentView, "contentView");
        super.setContentView(configFinSwipeBackLayout(contentView));
    }

    public final void setFinSwipeBackLayout(com.finogeeks.lib.applet.i.n.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.finSwipeBackLayout = aVar;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.setContentView(configFinSwipeBackLayout(view));
    }
}
