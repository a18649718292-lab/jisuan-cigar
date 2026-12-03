package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import android.graphics.Bitmap;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuItem;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.b;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000fH\u0016JD\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler;", "", "()V", "getRegisteredMoreMenuItems", "", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", f.X, "Landroid/content/Context;", "appId", "", "onCloseButtonClick", "", "handler", "Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler$CloseButtonClickHandler;", "onMoreButtonClick", "Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler$MoreButtonClickHandler;", "onRegisteredMoreMenuItemClicked", "path", "menuItemId", Performance.EntryName.APP_INFO, "bitmap", "Landroid/graphics/Bitmap;", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "CloseButtonClickHandler", "MoreButtonClickHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class CapsuleHandler {

    /* JADX INFO: compiled from: CapsuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler$CloseButtonClickHandler;", "", "appHost", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "(Lcom/finogeeks/lib/applet/main/host/AppHost;)V", "closeApplet", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class CloseButtonClickHandler {
        private final AppHost appHost;

        public CloseButtonClickHandler(AppHost appHost) {
            Intrinsics.checkParameterIsNotNull(appHost, "appHost");
            this.appHost = appHost;
        }

        public final void closeApplet() {
            this.appHost.Y();
        }
    }

    /* JADX INFO: compiled from: CapsuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/CapsuleHandler$MoreButtonClickHandler;", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "changeDefaultMoreMenuVisibility", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class MoreButtonClickHandler {
        private final Host host;

        public MoreButtonClickHandler(Host host) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            this.host = host;
        }

        public final void changeDefaultMoreMenuVisibility() {
            GameManager gameManagerA0;
            OfflineWebManager b0;
            FinAppInfo c = this.host.getC();
            if (c.isOfflineWeb()) {
                Host host = this.host;
                AppHost appHost = (AppHost) (host instanceof AppHost ? host : null);
                if (appHost == null || (b0 = appHost.getB0()) == null) {
                    return;
                }
                b0.a();
                return;
            }
            if (!c.isGame()) {
                Page pageR = this.host.r();
                b bVar = (b) (pageR instanceof b ? pageR : null);
                if (bVar != null) {
                    bVar.s();
                    return;
                }
                return;
            }
            Host host2 = this.host;
            AppHost appHost2 = (AppHost) (host2 instanceof AppHost ? host2 : null);
            if (appHost2 == null || (gameManagerA0 = appHost2.a0()) == null) {
                return;
            }
            gameManagerA0.a();
        }
    }

    public List<MoreMenuItem> getRegisteredMoreMenuItems(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return null;
    }

    public void onCloseButtonClick(Context context, String appId, CloseButtonClickHandler handler) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
    }

    public void onMoreButtonClick(Context context, String appId, MoreButtonClickHandler handler) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
    }

    public void onRegisteredMoreMenuItemClicked(Context context, String appId, String path, String menuItemId, String appInfo, Bitmap bitmap, IAppletHandler.IAppletCallback callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(menuItemId, "menuItemId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }
}
