package com.finogeeks.lib.applet.f.b;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;

/* JADX INFO: compiled from: ItemViewBinder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T, VH extends RecyclerView.ViewHolder> {
    e adapter;

    protected final e getAdapter() {
        e eVar = this.adapter;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("ItemViewBinder " + this + " not attached to MultiTypeAdapter. You should not call the method before registering the binder.");
    }

    protected long getItemId(T t) {
        return -1L;
    }

    protected final int getPosition(RecyclerView.ViewHolder viewHolder) {
        return viewHolder.getAdapterPosition();
    }

    protected abstract void onBindViewHolder(VH vh, T t);

    protected void onBindViewHolder(VH vh, T t, List<Object> list) {
        onBindViewHolder(vh, t);
    }

    protected abstract VH onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup);

    protected boolean onFailedToRecycleView(VH vh) {
        return false;
    }

    protected void onViewAttachedToWindow(VH vh) {
    }

    protected void onViewDetachedFromWindow(VH vh) {
    }

    protected void onViewRecycled(VH vh) {
    }
}
