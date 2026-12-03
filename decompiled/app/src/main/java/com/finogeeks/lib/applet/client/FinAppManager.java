package com.finogeeks.lib.applet.client;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletUsrDirProvider;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.d.filestore.a;
import com.finogeeks.lib.applet.d.filestore.b;
import com.finogeeks.lib.applet.d.filestore.n;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.db.entity.UsedApplet;
import com.finogeeks.lib.applet.f.e.d;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.ipc.FinAppAIDLRouter;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.ipc.FinAppProcessPool;
import com.finogeeks.lib.applet.main.FinAppletInfoDecryptor;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.model.AppletDownLoadInfo;
import com.finogeeks.lib.applet.model.CheckLicenseResult;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.FinAppUnzippedInfo;
import com.finogeeks.lib.applet.model.StartAppletDecryptInfo;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.LicenseConfigManager;
import com.finogeeks.lib.applet.modules.common.c;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.modules.p008favorite.resp.FavoriteAppletListResp;
import com.finogeeks.lib.applet.modules.report.PrivateReporter;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.modules.store.FinStores;
import com.finogeeks.lib.applet.modules.store.IFinStore;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.FinFilePathType;
import com.finogeeks.lib.applet.sdk.api.IExtensionApiManager;
import com.finogeeks.lib.applet.sdk.api.request.DecryptFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.QrCodeFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.RemoteFinAppletRequest;
import com.finogeeks.lib.applet.sdk.component.ComponentCallback;
import com.finogeeks.lib.applet.sdk.model.FavoriteAppletListRequest;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletInfo;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletResponse;
import com.finogeeks.lib.applet.sdk.model.ParsedAppletInfo;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.sdk.model.SearchAppletRequest;
import com.finogeeks.lib.applet.sdk.model.SearchAppletResponse;
import com.finogeeks.lib.applet.sdk.model.StartAppletDecryptRequest;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinAppManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 ¡\u00012\u00020\u0001:\u0002¡\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006Jl\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u0002052\u0006\u0010@\u001a\u0002052\u0006\u0010A\u001a\u0002052\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002JT\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020F2\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020=2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u001d\u0010G\u001a\u00020H2\u0006\u0010;\u001a\u00020\t2\u0006\u0010B\u001a\u00020IH\u0000¢\u0006\u0002\bJJ\u0006\u0010K\u001a\u00020HJ\u0006\u0010L\u001a\u00020HJ2\u0010M\u001a\u0002052\u0006\u00107\u001a\u0002082\b\u0010N\u001a\u0004\u0018\u00010\t2\b\u0010O\u001a\u0004\u0018\u00010\t2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J\u0006\u0010P\u001a\u00020HJ\u001e\u0010Q\u001a\u00020H2\b\u0010R\u001a\u0004\u0018\u00010\t2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020H0TJ\u0018\u0010U\u001a\u00020H2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010WH\u0002J0\u0010X\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020Y2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J&\u0010Z\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020[2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J(\u0010\\\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020]2\u000e\b\u0002\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J2\u0010^\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020_2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002J<\u0010`\u001a\u00020H2\u0006\u00104\u001a\u0002052\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020a2\u000e\b\u0002\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002J0\u0010b\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020a2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002JL\u0010c\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020Y2\u0006\u0010<\u001a\u00020=2\u0006\u0010d\u001a\u00020e2\u0006\u00109\u001a\u00020:2\u000e\b\u0002\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002Jt\u0010f\u001a\u00020H2\u0006\u00107\u001a\u0002082\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u0002052\u0006\u0010@\u001a\u0002052\u0006\u0010A\u001a\u0002052\u0006\u0010i\u001a\u00020\t2\u0006\u0010j\u001a\u00020k2\b\b\u0001\u0010l\u001a\u00020k2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\\\u0010f\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020F2\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010<\u001a\u00020=2\u0006\u0010i\u001a\u00020\t2\u0006\u0010j\u001a\u00020k2\b\b\u0001\u0010l\u001a\u00020k2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002JB\u0010m\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0006\u0010j\u001a\u00020k2\b\b\u0001\u0010n\u001a\u00020k2\b\b\u0001\u0010o\u001a\u00020k2\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J8\u0010p\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010;\u001a\u00020\t2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\t0W2\u0012\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0W0qJ@\u0010p\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010;\u001a\u00020\t2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\t0W2\u0006\u0010s\u001a\u0002052\u0012\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0W0qJ\u0018\u0010t\u001a\u0004\u0018\u00010\t2\u0006\u0010u\u001a\u00020\t2\u0006\u0010v\u001a\u00020wJ \u0010x\u001a\u0004\u0018\u00010=2\u0006\u0010O\u001a\u00020\t2\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u000205J\u0018\u0010|\u001a\u0004\u0018\u00010\u00152\u0006\u0010O\u001a\u00020\t2\u0006\u0010y\u001a\u00020zJ\u0018\u0010}\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\tJ\u0018\u0010~\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\tJ \u0010~\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020zJ\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\tJ\"\u0010\u0080\u0001\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020zJ \u0010\u0082\u0001\u001a\u00020H2\b\u0010\u0083\u0001\u001a\u00030\u0084\u00012\r\u0010B\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\nJ \u0010\u0086\u0001\u001a\u00020H2\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\r\u0010B\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\nJ\"\u0010\u008a\u0001\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0007\u0010\u008b\u0001\u001a\u00020\tJ*\u0010\u008a\u0001\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0007\u0010\u008b\u0001\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020zJ\"\u0010\u008c\u0001\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020\t2\u0007\u0010\u008b\u0001\u001a\u00020\tJ\u0011\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010O\u001a\u00020\tJ\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150WJ\u000f\u0010\u008f\u0001\u001a\u0002052\u0006\u0010O\u001a\u00020\tJ \u0010\u0090\u0001\u001a\u00020H2\u0006\u0010O\u001a\u00020\t2\u0006\u0010j\u001a\u00020k2\u0007\u0010\u0091\u0001\u001a\u00020\tJ\u000f\u0010\u0092\u0001\u001a\u00020H2\u0006\u0010O\u001a\u00020\tJ)\u0010\u0093\u0001\u001a\u00020H2\u0007\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u000f\u0010B\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010qJ\u000f\u0010\u0096\u0001\u001a\u00020H2\u0006\u0010O\u001a\u00020\tJ \u0010\u0097\u0001\u001a\u00020H2\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\r\u0010B\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010\nJ7\u0010\u009b\u0001\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u00020F2\u0012\b\u0002\u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DJ:\u0010\u009c\u0001\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0007\u0010\u009d\u0001\u001a\u00020=2\b\b\u0002\u0010>\u001a\u0002052\b\b\u0002\u0010?\u001a\u0002052\f\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nJ?\u0010\u009e\u0001\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u0002052\u0006\u0010@\u001a\u0002052\u000e\b\u0002\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nJ\u0018\u0010\u009f\u0001\u001a\u00020H2\u0006\u0010N\u001a\u00020\t2\u0007\u0010 \u0001\u001a\u00020\tR \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001a\u001a\u0004\b1\u00102¨\u0006¢\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/client/FinAppManager;", "", "application", "Landroid/app/Application;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;)V", "appletCallbacks", "", "", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "appletExtInfoStore", "Lcom/finogeeks/lib/applet/db/filestore/AppletExtInfoStore;", "getAppletExtInfoStore", "()Lcom/finogeeks/lib/applet/db/filestore/AppletExtInfoStore;", "appletStore", "Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "getAppletStore", "()Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "finAppletComparator", "Ljava/util/Comparator;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Lkotlin/Comparator;", "getFinAppletComparator", "()Ljava/util/Comparator;", "finAppletComparator$delegate", "Lkotlin/Lazy;", "finAppletInfoDecryptor", "Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor;", "getFinAppletInfoDecryptor", "()Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor;", "finAppletInfoDecryptor$delegate", "finStores", "Lcom/finogeeks/lib/applet/modules/store/FinStores;", "getFinStores", "()Lcom/finogeeks/lib/applet/modules/store/FinStores;", "finStores$delegate", "loadingApplets", "Ljava/util/concurrent/CopyOnWriteArraySet;", "privacySettingStore", "Lcom/finogeeks/lib/applet/db/filestore/PrivacySettingStore;", "getPrivacySettingStore", "()Lcom/finogeeks/lib/applet/db/filestore/PrivacySettingStore;", "storeManager", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "usedAppletStore", "Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;", "getUsedAppletStore", "()Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;", "usedAppletStore$delegate", "checkFinStore", "", "checkSDKKey", f.X, "Landroid/content/Context;", "finStore", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "apiServer", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "isSingleTask", "isSingleProcess", "enableMultiSameApplet", "enableMultiComponent", "callback", "componentCallback", "Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/sdk/api/request/IFinAppletRequest;", "checkLicenseConfig", "", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "checkLicenseConfig$finapplet_release", "checkLicenseConfigWhenInit", "checkPrivateApmReportWhenInit", "checkStartAppInterval", "codeId", "appId", "clearApplets", "clearUserCache", "userId", "completion", "Lkotlin/Function0;", "deleteAppletSharedPrefs", "appIds", "", "dispatchToDecrypt", "Lcom/finogeeks/lib/applet/sdk/api/request/DecryptFinAppletRequest;", "dispatchToLocal", "Lcom/finogeeks/lib/applet/sdk/api/request/LocalFinAppletRequest;", "dispatchToLocalInterface", "Lcom/finogeeks/lib/applet/sdk/api/request/LocalInterfaceFinAppletRequest;", "dispatchToQrCode", "Lcom/finogeeks/lib/applet/sdk/api/request/QrCodeFinAppletRequest;", "dispatchToRemote", "Lcom/finogeeks/lib/applet/sdk/api/request/RemoteFinAppletRequest;", "dispatchToRemoteWithPreload", "dispatchToTrial", "decryptInfo", "Lcom/finogeeks/lib/applet/model/StartAppletDecryptInfo;", "doOnAppletStartFail", "finStoreConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "apiUrl", "errCode", "", "desc", "doOnTrailAppletStartFail", "titleRes", "messageRes", "downloadApplets", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/model/AppletDownLoadInfo;", "isBatchDownloadApplets", "generateFinFilePath", ImageEditeActivity.EXTRA_FILE_PATH, "pathType", "Lcom/finogeeks/lib/applet/sdk/api/FinFilePathType;", "getAppInfo", "appType", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "forceReload", "getApplet", "getAppletSourcePath", "getAppletTempPath", "finAppletType", "getAppletUserDataPath", "appletType", "getBindApplets", "fetchBindAppletRequest", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletResponse;", "getFavoriteApplets", "favoriteAppletListRequest", "Lcom/finogeeks/lib/applet/sdk/model/FavoriteAppletListRequest;", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "getFinFileAbsolutePath", "finFilePath", "getFinFileAbsolutePathCanNoExist", "getUsedApplet", "getUsedApplets", "isUsedApplet", "onAppletLoadFail", "errMsg", "onAppletSuccess", "parseAppletInfoFromWXQrCode", "qrCode", "Lcom/finogeeks/lib/applet/sdk/model/ParsedAppletInfo;", "removeUsedApplet", "searchApplets", "searchAppletRequest", "Lcom/finogeeks/lib/applet/sdk/model/SearchAppletRequest;", "Lcom/finogeeks/lib/applet/sdk/model/SearchAppletResponse;", "startApplet", "startAppletInAssets", Performance.EntryName.APP_INFO, "startTrialAppDirectly", "updateAppletId", "appletId", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppManager {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppManager.class), "finStores", "getFinStores()Lcom/finogeeks/lib/applet/modules/store/FinStores;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppManager.class), "usedAppletStore", "getUsedAppletStore()Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppManager.class), "finAppletComparator", "getFinAppletComparator()Ljava/util/Comparator;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppManager.class), "finAppletInfoDecryptor", "getFinAppletInfoDecryptor()Lcom/finogeeks/lib/applet/main/FinAppletInfoDecryptor;"))};
    private static final String TAG = "FinAppManager";
    private final Map<String, FinCallback<?>> appletCallbacks;
    private final Application application;
    private final FinAppConfig finAppConfig;

    /* JADX INFO: renamed from: finAppletComparator$delegate, reason: from kotlin metadata */
    private final Lazy finAppletComparator;

    /* JADX INFO: renamed from: finAppletInfoDecryptor$delegate, reason: from kotlin metadata */
    private final Lazy finAppletInfoDecryptor;

    /* JADX INFO: renamed from: finStores$delegate, reason: from kotlin metadata */
    private final Lazy finStores;
    private CopyOnWriteArraySet<String> loadingApplets;

    /* JADX INFO: renamed from: usedAppletStore$delegate, reason: from kotlin metadata */
    private final Lazy usedAppletStore;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FinFilePathType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[FinFilePathType.USR.ordinal()] = 1;
            iArr[FinFilePathType.TMP.ordinal()] = 2;
            iArr[FinFilePathType.STORE.ordinal()] = 3;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$dispatchToLocal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"onFailure", "", "errCode", "", NotificationCompat.CATEGORY_MESSAGE, "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C02841 extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ Ref.ObjectRef $apiServer;
        final /* synthetic */ FinCallback $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ FinAppInfo $finAppInfo;
        final /* synthetic */ IFinStore $finStore;
        final /* synthetic */ LocalFinAppletRequest $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02841(Context context, LocalFinAppletRequest localFinAppletRequest, IFinStore iFinStore, FinAppInfo finAppInfo, Ref.ObjectRef objectRef, FinCallback finCallback) {
            super(2);
            this.$context = context;
            this.$request = localFinAppletRequest;
            this.$finStore = iFinStore;
            this.$finAppInfo = finAppInfo;
            this.$apiServer = objectRef;
            this.$callback = finCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(int i, int i2) {
            FinAppManager finAppManager = FinAppManager.this;
            Context context = this.$context;
            LocalFinAppletRequest localFinAppletRequest = this.$request;
            IFinStore iFinStore = this.$finStore;
            if (iFinStore == null) {
                Intrinsics.throwNpe();
            }
            finAppManager.doOnAppletStartFail(context, localFinAppletRequest, iFinStore.getI(), this.$finAppInfo, u.g((String) this.$apiServer.element), i, i2, this.$callback, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$dispatchToLocal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"launchApplet", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C02852 extends Lambda implements Function0<Unit> {
        final /* synthetic */ List $appApiWhiteList;
        final /* synthetic */ String $appId;
        final /* synthetic */ FinAppInfo $appInfo;
        final /* synthetic */ FinCallback $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isSingleProcess;
        final /* synthetic */ boolean $isSingleTask;
        final /* synthetic */ LocalFinAppletRequest $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02852(FinCallback finCallback, String str, Context context, FinAppInfo finAppInfo, List list, boolean z, boolean z2, LocalFinAppletRequest localFinAppletRequest) {
            super(0);
            this.$callback = finCallback;
            this.$appId = str;
            this.$context = context;
            this.$appInfo = finAppInfo;
            this.$appApiWhiteList = list;
            this.$isSingleTask = z;
            this.$isSingleProcess = z2;
            this.$request = localFinAppletRequest;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map map = FinAppManager.this.appletCallbacks;
            String appId = this.$appId;
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            map.put(appId, this.$callback);
            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
            Context context = this.$context;
            FinAppInfo finAppInfo = this.$appInfo;
            List list = this.$appApiWhiteList;
            finAppAIDLRouter.a(context, finAppInfo, (List<String>) ((264 & 4) != 0 ? null : list), (264 & 8) != 0 ? null : null, this.$isSingleTask, this.$isSingleProcess, this.$request.getEnableMultiSameApplet(), (FinCallback<?>) this.$callback, (264 & 256) != 0 ? null : null, (264 & 512) != 0 ? false : this.$request.getEnableMultiComponent());
            b appletStore = FinAppManager.this.getAppletStore();
            FinApplet finApplet = this.$appInfo.toFinApplet();
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "appInfo.toFinApplet()");
            appletStore.b(finApplet);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$dispatchToLocal$3, reason: invalid class name */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"unzipApplet", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class AnonymousClass3 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $appId;
        final /* synthetic */ FinAppInfo $appInfo;
        final /* synthetic */ String $appletPassword;
        final /* synthetic */ String $appletPath;
        final /* synthetic */ Boolean $appletUseCache;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $frameworkPath;
        final /* synthetic */ C02852 $launchApplet$2;
        final /* synthetic */ C02841 $onFailure$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, C02841 c02841, String str2, FinAppInfo finAppInfo, Context context, String str3, String str4, Boolean bool, C02852 c02852) {
            super(0);
            this.$appletPath = str;
            this.$onFailure$1 = c02841;
            this.$frameworkPath = str2;
            this.$appInfo = finAppInfo;
            this.$context = context;
            this.$appId = str3;
            this.$appletPassword = str4;
            this.$appletUseCache = bool;
            this.$launchApplet$2 = c02852;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str = this.$appletPath;
            if (str == null || str.length() == 0) {
                this.$onFailure$1.invoke(Error.ErrorCodeOfflineAppletPathEmpty, R.string.fin_applet_offline_app_path_empty);
                return;
            }
            if (this.$frameworkPath.length() == 0) {
                this.$onFailure$1.invoke(Error.ErrorCodeOfflineFrameworkPathEmpty, R.string.fin_applet_offline_framework_path_empty);
                return;
            }
            final File file = new File(this.$appletPath);
            final String strB = c1.b(FinAppManager.this.application, this.$appInfo);
            File file2 = new File(strB);
            if (!file2.exists()) {
                try {
                    file2.mkdirs();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            final String str2 = this.$context.getCacheDir() + "/temp/" + this.$appId;
            l1.a(file.getPath(), str2, (24 & 4) != 0 ? null : this.$appletPassword, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new i1() { // from class: com.finogeeks.lib.applet.client.FinAppManager.dispatchToLocal.3.1
                @Override // com.finogeeks.lib.applet.utils.i1
                public void onFailure(String info) {
                    s.b(str2);
                    AnonymousClass3.this.$onFailure$1.invoke(Error.ErrorCodeOfflineAppUnZipError, R.string.fin_applet_offline_app_unzip_failed);
                }

                @Override // com.finogeeks.lib.applet.utils.i1
                public void onSuccess() throws Throwable {
                    if (!Intrinsics.areEqual((Object) AnonymousClass3.this.$appletUseCache, (Object) true)) {
                        File sourceDir = c1.b(FinAppManager.this.application, AnonymousClass3.this.$appInfo.getFinStoreConfig().getStoreName(), AnonymousClass3.this.$appInfo.getFrameworkVersion(), AnonymousClass3.this.$appId);
                        Intrinsics.checkExpressionValueIsNotNull(sourceDir, "sourceDir");
                        s.b(sourceDir.getAbsolutePath());
                    }
                    List<Package> packages = AnonymousClass3.this.$appInfo.getPackages();
                    if (packages == null || packages.isEmpty()) {
                        String str3 = strB + g4.n + AnonymousClass3.this.$appId + ".zip";
                        File file3 = new File(str2, "app.zip");
                        s.b(file.getAbsolutePath(), file3.getAbsolutePath());
                        if (!new File(str3).exists() || h.a(AnonymousClass3.this.$appletUseCache)) {
                            FLog.d$default(FinAppManager.TAG, "copy " + file3.getAbsolutePath(), null, 4, null);
                            s.b(file3.getAbsolutePath(), str3);
                        }
                        s.b(str2);
                        AnonymousClass3.this.$appInfo.setAppPath(str3);
                        AnonymousClass3.this.$launchApplet$2.invoke2();
                        return;
                    }
                    List<Package> packages2 = AnonymousClass3.this.$appInfo.getPackages();
                    Intrinsics.checkExpressionValueIsNotNull(packages2, "appInfo.packages");
                    for (Package r6 : packages2) {
                        String str4 = strB + g4.n + r6.getFilename();
                        if (!new File(str4).exists() || h.a(AnonymousClass3.this.$appletUseCache)) {
                            FLog.d$default(FinAppManager.TAG, "copy " + str2 + g4.n + r6.getFilename(), null, 4, null);
                            s.b(str2 + g4.n + r6.getFilename(), str4);
                        }
                    }
                    AnonymousClass3.this.$launchApplet$2.invoke2();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$dispatchToRemoteWithPreload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/client/FinAppManager$dispatchToRemoteWithPreload$1", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "onError", "", "code", "", f.U, "", "onProgress", "status", "info", "onSuccess", Performance.EntryName.FRAMEWORK_INFO, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class C02871 implements FinCallback<FrameworkInfo> {
        final /* synthetic */ String $appId;
        final /* synthetic */ FinCallback $callback;
        final /* synthetic */ ComponentCallback $componentCallback;
        final /* synthetic */ Context $context;
        final /* synthetic */ IFinStore $finStore;
        final /* synthetic */ String $offlineAppletPath;
        final /* synthetic */ RemoteFinAppletRequest $request;

        C02871(IFinStore iFinStore, Context context, String str, String str2, RemoteFinAppletRequest remoteFinAppletRequest, FinCallback finCallback, ComponentCallback componentCallback) {
            this.$finStore = iFinStore;
            this.$context = context;
            this.$appId = str;
            this.$offlineAppletPath = str2;
            this.$request = remoteFinAppletRequest;
            this.$callback = finCallback;
            this.$componentCallback = componentCallback;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FinAppManager.this.dispatchToRemote(false, this.$context, this.$request, this.$callback, this.$componentCallback);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(FrameworkInfo frameworkInfo) {
            Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
            IFinStore iFinStore = this.$finStore;
            Context context = this.$context;
            String str = this.$appId;
            String str2 = this.$offlineAppletPath;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            iFinStore.a(context, str, frameworkInfo, str2, new FinCallback<String>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$dispatchToRemoteWithPreload$1$onSuccess$1
                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onError(int code, String error) {
                    FinAppManager.C02871 c02871 = this.this$0;
                    FinAppManager.this.dispatchToRemote(false, c02871.$context, c02871.$request, c02871.$callback, c02871.$componentCallback);
                }

                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onProgress(int status, String info) {
                }

                @Override // com.finogeeks.lib.applet.interfaces.FinCallback
                public void onSuccess(String result) {
                    FinAppManager.C02871 c02871 = this.this$0;
                    FinAppManager.this.dispatchToRemote(false, c02871.$context, c02871.$request, c02871.$callback, c02871.$componentCallback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$dispatchToTrial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"onFailure", "", "errCode", "", ProtocolActivity.EXTRA_TITLE, "", "message", "showErrorMessage", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class C02881 extends Lambda implements Function4<Integer, String, String, Boolean, Unit> {
        final /* synthetic */ Ref.ObjectRef $appId;
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02881(Ref.ObjectRef objectRef, Context context) {
            super(4);
            this.$appId = objectRef;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2, Boolean bool) {
            invoke(num.intValue(), str, str2, bool.booleanValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(int i, String title, String message, boolean z) {
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intrinsics.checkParameterIsNotNull(message, "message");
            Error error = z ? new Error(i, title, message) : new Error(i, title, "");
            FinAppManager.this.onAppletLoadFail((String) this.$appId.element, i, error.getMessage());
            IntentsKt.a(this.$context, (String) this.$appId.element, error);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.client.FinAppManager$getFavoriteApplets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinAppManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J0\u0010\n\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/finogeeks/lib/applet/client/FinAppManager$getFavoriteApplets$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class C02931 implements d<ApiResponse<FavoriteAppletListResp>> {
        final /* synthetic */ FinCallback $callback;
        final /* synthetic */ String $encryptedUserId;
        final /* synthetic */ FavoriteAppletListRequest $favoriteAppletListRequest;
        final /* synthetic */ FinStoreConfig $finStoreConfig;
        final /* synthetic */ String $userId;

        C02931(FinCallback finCallback, FinStoreConfig finStoreConfig, String str, String str2, FavoriteAppletListRequest favoriteAppletListRequest) {
            this.$callback = finCallback;
            this.$finStoreConfig = finStoreConfig;
            this.$userId = str;
            this.$encryptedUserId = str2;
            this.$favoriteAppletListRequest = favoriteAppletListRequest;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.$finStoreConfig);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.a(json, this.$userId, this.$encryptedUserId, Integer.valueOf(this.$favoriteAppletListRequest.getPageNo()), Integer.valueOf(this.$favoriteAppletListRequest.getPageSize())).a(new d<ApiResponse<FavoriteAppletListResp>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$getFavoriteApplets$1$onFailure$1
                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call2, Throwable t2) {
                    Intrinsics.checkParameterIsNotNull(call2, "call");
                    Intrinsics.checkParameterIsNotNull(t2, "t");
                    FinAppManager.C02931 c02931 = this.this$0;
                    c02931.$callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(FinAppManager.this.application, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call2, l<ApiResponse<FavoriteAppletListResp>> response) {
                    Intrinsics.checkParameterIsNotNull(call2, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (!response.d()) {
                        ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                        FinAppManager.C02931 c02931 = this.this$0;
                        c02931.$callback.onError(apiErrorConvert.getErrorLocalCode(FinAppManager.this.application), apiErrorConvert.getErrorMsg(FinAppManager.this.application));
                    } else {
                        FinCallback finCallback = this.this$0.$callback;
                        ApiResponse<FavoriteAppletListResp> apiResponseA = response.a();
                        if (apiResponseA == null) {
                            Intrinsics.throwNpe();
                        }
                        finCallback.onSuccess(apiResponseA.getData());
                    }
                }
            });
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, l<ApiResponse<FavoriteAppletListResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.d()) {
                AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                String json = CommonKt.getGSon().toJson(this.$finStoreConfig);
                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                appletApiA.a(json, this.$userId, this.$encryptedUserId, Integer.valueOf(this.$favoriteAppletListRequest.getPageNo()), Integer.valueOf(this.$favoriteAppletListRequest.getPageSize())).a(new d<ApiResponse<FavoriteAppletListResp>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$getFavoriteApplets$1$onResponse$1
                    @Override // com.finogeeks.lib.applet.f.e.d
                    public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call2, Throwable t) {
                        Intrinsics.checkParameterIsNotNull(call2, "call");
                        Intrinsics.checkParameterIsNotNull(t, "t");
                        FinAppManager.C02931 c02931 = this.this$0;
                        c02931.$callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(FinAppManager.this.application, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                    }

                    @Override // com.finogeeks.lib.applet.f.e.d
                    public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call2, l<ApiResponse<FavoriteAppletListResp>> response2) {
                        Intrinsics.checkParameterIsNotNull(call2, "call");
                        Intrinsics.checkParameterIsNotNull(response2, "response");
                        if (!response2.d()) {
                            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response2);
                            FinAppManager.C02931 c02931 = this.this$0;
                            c02931.$callback.onError(apiErrorConvert.getErrorLocalCode(FinAppManager.this.application), apiErrorConvert.getErrorMsg(FinAppManager.this.application));
                        } else {
                            FinCallback finCallback = this.this$0.$callback;
                            ApiResponse<FavoriteAppletListResp> apiResponseA = response2.a();
                            if (apiResponseA == null) {
                                Intrinsics.throwNpe();
                            }
                            finCallback.onSuccess(apiResponseA.getData());
                        }
                    }
                });
                return;
            }
            FinCallback finCallback = this.$callback;
            ApiResponse<FavoriteAppletListResp> apiResponseA = response.a();
            if (apiResponseA == null) {
                Intrinsics.throwNpe();
            }
            finCallback.onSuccess(apiResponseA.getData());
        }
    }

    public FinAppManager(Application application, FinAppConfig finAppConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        this.application = application;
        this.finAppConfig = finAppConfig;
        this.loadingApplets = new CopyOnWriteArraySet<>();
        this.finStores = LazyKt.lazy(new Function0<FinStores>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$finStores$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinStores invoke() {
                return new FinStores(this.this$0.application, this.this$0.finAppConfig);
            }
        });
        this.usedAppletStore = LazyKt.lazy(new Function0<n>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$usedAppletStore$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final n invoke() {
                return this.this$0.getStoreManager().e();
            }
        });
        this.appletCallbacks = new LinkedHashMap();
        this.finAppletComparator = LazyKt.lazy(new Function0<Comparator<FinApplet>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$finAppletComparator$2
            @Override // kotlin.jvm.functions.Function0
            public final Comparator<FinApplet> invoke() {
                final Comparator<T> comparator = new Comparator<T>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$finAppletComparator$2$$special$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((FinApplet) t2).getTimeLastUsed()), Long.valueOf(((FinApplet) t).getTimeLastUsed()));
                    }
                };
                return new Comparator<T>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$finAppletComparator$2$$special$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator.compare(t, t2);
                        return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((FinApplet) t2).getNumberUsed()), Integer.valueOf(((FinApplet) t).getNumberUsed()));
                    }
                };
            }
        });
        this.finAppletInfoDecryptor = LazyKt.lazy(new Function0<FinAppletInfoDecryptor>() { // from class: com.finogeeks.lib.applet.client.FinAppManager$finAppletInfoDecryptor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinAppletInfoDecryptor invoke() {
                return new FinAppletInfoDecryptor(this.this$0.finAppConfig);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkFinStore(boolean z, Context context, IFinStore iFinStore, String str, FinAppInfo finAppInfo, boolean z2, boolean z3, boolean z4, boolean z5, FinCallback<?> finCallback, ComponentCallback componentCallback) {
        if (iFinStore != null && (!z || com.finogeeks.lib.applet.i.sdk.b.a.b(context, iFinStore.getI(), this.finAppConfig.getInitConfigVerifyHandler(), this.finAppConfig.getFinkey()))) {
            return true;
        }
        doOnAppletStartFail(context, iFinStore != null ? iFinStore.getI() : null, finAppInfo, z2, z3, z4, z5, str, Error.ErrorCodeAppApiServerMismatched, R.string.fin_applet_applet_api_server_mismatched_message, finCallback, componentCallback);
        return false;
    }

    private final boolean checkStartAppInterval(Context context, String codeId, String appId, FinCallback<?> callback) {
        final String str;
        FinAppProcess finAppProcessA;
        if (codeId != null) {
            str = codeId;
        } else {
            if (appId == null) {
                Intrinsics.throwNpe();
            }
            str = appId;
        }
        if (!this.loadingApplets.contains(str)) {
            this.loadingApplets.add(str);
            f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.client.FinAppManager.checkStartAppInterval.1
                @Override // java.lang.Runnable
                public final void run() {
                    FinAppManager.this.loadingApplets.remove(str);
                    FLog.d$default(FinAppManager.TAG, "loadingApplets : " + FinAppManager.this.loadingApplets, null, 4, null);
                }
            }, 2000L);
            return true;
        }
        if (codeId != null) {
            finAppProcessA = FinAppProcessPool.d.b(codeId);
        } else {
            FinAppProcessPool finAppProcessPool = FinAppProcessPool.d;
            if (appId == null) {
                Intrinsics.throwNpe();
            }
            finAppProcessA = FinAppProcessPool.a(finAppProcessPool, appId, false, 2, null);
        }
        if (finAppProcessA != null) {
            return true;
        }
        if (callback != null) {
            callback.onError(Error.ErrorCodeAppletStarting, u.a(ContextKt.getLocalResString(context, R.string.fin_applet_error_code_applet_starting, new Object[0]), null, 1, null));
        }
        return false;
    }

    private final void deleteAppletSharedPrefs(List<String> appIds) {
        File file;
        if (appIds == null || appIds.isEmpty()) {
            return;
        }
        boolean z = Build.VERSION.SDK_INT >= 24;
        if (z) {
            file = new File(this.application.getDataDir(), "shared_prefs");
        } else {
            File cacheDir = this.application.getCacheDir();
            Intrinsics.checkExpressionValueIsNotNull(cacheDir, "application.cacheDir");
            file = new File(cacheDir.getParentFile(), "shared_prefs");
        }
        File[] fileArrListFiles = file.listFiles();
        ArrayList<File> arrayList = null;
        if (fileArrListFiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File guessPrefsFile : fileArrListFiles) {
                if (!(appIds instanceof Collection) || !appIds.isEmpty()) {
                    for (String str : appIds) {
                        Intrinsics.checkExpressionValueIsNotNull(guessPrefsFile, "guessPrefsFile");
                        String name = guessPrefsFile.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name, "guessPrefsFile.name");
                        if (StringsKt.startsWith$default(name, str, false, 2, (Object) null)) {
                            arrayList2.add(guessPrefsFile);
                            break;
                        }
                    }
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            for (File it : arrayList) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                String name2 = it.getName();
                Intrinsics.checkExpressionValueIsNotNull(name2, "it.name");
                String strReplace = StringsKt.replace(name2, ".xml", "", true);
                this.application.getSharedPreferences(strReplace, 4).edit().clear().apply();
                if (z) {
                    this.application.deleteSharedPreferences(strReplace);
                } else {
                    it.delete();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0253  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01da  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:95:0x0243  */
    /* JADX WARN: Code duplicated, block: B:98:0x024a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void dispatchToDecrypt(Context context, DecryptFinAppletRequest request, FinCallback<?> callback, ComponentCallback componentCallback) {
        String strG;
        String strG2;
        FinAppletInfoDecryptor.b bVarDecryptWith$finapplet_release = request.decryptWith$finapplet_release(getFinAppletInfoDecryptor());
        FinAppInfo finAppInfo$finapplet_release = request.toFinAppInfo$finapplet_release();
        if (!bVarDecryptWith$finapplet_release.d()) {
            Integer numB = bVarDecryptWith$finapplet_release.b();
            int iIntValue = numB != null ? numB.intValue() : Error.ErrorCodeUnknown;
            Integer numC = bVarDecryptWith$finapplet_release.c();
            doOnAppletStartFail(context, request, null, finAppInfo$finapplet_release, "", iIntValue, numC != null ? numC.intValue() : R.string.fin_applet_error_code_unknown, callback, componentCallback);
        }
        StartAppletDecryptInfo startAppletDecryptInfoA = bVarDecryptWith$finapplet_release.a();
        if (startAppletDecryptInfoA == null) {
            Intrinsics.throwNpe();
        }
        String type = startAppletDecryptInfoA.getType();
        if (type == null || StringsKt.isBlank(type)) {
            doOnAppletStartFail(context, request, null, finAppInfo$finapplet_release, "", Error.ErrorCodeAppInfoTypeEmpty, R.string.fin_applet_app_type_is_missing, callback, componentCallback);
            return;
        }
        if ((!Intrinsics.areEqual(type, "trial")) && (!Intrinsics.areEqual(type, "temporary")) && (!Intrinsics.areEqual(type, "remoteDebug")) && (!Intrinsics.areEqual(type, "review")) && (!Intrinsics.areEqual(type, "release")) && (!Intrinsics.areEqual(type, "development"))) {
            doOnAppletStartFail(context, request, null, finAppInfo$finapplet_release, "", Error.ErrorCodeAppInfoTypeNotKnow, R.string.fin_applet_app_type_is_invalid, callback, componentCallback);
            return;
        }
        String strG3 = u.g(startAppletDecryptInfoA.getApiServer());
        IFinStore iFinStoreA = getFinStores().a(strG3);
        if (checkFinStore(true, context, request, iFinStoreA, strG3, finAppInfo$finapplet_release, callback, componentCallback) && type != null) {
            switch (type.hashCode()) {
                case -2093946451:
                    if (!type.equals("remoteDebug")) {
                    }
                    strG2 = u.g(startAppletDecryptInfoA.getCodeId());
                    if (StringsKt.isBlank(strG2)) {
                        if (iFinStoreA == null) {
                            Intrinsics.throwNpe();
                        }
                        doOnAppletStartFail(context, request, iFinStoreA.getI(), finAppInfo$finapplet_release, strG3, Error.ErrorCodeCodeIdInvalid, R.string.fin_applet_code_id_is_invalid, callback, componentCallback);
                        break;
                    } else if (checkStartAppInterval(context, strG2, null, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 com.finogeeks.lib.applet.interfaces.FinCallback<?>
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 686
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.client.FinAppManager.dispatchToDecrypt(android.content.Context, com.finogeeks.lib.applet.sdk.api.request.DecryptFinAppletRequest, com.finogeeks.lib.applet.interfaces.FinCallback, com.finogeeks.lib.applet.sdk.component.ComponentCallback):void");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r1v16, types: [T, java.lang.String] */
                private final void dispatchToLocal(Context context, LocalFinAppletRequest request, FinCallback<?> callback) {
                    IFinStore iFinStore;
                    FinAppUnzippedInfo finAppUnzippedInfoD;
                    FinAppInfo finAppInfo$finapplet_release = request.toFinAppInfo$finapplet_release();
                    String appId = finAppInfo$finapplet_release.getAppId();
                    String appType = finAppInfo$finapplet_release.getAppType();
                    if (appType == null || appType.length() == 0) {
                        finAppInfo$finapplet_release.setAppType("release");
                    }
                    boolean zIsSingleTask = request.isSingleTask();
                    boolean zIsSingleProcess = request.isSingleProcess();
                    List<String> appApiWhiteList = request.getAppApiWhiteList();
                    LocalFinAppletRequest.AppletStartConfig applet = request.getApplet();
                    Boolean boolValueOf = applet != null ? Boolean.valueOf(applet.getAppletUseCache()) : null;
                    boolean frameworkUseCache = request.getFrameworkUseCache();
                    LocalFinAppletRequest.AppletStartConfig applet2 = request.getApplet();
                    String appletPath = applet2 != null ? applet2.getAppletPath() : null;
                    String frameworkPath = request.getFrameworkPath();
                    LocalFinAppletRequest.AppletStartConfig applet3 = request.getApplet();
                    String appletPassword = applet3 != null ? applet3.getAppletPassword() : null;
                    IExtensionApiManager extensionApiManager = FinAppClient.INSTANCE.getExtensionApiManager();
                    Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
                    extensionApiManager.setLocalAppletApiWhiteList(appId, appApiWhiteList);
                    FinAppClient.INSTANCE.getExtensionWebApiManager().setLocalAppletApiWhiteList(appId, appApiWhiteList);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = request.getApiServer();
                    IFinStore iFinStoreA = u.b((CharSequence) objectRef.element) ? getFinStores().a((String) objectRef.element) : getFinStores().a();
                    if (iFinStoreA != null) {
                        objectRef.element = iFinStoreA.getI().getApiServer();
                        iFinStore = iFinStoreA;
                    } else {
                        iFinStore = null;
                    }
                    FinAppInfo finAppInfo$finapplet_release2 = request.toFinAppInfo$finapplet_release();
                    final String str = appletPath;
                    if (checkFinStore(false, context, request, iFinStore, u.g((String) objectRef.element), finAppInfo$finapplet_release2, callback, null)) {
                        final C02841 c02841 = new C02841(context, request, iFinStore, finAppInfo$finapplet_release2, objectRef, callback);
                        com.finogeeks.lib.applet.i.sdk.b bVar = com.finogeeks.lib.applet.i.sdk.b.a;
                        if (iFinStore == null) {
                            Intrinsics.throwNpe();
                        }
                        if (!bVar.a(context, iFinStore.getI(), this.finAppConfig.getInitConfigVerifyHandler(), this.finAppConfig.getFinkey())) {
                            c02841.invoke(Error.ErrorCodeOfflineAppKeyInvalid, R.string.fin_applet_error_code_offline_app_key_invalid);
                            return;
                        }
                        if (checkStartAppInterval(context, null, appId, callback)) {
                            String sdkKey = iFinStore.getH().getSdkKey();
                            Intrinsics.checkExpressionValueIsNotNull(sdkKey, "finStore.finAppConfig.sdkKey");
                            String sdkSecret = iFinStore.getH().getSdkSecret();
                            Intrinsics.checkExpressionValueIsNotNull(sdkSecret, "finStore.finAppConfig.sdkSecret");
                            String apiPrefix = iFinStore.getH().getApiPrefix();
                            Intrinsics.checkExpressionValueIsNotNull(apiPrefix, "finStore.finAppConfig.apiPrefix");
                            String sdkFingerprint = iFinStore.getH().getSdkFingerprint();
                            Intrinsics.checkExpressionValueIsNotNull(sdkFingerprint, "finStore.finAppConfig.sdkFingerprint");
                            finAppInfo$finapplet_release.setFinStoreConfig(new FinStoreConfig(sdkKey, sdkSecret, FinStoreConfig.LOCAL_FIN_STORE_NAME, FinStoreConfig.LOCAL_FIN_STORE_NAME, apiPrefix, sdkFingerprint, FinAppConfig.ENCRYPTION_TYPE_MD5, false, false, 384, null));
                            final C02852 c02852 = new C02852(callback, appId, context, finAppInfo$finapplet_release, appApiWhiteList, zIsSingleTask, zIsSingleProcess, request);
                            final AnonymousClass3 anonymousClass3 = new AnonymousClass3(str, c02841, frameworkPath, finAppInfo$finapplet_release, context, appId, appletPassword, boolValueOf, c02852);
                            FinAppProcessPool finAppProcessPool = FinAppProcessPool.d;
                            String appId2 = finAppInfo$finapplet_release.getAppId();
                            Intrinsics.checkExpressionValueIsNotNull(appId2, "appInfo.appId");
                            if (FinAppProcessPool.a(finAppProcessPool, appId2, false, 2, null) == null && (finAppUnzippedInfoD = c1.d(context, finAppInfo$finapplet_release.getFinStoreConfig().getStoreName(), finAppInfo$finapplet_release.getFrameworkVersion(), finAppInfo$finapplet_release.getAppId())) != null) {
                                File miniAppDir = c1.a(context, finAppInfo$finapplet_release.getFinStoreConfig().getStoreName(), finAppInfo$finapplet_release.getFrameworkVersion(), finAppInfo$finapplet_release.getAppId());
                                if (miniAppDir.exists() && !TextUtils.equals(finAppInfo$finapplet_release.getAppVersion(), finAppUnzippedInfoD.getAppVersion())) {
                                    Intrinsics.checkExpressionValueIsNotNull(miniAppDir, "miniAppDir");
                                    s.b(miniAppDir.getPath());
                                }
                            }
                            if (!frameworkUseCache || !c1.p(context, FinStoreConfig.LOCAL_FIN_STORE_NAME_MD5, FrameworkInfo.FRAMEWORK_EMPTY_VERSION)) {
                                com.finogeeks.lib.applet.sync.d.a(context, frameworkPath, new com.finogeeks.lib.applet.n.d.a() { // from class: com.finogeeks.lib.applet.client.FinAppManager.dispatchToLocal.5
                                    @Override // com.finogeeks.lib.applet.n.d.a
                                    public final void onResult(boolean z) {
                                        if (!z) {
                                            c02841.invoke(Error.ErrorCodeOfflineFrameworkUnZipError, R.string.fin_applet_offline_framework_unzip_failed);
                                        } else if (str == null) {
                                            c02852.invoke2();
                                        } else {
                                            anonymousClass3.invoke2();
                                        }
                                    }
                                });
                            } else if (str == null) {
                                c02852.invoke2();
                            } else {
                                anonymousClass3.invoke2();
                            }
                        }
                    }
                }

                private final void dispatchToLocalInterface(Context context, LocalInterfaceFinAppletRequest request, FinCallback<?> callback) {
                    String apiServer;
                    IFinStore iFinStore;
                    String apiServer2 = request.getApiServer();
                    IFinStore iFinStoreA = apiServer2.length() > 0 ? getFinStores().a(apiServer2) : getFinStores().a();
                    if (iFinStoreA != null) {
                        apiServer = iFinStoreA.getI().getApiServer();
                        iFinStore = iFinStoreA;
                    } else {
                        apiServer = apiServer2;
                        iFinStore = null;
                    }
                    FinAppInfo finAppInfo$finapplet_release = request.toFinAppInfo$finapplet_release();
                    if (checkFinStore(false, context, request, iFinStore, apiServer, finAppInfo$finapplet_release, callback, null)) {
                        com.finogeeks.lib.applet.i.sdk.b bVar = com.finogeeks.lib.applet.i.sdk.b.a;
                        if (iFinStore == null) {
                            Intrinsics.throwNpe();
                        }
                        if (!bVar.a(context, iFinStore.getI(), this.finAppConfig.getInitConfigVerifyHandler(), this.finAppConfig.getFinkey())) {
                            doOnAppletStartFail(context, request, iFinStore.getI(), finAppInfo$finapplet_release, apiServer, Error.ErrorCodeOfflineAppKeyInvalid, R.string.fin_applet_error_code_offline_app_key_invalid, callback, null);
                            return;
                        }
                        String appId = request.getAppId();
                        if (checkStartAppInterval(context, null, appId, callback)) {
                            this.appletCallbacks.put(appId, callback);
                            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
                            finAppInfo$finapplet_release.setFinStoreConfig(iFinStore.getI());
                            finAppAIDLRouter.a(context, finAppInfo$finapplet_release, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : null, request.isSingleTask(), request.isSingleProcess(), request.getEnableMultiSameApplet(), (FinCallback<?>) callback, (264 & 256) != 0 ? null : null, (264 & 512) != 0 ? false : request.getEnableMultiComponent());
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                static /* synthetic */ void dispatchToLocalInterface$default(FinAppManager finAppManager, Context context, LocalInterfaceFinAppletRequest localInterfaceFinAppletRequest, FinCallback finCallback, int i, Object obj) {
                    if ((i & 4) != 0) {
                        finCallback = null;
                    }
                    finAppManager.dispatchToLocalInterface(context, localInterfaceFinAppletRequest, finCallback);
                }

                private final void dispatchToQrCode(final Context context, final QrCodeFinAppletRequest request, final FinCallback<?> callback, final ComponentCallback componentCallback) {
                    final String qrCode = request.getQrCode();
                    FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                    getFinAppletInfoDecryptor().a(context, qrCode, finAppConfig != null ? finAppConfig.getFinStoreConfigs() : null, new FinSimpleCallback<StartAppletDecryptRequest>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.dispatchToQrCode.1
                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onError(int code, String error) {
                            FinCallback finCallback = callback;
                            if (finCallback != null) {
                                finCallback.onError(code, error);
                            }
                        }

                        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                        public void onSuccess(StartAppletDecryptRequest result) {
                            Field[] declaredFields;
                            Field it;
                            Intrinsics.checkParameterIsNotNull(result, "result");
                            FinAppManager finAppManager = FinAppManager.this;
                            Context context2 = context;
                            DecryptFinAppletRequest decryptFinAppletRequest = new DecryptFinAppletRequest(result.getInfo(), qrCode);
                            decryptFinAppletRequest.setProcessMode(request.getProcessMode());
                            decryptFinAppletRequest.setTaskMode(request.getTaskMode());
                            decryptFinAppletRequest.setForceUpdate(request.getForceUpdate());
                            decryptFinAppletRequest.setSchemes(request.getSchemes());
                            decryptFinAppletRequest.setReplaceUrlMap(request.getReplaceUrlMap());
                            decryptFinAppletRequest.setHideMiniProgramCloseButton(request.getHideMiniProgramCloseButton());
                            decryptFinAppletRequest.setHideMiniProgramMoreButton(request.getHideMiniProgramMoreButton());
                            decryptFinAppletRequest.setFrom(request.getFrom());
                            decryptFinAppletRequest.setAppTitle(request.getAppTitle());
                            decryptFinAppletRequest.setAppAvatar(request.getAppAvatar());
                            decryptFinAppletRequest.setReLaunchMode(request.getReLaunchMode());
                            decryptFinAppletRequest.setDisableTbs(request.getDisableTbs());
                            decryptFinAppletRequest.setEnableHoleRender(request.getEnableHoleRender());
                            decryptFinAppletRequest.setEnableMultiComponent(request.getEnableMultiComponent());
                            if (request.getEnableMultiSameApplet()) {
                                try {
                                    Class<? super Object> superclass = decryptFinAppletRequest.getClass().getSuperclass();
                                    if (superclass != null && (declaredFields = superclass.getDeclaredFields()) != null) {
                                        int length = declaredFields.length;
                                        int i = 0;
                                        while (true) {
                                            if (i >= length) {
                                                it = null;
                                                break;
                                            }
                                            it = declaredFields[i];
                                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                            if (Intrinsics.areEqual(it.getName(), "enableMultiSameApplet")) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        }
                                        if (it != null) {
                                            it.setAccessible(true);
                                            it.set(decryptFinAppletRequest, true);
                                        }
                                    }
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                            }
                            Integer themeStyle = request.getThemeStyle();
                            if (themeStyle != null) {
                                decryptFinAppletRequest.setThemeStyle(themeStyle.intValue());
                            }
                            Integer backgroundColorContent = request.getBackgroundColorContent();
                            if (backgroundColorContent != null) {
                                decryptFinAppletRequest.setBackgroundColorContent(backgroundColorContent.intValue());
                            }
                            decryptFinAppletRequest.set_componentAllowLoadApplet(request.get_componentAllowLoadApplet());
                            finAppManager.dispatchToDecrypt(context2, decryptFinAppletRequest, callback, componentCallback);
                        }
                    });
                }

                static /* synthetic */ void dispatchToQrCode$default(FinAppManager finAppManager, Context context, QrCodeFinAppletRequest qrCodeFinAppletRequest, FinCallback finCallback, ComponentCallback componentCallback, int i, Object obj) {
                    if ((i & 8) != 0) {
                        componentCallback = null;
                    }
                    finAppManager.dispatchToQrCode(context, qrCodeFinAppletRequest, finCallback, componentCallback);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final void dispatchToRemote(boolean checkFinStore, Context context, RemoteFinAppletRequest request, FinCallback<?> callback, ComponentCallback componentCallback) {
                    String apiServer;
                    IFinStore iFinStore;
                    String apiServer2 = request.getApiServer();
                    IFinStore iFinStoreA = apiServer2.length() > 0 ? getFinStores().a(apiServer2) : getFinStores().a();
                    if (iFinStoreA != null) {
                        apiServer = iFinStoreA.getI().getApiServer();
                        iFinStore = iFinStoreA;
                    } else {
                        apiServer = apiServer2;
                        iFinStore = null;
                    }
                    FinAppInfo finAppInfo$finapplet_release = request.toFinAppInfo$finapplet_release();
                    if (!checkFinStore || checkFinStore(true, context, request, iFinStore, apiServer, finAppInfo$finapplet_release, callback, componentCallback)) {
                        String appId = request.getAppId();
                        if (StringsKt.isBlank(appId)) {
                            if (iFinStore == null) {
                                Intrinsics.throwNpe();
                            }
                            doOnAppletStartFail(context, request, iFinStore.getI(), finAppInfo$finapplet_release, apiServer, Error.ErrorCodeAppIdInvalid, R.string.fin_applet_app_id_is_invalid, callback, componentCallback);
                        } else if (checkStartAppInterval(context, null, appId, callback)) {
                            this.appletCallbacks.put(appId, callback);
                            FinAppAIDLRouter finAppAIDLRouter = FinAppAIDLRouter.h;
                            if (iFinStore == null) {
                                Intrinsics.throwNpe();
                            }
                            finAppInfo$finapplet_release.setFinStoreConfig(iFinStore.getI());
                            finAppAIDLRouter.a(context, finAppInfo$finapplet_release, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : null, request.isSingleTask(), request.isSingleProcess(), request.getEnableMultiSameApplet(), (FinCallback<?>) callback, (264 & 256) != 0 ? null : componentCallback, (264 & 512) != 0 ? false : request.getEnableMultiComponent());
                        }
                    }
                }

                private final void dispatchToRemoteWithPreload(Context context, RemoteFinAppletRequest request, FinCallback<?> callback, ComponentCallback componentCallback) {
                    String apiServer = request.getApiServer();
                    IFinStore iFinStoreA = apiServer.length() > 0 ? getFinStores().a(apiServer) : getFinStores().a();
                    if (iFinStoreA != null) {
                        apiServer = iFinStoreA.getI().getApiServer();
                    } else {
                        iFinStoreA = null;
                    }
                    IFinStore iFinStore = iFinStoreA;
                    FinAppInfo finAppInfo$finapplet_release = request.toFinAppInfo$finapplet_release();
                    if (checkFinStore(true, context, request, iFinStore, apiServer, finAppInfo$finapplet_release, callback, componentCallback)) {
                        String appId = request.getAppId();
                        if (StringsKt.isBlank(appId)) {
                            if (iFinStore == null) {
                                Intrinsics.throwNpe();
                            }
                            doOnAppletStartFail(context, request, iFinStore.getI(), finAppInfo$finapplet_release, apiServer, Error.ErrorCodeAppIdInvalid, R.string.fin_applet_app_id_is_invalid, callback, componentCallback);
                            return;
                        }
                        String offlineLibraryPath = request.getOfflineLibraryPath();
                        String offlineAppletPath = request.getOfflineAppletPath();
                        if (iFinStore == null) {
                            Intrinsics.throwNpe();
                        }
                        if (offlineLibraryPath == null) {
                            Intrinsics.throwNpe();
                        }
                        iFinStore.a(context, apiServer, offlineLibraryPath, new C02871(iFinStore, context, appId, offlineAppletPath, request, callback, componentCallback));
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.CharSequence, java.lang.String] */
                public final void dispatchToTrial(final Context context, final DecryptFinAppletRequest decryptFinAppletRequest, final FinAppInfo finAppInfo, StartAppletDecryptInfo startAppletDecryptInfo, IFinStore iFinStore, FinCallback<?> finCallback, ComponentCallback componentCallback) {
                    finAppInfo.setFinStoreConfig(iFinStore.getI());
                    final ?? G = u.g(startAppletDecryptInfo.getCodeId());
                    if (StringsKt.isBlank(G)) {
                        doOnAppletStartFail(context, decryptFinAppletRequest, iFinStore.getI(), finAppInfo, iFinStore.getI().getApiServer(), Error.ErrorCodeCodeIdInvalid, R.string.fin_applet_code_id_is_invalid, finCallback, componentCallback);
                        return;
                    }
                    if (componentCallback != null) {
                        FinAppAIDLRouter.h.a(context, finAppInfo, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : null, decryptFinAppletRequest.isSingleTask(), decryptFinAppletRequest.isSingleProcess(), decryptFinAppletRequest.getEnableMultiSameApplet(), (FinCallback<?>) finCallback, (264 & 256) != 0 ? null : componentCallback, (264 & 512) != 0 ? false : decryptFinAppletRequest.getEnableMultiComponent());
                        return;
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = u.g(startAppletDecryptInfo.getAppId());
                    if (StringsKt.isBlank((String) objectRef.element)) {
                        objectRef.element = G;
                    }
                    final C02881 c02881 = new C02881(objectRef, context);
                    if (c.b(context)) {
                        iFinStore.e().a(finAppInfo.getFrom(), false, decryptFinAppletRequest.get_componentAllowLoadApplet(), (String) G, startAppletDecryptInfo.getSequence(), "trial", u.g(startAppletDecryptInfo.getMopQrCodeSign()), (FinApplet) null, (Function1<? super FinApplet, Unit>) new Function1<FinApplet, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.dispatchToTrial.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) {
                                invoke2(finApplet);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FinApplet result) {
                                Intrinsics.checkParameterIsNotNull(result, "result");
                                finAppInfo.setAppId(result.getId());
                                finAppInfo.setCodeId(u.a(result.getCodeId(), G));
                                finAppInfo.setUserId(result.getDeveloper());
                                finAppInfo.setDeveloperStatus(result.getDeveloperStatus());
                                finAppInfo.setAppAvatar(result.getIcon());
                                finAppInfo.setAppDescription(result.getDescription());
                                finAppInfo.setCoreDescription(result.getCoreDescription());
                                finAppInfo.setAppTitle(result.getName());
                                finAppInfo.setAppThumbnail(result.getThumbnail());
                                finAppInfo.setAppVersion(result.getVersion());
                                finAppInfo.setAppVersionDescription(result.getVersionDescription());
                                finAppInfo.setSequence(Integer.valueOf(result.getSequence()));
                                finAppInfo.setGrayVersion(Boolean.valueOf(result.getInGrayRelease()));
                                finAppInfo.setGroupId(result.getGroupId());
                                finAppInfo.setGroupName(result.getGroupName());
                                finAppInfo.setInfo(result.getInfo());
                                finAppInfo.setFrameworkInfo(result.getFrameworkInfo());
                                finAppInfo.setUrl(result.getUrl());
                                finAppInfo.setCreatedBy(result.getCreatedBy());
                                finAppInfo.setCreatedTime(result.getCreatedTime());
                                finAppInfo.setMd5(result.getFileMd5());
                                finAppInfo.setPackages(result.getPackages());
                                finAppInfo.setWechatLoginInfo(result.getWechatLoginInfo());
                                finAppInfo.setAppTag(result.getAppTag());
                                finAppInfo.setPrivacySettingType(result.getPrivacySettingType());
                                finAppInfo.setProjectType(result.getProjectType());
                                finAppInfo.setPackageConfig(result.getPackageConfig());
                                finAppInfo.setFtpkgUrl(result.getFtpkgUrl());
                                finAppInfo.setFtpkgSha256(result.getFtpkgSha256());
                                finAppInfo.setPreFetchUrl(result.getPreFetchUrl());
                                finAppInfo.setBackgroundFetchUrl(result.getBackgroundFetchUrl());
                                FinAppManager finAppManager = FinAppManager.this;
                                String str = G;
                                String appId = finAppInfo.getAppId();
                                Intrinsics.checkExpressionValueIsNotNull(appId, "appInfo.appId");
                                finAppManager.updateAppletId(str, appId);
                                Context context2 = context;
                                String appId2 = finAppInfo.getAppId();
                                Intrinsics.checkExpressionValueIsNotNull(appId2, "appInfo.appId");
                                IntentsKt.a(context2, appId2, finAppInfo, decryptFinAppletRequest.isSingleTask(), decryptFinAppletRequest.isSingleProcess(), decryptFinAppletRequest.getEnableMultiSameApplet());
                            }
                        }, (Function1<? super ApiError, Unit>) new Function1<ApiError, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.dispatchToTrial.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
                                invoke2(apiError);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(ApiError it) {
                                Intrinsics.checkParameterIsNotNull(it, "it");
                                c02881.invoke(it.getErrorLocalCode(context), it.getErrorTitle(context), it.getErrorMsg(context), true);
                            }
                        });
                    } else {
                        c02881.invoke(10001, "", ContextKt.getLocalResString(context, R.string.fin_applet_network_cannot_connect, new Object[0]), true);
                    }
                }

                private final void doOnAppletStartFail(Context context, FinStoreConfig finStoreConfig, FinAppInfo finAppInfo, boolean isSingleTask, boolean isSingleProcess, boolean enableMultiSameApplet, boolean enableMultiComponent, String apiUrl, int errCode, int desc, FinCallback<?> callback, ComponentCallback componentCallback) {
                    String strB = u.b(ContextKt.getLocalResString(context, desc, new Object[0]), this.finAppConfig.getAppletText());
                    if (callback != null) {
                        callback.onError(errCode, strB);
                    }
                    if (finAppInfo.getFinStoreConfig() == null) {
                        finAppInfo.setFinStoreConfig(finStoreConfig != null ? finStoreConfig : new FinStoreConfig("", "", apiUrl, apiUrl, "", "", "", false, false, 256, null));
                    }
                    FinAppAIDLRouter.h.a(context, finAppInfo, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : new Error(errCode, "", strB), isSingleTask, isSingleProcess, enableMultiSameApplet, (FinCallback<?>) callback, (264 & 256) != 0 ? null : componentCallback, (264 & 512) != 0 ? false : enableMultiComponent);
                }

                private final void doOnTrailAppletStartFail(Context context, String appId, int errCode, int titleRes, int messageRes, FinCallback<?> callback) {
                    String string = context.getString(titleRes);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(titleRes)");
                    String strB = u.b(string, this.finAppConfig.getAppletText());
                    String string2 = context.getString(messageRes);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(messageRes)");
                    String strB2 = u.b(string2, this.finAppConfig.getAppletText());
                    if (callback != null) {
                        callback.onError(errCode, strB2);
                    }
                    IntentsKt.a(context, appId, new Error(errCode, strB, strB2));
                }

                private final a getAppletExtInfoStore() {
                    return getStoreManager().a();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final b getAppletStore() {
                    return getStoreManager().b();
                }

                private final Comparator<FinApplet> getFinAppletComparator() {
                    Lazy lazy = this.finAppletComparator;
                    KProperty kProperty = $$delegatedProperties[2];
                    return (Comparator) lazy.getValue();
                }

                private final FinAppletInfoDecryptor getFinAppletInfoDecryptor() {
                    Lazy lazy = this.finAppletInfoDecryptor;
                    KProperty kProperty = $$delegatedProperties[3];
                    return (FinAppletInfoDecryptor) lazy.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final FinStores getFinStores() {
                    Lazy lazy = this.finStores;
                    KProperty kProperty = $$delegatedProperties[0];
                    return (FinStores) lazy.getValue();
                }

                private final com.finogeeks.lib.applet.d.filestore.h getPrivacySettingStore() {
                    return getStoreManager().c();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final StoreManager getStoreManager() {
                    return StoreManager.n.a(this.application, false);
                }

                private final n getUsedAppletStore() {
                    Lazy lazy = this.usedAppletStore;
                    KProperty kProperty = $$delegatedProperties[1];
                    return (n) lazy.getValue();
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ void startApplet$default(FinAppManager finAppManager, Context context, IFinAppletRequest iFinAppletRequest, FinCallback finCallback, ComponentCallback componentCallback, int i, Object obj) {
                    if ((i & 4) != 0) {
                        finCallback = null;
                    }
                    if ((i & 8) != 0) {
                        componentCallback = null;
                    }
                    finAppManager.startApplet(context, iFinAppletRequest, finCallback, componentCallback);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ void startTrialAppDirectly$default(FinAppManager finAppManager, Context context, FinAppInfo finAppInfo, boolean z, boolean z2, boolean z3, FinCallback finCallback, int i, Object obj) {
                    if ((i & 32) != 0) {
                        finCallback = null;
                    }
                    finAppManager.startTrialAppDirectly(context, finAppInfo, z, z2, z3, finCallback);
                }

                public final /* synthetic */ void checkLicenseConfig$finapplet_release(String apiServer, final com.finogeeks.lib.applet.ipc.f callback) {
                    Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    IFinStore iFinStoreA = getFinStores().a(apiServer);
                    if (iFinStoreA != null) {
                        final LicenseConfigManager licenseConfigManagerA = iFinStoreA.a();
                        licenseConfigManagerA.a(new LicenseConfigManager.b() { // from class: com.finogeeks.lib.applet.client.FinAppManager$checkLicenseConfig$1
                            @Override // com.finogeeks.lib.applet.modules.common.LicenseConfigManager.b
                            public void onFinished(boolean localLicenseExists, boolean isRemote) {
                                CheckLicenseResult checkLicenseResult = new CheckLicenseResult();
                                if (isRemote && !localLicenseExists) {
                                    checkLicenseResult.setLicenseRequestSuccess(false);
                                    callback.onSuccess(CommonKt.getGSon().toJson(checkLicenseResult));
                                    return;
                                }
                                checkLicenseResult.setApiUrlValid(licenseConfigManagerA.d());
                                if (licenseConfigManagerA.a() && !licenseConfigManagerA.c()) {
                                    checkLicenseResult.setAndroidDeviceEnable(false);
                                }
                                if (licenseConfigManagerA.a() && !licenseConfigManagerA.e()) {
                                    checkLicenseResult.setDeviceAllowed(false);
                                }
                                checkLicenseResult.setAppStoreNumValid(this.this$0.getFinStores().c());
                                callback.onSuccess(CommonKt.getGSon().toJson(checkLicenseResult));
                            }
                        });
                    }
                }

                public final void checkLicenseConfigWhenInit() {
                    Iterator<T> it = getFinStores().b().iterator();
                    while (it.hasNext()) {
                        LicenseConfigManager.a(((IFinStore) it.next()).a(), null, 1, null);
                    }
                }

                public final void checkPrivateApmReportWhenInit() {
                    Iterator<T> it = getFinStores().b().iterator();
                    while (it.hasNext()) {
                        new PrivateReporter(this.application, this.finAppConfig, (IFinStore) it.next()).b();
                    }
                }

                public final void clearApplets() {
                    new com.finogeeks.lib.applet.p012rest.cookiejar.persistence.b(this.application).a();
                    List<FinApplet> listE = getAppletStore().e();
                    if (listE == null) {
                        listE = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listE.iterator();
                    while (it.hasNext()) {
                        String id = ((FinApplet) it.next()).getId();
                        if (id != null) {
                            arrayList.add(id);
                        }
                    }
                    deleteAppletSharedPrefs(CollectionsKt.distinct(arrayList));
                    s.b(c1.c(this.application));
                    getAppletStore().a();
                    getPrivacySettingStore().a();
                    getUsedAppletStore().f();
                    getAppletExtInfoStore().a();
                    s.b(c1.e(this.application));
                }

                public final void clearUserCache(final String userId, Function0<Unit> completion) {
                    Intrinsics.checkParameterIsNotNull(completion, "completion");
                    if (userId == null || userId.length() == 0) {
                        FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
                        userId = u.g(finAppConfigA != null ? finAppConfigA.getUserId() : null);
                    }
                    List<FinApplet> listE = getAppletStore().e();
                    if (listE == null) {
                        listE = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listE.iterator();
                    while (it.hasNext()) {
                        String id = ((FinApplet) it.next()).getId();
                        if (id != null) {
                            arrayList.add(id);
                        }
                    }
                    for (String str : CollectionsKt.distinct(arrayList)) {
                        String localPreferenceName = AppletScopeManager.INSTANCE.getLocalPreferenceName(str, userId);
                        String scopePreferenceName = AppletScopeManager.INSTANCE.getScopePreferenceName(localPreferenceName);
                        String localMD5PreferenceName = AppletScopeManager.INSTANCE.getLocalMD5PreferenceName(str, userId);
                        String scopePreferenceName2 = AppletScopeManager.INSTANCE.getScopePreferenceName(localMD5PreferenceName);
                        PrefDelegate.g.a(this.application, localPreferenceName);
                        PrefDelegate.g.a(this.application, scopePreferenceName);
                        PrefDelegate.g.a(this.application, localMD5PreferenceName);
                        PrefDelegate.g.a(this.application, scopePreferenceName2);
                    }
                    getUsedAppletStore().a((Function1) new Function1<UsedApplet, Boolean>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.clearUserCache.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(UsedApplet usedApplet) {
                            return Boolean.valueOf(invoke2(usedApplet));
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final boolean invoke2(UsedApplet it2) {
                            Intrinsics.checkParameterIsNotNull(it2, "it");
                            return Intrinsics.areEqual(it2.getUserId(), userId);
                        }
                    });
                    completion.invoke();
                }

                public final void downloadApplets(Context context, String apiServer, List<String> appIds, FinSimpleCallback<List<AppletDownLoadInfo>> callback) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
                    Intrinsics.checkParameterIsNotNull(appIds, "appIds");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    downloadApplets(context, apiServer, appIds, true, callback);
                }

                public final String generateFinFilePath(String filePath, FinFilePathType pathType) {
                    Intrinsics.checkParameterIsNotNull(filePath, "filePath");
                    Intrinsics.checkParameterIsNotNull(pathType, "pathType");
                    if (TextUtils.isEmpty(filePath)) {
                        return null;
                    }
                    String strA = b0.a(filePath);
                    String strB = u.b(filePath);
                    int i = WhenMappings.$EnumSwitchMapping$0[pathType.ordinal()];
                    if (i == 1) {
                        return "finfile://usr/" + filePath;
                    }
                    if (i == 2) {
                        String str = "finfile://tmp_" + strA;
                        if (strB.length() <= 0) {
                            return str;
                        }
                        return str + '.' + strB;
                    }
                    if (i != 3) {
                        return filePath;
                    }
                    String str2 = "finfile://store_" + strA;
                    if (!u.b((CharSequence) strB)) {
                        return str2;
                    }
                    return str2 + '.' + strB;
                }

                public final FinAppInfo getAppInfo(String appId, FinAppletType appType, boolean forceReload) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(appType, "appType");
                    FinApplet finAppletA = getAppletStore().a(appId, appType, forceReload);
                    Object obj = null;
                    if (finAppletA == null) {
                        return null;
                    }
                    FinAppInfo finAppInfo = finAppletA.toFinAppInfo();
                    Intrinsics.checkExpressionValueIsNotNull(finAppInfo, "finAppInfo");
                    List<FinStoreConfig> finStoreConfigs = this.finAppConfig.getFinStoreConfigs();
                    Intrinsics.checkExpressionValueIsNotNull(finStoreConfigs, "finAppConfig.finStoreConfigs");
                    for (Object obj2 : finStoreConfigs) {
                        if (Intrinsics.areEqual(((FinStoreConfig) obj2).getApiServer(), finAppletA.getApiUrl())) {
                            obj = obj2;
                            break;
                        }
                    }
                    finAppInfo.setFinStoreConfig((FinStoreConfig) obj);
                    return finAppInfo;
                }

                public final FinApplet getApplet(String appId, FinAppletType appType) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(appType, "appType");
                    return getAppletStore().a(appId, appType, true);
                }

                public final String getAppletSourcePath(Context context, String appId) {
                    String j;
                    String frameworkVersion;
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    FinApplet finAppletA = getAppletStore().a(appId, FinAppletType.RELEASE);
                    String k = null;
                    FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
                    if (finAppletA == null && finAppProcessA == null) {
                        return null;
                    }
                    if (finAppletA == null || (j = finAppletA.getFinStoreName()) == null) {
                        j = finAppProcessA != null ? finAppProcessA.getJ() : null;
                    }
                    String strG = u.g(j);
                    if (finAppletA != null && (frameworkVersion = finAppletA.getFrameworkVersion()) != null) {
                        k = frameworkVersion;
                    } else if (finAppProcessA != null) {
                        k = finAppProcessA.getK();
                    }
                    String strG2 = u.g(k);
                    StringBuilder sb = new StringBuilder();
                    File fileB = c1.b(context, strG, strG2, appId);
                    Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo… frameworkVersion, appId)");
                    sb.append(fileB.getAbsolutePath());
                    sb.append(File.separator);
                    return sb.toString();
                }

                public final String getAppletTempPath(Context context, String appId) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    return getAppletTempPath(context, appId, FinAppletType.RELEASE);
                }

                public final String getAppletUserDataPath(Context context, String appId) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    return getAppletUserDataPath(context, appId, FinAppletType.RELEASE);
                }

                public final void getBindApplets(final FetchBindAppletRequest fetchBindAppletRequest, final FinCallback<FetchBindAppletResponse> callback) {
                    Intrinsics.checkParameterIsNotNull(fetchBindAppletRequest, "fetchBindAppletRequest");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    IFinStore iFinStoreA = getFinStores().a(fetchBindAppletRequest.getApiServer());
                    if (iFinStoreA == null) {
                        callback.onError(Error.ErrorCodeAppApiServerMismatched, u.b(ContextKt.getLocalResString(this.application, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]), this.finAppConfig.getAppletText()));
                        return;
                    }
                    AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                    String json = CommonKt.getGSon().toJson(iFinStoreA.getI());
                    Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStore.finStoreConfig)");
                    AppletApi.a.a(appletApiA, json, fetchBindAppletRequest.getAppClass(), fetchBindAppletRequest.getAppStatus().ordinal(), fetchBindAppletRequest.getContainForbidden(), fetchBindAppletRequest.getPageNo(), fetchBindAppletRequest.getPageSize(), 0L, null, null, 448, null).a(new d<ApiResponse<FetchBindAppletResponse>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.getBindApplets.1
                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FetchBindAppletResponse>> call, Throwable t) {
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(t, "t");
                            callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(FinAppManager.this.application, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                        }

                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FetchBindAppletResponse>> call, l<ApiResponse<FetchBindAppletResponse>> response) {
                            List<FetchBindAppletInfo> items;
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(response, "response");
                            if (!response.d()) {
                                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                                callback.onError(apiErrorConvert.getErrorLocalCode(FinAppManager.this.application), apiErrorConvert.getErrorMsg(FinAppManager.this.application));
                                return;
                            }
                            ApiResponse<FetchBindAppletResponse> apiResponseA = response.a();
                            FetchBindAppletResponse data = apiResponseA != null ? apiResponseA.getData() : null;
                            if (data != null && (items = data.getItems()) != null) {
                                Iterator<T> it = items.iterator();
                                while (it.hasNext()) {
                                    ((FetchBindAppletInfo) it.next()).setApiServer$finapplet_release(fetchBindAppletRequest.getApiServer());
                                }
                            }
                            callback.onSuccess(data);
                        }
                    });
                }

                public final void getFavoriteApplets(FavoriteAppletListRequest favoriteAppletListRequest, FinCallback<FavoriteAppletListResp> callback) {
                    String str;
                    String str2;
                    Intrinsics.checkParameterIsNotNull(favoriteAppletListRequest, "favoriteAppletListRequest");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    IFinStore iFinStoreA = getFinStores().a(favoriteAppletListRequest.getApiServer());
                    if (iFinStoreA == null) {
                        callback.onError(Error.ErrorCodeAppApiServerMismatched, u.b(ContextKt.getLocalResString(this.application, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]), this.finAppConfig.getAppletText()));
                        return;
                    }
                    String currentUserId = this.finAppConfig.getUserId();
                    Intrinsics.checkExpressionValueIsNotNull(currentUserId, "currentUserId");
                    if (currentUserId.length() == 0) {
                        callback.onError(Error.ErrorCodeInvalidParam, ContextKt.getLocalResString(this.application, R.string.fin_applet_error_code_invalid_param, "userId"));
                        return;
                    }
                    FinStoreConfig finStoreConfigB = iFinStoreA.getI();
                    if (finStoreConfigB.getEncryptUserId()) {
                        String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(currentUserId);
                        Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ontentBySM(currentUserId)");
                        str = strEncodeContentBySM;
                        str2 = "";
                    } else {
                        str = "";
                        str2 = currentUserId;
                    }
                    AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                    String json = CommonKt.getGSon().toJson(finStoreConfigB);
                    Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                    AppletApi.a.a(appletApiA, json, str2, str, favoriteAppletListRequest.getPageNo(), favoriteAppletListRequest.getPageSize(), 0L, (String) null, (String) null, 224, (Object) null).a(new C02931(callback, finStoreConfigB, str2, str, favoriteAppletListRequest));
                }

                public final String getFinFileAbsolutePath(Context context, String appId, String finFilePath) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
                    return getFinFileAbsolutePath(context, appId, finFilePath, FinAppletType.RELEASE);
                }

                public final String getFinFileAbsolutePathCanNoExist(Context context, String appId, String finFilePath) {
                    String strSubstring;
                    String j;
                    String k;
                    String string;
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
                    FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist finFilePath:" + finFilePath, null, 4, null);
                    FinApplet finAppletA = getAppletStore().a(appId, FinAppletType.RELEASE);
                    FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
                    if (finAppletA == null && finAppProcessA == null) {
                        return null;
                    }
                    if (!StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://store_", false, 2, (Object) null)) {
                        FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist finFilePath invalid", null, 4, null);
                        return null;
                    }
                    if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
                        strSubstring = finFilePath.substring(14);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        strSubstring = finFilePath.substring(10);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    }
                    FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist subName:" + strSubstring, null, 4, null);
                    if (TextUtils.isEmpty(strSubstring)) {
                        return null;
                    }
                    String strC = u.c(finFilePath);
                    if (strC == null || strC.length() == 0) {
                        FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist fileName is empty", null, 4, null);
                        return null;
                    }
                    if (finAppletA == null || (j = finAppletA.getFinStoreName()) == null) {
                        j = finAppProcessA != null ? finAppProcessA.getJ() : null;
                    }
                    String strG = u.g(j);
                    if (finAppletA == null || (k = finAppletA.getFrameworkVersion()) == null) {
                        k = finAppProcessA != null ? finAppProcessA.getK() : null;
                    }
                    String strG2 = u.g(k);
                    if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
                        AppletUsrDirProvider appletUsrDirProvider = new AppletUsrDirProvider(context, strG, strG2, appId);
                        StringBuilder sb = new StringBuilder();
                        String parent = appletUsrDirProvider.getFileCompat(strSubstring).getParent();
                        if (parent == null) {
                            Intrinsics.throwNpe();
                        }
                        sb.append(parent);
                        sb.append(File.separator);
                        string = sb.toString();
                        File file = new File(string);
                        if (!file.exists()) {
                            if (file.mkdirs()) {
                                FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist create dir success", null, 4, null);
                            } else {
                                FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist create dir fail", null, 4, null);
                            }
                        }
                    } else if (StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null)) {
                        AppletTempDirProvider appletTempDirProvider = new AppletTempDirProvider(context, strG, strG2, appId);
                        StringBuilder sb2 = new StringBuilder();
                        String parent2 = appletTempDirProvider.getFileCompat(strSubstring).getParent();
                        if (parent2 == null) {
                            Intrinsics.throwNpe();
                        }
                        sb2.append(parent2);
                        sb2.append(File.separator);
                        string = sb2.toString();
                    } else if (StringsKt.startsWith$default(finFilePath, "finfile://store_", false, 2, (Object) null)) {
                        AppletStoreDirProvider appletStoreDirProvider = new AppletStoreDirProvider(context, strG, strG2, appId);
                        StringBuilder sb3 = new StringBuilder();
                        String parent3 = appletStoreDirProvider.getFileCompat(strSubstring).getParent();
                        if (parent3 == null) {
                            Intrinsics.throwNpe();
                        }
                        sb3.append(parent3);
                        sb3.append(File.separator);
                        string = sb3.toString();
                    } else {
                        string = null;
                    }
                    if (TextUtils.isEmpty(string)) {
                        FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist resDir is empty", null, 4, null);
                        return null;
                    }
                    String strStringPlus = Intrinsics.stringPlus(string, strC);
                    FLog.d$default(TAG, "getFinFileAbsolutePathCanNoExist return " + strStringPlus, null, 4, null);
                    return strStringPlus;
                }

                public final FinApplet getUsedApplet(String appId) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    FinApplet applet = getApplet(appId, FinAppletType.RELEASE);
                    if (applet == null || applet.getNumberUsed() <= 0) {
                        return null;
                    }
                    return applet;
                }

                public final List<FinApplet> getUsedApplets() {
                    List<UsedApplet> listG = getUsedAppletStore().g();
                    if (listG != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listG) {
                            if (Intrinsics.areEqual(((UsedApplet) obj).getUserId(), this.finAppConfig.getUserId())) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (((UsedApplet) obj2).getNumberUsed() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            FinApplet finAppletA = getAppletStore().a(((UsedApplet) it.next()).getId(), FinAppletType.RELEASE);
                            if (finAppletA != null) {
                                arrayList3.add(finAppletA);
                            }
                        }
                        List<FinApplet> listSortedWith = CollectionsKt.sortedWith(arrayList3, getFinAppletComparator());
                        if (listSortedWith != null) {
                            return listSortedWith;
                        }
                    }
                    return CollectionsKt.emptyList();
                }

                public final boolean isUsedApplet(String appId) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    FinApplet finAppletA = getAppletStore().a(appId, FinAppletType.RELEASE);
                    return (finAppletA != null ? finAppletA.getNumberUsed() : 0) > 0;
                }

                public final void onAppletLoadFail(String appId, int errCode, String errMsg) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
                    FinCallback<?> finCallbackRemove = this.appletCallbacks.remove(appId);
                    if (finCallbackRemove != null) {
                        finCallbackRemove.onError(errCode, errMsg);
                    }
                }

                public final void onAppletSuccess(String appId) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    FinCallback<?> finCallbackRemove = this.appletCallbacks.remove(appId);
                    if (finCallbackRemove != null) {
                        finCallbackRemove.onSuccess(null);
                    }
                }

                public final void parseAppletInfoFromWXQrCode(String qrCode, String apiServer, final FinSimpleCallback<ParsedAppletInfo> callback) {
                    Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
                    Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    IFinStore iFinStoreA = getFinStores().a(apiServer);
                    if (iFinStoreA == null) {
                        callback.onError(Error.ErrorCodeAppApiServerMismatched, u.b(ContextKt.getLocalResString(this.application, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]), this.finAppConfig.getAppletText()));
                        return;
                    }
                    AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                    String json = CommonKt.getGSon().toJson(iFinStoreA.getI());
                    Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStore.finStoreConfig)");
                    AppletApi.a.e(appletApiA, json, qrCode, 0L, null, null, 28, null).a(new d<ApiResponse<ParsedAppletInfo>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.parseAppletInfoFromWXQrCode.1
                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<ParsedAppletInfo>> call, Throwable t) {
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(t, "t");
                            callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(FinAppManager.this.application, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                        }

                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<ParsedAppletInfo>> call, l<ApiResponse<ParsedAppletInfo>> response) {
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(response, "response");
                            if (!response.d()) {
                                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                                callback.onError(apiErrorConvert.getErrorLocalCode(FinAppManager.this.application), apiErrorConvert.getErrorMsg(FinAppManager.this.application));
                            } else {
                                FinSimpleCallback finSimpleCallback = callback;
                                ApiResponse<ParsedAppletInfo> apiResponseA = response.a();
                                finSimpleCallback.onSuccess(apiResponseA != null ? apiResponseA.getData() : null);
                            }
                        }
                    });
                }

                public final void removeUsedApplet(final String appId) {
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    List<FinApplet> listE = getAppletStore().e();
                    if (listE != null) {
                        ArrayList<FinApplet> arrayList = new ArrayList();
                        for (Object obj : listE) {
                            if (Intrinsics.areEqual(((FinApplet) obj).getId(), appId)) {
                                arrayList.add(obj);
                            }
                        }
                        for (FinApplet finApplet : arrayList) {
                            String strG = u.g(finApplet.getFinStoreName());
                            File appletDirWithoutFramework = c1.l(this.application, strG, appId);
                            Intrinsics.checkExpressionValueIsNotNull(appletDirWithoutFramework, "appletDirWithoutFramework");
                            s.b(appletDirWithoutFramework.getAbsolutePath());
                            File appArchive = c1.b(this.application, strG, appId);
                            Intrinsics.checkExpressionValueIsNotNull(appArchive, "appArchive");
                            s.b(appArchive.getAbsolutePath());
                            File fileA = c1.a(this.application, strG, u.g(finApplet.getFrameworkVersion()), appId);
                            Intrinsics.checkExpressionValueIsNotNull(fileA, "StorageUtil.getMiniAppDi…      appId\n            )");
                            s.b(fileA.getAbsolutePath());
                            StoreManager.a aVar = StoreManager.n;
                            Application application = this.application;
                            String apiUrl = finApplet.getApiUrl();
                            Intrinsics.checkExpressionValueIsNotNull(apiUrl, "applet.apiUrl");
                            aVar.a(application, "backgroundfetch", apiUrl, appId);
                            StoreManager.a aVar2 = StoreManager.n;
                            Application application2 = this.application;
                            String apiUrl2 = finApplet.getApiUrl();
                            Intrinsics.checkExpressionValueIsNotNull(apiUrl2, "applet.apiUrl");
                            aVar2.a(application2, "requestcache", apiUrl2, appId);
                        }
                    }
                    new com.finogeeks.lib.applet.p012rest.cookiejar.persistence.b(this.application).a(appId);
                    deleteAppletSharedPrefs(CollectionsKt.listOf(appId));
                    getAppletStore().c(appId);
                    getPrivacySettingStore().c(appId);
                    getUsedAppletStore().a((Function1) new Function1<UsedApplet, Boolean>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.removeUsedApplet.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(UsedApplet usedApplet) {
                            return Boolean.valueOf(invoke2(usedApplet));
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final boolean invoke2(UsedApplet it) {
                            Intrinsics.checkParameterIsNotNull(it, "it");
                            return Intrinsics.areEqual(it.getId(), appId);
                        }
                    });
                    getAppletExtInfoStore().c(appId);
                }

                public final void searchApplets(SearchAppletRequest searchAppletRequest, final FinCallback<SearchAppletResponse> callback) {
                    Intrinsics.checkParameterIsNotNull(searchAppletRequest, "searchAppletRequest");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    IFinStore iFinStoreA = getFinStores().a(searchAppletRequest.getApiServer());
                    if (iFinStoreA == null) {
                        callback.onError(Error.ErrorCodeAppApiServerMismatched, u.b(ContextKt.getLocalResString(this.application, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]), this.finAppConfig.getAppletText()));
                        return;
                    }
                    AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                    String json = CommonKt.getGSon().toJson(iFinStoreA.getI());
                    Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStore.finStoreConfig)");
                    AppletApi.a.f(appletApiA, json, searchAppletRequest.getText(), 0L, null, null, 28, null).a(new d<ApiResponse<SearchAppletResponse>>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.searchApplets.1
                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<SearchAppletResponse>> call, Throwable t) {
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(t, "t");
                            callback.onError(Error.ErrorCodeNetworkError, ContextKt.getLocalResString(FinAppManager.this.application, R.string.fin_applet_error_code_net_work_error, new Object[0]));
                        }

                        @Override // com.finogeeks.lib.applet.f.e.d
                        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<SearchAppletResponse>> call, l<ApiResponse<SearchAppletResponse>> response) {
                            Intrinsics.checkParameterIsNotNull(call, "call");
                            Intrinsics.checkParameterIsNotNull(response, "response");
                            if (!response.d()) {
                                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                                callback.onError(apiErrorConvert.getErrorLocalCode(FinAppManager.this.application), apiErrorConvert.getErrorMsg(FinAppManager.this.application));
                                return;
                            }
                            FinCallback finCallback = callback;
                            ApiResponse<SearchAppletResponse> apiResponseA = response.a();
                            if (apiResponseA == null) {
                                Intrinsics.throwNpe();
                            }
                            finCallback.onSuccess(apiResponseA.getData());
                        }
                    });
                }

                public final void startApplet(Context context, IFinAppletRequest request, FinCallback<String> callback, ComponentCallback componentCallback) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(request, "request");
                    if (!FinAppClient.INSTANCE.getInitSuccess$finapplet_release()) {
                        FLog.e$default(TAG, "please initialize SDK before startApplet!", null, 4, null);
                        if (callback != null) {
                            callback.onError(Error.ErrorCodeSDKNotInit, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_sdk_not_init, new Object[0]));
                            return;
                        }
                        return;
                    }
                    if (request instanceof RemoteFinAppletRequest) {
                        RemoteFinAppletRequest remoteFinAppletRequest = (RemoteFinAppletRequest) request;
                        if (u.b((CharSequence) remoteFinAppletRequest.getOfflineLibraryPath()) && u.b((CharSequence) remoteFinAppletRequest.getOfflineAppletPath())) {
                            dispatchToRemoteWithPreload(context, remoteFinAppletRequest, callback, componentCallback);
                            return;
                        } else {
                            dispatchToRemote(true, context, remoteFinAppletRequest, callback, componentCallback);
                            return;
                        }
                    }
                    if (request instanceof LocalInterfaceFinAppletRequest) {
                        dispatchToLocalInterface(context, (LocalInterfaceFinAppletRequest) request, callback);
                        return;
                    }
                    if (request instanceof LocalFinAppletRequest) {
                        dispatchToLocal(context, (LocalFinAppletRequest) request, callback);
                    } else if (request instanceof QrCodeFinAppletRequest) {
                        dispatchToQrCode(context, (QrCodeFinAppletRequest) request, callback, componentCallback);
                    } else if (request instanceof DecryptFinAppletRequest) {
                        dispatchToDecrypt(context, (DecryptFinAppletRequest) request, callback, componentCallback);
                    }
                }

                public final void startAppletInAssets(Context context, FinAppInfo appInfo, boolean isSingleTask, boolean isSingleProcess, FinCallback<?> callback) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
                    if (!Intrinsics.areEqual(context.getPackageName(), "com.finogeeks.finosprite")) {
                        throw new UnsupportedOperationException("The current application is not allowed to call startAppletInAssets");
                    }
                    if (!FinAppClient.INSTANCE.getInitSuccess$finapplet_release()) {
                        FLog.e$default(TAG, "please initialize SDK before startApplet!", null, 4, null);
                        if (callback != null) {
                            callback.onError(Error.ErrorCodeSDKNotInit, ContextKt.getLocalResString(context, R.string.fin_applet_error_code_sdk_not_init, new Object[0]));
                            return;
                        }
                        return;
                    }
                    appInfo.setAppType("temporary");
                    appInfo.setAppPath("");
                    appInfo.setAppVersion(FrameworkInfo.FRAMEWORK_EMPTY_VERSION);
                    appInfo.setFrameworkInfo(new FrameworkInfo(null, null, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, null, null, 0, null, null, 251, null));
                    appInfo.setMd5(FinStoreConfig.LOCAL_ASSETS_FIN_STORE_NAME);
                    String sdkKey = this.finAppConfig.getSdkKey();
                    Intrinsics.checkExpressionValueIsNotNull(sdkKey, "finAppConfig.sdkKey");
                    String sdkSecret = this.finAppConfig.getSdkSecret();
                    Intrinsics.checkExpressionValueIsNotNull(sdkSecret, "finAppConfig.sdkSecret");
                    String apiPrefix = this.finAppConfig.getApiPrefix();
                    Intrinsics.checkExpressionValueIsNotNull(apiPrefix, "finAppConfig.apiPrefix");
                    String sdkFingerprint = this.finAppConfig.getSdkFingerprint();
                    Intrinsics.checkExpressionValueIsNotNull(sdkFingerprint, "finAppConfig.sdkFingerprint");
                    appInfo.setFinStoreConfig(new FinStoreConfig(sdkKey, sdkSecret, FinStoreConfig.LOCAL_ASSETS_FIN_STORE_NAME, FinStoreConfig.LOCAL_ASSETS_FIN_STORE_NAME, apiPrefix, sdkFingerprint, FinAppConfig.ENCRYPTION_TYPE_MD5, false, false, 384, null));
                    Map<String, FinCallback<?>> map = this.appletCallbacks;
                    String appId = appInfo.getAppId();
                    Intrinsics.checkExpressionValueIsNotNull(appId, "appInfo.appId");
                    map.put(appId, callback);
                    FinAppAIDLRouter.h.a(context, appInfo, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : null, isSingleTask, isSingleProcess, false, (FinCallback<?>) callback, (264 & 256) != 0 ? null : null, (264 & 512) != 0 ? false : false);
                }

                public final void startTrialAppDirectly(Context context, FinAppInfo finAppInfo, boolean isSingleTask, boolean isSingleProcess, boolean enableMultiSameApplet, FinCallback<?> callback) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
                    String apiServer = finAppInfo.getFinStoreConfig().getApiServer();
                    IFinStore iFinStoreA = getFinStores().a(apiServer);
                    if (checkFinStore(true, context, iFinStoreA, apiServer, finAppInfo, isSingleTask, isSingleProcess, enableMultiSameApplet, false, callback, null)) {
                        String codeId = finAppInfo.getCodeId();
                        if (codeId == null || StringsKt.isBlank(codeId)) {
                            doOnAppletStartFail(context, iFinStoreA != null ? iFinStoreA.getI() : null, finAppInfo, isSingleTask, isSingleProcess, enableMultiSameApplet, false, apiServer, Error.ErrorCodeCodeIdInvalid, R.string.fin_applet_code_id_is_invalid, callback, null);
                        } else {
                            FinAppAIDLRouter.h.a(context, finAppInfo, (List<String>) ((264 & 4) != 0 ? null : null), (264 & 8) != 0 ? null : null, isSingleTask, isSingleProcess, enableMultiSameApplet, (FinCallback<?>) callback, (264 & 256) != 0 ? null : null, (264 & 512) != 0 ? false : false);
                        }
                    }
                }

                public final void updateAppletId(String codeId, String appletId) {
                    Intrinsics.checkParameterIsNotNull(codeId, "codeId");
                    Intrinsics.checkParameterIsNotNull(appletId, "appletId");
                    if (!Intrinsics.areEqual(codeId, appletId)) {
                        Map<String, FinCallback<?>> map = this.appletCallbacks;
                        map.put(appletId, map.get(codeId));
                        this.appletCallbacks.remove(codeId);
                    }
                }

                public final void downloadApplets(final Context context, String apiServer, final List<String> appIds, final boolean isBatchDownloadApplets, final FinSimpleCallback<List<AppletDownLoadInfo>> callback) {
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
                    Intrinsics.checkParameterIsNotNull(appIds, "appIds");
                    Intrinsics.checkParameterIsNotNull(callback, "callback");
                    final IFinStore iFinStoreA = getFinStores().a(apiServer);
                    if (iFinStoreA == null) {
                        callback.onError(Error.ErrorCodeAppApiServerMismatched, u.a(ContextKt.getLocalResString(context, R.string.fin_applet_applet_api_server_mismatched_message, new Object[0]), null, 1, null));
                        return;
                    }
                    FrameworkUtils frameworkUtils = FrameworkUtils.a;
                    String storeName = iFinStoreA.getI().getStoreName();
                    Intrinsics.checkExpressionValueIsNotNull(storeName, "finStore.finStoreConfig.storeName");
                    if (frameworkUtils.a(context, storeName) != null) {
                        iFinStoreA.a(context, appIds, isBatchDownloadApplets, callback);
                    } else {
                        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppManager>, Unit>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.downloadApplets.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppManager> bVar) {
                                invoke2(bVar);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(com.finogeeks.lib.applet.modules.ext.b<FinAppManager> receiver) {
                                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                                iFinStoreA.c().a(iFinStoreA.getI(), new FinSimpleCallback<FrameworkInfo>() { // from class: com.finogeeks.lib.applet.client.FinAppManager.downloadApplets.1.1
                                    @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                                    public void onError(int code, String error) {
                                        callback.onError(code, error);
                                    }

                                    @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                                    public void onSuccess(FrameworkInfo result) {
                                        Intrinsics.checkParameterIsNotNull(result, "result");
                                        C02911 c02911 = C02911.this;
                                        iFinStoreA.a(context, appIds, isBatchDownloadApplets, callback);
                                    }
                                });
                            }
                        }, 1, null);
                    }
                }

                public final String getAppletTempPath(Context context, String appId, FinAppletType finAppletType) {
                    String j;
                    String frameworkVersion;
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(finAppletType, "finAppletType");
                    FinApplet finAppletA = getAppletStore().a(appId, finAppletType);
                    String k = null;
                    FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
                    if (finAppletA == null && finAppProcessA == null) {
                        return null;
                    }
                    if (finAppletA == null || (j = finAppletA.getFinStoreName()) == null) {
                        j = finAppProcessA != null ? finAppProcessA.getJ() : null;
                    }
                    String strG = u.g(j);
                    if (finAppletA != null && (frameworkVersion = finAppletA.getFrameworkVersion()) != null) {
                        k = frameworkVersion;
                    } else if (finAppProcessA != null) {
                        k = finAppProcessA.getK();
                    }
                    return new AppletTempDirProvider(context, strG, u.g(k), appId).getDirForWrite().getAbsolutePath() + File.separator;
                }

                public final String getAppletUserDataPath(Context context, String appId, FinAppletType appletType) {
                    String j;
                    String frameworkVersion;
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(appletType, "appletType");
                    FinApplet finAppletA = getAppletStore().a(appId, appletType);
                    String k = null;
                    FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
                    if (finAppletA == null && finAppProcessA == null) {
                        return null;
                    }
                    if (finAppletA == null || (j = finAppletA.getFinStoreName()) == null) {
                        j = finAppProcessA != null ? finAppProcessA.getJ() : null;
                    }
                    String strG = u.g(j);
                    if (finAppletA != null && (frameworkVersion = finAppletA.getFrameworkVersion()) != null) {
                        k = frameworkVersion;
                    } else if (finAppProcessA != null) {
                        k = finAppProcessA.getK();
                    }
                    return new AppletUsrDirProvider(context, strG, u.g(k), appId).getDirForWrite().getAbsolutePath() + File.separator;
                }

                public final String getFinFileAbsolutePath(Context context, String appId, String finFilePath, FinAppletType finAppletType) {
                    String strSubstring;
                    String j;
                    String k;
                    AbsAppletDirProvider appletTempDirProvider;
                    Intrinsics.checkParameterIsNotNull(context, "context");
                    Intrinsics.checkParameterIsNotNull(appId, "appId");
                    Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
                    Intrinsics.checkParameterIsNotNull(finAppletType, "finAppletType");
                    FLog.d$default(TAG, "getFinFileAbsolutePath finFilePath:" + finFilePath, null, 4, null);
                    FinApplet finAppletA = getAppletStore().a(appId, finAppletType);
                    FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
                    if (finAppletA == null && finAppProcessA == null) {
                        return null;
                    }
                    if (!StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null) && !StringsKt.startsWith$default(finFilePath, "finfile://store_", false, 2, (Object) null)) {
                        FLog.d$default(TAG, "getFinFileAbsolutePath finFilePath invalid", null, 4, null);
                        return null;
                    }
                    if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
                        strSubstring = finFilePath.substring(14);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        strSubstring = finFilePath.substring(10);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    }
                    FLog.d$default(TAG, "getFinFileAbsolutePath subName:" + strSubstring, null, 4, null);
                    if (TextUtils.isEmpty(strSubstring)) {
                        return null;
                    }
                    if (finAppletA == null || (j = finAppletA.getFinStoreName()) == null) {
                        j = finAppProcessA != null ? finAppProcessA.getJ() : null;
                    }
                    String strG = u.g(j);
                    if (finAppletA == null || (k = finAppletA.getFrameworkVersion()) == null) {
                        k = finAppProcessA != null ? finAppProcessA.getK() : null;
                    }
                    String strG2 = u.g(k);
                    if (StringsKt.startsWith$default(finFilePath, "finfile://usr/", false, 2, (Object) null)) {
                        appletTempDirProvider = new AppletUsrDirProvider(context, strG, strG2, appId);
                    } else {
                        appletTempDirProvider = StringsKt.startsWith$default(finFilePath, "finfile://tmp_", false, 2, (Object) null) ? new AppletTempDirProvider(context, strG, strG2, appId) : new AppletStoreDirProvider(context, strG, strG2, appId);
                    }
                    String absolutePath = appletTempDirProvider.getFileCompat(strSubstring).getAbsolutePath();
                    if (!TextUtils.isEmpty(absolutePath)) {
                        return absolutePath;
                    }
                    FLog.d$default(TAG, "getFinFileAbsolutePath filePath is empty", null, 4, null);
                    return null;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final void doOnAppletStartFail(Context context, IFinAppletRequest request, FinStoreConfig finStoreConfig, FinAppInfo finAppInfo, String apiUrl, int errCode, int desc, FinCallback<?> callback, ComponentCallback componentCallback) {
                    doOnAppletStartFail(context, finStoreConfig, finAppInfo, request.isSingleTask(), request.isSingleProcess(), request.getEnableMultiSameApplet(), request.getEnableMultiComponent(), apiUrl, errCode, desc, callback, componentCallback);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final boolean checkFinStore(boolean z, Context context, IFinAppletRequest iFinAppletRequest, IFinStore iFinStore, String str, FinAppInfo finAppInfo, FinCallback<?> finCallback, ComponentCallback componentCallback) {
                    return checkFinStore(z, context, iFinStore, str, finAppInfo, iFinAppletRequest.isSingleTask(), iFinAppletRequest.isSingleProcess(), iFinAppletRequest.getEnableMultiSameApplet(), iFinAppletRequest.getEnableMultiComponent(), finCallback, componentCallback);
                }
            }
