package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MoreMenuAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\u0010\u000eJ\b\u0010\u0016\u001a\u00020\u0006H\u0016J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\u0014\u0010\u001e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u001fJ\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItemViewHolder;", f.X, "Landroid/content/Context;", "moreMenuStyle", "", "onMenuItemClicked", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "Lkotlin/ParameterName;", "name", "menuItem", "", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", "layoutRes", "menus", "", "getMenus", "()Ljava/util/List;", "menus$delegate", "Lkotlin/Lazy;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "setLayoutRes", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MoreMenuAdapter extends RecyclerView.Adapter<MoreMenuItemViewHolder> {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MoreMenuAdapter.class), "menus", "getMenus()Ljava/util/List;"))};
    private final Lazy a;
    private int b;
    private final Context c;
    private final int d;
    private final Function1<MoreMenuItem, Unit> e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.d$a */
    /* JADX INFO: compiled from: MoreMenuAdapter.kt */
    static final class a extends Lambda implements Function0<List<MoreMenuItem>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<MoreMenuItem> invoke() {
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MoreMenuAdapter(Context context, int i, Function1<? super MoreMenuItem, Unit> onMenuItemClicked) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(onMenuItemClicked, "onMenuItemClicked");
        this.c = context;
        this.d = i;
        this.e = onMenuItemClicked;
        this.a = LazyKt.lazy(a.b);
        this.b = R.layout.fin_applet_item_more_menu;
    }

    private final List<MoreMenuItem> a() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (List) lazy.getValue();
    }

    public final void a(int i) {
        this.b = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return a().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MoreMenuItemViewHolder holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        holder.a(a().get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MoreMenuItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View view = LayoutInflater.from(this.c).inflate(this.b, (ViewGroup) null);
        if (this.d == 2) {
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            TextView textView = (TextView) view.findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "view.tvTitle");
            textView.setMinLines(2);
        }
        if (this.b == R.layout.fin_applet_item_more_menu_normal) {
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            return new i(view, this.e);
        }
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        return new MoreMenuItemViewHolder(view, this.e);
    }

    public final void a(List<MoreMenuItem> menus) {
        Intrinsics.checkParameterIsNotNull(menus, "menus");
        List<MoreMenuItem> listA = a();
        listA.clear();
        listA.addAll(menus);
        notifyDataSetChanged();
    }
}
