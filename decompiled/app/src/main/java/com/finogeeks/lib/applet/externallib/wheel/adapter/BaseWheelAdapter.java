package com.finogeeks.lib.applet.externallib.wheel.adapter;

import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.b.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Adapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H ¢\u0006\u0002\b\u001eJ\u0015\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0016H ¢\u0006\u0002\b!J\r\u0010\"\u001a\u00020\u0016H\u0000¢\u0006\u0002\b#J\u001e\u0010$\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0004J\u0014\u0010%\u001a\u00020&2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u0016\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/wheel/adapter/BaseWheelAdapter;", "T", "", "data", "", "(Ljava/util/List;)V", "dataList", "", "isCyclic", "", "isCyclic$finapplet_release", "()Z", "setCyclic$finapplet_release", "(Z)V", "isRangeData", "rangeDataList", "getRangeDataList", "()Ljava/util/List;", "rangeDataList$delegate", "Lkotlin/Lazy;", "getData", "getItemCount", "", "getItemData", "position", "getItemData$finapplet_release", "(I)Ljava/lang/Object;", "getItemText", "", "item", "getItemText$finapplet_release", "getItemTextByIndex", "index", "getItemTextByIndex$finapplet_release", "getRealItemCount", "getRealItemCount$finapplet_release", "inRange", "setData", "", "setDataRange", PlayerWindowManager.PIP_MODE_MIN, PlayerWindowManager.PIP_MODE_MAX, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class BaseWheelAdapter<T> {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BaseWheelAdapter.class), "rangeDataList", "getRangeDataList()Ljava/util/List;"))};
    private final List<T> a;
    private boolean b;
    private boolean c;
    private final Lazy d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.b.b$a */
    /* JADX INFO: compiled from: Adapters.kt */
    static final class a extends Lambda implements Function0<List<T>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<T> invoke() {
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseWheelAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public BaseWheelAdapter(List<? extends T> list) {
        this.a = new ArrayList();
        this.d = LazyKt.lazy(a.b);
        if (list != null) {
            a(list);
        }
    }

    private final List<T> e() {
        Lazy lazy = this.d;
        KProperty kProperty = e[0];
        return (List) lazy.getValue();
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final int b() {
        return ((this.c || !this.b) ? this.a : e()).size();
    }

    public final int c() {
        return this.a.size();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T a(int i) {
        if (this.c || !this.b) {
            if (a(i, this.a)) {
                return this.a.get(i);
            }
        } else if (a(i, e())) {
            return (T) e().get(i);
        }
        return null;
    }

    public final void a(List<? extends T> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.a.clear();
        this.a.addAll(data);
    }

    public final void a(int i, int i2) {
        if (i >= 0 && i2 >= 0 && i <= i2 && a(i, this.a) && a(i2, this.a)) {
            this.b = true;
            e().clear();
            if (i > i2) {
                return;
            }
            while (true) {
                e().add(this.a.get(i));
                if (i == i2) {
                    return;
                } else {
                    i++;
                }
            }
        } else {
            this.b = false;
            e().clear();
        }
    }

    public /* synthetic */ BaseWheelAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public final List<T> a() {
        return (this.c || !this.b) ? this.a : e();
    }

    protected final boolean a(int i, List<? extends T> dataList) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        if (!dataList.isEmpty()) {
            int size = dataList.size();
            if (i >= 0 && size > i) {
                return true;
            }
        }
        return false;
    }
}
