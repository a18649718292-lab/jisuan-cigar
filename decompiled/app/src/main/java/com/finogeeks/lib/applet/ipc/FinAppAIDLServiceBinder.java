package com.finogeeks.lib.applet.ipc;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.anim.Anim;
import com.finogeeks.lib.applet.anim.AnimKt;
import com.finogeeks.lib.applet.anim.SystemDefaultAnim;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppManager;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.interfaces.NavigateDelegate;
import com.finogeeks.lib.applet.interfaces.Navigator;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.service.ForegroundService;
import com.finogeeks.lib.applet.modules.userprofile.IUserProfileHandler;
import com.finogeeks.lib.applet.p012rest.model.AppRuntimeDomain;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKey;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletLifecycleObserver;
import com.finogeeks.lib.applet.sdk.api.IAppletOpenTypeHandler;
import com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler;
import com.finogeeks.lib.applet.sdk.api.IUserInfoHandler;
import com.finogeeks.lib.applet.sdk.api.request.DecryptFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.QrCodeFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.RemoteFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010$\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010%\u001a\u00020&2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010*\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016J\u0016\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020.\u0018\u00010-H\u0016J\u0014\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001200H\u0016J\u001c\u00101\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0018\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u00105\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0014\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001200H\u0016J\u0018\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u00109\u001a\u00020\u0012H\u0016J\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\"\u0010;\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001e\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010-2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0012\u0010=\u001a\u00020&2\b\u0010>\u001a\u0004\u0018\u00010\u0012H\u0016J\"\u0010?\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00122\b\u0010@\u001a\u0004\u0018\u00010\u00122\u0006\u0010A\u001a\u00020\u0012H\u0016J^\u0010B\u001a\u00020\u001b2\b\u0010C\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010\u00122\u0018\u0010E\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010F\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u0001002\u0006\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\"\u0010J\u001a\u00020\u001b2\b\u0010K\u001a\u0004\u0018\u00010\u00122\u0006\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020&H\u0016J0\u0010L\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u00122\u0006\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020&H\u0016Jn\u0010N\u001a\u00020\u001b2\b\u0010C\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010\u00122\u0006\u0010O\u001a\u00020\u00122\u0018\u0010E\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010F\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u0001002\u0006\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010P\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010Q\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020TH\u0016J\u0010\u0010U\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020TH\u0016J(\u0010V\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020&2\u0006\u0010+\u001a\u00020\u00122\u0006\u0010X\u001a\u00020.2\u0006\u0010Y\u001a\u00020\u0012H\u0016J\u0010\u0010Z\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0018\u0010[\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020&H\u0016J\u0010\u0010]\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010^\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010_\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010`\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010a\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010b\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010c\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u0012H\u0016J<\u0010d\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\u0006\u0010e\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u00122\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016Jn\u0010i\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010\u00122\b\u0010q\u001a\u0004\u0018\u00010\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Jt\u0010u\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\b\u0010x\u001a\u0004\u0018\u00010\u00122\u0006\u0010t\u001a\u00020.H\u0016Jt\u0010y\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010z\u001a\u00020s2\u0006\u0010{\u001a\u00020s2\b\u0010e\u001a\u0004\u0018\u00010\u00122\u0006\u0010t\u001a\u00020.H\u0016Jj\u0010|\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010}\u001a\u00020s2\u0006\u0010e\u001a\u00020\u00122\u0006\u0010t\u001a\u00020.H\u0016JZ\u0010~\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016JZ\u0010\u007f\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016J[\u0010\u0080\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016J\u0083\u0001\u0010\u0081\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020s2\b\u0010q\u001a\u0004\u0018\u00010\u00122\u0006\u0010r\u001a\u00020s2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00122\b\u0010e\u001a\u0004\u0018\u00010\u00122\u0006\u0010t\u001a\u00020.H\u0016Je\u0010\u0084\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\b\u0010q\u001a\u0004\u0018\u00010\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Jf\u0010\u0085\u0001\u001a\u00020\u001b2\b\u00108\u001a\u0004\u0018\u00010\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0007\u0010\u0086\u0001\u001a\u00020\u00122\u0006\u0010t\u001a\u00020.H\u0016J[\u0010\u0087\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Ju\u0010\u0088\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020\u00122\u0007\u0010\u008a\u0001\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010}\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Jv\u0010\u008b\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020\u00122\u0007\u0010\u008a\u0001\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0007\u0010\u008c\u0001\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Jm\u0010\u008d\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020\u00122\u0007\u0010\u008a\u0001\u001a\u00020\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016Je\u0010\u008e\u0001\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00122\b\u0010j\u001a\u0004\u0018\u00010\u00122\b\u0010k\u001a\u0004\u0018\u00010\u00122\b\u0010l\u001a\u0004\u0018\u00010\u00122\b\u0010m\u001a\u0004\u0018\u00010\u00122\b\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010o\u001a\u00020\u00122\b\u0010q\u001a\u0004\u0018\u00010\u00122\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020.H\u0016J\u0012\u0010\u008f\u0001\u001a\u00020\u001b2\u0007\u0010\u001e\u001a\u00030\u0090\u0001H\u0016J\u0011\u0010\u0091\u0001\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0012H\u0016J#\u0010\u0092\u0001\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00122\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\t\u0010\u0093\u0001\u001a\u00020\u001bH\u0002J\t\u0010\u0094\u0001\u001a\u00020\u001bH\u0002J\u0011\u0010\u0095\u0001\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020TH\u0016J\u0012\u0010\u0096\u0001\u001a\u00020\u001b2\u0007\u0010\u001e\u001a\u00030\u0090\u0001H\u0016J\u0011\u0010\u0097\u0001\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020TH\u0016J\u001a\u0010\u0098\u0001\u001a\u00020\u001b2\u0007\u0010\u0099\u0001\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0012H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u009a\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/ipc/FinAppAIDLServiceBinder;", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer$Stub;", "service", "Lcom/finogeeks/lib/applet/ipc/FinAppAIDLService;", "(Lcom/finogeeks/lib/applet/ipc/FinAppAIDLService;)V", "gSon", "Lcom/google/gson/Gson;", "getGSon", "()Lcom/google/gson/Gson;", "gSon$delegate", "Lkotlin/Lazy;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "runningApplets", "", "", "getService", "()Lcom/finogeeks/lib/applet/ipc/FinAppAIDLService;", "stopForegroundServiceRunnable", "Ljava/lang/Runnable;", "getStopForegroundServiceRunnable", "()Ljava/lang/Runnable;", "stopForegroundServiceRunnable$delegate", "callInMainProcess", "", "name", "params", "callback", "Lcom/finogeeks/lib/applet/ipc/IApiCallback;", "callbackDelegate", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "checkLicenseConfig", "apiServer", "chooseAvatar", "contact", "", "feedback", "bundle", "Landroid/os/Bundle;", "finishRunningApplet", "appId", "getActivityTransitionAnim", "", "", "getInnerRegisterNativeViews", "", "getJSSDKConfig", "jsonParams", "getLatestUserKey", Performance.EntryName.APP_INFO, "getPhoneNumber", "getRegisterNativeViews", "getRegisteredMoreMenuItems", "appletId", "getSessionId", "getUserInfo", "getUserProfile", "getWebViewCookie", "launchApp", "appParameter", "navigateBackApp", WiseOpenHianalyticsData.UNION_RESULT, "toAppId", "navigateToApp", "requestType", "startParams", "extraData", "", "isSingleTask", "isSingleProcess", "forceUpdate", "navigateToAppByQrCode", "qrCode", "navigateToAppFromAppletManager", "info", "navigateToAppWithApiServer", "fromAppId", "onActive", "onAppClose", "onAppCreate", "finAppProcess", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "onAppDestroy", "onAppFailure", "isCancel", "errCode", "errMsg", "onAppInitComplete", "onAppOpen", "isHotStart", "onAppPause", "onAppResume", "onAppSessionInvalid", "onAppStart", "onAppStop", "onInActive", "onNavigationBarCloseButtonClicked", "onRegisteredMoreMenuItemClicked", "path", "menuItemId", "bitmap", "Landroid/graphics/Bitmap;", "recordAccessExceptionEvent", "appletVersion", "appletSequence", "isGrayVersion", "frameworkVersion", "groupId", "apiUrl", ImagesContract.URL, "desc", "timestamp", "", TypedValues.TransitionType.S_FROM, "recordApmMonitorEvent", "eventType", "eventName", "payload", "recordAppletCloseEvent", "openTime", "closeTime", "recordAppletHideEvent", "duration", "recordAppletLaunchEvent", "recordAppletShareEvent", "recordAppletShowEvent", "recordAppletStartEvent", "launchDuration", "startType", "recordAppletStartFailEvent", "recordCustomDataEvent", "customData", "recordElementClickEvent", "recordPageHideEvent", "pageId", "pagePath", "recordPageLoadEvent", "loadDuration", "recordPageShowEvent", "recordSandboxCrashEvent", "registerListener", "Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;", "removeUsedApplet", "shareAppMessage", "startForegroundService", "stopForegroundService", "syncApp", "unregisterListener", "updateApp", "updateAppletId", "codeId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppAIDLServiceBinder extends com.finogeeks.lib.applet.ipc.h.a {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLServiceBinder.class), "gSon", "getGSon()Lcom/google/gson/Gson;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLServiceBinder.class), "handler", "getHandler()Landroid/os/Handler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppAIDLServiceBinder.class), "stopForegroundServiceRunnable", "getStopForegroundServiceRunnable()Ljava/lang/Runnable;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Set<String> d;
    private final FinAppAIDLService e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$a */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class a extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        public static final class C0095a implements FinCallback<String> {
            C0095a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(String str) {
                try {
                    a.this.d.onSuccess(str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                try {
                    a.this.d.a(i, str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, com.finogeeks.lib.applet.ipc.f fVar) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = fVar;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            IAppletApiManager.AppletProcessCallHandler appletProcessCallHandler$finapplet_release = FinAppClient.INSTANCE.getAppletProcessCallHandler$finapplet_release();
            if (appletProcessCallHandler$finapplet_release != null) {
                appletProcessCallHandler$finapplet_release.onAppletProcessCall(this.b, this.c, new C0095a());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$b */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class b implements IAppletHandler.IAppletCallback {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        b(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
            com.finogeeks.lib.applet.ipc.f fVar = this.a;
            if (fVar != null) {
                fVar.onCancel();
            }
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
            try {
                com.finogeeks.lib.applet.ipc.f fVar = this.a;
                if (fVar != null) {
                    fVar.a(-1, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject jSONObject) {
            try {
                com.finogeeks.lib.applet.ipc.f fVar = this.a;
                if (fVar != null) {
                    fVar.onSuccess(jSONObject != null ? jSONObject.toString() : null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$c */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    static final class c extends Lambda implements Function0<Gson> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$d */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class d implements IAppletHandler.IAppletCallback {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        d(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
            com.finogeeks.lib.applet.ipc.f fVar = this.a;
            if (fVar != null) {
                fVar.onCancel();
            }
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
            try {
                com.finogeeks.lib.applet.ipc.f fVar = this.a;
                if (fVar != null) {
                    fVar.a(-1, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject jSONObject) {
            try {
                com.finogeeks.lib.applet.ipc.f fVar = this.a;
                if (fVar != null) {
                    fVar.onSuccess(jSONObject != null ? jSONObject.toString() : null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$e */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class e extends FinSimpleCallback<UserCryptoKey> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f b;

        e(com.finogeeks.lib.applet.ipc.f fVar) {
            this.b = fVar;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UserCryptoKey result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.b.onSuccess(FinAppAIDLServiceBinder.this.f().toJson(result));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.b.a(i, str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$f */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    static final class f implements Runnable {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f c;
        final /* synthetic */ String d;

        f(com.finogeeks.lib.applet.ipc.f fVar, String str) {
            this.c = fVar;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.onSuccess(FinAppAIDLServiceBinder.this.f().toJson(FinAppClient.INSTANCE.getAppletHandler().getRegisteredMoreMenuItems(this.d)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$g */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class g implements IAppletHandler.IAppletCallback {
        final /* synthetic */ h a;
        final /* synthetic */ i b;
        final /* synthetic */ j c;

        g(h hVar, i iVar, j jVar) {
            this.a = hVar;
            this.b = iVar;
            this.c = jVar;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
            this.c.invoke2();
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
            this.b.invoke2();
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject jSONObject) {
            if (jSONObject == null) {
                this.b.invoke2();
                return;
            }
            h hVar = this.a;
            String string = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
            hVar.a(string);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$h */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"callbackSuccessOnChildThread", "", WiseOpenHianalyticsData.UNION_RESULT, "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$h$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        static final class a implements Runnable {
            final /* synthetic */ String c;

            a(String str) {
                this.c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                h.this.b.onSuccess(this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.finogeeks.lib.applet.ipc.f fVar) {
            super(1);
            this.b = fVar;
        }

        public final void a(String result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Executors.newSingleThreadExecutor().execute(new a(result));
            } else {
                this.b.onSuccess(result);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$i */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"callbackFailureOnChildThread", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$i$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                i.this.b.a(-1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(com.finogeeks.lib.applet.ipc.f fVar) {
            super(0);
            this.b = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Executors.newSingleThreadExecutor().execute(new a());
            } else {
                this.b.a(-1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$j */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"callbackCancelOnChildThread", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$j$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                j.this.b.onCancel();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(com.finogeeks.lib.applet.ipc.f fVar) {
            super(0);
            this.b = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Executors.newSingleThreadExecutor().execute(new a());
            } else {
                this.b.onCancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$k */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class k implements IUserProfileHandler.UserProfileCallback {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        k(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.modules.userprofile.IUserProfileHandler.UserProfileCallback
        public void onError(String str) {
            com.finogeeks.lib.applet.ipc.f fVar = this.a;
            if (fVar != null) {
                fVar.a(-1, str);
            }
        }

        @Override // com.finogeeks.lib.applet.modules.userprofile.IUserProfileHandler.UserProfileCallback
        public void onSuccess(JSONObject jSONObject) {
            if (jSONObject != null) {
                com.finogeeks.lib.applet.ipc.f fVar = this.a;
                if (fVar != null) {
                    fVar.onSuccess(jSONObject.toString());
                    return;
                }
                return;
            }
            com.finogeeks.lib.applet.ipc.f fVar2 = this.a;
            if (fVar2 != null) {
                fVar2.a(-1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$l */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    static final class l extends Lambda implements Function0<Handler> {
        public static final l b = new l();

        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$m */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class m implements FinCallback<String> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        m(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.a.onSuccess(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$n */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class n implements FinCallback<String> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        n(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.a.onSuccess(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$o */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001Jh\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"com/finogeeks/lib/applet/ipc/FinAppAIDLServiceBinder$navigateToAppWithApiServer$1", "Lcom/finogeeks/lib/applet/interfaces/Navigator;", "navigate", "", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "appId", "", "appVersion", "appTitle", "appAvatar", "appRuntimeDomain", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "packages", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "frameworkPath", "frameworkUseCache", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class o implements Navigator {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$o$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        public static final class a implements FinCallback<String> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(String str) {
                o.this.d.onSuccess(null);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                o.this.d.a(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
            }
        }

        o(String str, boolean z, boolean z2, com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = str;
            this.b = z;
            this.c = z2;
            this.d = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.Navigator
        public void navigate(Context context, String appId, String appVersion, String appTitle, String appAvatar, AppRuntimeDomain appRuntimeDomain, List<Package> packages, FinAppInfo.StartParams startParams, String frameworkPath, boolean frameworkUseCache) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
            Intrinsics.checkParameterIsNotNull(frameworkPath, "frameworkPath");
            LocalFinAppletRequest localFinAppletRequestFromLocal = IFinAppletRequest.INSTANCE.fromLocal(this.a, appId, appVersion, appTitle, appAvatar, startParams, frameworkPath);
            localFinAppletRequestFromLocal.setProcessMode(this.b ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
            localFinAppletRequestFromLocal.setTaskMode(this.c ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
            localFinAppletRequestFromLocal.packages(packages);
            localFinAppletRequestFromLocal.appRuntimeDomain(appRuntimeDomain);
            localFinAppletRequestFromLocal.frameworkUseCache(frameworkUseCache);
            localFinAppletRequestFromLocal.extApiWhiteList(FinAppClient.INSTANCE.getExtensionApiManager().getLocalAppletApiWhiteList(appId));
            FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
            if (finAppManager$finapplet_release != null) {
                FinAppManager.startApplet$default(finAppManager$finapplet_release, context, localFinAppletRequestFromLocal, new a(), null, 8, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$p */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class p implements FinCallback<Map<String, ? extends Object>> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        p(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Map<String, ? extends Object> map) {
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$q */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class q implements FinCallback<String> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        q(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.a.onSuccess(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$r */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    public static final class r implements FinCallback<String> {
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f a;

        r(com.finogeeks.lib.applet.ipc.f fVar) {
            this.a = fVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.a.onSuccess(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$s */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    static final class s extends Lambda implements Function1<String, Boolean> {
        public static final s b = new s();

        s() {
            super(1);
        }

        public final boolean a(String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return FinAppProcessPool.a(FinAppProcessPool.d, it, false, 2, null) == null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(String str) {
            return Boolean.valueOf(a(str));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$t */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    static final class t extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str) {
            super(1);
            this.b = str;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppClient.INSTANCE.getAppletHandler().onNavigationBarCloseButtonClicked(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$u */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class u extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Bitmap f;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f g;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$u$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        public static final class a implements IAppletHandler.IAppletCallback {
            a() {
            }

            @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
            public void onCancel() {
                u.this.g.onCancel();
            }

            @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
            public void onFailure() {
                try {
                    u.this.g.a(-1, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
            public void onSuccess(JSONObject jSONObject) {
                try {
                    u.this.g.onSuccess(jSONObject != null ? jSONObject.toString() : null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, String str2, String str3, String str4, Bitmap bitmap, com.finogeeks.lib.applet.ipc.f fVar) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = bitmap;
            this.g = fVar;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppClient.INSTANCE.getAppletHandler().onRegisteredMoreMenuItemClicked(this.b, this.c, this.d, this.e, this.f, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$v */
    /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class v extends Lambda implements Function0<Runnable> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.c$v$a */
        /* JADX INFO: compiled from: FinAppAIDLServiceBinder.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                FinAppConfig finAppConfig;
                FinAppConfig.ForegroundServiceConfig foregroundServiceConfig;
                if (!FinAppAIDLServiceBinder.this.d.isEmpty() || (finAppConfig = FinAppClient.INSTANCE.getFinAppConfig()) == null || (foregroundServiceConfig = finAppConfig.getForegroundServiceConfig()) == null || !foregroundServiceConfig.runWithForegroundService) {
                    return;
                }
                ForegroundService.a aVar = ForegroundService.b;
                Context applicationContext = FinAppAIDLServiceBinder.this.getE().getApplicationContext();
                Intrinsics.checkExpressionValueIsNotNull(applicationContext, "service.applicationContext");
                aVar.b(applicationContext);
            }
        }

        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new a();
        }
    }

    public FinAppAIDLServiceBinder(FinAppAIDLService service) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        this.e = service;
        this.a = LazyKt.lazy(c.b);
        this.b = LazyKt.lazy(l.b);
        this.c = LazyKt.lazy(new v());
        this.d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Gson f() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (Gson) lazy.getValue();
    }

    private final Handler h() {
        Lazy lazy = this.b;
        KProperty kProperty = f[1];
        return (Handler) lazy.getValue();
    }

    private final Runnable i() {
        Lazy lazy = this.c;
        KProperty kProperty = f[2];
        return (Runnable) lazy.getValue();
    }

    private final void j() {
        FinAppConfig.ForegroundServiceConfig foregroundServiceConfig;
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig == null || (foregroundServiceConfig = finAppConfig.getForegroundServiceConfig()) == null || !foregroundServiceConfig.runWithForegroundService) {
            return;
        }
        h().removeCallbacks(i());
        ForegroundService.a aVar = ForegroundService.b;
        Context applicationContext = this.e.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "service.applicationContext");
        aVar.a(applicationContext);
    }

    private final void k() {
        FinAppConfig finAppConfig;
        FinAppConfig.ForegroundServiceConfig foregroundServiceConfig;
        if (!this.d.isEmpty() || (finAppConfig = FinAppClient.INSTANCE.getFinAppConfig()) == null || (foregroundServiceConfig = finAppConfig.getForegroundServiceConfig()) == null || !foregroundServiceConfig.runWithForegroundService) {
            return;
        }
        h().postDelayed(i(), 3000L);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FinAppAIDLService getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void d(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.onAppletSuccess(appId);
        }
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onInitComplete(appId);
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onInitCompletion(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public boolean e(String str) {
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() == null) {
            IAppletHandler appletHandler = FinAppClient.INSTANCE.getAppletHandler();
            if (str == null) {
                str = "";
            }
            return appletHandler.contact(new JSONObject(str));
        }
        IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
        if (appletOpenTypeHandler == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        return appletOpenTypeHandler.contact(new JSONObject(str));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void f(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FinAppAIDLRouter.h.b(finAppProcess);
        FinAppProcessPool.d.a(finAppProcess, true);
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onCreate(finAppProcess.getF());
        j();
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public boolean feedback(Bundle bundle) {
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() == null) {
            IAppletHandler appletHandler = FinAppClient.INSTANCE.getAppletHandler();
            if (bundle == null) {
                bundle = new Bundle();
            }
            return appletHandler.feedback(bundle);
        }
        IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
        if (appletOpenTypeHandler == null) {
            return false;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        return appletOpenTypeHandler.feedback(bundle);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void finishRunningApplet(String appId) {
        if (appId != null) {
            FinAppClient.INSTANCE.getAppletApiManager().finishRunningApplet(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void g(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onClose(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public Map<String, String> getWebViewCookie(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return FinAppClient.INSTANCE.getAppletHandler().getWebViewCookie(appId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void h(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onStop(appId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public boolean launchApp(String appParameter) {
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() == null) {
            return FinAppClient.INSTANCE.getAppletHandler().launchApp(appParameter);
        }
        IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
        if (appletOpenTypeHandler != null) {
            return appletOpenTypeHandler.launchApp(appParameter);
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void onActive(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onActive(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void onInActive(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onInActive(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void onNavigationBarCloseButtonClicked(String appletId) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        com.finogeeks.lib.applet.modules.ext.d.a(this.e, new t(appletId));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void removeUsedApplet(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppClient.INSTANCE.getAppletApiManager().removeUsedApplet(appId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onStart(appId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.d.remove(appId);
        CollectionsKt.removeAll(this.d, s.b);
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onPause(appId);
        k();
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void c(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.d.add(appId);
        FinAppProcessPool.d.d(appId);
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onResume(appId);
        j();
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public String g() {
        return FinAppClient.INSTANCE.getSessionId$finapplet_release();
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appId, boolean z) {
        FinAppManager finAppManager$finapplet_release;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onOpen(appId);
        }
        if (!z || (finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release()) == null) {
            return;
        }
        finAppManager$finapplet_release.onAppletSuccess(appId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void d(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FinAppProcessPool.d.a(finAppProcess);
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onDestroy(finAppProcess.getF());
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onDestroy(finAppProcess.getF());
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public Map<String, String> e() {
        return MapsKt.toMutableMap(FinAppClient.INSTANCE.getNativeViewManager().getInnerRegisterViews());
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void f(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        IAppletApiManager.AppletSessionCallback appletSessionCallback$finapplet_release = FinAppClient.INSTANCE.getAppletSessionCallback$finapplet_release();
        if (appletSessionCallback$finapplet_release != null) {
            appletSessionCallback$finapplet_release.onAppletSessionInvalid(appId);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(boolean z, String appId, int i2, String errMsg) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.onAppletLoadFail(appId, i2, errMsg);
        }
        if (z) {
            return;
        }
        FinAppClient.INSTANCE.getAppletLifecycleCallback$finapplet_release().onFailure(appId, errMsg);
        IAppletLifecycleObserver appletLifecycleObserver$finapplet_release = FinAppClient.INSTANCE.getAppletLifecycleObserver$finapplet_release();
        if (appletLifecycleObserver$finapplet_release != null) {
            appletLifecycleObserver$finapplet_release.onOpenFailure(appId, errMsg);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FinAppProcessPool.d.a(finAppProcess, false);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void c(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FinAppProcessPool.d.c(finAppProcess);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(com.finogeeks.lib.applet.ipc.i callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.e.a(callback);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void c(com.finogeeks.lib.applet.ipc.f fVar) {
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() != null) {
            IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
            if (appletOpenTypeHandler != null) {
                appletOpenTypeHandler.getPhoneNumber(d(fVar));
                return;
            }
            return;
        }
        FinAppClient.INSTANCE.getAppletHandler().getPhoneNumber(d(fVar));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public Map<String, Integer> d() {
        Anim activityTransitionAnim = AnimKt.getActivityTransitionAnim();
        if (activityTransitionAnim instanceof SystemDefaultAnim) {
            return null;
        }
        Anim animReverse = AnimKt.getActivityTransitionAnim().reverse();
        return MapsKt.mapOf(TuplesKt.to("toFrontEnterAnim", Integer.valueOf(activityTransitionAnim.getEnterAnim())), TuplesKt.to("toFrontExitAnim", Integer.valueOf(activityTransitionAnim.getExitAnim())), TuplesKt.to("toBackEnterAnim", Integer.valueOf(animReverse.getEnterAnim())), TuplesKt.to("toBackExitAnim", Integer.valueOf(animReverse.getExitAnim())));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        h hVar = new h(callback);
        i iVar = new i(callback);
        j jVar = new j(callback);
        IUserInfoHandler userInfoHandler = FinAppClient.INSTANCE.getUserInfoHandler();
        if (userInfoHandler != null) {
            userInfoHandler.getUserInfo(new g(hVar, iVar, jVar));
            return;
        }
        String json = f().toJson(FinAppClient.INSTANCE.getAppletHandler().getUserInfo());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(FinAppClient…letHandler.getUserInfo())");
        hVar.a(json);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String str, String appId, String str2, Map<Object, Object> map, boolean z, boolean z2, boolean z3, com.finogeeks.lib.applet.ipc.f callback) {
        String string;
        String string2;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (Intrinsics.areEqual(str, IFinAppletRequest.Type.LOCAL_INTERFACE.name())) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if (finAppConfig == null) {
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string2 = contextC.getString(R.string.fin_applet_error_code_invalid_param, "appConfig")) == null) {
                    string2 = "appConfig is invalid";
                }
                callback.a(Error.ErrorCodeInvalidParam, string2);
                return;
            }
            com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
            String localInterfaceAppletHandlerClass = finAppConfig.getLocalInterfaceAppletHandlerClass();
            Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "appConfig.localInterfaceAppletHandlerClass");
            ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
            if (iLocalInterfaceAppletHandlerA == null) {
                Context contextC2 = com.finogeeks.lib.applet.utils.f.c();
                if (contextC2 == null || (string = contextC2.getString(R.string.fin_applet_error_code_local_interface_applet_handler_is_null)) == null) {
                    string = "LocalInterfaceAppletHandler object not set";
                }
                callback.a(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, string);
                return;
            }
            LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(finAppConfig.getFinStoreConfigs().get(0).getApiServer(), appId);
            if (!(map instanceof Map)) {
                map = null;
            }
            localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map);
            localInterfaceFinAppletRequestFromLocalInterface.setStartParams((FinAppInfo.StartParams) f().fromJson(str2, FinAppInfo.StartParams.class));
            localInterfaceFinAppletRequestFromLocalInterface.setProcessMode(z2 ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
            localInterfaceFinAppletRequestFromLocalInterface.setTaskMode(z ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
            iLocalInterfaceAppletHandlerA.navigateToMiniProgram(this.e, localInterfaceFinAppletRequestFromLocalInterface, new m(callback));
            return;
        }
        RemoteFinAppletRequest remoteFinAppletRequestFromAppId = IFinAppletRequest.INSTANCE.fromAppId(appId);
        remoteFinAppletRequestFromAppId.setStartParams((FinAppInfo.StartParams) f().fromJson(str2, FinAppInfo.StartParams.class));
        remoteFinAppletRequestFromAppId.setProcessMode(z2 ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
        remoteFinAppletRequestFromAppId.setTaskMode(z ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
        remoteFinAppletRequestFromAppId.setForceUpdate(z3);
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            FinAppManager.startApplet$default(finAppManager$finapplet_release, this.e, remoteFinAppletRequestFromAppId, new n(callback), null, 8, null);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void c(String str, com.finogeeks.lib.applet.ipc.f fVar) {
        FinAppClient.INSTANCE.getAppletHandler().getJSSDKConfig(str != null ? new JSONObject(str) : new JSONObject(), new d(fVar));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void c(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().d(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void d(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().b(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void d(String appletId, com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Executors.newSingleThreadExecutor().execute(new f(callback, appletId));
            } else {
                callback.onSuccess(f().toJson(FinAppClient.INSTANCE.getAppletHandler().getRegisteredMoreMenuItems(appletId)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final IAppletHandler.IAppletCallback d(com.finogeeks.lib.applet.ipc.f fVar) {
        return new b(fVar);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appId, String appInfo, com.finogeeks.lib.applet.ipc.f fVar) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        IUserProfileHandler companion = IUserProfileHandler.INSTANCE.getInstance(finAppConfig != null ? finAppConfig.getGetUserProfileHandlerClass() : null);
        if (companion == null) {
            d(fVar).onFailure();
            return;
        }
        Context applicationContext = this.e.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "service.applicationContext");
        Object objFromJson = f().fromJson(appInfo, (Class<Object>) FinAppInfo.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson<FinAppInfo…, FinAppInfo::class.java)");
        companion.getUserProfileWithAppletInfo(applicationContext, (FinAppInfo) objFromJson, new k(fVar));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().c(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, i2, IEventRecorder.c.DIRECT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String str, String apiServer, String appId, String str2, String fromAppId, Map<Object, Object> map, boolean z, boolean z2, boolean z3, com.finogeeks.lib.applet.ipc.f callback) {
        String string;
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(fromAppId, "fromAppId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (Intrinsics.areEqual(apiServer, FinStoreConfig.LOCAL_FIN_STORE_NAME)) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            NavigateDelegate navigateDelegate = finAppConfig != null ? finAppConfig.getNavigateDelegate() : null;
            FinAppInfo.StartParams startParams = str2 != null ? (FinAppInfo.StartParams) f().fromJson(str2, FinAppInfo.StartParams.class) : null;
            Object obj = map != null ? map.get(LocalFinAppletRequest.REAL_API_SERVER) : null;
            String str3 = (String) (obj instanceof String ? obj : null);
            if (navigateDelegate != null) {
                navigateDelegate.navigateToMiniProgram(this.e, str3 != null ? str3 : "", appId, startParams, fromAppId, new o(str3, z2, z, callback), new p(callback));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, IFinAppletRequest.Type.LOCAL_INTERFACE.name())) {
            FinAppConfig finAppConfig2 = FinAppClient.INSTANCE.getFinAppConfig();
            if (finAppConfig2 == null) {
                Context contextC = com.finogeeks.lib.applet.utils.f.c();
                if (contextC == null || (string = contextC.getString(R.string.fin_applet_error_code_invalid_param, "appConfig")) == null) {
                    string = "appConfig is invalid";
                }
                callback.a(Error.ErrorCodeInvalidParam, string);
                return;
            }
            com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
            String localInterfaceAppletHandlerClass = finAppConfig2.getLocalInterfaceAppletHandlerClass();
            Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "appConfig.localInterfaceAppletHandlerClass");
            ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
            if (iLocalInterfaceAppletHandlerA == null) {
                Context contextC2 = com.finogeeks.lib.applet.utils.f.c();
                callback.a(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, contextC2 != null ? contextC2.getString(R.string.fin_applet_error_code_local_interface_applet_handler_is_null) : null);
                return;
            }
            LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(apiServer, appId);
            localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map instanceof Map ? map : null);
            localInterfaceFinAppletRequestFromLocalInterface.setStartParams((FinAppInfo.StartParams) f().fromJson(str2, FinAppInfo.StartParams.class));
            localInterfaceFinAppletRequestFromLocalInterface.setProcessMode(z2 ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
            localInterfaceFinAppletRequestFromLocalInterface.setTaskMode(z ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
            iLocalInterfaceAppletHandlerA.navigateToMiniProgram(this.e, localInterfaceFinAppletRequestFromLocalInterface, new q(callback));
            return;
        }
        RemoteFinAppletRequest remoteFinAppletRequestFromAppId = IFinAppletRequest.INSTANCE.fromAppId(apiServer, appId);
        remoteFinAppletRequestFromAppId.setStartParams((FinAppInfo.StartParams) f().fromJson(str2, FinAppInfo.StartParams.class));
        remoteFinAppletRequestFromAppId.setProcessMode(z2 ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
        remoteFinAppletRequestFromAppId.setTaskMode(z ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
        remoteFinAppletRequestFromAppId.setForceUpdate(z3);
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            FinAppManager.startApplet$default(finAppManager$finapplet_release, this.e, remoteFinAppletRequestFromAppId, new r(callback), null, 8, null);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String pageId, String pagePath, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, pageId, pagePath, j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String pageId, String pagePath, long j2, long j3, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        CommonKt.getEventRecorder().b(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, pageId, pagePath, j2, j3, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String str6, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().b(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, str6 != null ? str6 : "", j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void b(String appInfo, com.finogeeks.lib.applet.ipc.f callback) {
        String string;
        String string2;
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig == null) {
            Context contextC = com.finogeeks.lib.applet.utils.f.c();
            if (contextC == null || (string2 = contextC.getString(R.string.fin_applet_error_code_invalid_param, "appConfig")) == null) {
                string2 = "appConfig is invalid";
            }
            callback.a(Error.ErrorCodeInvalidParam, string2);
            return;
        }
        com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
        String localInterfaceAppletHandlerClass = finAppConfig.getLocalInterfaceAppletHandlerClass();
        Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "appConfig.localInterfaceAppletHandlerClass");
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
        if (iLocalInterfaceAppletHandlerA == null) {
            Context contextC2 = com.finogeeks.lib.applet.utils.f.c();
            if (contextC2 == null || (string = contextC2.getString(R.string.fin_applet_error_code_local_interface_applet_handler_is_null)) == null) {
                string = "LocalInterfaceAppletHandler object not set";
            }
            callback.a(Error.ErrorCodeLocalInterfaceAppletHandlerIsNull, string);
            return;
        }
        FinAppInfo finAppInfo = (FinAppInfo) f().fromJson(appInfo, FinAppInfo.class);
        FinAppAIDLService finAppAIDLService = this.e;
        Intrinsics.checkExpressionValueIsNotNull(finAppInfo, "finAppInfo");
        iLocalInterfaceAppletHandlerA.getLatestUserKey(finAppAIDLService, finAppInfo, new e(callback));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appId, String str, String toAppId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(toAppId, "toAppId");
        FinAppProcess finAppProcessA = FinAppProcessPool.a(FinAppProcessPool.d, appId, false, 2, null);
        if (finAppProcessA != null) {
            finAppProcessA.a(null);
        }
        FinAppAIDLRouter.h.a(toAppId, appId, str);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appId, String info, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(info, "info");
        DecryptFinAppletRequest decryptFinAppletRequest = new DecryptFinAppletRequest(info, null);
        decryptFinAppletRequest.setFromAppManager$finapplet_release(true);
        decryptFinAppletRequest.setTargetAppId$finapplet_release(appId);
        decryptFinAppletRequest.setProcessMode(z2 ? IFinAppletRequest.ProcessMode.SINGLE : IFinAppletRequest.ProcessMode.MULTI);
        decryptFinAppletRequest.setTaskMode(z ? IFinAppletRequest.TaskMode.SINGLE : IFinAppletRequest.TaskMode.MULTI);
        decryptFinAppletRequest.setForceUpdate(z3);
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            FinAppManager.startApplet$default(finAppManager$finapplet_release, this.e, decryptFinAppletRequest, null, null, 12, null);
        }
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String str, boolean z, boolean z2) {
        if (str == null || str.length() == 0) {
            return;
        }
        QrCodeFinAppletRequest qrCodeFinAppletRequestFromQrCode = IFinAppletRequest.INSTANCE.fromQrCode(str);
        qrCodeFinAppletRequestFromQrCode.setSingleTask(z);
        qrCodeFinAppletRequestFromQrCode.setSingleProcess(z2);
        IAppletApiManager.DefaultImpls.startApplet$default(FinAppClient.INSTANCE.getAppletApiManager(), this.e, qrCodeFinAppletRequestFromQrCode, (FinCallback) null, 4, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(com.finogeeks.lib.applet.ipc.i callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.e.b(callback);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(com.finogeeks.lib.applet.ipc.f fVar) {
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() != null) {
            IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
            if (appletOpenTypeHandler != null) {
                appletOpenTypeHandler.chooseAvatar(d(fVar));
                return;
            }
            return;
        }
        FinAppClient.INSTANCE.getAppletHandler().chooseAvatar(d(fVar));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appInfo, Bitmap bitmap, com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (FinAppClient.INSTANCE.getAppletOpenTypeHandler() != null) {
            IAppletOpenTypeHandler appletOpenTypeHandler = FinAppClient.INSTANCE.getAppletOpenTypeHandler();
            if (appletOpenTypeHandler != null) {
                appletOpenTypeHandler.shareAppMessage(appInfo, bitmap, d(callback));
                return;
            }
            return;
        }
        FinAppClient.INSTANCE.getAppletHandler().shareAppMessage(appInfo, bitmap, d(callback));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, long j3, String path, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(path, "path");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, j3, path, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, String str6, long j3, String str7, String str8, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, str6 != null ? str6 : "", j3, str7 != null ? str7 : "", str8 != null ? str8 : "", i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String str6, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, str6 != null ? str6 : "", j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, long j2, long j3, long j4, String str6, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, j2, j3, j4, str6 != null ? str6 : "", i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String pageId, String pagePath, long j2, long j3, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, pageId, pagePath, j2, j3, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String str6, String str7, long j2, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        CommonKt.getEventRecorder().b(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, str6 != null ? str6 : "", str7 != null ? str7 : "", j2, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String str, String str2, String str3, String str4, String str5, String apiUrl, String eventType, String eventName, long j2, String str6, int i2) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(eventType, "eventType");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        CommonKt.getEventRecorder().a(appletId, str, str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null, str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null, str4, str5, apiUrl, eventType, eventName, j2, str6 != null ? str6 : "", i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String str, String str2, String str3, String str4, String str5, String str6, String apiUrl, long j2, String customData, int i2) {
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(customData, "customData");
        CommonKt.getEventRecorder().a(str != null ? str : "", str2, str3 != null ? Integer.valueOf(Integer.parseInt(str3)) : null, str4 != null ? Boolean.valueOf(Boolean.parseBoolean(str4)) : null, str5, str6, apiUrl, j2, customData, i2, IEventRecorder.c.DIRECT);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String appletId, String path, String menuItemId, String str, Bitmap bitmap, com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(menuItemId, "menuItemId");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.modules.ext.d.a(this.e, new u(appletId, path, menuItemId, str, bitmap, callback));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public Map<String, String> a() {
        Map<String, Class<? extends INativeView>> registerViews = FinAppClient.INSTANCE.getNativeViewManager().getRegisterViews();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(registerViews.size()));
        Iterator<T> it = registerViews.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((Class) entry.getValue()).getName());
        }
        return MapsKt.toMutableMap(linkedHashMap);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String name, String str, com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.modules.ext.d.a(this.e, new a(name, str, callback));
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String codeId, String appletId) {
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.updateAppletId(codeId, appletId);
        }
        FinAppProcessPool.d.a(codeId, appletId);
    }

    @Override // com.finogeeks.lib.applet.ipc.h
    public void a(String apiServer, com.finogeeks.lib.applet.ipc.f callback) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppManager finAppManager$finapplet_release = FinAppClient.INSTANCE.getFinAppManager$finapplet_release();
        if (finAppManager$finapplet_release != null) {
            finAppManager$finapplet_release.checkLicenseConfig$finapplet_release(apiServer, callback);
        }
    }
}
