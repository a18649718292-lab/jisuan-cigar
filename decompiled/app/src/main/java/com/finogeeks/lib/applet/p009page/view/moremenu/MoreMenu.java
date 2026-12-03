package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.p012rest.model.MenuInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MoreMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0006H\u0014J\b\u0010#\u001a\u00020\u0011H\u0014J\b\u0010$\u001a\u00020\u000fH\u0014J\u000f\u0010%\u001a\u0004\u0018\u00010&H\u0010¢\u0006\u0002\b'J\u0006\u0010(\u001a\u00020\u000fJ,\u0010)\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenu;", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "appHost", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "(Lcom/finogeeks/lib/applet/main/host/AppHost;)V", "dip20", "", "getDip20", "()I", "dip20$delegate", "Lkotlin/Lazy;", "dip40", "getDip40", "dip40$delegate", "dividerRegisterMenuItems", "Landroid/view/View;", "innerMenuItemsAdapter", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "getInnerMenuItemsAdapter", "()Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "innerMenuItemsAdapter$delegate", "registerMenuItemsAdapter", "getRegisterMenuItemsAdapter", "registerMenuItemsAdapter$delegate", "rvInnerMenuItems", "Landroidx/recyclerview/widget/RecyclerView;", "rvRegisterMenuItems", "changeMenuItemsLayout", "", "orientation", "innerMenuItemsLayoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "innerMenuItemsLayoutMargin", "registerMenuItemsLayoutParams", "registerMenuItemsLayoutMargin", "createAdapter", "createView", "getMenuInfo", "Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfo$finapplet_release", "initView", "onMenuItemsLoaded", "innerMenuItems", "", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "registeredMenuItems", "onOrientationChanged", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class MoreMenu extends AbsMoreMenu {
    static final /* synthetic */ KProperty[] F = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MoreMenu.class), "innerMenuItemsAdapter", "getInnerMenuItemsAdapter()Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MoreMenu.class), "registerMenuItemsAdapter", "getRegisterMenuItemsAdapter()Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MoreMenu.class), "dip20", "getDip20()I")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MoreMenu.class), "dip40", "getDip40()I"))};
    private RecyclerView A;
    private RecyclerView B;
    private final Lazy C;
    private final Lazy D;
    private HashMap E;
    private final Lazy x;
    private final Lazy y;
    private View z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$a */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class a extends Lambda implements Function1<MoreMenuItem, Unit> {
        a() {
            super(1);
        }

        public final void a(MoreMenuItem menuItem) throws JSONException {
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            MoreMenu.this.a(menuItem);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MoreMenuItem moreMenuItem) throws JSONException {
            a(moreMenuItem);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$b */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class b extends Lambda implements Function0<Integer> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            Context context = MoreMenu.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return m.a(context, 20);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$c */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class c extends Lambda implements Function0<Integer> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            Context context = MoreMenu.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return m.a(context, 40);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$d */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class d extends Lambda implements Function0<MoreMenuAdapter> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MoreMenuAdapter invoke() {
            return MoreMenu.this.e();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$e */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class e extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ List c;
        final /* synthetic */ List d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List list, List list2, int i) {
            super(1);
            this.c = list;
            this.d = list2;
            this.e = i;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            MoreMenu.this.getInnerMenuItemsAdapter().a(this.c);
            MoreMenu.this.getRegisterMenuItemsAdapter().a(this.d);
            ViewGroup.LayoutParams layoutParams = MoreMenu.f(MoreMenu.this).getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = MoreMenu.g(MoreMenu.this).getLayoutParams();
            if (layoutParams2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (this.d.isEmpty()) {
                MoreMenu.c(MoreMenu.this).setVisibility(8);
                if (this.c.isEmpty()) {
                    MoreMenu.f(MoreMenu.this).setVisibility(8);
                    MoreMenu.g(MoreMenu.this).setVisibility(4);
                    MoreMenu moreMenu = MoreMenu.this;
                    moreMenu.a(this.e, marginLayoutParams, moreMenu.getDip20(), marginLayoutParams2, MoreMenu.this.getDip40());
                    return;
                }
                MoreMenu.f(MoreMenu.this).setVisibility(0);
                MoreMenu.g(MoreMenu.this).setVisibility(8);
                MoreMenu moreMenu2 = MoreMenu.this;
                moreMenu2.a(this.e, marginLayoutParams, moreMenu2.getDip40(), marginLayoutParams2, MoreMenu.this.getDip20());
                return;
            }
            MoreMenu.g(MoreMenu.this).setVisibility(0);
            if (this.c.isEmpty()) {
                MoreMenu.f(MoreMenu.this).setVisibility(8);
                MoreMenu.c(MoreMenu.this).setVisibility(8);
                MoreMenu moreMenu3 = MoreMenu.this;
                moreMenu3.a(this.e, marginLayoutParams, moreMenu3.getDip20(), marginLayoutParams2, MoreMenu.this.getDip40());
                return;
            }
            MoreMenu.f(MoreMenu.this).setVisibility(0);
            MoreMenu.c(MoreMenu.this).setVisibility(0);
            MoreMenu moreMenu4 = MoreMenu.this;
            moreMenu4.a(this.e, marginLayoutParams, moreMenu4.getDip20(), marginLayoutParams2, MoreMenu.this.getDip20());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.c$f */
    /* JADX INFO: compiled from: MoreMenu.kt */
    static final class f extends Lambda implements Function0<MoreMenuAdapter> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MoreMenuAdapter invoke() {
            return MoreMenu.this.e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreMenu(AppHost appHost) {
        super(appHost);
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
        this.x = LazyKt.lazy(new d());
        this.y = LazyKt.lazy(new f());
        this.C = LazyKt.lazy(new b());
        this.D = LazyKt.lazy(new c());
        c();
    }

    public static final /* synthetic */ View c(MoreMenu moreMenu) {
        View view = moreMenu.z;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerRegisterMenuItems");
        }
        return view;
    }

    public static final /* synthetic */ RecyclerView f(MoreMenu moreMenu) {
        RecyclerView recyclerView = moreMenu.B;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInnerMenuItems");
        }
        return recyclerView;
    }

    public static final /* synthetic */ RecyclerView g(MoreMenu moreMenu) {
        RecyclerView recyclerView = moreMenu.A;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRegisterMenuItems");
        }
        return recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDip20() {
        Lazy lazy = this.C;
        KProperty kProperty = F[2];
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDip40() {
        Lazy lazy = this.D;
        KProperty kProperty = F[3];
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MoreMenuAdapter getInnerMenuItemsAdapter() {
        Lazy lazy = this.x;
        KProperty kProperty = F[0];
        return (MoreMenuAdapter) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MoreMenuAdapter getRegisterMenuItemsAdapter() {
        Lazy lazy = this.y;
        KProperty kProperty = F[1];
        return (MoreMenuAdapter) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public View a(int i) {
        if (this.E == null) {
            this.E = new HashMap();
        }
        View view = (View) this.E.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.E.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public MenuInfo getMenuInfo$finapplet_release() {
        return getT().v().getMenuInfo();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public void a(int i, List<MoreMenuItem> innerMenuItems, List<MoreMenuItem> registeredMenuItems) {
        Intrinsics.checkParameterIsNotNull(innerMenuItems, "innerMenuItems");
        Intrinsics.checkParameterIsNotNull(registeredMenuItems, "registeredMenuItems");
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        com.finogeeks.lib.applet.modules.ext.d.a(context, new e(innerMenuItems, registeredMenuItems, i));
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected View b() {
        View viewInflate = View.inflate(getContext(), R.layout.fin_applet_more_menu, this);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "View.inflate(context, R.…n_applet_more_menu, this)");
        return viewInflate;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public final View c() {
        View viewC = super.c();
        RecyclerView recyclerView = (RecyclerView) viewC.findViewById(R.id.rvInnerMenuItems);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "view.rvInnerMenuItems");
        this.B = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInnerMenuItems");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(getInnerMenuItemsAdapter());
        View viewFindViewById = viewC.findViewById(R.id.dividerRegisterMenuItems);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.dividerRegisterMenuItems");
        this.z = viewFindViewById;
        RecyclerView recyclerView2 = (RecyclerView) viewC.findViewById(R.id.rvRegisterMenuItems);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "view.rvRegisterMenuItems");
        this.A = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRegisterMenuItems");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        recyclerView2.setAdapter(getRegisterMenuItemsAdapter());
        RecyclerView.ItemDecoration itemDecoration = getItemDecoration();
        if (itemDecoration != null) {
            RecyclerView recyclerView3 = this.B;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInnerMenuItems");
            }
            recyclerView3.addItemDecoration(itemDecoration);
            RecyclerView recyclerView4 = this.A;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvRegisterMenuItems");
            }
            recyclerView4.addItemDecoration(itemDecoration);
        }
        return viewC;
    }

    protected MoreMenuAdapter e() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        return new MoreMenuAdapter(context, 0, new a());
    }

    protected void a(int i, ViewGroup.MarginLayoutParams innerMenuItemsLayoutParams, int i2, ViewGroup.MarginLayoutParams registerMenuItemsLayoutParams, int i3) {
        Intrinsics.checkParameterIsNotNull(innerMenuItemsLayoutParams, "innerMenuItemsLayoutParams");
        Intrinsics.checkParameterIsNotNull(registerMenuItemsLayoutParams, "registerMenuItemsLayoutParams");
        innerMenuItemsLayoutParams.topMargin = i2;
        innerMenuItemsLayoutParams.bottomMargin = i2;
        registerMenuItemsLayoutParams.topMargin = i3;
        registerMenuItemsLayoutParams.bottomMargin = i3;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public void b(int i) {
        RecyclerView recyclerView = this.B;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInnerMenuItems");
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        super.b(i);
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInnerMenuItems");
        }
        recyclerView2.setLayoutParams(layoutParams);
    }
}
