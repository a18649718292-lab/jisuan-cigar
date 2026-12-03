package com.finogeeks.lib.applet.p009page.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.model.TabItemInfo;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.j;
import com.finogeeks.lib.applet.widget.BadgeView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TabItemView.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends FrameLayout {
    private AppConfig b;
    private ImageView c;
    private TextView d;
    private BadgeView e;
    private View f;
    private View g;
    private TabItemInfo h;
    private boolean i;
    private boolean j;

    /* JADX INFO: compiled from: TabItemView.java */
    class a implements BitmapCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TabItemView.java */
        class C0193a implements Function1<Context, Unit> {
            final /* synthetic */ Bitmap b;

            C0193a(Bitmap bitmap) {
                this.b = bitmap;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit invoke(Context context) {
                e.this.c.setImageBitmap(this.b);
                return null;
            }
        }

        a() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap bitmap) {
            d.a(e.this.getContext(), new C0193a(bitmap));
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
        }
    }

    public e(Context context, AppConfig appConfig) {
        super(context);
        this.b = appConfig;
        a(context);
    }

    private String b(String str) {
        Matcher matcher = Pattern.compile("rgba *\\( *([0-9]+), *([0-9]+), *([0-9]+), *([0-9]+) *\\)").matcher(str);
        try {
            return matcher.matches() ? String.format("#%02x%02x%02x%02x", Integer.valueOf(Integer.parseInt(matcher.group(1))), Integer.valueOf(Integer.parseInt(matcher.group(2))), Integer.valueOf(Integer.parseInt(matcher.group(3))), Integer.valueOf(Integer.parseInt(matcher.group(4)))) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public TabItemInfo getInfo() {
        return this.h;
    }

    public String getPagePath() {
        TabItemInfo tabItemInfo = this.h;
        return tabItemInfo != null ? tabItemInfo.pagePath : "";
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.j;
    }

    void setBadge(String str) {
        if (str == null) {
            this.e.setVisibility(8);
        } else {
            this.e.setVisibility(0);
            this.e.setText(str);
        }
        this.f.setVisibility(8);
    }

    void setDot(boolean z) {
        if (z) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
        this.e.setVisibility(8);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        String strA;
        String localFileAbsolutePath;
        super.setSelected(z);
        TabItemInfo tabItemInfo = this.h;
        if (tabItemInfo == null) {
            return;
        }
        this.j = z;
        if (z) {
            strA = tabItemInfo.selectedColor;
            localFileAbsolutePath = tabItemInfo.selectedIconPath;
        } else {
            strA = tabItemInfo.color;
            localFileAbsolutePath = tabItemInfo.iconPath;
        }
        if (strA.startsWith("rgba")) {
            strA = b(strA);
        } else if (strA.startsWith("rgb")) {
            strA = a(strA);
        }
        int rgba = ColorUtil.parseRGBA(strA, ColorUtil.parseColor(z ? AppConfig.COLOR_BLUE : "#5C6169"));
        this.d.setTextColor(rgba);
        this.d.setText(this.h.text);
        if (this.i) {
            if (z) {
                this.g.setBackgroundColor(rgba);
                this.g.setVisibility(0);
            } else {
                this.g.setVisibility(8);
            }
        }
        if (this.c.getVisibility() != 0 || localFileAbsolutePath == null) {
            return;
        }
        if (!URLUtil.isNetworkUrl(localFileAbsolutePath) && !j.a(localFileAbsolutePath)) {
            localFileAbsolutePath = this.b.getLocalFileAbsolutePath(getContext(), localFileAbsolutePath);
        }
        ImageLoader.INSTANCE.get(getContext()).load(localFileAbsolutePath, new a());
    }

    private void a(Context context) {
        FrameLayout.inflate(context, R.layout.fin_applet_tab_item, this);
        this.c = (ImageView) findViewById(R.id.icon);
        this.d = (TextView) findViewById(R.id.name);
        this.e = (BadgeView) findViewById(R.id.badge);
        this.f = findViewById(R.id.redDot);
        this.g = findViewById(R.id.indicator);
    }

    public void a(boolean z, TabItemInfo tabItemInfo) {
        int i;
        int i2;
        this.i = z;
        this.h = tabItemInfo;
        this.c.setVisibility((z || TextUtils.isEmpty(tabItemInfo.iconPath)) ? 8 : 0);
        this.d.setVisibility((z || !TextUtils.isEmpty(this.h.text)) ? 0 : 8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f.getLayoutParams();
        if (this.c.getVisibility() == 8) {
            layoutParams.addRule(17, R.id.name);
            layoutParams2.addRule(17, R.id.name);
        } else {
            layoutParams.addRule(17, R.id.icon);
            layoutParams2.addRule(17, R.id.icon);
        }
        this.e.setLayoutParams(layoutParams);
        this.f.setLayoutParams(layoutParams2);
        if (z) {
            i = R.dimen.top_tab_bar_padding_top_bottom;
            i2 = R.dimen.top_tab_bar_text_size;
        } else if (this.c.getVisibility() == 8 && this.d.getVisibility() == 0) {
            i = R.dimen.bottom_tab_bar_padding_top_bottom_large;
            i2 = R.dimen.bottom_tab_bar_text_size_large;
        } else if (this.c.getVisibility() == 0 && this.d.getVisibility() == 8) {
            i = R.dimen.bottom_tab_bar_padding_top_bottom_medium;
            i2 = R.dimen.bottom_tab_bar_text_size_small;
        } else {
            i = R.dimen.bottom_tab_bar_padding_top_bottom_small;
            i2 = R.dimen.bottom_tab_bar_text_size_small;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        if (z) {
            layoutParams.topMargin = dimensionPixelSize;
            layoutParams2.topMargin = dimensionPixelSize;
            TextView textView = this.d;
            textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize, this.d.getPaddingRight(), dimensionPixelSize);
        } else {
            setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        }
        this.d.setTextSize(0, getResources().getDimension(i2));
        if (TextUtils.isEmpty(this.h.selectedIconPath)) {
            TabItemInfo tabItemInfo2 = this.h;
            tabItemInfo2.selectedIconPath = tabItemInfo2.iconPath;
        }
        setSelected(isSelected());
    }

    public boolean a() {
        return this.i;
    }

    private String a(String str) {
        Matcher matcher = Pattern.compile("rgb *\\( *([0-9]+), *([0-9]+), *([0-9]+) *\\)").matcher(str);
        try {
            return matcher.matches() ? String.format("#%02x%02x%02x", Integer.valueOf(Integer.parseInt(matcher.group(1))), Integer.valueOf(Integer.parseInt(matcher.group(2))), Integer.valueOf(Integer.parseInt(matcher.group(3)))) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
