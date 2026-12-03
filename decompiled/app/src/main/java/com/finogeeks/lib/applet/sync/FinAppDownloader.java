package com.finogeeks.lib.applet.sync;

import android.app.Application;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogUtilsKt;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.rest.request.FinRequestManager;
import com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchAppletInfo;
import com.finogeeks.lib.applet.sdk.model.FetchPackage;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppDownloader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001gB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013JG\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 ¢\u0006\u0004\b\u001e\u0010\"J\u0083\u0001\u0010,\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010*2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010 H\u0002¢\u0006\u0004\b,\u0010-J+\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\u0006\u0010(\u001a\u00020'2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 ¢\u0006\u0004\b0\u00101J¡\u0001\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b0\u00107J\u009f\u0001\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020'2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010*2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 H\u0002¢\u0006\u0004\b0\u00108JE\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 ¢\u0006\u0004\b0\u00109J#\u0010;\u001a\u0004\u0018\u00010\u000f2\b\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010=2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b>\u0010?J»\u0001\u0010D\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010@\u001a\u0004\u0018\u00010\u001c2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u00104\u001a\u0004\u0018\u00010\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00106\u001a\u00020\u0019H\u0002¢\u0006\u0004\bD\u0010EJW\u0010H\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\bH\u0010IJ±\u0001\u0010J\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\bJ\u0010KJk\u0010O\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010M\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010N\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bO\u0010PJW\u0010S\u001a\u0004\u0018\u00010\u001c2\u0006\u0010R\u001a\u00020Q2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010#\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR#\u0010`\u001a\n [*\u0004\u0018\u00010Z0Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0014\u0010f\u001a\u00020c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/client/FinStoreConfig;)V", "", "archivePath", "archiveFileName", "buildArchiveFilePath", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "newApplet", "", "deleteOldApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "", TypedValues.TransitionType.S_FROM, "finApplet", ImagesContract.URL, "frameworkVersion", "", "isStreamDownload", "Lcom/finogeeks/lib/applet/rest/request/FinRequest;", "Ljava/io/File;", "finRequest", "downloadApplet", "(ILcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;ZLcom/finogeeks/lib/applet/rest/request/FinRequest;)V", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "(ILcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "appletId", "appType", "appletVersion", "appMd5", "Lcom/finogeeks/lib/applet/rest/model/Package;", "pack", "filename", "", "extraData", "downloadLocalInterfaceSubpackage", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/finogeeks/lib/applet/rest/request/FinRequest;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "downloadSubpackage", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/rest/model/Package;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "sequence", "isGrayVersion", "organId", "fileUrl", "isCheckUpdate", "(ILcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/lang/String;Ljava/lang/String;ZZLcom/finogeeks/lib/applet/rest/request/FinRequest;)V", "(IZLcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/util/Map;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "(IZLjava/lang/String;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/rest/model/Package;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "appId", "getDownloadedApplet", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "", "getOldAppletArchiveFiles", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)Ljava/util/List;", "packDownloadFile", "appArchiveFile", "fileDigest", "isFtpkg", "handleDownloadSubpackageResult", "(ILjava/io/File;Ljava/io/File;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/request/FinRequest;Z)V", "code", com.umeng.analytics.pro.f.U, "onDownloadAppletFailed", "(IILjava/lang/String;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;ZLcom/finogeeks/lib/applet/rest/request/FinRequest;)V", "onDownloadSubpackageFailed", "(IILjava/lang/String;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/lang/String;Ljava/lang/String;ZZLcom/finogeeks/lib/applet/rest/request/FinRequest;)V", "appletType", "appletSequence", "desc", "recordAccessExceptionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "response", "saveAppletDownloadingFile", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;Lcom/finogeeks/lib/applet/rest/request/FinRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "getAppletStore", "()Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "appletStore", "Landroid/app/Application;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "client$delegate", "Lkotlin/Lazy;", "getClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "client", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppDownloader {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppDownloader.class), "client", "getClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    private final Lazy a;
    private final Application b;
    private final FinAppConfig c;
    private final FinStoreConfig d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$a */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$b */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class b extends Lambda implements Function0<x> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            x.b bVarD = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            Intrinsics.checkExpressionValueIsNotNull(bVarD, "OkHttpClient.Builder()\n …ut(100, TimeUnit.SECONDS)");
            return t.b(t.a(bVarD, FinAppDownloader.this.c.isDebugMode(), null, 2, null)).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$c */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ FinApplet d;
        final /* synthetic */ Ref.ObjectRef e;
        final /* synthetic */ String f;
        final /* synthetic */ Ref.BooleanRef g;
        final /* synthetic */ com.finogeeks.lib.applet.rest.request.a h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, FinApplet finApplet, Ref.ObjectRef objectRef, String str, Ref.BooleanRef booleanRef, com.finogeeks.lib.applet.rest.request.a aVar) {
            super(0);
            this.c = i;
            this.d = finApplet;
            this.e = objectRef;
            this.f = str;
            this.g = booleanRef;
            this.h = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppDownloader.this.a(this.c, this.d, (String) this.e.element, this.f, this.g.element, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$d */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    public static final class d implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ FinApplet e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ com.finogeeks.lib.applet.rest.request.a h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        d(String str, String str2, int i, FinApplet finApplet, String str3, boolean z, com.finogeeks.lib.applet.rest.request.a aVar, String str4, String str5) {
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = finApplet;
            this.f = str3;
            this.g = z;
            this.h = aVar;
            this.i = str4;
            this.j = str5;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            String strG = u.g(e.getMessage());
            FLogUtilsKt.logDownloadResponse(false, this.b, this.c, null, strG);
            FinAppDownloader finAppDownloader = FinAppDownloader.this;
            finAppDownloader.a(this.d, Error.ErrorCodeDownloadAppletFileFailed, ContextKt.getLocalResString(finAppDownloader.b, R.string.fin_applet_error_code_download_applet_file_failed, new Object[0]), this.e, this.c, this.f, this.g, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
            FinAppDownloader.this.a(this.e.getAppletType(), this.b, this.e.getVersion(), Integer.valueOf(this.e.getSequence()), Boolean.valueOf(this.e.getInGrayRelease()), this.f, this.e.getGroupId(), this.c, strG, this.d);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            FLog.d$default("FinAppDownloader", "statusCode : " + iD, null, 4, null);
            if (iD != 200) {
                ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(ApiError.INSTANCE.convert(response), Error.ErrorCodeDownloadAppletFileFailed, ContextKt.getLocalResString(FinAppDownloader.this.b, R.string.fin_applet_error_code_download_applet_file_failed, new Object[0]), FinAppDownloader.this.b, 0, 8, null);
                String strG = u.g(apiErrorTranslateSpecificError$default.getErrorMsg(FinAppDownloader.this.b));
                FLogUtilsKt.logDownloadResponse(false, this.b, this.c, null, strG);
                FinAppDownloader finAppDownloader = FinAppDownloader.this;
                finAppDownloader.a(this.d, apiErrorTranslateSpecificError$default.getErrorLocalCode(finAppDownloader.b), strG, this.e, this.c, this.f, this.g, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
                FinAppDownloader.this.a(this.e.getAppletType(), this.b, this.e.getVersion(), Integer.valueOf(this.e.getSequence()), Boolean.valueOf(this.e.getInGrayRelease()), this.f, this.e.getGroupId(), this.c, strG, this.d);
                return;
            }
            String archivePath = c1.b(FinAppDownloader.this.b, FinAppDownloader.this.d.getStoreName(), this.b, u.g(this.e.getAppletType()), u.g(this.e.getVersion()), this.i);
            File file = new File(archivePath);
            if (!file.exists()) {
                try {
                    file.mkdirs();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String filename = s.a(this.b, Boolean.valueOf(this.g));
            FinAppDownloader finAppDownloader2 = FinAppDownloader.this;
            com.finogeeks.lib.applet.rest.request.a aVar = this.h;
            String str = this.b;
            String str2 = this.c;
            Intrinsics.checkExpressionValueIsNotNull(filename, "filename");
            File fileA = finAppDownloader2.a(response, (com.finogeeks.lib.applet.rest.request.a<File>) aVar, str, str2, filename, u.g(this.e.getAppletType()), u.g(this.e.getVersion()), this.i);
            if (fileA == null || fileA.length() <= 0) {
                FinAppDownloader finAppDownloader3 = FinAppDownloader.this;
                finAppDownloader3.a(this.d, Error.ErrorCodeDownloadAppletFileFailed, ContextKt.getLocalResString(finAppDownloader3.b, R.string.fin_applet_error_code_download_applet_file_failed, new Object[0]), this.e, this.c, this.f, false, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
                return;
            }
            boolean z = this.g;
            String str3 = z ? this.j : this.i;
            String strD = z ? s.d(fileA) : s.c(fileA);
            if (u.b((CharSequence) str3) && (!Intrinsics.areEqual(str3, strD))) {
                FLogUtilsKt.logDownloadResponse(false, this.b, this.c, filename, ContextKt.getLocalResString(FinAppDownloader.this.b, R.string.fin_applet_applet_md5_failed, new Object[0]));
                FinAppDownloader finAppDownloader4 = FinAppDownloader.this;
                finAppDownloader4.a(this.d, Error.ErrorCodeAppletCheckMd5Failed, u.a(ContextKt.getLocalResString(finAppDownloader4.b, R.string.fin_applet_applet_md5_failed, new Object[0]), null, 1, null), this.e, this.c, this.f, this.g, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
                return;
            }
            FinAppDownloader finAppDownloader5 = FinAppDownloader.this;
            Intrinsics.checkExpressionValueIsNotNull(archivePath, "archivePath");
            File file2 = new File(finAppDownloader5.a(archivePath, filename));
            if (file2.exists()) {
                file2.delete();
            }
            if (fileA.renameTo(file2)) {
                FLogUtilsKt.logDownloadResponse(true, this.b, this.c, file2.getName(), null);
                FinRequestManager.a(FinRequestManager.c, this.h, file2, 0L, 4, null);
            } else {
                FinAppDownloader finAppDownloader6 = FinAppDownloader.this;
                finAppDownloader6.a(this.d, Error.ErrorCodeDownloadAppletFileFailed, ContextKt.getLocalResString(finAppDownloader6.b, R.string.fin_applet_error_code_download_applet_file_failed, new Object[0]), this.e, this.c, this.f, this.g, (com.finogeeks.lib.applet.rest.request.a<File>) this.h);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$e */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class e extends Lambda implements Function1<com.finogeeks.lib.applet.rest.request.a<File>, Unit> {
        final /* synthetic */ FinApplet c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ Package h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;
        final /* synthetic */ Map k;
        final /* synthetic */ FinCallback l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FinApplet finApplet, String str, String str2, String str3, String str4, Package r7, String str5, String str6, Map map, FinCallback finCallback) {
            super(1);
            this.c = finApplet;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = r7;
            this.i = str5;
            this.j = str6;
            this.k = map;
            this.l = finCallback;
        }

        public final void a(com.finogeeks.lib.applet.rest.request.a<File> nextFinRequest) {
            Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
            FinAppDownloader.this.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (Map<String, ? extends Object>) this.k, nextFinRequest, (FinCallback<File>) this.l);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.rest.request.a<File> aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$f */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/finogeeks/lib/applet/sync/FinAppDownloader$downloadLocalInterfaceSubpackage$2", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class f implements FinCallback<String> {
        final /* synthetic */ File b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Package e;
        final /* synthetic */ com.finogeeks.lib.applet.rest.request.a f;
        final /* synthetic */ FinApplet g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ Map m;
        final /* synthetic */ FinCallback n;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$f$a */
        /* JADX INFO: compiled from: FinAppDownloader.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.rest.request.a<File>, Unit> {
            a() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.rest.request.a<File> nextFinRequest) {
                Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
                f fVar = f.this;
                FinAppDownloader.this.a(fVar.g, fVar.d, fVar.h, fVar.i, fVar.j, fVar.e, fVar.k, fVar.l, (Map<String, ? extends Object>) fVar.m, nextFinRequest, (FinCallback<File>) fVar.n);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.rest.request.a<File> aVar) {
                a(aVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$f$b */
        /* JADX INFO: compiled from: FinAppDownloader.kt */
        static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.rest.request.a<File>, Unit> {
            b() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.rest.request.a<File> nextFinRequest) {
                Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
                f fVar = f.this;
                FinAppDownloader.this.a(fVar.g, fVar.d, fVar.h, fVar.i, fVar.j, fVar.e, fVar.k, fVar.l, (Map<String, ? extends Object>) fVar.m, nextFinRequest, (FinCallback<File>) fVar.n);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.rest.request.a<File> aVar) {
                a(aVar);
                return Unit.INSTANCE;
            }
        }

        f(File file, String str, String str2, Package r5, com.finogeeks.lib.applet.rest.request.a aVar, FinApplet finApplet, String str3, String str4, String str5, String str6, String str7, Map map, FinCallback finCallback) {
            this.b = file;
            this.c = str;
            this.d = str2;
            this.e = r5;
            this.f = aVar;
            this.g = finApplet;
            this.h = str3;
            this.i = str4;
            this.j = str5;
            this.k = str6;
            this.l = str7;
            this.m = map;
            this.n = finCallback;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            String strA;
            int i;
            if (!this.b.exists()) {
                strA = ContextKt.getLocalResString(FinAppDownloader.this.b, R.string.fat_file_not_exist, new Object[0]);
                i = Error.ErrorCodeFileNotExist;
            } else {
                if (this.c.length() <= 0 || !(!Intrinsics.areEqual(s.c(this.b), this.c))) {
                    FLog.d$default("FinAppDownloader", "downloadLocalInterfaceSubpackage success, " + this.d + ", " + this.e.getFilename(), null, 4, null);
                    this.e.setPassword(str);
                    FinRequestManager.a(FinRequestManager.c, this.f, this.b, 0L, 4, null);
                    return;
                }
                strA = u.a(ContextKt.getLocalResString(FinAppDownloader.this.b, R.string.fin_applet_error_code_applet_subpackage_check_md5_failed, new Object[0]), null, 1, null);
                i = Error.ErrorCodeAppletSubPackageCheckMd5Failed;
            }
            FinRequestManager.c.a(i, strA, this.f, new b());
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FLog.e$default("FinAppDownloader", "downloadLocalInterfaceSubpackage error, " + this.d + ", " + this.e.getFilename() + ',' + error, null, 4, null);
            FinRequestManager.c.a(code, u.g(error), this.f, new a());
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
            FinCallback finCallback = this.n;
            if (finCallback != null) {
                finCallback.onProgress(status, info);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$g */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinApplet c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ Package h;
        final /* synthetic */ Ref.ObjectRef i;
        final /* synthetic */ Ref.ObjectRef j;
        final /* synthetic */ Map k;
        final /* synthetic */ com.finogeeks.lib.applet.rest.request.a l;
        final /* synthetic */ FinCallback m;
        final /* synthetic */ int n;
        final /* synthetic */ Integer o;
        final /* synthetic */ Boolean p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;
        final /* synthetic */ Ref.BooleanRef s;
        final /* synthetic */ boolean t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(FinApplet finApplet, String str, String str2, String str3, String str4, Package r9, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Map map, com.finogeeks.lib.applet.rest.request.a aVar, FinCallback finCallback, int i, Integer num, Boolean bool, String str5, String str6, Ref.BooleanRef booleanRef, boolean z) {
            super(0);
            this.c = finApplet;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = r9;
            this.i = objectRef;
            this.j = objectRef2;
            this.k = map;
            this.l = aVar;
            this.m = finCallback;
            this.n = i;
            this.o = num;
            this.p = bool;
            this.q = str5;
            this.r = str6;
            this.s = booleanRef;
            this.t = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.c.isLocalInterfaceApplet()) {
                FinAppDownloader.this.a(this.c, this.d, u.g(this.e), u.g(this.f), this.g, this.h, (String) this.i.element, (String) this.j.element, (Map<String, ? extends Object>) this.k, (com.finogeeks.lib.applet.rest.request.a<File>) this.l, (FinCallback<File>) this.m);
            } else {
                FinAppDownloader.this.a(this.n, this.c, this.d, this.f, this.o, this.e, this.g, this.p, this.q, this.r, this.h, (String) this.i.element, (String) this.j.element, this.s.element, this.t, this.l);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$h */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    public static final class h implements com.finogeeks.lib.applet.f.c.f {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ FinApplet e;
        final /* synthetic */ String f;
        final /* synthetic */ Integer g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ Boolean j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ Package m;
        final /* synthetic */ String n;
        final /* synthetic */ boolean o;
        final /* synthetic */ boolean p;
        final /* synthetic */ com.finogeeks.lib.applet.rest.request.a q;
        final /* synthetic */ File r;

        h(String str, String str2, int i, FinApplet finApplet, String str3, Integer num, String str4, String str5, Boolean bool, String str6, String str7, Package r15, String str8, boolean z, boolean z2, com.finogeeks.lib.applet.rest.request.a aVar, File file) {
            this.b = str;
            this.c = str2;
            this.d = i;
            this.e = finApplet;
            this.f = str3;
            this.g = num;
            this.h = str4;
            this.i = str5;
            this.j = bool;
            this.k = str6;
            this.l = str7;
            this.m = r15;
            this.n = str8;
            this.o = z;
            this.p = z2;
            this.q = aVar;
            this.r = file;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            String strG = u.g(e.getMessage());
            FLogUtilsKt.logDownloadResponse(false, this.b, this.c, null, strG);
            FinAppDownloader finAppDownloader = FinAppDownloader.this;
            finAppDownloader.a(this.d, Error.ErrorCodeDownloadAppletSubPackageFailed, u.a(ContextKt.getLocalResString(finAppDownloader.b, R.string.fin_applet_error_code_download_applet_subpackage_failed, new Object[0]), null, 1, null), this.e, this.b, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.c, this.n, this.o, this.p, this.q);
            FinAppDownloader.this.a(this.h, this.b, this.f, this.g, this.j, this.k, this.l, this.c, strG, this.d);
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) throws Throwable {
            String fileMd5;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            int iD = response.d();
            FLog.d$default("FinAppDownloader", "statusCode : " + iD, null, 4, null);
            if (iD != 200) {
                ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(ApiError.INSTANCE.convert(response), Error.ErrorCodeDownloadAppletSubPackageFailed, u.a(ContextKt.getLocalResString(FinAppDownloader.this.b, R.string.fin_applet_error_code_download_applet_subpackage_failed, new Object[0]), null, 1, null), FinAppDownloader.this.b, 0, 8, null);
                String strG = u.g(apiErrorTranslateSpecificError$default.getErrorMsg(FinAppDownloader.this.b));
                FLogUtilsKt.logDownloadResponse(false, this.b, this.c, null, strG);
                FinAppDownloader finAppDownloader = FinAppDownloader.this;
                finAppDownloader.a(this.d, apiErrorTranslateSpecificError$default.getErrorLocalCode(finAppDownloader.b), strG, this.e, this.b, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.c, this.n, this.o, this.p, this.q);
                FinAppDownloader.this.a(this.h, this.b, this.f, this.g, this.j, this.k, this.l, this.c, strG, this.d);
                return;
            }
            if (this.o) {
                fileMd5 = this.m.getFtpkgSha256();
                if (fileMd5 == null) {
                    Intrinsics.throwNpe();
                }
            } else {
                fileMd5 = this.m.getFileMd5();
                if (fileMd5 == null) {
                    Intrinsics.throwNpe();
                }
            }
            FinAppDownloader.this.a(this.d, FinAppDownloader.this.a(response, (com.finogeeks.lib.applet.rest.request.a<File>) this.q, this.b, this.c, this.n, u.g(this.h), u.g(this.f), this.i), this.r, this.e, this.b, this.f, this.g, this.h, this.i, fileMd5, this.o, this.j, this.l, this.n, this.m, this.c, this.k, (com.finogeeks.lib.applet.rest.request.a<File>) this.q, this.p);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$i */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class i implements FileFilter {
        final /* synthetic */ String a;
        final /* synthetic */ List b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        i(String str, List list, String str2, String str3, String str4) {
            this.a = str;
            this.b = list;
            this.c = str2;
            this.d = str3;
            this.e = str4;
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            if (file == null) {
                return false;
            }
            String absolutePath = file.getAbsolutePath();
            List list = this.b;
            Object obj = null;
            if (list == null || list.isEmpty()) {
                if (!Intrinsics.areEqual(this.a, this.c)) {
                    return false;
                }
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "absolutePath");
                StringBuilder sb = new StringBuilder();
                sb.append(this.d);
                sb.append(g4.n);
                sb.append(this.e);
                sb.append(g4.n);
                return !StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) sb.toString(), false, 2, (Object) null);
            }
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "absolutePath");
            if (StringsKt.endsWith$default(absolutePath, ".downloading", false, 2, (Object) null)) {
                return false;
            }
            if (Intrinsics.areEqual(this.a, this.c)) {
                for (Object obj2 : this.b) {
                    if (StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) (this.d + g4.n + this.e + g4.n), false, 2, (Object) null)) {
                        obj = obj2;
                        break;
                    }
                }
                if (obj != null) {
                    return false;
                }
            } else if (!(!Intrinsics.areEqual(this.a, FinAppletType.RELEASE.getValue())) || !(!Intrinsics.areEqual(this.a, FinAppletType.TRIAL.getValue()))) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$j */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class j implements FilenameFilter {
        public static final j a = new j();

        j() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            for (FinAppletType finAppletType : FinAppletType.values()) {
                if (Intrinsics.areEqual(name, finAppletType.getValue())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$k */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class k extends Lambda implements Function1<com.finogeeks.lib.applet.rest.request.a<File>, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ FinApplet d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i, FinApplet finApplet, String str, String str2, boolean z) {
            super(1);
            this.c = i;
            this.d = finApplet;
            this.e = str;
            this.f = str2;
            this.g = z;
        }

        public final void a(com.finogeeks.lib.applet.rest.request.a<File> nextFinRequest) {
            Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
            FinAppDownloader.this.a(this.c, this.d, this.e, this.f, this.g, nextFinRequest);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.rest.request.a<File> aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.a$l */
    /* JADX INFO: compiled from: FinAppDownloader.kt */
    static final class l extends Lambda implements Function1<com.finogeeks.lib.applet.rest.request.a<File>, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ FinApplet d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ Integer g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ Boolean j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ Package m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(int i, FinApplet finApplet, String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, String str6, Package r14, String str7, String str8, boolean z, boolean z2) {
            super(1);
            this.c = i;
            this.d = finApplet;
            this.e = str;
            this.f = str2;
            this.g = num;
            this.h = str3;
            this.i = str4;
            this.j = bool;
            this.k = str5;
            this.l = str6;
            this.m = r14;
            this.n = str7;
            this.o = str8;
            this.p = z;
            this.q = z2;
        }

        public final void a(com.finogeeks.lib.applet.rest.request.a<File> nextFinRequest) {
            Intrinsics.checkParameterIsNotNull(nextFinRequest, "nextFinRequest");
            FinAppDownloader.this.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, nextFinRequest);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.rest.request.a<File> aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public FinAppDownloader(Application application, FinAppConfig finAppConfig, FinStoreConfig finStoreConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        this.b = application;
        this.c = finAppConfig;
        this.d = finStoreConfig;
        this.a = LazyKt.lazy(new b());
    }

    private final x b() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (x) lazy.getValue();
    }

    private final StoreManager c() {
        return StoreManager.a.a(StoreManager.n, this.b, false, 2, null);
    }

    public final FinApplet b(String str, String str2) {
        FinApplet finAppletA;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2) || (finAppletA = a().a(str, FinAppletType.INSTANCE.parse(str2), true)) == null) {
            return null;
        }
        List<Package> packages = finAppletA.getPackages();
        if (packages != null && !packages.isEmpty()) {
            if (finAppletA.getFrameworkVersion() == null) {
                return null;
            }
            return finAppletA;
        }
        String path = finAppletA.getPath();
        if (path == null || path.length() == 0 || finAppletA.getFrameworkVersion() == null) {
            return null;
        }
        if (!StringsKt.endsWith$default(path, str + ".zip", false, 2, (Object) null)) {
            if (!StringsKt.endsWith$default(path, str + ".ftpkg.z", false, 2, (Object) null)) {
                return null;
            }
        }
        if (new File(path).exists()) {
            return finAppletA;
        }
        return null;
    }

    private final com.finogeeks.lib.applet.d.filestore.b a() {
        return c().b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.Object, java.lang.String] */
    public final void a(int i2, FinApplet finApplet, String str, FinCallback<File> callback) {
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = u.g(finApplet.getUrl());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        if (!TextUtils.isEmpty(finApplet.getFtpkgUrl())) {
            ?? ftpkgUrl = finApplet.getFtpkgUrl();
            Intrinsics.checkExpressionValueIsNotNull(ftpkgUrl, "finApplet.ftpkgUrl");
            objectRef.element = ftpkgUrl;
            booleanRef.element = true;
        }
        if (StringsKt.isBlank((String) objectRef.element)) {
            callback.onError(Error.ErrorCodeAppletDownloadURLInvalid, u.a(ContextKt.getLocalResString(this.b, R.string.fin_applet_applet_url_null, new Object[0]), null, 1, null));
            return;
        }
        a0 request = t.a(new a0.a(), this.d.getSdkKey(), this.d.getFingerprint(), this.d.getCryptType()).a("organId", u.g(finApplet.getGroupId())).b((String) objectRef.element).a();
        String str2 = (String) objectRef.element;
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        com.finogeeks.lib.applet.rest.request.a<?> aVar = new com.finogeeks.lib.applet.rest.request.a<>(str2, request, callback);
        FinRequestManager.c.a(aVar, new c(i2, finApplet, objectRef, str, booleanRef, aVar));
    }

    private final List<File> b(FinApplet finApplet) {
        if (finApplet == null) {
            return null;
        }
        String id = finApplet.getId();
        if (id == null || StringsKt.isBlank(id)) {
            return null;
        }
        String appletType = finApplet.getAppletType();
        if (appletType == null || StringsKt.isBlank(appletType)) {
            return null;
        }
        String fileMd5 = finApplet.getFileMd5();
        if (fileMd5 == null || StringsKt.isBlank(fileMd5)) {
            return null;
        }
        File appArchiveDir = c1.b(this.b, this.d.getStoreName(), id);
        if (appArchiveDir.exists()) {
            Intrinsics.checkExpressionValueIsNotNull(appArchiveDir, "appArchiveDir");
            if (appArchiveDir.isDirectory()) {
                File[] fileArrListFiles = appArchiveDir.listFiles(j.a);
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    return null;
                }
                String version = finApplet.getVersion();
                List<Package> packages = finApplet.getPackages();
                ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                for (File dir : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(dir, "dir");
                    arrayList.add(n.a(dir, new i(dir.getName(), packages, appletType, version, fileMd5)));
                }
                List<File> listFlatten = CollectionsKt.flatten(arrayList);
                StringBuilder sb = new StringBuilder("getOldAppletArchiveFiles ");
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten, 10));
                Iterator<T> it = listFlatten.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((File) it.next()).getAbsolutePath());
                }
                sb.append(arrayList2);
                FLog.d$default("FinAppDownloader", sb.toString(), null, 4, null);
                return listFlatten;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, FinApplet finApplet, String str, String str2, boolean z, com.finogeeks.lib.applet.rest.request.a<File> aVar) {
        String strG = u.g(finApplet.getId());
        String strG2 = u.g(finApplet.getFileMd5());
        String strG3 = u.g(finApplet.getFtpkgSha256());
        FLog.d$default("FinAppDownloader", "downloadApplet frameworkVersion:" + str2 + ";finRequest:" + aVar, null, 4, null);
        FLogUtilsKt.logDownloadRequest(strG, str);
        b().a(aVar.c()).a(new d(strG, str, i2, finApplet, str2, z, aVar, strG2, strG3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, int i3, String str, FinApplet finApplet, String str2, String str3, boolean z, com.finogeeks.lib.applet.rest.request.a<File> aVar) {
        FinRequestManager.c.a(i3, str, aVar, new k(i2, finApplet, str2, str3, z));
    }

    public final String a(String archivePath, String archiveFileName) {
        Intrinsics.checkParameterIsNotNull(archivePath, "archivePath");
        Intrinsics.checkParameterIsNotNull(archiveFileName, "archiveFileName");
        return StringsKt.removeSuffix(archivePath, (CharSequence) "/") + g4.n + archiveFileName;
    }

    public final void a(FinAppInfo finAppInfo, Package pack, FinCallback<File> callback) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(pack, "pack");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int from = finAppInfo.getFrom();
        String frameworkVersion = finAppInfo.getFrameworkVersion();
        FinApplet finApplet = finAppInfo.toFinApplet();
        Intrinsics.checkExpressionValueIsNotNull(finApplet, "finAppInfo.toFinApplet()");
        a(from, false, frameworkVersion, finApplet, pack, callback);
    }

    public final void a(int i2, boolean z, String str, FinApplet finApplet, Package pack, FinCallback<File> callback) {
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        Intrinsics.checkParameterIsNotNull(pack, "pack");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strG = u.g(finApplet.getId());
        String version = finApplet.getVersion();
        Integer numValueOf = Integer.valueOf(finApplet.getSequence());
        String appletType = finApplet.getAppletType();
        String fileMd5 = finApplet.getFileMd5();
        Intrinsics.checkExpressionValueIsNotNull(fileMd5, "finApplet.fileMd5");
        a(i2, z, finApplet, strG, version, numValueOf, appletType, fileMd5, Boolean.valueOf(finApplet.getInGrayRelease()), str, finApplet.getGroupId(), pack, finApplet.getExtraData(), callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v30, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String] */
    private final void a(int i2, boolean z, FinApplet finApplet, String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, String str6, Package r35, Map<String, ? extends Object> map, FinCallback<File> finCallback) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = u.g(r35.getFileUrl());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        if (!TextUtils.isEmpty(r35.getFtpkgUrl())) {
            objectRef.element = String.valueOf(r35.getFtpkgUrl());
            booleanRef.element = true;
        }
        if (StringsKt.isBlank((String) objectRef.element)) {
            finCallback.onError(Error.ErrorCodeAppletSubPackageDownloadURLInvalid, u.a(ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_applet_subpackage_download_url_invalid, new Object[0]), null, 1, null));
            return;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = r35.getName();
        String str7 = (String) objectRef2.element;
        if (str7 == null || StringsKt.isBlank(str7)) {
            FinAppDownloader finAppDownloader = this;
            finCallback.onError(Error.ErrorCodeAppletSubPackageFileNameInvalid, u.a(ContextKt.getLocalResString(finAppDownloader.b, R.string.fin_applet_error_code_applet_subpackage_filename_invalid, new Object[0]), null, 1, null));
            return;
        }
        if (booleanRef.element) {
            objectRef2.element = ((String) objectRef2.element) + ".ftpkg.z";
        } else {
            objectRef2.element = ((String) objectRef2.element) + ".zip";
        }
        a0 request = t.a(new a0.a(), this.d.getSdkKey(), this.d.getFingerprint(), this.d.getCryptType()).a("organId", u.g(str6)).b((String) objectRef.element).a();
        String str8 = (String) objectRef.element;
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        com.finogeeks.lib.applet.rest.request.a<?> aVar = new com.finogeeks.lib.applet.rest.request.a<>(str8, request, finCallback);
        FinRequestManager.c.a(aVar, new g(finApplet, str, str3, str2, str4, r35, objectRef, objectRef2, map, aVar, finCallback, i2, num, bool, str5, str6, booleanRef, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinApplet finApplet, String str, String str2, String str3, String str4, Package r35, String str5, String str6, Map<String, ? extends Object> map, com.finogeeks.lib.applet.rest.request.a<File> aVar, FinCallback<File> finCallback) {
        ArrayList arrayList;
        com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
        String localInterfaceAppletHandlerClass = this.c.getLocalInterfaceAppletHandlerClass();
        Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "finAppConfig.localInterfaceAppletHandlerClass");
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
        if (iLocalInterfaceAppletHandlerA == null) {
            FinRequestManager.c.a(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_local_interface_applet_handler_is_null, new Object[0]), aVar, new e(finApplet, str, str2, str3, str4, r35, str5, str6, map, finCallback));
            return;
        }
        LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(this.d.getApiServer(), str);
        if (!StringsKt.isBlank(str2)) {
            localInterfaceFinAppletRequestFromLocalInterface.setAppType(FinAppletType.INSTANCE.parse(str2));
        }
        localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map);
        FetchAppletInfo fetchAppletInfoA = com.finogeeks.lib.applet.i.g.a.a(finApplet);
        String fileMd5 = r35.getFileMd5();
        String fileUrl = r35.getFileUrl();
        String filename = r35.getFilename();
        String ftpkgUrl = r35.getFtpkgUrl();
        String ftpkgSha256 = r35.getFtpkgSha256();
        Boolean independent = r35.getIndependent();
        String name = r35.getName();
        List<String> pages = r35.getPages();
        if (pages != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                arrayList2.add(u.g((String) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        FetchPackage fetchPackage = new FetchPackage(fileMd5, fileUrl, filename, ftpkgUrl, ftpkgSha256, independent, name, arrayList, r35.getRoot());
        String archivePath = c1.b(this.b, this.d.getStoreName(), str, str2, str3, str4);
        String strG = u.g(r35.getFileMd5());
        File file = new File(archivePath);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(archivePath, "archivePath");
        File file2 = new File(a(archivePath, str6));
        FLog.d$default("FinAppDownloader", "downloadLocalInterfaceSubpackage, " + str + ", " + r35.getFilename(), null, 4, null);
        iLocalInterfaceAppletHandlerA.downloadApplet(this.b, localInterfaceFinAppletRequestFromLocalInterface, fetchAppletInfoA, fetchPackage, file2, new f(file2, strG, str, r35, aVar, finApplet, str2, str3, str4, str5, str6, map, finCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, FinApplet finApplet, String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, String str6, Package r32, String str7, String str8, boolean z, boolean z2, com.finogeeks.lib.applet.rest.request.a<File> aVar) {
        FLog.d$default("FinAppDownloader", "downloadSubpackage finRequest : " + aVar, null, 4, null);
        File file = new File(c1.b(this.b, this.d.getStoreName(), str, u.g(str3), u.g(str2), str4) + str8);
        if (file.exists()) {
            FLog.d$default("FinAppDownloader", "downloadSubpackage " + str8 + " already exist", null, 4, null);
            FinRequestManager.a(FinRequestManager.c, aVar, file, 0L, 4, null);
            return;
        }
        FLogUtilsKt.logDownloadRequest(str, str7);
        b().a(aVar.c()).a(new h(str, str7, i2, finApplet, str2, num, str3, str4, bool, str5, str6, r32, str8, z, z2, aVar, file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0114 A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #1 {all -> 0x0123, blocks: (B:56:0x0103, B:58:0x0114), top: B:66:0x0103 }] */
    public final File a(c0 c0Var, com.finogeeks.lib.applet.rest.request.a<File> aVar, String str, String str2, String str3, String str4, String str5, String str6) {
        File file;
        InputStream inputStreamA;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        File file2;
        String archivePath = c1.b(this.b, this.d.getStoreName(), str, str4, str5, str6);
        File file3 = new File(archivePath);
        if (!file3.exists()) {
            try {
                file3.mkdirs();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        int i2 = 0;
        try {
            Intrinsics.checkExpressionValueIsNotNull(archivePath, "archivePath");
            file = new File(a(archivePath, str3) + ".downloading");
            try {
                d0 d0VarA = c0Var.a();
                if (d0VarA == null) {
                    Intrinsics.throwNpe();
                }
                inputStreamA = d0VarA.a();
                try {
                    d0 d0VarA2 = c0Var.a();
                    if (d0VarA2 == null) {
                        try {
                            Intrinsics.throwNpe();
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = null;
                        }
                    }
                    int iD = (int) d0VarA2.d();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        Ref.IntRef intRef = new Ref.IntRef();
                        long jCurrentTimeMillis = 0;
                        int i3 = 0;
                        while (true) {
                            int i4 = inputStreamA.read(bArr);
                            intRef.element = i4;
                            if (i4 < 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, i2, intRef.element);
                            i3 += intRef.element;
                            FinCallback<File> finCallbackA = aVar.a();
                            if (finCallbackA == null) {
                                inputStream = inputStreamA;
                            } else if (jCurrentTimeMillis == 0) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                inputStream = inputStreamA;
                            } else {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                inputStream = inputStreamA;
                                if (jCurrentTimeMillis2 - jCurrentTimeMillis >= 500) {
                                    try {
                                        finCallbackA.onProgress(c0Var.d(), new JSONObject().put("totalLen", iD).put("writtenLen", i3).toString());
                                        jCurrentTimeMillis = jCurrentTimeMillis2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                            inputStreamA = inputStream;
                            i2 = 0;
                            th = th2;
                            inputStreamA = inputStream;
                            try {
                                th.printStackTrace();
                                FLogUtilsKt.logDownloadResponse(false, str, str2, str3, th.getLocalizedMessage());
                                if (file != null) {
                                    file.delete();
                                }
                                com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                                return null;
                            } catch (Throwable th3) {
                                com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                                throw th3;
                            }
                        }
                        inputStream = inputStreamA;
                        fileOutputStream.flush();
                        if (file.length() <= 0) {
                            file.delete();
                            file2 = null;
                        } else {
                            file2 = file;
                        }
                        com.finogeeks.lib.applet.utils.x.a(inputStream, fileOutputStream);
                        return file2;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = inputStreamA;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                inputStreamA = null;
                fileOutputStream = null;
                th.printStackTrace();
                FLogUtilsKt.logDownloadResponse(false, str, str2, str3, th.getLocalizedMessage());
                if (file != null) {
                    file.delete();
                }
                com.finogeeks.lib.applet.utils.x.a(inputStreamA, fileOutputStream);
                return null;
            }
        } catch (Throwable th7) {
            th = th7;
            file = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, File file, File file2, FinApplet finApplet, String str, String str2, Integer num, String str3, String str4, String str5, boolean z, Boolean bool, String str6, String str7, Package r35, String str8, String str9, com.finogeeks.lib.applet.rest.request.a<File> aVar, boolean z2) throws Throwable {
        String strC;
        if (file != null && file.length() > 0) {
            if (z) {
                strC = s.d(file);
            } else {
                strC = s.c(file);
            }
            if (u.b((CharSequence) str5) && (!Intrinsics.areEqual(strC, str5))) {
                file.delete();
                FLogUtilsKt.logDownloadResponse(false, str, str8, str7, u.a(ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_applet_subpackage_check_md5_failed, new Object[0]), null, 1, null));
                a(i2, Error.ErrorCodeAppletSubPackageCheckMd5Failed, u.a(ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_applet_subpackage_check_md5_failed, new Object[0]), null, 1, null), finApplet, str, str2, num, str3, str4, bool, str9, str6, r35, str8, str7, z, z2, aVar);
                return;
            }
            if (file2.exists()) {
                file2.delete();
            }
            if (!file.renameTo(file2)) {
                a(i2, Error.ErrorCodeDownloadAppletSubPackageFailed, u.a(ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_download_applet_subpackage_failed, new Object[0]), null, 1, null), finApplet, str, str2, num, str3, str4, bool, str9, str6, r35, str8, str7, z, z2, aVar);
                return;
            } else {
                FLogUtilsKt.logDownloadResponse(true, str, str8, str7, null);
                FinRequestManager.a(FinRequestManager.c, aVar, file2, 0L, 4, null);
                return;
            }
        }
        FinAppDownloader finAppDownloader = this;
        a(i2, Error.ErrorCodeDownloadAppletSubPackageFailed, u.a(ContextKt.getLocalResString(finAppDownloader.b, R.string.fin_applet_error_code_download_applet_subpackage_failed, new Object[0]), null, 1, null), finApplet, str, str2, num, str3, str4, bool, str9, str6, r35, str8, str7, z, z2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, int i3, String str, FinApplet finApplet, String str2, String str3, Integer num, String str4, String str5, Boolean bool, String str6, String str7, Package r33, String str8, String str9, boolean z, boolean z2, com.finogeeks.lib.applet.rest.request.a<File> aVar) {
        FinRequestManager.c.a(i3, str, aVar, new l(i2, finApplet, str2, str3, num, str4, str5, bool, str6, str7, r33, str8, str9, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3, Integer num, Boolean bool, String str4, String str5, String str6, String str7, int i2) {
        if (!Intrinsics.areEqual(str, "release")) {
            return;
        }
        if (this.d.isOffline()) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if ((finAppConfig != null ? finAppConfig.getEventReportHandler() : null) == null) {
                return;
            }
        }
        CommonKt.getEventRecorder().b(str2, str3, num, bool, str4, str5, this.d.getApiServer(), str6, str7, System.currentTimeMillis(), i2, IEventRecorder.c.APPLET_RUNNING_DEFAULT_OR_DIRECT);
    }

    public final void a(FinApplet finApplet) {
        n.a(b(finApplet));
    }
}
