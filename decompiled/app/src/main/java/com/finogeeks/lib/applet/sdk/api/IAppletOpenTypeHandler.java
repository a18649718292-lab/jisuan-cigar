package com.finogeeks.lib.applet.sdk.api;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.finogeeks.lib.applet.sdk.model.Performance;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: IAppletOpenTypeHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\"\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletOpenTypeHandler;", "", "chooseAvatar", "", "callback", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "contact", "", "json", "Lorg/json/JSONObject;", "feedback", "bundle", "Landroid/os/Bundle;", "getPhoneNumber", "launchApp", "appParameter", "", "shareAppMessage", Performance.EntryName.APP_INFO, "bitmap", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletOpenTypeHandler {
    void chooseAvatar(IAppletHandler.IAppletCallback callback);

    boolean contact(JSONObject json);

    boolean feedback(Bundle bundle);

    void getPhoneNumber(IAppletHandler.IAppletCallback callback);

    boolean launchApp(String appParameter);

    void shareAppMessage(String appInfo, Bitmap bitmap, IAppletHandler.IAppletCallback callback);
}
