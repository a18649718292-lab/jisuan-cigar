package com.finogeeks.lib.applet.utils;

import android.webkit.MimeTypeMap;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.sdk.api.IAppletNetWorkConfigHandler;
import com.finogeeks.lib.applet.sdk.api.NetWorkAPI;
import java.net.InetAddress;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OkHttpUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b\u001a\n\u0010\t\u001a\u00020\u0007*\u00020\b\u001a\f\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"addNewWorkConfig", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient$Builder;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "api", "Lcom/finogeeks/lib/applet/sdk/api/NetWorkAPI;", "getContentDispositionFileName", "", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "getContentTypeName", "isEventStream", "", "Lcom/finogeeks/lib/applet/externallib/okhttp3/MediaType;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class m0 {

    /* JADX INFO: compiled from: OkHttpUtil.kt */
    static final class a implements com.finogeeks.lib.applet.f.c.o {
        final /* synthetic */ IAppletNetWorkConfigHandler b;

        a(IAppletNetWorkConfigHandler iAppletNetWorkConfigHandler) {
            this.b = iAppletNetWorkConfigHandler;
        }

        @Override // com.finogeeks.lib.applet.f.c.o
        public final List<InetAddress> a(String hostname) {
            IAppletNetWorkConfigHandler iAppletNetWorkConfigHandler = this.b;
            Intrinsics.checkExpressionValueIsNotNull(hostname, "hostname");
            List<InetAddress> inetAddressFromDNS = iAppletNetWorkConfigHandler.getInetAddressFromDNS(hostname);
            return (inetAddressFromDNS == null || inetAddressFromDNS.isEmpty()) ? com.finogeeks.lib.applet.f.c.o.a.a(hostname) : inetAddressFromDNS;
        }
    }

    public static final String a(com.finogeeks.lib.applet.f.c.c0 getContentDispositionFileName) {
        List<String> listSplit$default;
        Object next;
        List listSplit$default2;
        String str;
        String strRemovePrefix;
        String strRemoveSuffix;
        String strRemovePrefix2;
        Intrinsics.checkParameterIsNotNull(getContentDispositionFileName, "$this$getContentDispositionFileName");
        String strA = getContentDispositionFileName.a("Content-Disposition");
        if (strA == null || (listSplit$default = StringsKt.split$default((CharSequence) strA, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        for (String str2 : listSplit$default) {
            if (str2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            arrayList.add(StringsKt.trim((CharSequence) str2).toString());
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.startsWith$default((String) next, "filename", false, 2, (Object) null));
        String str3 = (String) next;
        if (str3 == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        if (listSplit$default2.size() <= 1) {
            listSplit$default2 = null;
        }
        if (listSplit$default2 == null || (str = (String) CollectionsKt.last(listSplit$default2)) == null || (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "\"")) == null || (strRemoveSuffix = StringsKt.removeSuffix(strRemovePrefix, (CharSequence) "\"")) == null || (strRemovePrefix2 = StringsKt.removePrefix(strRemoveSuffix, (CharSequence) "'")) == null) {
            return null;
        }
        return StringsKt.removeSuffix(strRemovePrefix2, (CharSequence) "'");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    public static final String b(com.finogeeks.lib.applet.f.c.c0 getContentTypeName) {
        com.finogeeks.lib.applet.f.c.v vVarE;
        String string;
        Intrinsics.checkParameterIsNotNull(getContentTypeName, "$this$getContentTypeName");
        com.finogeeks.lib.applet.f.c.d0 d0VarA = getContentTypeName.a();
        String strSubstringAfterLast = null;
        String strSubstringBefore$default = (d0VarA == null || (vVarE = d0VarA.e()) == null || (string = vVarE.toString()) == null) ? null : StringsKt.substringBefore$default(string, ";", (String) null, 2, (Object) null);
        if (strSubstringBefore$default == null) {
            strSubstringBefore$default = "";
        }
        String it = MimeTypeMap.getSingleton().getExtensionFromMimeType(strSubstringBefore$default);
        String str = "bin";
        if (it != null) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            if (it.length() <= 0 || !(!Intrinsics.areEqual(it, "bin"))) {
                it = null;
            }
            if (it == null) {
                it = com.finogeeks.lib.applet.modules.ext.n.b(strSubstringBefore$default);
            }
        } else {
            it = com.finogeeks.lib.applet.modules.ext.n.b(strSubstringBefore$default);
        }
        if (Intrinsics.areEqual(it, "bin")) {
            it = null;
        }
        if (it == null || it.length() == 0) {
            String strA = a(getContentTypeName);
            if (strA != null) {
                strSubstringAfterLast = StringsKt.substringAfterLast(strA, ".", "");
            }
        } else {
            strSubstringAfterLast = it;
        }
        if (strSubstringAfterLast != null && strSubstringAfterLast.length() != 0) {
            str = strSubstringAfterLast;
        }
        if (str.length() <= 0) {
            return str;
        }
        return "." + str;
    }

    public static final com.finogeeks.lib.applet.f.c.x.b a(com.finogeeks.lib.applet.f.c.x.b addNewWorkConfig, FinAppConfig finAppConfig, NetWorkAPI api) {
        Intrinsics.checkParameterIsNotNull(addNewWorkConfig, "$this$addNewWorkConfig");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(api, "api");
        IAppletNetWorkConfigHandler iAppletNetWorkConfigHandlerA = com.finogeeks.lib.applet.api.network.b.b.a(finAppConfig.getNetWorkConfigHandlerClass());
        if (iAppletNetWorkConfigHandlerA != null && iAppletNetWorkConfigHandlerA.isAPIDelegated$finapplet_release(api)) {
            SocketFactory socketFactory = iAppletNetWorkConfigHandlerA.getSocketFactory();
            if (socketFactory != null) {
                addNewWorkConfig.a(socketFactory);
            }
            ProxySelector proxySelector = iAppletNetWorkConfigHandlerA.getProxySelector();
            if (proxySelector != null) {
                addNewWorkConfig.a(proxySelector);
            }
            addNewWorkConfig.a(new a(iAppletNetWorkConfigHandlerA));
        }
        return addNewWorkConfig;
    }

    public static final boolean a(com.finogeeks.lib.applet.f.c.v vVar) {
        return vVar != null && vVar.c().equals("text") && vVar.b().equals("event-stream");
    }
}
