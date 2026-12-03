package com.finogeeks.lib.applet.i.g;

import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p012rest.model.Api;
import com.finogeeks.lib.applet.p012rest.model.AppRuntimeDomain;
import com.finogeeks.lib.applet.p012rest.model.CustomData;
import com.finogeeks.lib.applet.p012rest.model.Domain;
import com.finogeeks.lib.applet.p012rest.model.FinStoreApp;
import com.finogeeks.lib.applet.p012rest.model.MenuInfo;
import com.finogeeks.lib.applet.p012rest.model.MenuInfoItem;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.PackageConfig;
import com.finogeeks.lib.applet.p012rest.model.SourceFile;
import com.finogeeks.lib.applet.p012rest.model.WechatLoginInfo;
import com.finogeeks.lib.applet.sdk.model.FetchApi;
import com.finogeeks.lib.applet.sdk.model.FetchAppletInfo;
import com.finogeeks.lib.applet.sdk.model.FetchMenuInfoItem;
import com.finogeeks.lib.applet.sdk.model.FetchPackage;
import com.finogeeks.lib.applet.sdk.model.FetchPackageConfig;
import com.finogeeks.lib.applet.sdk.model.FetchWechatLoginInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchModelUtils.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final FinStoreApp a(FetchAppletInfo fetchAppletInfo) {
        ArrayList arrayList;
        MenuInfo menuInfo;
        ArrayList arrayList2;
        WechatLoginInfo wechatLoginInfo;
        ArrayList arrayList3;
        Intrinsics.checkParameterIsNotNull(fetchAppletInfo, "fetchAppletInfo");
        String appId = fetchAppletInfo.getAppId();
        String appName = fetchAppletInfo.getAppName();
        String appDescription = fetchAppletInfo.getAppDescription();
        String fileMd5 = fetchAppletInfo.getFileMd5();
        String ftpkgUrl = fetchAppletInfo.getFtpkgUrl();
        String ftpkgSha256 = fetchAppletInfo.getFtpkgSha256();
        List<FetchPackage> packages = fetchAppletInfo.getPackages();
        if (packages != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
            for (FetchPackage fetchPackage : packages) {
                arrayList4.add(new Package(fetchPackage.getFileMd5(), fetchPackage.getFileUrl(), fetchPackage.getFilename(), fetchPackage.getFtpkgUrl(), fetchPackage.getFtpkgSha256(), fetchPackage.getIndependent(), fetchPackage.getName(), fetchPackage.getPages(), fetchPackage.getRoot()));
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        FetchPackageConfig packageConfig = fetchAppletInfo.getPackageConfig();
        List listListOf = CollectionsKt.listOf(new SourceFile(null, null, fileMd5, arrayList, packageConfig != null ? new PackageConfig(packageConfig.isLazyLoading(), packageConfig.getEntryPagePath()) : null, ftpkgUrl, ftpkgSha256));
        String versionDescription = fetchAppletInfo.getVersionDescription();
        AppRuntimeDomain appRuntimeDomain = (fetchAppletInfo.getWhiteListDomains() == null && fetchAppletInfo.getBlackListDomains() == null) ? null : new AppRuntimeDomain(null, null, fetchAppletInfo.getWhiteListDomains() != null ? new Domain(fetchAppletInfo.getWhiteListDomains()) : null, fetchAppletInfo.getBlackListDomains() != null ? new Domain(fetchAppletInfo.getBlackListDomains()) : null);
        List<FetchMenuInfoItem> menuInfo2 = fetchAppletInfo.getMenuInfo();
        if (menuInfo2 != null) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(menuInfo2, 10));
            for (FetchMenuInfoItem fetchMenuInfoItem : menuInfo2) {
                arrayList5.add(new MenuInfoItem(fetchMenuInfoItem.getId(), fetchMenuInfoItem.getName(), fetchMenuInfoItem.getImage(), fetchMenuInfoItem.getDarkImage(), fetchMenuInfoItem.isBuiltin()));
            }
            menuInfo = new MenuInfo(arrayList5);
        } else {
            menuInfo = null;
        }
        List<FetchApi> apiInfo = fetchAppletInfo.getApiInfo();
        if (apiInfo != null) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(apiInfo, 10));
            for (FetchApi fetchApi : apiInfo) {
                arrayList6.add(new Api(fetchApi.getApiName(), fetchApi.getUrl()));
            }
            arrayList2 = arrayList6;
        } else {
            arrayList2 = null;
        }
        CustomData customData = new CustomData(appDescription, listListOf, versionDescription, appRuntimeDomain, menuInfo, null, arrayList2);
        String appVersion = fetchAppletInfo.getAppVersion();
        String logo = fetchAppletInfo.getLogo();
        String groupName = fetchAppletInfo.getGroupName();
        Boolean inGrayRelease = fetchAppletInfo.getInGrayRelease();
        FetchWechatLoginInfo wechatLoginInfo2 = fetchAppletInfo.getWechatLoginInfo();
        if (wechatLoginInfo2 != null) {
            String wechatOriginId = wechatLoginInfo2.getWechatOriginId();
            String profileUrl = wechatLoginInfo2.getProfileUrl();
            String phoneUrl = wechatLoginInfo2.getPhoneUrl();
            String paymentUrl = wechatLoginInfo2.getPaymentUrl();
            List<FetchWechatLoginInfo.WeChatLoginInfoExtUrls> extUrls = wechatLoginInfo2.getExtUrls();
            if (extUrls != null) {
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(extUrls, 10));
                for (FetchWechatLoginInfo.WeChatLoginInfoExtUrls weChatLoginInfoExtUrls : extUrls) {
                    arrayList7.add(new WechatLoginInfo.WeChatLoginInfoExtUrls(weChatLoginInfoExtUrls.getFieldName(), weChatLoginInfoExtUrls.getPageUrl()));
                }
                arrayList3 = arrayList7;
            } else {
                arrayList3 = null;
            }
            wechatLoginInfo = new WechatLoginInfo(wechatOriginId, profileUrl, phoneUrl, paymentUrl, arrayList3);
        } else {
            wechatLoginInfo = null;
        }
        return new FinStoreApp(appId, null, appName, null, null, 1, null, null, customData, appVersion, null, logo, null, groupName, inGrayRelease, null, null, wechatLoginInfo, fetchAppletInfo.getAppTag(), null, fetchAppletInfo.getExtInfo(), fetchAppletInfo.getProjectType(), fetchAppletInfo.getPreFetchUrl(), fetchAppletInfo.getBackgroundFetchUrl());
    }

    public static final FetchAppletInfo a(FinApplet finApplet) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        FetchWechatLoginInfo fetchWechatLoginInfo;
        ArrayList arrayList4;
        CustomData customData;
        List<Api> apiInfo;
        CustomData customData2;
        MenuInfo menuInfo;
        List<MenuInfoItem> list;
        CustomData customData3;
        AppRuntimeDomain appRuntimeDomain;
        Domain blacklist;
        CustomData customData4;
        AppRuntimeDomain appRuntimeDomain2;
        Domain whitelist;
        ArrayList arrayList5;
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        FinStoreApp finStoreAppA = a((Map<String, ? extends Object>) finApplet.getInfo());
        String strG = u.g(finApplet.getId());
        String name = finApplet.getName();
        String description = finApplet.getDescription();
        String fileMd5 = finApplet.getFileMd5();
        List<Package> packages = finApplet.getPackages();
        if (packages != null) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
            for (Package r10 : packages) {
                String fileMd6 = r10.getFileMd5();
                String fileUrl = r10.getFileUrl();
                String filename = r10.getFilename();
                Boolean independent = r10.getIndependent();
                String ftpkgUrl = r10.getFtpkgUrl();
                String ftpkgSha256 = r10.getFtpkgSha256();
                String name2 = r10.getName();
                List<String> pages = r10.getPages();
                if (pages != null) {
                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
                    Iterator<T> it = pages.iterator();
                    while (it.hasNext()) {
                        arrayList7.add(u.g((String) it.next()));
                    }
                    arrayList5 = arrayList7;
                } else {
                    arrayList5 = null;
                }
                arrayList6.add(new FetchPackage(fileMd6, fileUrl, filename, ftpkgUrl, ftpkgSha256, independent, name2, arrayList5, r10.getRoot()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        PackageConfig packageConfig = finApplet.getPackageConfig();
        FetchPackageConfig fetchPackageConfig = packageConfig != null ? new FetchPackageConfig(packageConfig.isLazyLoading(), packageConfig.getEntryPagePath()) : null;
        String versionDescription = finApplet.getVersionDescription();
        List<String> domains = (finStoreAppA == null || (customData4 = finStoreAppA.getCustomData()) == null || (appRuntimeDomain2 = customData4.getAppRuntimeDomain()) == null || (whitelist = appRuntimeDomain2.getWhitelist()) == null) ? null : whitelist.getDomains();
        List<String> domains2 = (finStoreAppA == null || (customData3 = finStoreAppA.getCustomData()) == null || (appRuntimeDomain = customData3.getAppRuntimeDomain()) == null || (blacklist = appRuntimeDomain.getBlacklist()) == null) ? null : blacklist.getDomains();
        if (finStoreAppA == null || (customData2 = finStoreAppA.getCustomData()) == null || (menuInfo = customData2.getMenuInfo()) == null || (list = menuInfo.getList()) == null) {
            arrayList2 = null;
        } else {
            ArrayList arrayList8 = new ArrayList();
            for (MenuInfoItem menuInfoItem : list) {
                FetchMenuInfoItem fetchMenuInfoItem = menuInfoItem != null ? new FetchMenuInfoItem(menuInfoItem.getId(), menuInfoItem.getName(), menuInfoItem.getImage(), menuInfoItem.getDarkImage(), menuInfoItem.isBuiltin()) : null;
                if (fetchMenuInfoItem != null) {
                    arrayList8.add(fetchMenuInfoItem);
                }
            }
            arrayList2 = arrayList8;
        }
        if (finStoreAppA == null || (customData = finStoreAppA.getCustomData()) == null || (apiInfo = customData.getApiInfo()) == null) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(apiInfo, 10));
            for (Api api : apiInfo) {
                arrayList3.add(new FetchApi(api.getApiName(), api.getUrl()));
            }
        }
        String version = finApplet.getVersion();
        String icon = finApplet.getIcon();
        String groupName = finApplet.getGroupName();
        Boolean boolValueOf = Boolean.valueOf(finApplet.getInGrayRelease());
        WechatLoginInfo wechatLoginInfo = finApplet.getWechatLoginInfo();
        if (wechatLoginInfo != null) {
            String wechatOriginId = wechatLoginInfo.getWechatOriginId();
            String profileUrl = wechatLoginInfo.getProfileUrl();
            String phoneUrl = wechatLoginInfo.getPhoneUrl();
            String paymentUrl = wechatLoginInfo.getPaymentUrl();
            List<WechatLoginInfo.WeChatLoginInfoExtUrls> extUrls = wechatLoginInfo.getExtUrls();
            if (extUrls != null) {
                ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(extUrls, 10));
                for (Iterator it2 = extUrls.iterator(); it2.hasNext(); it2 = it2) {
                    WechatLoginInfo.WeChatLoginInfoExtUrls weChatLoginInfoExtUrls = (WechatLoginInfo.WeChatLoginInfoExtUrls) it2.next();
                    arrayList9.add(new FetchWechatLoginInfo.WeChatLoginInfoExtUrls(weChatLoginInfoExtUrls.getFieldName(), weChatLoginInfoExtUrls.getPageUrl()));
                }
                arrayList4 = arrayList9;
            } else {
                arrayList4 = null;
            }
            fetchWechatLoginInfo = new FetchWechatLoginInfo(wechatOriginId, profileUrl, phoneUrl, paymentUrl, arrayList4);
        } else {
            fetchWechatLoginInfo = null;
        }
        return new FetchAppletInfo(strG, name, description, fileMd5, arrayList, finApplet.getFtpkgUrl(), finApplet.getFtpkgSha256(), fetchPackageConfig, versionDescription, domains, domains2, arrayList2, arrayList3, version, icon, groupName, boolValueOf, fetchWechatLoginInfo, finApplet.getAppTag(), finStoreAppA != null ? finStoreAppA.getExtInfo() : null, Integer.valueOf(finApplet.getProjectType()), finApplet.getPreFetchUrl(), finApplet.getBackgroundFetchUrl());
    }

    private static final FinStoreApp a(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get(FinApplet.INFO_MAP_KEY_FIN_STORE_APP);
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        try {
            return (FinStoreApp) CommonKt.getGSon().fromJson(str, FinStoreApp.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
