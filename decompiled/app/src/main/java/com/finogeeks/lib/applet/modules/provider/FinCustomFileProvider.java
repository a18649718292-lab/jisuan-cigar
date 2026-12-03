package com.finogeeks.lib.applet.modules.provider;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinCustomFileProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/modules/provider/FinCustomFileProvider;", "Landroidx/core/content/FileProvider;", "<init>", "()V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinCustomFileProvider extends FileProvider {
    public static final a b = new a(null);

    /* JADX INFO: compiled from: FinCustomFileProvider.kt */
    public static final class a {
        private a() {
        }

        public final Uri a(Context context, File file) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(file, "file");
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".applet.provider", file);
            Intrinsics.checkExpressionValueIsNotNull(uriForFile, "getUriForFile(context, \"…}.applet.provider\", file)");
            return uriForFile;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
