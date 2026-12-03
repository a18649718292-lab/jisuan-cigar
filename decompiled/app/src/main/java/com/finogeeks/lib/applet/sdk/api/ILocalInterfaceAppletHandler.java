package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKey;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchAppletInfo;
import com.finogeeks.lib.applet.sdk.model.FetchFrameworkInfo;
import com.finogeeks.lib.applet.sdk.model.FetchPackage;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: ILocalInterfaceAppletHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH&J8\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH&J&\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH&J&\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH&J&\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH&J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH&¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/ILocalInterfaceAppletHandler;", "", "downloadApplet", "", f.X, "Landroid/content/Context;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/sdk/api/request/LocalInterfaceFinAppletRequest;", "appletInfo", "Lcom/finogeeks/lib/applet/sdk/model/FetchAppletInfo;", "packageInfo", "Lcom/finogeeks/lib/applet/sdk/model/FetchPackage;", "file", "Ljava/io/File;", "callback", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", Performance.EntryName.DOWNLOAD_FRAMEWORK, Performance.EntryName.FRAMEWORK_INFO, "Lcom/finogeeks/lib/applet/sdk/model/FetchFrameworkInfo;", "getAppletInfo", "getFrameworkInfo", "getLatestUserKey", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "Lcom/finogeeks/lib/applet/rest/model/UserCryptoKey;", "navigateToMiniProgram", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ILocalInterfaceAppletHandler {
    void downloadApplet(Context context, LocalInterfaceFinAppletRequest request, FetchAppletInfo appletInfo, FetchPackage packageInfo, File file, FinCallback<String> callback);

    void downloadFramework(Context context, LocalInterfaceFinAppletRequest request, FetchFrameworkInfo frameworkInfo, File file, FinCallback<String> callback);

    void getAppletInfo(Context context, LocalInterfaceFinAppletRequest request, FinCallback<FetchAppletInfo> callback);

    void getFrameworkInfo(Context context, LocalInterfaceFinAppletRequest request, FinCallback<FetchFrameworkInfo> callback);

    void getLatestUserKey(Context context, FinAppInfo finAppInfo, FinCallback<UserCryptoKey> callback);

    void navigateToMiniProgram(Context context, LocalInterfaceFinAppletRequest request, FinCallback<String> callback);
}
