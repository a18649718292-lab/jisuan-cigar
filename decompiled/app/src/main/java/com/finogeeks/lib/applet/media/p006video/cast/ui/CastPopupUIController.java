package com.finogeeks.lib.applet.media.p006video.cast.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheet;
import com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener;
import com.finogeeks.lib.applet.f.b.e;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandler;
import com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandlerHelper;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastMediaDevice;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastTransportState;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastVideo;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNACastEventListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAPauseEventListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAPlayEventListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNASeekToEventListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.DLNAStopEventListener;
import com.finogeeks.lib.applet.media.p006video.cast.listener.OnCastMediaDeviceRegistryListener;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FinTimer;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: CastPopupUIController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019*\u00015\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010;\u001a\u00020<H\u0002J\u0018\u0010=\u001a\u00020<2\b\b\u0002\u0010.\u001a\u00020/2\u0006\u00109\u001a\u00020:J\u0012\u0010>\u001a\u00020<2\b\b\u0002\u0010.\u001a\u00020/H\u0002J\b\u0010?\u001a\u00020<H\u0002J\b\u0010@\u001a\u00020<H\u0002J\b\u0010A\u001a\u00020\u000bH\u0002J\u001a\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0&0CH\u0002J\u0010\u0010D\u001a\u00020<2\u0006\u0010E\u001a\u00020FH\u0002J\u0006\u0010G\u001a\u00020<J\b\u0010H\u001a\u00020<H\u0002J\b\u0010I\u001a\u00020/H\u0002J\b\u0010J\u001a\u00020<H\u0016J\u0010\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020\u001eH\u0016J\u0010\u0010M\u001a\u00020<2\u0006\u0010L\u001a\u00020\u001eH\u0016J\u0010\u0010N\u001a\u00020<2\u0006\u0010L\u001a\u00020\u001eH\u0016J\b\u0010O\u001a\u00020<H\u0016J\b\u0010P\u001a\u00020<H\u0016J\b\u0010Q\u001a\u00020<H\u0016J\b\u0010R\u001a\u00020<H\u0016J\b\u0010S\u001a\u00020<H\u0002J\b\u0010T\u001a\u00020<H\u0002J\b\u0010U\u001a\u00020<H\u0003J\u0006\u0010V\u001a\u00020<J\u0006\u0010W\u001a\u00020<J\u000e\u0010X\u001a\u00020<2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010Y\u001a\u00020<H\u0002J\u0006\u0010Z\u001a\u00020<J\b\u0010[\u001a\u00020<H\u0002J\b\u0010\\\u001a\u00020<H\u0002J\b\u0010]\u001a\u00020<H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0&2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0&8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0004\n\u0002\u00106R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserverAdapter;", "Lcom/finogeeks/lib/applet/media/video/cast/listener/OnCastMediaDeviceRegistryListener;", f.X, "Landroid/content/Context;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "castBBarUIController", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;)V", "CAN_CONNECT_KEY", "", "CAST_TIPS_PATH", "DEVICE_TYPE", "IS_CONNECTED_KEY", "TAG", "getTAG", "()Ljava/lang/String;", "actionListener", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingUIActionListener;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "bottomVSheet", "Lcom/finogeeks/lib/applet/externallib/bottomsheet/BottomSheet;", "getCastBBarUIController", "()Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;", "getContext", "()Landroid/content/Context;", "devices", "", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastMediaDevice;", "devicesUIItems", "", "endRunnable", "Ljava/lang/Runnable;", "finTimer", "Lcom/finogeeks/lib/applet/utils/FinTimer;", "<set-?>", "", "historyConnectedDeviceIds", "getHistoryConnectedDeviceIds", "()Ljava/util/List;", "setHistoryConnectedDeviceIds", "(Ljava/util/List;)V", "historyConnectedDeviceIds$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "isBottom", "", "isNeedSynchronized", "isSearching", "mAdapter", "Lcom/finogeeks/lib/applet/externallib/multitype/MultiTypeAdapter;", "repeatListener", "com/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController$repeatListener$1", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController$repeatListener$1;", "rv_fin_cast_devices", "Landroidx/recyclerview/widget/RecyclerView;", "videoData", "Lcom/finogeeks/lib/applet/media/video/cast/ui/VideoData;", "configView", "", "createDevicesPopup", "createVerticalBottomSheet", "dismissBottomSheet", "dismissPopup", "getVideoPath", "groupDevice", "", "iniView", "view", "Landroid/view/View;", "init", "initListData", "isPopupShowing", "onDestroy", "onDeviceAdded", "device", "onDeviceRemoved", "onDeviceUpdated", "onPause", "onResume", "onStart", "onStop", "pauseCallBack", "playCallBack", "prepareData", "quitCast", "removeCastObserver", "setOnCastingUIActionListener", "showBottomSheet", "showPopup", "startSynchronizePosition", "startTimer", "stopCallBack", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CastPopupUIController extends LifecycleObserverAdapter implements OnCastMediaDeviceRegistryListener {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastPopupUIController.class), "historyConnectedDeviceIds", "getHistoryConnectedDeviceIds()Ljava/util/List;"))};
    private static CastMediaDevice castingDev;
    private final String CAN_CONNECT_KEY;
    private final String CAST_TIPS_PATH;
    private final String DEVICE_TYPE;
    private final String IS_CONNECTED_KEY;
    private final String TAG;
    private CastingUIActionListener actionListener;
    private AppConfig appConfig;
    private BottomSheet bottomVSheet;
    private final CastingBottomBarUIController castBBarUIController;
    private final Context context;
    private final List<CastMediaDevice> devices;
    private final List<Object> devicesUIItems;
    private Runnable endRunnable;
    private final FinTimer finTimer;
    private final PrefDelegate historyConnectedDeviceIds$delegate;
    private final Host host;
    private boolean isBottom;
    private volatile boolean isNeedSynchronized;
    private boolean isSearching;
    private final e mAdapter;
    private final CastPopupUIController$repeatListener$1 repeatListener;
    private RecyclerView rv_fin_cast_devices;
    private VideoData videoData;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CastTransportState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[CastTransportState.PLAYING.ordinal()] = 1;
            iArr[CastTransportState.STOPPED.ordinal()] = 2;
            iArr[CastTransportState.PAUSED_PLAYBACK.ordinal()] = 3;
        }
    }

    public CastPopupUIController(Context context, Host host, CastingBottomBarUIController castBBarUIController) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(castBBarUIController, "castBBarUIController");
        this.context = context;
        this.host = host;
        this.castBBarUIController = castBBarUIController;
        this.TAG = "CastPopupUIController";
        this.CAST_TIPS_PATH = "file:///android_asset/web/cast/cast_tips.html";
        this.mAdapter = new e();
        this.devicesUIItems = new ArrayList();
        this.devices = new ArrayList();
        this.DEVICE_TYPE = "MediaRenderer";
        this.isBottom = true;
        this.historyConnectedDeviceIds$delegate = new PrefDelegate(context, "cast-historyConnectedDeviceIds", CollectionsKt.emptyList(), null, 8, null);
        this.endRunnable = new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController$endRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                FLog.d$default(this.this$0.getTAG(), "endRunnable", null, 4, null);
                for (Object obj : this.this$0.devicesUIItems) {
                    if (obj instanceof CastTitleItem) {
                        ((CastTitleItem) obj).setLoading(false);
                    }
                }
                this.this$0.prepareData();
            }
        };
        this.finTimer = new FinTimer();
        this.repeatListener = new CastPopupUIController$repeatListener$1(this);
        this.IS_CONNECTED_KEY = "is_connected";
        this.CAN_CONNECT_KEY = "can_connect";
    }

    private final void configView() {
        RecyclerView recyclerView = this.rv_fin_cast_devices;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            this.mAdapter.a(CastDeviceItem.class, new CastDeviceItemViewBinder(new Function1<CastDeviceItem, Unit>() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController$configView$$inlined$run$lambda$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CastDeviceItem castDeviceItem) throws IllegalAccessException, InstantiationException {
                    invoke2(castDeviceItem);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CastDeviceItem it) throws IllegalAccessException, InstantiationException {
                    String name;
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    this.this$0.getCastBBarUIController().castConnectingUIShow();
                    this.this$0.getCastBBarUIController().setCastingStatusViewHide(false, true);
                    String tag = this.this$0.getTAG();
                    StringBuilder sb = new StringBuilder("cast:videoSrc :");
                    VideoData videoData = this.this$0.videoData;
                    sb.append(videoData != null ? videoData.getSrc() : null);
                    FLog.d$default(tag, sb.toString(), null, 4, null);
                    it.setSelected(true);
                    this.this$0.isNeedSynchronized = true;
                    String videoPath = this.this$0.getVideoPath();
                    DLNACastHandler dLNACastHandler = DLNACastHandlerHelper.INSTANCE.getDLNACastHandler();
                    CastMediaDevice device = it.getDevice();
                    VideoData videoData2 = this.this$0.videoData;
                    if (videoData2 == null || (name = videoData2.getName()) == null) {
                        name = "Video";
                    }
                    dLNACastHandler.cast(device, new CastVideo(videoPath, name, null, 0L, 0L, 0L, 60, null));
                    CastPopupUIController.castingDev = it.getDevice();
                    this.this$0.dismissPopup();
                }
            }));
            this.mAdapter.a(CastTitleItem.class, new CastTitleItemViewBinder());
            this.mAdapter.a(this.devicesUIItems);
            recyclerView.setAdapter(this.mAdapter);
            initListData();
        }
    }

    public static /* synthetic */ void createDevicesPopup$default(CastPopupUIController castPopupUIController, boolean z, VideoData videoData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        castPopupUIController.createDevicesPopup(z, videoData);
    }

    private final void createVerticalBottomSheet(boolean isBottom) {
        BottomSheet bottomSheetCreate;
        BottomSheetListener bottomSheetListener = new BottomSheetListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController$createVerticalBottomSheet$bottomSheetListener$1
            @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
            public void onSheetDismissed(BottomSheet bottomSheet, Object object, int dismissEvent) {
                Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
                CastingUIActionListener castingUIActionListener = this.this$0.actionListener;
                if (castingUIActionListener != null) {
                    castingUIActionListener.onPopupHide();
                }
            }

            @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
            public void onSheetItemSelected(BottomSheet bottomSheet, MenuItem item, Object object) {
                Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            }

            @Override // com.finogeeks.lib.applet.externallib.bottomsheet.BottomSheetListener
            public void onSheetShown(BottomSheet bottomSheet, Object object) {
                Intrinsics.checkParameterIsNotNull(bottomSheet, "bottomSheet");
            }
        };
        if (isBottom) {
            BottomSheet.Builder builder = new BottomSheet.Builder(this.context, R.style.FinAppletTheme_BottomSheet_Cast);
            View view = LayoutInflater.from(this.context).inflate(R.layout.fin_applet_cast_v_bottom_popup_window, (ViewGroup) null);
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            iniView(view);
            builder.setView(view);
            builder.enableDrag(false);
            builder.setListener(bottomSheetListener);
            bottomSheetCreate = builder.create();
        } else {
            BottomSheet.Builder builder2 = new BottomSheet.Builder(this.context, R.style.FinAppletTheme_RightSheet_Cast);
            View view2 = LayoutInflater.from(this.context).inflate(R.layout.fin_applet_cast_v_right_popup_window, (ViewGroup) null);
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            iniView(view2);
            builder2.isRight(true);
            builder2.enableDrag(false);
            builder2.setView(view2);
            builder2.setListener(bottomSheetListener);
            bottomSheetCreate = builder2.create();
        }
        this.bottomVSheet = bottomSheetCreate;
    }

    static /* synthetic */ void createVerticalBottomSheet$default(CastPopupUIController castPopupUIController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        castPopupUIController.createVerticalBottomSheet(z);
    }

    private final void dismissBottomSheet() {
        BottomSheet bottomSheet = this.bottomVSheet;
        if (bottomSheet != null) {
            bottomSheet.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissPopup() {
        dismissBottomSheet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getHistoryConnectedDeviceIds() {
        return (List) this.historyConnectedDeviceIds$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getVideoPath() {
        String absolutePath;
        VideoData videoData = this.videoData;
        if (u.f(videoData != null ? videoData.getSrc() : null)) {
            VideoData videoData2 = this.videoData;
            if (videoData2 == null) {
                Intrinsics.throwNpe();
            }
            return videoData2.getSrc();
        }
        AppConfig appConfig = this.appConfig;
        if (appConfig != null) {
            Context context = this.context;
            VideoData videoData3 = this.videoData;
            if (videoData3 == null) {
                Intrinsics.throwNpe();
            }
            File localFile = appConfig.getLocalFile(context, videoData3.getSrc());
            if (localFile != null && (absolutePath = localFile.getAbsolutePath()) != null) {
                return absolutePath;
            }
        }
        return "";
    }

    private final Map<String, List<CastMediaDevice>> groupDevice() {
        List<CastMediaDevice> list = this.devices;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = getHistoryConnectedDeviceIds().contains(((CastMediaDevice) obj).getId()) ? this.IS_CONNECTED_KEY : this.CAN_CONNECT_KEY;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    private final void iniView(View view) {
        this.rv_fin_cast_devices = (RecyclerView) view.findViewById(R.id.rv_fin_cast_devices);
        view.findViewById(R.id.iv_fin_cast_close).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.iniView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CastPopupUIController.this.dismissPopup();
            }
        });
        view.findViewById(R.id.tv_fin_cast_title_tips).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.iniView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (!CastPopupUIController.this.isBottom) {
                    CastPopupUIController.this.dismissPopup();
                }
                IntentsKt.a(CastPopupUIController.this.getContext(), CastPopupUIController.this.host.getAppId(), CastPopupUIController.this.host.getC().isDisableTbs(), CastPopupUIController.this.CAST_TIPS_PATH, (80 & 8) != 0 ? null : CastPopupUIController.this.getContext().getString(R.string.fin_applet_cast_pop_control_tips), (80 & 16) != 0 ? "default" : null, (80 & 32) != 0 ? null : null, (80 & 64) != 0 ? "default" : null);
            }
        });
        configView();
    }

    private final void initListData() {
        this.devicesUIItems.clear();
        if (this.devices.isEmpty()) {
            List<Object> list = this.devicesUIItems;
            String string = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…p_item_title_can_connect)");
            list.add(new CastTitleItem(string, true));
        } else {
            Map<String, List<CastMediaDevice>> mapGroupDevice = groupDevice();
            List<CastMediaDevice> listEmptyList = mapGroupDevice.get(this.IS_CONNECTED_KEY);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<CastMediaDevice> listEmptyList2 = mapGroupDevice.get(this.CAN_CONNECT_KEY);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty() && (!listEmptyList2.isEmpty())) {
                List<Object> list2 = this.devicesUIItems;
                String string2 = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect);
                Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.stri…p_item_title_can_connect)");
                list2.add(new CastTitleItem(string2, true));
                for (CastMediaDevice castMediaDevice : listEmptyList2) {
                    this.devicesUIItems.add(new CastDeviceItem(castMediaDevice.getName(), castMediaDevice, false, false, 12, null));
                }
            }
            if ((!listEmptyList.isEmpty()) && listEmptyList2.isEmpty()) {
                List<Object> list3 = this.devicesUIItems;
                String string3 = this.context.getString(R.string.fin_applet_cast_pop_item_title_near_connected);
                Intrinsics.checkExpressionValueIsNotNull(string3, "context.getString(R.stri…tem_title_near_connected)");
                list3.add(new CastTitleItem(string3, false));
                for (CastMediaDevice castMediaDevice2 : listEmptyList) {
                    List<Object> list4 = this.devicesUIItems;
                    String name = castMediaDevice2.getName();
                    CastMediaDevice castMediaDevice3 = castingDev;
                    list4.add(new CastDeviceItem(name, castMediaDevice2, Intrinsics.areEqual(castMediaDevice3 != null ? castMediaDevice3.getId() : null, castMediaDevice2.getId()), false, 8, null));
                }
                List<Object> list5 = this.devicesUIItems;
                String string4 = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect_other);
                Intrinsics.checkExpressionValueIsNotNull(string4, "context.getString(R.stri…_title_can_connect_other)");
                list5.add(new CastTitleItem(string4, true));
            }
            if ((!listEmptyList.isEmpty()) && (!listEmptyList2.isEmpty())) {
                List<Object> list6 = this.devicesUIItems;
                String string5 = this.context.getString(R.string.fin_applet_cast_pop_item_title_near_connected);
                Intrinsics.checkExpressionValueIsNotNull(string5, "context.getString(R.stri…tem_title_near_connected)");
                list6.add(new CastTitleItem(string5, false));
                for (CastMediaDevice castMediaDevice4 : listEmptyList) {
                    List<Object> list7 = this.devicesUIItems;
                    String name2 = castMediaDevice4.getName();
                    CastMediaDevice castMediaDevice5 = castingDev;
                    list7.add(new CastDeviceItem(name2, castMediaDevice4, Intrinsics.areEqual(castMediaDevice5 != null ? castMediaDevice5.getId() : null, castMediaDevice4.getId()), false, 8, null));
                }
                List<Object> list8 = this.devicesUIItems;
                String string6 = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect_other);
                Intrinsics.checkExpressionValueIsNotNull(string6, "context.getString(R.stri…_title_can_connect_other)");
                list8.add(new CastTitleItem(string6, true));
                for (CastMediaDevice castMediaDevice6 : listEmptyList2) {
                    this.devicesUIItems.add(new CastDeviceItem(castMediaDevice6.getName(), castMediaDevice6, false, false, 12, null));
                }
            }
        }
        this.mAdapter.notifyDataSetChanged();
    }

    private final boolean isPopupShowing() {
        RecyclerView recyclerView = this.rv_fin_cast_devices;
        return Intrinsics.areEqual((Object) (recyclerView != null ? Boolean.valueOf(recyclerView.isAttachedToWindow()) : null), (Object) true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void pauseCallBack() {
        this.castBBarUIController.onCastPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void playCallBack() {
        startSynchronizePosition();
        this.castBBarUIController.onCastPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareData() {
        if (isPopupShowing()) {
            this.devicesUIItems.clear();
            if (this.devices.isEmpty()) {
                List<Object> list = this.devicesUIItems;
                String string = this.context.getString(R.string.fin_applet_cast_pop_item_title_no_dev_to_con);
                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…item_title_no_dev_to_con)");
                list.add(new CastTitleItem(string, false));
            } else {
                Map<String, List<CastMediaDevice>> mapGroupDevice = groupDevice();
                List<CastMediaDevice> listEmptyList = mapGroupDevice.get(this.IS_CONNECTED_KEY);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<CastMediaDevice> listEmptyList2 = mapGroupDevice.get(this.CAN_CONNECT_KEY);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty() && (!listEmptyList2.isEmpty())) {
                    List<Object> list2 = this.devicesUIItems;
                    String string2 = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.stri…p_item_title_can_connect)");
                    list2.add(new CastTitleItem(string2, false));
                    for (CastMediaDevice castMediaDevice : listEmptyList2) {
                        this.devicesUIItems.add(new CastDeviceItem(castMediaDevice.getName(), castMediaDevice, false, false, 12, null));
                    }
                }
                if ((!listEmptyList.isEmpty()) && listEmptyList2.isEmpty()) {
                    List<Object> list3 = this.devicesUIItems;
                    String string3 = this.context.getString(R.string.fin_applet_cast_pop_item_title_near_connected);
                    Intrinsics.checkExpressionValueIsNotNull(string3, "context.getString(R.stri…tem_title_near_connected)");
                    list3.add(new CastTitleItem(string3, false));
                    for (CastMediaDevice castMediaDevice2 : listEmptyList) {
                        List<Object> list4 = this.devicesUIItems;
                        String name = castMediaDevice2.getName();
                        CastMediaDevice castMediaDevice3 = castingDev;
                        list4.add(new CastDeviceItem(name, castMediaDevice2, Intrinsics.areEqual(castMediaDevice3 != null ? castMediaDevice3.getId() : null, castMediaDevice2.getId()), false, 8, null));
                    }
                    List<Object> list5 = this.devicesUIItems;
                    String string4 = this.context.getString(R.string.fin_applet_cast_pop_item_title_no_other_dev);
                    Intrinsics.checkExpressionValueIsNotNull(string4, "context.getString(R.stri…_item_title_no_other_dev)");
                    list5.add(new CastTitleItem(string4, false));
                }
                if ((!listEmptyList.isEmpty()) && (!listEmptyList2.isEmpty())) {
                    List<Object> list6 = this.devicesUIItems;
                    String string5 = this.context.getString(R.string.fin_applet_cast_pop_item_title_near_connected);
                    Intrinsics.checkExpressionValueIsNotNull(string5, "context.getString(R.stri…tem_title_near_connected)");
                    list6.add(new CastTitleItem(string5, false));
                    for (CastMediaDevice castMediaDevice4 : listEmptyList) {
                        List<Object> list7 = this.devicesUIItems;
                        String name2 = castMediaDevice4.getName();
                        CastMediaDevice castMediaDevice5 = castingDev;
                        list7.add(new CastDeviceItem(name2, castMediaDevice4, Intrinsics.areEqual(castMediaDevice5 != null ? castMediaDevice5.getId() : null, castMediaDevice4.getId()), false, 8, null));
                    }
                    List<Object> list8 = this.devicesUIItems;
                    String string6 = this.context.getString(R.string.fin_applet_cast_pop_item_title_can_connect_other);
                    Intrinsics.checkExpressionValueIsNotNull(string6, "context.getString(R.stri…_title_can_connect_other)");
                    list8.add(new CastTitleItem(string6, false));
                    for (CastMediaDevice castMediaDevice6 : listEmptyList2) {
                        this.devicesUIItems.add(new CastDeviceItem(castMediaDevice6.getName(), castMediaDevice6, false, false, 12, null));
                    }
                }
            }
            this.mAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHistoryConnectedDeviceIds(List<String> list) {
        this.historyConnectedDeviceIds$delegate.setValue(this, $$delegatedProperties[0], list);
    }

    private final void showBottomSheet() {
        BottomSheet bottomSheet = this.bottomVSheet;
        if (bottomSheet == null || bottomSheet.isShowing()) {
            return;
        }
        CastingUIActionListener castingUIActionListener = this.actionListener;
        if (castingUIActionListener != null) {
            castingUIActionListener.onPopupShow();
        }
        bottomSheet.show();
    }

    private final void startSynchronizePosition() {
        if (this.isNeedSynchronized) {
            VideoData videoData = this.videoData;
            long jLongValue = s.a(videoData != null ? Long.valueOf(videoData.getPosition()) : null).longValue();
            if (jLongValue > 1000) {
                DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().seekTo(jLongValue);
                this.isNeedSynchronized = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void startTimer() {
        this.finTimer.a(1000L, -1, this.repeatListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void stopCallBack() {
        this.castBBarUIController.onCastStop();
    }

    public final void createDevicesPopup(boolean isBottom, VideoData videoData) {
        Intrinsics.checkParameterIsNotNull(videoData, "videoData");
        this.isBottom = isBottom;
        this.videoData = videoData;
        createVerticalBottomSheet(isBottom);
        f1.a().removeCallbacks(this.endRunnable);
        f1.a().postDelayed(this.endRunnable, PreConnectManager.CONNECT_INTERNAL);
    }

    public final CastingBottomBarUIController getCastBBarUIController() {
        return this.castBBarUIController;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void init() {
        FLog.d$default(this.TAG, "init  " + hashCode(), null, 4, null);
        this.appConfig = this.host.getAppConfig();
        this.host.getLifecycleRegistry().addObserver(this);
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().init(this.context);
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().registerDeviceListener(this);
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().registerActionCallbacks(new DLNACastEventListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.init.1
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onFailed(String errMsg) {
                CastPopupUIController.this.getCastBBarUIController().castFailedUIShow();
                String tag = CastPopupUIController.this.getTAG();
                StringBuilder sb = new StringBuilder("DLNACastEventListener  src:");
                VideoData videoData = CastPopupUIController.this.videoData;
                sb.append(videoData != null ? videoData.getSrc() : null);
                sb.append(".u onFailed : ");
                sb.append(errMsg);
                FLog.d$default(tag, sb.toString(), null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onSuccess(String result) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNACastEventListener onSuccess : " + result, null, 4, null);
                f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController$init$1$onSuccess$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().play();
                    }
                }, 300L);
                CastMediaDevice castMediaDevice = CastPopupUIController.castingDev;
                if (castMediaDevice != null) {
                    List mutableList = CollectionsKt.toMutableList((Collection) CastPopupUIController.this.getHistoryConnectedDeviceIds());
                    if (!mutableList.contains(castMediaDevice.getId())) {
                        mutableList.add(castMediaDevice.getId());
                        CastPopupUIController.this.setHistoryConnectedDeviceIds(mutableList);
                    }
                }
                CastPopupUIController.this.getCastBBarUIController().castingUIShow();
                CastPopupUIController.this.startTimer();
            }
        }, new DLNAPauseEventListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.init.2
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onFailed(String errMsg) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAPauseEventListener onFailed : " + errMsg, null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onSuccess(Void result) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAPauseEventListener onSuccess : " + result, null, 4, null);
            }
        }, new DLNAPlayEventListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.init.3
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onFailed(String errMsg) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAPlayEventListener onFailed : " + errMsg, null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onSuccess(Void result) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAPlayEventListener onSuccess : " + result, null, 4, null);
            }
        }, new DLNASeekToEventListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.init.4
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onFailed(String errMsg) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNASeekToEventListener onFailed : " + errMsg, null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onSuccess(Long result) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNASeekToEventListener onSuccess : " + result, null, 4, null);
            }
        }, new DLNAStopEventListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.init.5
            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onFailed(String errMsg) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAStopEventListener onFailed : " + errMsg, null, 4, null);
            }

            @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.IDLNACastActionCallback
            public void onSuccess(Void result) {
                FLog.d$default(CastPopupUIController.this.getTAG(), "DLNAStopEventListener onSuccess : " + result, null, 4, null);
            }
        });
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().bindCastService(this.context);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onDestroy() {
        FLog.d$default(this.TAG, "onDestroy", null, 4, null);
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().release();
        removeCastObserver();
        super.onDestroy();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.OnCastMediaDeviceRegistryListener
    public void onDeviceAdded(CastMediaDevice device) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        FLog.d$default(this.TAG, "  " + hashCode() + "  onDeviceAdded  : " + device.getName() + "  {}  " + device.getId() + "  {}  " + device.getDeviceType() + ' ', null, 4, null);
        if (this.devices.contains(device) || !Intrinsics.areEqual(device.getDeviceType(), this.DEVICE_TYPE)) {
            return;
        }
        this.devices.add(device);
        f1.a().removeCallbacks(this.endRunnable);
        prepareData();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.OnCastMediaDeviceRegistryListener
    public void onDeviceRemoved(CastMediaDevice device) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        FLog.d$default(this.TAG, "onDeviceRemoved:" + device.getName(), null, 4, null);
        if (!this.devices.isEmpty()) {
            this.devices.remove(device);
            prepareData();
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.listener.OnCastMediaDeviceRegistryListener
    public void onDeviceUpdated(CastMediaDevice device) {
        Intrinsics.checkParameterIsNotNull(device, "device");
        FLog.d$default(this.TAG, "onDeviceUpdated:" + device.getName(), null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onPause() {
        super.onPause();
        FLog.d$default(this.TAG, "onPause", null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onResume() {
        super.onResume();
        startTimer();
        FLog.d$default(this.TAG, "onResume", null, 4, null);
        DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().bindCastService(this.context);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStart() {
        super.onStart();
        FLog.d$default(this.TAG, "onStart", null, 4, null);
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStop() {
        super.onStop();
        try {
            DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().unbindCastService(this.context);
        } catch (Exception e) {
            e.printStackTrace();
            FLog.d$default(this.TAG, "onStop:" + e.getMessage() + ' ', null, 4, null);
        }
        FLog.d$default(this.TAG, "onStop", null, 4, null);
        this.finTimer.a();
        FLog.d$default(this.TAG, "stopTimer 2", null, 4, null);
        this.isSearching = false;
    }

    public final void quitCast() {
        castingDev = null;
        this.finTimer.a();
    }

    public final void removeCastObserver() {
        this.host.getLifecycleRegistry().removeObserver(this);
    }

    public final void setOnCastingUIActionListener(CastingUIActionListener actionListener) {
        Intrinsics.checkParameterIsNotNull(actionListener, "actionListener");
        this.actionListener = actionListener;
    }

    public final void showPopup() {
        showBottomSheet();
        f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastPopupUIController.showPopup.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CastPopupUIController.this.isSearching) {
                    return;
                }
                DLNACastHandler.DefaultImpls.searchDevice$default(DLNACastHandlerHelper.INSTANCE.getDLNACastHandler(), 0, 1, null);
                FLog.d$default(CastPopupUIController.this.getTAG(), "searchDevice", null, 4, null);
                CastPopupUIController.this.isSearching = true;
            }
        }, 1000L);
    }
}
