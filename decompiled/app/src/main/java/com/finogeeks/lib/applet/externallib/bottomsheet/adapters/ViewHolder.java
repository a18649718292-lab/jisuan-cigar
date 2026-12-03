package com.finogeeks.lib.applet.externallib.bottomsheet.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;

/* JADX INFO: loaded from: classes.dex */
public class ViewHolder {
    public ImageView icon;
    public View line;
    public View space;
    public TextView title;

    public ViewHolder(View view) {
        this.title = (TextView) view.findViewById(R.id.title);
        this.icon = (ImageView) view.findViewById(R.id.icon);
        this.line = view.findViewById(R.id.line_item_list);
        this.space = view.findViewById(R.id.space);
        view.setTag(this);
    }
}
