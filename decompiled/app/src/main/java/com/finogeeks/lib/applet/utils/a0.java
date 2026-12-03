package com.finogeeks.lib.applet.utils;

import android.content.res.Configuration;
import android.os.Build;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.page.i$$ExternalSyntheticApiModelOutline0;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocaleUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {
    public static final a0 a = new a0();

    private a0() {
    }

    public final void a(Configuration configuration, Locale locale) {
        Intrinsics.checkParameterIsNotNull(configuration, "configuration");
        Intrinsics.checkParameterIsNotNull(locale, "locale");
        if (Build.VERSION.SDK_INT < 24) {
            configuration.setLocale(locale);
            return;
        }
        configuration.setLocale(locale);
        i$$ExternalSyntheticApiModelOutline0.m218m();
        configuration.setLocales(i$$ExternalSyntheticApiModelOutline0.m(new Locale[]{locale}));
    }

    public final Locale b() {
        Locale locale;
        FinAppConfig finAppConfig = FinAppEnv.INSTANCE.isAppletProcess() ? FinAppEnv.INSTANCE.getFinAppConfig() : FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig != null && (locale = finAppConfig.getLocale()) != null) {
            return locale;
        }
        Locale locale2 = Locale.SIMPLIFIED_CHINESE;
        Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.SIMPLIFIED_CHINESE");
        return locale2;
    }

    public final String a() {
        Locale localeB = b();
        String language = localeB.getLanguage();
        Locale locale = Locale.CHINESE;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.CHINESE");
        if (language.equals(locale.getLanguage())) {
            String country = localeB.getCountry();
            Intrinsics.checkExpressionValueIsNotNull(country, "locale.country");
            if (country.length() != 0) {
                String country2 = localeB.getCountry();
                Locale locale2 = Locale.SIMPLIFIED_CHINESE;
                Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.SIMPLIFIED_CHINESE");
                if (!Intrinsics.areEqual(country2, locale2.getCountry())) {
                    return "zh-hant";
                }
            }
            return "zh-hans";
        }
        String language2 = localeB.getLanguage();
        Intrinsics.checkExpressionValueIsNotNull(language2, "locale.language");
        return language2;
    }
}
