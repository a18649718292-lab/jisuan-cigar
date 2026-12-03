package com.finogeeks.lib.applet.page;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.f;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.service.AppService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComponentPage.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Page {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FragmentActivity activity, Host host, String pagePath, f webApisManager, AppService appService, String openType) {
        super(activity, host, pagePath, webApisManager, appService);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(webApisManager, "webApisManager");
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        Intrinsics.checkParameterIsNotNull(openType, "openType");
        FrameLayout.inflate(getContext(), R.layout.fin_applet_component_page, this);
        View viewFindViewById = findViewById(R.id.pageLayout);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.pageLayout)");
        setPageLayout((ViewGroup) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.webLayout);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.webLayout)");
        setWebLayout((ViewGroup) viewFindViewById2);
        getWebLayout().setClipChildren(false);
        getWebLayout().setClipToPadding(false);
        View viewFindViewById3 = findViewById(R.id.coverLayout);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.coverLayout)");
        setCoverLayout((ViewGroup) viewFindViewById3);
        setPageCore(new PageCore(activity, host, appService, webApisManager, this, pagePath, openType, this, null));
        getWebLayout().addView(getPageCore(), -1, -1);
        setContentView(getPageLayout());
        setEnableGesture(false);
    }

    @Override // com.finogeeks.lib.applet.page.Page
    public void m() {
        super.m();
        a(AppConfig.NAVIGATION_STYLE_HIDE);
    }
}
