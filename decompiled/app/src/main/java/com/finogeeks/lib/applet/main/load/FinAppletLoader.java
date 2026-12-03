package com.finogeeks.lib.applet.main.load;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.webkit.ValueCallback;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.lifecycle.Lifecycle;
import com.finogeeks.lib.applet.main.AppletUpdateManager;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.event.FinAppletEventManager;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.main.state.FinAppletStateManager;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p004e.client.RemoteDebugManager;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.finogeeks.lib.applet.sync.FinAppSyncManager;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.actions.SearchIntents;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002É\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010 \u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u0011J\u001d\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010)0(H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020$H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u0010\u0011J\u000f\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u0010\u0011J\u000f\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010\u0011J/\u00109\u001a\u00020\r2\u0006\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\r2\u0006\u00105\u001a\u00020$H\u0016¢\u0006\u0004\b;\u0010<JI\u0010B\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020$2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(H\u0016¢\u0006\u0004\bB\u0010CJ/\u0010D\u001a\u00020\r2\u0006\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010:J\u001f\u0010F\u001a\u00020\r2\u0006\u00105\u001a\u00020$2\u0006\u0010E\u001a\u00020$H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\rH\u0016¢\u0006\u0004\bH\u0010\u0011J!\u0010K\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u00062\b\u0010J\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010O\u001a\u00020\r2\u0006\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\rH\u0016¢\u0006\u0004\bS\u0010\u0011J!\u0010U\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010T\u001a\u00020$H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\rH\u0016¢\u0006\u0004\bW\u0010\u0011J\u0017\u0010X\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\bX\u0010/J\u000f\u0010Y\u001a\u00020\rH\u0002¢\u0006\u0004\bY\u0010\u0011J\u000f\u0010Z\u001a\u00020\rH\u0016¢\u0006\u0004\bZ\u0010\u0011J\r\u0010[\u001a\u00020\r¢\u0006\u0004\b[\u0010\u0011J8\u0010a\u001a\u00020\r2\u0017\u0010^\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\\¢\u0006\u0002\b]2\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010_H\u0016¢\u0006\u0004\ba\u0010bJ?\u0010e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010d\u001a\u0004\u0018\u00010c2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000bH\u0016¢\u0006\u0004\be\u0010fJ?\u0010g\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010d\u001a\u0004\u0018\u00010c2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000bH\u0016¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020\rH\u0002¢\u0006\u0004\bh\u0010\u0011J\u001b\u0010i\u001a\u00020\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bi\u0010/J\u000f\u0010j\u001a\u00020\rH\u0002¢\u0006\u0004\bj\u0010\u0011J\u001b\u0010k\u001a\u00020\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bk\u0010/R\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR$\u0010|\u001a\u00020z2\u0006\u0010{\u001a\u00020z8\u0016@RX\u0096.¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR!\u0010\u0085\u0001\u001a\u00030\u0080\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0086\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R!\u0010\u0090\u0001\u001a\u00030\u008c\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0082\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010#\u001a\u00020\"8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R!\u0010\u0097\u0001\u001a\u00030\u0093\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0082\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010\u009c\u0001\u001a\u00030\u0098\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0082\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R!\u0010¡\u0001\u001a\u00030\u009d\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u0082\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R!\u0010¦\u0001\u001a\u00030¢\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0082\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0017\u0010°\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010±\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0087\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0087\u0001R'\u0010´\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0087\u0001\u001a\u0005\b´\u0001\u00101\"\u0005\bµ\u0001\u0010<R\u0019\u0010¶\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0087\u0001R'\u0010·\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b·\u0001\u0010\u0087\u0001\u001a\u0005\b·\u0001\u00101\"\u0005\b¸\u0001\u0010<R\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010¾\u0001\u001a\u0005\u0018\u00010»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R'\u0010¿\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010\u0087\u0001\u001a\u0005\bÀ\u0001\u00101\"\u0005\bÁ\u0001\u0010<R\u0018\u0010Å\u0001\u001a\u00030Â\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/main/load/FinAppletLoader;", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "event", "params", "", "viewId", "Landroid/webkit/ValueCallback;", "valueCallback", "", "sendToServiceJSBridge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "onCreate", "()V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "requestCode", "resultCode", "data", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "checkHotStartOnNewIntent", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)Z", "getAppletPrivacySetting", "", "", "getPageParams", "()Ljava/util/Map;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "init", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "isServiceReady", "()Z", "onAppEnterBackground", "onAppEnterForeground", "onApplyUpdate", "hasDownloadedApplet", "errorCode", ProtocolActivity.EXTRA_TITLE, "message", "onDownloadAppletFailure", "(ZILjava/lang/String;Ljava/lang/String;)V", "onDownloadAppletSuccess", "(Z)V", "eventName", "packageName", "", "timestamp", "needTransitionAppletState", "onFinAppletEvent", "(Ljava/lang/String;Ljava/lang/String;JZLjava/util/Map;)V", "onGetAppletInfoFailure", "hasNewVersion", "onGetAppletInfoSuccess", "(ZZ)V", "onLaunchCalled", "appId", WiseOpenHianalyticsData.UNION_RESULT, "onNavigateBackApp", "(Ljava/lang/String;Ljava/lang/String;)V", "isConnected", "networkType", "onNetworkStatusChange", "(ZLjava/lang/String;)V", "onPageEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onServiceReady", "fromServiceReadyEvent", "onServiceReadyDone", "(Ljava/lang/String;Z)V", "onServiceStart", "onSubpackagesLoad", "onWeakNetworkChange", "recordAppletCloseEvent", "recordAppletUsage", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", com.umeng.ccg.a.z, "Lkotlin/Function0;", "ignored", "runIfInitialized", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "viewIds", "sendToPageJSBridge", "(Ljava/lang/String;Ljava/lang/String;[ILandroid/webkit/ValueCallback;)V", "sendToWebJSBridge", "showCustomContent", "startMayIdle", "startToLoadPageAfterServiceEvent", "syncApp", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "Lcom/finogeeks/lib/applet/api/ApisManager;", "getApisManager", "()Lcom/finogeeks/lib/applet/api/ApisManager;", "setApisManager", "(Lcom/finogeeks/lib/applet/api/ApisManager;)V", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/service/AppService;", "<set-?>", "appService", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService", "()Lcom/finogeeks/lib/applet/service/AppService;", "Lcom/finogeeks/lib/applet/main/AppletUpdateManager;", "appletUpdateManager$delegate", "Lkotlin/Lazy;", "getAppletUpdateManager", "()Lcom/finogeeks/lib/applet/main/AppletUpdateManager;", "appletUpdateManager", "connectStatus", "Z", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader$delegate", "getFinAppDownloader", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback$delegate", "getFinAppletEventCallback", "()Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;", "finAppletEventManager$delegate", "getFinAppletEventManager", "()Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;", "finAppletEventManager", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;", "finAppletLoadEntry$delegate", "getFinAppletLoadEntry", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;", "finAppletLoadEntry", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager$delegate", "getFinAppletStateManager", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/main/FinContext;", "finContext", "Lcom/finogeeks/lib/applet/main/FinContext;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "getFinStoreConfig", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "getFrameworkVersion", "()Ljava/lang/String;", "frameworkVersion", "hasGetPrivacySetting", "Lcom/finogeeks/lib/applet/main/host/Host;", "isAudioInterruptionBegan", "isInitialized", "setInitialized", "isLoadPageAfterServiceStart", "isServiceInitialized", "setServiceInitialized", "onServiceReadyDoneParams", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/PageManager;", "getPageManager", "()Lcom/finogeeks/lib/applet/main/PageManager;", "pageManager", "shouldCheckUpdate", "getShouldCheckUpdate", "setShouldCheckUpdate", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "webApisManager", "Lcom/finogeeks/lib/applet/api/WebApisManager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletLoader implements IFinAppletLoader {
    static final /* synthetic */ KProperty[] u = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "finAppletEventCallback", "getFinAppletEventCallback()Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "finAppletLoadEntry", "getFinAppletLoadEntry()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "finAppletEventManager", "getFinAppletEventManager()Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "finAppletStateManager", "getFinAppletStateManager()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "appletUpdateManager", "getAppletUpdateManager()Lcom/finogeeks/lib/applet/main/AppletUpdateManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletLoader.class), "finAppDownloader", "getFinAppDownloader()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;"))};
    private final FragmentActivity a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final FinContext f;
    public com.finogeeks.lib.applet.api.c g;
    private com.finogeeks.lib.applet.api.f h;
    private boolean i;
    private AppService j;
    private boolean k;
    private boolean l;
    private boolean m;
    private final Lazy n;
    private final Lazy o;
    private String p;
    private boolean q;
    private boolean r;
    private boolean s;
    private final Host t;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$a */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$a0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class a0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Integer d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(String str, String str2, Integer num) {
            super(0);
            this.b = str;
            this.c = str2;
            this.d = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.w$default("FinAppletLoader", "sendToServiceJSBridge not initialized event:" + this.b + " params:" + this.c + " viewId:" + this.d, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$b */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class b extends Lambda implements Function0<AppletUpdateManager> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletUpdateManager invoke() {
            return new AppletUpdateManager(FinAppletLoader.this.t);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$b0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class b0 implements Runnable {
        final /* synthetic */ FinAppProcessClient.AppletLoadingCallback c;

        b0(FinAppProcessClient.AppletLoadingCallback appletLoadingCallback) {
            this.c = appletLoadingCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.showCustomContent(FinAppletLoader.this.u(), FinAppletLoader.this.a, new FinAppProcessClient.AppletCustomContentHandler());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$c */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppInfo c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinAppInfo finAppInfo) {
            super(0);
            this.c = finAppInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppletLoader.this.t.b(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$c0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class c0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinApplet c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(FinApplet finApplet) {
            super(0);
            this.c = finApplet;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (com.finogeeks.lib.applet.modules.ext.a.d(FinAppletLoader.this.a)) {
                return;
            }
            FinAppletLoader.this.b(this.c);
            if (FinAppletLoader.this.t.getLifecycleRegistry().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                FinAppletLoader.this.onStart();
            }
            if (FinAppletLoader.this.t.getLifecycleRegistry().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                FinAppletLoader.this.onResume();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$d */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class d extends Lambda implements Function0<FinAppDownloader> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppDownloader invoke() {
            Application application = FinAppletLoader.this.a.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
            return new FinAppDownloader(application, FinAppletLoader.this.t(), FinAppletLoader.this.v());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$d0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class d0 implements MessageQueue.IdleHandler {
        final /* synthetic */ c0 b;

        d0(c0 c0Var) {
            this.b = c0Var;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            if (!FinAppletLoader.this.a.isFinishing() && !FinAppletLoader.this.a.isDestroyed()) {
                this.b.invoke2();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$e */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/main/load/FinAppletLoader$finAppletEventCallback$2$1", "invoke", "()Lcom/finogeeks/lib/applet/main/load/FinAppletLoader$finAppletEventCallback$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$e$a */
        /* JADX INFO: compiled from: FinAppletLoader.kt */
        public static final class a implements IFinAppletEventCallback {
            a() {
            }

            @Override // com.finogeeks.lib.applet.main.event.IFinAppletEventCallback
            public void a(String eventName, boolean z, Map<String, ? extends Object> map) {
                Intrinsics.checkParameterIsNotNull(eventName, "eventName");
                IFinAppletLoader.a.a(FinAppletLoader.this, eventName, null, 0L, z, map, 6, null);
            }
        }

        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$e0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class e0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinApplet c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(FinApplet finApplet) {
            super(0);
            this.c = finApplet;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (com.finogeeks.lib.applet.modules.ext.a.d(FinAppletLoader.this.a) || this.c == null || !FinAppletLoader.this.f.getPackageManager().getF()) {
                return;
            }
            if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) FinAppletLoader.this.u().getCustomAppAvatar())) {
                this.c.setIcon(FinAppletLoader.this.u().getCustomAppAvatar());
            }
            if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) FinAppletLoader.this.u().getCustomAppTitle())) {
                this.c.setName(FinAppletLoader.this.u().getCustomAppTitle());
            }
            FinAppletLoader.this.z().b().b(this.c);
            FinAppletLoader.this.q();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$f */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class f extends Lambda implements Function0<FinAppletEventManager> {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppletEventManager invoke() {
            return new FinAppletEventManager();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$f0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class f0 extends Lambda implements Function0<Unit> {
        f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppProcessClient.AppletLoadingCallback appletLoadingCallback = FinAppProcessClient.INSTANCE.getAppletLoadingCallback();
            if (appletLoadingCallback == null || !appletLoadingCallback.shouldShowCustomContent(FinAppletLoader.this.u())) {
                FinAppletLoader.this.h().d();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class g extends Lambda implements Function0<FinAppletLoadEntry> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppletLoadEntry invoke() {
            return new FinAppletLoadEntry(FinAppletLoader.this.a, FinAppletLoader.this.t, FinAppletLoader.this.a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g0 */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/main/load/FinAppletLoader$syncApp$3", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class g0 extends FinSimpleCallback<Object> {
        final /* synthetic */ e0 b;
        final /* synthetic */ f0 c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g0$a */
        /* JADX INFO: compiled from: FinAppletLoader.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/main/load/FinAppletLoader$syncApp$3$onSuccess$1", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Lcom/finogeeks/lib/applet/rest/model/Package;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends FinSimpleCallback<Package> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g0$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletLoader.kt */
            static final class RunnableC0135a implements Runnable {
                RunnableC0135a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (com.finogeeks.lib.applet.modules.ext.a.d(FinAppletLoader.this.a)) {
                        return;
                    }
                    Host host = FinAppletLoader.this.t;
                    if (host == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
                    }
                    ((AppHost) host).i0();
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                FinAppletLoader.this.a.runOnUiThread(new RunnableC0135a());
                g0.this.b.invoke2();
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int code, String error) {
                if (com.finogeeks.lib.applet.modules.ext.a.d(FinAppletLoader.this.a)) {
                    return;
                }
                FinAppletLoader.this.h().a(new Error(code, "", com.finogeeks.lib.applet.modules.ext.u.g(error)), false);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g0$b */
        /* JADX INFO: compiled from: FinAppletLoader.kt */
        public static final class b extends FinSimpleCallback<List<? extends Package>> {
            b() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Package> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                g0.this.b.invoke2();
                g0.this.c.invoke2();
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                String string = FinAppletLoader.this.a.getString(R.string.fin_applet_unzip_failed);
                Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str….fin_applet_unzip_failed)");
                String strB = com.finogeeks.lib.applet.modules.ext.u.b(string, FinAppletLoader.this.t().getAppletText());
                IFinAppletStateManager iFinAppletStateManagerH = FinAppletLoader.this.h();
                if (str == null) {
                    str = strB;
                }
                iFinAppletStateManagerH.a(new Error(i, "", str), false);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$g0$c */
        /* JADX INFO: compiled from: FinAppletLoader.kt */
        public static final class c extends FinSimpleCallback<List<? extends Package>> {
            c() {
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Package> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                g0.this.b.invoke2();
            }
        }

        g0(e0 e0Var, f0 f0Var) {
            this.b = e0Var;
            this.c = f0Var;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FinAppletLoader.this.h().a(new Error(code, "", com.finogeeks.lib.applet.modules.ext.u.a(error, null, 1, null)), false);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
            FLog.d$default("FinAppletLoader", "syncApp onProgress", null, 4, null);
            if (status == 103) {
                IFinAppletLoader.a.a(FinAppletLoader.this, "unzip_applet_start", null, 0L, true, null, 22, null);
            } else {
                if (status != 104) {
                    return;
                }
                IFinAppletLoader.a.a(FinAppletLoader.this, "unzip_applet_done", null, 0L, true, MapsKt.mapOf(TuplesKt.to("packageSize", info != null ? Long.valueOf(Long.parseLong(info)) : null)), 6, null);
            }
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object result) {
            boolean f = FinAppletLoader.this.f.getPackageManager().getF();
            if (FinAppletLoader.this.u().isOfflineWeb()) {
                if (f) {
                    PackageManager packageManager = FinAppletLoader.this.f.getPackageManager();
                    Package r0 = FinAppletLoader.this.u().getPackages().get(0);
                    Intrinsics.checkExpressionValueIsNotNull(r0, "finAppInfo.packages[0]");
                    packageManager.a(r0, new a());
                    return;
                }
                Host host = FinAppletLoader.this.t;
                if (host == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
                }
                ((AppHost) host).i0();
                FinAppletLoader.this.q();
                return;
            }
            if (!c1.p(FinAppletLoader.this.a, FinAppletLoader.this.v().getStoreName(), FinAppletLoader.this.w())) {
                String string = FinAppletLoader.this.a.getString(R.string.fin_applet_framework_load_failed);
                Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…et_framework_load_failed)");
                FinAppletLoader.this.h().a(new Error(Error.ErrorCodeFrameworkLoadFail, "", string), false);
            } else {
                if (FinAppletLoader.this.u().isGame()) {
                    FinAppletLoader.this.f.getPackageManager().a(new b());
                    return;
                }
                if (f) {
                    FinAppletLoader.this.f.getPackageManager().a(new c());
                }
                this.c.invoke2();
                if (f) {
                    return;
                }
                FinAppletLoader.this.q();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$h */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class h extends Lambda implements Function0<FinAppletStateManager> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppletStateManager invoke() {
            return new FinAppletStateManager(FinAppletLoader.this.t);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$i */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class i implements com.finogeeks.lib.applet.f.e.d<ApiResponse<PrivacySetting>> {
        final /* synthetic */ com.finogeeks.lib.applet.d.filestore.h a;

        public i(com.finogeeks.lib.applet.d.filestore.h hVar) {
            this.a = hVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacySetting>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            FLog.e("FinAppletLoader", "getAppletPrivacySetting fail", t);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<PrivacySetting>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<PrivacySetting>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<PrivacySetting> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.PrivacySetting>");
                }
                ApiResponse<PrivacySetting> apiResponse = apiResponseA;
                if (apiResponse.getData() != null) {
                    this.a.c(apiResponse.getData());
                }
                FLog.d$default("FinAppletLoader", "getAppletPrivacySetting success", null, 4, null);
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            FLog.e("FinAppletLoader", "getAppletPrivacySetting fail", new Throwable(errorMsg));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$j */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class j extends Lambda implements Function1<IFinAppletLoader, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ Intent e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(int i, int i2, Intent intent) {
            super(1);
            this.c = i;
            this.d = i2;
            this.e = intent;
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c().a(this.c, this.d, this.e);
            com.finogeeks.lib.applet.api.f fVar = FinAppletLoader.this.h;
            if (fVar != null) {
                fVar.a(this.c, this.d, this.e);
            }
            com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
            if (fVarX != null) {
                fVarX.a(this.c, this.d, this.e);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$k */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class k extends Lambda implements Function1<IFinAppletLoader, Unit> {
        k() {
            super(1);
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
            JSEventListener.a.a(receiver, "onAppEnterBackground", "{\"mode\":\"hang\"}", fVarX != null ? Integer.valueOf(fVarX.h()) : null, (ValueCallback) null, 8, (Object) null);
            if (FinAppletLoader.this.i) {
                return;
            }
            com.finogeeks.lib.applet.main.f fVarX2 = FinAppletLoader.this.x();
            JSEventListener.a.a(receiver, "onAudioInterruptionBegin", "{\"mode\":\"hang\"}", fVarX2 != null ? Integer.valueOf(fVarX2.h()) : null, (ValueCallback) null, 8, (Object) null);
            FinAppletLoader.this.i = true;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$l */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class l extends Lambda implements Function1<IFinAppletLoader, Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str) {
            super(1);
            this.c = str;
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String str = this.c;
            com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
            JSEventListener.a.a(receiver, "onAppEnterForeground", str, fVarX != null ? Integer.valueOf(fVarX.h()) : null, (ValueCallback) null, 8, (Object) null);
            if (FinAppletLoader.this.i) {
                String string = new JSONObject().toString();
                com.finogeeks.lib.applet.main.f fVarX2 = FinAppletLoader.this.x();
                JSEventListener.a.a(receiver, "onAudioInterruptionEnd", string, fVarX2 != null ? Integer.valueOf(fVarX2.h()) : null, (ValueCallback) null, 8, (Object) null);
                FinAppletLoader.this.i = false;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$m */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class m extends Lambda implements Function1<IFinAppletLoader, Unit> {
        m() {
            super(1);
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c().c();
            com.finogeeks.lib.applet.api.f fVar = FinAppletLoader.this.h;
            if (fVar != null) {
                fVar.c();
            }
            com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
            if (fVarX != null) {
                fVarX.i();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$n */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class n implements Runnable {
        final /* synthetic */ boolean c;

        n(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.n().a(this.c, false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$o */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class o implements Runnable {
        final /* synthetic */ boolean c;

        o(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.n().a(this.c, true);
            FinAppletLoader.a(FinAppletLoader.this, (FinApplet) null, 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$p */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class p implements Runnable {
        final /* synthetic */ boolean c;

        p(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.n().b(this.c, false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$q */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class q implements Runnable {
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        q(boolean z, boolean z2) {
            this.c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.n().b(this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$r */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.n().a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$s */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class s extends Lambda implements Function1<IFinAppletLoader, Unit> {
        final /* synthetic */ Intent c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(Intent intent) {
            super(1);
            this.c = intent;
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c().a(this.c);
            com.finogeeks.lib.applet.api.f fVar = FinAppletLoader.this.h;
            if (fVar != null) {
                fVar.a(this.c);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$t */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class t extends Lambda implements Function1<IFinAppletLoader, Unit> {
        t() {
            super(1);
        }

        public final void a(IFinAppletLoader receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c().d();
            com.finogeeks.lib.applet.api.f fVar = FinAppletLoader.this.h;
            if (fVar != null) {
                fVar.d();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$u */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class u extends Lambda implements Function1<IFinAppletLoader, Unit> {
        u() {
            super(1);
        }

        public final void a(IFinAppletLoader receiver) {
            Page pageG;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
            if (fVarX != null && (pageG = fVarX.g()) != null) {
                pageG.d();
            }
            receiver.c().e();
            com.finogeeks.lib.applet.api.f fVar = FinAppletLoader.this.h;
            if (fVar != null) {
                fVar.e();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$v */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (FinAppletLoader.this.h().getA() instanceof FinAppletFailureState) {
                return;
            }
            FinAppletLoader.this.C();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$w */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class w implements Runnable {
        final /* synthetic */ FinApplet c;

        w(FinApplet finApplet) {
            this.c = finApplet;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletLoader.this.c(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$x */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.BooleanRef c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(Ref.BooleanRef booleanRef) {
            super(0);
            this.c = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException {
            boolean z = FinAppletLoader.this.r;
            boolean z2 = this.c.element;
            if (z != z2) {
                JSONObject jSONObjectA = com.finogeeks.lib.applet.modules.common.c.a(z2);
                FLog.d$default("onWeakNetworkChange", jSONObjectA.toString(), null, 4, null);
                JSEventListener.a.a(FinAppletLoader.this, "onWeakNetworkChange", jSONObjectA.toString(), (Integer) null, (ValueCallback) null, 12, (Object) null);
                FinAppletLoader.this.r = this.c.element;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$y */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    static final class y implements Runnable {
        final /* synthetic */ Ref.BooleanRef c;
        final /* synthetic */ x d;

        y(Ref.BooleanRef booleanRef, x xVar) {
            this.c = booleanRef;
            this.d = xVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.c.element = com.finogeeks.lib.applet.modules.common.c.b(FinAppletLoader.this.a);
            this.d.invoke2();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$z */
    /* JADX INFO: compiled from: FinAppletLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class z extends Lambda implements Function1<IFinAppletLoader, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Integer e;
        final /* synthetic */ ValueCallback f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.b$z$a */
        /* JADX INFO: compiled from: FinAppletLoader.kt */
        static final class a implements Runnable {
            final /* synthetic */ PageCore c;

            a(PageCore pageCore) {
                this.c = pageCore;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String h0 = this.c.getH0();
                if (Intrinsics.areEqual(FinAppletLoader.this.r().getHandleWebViewPreload(h0), AppConfig.HANDLE_WEB_VIEW_PRELOAD_STATIC)) {
                    FinAppletLoader.this.f.getWebViewManager().a(FinAppletLoader.this.u(), AppConfig.HANDLE_WEB_VIEW_PRELOAD_STATIC);
                }
                FinAppletLoader.this.t.c(h0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(String str, String str2, Integer num, ValueCallback valueCallback) {
            super(1);
            this.c = str;
            this.d = str2;
            this.e = num;
            this.f = valueCallback;
        }

        public final void a(IFinAppletLoader receiver) {
            String strG;
            String str;
            FinHTMLWebLayout finHTMLWebLayoutI;
            com.finogeeks.lib.applet.p009page.view.webview.g webView;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FLog.d$default("FinAppletLoader", "sendToServiceJSBridge event:" + this.c + " params:" + this.d + " viewId:" + this.e, null, 4, null);
            if (FinAppletLoader.this.u().isOfflineWeb()) {
                Host host = FinAppletLoader.this.t;
                if (host == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.host.AppHost");
                }
                OfflineWebManager b0 = ((AppHost) host).getB0();
                if (b0 != null && (finHTMLWebLayoutI = b0.i()) != null && (webView = finHTMLWebLayoutI.getWebView()) != null) {
                    webView.sendToWebJSBridge(this.c, this.d, this.e, this.f);
                }
            } else if (FinAppletLoader.this.u().isGame()) {
                GameManager.c cVar = GameManager.r;
                FragmentActivity fragmentActivity = FinAppletLoader.this.a;
                if (fragmentActivity == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
                }
                cVar.a((FinAppHomeActivity) fragmentActivity).sendToServiceJSBridge(this.c, this.d, 0, this.f);
            } else {
                receiver.m().sendToServiceJSBridge(this.c, this.d, this.e, this.f);
            }
            String str2 = this.c;
            if (str2 == null) {
                return;
            }
            int iHashCode = str2.hashCode();
            if (iHashCode == -1525293092) {
                str2.equals("DOMContentLoaded");
                return;
            }
            if (iHashCode != -925711308) {
                if (iHashCode == 203355805 && str2.equals("custom_event_PAGE_EVENT") && (str = this.d) != null && !StringsKt.isBlank(str)) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(this.d).optJSONObject("data");
                    if (!Intrinsics.areEqual("__DOMReady", jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("eventName") : null) || this.e == null) {
                        return;
                    }
                    com.finogeeks.lib.applet.main.f fVarX = FinAppletLoader.this.x();
                    PageCore pageCoreB = fVarX != null ? fVarX.b(this.e.intValue()) : null;
                    if (pageCoreB != null) {
                        pageCoreB.getPageWebView().setDomReady(true);
                        pageCoreB.a();
                        f1.a().postDelayed(new a(pageCoreB), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            if (str2.equals("custom_event_DOMReady")) {
                FLog.d$default("FinAppletLoader", "custom_event_DOMReady", null, 4, null);
                if (FinAppletLoader.this.f.getIsAppLaunchDurationRecorded() || this.e == null) {
                    return;
                }
                com.finogeeks.lib.applet.main.f fVarX2 = FinAppletLoader.this.x();
                Page pageA = fVarX2 != null ? fVarX2.a(this.e.intValue()) : null;
                if (pageA != null) {
                    FinAppInfo.StartParams startParams = FinAppletLoader.this.f.getStartParams();
                    if (startParams == null) {
                        strG = FinAppletLoader.this.r().getRootPath();
                        Intrinsics.checkExpressionValueIsNotNull(strG, "appConfig.rootPath");
                    } else {
                        strG = com.finogeeks.lib.applet.modules.ext.u.g(startParams.pageURL);
                        if (StringsKt.isBlank(strG)) {
                            strG = FinAppletLoader.this.r().getRootPath();
                            Intrinsics.checkExpressionValueIsNotNull(strG, "appConfig.rootPath");
                        }
                    }
                    if (StringsKt.startsWith$default(strG, "/", false, 2, (Object) null)) {
                        if (strG == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        strG = strG.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strG, "(this as java.lang.String).substring(startIndex)");
                    }
                    String str3 = pageA.K;
                    if (StringsKt.contains$default((CharSequence) str3, (CharSequence) strG, false, 2, (Object) null)) {
                        receiver.h().a(EventKt.APPLET_START_TYPE_COLD, str3, Integer.valueOf(pageA.getWebViewId()));
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IFinAppletLoader iFinAppletLoader) {
            a(iFinAppletLoader);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public FinAppletLoader(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.t = host;
        FragmentActivity l2 = host.getL();
        this.a = l2;
        this.b = LazyKt.lazy(new e());
        this.c = LazyKt.lazy(new g());
        this.d = LazyKt.lazy(f.b);
        this.e = LazyKt.lazy(new h());
        this.f = host.v();
        this.n = LazyKt.lazy(new b());
        this.o = LazyKt.lazy(new d());
        this.r = com.finogeeks.lib.applet.modules.common.c.b(l2);
    }

    private final boolean A() {
        if (u().isOfflineWeb()) {
            return true;
        }
        return getK() && h().getD();
    }

    private final void B() {
        if (A()) {
            IFinAppletLoader.a.a(this, new k(), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        if (A()) {
            IFinAppletLoader.a.a(this, new l(u().isGame() ? new JSONObject().toString() : CommonKt.getGSon().toJson(y())), null, 2, null);
            this.f.setAppOpenTime(System.currentTimeMillis());
        }
    }

    private final void D() throws JSONException {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = com.finogeeks.lib.applet.modules.common.c.b(this.a);
        x xVar = new x(booleanRef);
        if (booleanRef.element) {
            xVar.invoke2();
        } else {
            f1.a().postDelayed(new y(booleanRef, xVar), 600L);
        }
    }

    private final void E() {
        FinAppProcessClient.AppletLoadingCallback appletLoadingCallback;
        if ((this.a instanceof FinAppHomeActivity) && (appletLoadingCallback = FinAppProcessClient.INSTANCE.getAppletLoadingCallback()) != null && appletLoadingCallback.shouldShowCustomContent(u())) {
            this.a.runOnUiThread(new b0(appletLoadingCallback));
        }
    }

    private final void F() {
        h().b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig r() {
        return this.t.getAppConfig();
    }

    private final void s() {
        StoreManager.a aVar = StoreManager.n;
        Application application = this.a.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
        com.finogeeks.lib.applet.d.filestore.h hVarC = StoreManager.a.a(aVar, application, false, 2, null).c();
        if (!u().isLocalApplet() && !u().isLocalAssetsApplet() && !u().isLocalInterfaceApplet() && u().getPrivacySettingType() == 2 && !this.s) {
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(u().getFinStoreConfig());
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finAppInfo.finStoreConfig)");
            String appId = u().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            AppletApi.a.a(appletApiA, json, appId, 0L, (String) null, (String) null, 28, (Object) null).a(new i(hVarC));
            this.s = true;
            return;
        }
        if (u().getPrivacySettingType() == 1) {
            String appId2 = u().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId2, "finAppInfo.appId");
            if (hVarC.e(appId2) != null) {
                String appId3 = u().getAppId();
                Intrinsics.checkExpressionValueIsNotNull(appId3, "finAppInfo.appId");
                hVarC.c(appId3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig t() {
        return this.t.getFinAppConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppInfo u() {
        return this.t.getC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinStoreConfig v() {
        return this.t.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String w() {
        String frameworkVersion = u().getFrameworkVersion();
        Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "finAppInfo.frameworkVersion");
        return frameworkVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.main.f x() {
        return this.t.getB();
    }

    private final Map<String, Object> y() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Page pageR = this.t.r();
        PageCore pageCore = pageR != null ? pageR.getPageCore() : null;
        if (pageCore != null) {
            String h0 = pageCore.getH0();
            linkedHashMap.put("path", StringsKt.removeSuffix(StringsKt.substringBefore$default(h0, "?", (String) null, 2, (Object) null), (CharSequence) ".html"));
            String strSubstringAfter = StringsKt.substringAfter(h0, "?", "");
            if (StringsKt.isBlank(strSubstringAfter)) {
                strSubstringAfter = null;
            }
            linkedHashMap.put(SearchIntents.EXTRA_QUERY, strSubstringAfter != null ? com.finogeeks.lib.applet.modules.ext.u.k(strSubstringAfter) : null);
            FinAppInfo.StartParams startParams = u().getStartParams();
            if ((startParams != null ? startParams.referrerInfo : null) != null) {
                FinAppInfo.StartParams startParams2 = u().getStartParams();
                linkedHashMap.put("referrerInfo", startParams2 != null ? startParams2.referrerInfo : null);
            }
            if (this.t.getZ()) {
                linkedHashMap.put("relaunch", true);
            }
        } else if (u().getStartParams() != null) {
            linkedHashMap.put("path", u().getStartParams().pageURL);
            String str = u().getStartParams().launchParams;
            linkedHashMap.put(SearchIntents.EXTRA_QUERY, str != null ? com.finogeeks.lib.applet.modules.ext.u.k(str) : null);
            FinAppInfo.StartParams startParams3 = u().getStartParams();
            linkedHashMap.put("referrerInfo", startParams3 != null ? startParams3.referrerInfo : null);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoreManager z() {
        StoreManager.a aVar = StoreManager.n;
        Application application = this.a.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
        return StoreManager.a.a(aVar, application, false, 2, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public IFinAppletEventCallback a() {
        Lazy lazy = this.b;
        KProperty kProperty = u[0];
        return (IFinAppletEventCallback) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public FinAppDownloader g() {
        Lazy lazy = this.o;
        KProperty kProperty = u[5];
        return (FinAppDownloader) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public IFinAppletStateManager h() {
        Lazy lazy = this.e;
        KProperty kProperty = u[3];
        return (IFinAppletStateManager) lazy.getValue();
    }

    public AppletUpdateManager n() {
        Lazy lazy = this.n;
        KProperty kProperty = u[4];
        return (AppletUpdateManager) lazy.getValue();
    }

    public FinAppletEventManager o() {
        Lazy lazy = this.d;
        KProperty kProperty = u[2];
        return (FinAppletEventManager) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        IFinAppletLoader.a.a(this, new j(requestCode, resultCode, data), null, 2, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onCreate() {
        FLog.d$default("FinAppletLoader", "onCreate appType=" + u().getAppType(), null, 4, null);
        if (u().isLocalAssetsApplet()) {
            FLog.d$default("FinAppletLoader", "onCreate isLocalAssetsApplet", null, 4, null);
            E();
            p().e();
            return;
        }
        if (u().isLocalApplet()) {
            FLog.d$default("FinAppletLoader", "onCreate isLocalApplet", null, 4, null);
            E();
            p().a();
            return;
        }
        if (u().isLocalInterfaceApplet()) {
            p().b();
            return;
        }
        String appType = u().getAppType();
        if (appType != null) {
            switch (appType.hashCode()) {
                case -2093946451:
                    if (appType.equals("remoteDebug")) {
                        p().d();
                        return;
                    }
                    break;
                case -934348968:
                    if (appType.equals("review")) {
                        p().h();
                        return;
                    }
                    break;
                case -224813765:
                    if (appType.equals("development")) {
                        p().i();
                        return;
                    }
                    break;
                case 110628630:
                    if (appType.equals("trial")) {
                        p().g();
                        return;
                    }
                    break;
                case 1090594823:
                    if (appType.equals("release")) {
                        p().f();
                        return;
                    }
                    break;
                case 1984986705:
                    if (appType.equals("temporary")) {
                        p().c();
                        return;
                    }
                    break;
            }
        }
        throw new IllegalArgumentException("Unknown appType=" + u().getAppType());
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onDestroy() {
        if (Intrinsics.areEqual(u().getAppType(), "remoteDebug")) {
            RemoteDebugManager.B.a();
        }
        IFinAppletLoader.a.a(this, new m(), null, 2, null);
        h().f();
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onNewIntent(Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        IFinAppletLoader.a.a(this, new s(intent), null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onPause() {
        IFinAppletLoader.a.a(this, new t(), null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onResume() {
        if (h().getA() instanceof FinAppletFailureState) {
            return;
        }
        IFinAppletLoader.a.a(this, new u(), null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onStart() {
        f1.a().post(new v());
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void onStop() {
        B();
    }

    public com.finogeeks.lib.applet.main.load.d p() {
        Lazy lazy = this.c;
        KProperty kProperty = u[1];
        return (com.finogeeks.lib.applet.main.load.d) lazy.getValue();
    }

    public final void q() {
        String appId;
        if ((!Intrinsics.areEqual(u().getAppType(), "release")) || (appId = u().getAppId()) == null || StringsKt.isBlank(appId)) {
            return;
        }
        com.finogeeks.lib.applet.d.filestore.b bVarB = z().b();
        FinApplet finAppletA = z().b().a(appId, FinAppletType.RELEASE);
        if (finAppletA != null) {
            finAppletA.setNumberUsed(finAppletA.getNumberUsed() + 1);
            finAppletA.setTimeLastUsed(System.currentTimeMillis());
            bVarB.b(finAppletA);
            com.finogeeks.lib.applet.d.filestore.n nVarE = z().e();
            String userId = t().getUserId();
            Intrinsics.checkExpressionValueIsNotNull(userId, "finAppConfig.userId");
            nVarE.a(finAppletA, userId);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback) {
        if (getK() || u().isOfflineWeb()) {
            a(new z(event, params, viewId, valueCallback), new a0(event, params, viewId));
            return;
        }
        FLog.w$default("FinAppletLoader", "sendToServiceJSBridge, service not initialized, return event:" + event + " params:" + params + " viewId:" + viewId, null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public com.finogeeks.lib.applet.api.c c() {
        com.finogeeks.lib.applet.api.c cVar = this.g;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apisManager");
        }
        return cVar;
    }

    public void d(boolean z2) {
        this.k = z2;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void e() {
        FLog.d$default("FinAppletLoader", "onLaunchCalled()", null, 4, null);
        this.a.runOnUiThread(new r());
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getK() {
        return this.k;
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IEventRecorder.a.a(CommonKt.getEventRecorder(), com.finogeeks.lib.applet.modules.ext.u.g(u().getAppId()), u().getAppVersion(), u().getSequence(), u().isGrayVersion(), u().getFrameworkVersion(), u().getGroupId(), v().getApiServer(), jCurrentTimeMillis, this.f.getAppOpenTime(), jCurrentTimeMillis, this.t.a(this.t.D().getPagePath()), u().getFrom(), (IEventRecorder.c) null, 4096, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void j() {
        FLog.d$default("FinAppletLoader", "onServiceReady()", null, 4, null);
        if (!this.q) {
            F();
        }
        a(this.p, true);
        com.finogeeks.lib.applet.main.f fVarX = x();
        if (fVarX != null) {
            fVarX.j();
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void k() {
        Host.a(this.t, null, null, null, 7, null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getL() {
        return this.l;
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public AppService m() {
        AppService appService = this.j;
        if (appService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appService");
        }
        return appService;
    }

    public void c(boolean z2) {
        this.l = z2;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void d() {
        FLog.d$default("FinAppletLoader", "onServiceStart()", null, 4, null);
        this.q = true;
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(FinApplet finApplet) {
        if (getL() || com.finogeeks.lib.applet.modules.ext.a.d(this.a)) {
            return;
        }
        c0 c0Var = new c0(finApplet);
        if (Build.VERSION.SDK_INT < 26 && !com.finogeeks.lib.applet.service.j2v8.c.a(this.a, this.f.getPackageManager().getF()) && com.finogeeks.lib.applet.webview.b.a.a(this.a, Boolean.valueOf(t().isDisableTbs()), u().isDisableTbs())) {
            Looper.myQueue().addIdleHandler(new d0(c0Var));
        } else {
            c0Var.invoke2();
        }
    }

    public void a(com.finogeeks.lib.applet.api.c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.g = cVar;
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getM() {
        return this.m;
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(boolean z2) {
        this.m = z2;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void b(String str, String str2, int[] iArr, ValueCallback<String> valueCallback) {
        com.finogeeks.lib.applet.main.f fVarX = x();
        if (fVarX != null) {
            fVarX.a(str, str2, iArr);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void a(String str, String str2, int[] iArr, ValueCallback<String> valueCallback) {
        com.finogeeks.lib.applet.main.f fVarX = x();
        if (fVarX != null) {
            fVarX.b(str, str2, iArr);
        }
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void b(boolean z2) {
        this.a.runOnUiThread(new o(z2));
    }

    @Override // com.finogeeks.lib.applet.jsbridge.JSEventListener
    public void a(String event, String params, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.t.a(event, params, false, callback);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void b(boolean z2, int i2, String title, String message) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(message, "message");
        if (!z2) {
            IFinAppletStateManager iFinAppletStateManagerH = h();
            if (StringsKt.isBlank(message)) {
                message = this.a.getString(R.string.fin_applet_service_exception_download_failed);
                Intrinsics.checkExpressionValueIsNotNull(message, "activity.getString(R.str…xception_download_failed)");
            }
            iFinAppletStateManagerH.a(new Error(i2, title, message), false);
        }
        this.a.runOnUiThread(new n(z2));
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public boolean a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        FinAppInfo c2 = this.t.getC();
        if (!c2.isOfflineWeb() && !h().getC() && !h().getD()) {
            return false;
        }
        c cVar = new c(finAppInfo);
        if (!finAppInfo.isLocalAssetsApplet() && !finAppInfo.isLocalApplet()) {
            String appType = finAppInfo.getAppType();
            if (!Intrinsics.areEqual(appType, c2.getAppType())) {
                return false;
            }
            if (!finAppInfo.isLocalInterfaceApplet()) {
                if ((Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.TEMPORARY.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.REMOTE_DEBUG.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.REVIEW.getValue())) && (!Intrinsics.areEqual(finAppInfo.getSequence(), c2.getSequence()))) {
                    return false;
                }
                if ((Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.TRIAL.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.DEVELOPMENT.getValue())) && (!Intrinsics.areEqual(finAppInfo.getCodeId(), c2.getCodeId()))) {
                    return false;
                }
            }
            FinApplet finAppletB = g().b(c2.getAppId(), appType);
            if (finAppletB != null && ((!Intrinsics.areEqual(c2.getAppVersion(), finAppletB.getVersion())) || (!Intrinsics.areEqual(c2.getAppType(), finAppletB.getAppletType())) || (!Intrinsics.areEqual(c2.getMd5(), finAppletB.getFileMd5())))) {
                return false;
            }
            cVar.invoke2();
            a(true);
            return true;
        }
        if ((!Intrinsics.areEqual(finAppInfo.getAppVersion(), c2.getAppVersion())) || (!Intrinsics.areEqual(finAppInfo.getAppType(), c2.getAppType()))) {
            return false;
        }
        cVar.invoke2();
        return true;
    }

    private final void d(FinApplet finApplet) {
        FLog.d$default("FinAppletLoader", "sync app", null, 4, null);
        new FinAppSyncManager().a(this.t, new g0(new e0(finApplet), new f0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(FinApplet finApplet) {
        FLog.d$default("FinAppletLoader", "onCreate", null, 4, null);
        c(true);
        this.t.K();
        a(new com.finogeeks.lib.applet.api.c(this.t, this, v()));
        c().b();
        if (u().isApplet() || u().isComponent()) {
            com.finogeeks.lib.applet.api.f fVar = new com.finogeeks.lib.applet.api.f(this.t, this, v());
            this.h = fVar;
            fVar.b();
        }
        if (u().isGame()) {
            GameManager.c cVar = GameManager.r;
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            cVar.a((FinAppHomeActivity) fragmentActivity).j();
        }
        if (!u().isOfflineWeb()) {
            this.j = new AppService(this.t);
            if (!u().isGame()) {
                d(true);
            }
        }
        this.f.setDomainCrts();
        d(finApplet);
        Host host = this.t;
        if (host instanceof AppHost) {
            ((AppHost) host).g0();
        }
        this.t.L();
        if (u().isOfflineWeb()) {
            Host host2 = this.t;
            if (host2 instanceof AppHost) {
                ((AppHost) host2).a(c());
            }
        } else if (u().isGame()) {
            Host host3 = this.t;
            if (host3 instanceof AppHost) {
                ((AppHost) host3).a(m(), c());
                d(true);
            }
        } else {
            Host host4 = this.t;
            com.finogeeks.lib.applet.api.f fVar2 = this.h;
            if (fVar2 == null) {
                Intrinsics.throwNpe();
            }
            host4.a(fVar2, c(), m());
        }
        this.t.k();
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(Function1<? super IFinAppletLoader, Unit> action, Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(action, "action");
        if (getL()) {
            action.invoke(this);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(boolean z2, String networkType) throws JSONException {
        Intrinsics.checkParameterIsNotNull(networkType, "networkType");
        D();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("isConnected", Boolean.valueOf(z2));
        jsonObject.addProperty("networkType", networkType);
        String string = jsonObject.toString();
        com.finogeeks.lib.applet.main.f fVarX = x();
        JSEventListener.a.a(this, "onNetworkStatusChange", string, fVarX != null ? Integer.valueOf(fVarX.h()) : null, (ValueCallback) null, 8, (Object) null);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(String str, boolean z2) {
        if (z2) {
            String str2 = this.p;
            if (str2 != null) {
                JSEventListener.a.a((JSEventListener) this, "onServiceReadyDone", str2, (Integer) 0, (ValueCallback) null, 8, (Object) null);
                this.p = null;
                return;
            }
            return;
        }
        if (m().getD()) {
            JSEventListener.a.a((JSEventListener) this, "onServiceReadyDone", str != null ? str : "{}", (Integer) 0, (ValueCallback) null, 8, (Object) null);
            return;
        }
        if (str == null) {
            str = "{}";
        }
        this.p = str;
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(boolean z2, boolean z3) {
        s();
        this.a.runOnUiThread(new q(z2, z3));
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(boolean z2, int i2, String title, String message) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(message, "message");
        FLog.d$default("FinAppletLoader", "onGetAppletInfoFailure errorCode=" + i2 + " title=" + title + " message=" + message + " hasDownloadedApplet=" + z2, null, 4, null);
        h().a(new Error(i2, title, message), z2);
        this.a.runOnUiThread(new p(z2));
    }

    static /* synthetic */ void a(FinAppletLoader finAppletLoader, FinApplet finApplet, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            finApplet = null;
        }
        finAppletLoader.c(finApplet);
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(FinApplet finApplet) {
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        this.a.runOnUiThread(new w(finApplet));
    }

    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(String appId, String str) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        String fromAppId = u().getFromAppId();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("appId", appId);
        Gson gSon = CommonKt.getGSon();
        if (str == null) {
            str = "{}";
        }
        jsonObject.add("extraData", (JsonElement) gSon.fromJson(str, JsonObject.class));
        if (u().getStartParams() != null) {
            FinAppInfo.StartParams startParams = u().getStartParams();
            if (startParams != null) {
                startParams.referrerInfo = jsonObject;
            }
        } else {
            u().setStartParams(new FinAppInfo.StartParams((String) null, (String) null, (String) null, jsonObject));
        }
        u().setFromAppId(fromAppId);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0187  */
    /* JADX WARN: Code duplicated, block: B:57:0x0331  */
    /* JADX WARN: Code duplicated, block: B:63:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x03f8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.main.load.IFinAppletLoader
    public void a(String eventName, String str, long j2, boolean z2, Map<String, ? extends Object> map) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        if (str == null) {
            FinAppletEventManager finAppletEventManagerO = o();
            String appId = u().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
            finAppletEventManagerO.a(appId, eventName, j2);
        } else {
            FinAppletEventManager finAppletEventManagerO2 = o();
            String appId2 = u().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId2, "finAppInfo.appId");
            finAppletEventManagerO2.a(appId2, str, eventName, j2);
        }
        IAppletPerformanceManager performanceManager = this.f.getPerformanceManager();
        Long l2 = (Long) (map != null ? map.get("packageSize") : null);
        switch (eventName.hashCode()) {
            case -2128375567:
                if (eventName.equals("unzip_sub_package_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_APP, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, l2, null, null, null, null, null, null, null, 4169712, null));
                }
                break;
            case -2033913263:
                if (eventName.equals("download_sub_package_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_PACKAGE, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, l2, null, null, null, null, null, null, null, 4169712, null));
                }
                break;
            case -1852293494:
                if (eventName.equals("unzip_framework_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_FRAMEWORK, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case -1541143341:
                if (eventName.equals("unzip_sub_package_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_APP, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, 4186096, null));
                }
                break;
            case -879414998:
                if (eventName.equals("download_framework_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_FRAMEWORK, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case -583008838:
                if (eventName.equals("download_framework_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_FRAMEWORK, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, l2, null, null, null, null, null, null, null, 4177908, null));
                }
                break;
            case -256857669:
                if (eventName.equals("launch_applet_done")) {
                    performanceManager.traceEventEnd(new Performance("inner", Performance.EntryName.PROCESS_LAUNCH, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 23500951:
                if (eventName.equals("get_applet_info_done")) {
                    performanceManager.traceEventEnd(new Performance("navigation", Performance.EntryName.APP_INFO, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 295745296:
                if (eventName.equals("download_applet_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_PACKAGE, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, l2, null, null, null, null, null, null, null, 4169712, null));
                }
                break;
            case 453080176:
                if (eventName.equals("unzip_applet_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_APP, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, l2, null, null, null, null, null, null, null, 4169712, null));
                }
                break;
            case 590762249:
                if (eventName.equals("get_framework_info_done")) {
                    performanceManager.traceEventEnd(new Performance("navigation", Performance.EntryName.FRAMEWORK_INFO, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 592159380:
                if (eventName.equals("download_applet_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_PACKAGE, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, 4186096, null));
                }
                break;
            case 641336649:
                if (eventName.equals("launch_applet_start")) {
                    performanceManager.traceEventStart(new Performance("inner", Performance.EntryName.PROCESS_LAUNCH, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 742519277:
                if (eventName.equals("get_applet_info_start")) {
                    performanceManager.traceEventStart(new Performance("navigation", Performance.EntryName.APP_INFO, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 771081306:
                if (eventName.equals("unzip_framework_done")) {
                    performanceManager.traceEventEnd(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_FRAMEWORK, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, l2, null, null, null, null, null, null, null, 4177908, null));
                }
                break;
            case 1147750331:
                if (eventName.equals("get_framework_info_start")) {
                    performanceManager.traceEventStart(new Performance("navigation", Performance.EntryName.FRAMEWORK_INFO, null, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194292, null));
                }
                break;
            case 1174573364:
                if (eventName.equals("unzip_applet_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.UNZIP_APP, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, 4186096, null));
                }
                break;
            case 1387188083:
                if (eventName.equals("download_sub_package_start")) {
                    performanceManager.traceEventStart(new Performance(Performance.EntryType.LOAD_PACKAGE, Performance.EntryName.DOWNLOAD_PACKAGE, str, Long.valueOf(j2), null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, 4186096, null));
                }
                break;
        }
        if (z2) {
            h().a(eventName);
        }
    }
}
