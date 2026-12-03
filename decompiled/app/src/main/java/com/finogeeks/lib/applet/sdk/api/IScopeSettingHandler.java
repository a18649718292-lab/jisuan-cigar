package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: IScopeSettingHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IScopeSettingHandler;", "", "customizeSettingPageOnAppletInfo", "", "finApplet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "openCustomizeSettingPage", "", f.X, "Landroid/content/Context;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IScopeSettingHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IScopeSettingHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IScopeSettingHandler$Companion;", "", "()V", "getInstance", "Lcom/finogeeks/lib/applet/sdk/api/IScopeSettingHandler;", "className", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final IScopeSettingHandler getInstance(String className) {
            if (className == null) {
                className = "";
            }
            try {
                Object objNewInstance = Class.forName(className).newInstance();
                if (objNewInstance != null) {
                    return (IScopeSettingHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.sdk.api.IScopeSettingHandler");
            } catch (Exception unused) {
                return null;
            }
        }
    }

    boolean customizeSettingPageOnAppletInfo(FinApplet finApplet);

    void openCustomizeSettingPage(Context context, FinApplet finApplet);
}
