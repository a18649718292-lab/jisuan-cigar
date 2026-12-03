package com.finogeeks.lib.applet.utils;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.IFinWatermarkFactory;
import com.finogeeks.lib.applet.main.host.Host;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.n1, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WatermarkUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/utils/WatermarkUtils;", "", "()V", "initWatermark", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", q2.b, "Landroid/app/Activity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class WatermarkUtils {
    public static final WatermarkUtils a = new WatermarkUtils();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.n1$a */
    /* JADX INFO: compiled from: WatermarkUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class a implements Runnable {
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ View c;
        final /* synthetic */ ViewGroup.LayoutParams d;
        final /* synthetic */ boolean e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.n1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WatermarkUtils.kt */
        public static final class ViewGroupOnHierarchyChangeListenerC0210a implements ViewGroup.OnHierarchyChangeListener {
            ViewGroupOnHierarchyChangeListenerC0210a() {
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                a aVar = a.this;
                if (aVar.b.indexOfChild(aVar.c) != -1) {
                    a.this.c.bringToFront();
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }

        a(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, boolean z) {
            this.b = viewGroup;
            this.c = view;
            this.d = layoutParams;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.getChildCount() < 1) {
                return;
            }
            if (this.c.getLayoutParams() == null) {
                this.b.addView(this.c, this.d);
            } else {
                this.b.addView(this.c);
            }
            if (this.e) {
                return;
            }
            this.b.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0210a());
        }
    }

    private WatermarkUtils() {
    }

    public final void a(Host host, Activity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, AppConfig appConfig) {
        ViewGroup viewGroupP;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        if (appConfig.getEnableWatermark()) {
            try {
                String watermarkFactoryClass = finAppConfig.getWatermarkFactoryClass();
                if (watermarkFactoryClass != null) {
                    Object objNewInstance = Class.forName(watermarkFactoryClass).newInstance();
                    if (objNewInstance == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.IFinWatermarkFactory");
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    View viewCreateWatermarkView = ((IFinWatermarkFactory) objNewInstance).createWatermarkView(activity, layoutParams, finAppInfo, appConfig.getWatermarkExtra());
                    boolean zIsComponent = host != null ? host.isComponent() : false;
                    if (zIsComponent) {
                        if (host == null) {
                            Intrinsics.throwNpe();
                        }
                        viewGroupP = host.p();
                    } else {
                        View viewFindViewById = activity.findViewById(R.id.content);
                        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "activity.findViewById(android.R.id.content)");
                        viewGroupP = (ViewGroup) viewFindViewById;
                    }
                    viewGroupP.post(new a(viewGroupP, viewCreateWatermarkView, layoutParams, zIsComponent));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
