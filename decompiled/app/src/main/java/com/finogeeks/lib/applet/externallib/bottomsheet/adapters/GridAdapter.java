package com.finogeeks.lib.applet.externallib.bottomsheet.adapters;

import android.content.Context;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.finogeeks.lib.applet.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GridAdapter extends BaseAdapter {
    private int mGridStyle;
    private final LayoutInflater mInflater;
    private boolean mIsGrid;
    private final List<MenuItem> mItems;
    private int mListStyle;
    private int mTintColor;

    public GridAdapter(Context context, List<MenuItem> list, boolean z, int i, int i2, int i3) {
        this.mItems = list;
        this.mIsGrid = z;
        this.mInflater = LayoutInflater.from(context);
        this.mListStyle = i;
        this.mGridStyle = i2;
        this.mTintColor = i3;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mItems.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return getItem(i).getItemId();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        MenuItem item = getItem(i);
        if (view == null) {
            view = this.mInflater.inflate(this.mIsGrid ? R.layout.fin_applet_bottom_sheet_grid_item : R.layout.fin_applet_bottom_sheet_list_item, viewGroup, false);
            viewHolder = new ViewHolder(view);
            int i2 = this.mIsGrid ? this.mGridStyle : this.mListStyle;
            if (Build.VERSION.SDK_INT >= 23) {
                viewHolder.title.setTextAppearance(i2);
            } else {
                viewHolder.title.setTextAppearance(view.getContext(), i2);
            }
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        Drawable icon = item.getIcon();
        if (this.mTintColor != Integer.MIN_VALUE && icon != null) {
            icon = icon.mutate();
            icon.setColorFilter(new LightingColorFilter(-16777216, this.mTintColor));
        }
        viewHolder.icon.setImageDrawable(icon);
        viewHolder.icon.setVisibility(icon != null ? 0 : 8);
        viewHolder.title.setText(item.getTitle());
        if (!this.mIsGrid) {
            if (i < this.mItems.size() - 1) {
                viewHolder.line.setVisibility(0);
            } else {
                viewHolder.line.setVisibility(8);
            }
        }
        return view;
    }

    @Override // android.widget.Adapter
    public MenuItem getItem(int i) {
        return this.mItems.get(i);
    }
}
