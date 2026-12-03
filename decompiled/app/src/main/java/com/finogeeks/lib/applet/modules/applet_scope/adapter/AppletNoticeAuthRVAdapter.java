package com.finogeeks.lib.applet.modules.applet_scope.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletNoticeAuthTypeCheckCallback;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelAuthInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletNoticeAuthRVAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\u0018\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeAuthRVAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "appId", "", "list", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateChannelAuthInfo;", "callback", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletNoticeAuthTypeCheckCallback;", "(Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletNoticeAuthTypeCheckCallback;)V", "getCallback", "()Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletNoticeAuthTypeCheckCallback;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "formatTime", "timestamp", "", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletNoticeAuthRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final String DEFAULT_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final int VIEW_TYPE_OFF = 0;
    private static final int VIEW_TYPE_ON = 1;
    private final String appId;
    private final AppletNoticeAuthTypeCheckCallback callback;
    private List<TemplateChannelAuthInfo> list;

    public AppletNoticeAuthRVAdapter(String appId, List<TemplateChannelAuthInfo> list, AppletNoticeAuthTypeCheckCallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(list, "list");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.appId = appId;
        this.list = list;
        this.callback = callback;
    }

    public final String formatTime(long timestamp) {
        try {
            String str = new SimpleDateFormat(DEFAULT_FORMAT, Locale.getDefault()).format(new Date(timestamp));
            Intrinsics.checkExpressionValueIsNotNull(str, "sdf.format(Date(timestamp))");
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final AppletNoticeAuthTypeCheckCallback getCallback() {
        return this.callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.list.get(position).isChecked() ? 1 : 0;
    }

    public final List<TemplateChannelAuthInfo> getList() {
        return this.list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        final TemplateChannelAuthInfo templateChannelAuthInfo = this.list.get(position);
        AppletNoticeTypeViewHolder appletNoticeTypeViewHolder = (AppletNoticeTypeViewHolder) holder;
        appletNoticeTypeViewHolder.getTitleTv().setText(templateChannelAuthInfo.getChannelName());
        appletNoticeTypeViewHolder.getValueSwitch().setChecked(templateChannelAuthInfo.isChecked());
        appletNoticeTypeViewHolder.getTimeTV().setText(formatTime(templateChannelAuthInfo.getUpdateTime()));
        appletNoticeTypeViewHolder.getValueSwitch().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeAuthRVAdapter$onBindViewHolder$$inlined$apply$lambda$1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                templateChannelAuthInfo.setChecked(z);
                this.this$0.getCallback().onCheckChanged(templateChannelAuthInfo);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.fin_applet_item_detail_switch, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        return new AppletNoticeTypeViewHolder(itemView);
    }

    public final void setList(List<TemplateChannelAuthInfo> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.list = list;
    }
}
