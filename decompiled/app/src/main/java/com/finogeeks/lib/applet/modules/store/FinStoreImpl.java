package com.finogeeks.lib.applet.modules.store;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkManager;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.AppletDownLoadInfo;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.common.LicenseConfigManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.PrivateReporter;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.DecryptInfo;
import com.finogeeks.lib.applet.p012rest.model.EncryptInfo;
import com.finogeeks.lib.applet.p012rest.model.Exp;
import com.finogeeks.lib.applet.p012rest.model.FinStoreApp;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionBatchReq;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionBatchReqListItem;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionBatchResp;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionConfig;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.finogeeks.lib.applet.sync.FinAppInfoManager;
import com.finogeeks.lib.applet.sync.FinAppSyncManager;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import com.finogeeks.lib.applet.utils.s;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001nB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJB\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00190\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J=\u0010'\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001a0&H\u0016¢\u0006\u0004\b'\u0010(J5\u0010+\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020#0&H\u0016¢\u0006\u0004\b+\u0010,JK\u00102\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020#0-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020#0&H\u0002¢\u0006\u0004\b2\u00103JC\u00105\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0-2\u0006\u00104\u001a\u00020/2\u0006\u00101\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020#0&H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00132\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020E8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bF\u0010>\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bK\u0010>\u001a\u0004\bL\u0010MR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020R8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bS\u0010>\u001a\u0004\bT\u0010UR+\u0010_\u001a\u00020W2\u0006\u0010X\u001a\u00020W8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\ba\u0010>\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bf\u0010>\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/finogeeks/lib/applet/modules/store/FinStoreImpl;", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/client/FinStoreConfig;)V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "", "isBatchDownloadApplets", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/model/AppletDownLoadInfo;", "Lkotlin/ParameterName;", "name", "info", "", "callback", "checkFinAppletForUpdate", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;ZLkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "", "appIds", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "downloadApplets", "(Landroid/content/Context;Ljava/util/List;ZLcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "appId", "appType", "getDownloadedApplet", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "offlineAppletPath", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "preloadApplet", "(Landroid/content/Context;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "apiServer", "offlineLibraryPath", "preloadFramework", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "response", "Ljava/io/File;", "localFrameworkStreamFile", "tempDir", "preloadStreamLoadFramework", "(Landroid/content/Context;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/ApiResponse;Ljava/io/File;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "frameworkFile", "preloadZipFramework", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/rest/model/ApiResponse;Ljava/io/File;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "applet", "saveApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "deviceId$delegate", "Lkotlin/Lazy;", "getDeviceId", "()Ljava/lang/String;", "deviceId", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader$delegate", "getFinAppDownloader", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader", "Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;", "finAppInfoManager$delegate", "getFinAppInfoManager", "()Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;", "finAppInfoManager", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "getFinStoreConfig", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "frameworkManager$delegate", "getFrameworkManager", "()Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "frameworkManager", "", "<set-?>", "lastIntervalCheckForUpdatesTime$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "getLastIntervalCheckForUpdatesTime", "()J", "setLastIntervalCheckForUpdatesTime", "(J)V", "lastIntervalCheckForUpdatesTime", "Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager;", "licenseConfigManager$delegate", "getLicenseConfigManager", "()Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager;", "licenseConfigManager", "Lcom/finogeeks/lib/applet/modules/report/PrivateReporter;", "privateReporter$delegate", "getPrivateReporter", "()Lcom/finogeeks/lib/applet/modules/report/PrivateReporter;", "privateReporter", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinStoreImpl implements IFinStore {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "privateReporter", "getPrivateReporter()Lcom/finogeeks/lib/applet/modules/report/PrivateReporter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "finAppInfoManager", "getFinAppInfoManager()Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "finAppDownloader", "getFinAppDownloader()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "frameworkManager", "getFrameworkManager()Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "licenseConfigManager", "getLicenseConfigManager()Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "lastIntervalCheckForUpdatesTime", "getLastIntervalCheckForUpdatesTime()J")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinStoreImpl.class), "deviceId", "getDeviceId()Ljava/lang/String;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Application g;
    private final FinAppConfig h;
    private final FinStoreConfig i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$a */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$b */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    public static final class b extends FinSimpleCallback<File> {
        final /* synthetic */ Package a;
        final /* synthetic */ String b;
        final /* synthetic */ c c;
        final /* synthetic */ CountDownLatch d;
        final /* synthetic */ AtomicBoolean e;

        b(Package r1, FinStoreImpl finStoreImpl, FrameworkInfo frameworkInfo, FinApplet finApplet, String str, c cVar, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean) {
            this.a = r1;
            this.b = str;
            this.c = cVar;
            this.d = countDownLatch;
            this.e = atomicBoolean;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FLog.d$default("FinStoreImpl", "checkFinAppletForUpdate downloadSubpackage onError " + this.b + ", " + this.a + ", " + i + ", " + str, null, 4, null);
            this.e.set(true);
            this.d.countDown();
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("FinStoreImpl", "checkFinAppletForUpdate downloadSubpackage onSuccess " + this.b + ", " + this.a, null, 4, null);
            this.c.a(null);
            this.d.countDown();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$c */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ FinApplet c;
        final /* synthetic */ FinApplet d;
        final /* synthetic */ FrameworkInfo e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinApplet finApplet, FinApplet finApplet2, FrameworkInfo frameworkInfo, String str) {
            super(1);
            this.c = finApplet;
            this.d = finApplet2;
            this.e = frameworkInfo;
            this.f = str;
        }

        public final void a(String str) {
            FinApplet finApplet = this.c;
            if (finApplet == null) {
                this.d.setTimeLastUsed(System.currentTimeMillis());
                this.d.setPath(str);
                this.d.setFrameworkInfo(this.e);
                FinStoreImpl.this.a(this.d);
                return;
            }
            finApplet.setRequestType(this.d.getRequestType());
            this.c.setId(this.f);
            this.c.setDescription(this.d.getDescription());
            this.c.setCoreDescription(this.d.getCoreDescription());
            this.c.setAppletType(this.d.getAppletType());
            this.c.setDeveloper(this.d.getDeveloper());
            this.c.setDeveloperStatus(this.d.getDeveloperStatus());
            this.c.setIcon(this.d.getIcon());
            this.c.setInfo(this.d.getInfo());
            this.c.setName(this.d.getName());
            this.c.setThumbnail(this.d.getThumbnail());
            this.c.setTimeLastUsed(this.d.getTimeLastUsed());
            this.c.setUrl(this.d.getUrl());
            this.c.setTimeLastUsed(System.currentTimeMillis());
            this.c.setVersion(this.d.getVersion());
            this.c.setVersionDescription(this.d.getVersionDescription());
            this.c.setSequence(this.d.getSequence());
            this.c.setFileMd5(u.g(this.d.getFileMd5()));
            this.c.setApiUrl(this.d.getApiUrl());
            this.c.setInGrayRelease(this.d.getInGrayRelease());
            this.c.setPath(str);
            this.c.setNeedCrt(this.d.isNeedCrt());
            this.c.setPackages(this.d.getPackages());
            this.c.setCreatedBy(this.d.getCreatedBy());
            this.c.setCreatedTime(this.d.getCreatedTime());
            this.c.setWechatLoginInfo(this.d.getWechatLoginInfo());
            this.c.setAppTag(this.d.getAppTag());
            this.c.setPrivacySettingType(this.d.getPrivacySettingType());
            this.c.setPackageConfig(this.d.getPackageConfig());
            this.c.setExtraData(this.d.getExtraData());
            this.c.setFtpkgSha256(this.d.getFtpkgSha256());
            this.c.setFtpkgUrl(this.d.getFtpkgUrl());
            this.c.setPreFetchUrl(this.d.getPreFetchUrl());
            this.c.setBackgroundFetchUrl(this.d.getBackgroundFetchUrl());
            this.c.setFrameworkInfo(this.e);
            FinStoreImpl.this.a(this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$d */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    public static final class d extends FinSimpleCallback<File> {
        final /* synthetic */ String a;
        final /* synthetic */ c b;
        final /* synthetic */ Function1 c;

        d(String str, c cVar, Function1 function1) {
            this.a = str;
            this.b = cVar;
            this.c = function1;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FLog.d$default("FinStoreImpl", "checkFinAppletForUpdate downloadApplet " + this.a + ", " + i + ", " + str, null, 4, null);
            Function1 function1 = this.c;
            String appId = this.a;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            function1.invoke(new AppletDownLoadInfo(appId, false, true));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("FinStoreImpl", "checkFinAppletForUpdate downloadApplet onSuccess " + this.a, null, 4, null);
            this.b.a(result.getAbsolutePath());
            Function1 function1 = this.c;
            String appId = this.a;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            function1.invoke(new AppletDownLoadInfo(appId, true, true));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$e */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class e extends Lambda implements Function0<String> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new DeviceManager(FinStoreImpl.this.getG()).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$f */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class f implements com.finogeeks.lib.applet.f.e.d<ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>>> {
        final /* synthetic */ String b;
        final /* synthetic */ h c;
        final /* synthetic */ FinSimpleCallback d;
        final /* synthetic */ Context e;
        final /* synthetic */ FinSimpleCallback f;
        final /* synthetic */ Context g;

        public f(String str, h hVar, FinSimpleCallback finSimpleCallback, Context context, FinSimpleCallback finSimpleCallback2, Context context2) {
            this.b = str;
            this.c = hVar;
            this.d = finSimpleCallback;
            this.e = context;
            this.f = finSimpleCallback2;
            this.g = context2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            FLog.e$default("FinStoreImpl", "downloadApplets " + t.getLocalizedMessage(), null, 4, null);
            this.f.onError(Error.ErrorCodeGetAppletsInfoFailed, u.a(ContextKt.getLocalResString(this.g, R.string.fin_applet_error_code_get_applets_info_failed, new Object[0]), null, 1, null));
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.EncryptInfo<com.finogeeks.lib.applet.rest.model.GrayAppletVersionBatchResp>>");
                }
                EncryptInfo<GrayAppletVersionBatchResp> data = apiResponseA.getData();
                DecryptInfo<GrayAppletVersionBatchResp> decryptInfo = data != null ? data.decryptInfo(FinStoreImpl.this.getI().getSdkSecret(), GrayAppletVersionBatchResp.class) : null;
                if (Intrinsics.areEqual(decryptInfo != null ? decryptInfo.getUuid() : null, this.b)) {
                    this.c.a(decryptInfo.getData());
                    return;
                } else {
                    this.d.onError(Error.ErrorCodeDataDecryptFailure, ContextKt.getLocalResString(this.e, R.string.fin_applet_data_decrypt_failure, new Object[0]));
                    FLog.e$default("FinStoreImpl", "downloadApplets uuid校验失败", null, 4, null);
                    return;
                }
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            FLog.e$default("FinStoreImpl", "downloadApplets " + new Throwable(errorMsg).getLocalizedMessage(), null, 4, null);
            if (apiErrorConvert != null) {
                this.f.onError(apiErrorConvert.getErrorLocalCode(this.g), apiErrorConvert.getErrorMsg(this.g));
            } else {
                this.f.onError(Error.ErrorCodeGetAppletsInfoFailed, u.a(ContextKt.getLocalResString(this.g, R.string.fin_applet_error_code_get_applets_info_failed, new Object[0]), null, 1, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$g */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class g implements com.finogeeks.lib.applet.f.e.d<ApiResponse<GrayAppletVersionBatchResp>> {
        final /* synthetic */ h a;
        final /* synthetic */ FinSimpleCallback b;
        final /* synthetic */ Context c;

        public g(h hVar, FinSimpleCallback finSimpleCallback, Context context) {
            this.a = hVar;
            this.b = finSimpleCallback;
            this.c = context;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<GrayAppletVersionBatchResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            FLog.e$default("FinStoreImpl", "downloadApplets " + t.getLocalizedMessage(), null, 4, null);
            this.b.onError(Error.ErrorCodeGetAppletsInfoFailed, u.a(ContextKt.getLocalResString(this.c, R.string.fin_applet_error_code_get_applets_info_failed, new Object[0]), null, 1, null));
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<GrayAppletVersionBatchResp>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<GrayAppletVersionBatchResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<GrayAppletVersionBatchResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.GrayAppletVersionBatchResp>");
                }
                this.a.a(apiResponseA.getData());
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            FLog.e$default("FinStoreImpl", "downloadApplets " + new Throwable(errorMsg).getLocalizedMessage(), null, 4, null);
            if (apiErrorConvert != null) {
                this.b.onError(apiErrorConvert.getErrorLocalCode(this.c), apiErrorConvert.getErrorMsg(this.c));
            } else {
                this.b.onError(Error.ErrorCodeGetAppletsInfoFailed, u.a(ContextKt.getLocalResString(this.c, R.string.fin_applet_error_code_get_applets_info_failed, new Object[0]), null, 1, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$h */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"handleAppletsInfo", "", "resp", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchResp;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function1<GrayAppletVersionBatchResp, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ FinSimpleCallback e;
        final /* synthetic */ boolean f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$h$a */
        /* JADX INFO: compiled from: FinStoreImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/modules/store/FinStoreImpl;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinStoreImpl>, Unit> {
            final /* synthetic */ GrayAppletVersionBatchResp c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinStoreImpl.kt */
            static final class C0183a extends Lambda implements Function1<AppletDownLoadInfo, Unit> {
                final /* synthetic */ List b;
                final /* synthetic */ CountDownLatch c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0183a(a aVar, List list, CountDownLatch countDownLatch) {
                    super(1);
                    this.b = list;
                    this.c = countDownLatch;
                }

                public final void a(AppletDownLoadInfo info) {
                    Intrinsics.checkParameterIsNotNull(info, "info");
                    this.b.add(info);
                    this.c.countDown();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AppletDownLoadInfo appletDownLoadInfo) {
                    a(appletDownLoadInfo);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(GrayAppletVersionBatchResp grayAppletVersionBatchResp) {
                super(1);
                this.c = grayAppletVersionBatchResp;
            }

            public final void a(com.finogeeks.lib.applet.modules.ext.b<FinStoreImpl> receiver) {
                ArrayList arrayList;
                List<FinStoreApp> succDataList;
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                GrayAppletVersionBatchResp grayAppletVersionBatchResp = this.c;
                if (grayAppletVersionBatchResp == null || (succDataList = grayAppletVersionBatchResp.getSuccDataList()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(succDataList, 10));
                    for (FinStoreApp finStoreApp : succDataList) {
                        com.finogeeks.lib.applet.d.filestore.b bVarB = FinStoreImpl.this.i().b();
                        h hVar = h.this;
                        arrayList.add(finStoreApp.toFinApplet(null, null, bVarB, hVar.c, hVar.d, null, (64 & 64) != 0 ? null : null));
                    }
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    FLog.d$default("FinStoreImpl", "downloadApplets can not find any finApplet", null, 4, null);
                    h.this.e.onSuccess(CollectionsKt.emptyList());
                    return;
                }
                List infoList = Collections.synchronizedList(new ArrayList());
                int size = arrayList.size();
                CountDownLatch countDownLatch = new CountDownLatch(size);
                FLog.d$default("FinStoreImpl", "downloadApplets countDownLatch count = " + size, null, 4, null);
                int i = 0;
                for (Object obj : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    FinApplet finApplet = (FinApplet) obj;
                    FLog.d$default("FinStoreImpl", "checkFinAppletForUpdate index=" + i + "  appId=" + finApplet.getId() + " + isBatchDownloadApplets = " + h.this.f, null, 4, null);
                    h hVar2 = h.this;
                    FinStoreImpl.this.a(finApplet, hVar2.f, new C0183a(this, infoList, countDownLatch));
                    i = i2;
                }
                try {
                    countDownLatch.await();
                    FLog.d$default("FinStoreImpl", "callback infoList succeesful", null, 4, null);
                    FinSimpleCallback finSimpleCallback = h.this.e;
                    Intrinsics.checkExpressionValueIsNotNull(infoList, "infoList");
                    finSimpleCallback.onSuccess(infoList);
                } catch (Exception e) {
                    e.printStackTrace();
                    FinSimpleCallback finSimpleCallback2 = h.this.e;
                    Intrinsics.checkExpressionValueIsNotNull(infoList, "infoList");
                    finSimpleCallback2.onSuccess(infoList);
                    FLog.d$default("FinStoreImpl", "downloadApplets packages infoList=" + infoList + " error = " + e.getMessage(), null, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinStoreImpl> bVar) {
                a(bVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, String str2, FinSimpleCallback finSimpleCallback, boolean z) {
            super(1);
            this.c = str;
            this.d = str2;
            this.e = finSimpleCallback;
            this.f = z;
        }

        public final void a(GrayAppletVersionBatchResp grayAppletVersionBatchResp) {
            com.finogeeks.lib.applet.modules.ext.d.a(FinStoreImpl.this, null, new a(grayAppletVersionBatchResp), 1, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GrayAppletVersionBatchResp grayAppletVersionBatchResp) {
            a(grayAppletVersionBatchResp);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$i */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class i extends Lambda implements Function0<FinAppDownloader> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppDownloader invoke() {
            return new FinAppDownloader(FinStoreImpl.this.getG(), FinStoreImpl.this.getH(), FinStoreImpl.this.getI());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$j */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class j extends Lambda implements Function0<FinAppInfoManager> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppInfoManager invoke() {
            return new FinAppInfoManager(FinStoreImpl.this.getG(), FinStoreImpl.this.getH(), FinStoreImpl.this.getI());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$k */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class k extends Lambda implements Function0<FrameworkManager> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameworkManager invoke() {
            return new FrameworkManager(FinStoreImpl.this.getG(), FinStoreImpl.this.getH(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$l */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class l extends Lambda implements Function0<LicenseConfigManager> {
        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LicenseConfigManager invoke() {
            return new LicenseConfigManager(FinStoreImpl.this.getG(), FinStoreImpl.this.getI());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/store/FinStoreImpl$preloadApplet$2", "Lcom/finogeeks/lib/applet/utils/UnZipCallback;", "onFailure", "", "info", "", "onSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class m implements i1 {
        final /* synthetic */ String b;
        final /* synthetic */ FrameworkInfo c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Context f;
        final /* synthetic */ FinCallback g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$a */
        /* JADX INFO: compiled from: FinStoreImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/store/FinStoreImpl$preloadApplet$2$onSuccess$1", "Lcom/finogeeks/lib/applet/utils/UnZipCallback;", "onFailure", "", "info", "", "onSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a implements i1 {
            final /* synthetic */ String b;
            final /* synthetic */ FinApplet c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinStoreImpl.kt */
            public static final class C0184a implements i1 {
                final /* synthetic */ Package a;
                final /* synthetic */ d b;
                final /* synthetic */ File c;

                C0184a(Package r1, a aVar, boolean z, d dVar, File file) {
                    this.a = r1;
                    this.b = dVar;
                    this.c = file;
                }

                @Override // com.finogeeks.lib.applet.utils.i1
                public void onFailure(String str) {
                    this.b.invoke2();
                }

                @Override // com.finogeeks.lib.applet.utils.i1
                public void onSuccess() throws IOException {
                    new File(this.c, c1.a(this.a, false)).createNewFile();
                    this.b.invoke2();
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$a$b */
            /* JADX INFO: compiled from: FinStoreImpl.kt */
            static final class b extends Lambda implements Function1<Boolean, Unit> {
                b() {
                    super(1);
                }

                public final void a(boolean z) {
                    a aVar = a.this;
                    FinStoreImpl.this.a(aVar.c);
                    FinAppSyncManager.a aVar2 = FinAppSyncManager.a;
                    a aVar3 = a.this;
                    m mVar = m.this;
                    Context context = mVar.f;
                    String str = mVar.e;
                    String str2 = mVar.d;
                    String strG = u.g(aVar3.c.getVersion());
                    String strG2 = u.g(a.this.c.getFileMd5());
                    String strG3 = u.g(a.this.c.getFtpkgSha256());
                    String finAppStoreName = a.this.d;
                    Intrinsics.checkExpressionValueIsNotNull(finAppStoreName, "finAppStoreName");
                    aVar2.a(context, str, str2, strG, strG2, strG3, finAppStoreName, a.this.e, z);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    a(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$a$c */
            /* JADX INFO: compiled from: FinStoreImpl.kt */
            public static final class c implements i1 {
                final /* synthetic */ String b;
                final /* synthetic */ b c;

                c(String str, b bVar) {
                    this.b = str;
                    this.c = bVar;
                }

                @Override // com.finogeeks.lib.applet.utils.i1
                public void onFailure(String str) {
                    s.b(m.this.b);
                    m.this.g.onError(Error.ErrorCodeOfflineAppUnZipError, str);
                }

                @Override // com.finogeeks.lib.applet.utils.i1
                public void onSuccess() {
                    FLog.d$default("FinStoreImpl", "unzip applet onSuccess", null, 4, null);
                    a.this.c.setPath(this.b);
                    this.c.a(false);
                    m.this.g.onSuccess("");
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$a$d */
            /* JADX INFO: compiled from: FinStoreImpl.kt */
            static final class d extends Lambda implements Function0<Unit> {
                final /* synthetic */ Ref.IntRef c;
                final /* synthetic */ b d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(Ref.IntRef intRef, b bVar) {
                    super(0);
                    this.c = intRef;
                    this.d = bVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Ref.IntRef intRef = this.c;
                    intRef.element--;
                    if (intRef.element == 0) {
                        FLog.d$default("FinStoreImpl", "unzip subpackages success", null, 4, null);
                        this.d.a(true);
                        m.this.g.onSuccess("");
                    }
                }
            }

            a(String str, FinApplet finApplet, String str2, String str3, String str4) {
                this.b = str;
                this.c = finApplet;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            @Override // com.finogeeks.lib.applet.utils.i1
            public void onFailure(String info) {
                s.b(m.this.b);
                m mVar = m.this;
                mVar.g.onError(Error.ErrorCodeOfflineAppUnZipError, u.a(ContextKt.getLocalResString(mVar.f, R.string.fin_applet_offline_app_unzip_failed, new Object[0]), null, 1, null));
            }

            @Override // com.finogeeks.lib.applet.utils.i1
            public void onSuccess() throws Throwable {
                File it;
                FLog.d$default("FinStoreImpl", "unzip appletzip success", null, 4, null);
                File[] fileArrListFiles = new File(this.b).listFiles();
                if (fileArrListFiles == null) {
                    it = null;
                    break;
                }
                int length = fileArrListFiles.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        it = null;
                        break;
                    }
                    it = fileArrListFiles[i];
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    String name = it.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
                    if (StringsKt.contains$default((CharSequence) name, (CharSequence) "ftpkg", false, 2, (Object) null)) {
                        break;
                    } else {
                        i++;
                    }
                }
                boolean z = it != null;
                if (!z) {
                    this.c.setFtpkgUrl(null);
                    this.c.setFtpkgSha256(null);
                    for (Package r4 : this.c.getPackages()) {
                        r4.setFtpkgUrl(null);
                        r4.setFtpkgSha256(null);
                    }
                }
                b bVar = new b();
                List<Package> packages = this.c.getPackages();
                if (packages == null || packages.isEmpty()) {
                    FinAppDownloader finAppDownloaderG = FinStoreImpl.this.g();
                    String archivePath = this.f;
                    Intrinsics.checkExpressionValueIsNotNull(archivePath, "archivePath");
                    String strA = s.a(m.this.e, Boolean.valueOf(z));
                    Intrinsics.checkExpressionValueIsNotNull(strA, "FileUtil.buildAppletArch…Name(appId, isStreamLoad)");
                    String strA2 = finAppDownloaderG.a(archivePath, strA);
                    s.b(new File(this.b, z ? "app.ftpkg.z" : "app.zip").getAbsolutePath(), strA2);
                    m mVar = m.this;
                    File fileB = c1.b(mVar.f, this.d, this.e, mVar.e);
                    Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo…                        )");
                    String absolutePath = fileB.getAbsolutePath();
                    s.b(absolutePath);
                    if (!z) {
                        l1.a(strA2, absolutePath, (24 & 4) != 0 ? null : m.this.h, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new c(strA2, bVar));
                        return;
                    }
                    m mVar2 = m.this;
                    File streamPackageFile = c1.c(mVar2.f, FinStoreImpl.this.getI().getStoreName(), this.e, m.this.e);
                    FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
                    Intrinsics.checkExpressionValueIsNotNull(streamPackageFile, "streamPackageFile");
                    if (finClipSDKCoreManagerB.makeDecompress(strA2, streamPackageFile.getAbsolutePath()) != 0) {
                        s.b(m.this.b);
                        m mVar3 = m.this;
                        mVar3.g.onError(Error.ErrorCodeOfflineAppUnZipError, mVar3.f.getString(R.string.fin_applet_unzip_failed));
                        return;
                    } else {
                        FLog.d$default("FinStoreImpl", "unzip ftpkg applet onSuccess", null, 4, null);
                        this.c.setPath(strA2);
                        bVar.a(false);
                        m.this.g.onSuccess("");
                        return;
                    }
                }
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = this.c.getPackages().size();
                d dVar = new d(intRef, bVar);
                m mVar4 = m.this;
                File sourceDir = c1.b(mVar4.f, this.d, this.e, mVar4.e);
                List<Package> packages2 = this.c.getPackages();
                Intrinsics.checkExpressionValueIsNotNull(packages2, "finApplet.packages");
                for (Package pack : packages2) {
                    if (z) {
                        String str = this.f + g4.n + pack.getName() + ".ftpkg.z";
                        s.b(this.b + g4.n + pack.getName() + ".ftpkg.z", str);
                        m mVar5 = m.this;
                        File unzipFile = c1.b(mVar5.f, this.d, this.e, mVar5.e, pack.getName());
                        FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
                        Intrinsics.checkExpressionValueIsNotNull(unzipFile, "unzipFile");
                        if (finClipSDKCoreManagerA.makeDecompress(str, unzipFile.getAbsolutePath()) == 0) {
                            m mVar6 = m.this;
                            c1.a(mVar6.f, this.d, this.e, mVar6.e, pack);
                        } else {
                            unzipFile.delete();
                        }
                        dVar.invoke2();
                    } else {
                        String str2 = this.f + g4.n + pack.getFilename();
                        s.b(this.b + g4.n + pack.getFilename(), str2);
                        Intrinsics.checkExpressionValueIsNotNull(sourceDir, "sourceDir");
                        String absolutePath2 = sourceDir.getAbsolutePath();
                        String str3 = m.this.h;
                        PackageManager.a aVar = PackageManager.l;
                        Intrinsics.checkExpressionValueIsNotNull(pack, "pack");
                        l1.a(str2, absolutePath2, (24 & 4) != 0 ? null : str3, (24 & 8) != 0 ? null : MapsKt.mapOf(TuplesKt.to("__subPackageConfig.json", aVar.b(pack)), TuplesKt.to("appservice.app.js", PackageManager.l.a(pack))), (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new C0184a(pack, this, z, dVar, sourceDir));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$m$b */
        /* JADX INFO: compiled from: FinStoreImpl.kt */
        public static final class b extends TypeToken<ApiResponse<FinStoreApp>> {
            b() {
            }
        }

        m(String str, FrameworkInfo frameworkInfo, String str2, String str3, Context context, FinCallback finCallback, String str4) {
            this.b = str;
            this.c = frameworkInfo;
            this.d = str2;
            this.e = str3;
            this.f = context;
            this.g = finCallback;
            this.h = str4;
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onFailure(String info) {
            s.b(this.b);
            this.g.onError(Error.ErrorCodeOfflineAppUnZipError, u.a(ContextKt.getLocalResString(this.f, R.string.fin_applet_offline_app_unzip_failed, new Object[0]), null, 1, null));
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onSuccess() {
            FLog.d$default("FinStoreImpl", "unzip success", null, 4, null);
            File file = new File(this.b, "miniprogram.json");
            File file2 = new File(this.b, "miniprogram.zip");
            ApiResponse apiResponse = (ApiResponse) CommonKt.getGSon().fromJson(s.e(file), new b().getType());
            StringBuilder sb = new StringBuilder("appletInfo:");
            Object data = apiResponse.getData();
            if (data == null) {
                Intrinsics.throwNpe();
            }
            sb.append(((FinStoreApp) data).getAppId());
            FLog.d$default("FinStoreImpl", sb.toString(), null, 4, null);
            FinApplet finApplet = ((FinStoreApp) apiResponse.getData()).toFinApplet(null, this.c, FinStoreImpl.this.i().b(), this.d, FinStoreImpl.this.getI().getApiServer(), null, apiResponse.getHashcode());
            finApplet.setHashcode(apiResponse.getHashcode());
            String storeName = FinStoreImpl.this.getI().getStoreName();
            String version = this.c.getVersion();
            String strB = c1.b(FinStoreImpl.this.getG(), storeName, this.e, this.d, finApplet.getVersion(), finApplet.getFileMd5());
            File file3 = new File(strB);
            if (!file3.exists()) {
                try {
                    file3.mkdirs();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String str = this.b + "/miniprogram";
            l1.a(file2.getPath(), str, (24 & 4) != 0 ? null : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new a(str, finApplet, storeName, version, strB));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$n */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/modules/store/FinStoreImpl$preloadFramework$1", "Lcom/finogeeks/lib/applet/utils/UnZipCallback;", "onFailure", "", "info", "", "onSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class n implements i1 {
        final /* synthetic */ String b;
        final /* synthetic */ Context c;
        final /* synthetic */ String d;
        final /* synthetic */ FinCallback e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$n$a */
        /* JADX INFO: compiled from: FinStoreImpl.kt */
        static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ boolean c;
            final /* synthetic */ ApiResponse d;
            final /* synthetic */ File e;
            final /* synthetic */ File f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(boolean z, ApiResponse apiResponse, File file, File file2) {
                super(1);
                this.c = z;
                this.d = apiResponse;
                this.e = file;
                this.f = file2;
            }

            public final void a(boolean z) throws Throwable {
                FLog.d$default("FinStoreImpl", "needUpdate:" + z, null, 4, null);
                if (!z) {
                    s.b(n.this.b);
                    n.this.e.onSuccess(this.d.getData());
                } else if (this.c) {
                    n nVar = n.this;
                    FinStoreImpl finStoreImpl = FinStoreImpl.this;
                    Context context = nVar.c;
                    String str = nVar.d;
                    ApiResponse frameworkInfo = this.d;
                    Intrinsics.checkExpressionValueIsNotNull(frameworkInfo, "frameworkInfo");
                    File file = this.e;
                    String tempDir = n.this.b;
                    Intrinsics.checkExpressionValueIsNotNull(tempDir, "tempDir");
                    finStoreImpl.a(context, str, (ApiResponse<FrameworkInfo>) frameworkInfo, file, tempDir, (FinCallback<FrameworkInfo>) n.this.e);
                } else {
                    n nVar2 = n.this;
                    FinStoreImpl finStoreImpl2 = FinStoreImpl.this;
                    Context context2 = nVar2.c;
                    ApiResponse frameworkInfo2 = this.d;
                    Intrinsics.checkExpressionValueIsNotNull(frameworkInfo2, "frameworkInfo");
                    File file2 = this.f;
                    String tempDir2 = n.this.b;
                    Intrinsics.checkExpressionValueIsNotNull(tempDir2, "tempDir");
                    finStoreImpl2.a(context2, (ApiResponse<FrameworkInfo>) frameworkInfo2, file2, tempDir2, (FinCallback<FrameworkInfo>) n.this.e);
                }
                FrameworkUtils frameworkUtils = FrameworkUtils.a;
                n nVar3 = n.this;
                Context context3 = nVar3.c;
                String storeName = FinStoreImpl.this.getI().getStoreName();
                Intrinsics.checkExpressionValueIsNotNull(storeName, "finStoreConfig.storeName");
                frameworkUtils.a(context3, storeName, (FrameworkInfo) this.d.getData());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws Throwable {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$n$b */
        /* JADX INFO: compiled from: FinStoreImpl.kt */
        public static final class b extends TypeToken<ApiResponse<FrameworkInfo>> {
            b() {
            }
        }

        n(String str, Context context, String str2, FinCallback finCallback) {
            this.b = str;
            this.c = context;
            this.d = str2;
            this.e = finCallback;
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onFailure(String info) {
            s.b(this.b);
            this.e.onError(Error.ErrorCodeOfflineFrameworkUnZipError, info);
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onSuccess() {
            FLog.d$default("FinStoreImpl", "unzip success", null, 4, null);
            try {
                ApiResponse apiResponse = (ApiResponse) CommonKt.getGSon().fromJson(s.e(new File(this.b, "framework.json")), new b().getType());
                File file = new File(this.b, "framework.zip");
                File file2 = new File(this.b, "framework.ftpkg.z");
                boolean zExists = file2.exists();
                if (!zExists) {
                    FrameworkInfo frameworkInfo = (FrameworkInfo) apiResponse.getData();
                    if (frameworkInfo != null) {
                        frameworkInfo.setFtpkgUrl(null);
                    }
                    FrameworkInfo frameworkInfo2 = (FrameworkInfo) apiResponse.getData();
                    if (frameworkInfo2 != null) {
                        frameworkInfo2.setFtpkgSha256(null);
                    }
                }
                StringBuilder sb = new StringBuilder("framework version:");
                Object data = apiResponse.getData();
                if (data == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(((FrameworkInfo) data).getVersion());
                FLog.d$default("FinStoreImpl", sb.toString(), null, 4, null);
                FinStoreImpl.this.c().a(FinStoreImpl.this.getI(), (FrameworkInfo) apiResponse.getData(), zExists, false, (Function1<? super Boolean, Unit>) new a(zExists, apiResponse, file2, file));
            } catch (Exception e) {
                FLog.e("FinStoreImpl", "preloadFramework", e);
                s.b(this.b);
                this.e.onError(Error.ErrorCodeUnknown, ContextKt.getLocalResString(FinStoreImpl.this.getG(), R.string.fin_applet_error_code_unknown, new Object[0]));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$o */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    public static final class o implements FrameworkUtils.a {
        final /* synthetic */ String a;
        final /* synthetic */ FinCallback b;
        final /* synthetic */ ApiResponse c;
        final /* synthetic */ Context d;

        o(String str, FinCallback finCallback, ApiResponse apiResponse, Context context) {
            this.a = str;
            this.b = finCallback;
            this.c = apiResponse;
            this.d = context;
        }

        @Override // com.finogeeks.lib.applet.i.framework.FrameworkUtils.a
        public void onFailure() {
            FLog.e$default("FinStoreImpl", "unzip framework fail", null, 4, null);
            s.b(this.a);
            this.b.onError(Error.ErrorCodeOfflineFrameworkUnZipError, ContextKt.getLocalResString(this.d, R.string.fin_applet_offline_framework_unzip_failed, new Object[0]));
        }

        @Override // com.finogeeks.lib.applet.i.framework.FrameworkUtils.a
        public void onSuccess() {
            FLog.d$default("FinStoreImpl", "unzip framework success", null, 4, null);
            s.b(this.a);
            this.b.onSuccess(this.c.getData());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.store.a$p */
    /* JADX INFO: compiled from: FinStoreImpl.kt */
    static final class p extends Lambda implements Function0<PrivateReporter> {
        p() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PrivateReporter invoke() {
            return new PrivateReporter(FinStoreImpl.this.getG(), FinStoreImpl.this.getH(), FinStoreImpl.this);
        }
    }

    static {
        new a(null);
    }

    public FinStoreImpl(Application application, FinAppConfig finAppConfig, FinStoreConfig finStoreConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        this.g = application;
        this.h = finAppConfig;
        this.i = finStoreConfig;
        this.a = LazyKt.lazy(new p());
        this.b = LazyKt.lazy(new j());
        this.c = LazyKt.lazy(new i());
        this.d = LazyKt.lazy(new k());
        this.e = LazyKt.lazy(new l());
        new PrefDelegate(getG(), getI().getApiServer() + "_lastIntervalCheckForUpdatesTime", 0L, null, 8, null);
        this.f = LazyKt.lazy(new e());
        h().a();
    }

    private final String j() {
        Lazy lazy = this.f;
        KProperty kProperty = j[6];
        return (String) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public LicenseConfigManager a() {
        Lazy lazy = this.e;
        KProperty kProperty = j[4];
        return (LicenseConfigManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    /* JADX INFO: renamed from: b, reason: from getter */
    public FinStoreConfig getI() {
        return this.i;
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public FrameworkManager c() {
        Lazy lazy = this.d;
        KProperty kProperty = j[3];
        return (FrameworkManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    /* JADX INFO: renamed from: d, reason: from getter */
    public FinAppConfig getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public FinAppInfoManager e() {
        Lazy lazy = this.b;
        KProperty kProperty = j[1];
        return (FinAppInfoManager) lazy.getValue();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public Application getG() {
        return this.g;
    }

    public FinAppDownloader g() {
        Lazy lazy = this.c;
        KProperty kProperty = j[2];
        return (FinAppDownloader) lazy.getValue();
    }

    public PrivateReporter h() {
        Lazy lazy = this.a;
        KProperty kProperty = j[0];
        return (PrivateReporter) lazy.getValue();
    }

    public StoreManager i() {
        return StoreManager.n.a(getG(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinApplet finApplet) {
        i().b().b(finApplet);
        if (Intrinsics.areEqual(finApplet.getAppletType(), "release")) {
            com.finogeeks.lib.applet.d.filestore.n nVarE = i().e();
            String userId = getH().getUserId();
            Intrinsics.checkExpressionValueIsNotNull(userId, "finAppConfig.userId");
            nVarE.a(finApplet, userId);
        }
    }

    private final FinApplet a(String str, String str2) {
        return g().b(str, str2);
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public void a(Context context, String apiServer, String offlineLibraryPath, FinCallback<FrameworkInfo> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(offlineLibraryPath, "offlineLibraryPath");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FrameworkUtils frameworkUtils = FrameworkUtils.a;
        String storeName = getI().getStoreName();
        Intrinsics.checkExpressionValueIsNotNull(storeName, "finStoreConfig.storeName");
        FrameworkInfo frameworkInfoA = frameworkUtils.a(context, storeName);
        if (frameworkInfoA != null && c1.p(context, getI().getStoreName(), frameworkInfoA.getVersion())) {
            callback.onSuccess(frameworkInfoA);
            return;
        }
        File file = new File(offlineLibraryPath);
        if (!file.exists()) {
            FLog.e$default("FinStoreImpl", "preloadFramework zip path don't exist", null, 4, null);
            callback.onError(Error.ErrorCodePreloadFrameworkFileNotExist, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_preload_framework_file_not_exist, new Object[0]));
            return;
        }
        File file2 = new File(context.getCacheDir(), "offline");
        if (file2.exists()) {
            s.b(file2.getAbsolutePath());
        }
        String absolutePath = new File(file2, StringsKt.replace$default(FilesKt.getNameWithoutExtension(file), ".", "_", false, 4, (Object) null)).getAbsolutePath();
        FLog.d$default("FinStoreImpl", "preloadFramework," + offlineLibraryPath + ',' + absolutePath, null, 4, null);
        l1.a(offlineLibraryPath, absolutePath, (24 & 4) != 0 ? null : b0.a("miniprogramframework"), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new n(absolutePath, context, apiServer, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, String str, ApiResponse<FrameworkInfo> apiResponse, File file, String str2, FinCallback<FrameworkInfo> finCallback) throws Throwable {
        FrameworkInfo data = apiResponse.getData();
        if (data == null) {
            finCallback.onError(Error.ErrorCodeOfflineFrameworkUnZipError, ContextKt.getLocalResString(context, R.string.fin_applet_offline_framework_unzip_failed, new Object[0]));
            return;
        }
        String storeName = b0.a(str);
        String version = data.getVersion();
        File streamLoadFrameworkFile = c1.n(context, storeName, version);
        File archiveFile = c1.a((Context) getG(), getI().getStoreName(), data.getVersion(), Integer.valueOf(data.getSequence()), (Boolean) true);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(archiveFile, "archiveFile");
        s.b(absolutePath, archiveFile.getAbsolutePath());
        FLog.d$default("FinStoreImpl", "copy ftpkg framework:" + archiveFile.getAbsolutePath(), null, 4, null);
        FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
        String absolutePath2 = archiveFile.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(streamLoadFrameworkFile, "streamLoadFrameworkFile");
        finClipSDKCoreManagerA.makeDecompress(absolutePath2, streamLoadFrameworkFile.getAbsolutePath());
        s.b(str2);
        long length = streamLoadFrameworkFile.length();
        if (length <= 0) {
            FLog.e$default("FinStoreImpl", "preloadStreamLoadFramework unzip fail, length:" + length, null, 4, null);
            finCallback.onError(Error.ErrorCodeOfflineFrameworkUnZipError, ContextKt.getLocalResString(context, R.string.fin_applet_offline_framework_unzip_failed, new Object[0]));
            return;
        }
        FrameworkUtils frameworkUtils = FrameworkUtils.a;
        Intrinsics.checkExpressionValueIsNotNull(storeName, "storeName");
        frameworkUtils.a(context, storeName, version, (String) null);
        FrameworkUtils.a.a(context, storeName, data);
        finCallback.onSuccess(apiResponse.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, ApiResponse<FrameworkInfo> apiResponse, File file, String str, FinCallback<FrameworkInfo> finCallback) throws Throwable {
        FrameworkInfo data = apiResponse.getData();
        if (data == null) {
            finCallback.onError(Error.ErrorCodeOfflineFrameworkUnZipError, ContextKt.getLocalResString(context, R.string.fin_applet_offline_framework_unzip_failed, new Object[0]));
            return;
        }
        File archiveFile = c1.a((Context) getG(), getI().getStoreName(), data.getVersion(), Integer.valueOf(data.getSequence()), (Boolean) false);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(archiveFile, "archiveFile");
        s.b(absolutePath, archiveFile.getAbsolutePath());
        FLog.d$default("FinStoreImpl", "copy framework:" + archiveFile.getAbsolutePath(), null, 4, null);
        FrameworkUtils.a.a(context, getI(), archiveFile, data, new o(str, finCallback, apiResponse, context));
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public void a(Context context, String appId, FrameworkInfo frameworkInfo, String offlineAppletPath, FinCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
        Intrinsics.checkParameterIsNotNull(offlineAppletPath, "offlineAppletPath");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinApplet finAppletA = i().b().a(appId, FinAppletType.RELEASE, true);
        if (finAppletA != null) {
            FinAppInfo finAppInfo = finAppletA.toFinAppInfo();
            Intrinsics.checkExpressionValueIsNotNull(finAppInfo, "finAppInfo");
            finAppInfo.setFinStoreConfig(getI());
            List<Package> packages = finAppInfo.getPackages();
            if (packages == null || packages.isEmpty()) {
                Log.d("FinStoreImpl", "applet exist");
                callback.onSuccess("");
                return;
            }
            for (Package r2 : finAppInfo.getPackages()) {
                boolean zE = c1.e(context, finAppInfo, r2);
                boolean zF = c1.f(context, finAppInfo, r2);
                if (zE || zF) {
                    Log.d("FinStoreImpl", "applet exist");
                    callback.onSuccess("");
                    return;
                }
            }
            String strB = c1.b(getG(), getI().getStoreName(), appId, "release", finAppletA.getVersion(), finAppletA.getFileMd5());
            List<Package> packages2 = finAppletA.getPackages();
            Intrinsics.checkExpressionValueIsNotNull(packages2, "finAppletFromCache.packages");
            for (Package r3 : packages2) {
                if (new File(strB + g4.n + r3.getName() + ".ftpkg.z").exists()) {
                    Log.d("FinStoreImpl", "applet exist");
                    callback.onSuccess("");
                    return;
                }
                if (new File(strB + g4.n + r3.getFilename()).exists()) {
                    Log.d("FinStoreImpl", "applet exist");
                    callback.onSuccess("");
                    return;
                }
            }
        }
        FLog.d$default("FinStoreImpl", "preload applet", null, 4, null);
        String strA = b0.a("miniprogram" + appId);
        File file = new File(offlineAppletPath);
        if (!file.exists()) {
            FLog.e$default("FinStoreImpl", "preload zip path don't exist", null, 4, null);
            callback.onError(Error.ErrorCodePreloadAppFileNotExist, u.a(ContextKt.getLocalResString(context, R.string.fin_applet_error_code_preload_app_file_not_exist, new Object[0]), null, 1, null));
            return;
        }
        StringBuilder sb = new StringBuilder();
        File cacheDir = context.getCacheDir();
        Intrinsics.checkExpressionValueIsNotNull(cacheDir, "context.cacheDir");
        sb.append(cacheDir.getAbsolutePath());
        sb.append("/offline/");
        sb.append(StringsKt.replace$default(FilesKt.getNameWithoutExtension(file), ".", "_", false, 4, (Object) null));
        String string = sb.toString();
        FLog.d$default("FinStoreImpl", "preloadApplet," + offlineAppletPath + ',' + string, null, 4, null);
        l1.a(offlineAppletPath, string, (24 & 4) != 0 ? null : strA, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new m(string, frameworkInfo, "release", appId, context, callback, strA));
    }

    @Override // com.finogeeks.lib.applet.modules.store.IFinStore
    public void a(Context context, List<String> appIds, boolean z, FinSimpleCallback<List<AppletDownLoadInfo>> callback) {
        String string;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (!com.finogeeks.lib.applet.modules.common.c.b(context)) {
            callback.onError(10001, ContextKt.getLocalResString(context, R.string.fin_applet_network_cannot_connect, new Object[0]));
            FLog.d$default("FinStoreImpl", "downloadApplets current network is not work", null, 4, null);
            return;
        }
        h hVar = new h("release", getI().getApiServer(), callback, z);
        if (getI().getEncryptServerData()) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID().toString()");
            AppletApi appletApiB = com.finogeeks.lib.applet.rest.api.b.b();
            String json = CommonKt.getGSon().toJson(getI());
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            String strJ = j();
            List<String> listDistinct = CollectionsKt.distinct(appIds);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
            for (String str : listDistinct) {
                arrayList.add(new GrayAppletVersionBatchReqListItem(str, com.finogeeks.lib.applet.i.f.a.b.a(str)));
            }
            GrayAppletVersionBatchReq grayAppletVersionBatchReq = new GrayAppletVersionBatchReq(arrayList, new Exp());
            grayAppletVersionBatchReq.setUuid(string2);
            grayAppletVersionBatchReq.generateSignV2(getI().getSdkSecret(), getI().getCryptType());
            appletApiB.a(json, strJ, grayAppletVersionBatchReq).a(new f(string2, hVar, callback, context, callback, context));
            return;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json2 = CommonKt.getGSon().toJson(getI());
        Intrinsics.checkExpressionValueIsNotNull(json2, "gSon.toJson(finStoreConfig)");
        String strJ2 = j();
        List<String> listDistinct2 = CollectionsKt.distinct(appIds);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct2, 10));
        for (String str2 : listDistinct2) {
            List<GrayAppletVersionConfig> listA = com.finogeeks.lib.applet.i.f.a.b.a(str2);
            for (GrayAppletVersionConfig grayAppletVersionConfig : listA) {
                if (grayAppletVersionConfig.getKey().equals("xUserId") && getI().getEncryptUserId() && (string = grayAppletVersionConfig.getValue().toString()) != null && string.length() != 0) {
                    String encryptedUserId = FinClipSDKCoreUtil.b.a().encodeContentBySM(string);
                    grayAppletVersionConfig.setKey("encryptedUserId");
                    Intrinsics.checkExpressionValueIsNotNull(encryptedUserId, "encryptedUserId");
                    grayAppletVersionConfig.setValue(encryptedUserId);
                }
            }
            arrayList2.add(new GrayAppletVersionBatchReqListItem(str2, listA));
        }
        GrayAppletVersionBatchReq grayAppletVersionBatchReq2 = new GrayAppletVersionBatchReq(arrayList2, new Exp());
        grayAppletVersionBatchReq2.generateSign(getI().getSdkSecret(), getI().getCryptType());
        appletApiA.b(json2, strJ2, grayAppletVersionBatchReq2).a(new g(hVar, callback, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:117:0x025f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0286  */
    /* JADX WARN: Code duplicated, block: B:123:0x0292  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01df  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f2  */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0203, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(com.finogeeks.lib.applet.modules.ext.u.g(r0.getFileMd5()), r30.getFileMd5())) != false) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.finogeeks.lib.applet.modules.store.a$c] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.finogeeks.lib.applet.db.entity.FinApplet r30, boolean r31, kotlin.jvm.functions.Function1<? super com.finogeeks.lib.applet.model.AppletDownLoadInfo, kotlin.Unit> r32) {
        /*
            Method dump skipped, instruction units count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.modules.store.FinStoreImpl.a(com.finogeeks.lib.applet.db.entity.FinApplet, boolean, kotlin.jvm.functions.Function1):void");
    }
}
