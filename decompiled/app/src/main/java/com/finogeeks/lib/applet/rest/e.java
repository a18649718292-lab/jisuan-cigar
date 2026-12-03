package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.t;
import com.finogeeks.lib.applet.f.c.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RedirectInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
public final class e implements u {
    @Override // com.finogeeks.lib.applet.f.c.u
    public c0 a(u.a chain) {
        t tVarB;
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        a0 a0VarA = chain.a();
        c0 response = chain.a(a0VarA);
        while (true) {
            Intrinsics.checkExpressionValueIsNotNull(response, "response");
            if (!response.r()) {
                return response;
            }
            String strA = response.a("Location");
            if (strA != null && strA.length() != 0 && (tVarB = response.x().g().b(strA)) != null) {
                String string = tVarB.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "httpUrl.toString()");
                a0VarA = a0VarA.f().b(string).a();
                response = chain.a(a0VarA);
            }
        }
    }
}
