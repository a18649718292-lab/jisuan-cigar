package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p012rest.model.MenuInfo;
import com.finogeeks.lib.applet.p012rest.model.MenuInfoItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PageMoreMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0018\u001a\u00020\u00162'\u0010\u0017\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ3\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 JC\u0010$\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"0\"j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\"j\b\u0012\u0004\u0012\u00020\u0012`#`#2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b$\u0010%RA\u0010*\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"0\"j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\"j\b\u0012\u0004\u0012\u00020\u0012`#`#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenu;", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "appHost", "<init>", "(Lcom/finogeeks/lib/applet/main/host/AppHost;)V", "Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfo$finapplet_release", "()Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfo", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "createAdapter", "()Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "Landroid/view/View;", "createView", "()Landroid/view/View;", "Lkotlin/Function1;", "", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "Lkotlin/ParameterName;", "name", "menuItems", "", "onRegisteredMenuItemsLoaded", "getRegisteredMoreMenuItems", "(Lkotlin/jvm/functions/Function1;)V", "initView", "", "orientation", "innerMenuItems", "registeredMenuItems", "onMenuItemsLoaded", "(ILjava/util/List;Ljava/util/List;)V", "filterMenuItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "splitMenuItems", "(Ljava/util/List;)Ljava/util/ArrayList;", "moreMenuItemsList$delegate", "Lkotlin/Lazy;", "getMoreMenuItemsList", "()Ljava/util/ArrayList;", "moreMenuItemsList", "Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenuIndicator;", "indicator", "Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenuIndicator;", "Landroidx/viewpager/widget/ViewPager;", "vpMenus", "Landroidx/viewpager/widget/ViewPager;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PageMoreMenu extends AbsMoreMenu {
    static final /* synthetic */ KProperty[] B = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageMoreMenu.class), "moreMenuItemsList", "getMoreMenuItemsList()Ljava/util/ArrayList;"))};
    private HashMap A;
    private ViewPager x;
    private PageMoreMenuIndicator y;
    private final Lazy z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$a */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$b */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    static final class b extends Lambda implements Function1<MoreMenuItem, Unit> {
        b() {
            super(1);
        }

        public final void a(MoreMenuItem menuItem) throws JSONException {
            Intrinsics.checkParameterIsNotNull(menuItem, "menuItem");
            PageMoreMenu.this.a(menuItem);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MoreMenuItem moreMenuItem) throws JSONException {
            a(moreMenuItem);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$c */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    public static final class c implements ViewPager.OnPageChangeListener {
        c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            PageMoreMenu.a(PageMoreMenu.this).setPageIndex(i);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$d */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    public static final class d extends PagerAdapter {
        d() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int i, Object object) {
            Intrinsics.checkParameterIsNotNull(container, "container");
            Intrinsics.checkParameterIsNotNull(object, "object");
            container.removeView((View) object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return PageMoreMenu.this.getMoreMenuItemsList().size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            Intrinsics.checkParameterIsNotNull(object, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int i) {
            Intrinsics.checkParameterIsNotNull(container, "container");
            PageMoreMenuItemView pageMoreMenuItemView = new PageMoreMenuItemView(PageMoreMenu.this);
            Object obj = PageMoreMenu.this.getMoreMenuItemsList().get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "moreMenuItemsList[position]");
            ArrayList arrayList = (ArrayList) obj;
            if (getCount() != 1 || arrayList.size() > 4) {
                ((RecyclerView) pageMoreMenuItemView.a(R.id.rvMenuItems)).setPadding(0, m.a((View) PageMoreMenu.this, 22), 0, m.a((View) PageMoreMenu.this, 22));
            } else {
                ((RecyclerView) pageMoreMenuItemView.a(R.id.rvMenuItems)).setPadding(0, m.a((View) PageMoreMenu.this, 40), 0, m.a((View) PageMoreMenu.this, 40));
            }
            pageMoreMenuItemView.setData(arrayList);
            container.addView(pageMoreMenuItemView);
            return pageMoreMenuItemView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(object, "object");
            return view == object;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$e */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    static final class e extends Lambda implements Function0<ArrayList<ArrayList<MoreMenuItem>>> {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<ArrayList<MoreMenuItem>> invoke() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.j$f */
    /* JADX INFO: compiled from: PageMoreMenu.kt */
    static final class f extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ ArrayList c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ArrayList arrayList) {
            super(1);
            this.c = arrayList;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            PageMoreMenu.this.getMoreMenuItemsList().clear();
            PageMoreMenu.this.getMoreMenuItemsList().addAll(this.c);
            int size = PageMoreMenu.this.getMoreMenuItemsList().size();
            if (size >= 2) {
                PageMoreMenu.a(PageMoreMenu.this).setVisibility(0);
            } else {
                PageMoreMenu.a(PageMoreMenu.this).setVisibility(8);
            }
            PageMoreMenu.a(PageMoreMenu.this).setPageCount(size);
            PagerAdapter adapter = PageMoreMenu.c(PageMoreMenu.this).getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            PageMoreMenu.c(PageMoreMenu.this).setCurrentItem(0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageMoreMenu(AppHost appHost) {
        super(appHost);
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
        this.z = LazyKt.lazy(e.b);
        c();
    }

    public static final /* synthetic */ PageMoreMenuIndicator a(PageMoreMenu pageMoreMenu) {
        PageMoreMenuIndicator pageMoreMenuIndicator = pageMoreMenu.y;
        if (pageMoreMenuIndicator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
        }
        return pageMoreMenuIndicator;
    }

    public static final /* synthetic */ ViewPager c(PageMoreMenu pageMoreMenu) {
        ViewPager viewPager = pageMoreMenu.x;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpMenus");
        }
        return viewPager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<ArrayList<MoreMenuItem>> getMoreMenuItemsList() {
        Lazy lazy = this.z;
        KProperty kProperty = B[0];
        return (ArrayList) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public View a(int i) {
        if (this.A == null) {
            this.A = new HashMap();
        }
        View view = (View) this.A.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.A.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public MoreMenuAdapter e() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        return new MoreMenuAdapter(context, 2, new b());
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public MenuInfo getMenuInfo$finapplet_release() {
        return getT().v().getMenuInfoV2();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public void a(Function1<? super List<MoreMenuItem>, Unit> onRegisteredMenuItemsLoaded) throws JSONException {
        ArrayList arrayList;
        Intrinsics.checkParameterIsNotNull(onRegisteredMenuItemsLoaded, "onRegisteredMenuItemsLoaded");
        MenuInfo menuInfo$finapplet_release = getMenuInfo$finapplet_release();
        if (menuInfo$finapplet_release == null) {
            onRegisteredMenuItemsLoaded.invoke(CollectionsKt.emptyList());
            return;
        }
        List<MenuInfoItem> list = menuInfo$finapplet_release.getList();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                MenuInfoItem menuInfoItem = (MenuInfoItem) obj;
                if (menuInfoItem != null && Intrinsics.areEqual((Object) menuInfoItem.isBuiltin(), (Object) false)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        a(arrayList, onRegisteredMenuItemsLoaded);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected View b() {
        View viewInflate = View.inflate(getContext(), R.layout.fin_applet_more_menu_page, this);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "View.inflate(context, R.…let_more_menu_page, this)");
        return viewInflate;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public View c() {
        View viewC = super.c();
        View viewFindViewById = viewC.findViewById(R.id.vpMenus);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.findViewById(R.id.vpMenus)");
        ViewPager viewPager = (ViewPager) viewFindViewById;
        this.x = viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpMenus");
        }
        viewPager.addOnPageChangeListener(new c());
        ViewPager viewPager2 = this.x;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpMenus");
        }
        viewPager2.setAdapter(new d());
        View viewFindViewById2 = viewC.findViewById(R.id.indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "view.findViewById(R.id.indicator)");
        this.y = (PageMoreMenuIndicator) viewFindViewById2;
        return viewC;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public void a(int i, List<MoreMenuItem> innerMenuItems, List<MoreMenuItem> registeredMenuItems) {
        List<MenuInfoItem> list;
        Intrinsics.checkParameterIsNotNull(innerMenuItems, "innerMenuItems");
        Intrinsics.checkParameterIsNotNull(registeredMenuItems, "registeredMenuItems");
        MenuInfo menuInfo$finapplet_release = getMenuInfo$finapplet_release();
        if (menuInfo$finapplet_release == null || (list = menuInfo$finapplet_release.getList()) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(innerMenuItems);
        arrayList.addAll(registeredMenuItems);
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (MenuInfoItem menuInfoItem : list) {
            if (menuInfoItem != null) {
                Iterator it = arrayList.iterator();
                Intrinsics.checkExpressionValueIsNotNull(it, "allMenuItems.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkExpressionValueIsNotNull(next, "allMenuItemsIterator.next()");
                    MoreMenuItem moreMenuItem = (MoreMenuItem) next;
                    if (Intrinsics.areEqual(moreMenuItem.getId(), menuInfoItem.getId())) {
                        moreMenuItem.setTitle(u.g(menuInfoItem.getName()));
                        moreMenuItem.setImage(u.g(menuInfoItem.getImage()));
                        moreMenuItem.setDarkImage(u.g(menuInfoItem.getDarkImage()));
                        arrayList2.add(moreMenuItem);
                        it.remove();
                        break;
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            return;
        }
        ArrayList<ArrayList<MoreMenuItem>> arrayListA = a(arrayList2);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        com.finogeeks.lib.applet.modules.ext.d.a(context, new f(arrayListA));
    }

    private final ArrayList<ArrayList<MoreMenuItem>> a(List<MoreMenuItem> list) {
        ArrayList<ArrayList<MoreMenuItem>> arrayList = new ArrayList<>();
        Iterator it = CollectionsKt.chunked(list, 8).iterator();
        while (it.hasNext()) {
            arrayList.add(new ArrayList<>((List) it.next()));
        }
        return arrayList;
    }
}
