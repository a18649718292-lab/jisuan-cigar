package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.model.FileInfo;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: IMediaPickerAppletHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u00ad\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2>\u0010\u000e\u001a:\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162'\u0010\u0017\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00030\u0018H&J\b\u0010\u001b\u001a\u00020\u000bH&J\u001e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH&¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IMediaPickerAppletHandler;", "", "chooseMedia", "", f.X, "Landroid/content/Context;", "appId", "", "maxCount", "", "isShowOriginalCheckBox", "", "mediaType", "", "onResult", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isOriginal", "Lcom/finogeeks/lib/applet/model/FileInfo;", "fileList", "onCancel", "Lkotlin/Function0;", "onPermissionDenied", "Lkotlin/Function1;", "", "permissionList", "hasImageEngineDelegate", "hasPermission", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IMediaPickerAppletHandler {
    void chooseMedia(Context context, String appId, int maxCount, boolean isShowOriginalCheckBox, List<String> mediaType, Function2<? super Boolean, ? super List<FileInfo>, Unit> onResult, Function0<Unit> onCancel, Function1<? super String[], Unit> onPermissionDenied);

    boolean hasImageEngineDelegate();

    boolean hasPermission(Context context, List<String> mediaType);
}
