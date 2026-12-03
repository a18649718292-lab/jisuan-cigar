package com.finogeeks.lib.applet.media.p006video.cast.listener;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDLNACastActionCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/listener/IDLNACastActionCallback;", "T", "", "onFailed", "", "errMsg", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "(Ljava/lang/Object;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IDLNACastActionCallback<T> {
    void onFailed(String errMsg);

    void onSuccess(T result);
}
