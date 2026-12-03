package com.finogeeks.lib.applet.d.filestore;

import android.content.Context;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacySettingStore.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e<PrivacySetting> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context, false, 2, null);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public String b() {
        return "/privacysetting";
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(PrivacySetting entity) {
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        return entity.getAppId();
    }

    @Override // com.finogeeks.lib.applet.d.filestore.FileStore
    public PrivacySetting a(String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        return (PrivacySetting) getA().fromJson(content, PrivacySetting.class);
    }
}
