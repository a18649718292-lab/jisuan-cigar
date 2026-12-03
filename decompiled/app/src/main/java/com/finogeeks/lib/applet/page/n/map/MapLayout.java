package com.finogeeks.lib.applet.page.n.map;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.l.event.FinEventSigner;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.sdk.map.CustomMapEventHandler;
import com.finogeeks.lib.applet.sdk.map.CustomMapEventHelper;
import com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.huawei.hms.network.embedded.q2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MapLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\b\u0006*\u0001,\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00010B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J1\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010/¨\u00061"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/map/MapLayout;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/page/PageCore;)V", "", "onDetachedFromWindowByDestroy", "()V", "Lorg/json/JSONObject;", "jsonObject", "Landroid/widget/FrameLayout$LayoutParams;", "createInsertMapLayout", "(Lorg/json/JSONObject;)Landroid/widget/FrameLayout$LayoutParams;", "createUpdateMapLayout", "", "event", "params", "callbackId", "Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;", "customMapEventHandler", "handleEventByCustom", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;)V", "", "mapIds", "invokeCustomRemoveMapEvent", "(Ljava/util/List;)V", "invokeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mapId", "layoutParams", "updateMapLayoutParams", "(Ljava/lang/String;Landroid/widget/FrameLayout$LayoutParams;)V", "customMapEventHandler$delegate", "Lkotlin/Lazy;", "getCustomMapEventHandler", "()Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;", "Landroidx/fragment/app/FragmentActivity;", "", "addedMapIds", "Ljava/util/List;", "com/finogeeks/lib/applet/page/components/map/MapLayout$finEventHandler$1", "finEventHandler", "Lcom/finogeeks/lib/applet/page/components/map/MapLayout$finEventHandler$1;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MapLayout extends FrameContainer implements ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MapLayout.class), "customMapEventHandler", "getCustomMapEventHandler()Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;"))};
    private final Lazy b;
    private List<String> c;
    private final d d;
    private final FragmentActivity e;
    private final PageCore f;
    private HashMap g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$a */
    /* JADX INFO: compiled from: MapLayout.kt */
    public static final class a implements ViewGroup.OnHierarchyChangeListener {
        a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            MapLayout.this.setVisibility(0);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (MapLayout.this.getChildCount() < 1) {
                MapLayout.this.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$b */
    /* JADX INFO: compiled from: MapLayout.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$c */
    /* JADX INFO: compiled from: MapLayout.kt */
    static final class c extends Lambda implements Function0<CustomMapEventHandler> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CustomMapEventHandler invoke() {
            return CustomMapEventHelper.INSTANCE.getEventHandler$finapplet_release();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$d */
    /* JADX INFO: compiled from: MapLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0002J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016JB\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072&\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f0\rH\u0002J$\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J.\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\u000fH\u0002J0\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0002¨\u0006\u0014"}, d2 = {"com/finogeeks/lib/applet/page/components/map/MapLayout$finEventHandler$1", "Lcom/finogeeks/lib/applet/sdk/event/handler/FinEventHandler;", "checkPageCoreHasRemoved", "", "customInvoke", "", "event", "", "any", "insertMap", "", "callbackId", "data", "Lkotlin/Triple;", "Landroidx/fragment/app/Fragment;", "Lkotlin/Pair;", "Landroid/widget/FrameLayout$LayoutParams;", "invoke", "removeMap", "updateMap", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements FinEventHandler {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$d$a */
        /* JADX INFO: compiled from: MapLayout.kt */
        static final class a extends Lambda implements Function2<ViewGroup, View, Boolean> {
            public static final a b = new a();

            a() {
                super(2);
            }

            public final boolean a(ViewGroup viewGroup, View view) {
                Intrinsics.checkParameterIsNotNull(viewGroup, "viewGroup");
                Intrinsics.checkParameterIsNotNull(view, "view");
                if (Intrinsics.areEqual(viewGroup, view)) {
                    return true;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof ViewGroup) && a((ViewGroup) childAt, view)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(ViewGroup viewGroup, View view) {
                return Boolean.valueOf(a(viewGroup, view));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.f.a$d$b */
        /* JADX INFO: compiled from: MapLayout.kt */
        static final class b implements Runnable {
            final /* synthetic */ View c;

            b(View view) {
                this.c = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MapLayout.this.removeView(this.c);
            }
        }

        d() {
        }

        private final boolean a() {
            a aVar = a.b;
            Window window = MapLayout.this.e.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            View decorView = window.getDecorView();
            if (decorView != null) {
                return !aVar.a((ViewGroup) decorView, MapLayout.this.f);
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }

        private final void b(String str, String str2, Pair<String, ? extends FrameLayout.LayoutParams> pair) {
            String first = pair.getFirst();
            FrameLayout.LayoutParams second = pair.getSecond();
            if (second != null) {
                MapLayout.this.a(first, second);
            }
            MapLayout.this.f.b(str2, CallbackHandlerKt.apiOkString(str));
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object customInvoke(String event, Object any) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            int iHashCode = event.hashCode();
            if (iHashCode != -1292924909) {
                if (iHashCode == -666847544 && event.equals("customGetSurface")) {
                    if (!(any instanceof String)) {
                        any = null;
                    }
                    String str = (String) any;
                    if (str != null) {
                        return MapLayout.this.f.getE().a(str);
                    }
                    return null;
                }
            } else if (event.equals("customSetHide")) {
                if (!(any instanceof Pair)) {
                    any = null;
                }
                Pair pair = (Pair) any;
                Object first = pair != null ? pair.getFirst() : null;
                if (!(first instanceof String)) {
                    first = null;
                }
                String str2 = (String) first;
                if (str2 != null) {
                    Object second = pair.getSecond();
                    if (!(second instanceof Boolean)) {
                        second = null;
                    }
                    Boolean bool = (Boolean) second;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        View viewFindViewWithTag = MapLayout.this.findViewWithTag(str2);
                        if (viewFindViewWithTag != null) {
                            if (zBooleanValue) {
                                viewFindViewWithTag.setVisibility(8);
                            } else {
                                viewFindViewWithTag.setVisibility(0);
                            }
                        }
                    }
                }
            }
            return null;
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public /* bridge */ /* synthetic */ Object invoke(String str, String str2, Object obj) {
            m225invoke(str, str2, obj);
            return Unit.INSTANCE;
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object publish(String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return FinEventHandler.a.b(this, event, str, obj);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public void m225invoke(String event, String callbackId, Object any) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            if (any instanceof String) {
                MapLayout.this.f.b(callbackId, CallbackHandlerKt.apiFailString(event, (String) any));
                return;
            }
            if (a()) {
                if (Intrinsics.areEqual(event, "insertNativeMap")) {
                    if (any == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Triple<kotlin.String, androidx.fragment.app.Fragment, android.widget.FrameLayout.LayoutParams>");
                    }
                    MapLayout.this.a((List<String>) CollectionsKt.listOf((String) ((Triple) any).getFirst()));
                    return;
                }
                return;
            }
            int iHashCode = event.hashCode();
            if (iHashCode == 197266172) {
                if (event.equals("updateNativeMap")) {
                    if (any == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Pair<kotlin.String, android.widget.FrameLayout.LayoutParams?>");
                    }
                    b(event, callbackId, (Pair) any);
                    return;
                }
                return;
            }
            if (iHashCode == 950365405) {
                if (event.equals("updateNativeMapMarkers")) {
                    MapLayout.this.f.b(callbackId, CallbackHandlerKt.apiOkString(event));
                }
            } else {
                if (iHashCode == 1103351201) {
                    if (event.equals("removeNativeMap")) {
                        if (any == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Pair<kotlin.String, androidx.fragment.app.Fragment>");
                        }
                        a(event, callbackId, (Pair<String, ? extends Fragment>) any);
                        return;
                    }
                    return;
                }
                if (iHashCode == 1354084108 && event.equals("insertNativeMap")) {
                    if (any == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Triple<kotlin.String, androidx.fragment.app.Fragment, kotlin.Pair<android.widget.FrameLayout.LayoutParams, kotlin.Boolean?>>");
                    }
                    a(event, callbackId, (Triple<String, ? extends Fragment, ? extends Pair<? extends FrameLayout.LayoutParams, Boolean>>) any);
                }
            }
        }

        private final void a(String str, String str2, Triple<String, ? extends Fragment, ? extends Pair<? extends FrameLayout.LayoutParams, Boolean>> triple) {
            String first = triple.getFirst();
            Fragment second = triple.getSecond();
            FrameLayout.LayoutParams first2 = triple.getThird().getFirst();
            Boolean second2 = triple.getThird().getSecond();
            if (MapLayout.this.c == null) {
                MapLayout.this.c = new ArrayList();
            }
            List list = MapLayout.this.c;
            if (list == null) {
                Intrinsics.throwNpe();
            }
            list.add(first);
            FrameLayout frameLayout = new FrameLayout(MapLayout.this.getContext());
            if (Intrinsics.areEqual((Object) second2, (Object) true)) {
                frameLayout.setVisibility(8);
            }
            int iGenerateViewId = View.generateViewId();
            while (iGenerateViewId <= 100) {
                iGenerateViewId = View.generateViewId();
            }
            frameLayout.setId(iGenerateViewId);
            frameLayout.setTag(first);
            MapLayout.this.addView(frameLayout, first2);
            MapLayout.this.e.getSupportFragmentManager().beginTransaction().replace(frameLayout.getId(), second, first).commitNowAllowingStateLoss();
            MapLayout.this.f.b(str2, CallbackHandlerKt.apiOkString(str));
        }

        private final void a(String str, String str2, Pair<String, ? extends Fragment> pair) {
            String first = pair.getFirst();
            Fragment second = pair.getSecond();
            List list = MapLayout.this.c;
            if (list != null) {
                list.remove(first);
            }
            int childCount = MapLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View container = MapLayout.this.getChildAt(i);
                Intrinsics.checkExpressionValueIsNotNull(container, "container");
                if (Intrinsics.areEqual(container.getTag(), first)) {
                    container.setVisibility(8);
                    container.post(new b(container));
                    break;
                }
            }
            MapLayout.this.e.getSupportFragmentManager().beginTransaction().remove(second).commitNowAllowingStateLoss();
            MapLayout.this.f.b(str2, CallbackHandlerKt.apiOkString(str));
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapLayout(FragmentActivity activity, PageCore pageCore) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.e = activity;
        this.f = pageCore;
        ViewAttachLifecycleListener.a.a(this, pageCore);
        setOnHierarchyChangeListener(new a());
        this.b = LazyKt.lazy(c.b);
        this.d = new d();
    }

    private final CustomMapEventHandler getCustomMapEventHandler() {
        Lazy lazy = this.b;
        KProperty kProperty = h[0];
        return (CustomMapEventHandler) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) this.g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        List<String> list = this.c;
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        List<String> list2 = this.c;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        for (String str : list2) {
            FragmentManager supportFragmentManager = this.e.getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitNowAllowingStateLoss();
            }
        }
        List<String> list3 = this.c;
        if (list3 == null) {
            Intrinsics.throwNpe();
        }
        a(list3);
        List<String> list4 = this.c;
        if (list4 == null) {
            Intrinsics.throwNpe();
        }
        list4.clear();
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    private final FrameLayout.LayoutParams b(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("width", 0.0d);
            float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("height", 0.0d);
            float fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("left", 0.0d);
            float fOptDouble4 = (float) jSONObjectOptJSONObject.optDouble("top", 0.0d);
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            int iA = m.a(context, fOptDouble);
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, m.a(context2, fOptDouble2));
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            layoutParams.leftMargin = m.a(context3, fOptDouble3);
            Context context4 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context4, "context");
            layoutParams.topMargin = m.a(context4, fOptDouble4);
            return layoutParams;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void a(String event, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (str == null || str.length() == 0) {
            this.f.b(str2, CallbackHandlerKt.apiFailString(event, "params is null or empty!"));
            return;
        }
        CustomMapEventHandler customMapEventHandler = getCustomMapEventHandler();
        if (customMapEventHandler == null) {
            com.finogeeks.lib.applet.sdk.p013event.helper.a.a.a(this.f.getE0(), event, str, str2, this.d, FinEventSigner.c.a(event, str, str2));
        } else {
            a(event, str, str2, customMapEventHandler);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    private final void a(String str, String str2, String str3, CustomMapEventHandler customMapEventHandler) {
        CustomMapEventHandler.HandleResult handleResultHandleUpdateMap;
        String errMsg;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("mapId");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"mapId\")");
            if (strOptString.length() == 0) {
                this.f.b(str3, CallbackHandlerKt.apiFailString(str, "mapId is null or empty!"));
                return;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 197266172) {
                if (iHashCode != 950365405) {
                    if (iHashCode != 1103351201) {
                        if (iHashCode == 1354084108 && str.equals("insertNativeMap")) {
                            handleResultHandleUpdateMap = customMapEventHandler.handleInsertMap(str2);
                        } else {
                            handleResultHandleUpdateMap = null;
                        }
                    } else if (str.equals("removeNativeMap")) {
                        handleResultHandleUpdateMap = customMapEventHandler.handleRemoveMap(CollectionsKt.listOf(strOptString));
                    } else {
                        handleResultHandleUpdateMap = null;
                    }
                } else if (str.equals("updateNativeMapMarkers")) {
                    handleResultHandleUpdateMap = customMapEventHandler.handleUpdateMapMarkers(str2);
                } else {
                    handleResultHandleUpdateMap = null;
                }
            } else if (str.equals("updateNativeMap")) {
                handleResultHandleUpdateMap = customMapEventHandler.handleUpdateMap(str2);
            } else {
                handleResultHandleUpdateMap = null;
            }
            if (handleResultHandleUpdateMap != null && (errMsg = handleResultHandleUpdateMap.getErrMsg()) != null) {
                this.f.b(str3, CallbackHandlerKt.apiFailString(str, errMsg));
                return;
            }
            int iHashCode2 = str.hashCode();
            if (iHashCode2 == 197266172) {
                if (str.equals("updateNativeMap")) {
                    this.d.m225invoke(str, str3, (Object) new Pair(strOptString, b(jSONObject)));
                    return;
                }
                return;
            }
            if (iHashCode2 == 950365405) {
                if (str.equals("updateNativeMapMarkers")) {
                    this.d.m225invoke(str, str3, (Object) null);
                    return;
                }
                return;
            }
            if (iHashCode2 != 1103351201) {
                if (iHashCode2 == 1354084108 && str.equals("insertNativeMap")) {
                    if (handleResultHandleUpdateMap != null) {
                        this.d.m225invoke(str, str3, (Object) new Triple(strOptString, ((CustomMapEventHandler.InsertResult) handleResultHandleUpdateMap).getMapFragment(), a(jSONObject)));
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.map.CustomMapEventHandler.InsertResult");
                }
                return;
            }
            if (str.equals("removeNativeMap")) {
                Fragment fragmentFindFragmentByTag = this.e.getSupportFragmentManager().findFragmentByTag(strOptString);
                if (fragmentFindFragmentByTag == null) {
                    this.f.b(str3, CallbackHandlerKt.apiFailString(str, "map fragment not found, mapId:" + strOptString));
                    return;
                }
                this.d.m225invoke(str, str3, (Object) new Pair(strOptString, fragmentFindFragmentByTag));
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.f.b(str3, CallbackHandlerKt.apiFailString(str, e.toString()));
        }
    }

    private final FrameLayout.LayoutParams a(JSONObject jSONObject) {
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        float fOptDouble4;
        float f = 0.0f;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject != null) {
                fOptDouble = (float) jSONObjectOptJSONObject.optDouble("width", 0.0d);
                try {
                    fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("height", 0.0d);
                    try {
                        fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("left", 0.0d);
                        try {
                            fOptDouble4 = (float) jSONObjectOptJSONObject.optDouble("top", 0.0d);
                            f = fOptDouble;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            f = fOptDouble;
                            fOptDouble4 = 0.0f;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fOptDouble3 = 0.0f;
                        e.printStackTrace();
                        f = fOptDouble;
                        fOptDouble4 = 0.0f;
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        int iA = m.a(context, f);
                        Context context2 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, m.a(context2, fOptDouble2));
                        Context context3 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                        layoutParams.leftMargin = m.a(context3, fOptDouble3);
                        Context context4 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                        layoutParams.topMargin = m.a(context4, fOptDouble4);
                        return layoutParams;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fOptDouble2 = 0.0f;
                    fOptDouble3 = 0.0f;
                    e.printStackTrace();
                    f = fOptDouble;
                    fOptDouble4 = 0.0f;
                    Context context5 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context5, "context");
                    int iA2 = m.a(context5, f);
                    Context context6 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context6, "context");
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iA2, m.a(context6, fOptDouble2));
                    Context context7 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context7, "context");
                    layoutParams2.leftMargin = m.a(context7, fOptDouble3);
                    Context context8 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context8, "context");
                    layoutParams2.topMargin = m.a(context8, fOptDouble4);
                    return layoutParams2;
                }
            } else {
                fOptDouble4 = 0.0f;
                fOptDouble2 = 0.0f;
                fOptDouble3 = 0.0f;
            }
        } catch (Exception e4) {
            e = e4;
            fOptDouble = 0.0f;
        }
        Context context9 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context9, "context");
        int iA3 = m.a(context9, f);
        Context context10 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context10, "context");
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iA3, m.a(context10, fOptDouble2));
        Context context11 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context11, "context");
        layoutParams3.leftMargin = m.a(context11, fOptDouble3);
        Context context12 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context12, "context");
        layoutParams3.topMargin = m.a(context12, fOptDouble4);
        return layoutParams3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, FrameLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View container = getChildAt(i);
            Intrinsics.checkExpressionValueIsNotNull(container, "container");
            if (Intrinsics.areEqual(container.getTag(), str)) {
                ViewGroup.LayoutParams layoutParams2 = container.getLayoutParams();
                if (layoutParams2 != null) {
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                    boolean z2 = true;
                    if (layoutParams3.width != layoutParams.width) {
                        layoutParams3.width = layoutParams.width;
                        z = true;
                    }
                    if (layoutParams3.height != layoutParams.height) {
                        layoutParams3.height = layoutParams.height;
                        z = true;
                    }
                    if (layoutParams3.leftMargin != layoutParams.leftMargin) {
                        layoutParams3.leftMargin = layoutParams.leftMargin;
                        z = true;
                    }
                    if (layoutParams3.topMargin != layoutParams.topMargin) {
                        layoutParams3.topMargin = layoutParams.topMargin;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        container.requestLayout();
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        if (getCustomMapEventHandler() == null) {
            com.finogeeks.lib.applet.sdk.p013event.helper.a.a.a(this.f.getE0(), "customRemoveMap", list, null, FinEventSigner.c.a("customRemoveMap", list));
            return;
        }
        CustomMapEventHandler customMapEventHandler = getCustomMapEventHandler();
        if (customMapEventHandler == null) {
            Intrinsics.throwNpe();
        }
        customMapEventHandler.handleRemoveMap(list);
    }
}
