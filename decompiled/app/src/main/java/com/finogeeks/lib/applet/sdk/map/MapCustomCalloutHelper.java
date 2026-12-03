package com.finogeeks.lib.applet.sdk.map;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.page.n.coverview.CoversLayout;
import com.finogeeks.lib.applet.page.n.coverview.CoversManager;
import com.finogeeks.lib.applet.sdk.map.model.CustomCalloutCoverParams;
import com.google.gson.Gson;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MapCustomCalloutHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/MapCustomCalloutHelper;", "", "()V", "created", "", "createCustomCallout", "Landroid/view/View;", f.X, "Landroid/content/Context;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "customCalloutCoverParams", "Lcom/finogeeks/lib/applet/sdk/map/model/CustomCalloutCoverParams;", "onCoverImageLoadedAsync", "Lkotlin/Function0;", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MapCustomCalloutHelper {
    private boolean created;

    /* JADX INFO: compiled from: MapCustomCalloutHelper.kt */
    static final class a extends Lambda implements Function1<List<? extends CustomCalloutCoverParams>, Unit> {
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ CoversManager d;
        final /* synthetic */ Gson e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f, float f2, CoversManager coversManager, Gson gson) {
            super(1);
            this.b = f;
            this.c = f2;
            this.d = coversManager;
            this.e = gson;
        }

        public final void a(List<CustomCalloutCoverParams> list) {
            if (list != null) {
                for (CustomCalloutCoverParams customCalloutCoverParams : list) {
                    CoverParams data = customCalloutCoverParams.getData();
                    if (data != null) {
                        Position position = data.getPosition();
                        if (position != null) {
                            Float left = position.getLeft();
                            position.setLeft(left != null ? Float.valueOf(left.floatValue() - this.b) : null);
                            Float top = position.getTop();
                            position.setTop(top != null ? Float.valueOf(top.floatValue() - this.c) : null);
                        }
                        if (Intrinsics.areEqual(data.getType(), "ImageView")) {
                            this.d.d(this.e.toJson(data), (String) null);
                        } else {
                            this.d.f(this.e.toJson(data), (String) null);
                        }
                    }
                    a(customCalloutCoverParams.getChild());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomCalloutCoverParams> list) {
            a(list);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: MapCustomCalloutHelper.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0 function0) {
            super(0);
            this.c = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function0 function0;
            if (!MapCustomCalloutHelper.this.created || (function0 = this.c) == null) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ View createCustomCallout$default(MapCustomCalloutHelper mapCustomCalloutHelper, Context context, Host host, CustomCalloutCoverParams customCalloutCoverParams, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return mapCustomCalloutHelper.createCustomCallout(context, host, customCalloutCoverParams, function0);
    }

    public final View createCustomCallout(Context context, Host host, CustomCalloutCoverParams customCalloutCoverParams, Function0<Unit> onCoverImageLoadedAsync) {
        Float top;
        Float left;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (customCalloutCoverParams == null) {
            return null;
        }
        this.created = false;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(0);
        CoverParams data = customCalloutCoverParams.getData();
        if (data != null) {
            CoversLayout coversLayout = new CoversLayout(context, null, 0, 6, null);
            CoversLayout coversLayout2 = new CoversLayout(context, null, 0, 6, null);
            CoversManager coversManager = new CoversManager(host, null, coversLayout, coversLayout2, CollectionsKt.emptyList(), false, new b(onCoverImageLoadedAsync));
            Position position = data.getPosition();
            float fFloatValue = (position == null || (left = position.getLeft()) == null) ? 0.0f : left.floatValue();
            float fFloatValue2 = (position == null || (top = position.getTop()) == null) ? 0.0f : top.floatValue();
            if (position != null) {
                position.setOffsetLeft(Float.valueOf(0.0f));
            }
            if (position != null) {
                position.setOffsetTop(Float.valueOf(0.0f));
            }
            if (position != null) {
                position.setLeft(Float.valueOf(0.0f));
            }
            if (position != null) {
                position.setTop(Float.valueOf(0.0f));
            }
            Gson gson = new Gson();
            coversManager.f(gson.toJson(data), (String) null);
            new a(fFloatValue, fFloatValue2, coversManager, gson).a(customCalloutCoverParams.getChild());
            frameLayout.addView(coversLayout);
            frameLayout.addView(coversLayout2, -1, -1);
        }
        this.created = true;
        return frameLayout;
    }
}
