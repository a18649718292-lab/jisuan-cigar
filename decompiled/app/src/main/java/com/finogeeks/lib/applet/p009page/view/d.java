package com.finogeeks.lib.applet.p009page.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.model.TabItemInfo;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.j;
import java.util.List;

/* JADX INFO: compiled from: TabBar.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends LinearLayout {
    private final AppConfig b;
    private LinearLayout c;
    private b d;
    private e e;

    /* JADX INFO: compiled from: TabBar.java */
    class a implements View.OnClickListener {
        final /* synthetic */ int b;
        final /* synthetic */ TabItemInfo c;

        a(int i, TabItemInfo tabItemInfo) {
            this.b = i;
            this.c = tabItemInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.d != null) {
                d.this.d.a(this.b, this.c);
            }
        }
    }

    /* JADX INFO: compiled from: TabBar.java */
    public interface b {
        void a(int i, TabItemInfo tabItemInfo);
    }

    public d(Context context, AppConfig appConfig) {
        super(context);
        this.b = appConfig;
        a(context);
    }

    private void b(String str) {
        String localFileAbsolutePath;
        if (URLUtil.isNetworkUrl(str) || j.a(str) || (localFileAbsolutePath = this.b.getLocalFileAbsolutePath(getContext(), str)) == null || localFileAbsolutePath.isEmpty()) {
            return;
        }
        ImageLoader.INSTANCE.get(getContext()).removeMemoryCache(localFileAbsolutePath);
    }

    public e getCurrentTabItemView() {
        return this.e;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int childCount = this.c.getChildCount();
            int i5 = i3 / childCount;
            int i6 = (i3 % childCount) / 2;
            this.c.setPadding(i6, 0, i6, 0);
            for (int i7 = 0; i7 < childCount; i7++) {
                e eVar = (e) this.c.getChildAt(i7);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) eVar.getLayoutParams();
                layoutParams.width = i5;
                eVar.setLayoutParams(layoutParams);
            }
        }
    }

    public void setTabBarListener(b bVar) {
        this.d = bVar;
    }

    private void a(Context context) {
        a(context, this.b.isTopTabBar(), this.b.getTabBarBorderStyle(), this.b.getTabBarBackgroundColor(), this.b.getTabItemList());
        if (this.b.isCustomTabBar()) {
            setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    private void a(Context context, boolean z, String str, String str2, List<TabItemInfo> list) {
        setOrientation(1);
        if (str2 == null) {
            str2 = AppConfig.COLOR_F8F8F8;
        } else if (AppConfig.BLACK.equals(str2)) {
            str2 = AppConfig.COLOR_000000;
        } else if (AppConfig.WHITE.equals(str2)) {
            str2 = AppConfig.COLOR_FFFFFF;
        } else if (!str2.startsWith("#")) {
            str2 = AppConfig.COLOR_F8F8F8;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        setBackgroundColor(ColorUtil.parseRGBA(str2));
        if (!z) {
            View view = new View(context);
            view.setBackgroundColor(Color.parseColor(str));
            view.setId(R.id.border);
            addView(view, new LinearLayout.LayoutParams(-1, 1));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        int size = list.size();
        addView(this.c, new LinearLayout.LayoutParams(-1, -2));
        for (int i = 0; i < size; i++) {
            TabItemInfo tabItemInfo = list.get(i);
            e eVar = new e(context, this.b);
            eVar.a(z, tabItemInfo);
            eVar.setOnClickListener(new a(i, tabItemInfo));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.c.addView(eVar, layoutParams);
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        TabItemInfo info;
        View viewFindViewById;
        if (str3 != null && !str3.isEmpty()) {
            setBackgroundColor(ColorUtil.parseRGBA(str3));
        }
        if (str4 != null && !str4.isEmpty() && (viewFindViewById = findViewById(R.id.border)) != null) {
            viewFindViewById.setBackgroundColor(ColorUtil.parseColor(AppConfig.getTabBarBorderStyle(str4)));
        }
        if (this.c == null) {
            return;
        }
        for (int i = 0; i < this.c.getChildCount(); i++) {
            e eVar = (e) this.c.getChildAt(i);
            if (eVar != null && (info = eVar.getInfo()) != null) {
                if (str != null && !str.isEmpty()) {
                    info.color = str;
                }
                if (str2 != null && !str2.isEmpty()) {
                    info.selectedColor = str2;
                }
                eVar.a(eVar.a(), info);
            }
        }
    }

    public void a(int i, String str, String str2, String str3) {
        e eVar;
        TabItemInfo info;
        LinearLayout linearLayout = this.c;
        if (linearLayout == null || (eVar = (e) linearLayout.getChildAt(i)) == null || (info = eVar.getInfo()) == null) {
            return;
        }
        if (str != null) {
            info.text = str;
        }
        if (str2 != null && !str2.isEmpty()) {
            info.iconPath = str2;
            b(str2);
        }
        if (str3 != null && !str3.isEmpty()) {
            info.selectedIconPath = str3;
            b(str3);
        }
        eVar.a(eVar.a(), info);
    }

    public void a(int i, boolean z) {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            return;
        }
        ((e) linearLayout.getChildAt(i)).setDot(z);
    }

    public void a(int i, String str) {
        e eVar;
        LinearLayout linearLayout = this.c;
        if (linearLayout == null || (eVar = (e) linearLayout.getChildAt(i)) == null) {
            return;
        }
        eVar.setBadge(str);
    }

    public void a(String str) {
        int childCount = this.c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            e eVar = (e) this.c.getChildAt(i);
            if (TextUtils.equals(str, eVar.getPagePath())) {
                eVar.setSelected(true);
                this.e = eVar;
            } else {
                eVar.setSelected(false);
            }
        }
    }

    public void a() {
        int childCount = this.c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            e eVar = (e) this.c.getChildAt(i);
            eVar.setSelected(eVar.isSelected());
        }
    }
}
