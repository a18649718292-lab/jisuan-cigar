package com.finogeeks.lib.applet.page.n.input.embed;

import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.input.TextEditorEditText;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextAreaEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b extends TextEditorEmbeddedClient {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
    }

    @Override // com.finogeeks.lib.applet.page.n.input.embed.TextEditorEmbeddedClient
    public TextEditorEditText a(String params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        return k().b(params);
    }
}
