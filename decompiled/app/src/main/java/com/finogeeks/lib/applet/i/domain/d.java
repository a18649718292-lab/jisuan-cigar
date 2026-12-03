package com.finogeeks.lib.applet.i.domain;

import com.finogeeks.lib.applet.db.entity.DomainCrt;
import com.finogeeks.lib.applet.rest.c;
import com.huawei.hms.network.base.util.HttpUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DomainCrtChecker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private List<? extends DomainCrt> a;

    public final void a(List<? extends DomainCrt> list) {
        this.a = list;
    }

    public final DomainCrt a(String str) {
        Object obj = null;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        List<? extends DomainCrt> list = this.a;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            String domain = ((DomainCrt) obj2).getDomain();
            Intrinsics.checkExpressionValueIsNotNull(domain, "domainCrt.domain");
            if (new Regex(StringsKt.replace$default(StringsKt.replace$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.removePrefix(StringsKt.removePrefix(domain, (CharSequence) HttpUtils.HTTP_PREFIX), (CharSequence) "https://"), "/", (String) null, 2, (Object) null), ":", (String) null, 2, (Object) null), "：", (String) null, 2, (Object) null), ".", "\\.", false, 4, (Object) null), "*", ".*", false, 4, (Object) null)).matches(str)) {
                obj = obj2;
                break;
            }
        }
        return (DomainCrt) obj;
    }

    public final InputStream a(DomainCrt domainCrt) {
        Intrinsics.checkParameterIsNotNull(domainCrt, "domainCrt");
        String crt = domainCrt.getCrt();
        Intrinsics.checkExpressionValueIsNotNull(crt, "crt");
        String strReplace = new Regex("\n").replace(new Regex(" ").replace(crt, ""), "");
        if (strReplace == null || StringsKt.isBlank(strReplace)) {
            return null;
        }
        try {
            return new ByteArrayInputStream(c.a(strReplace));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
