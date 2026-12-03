package com.google.zxing.client.result;

import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebViewClient;
import com.google.zxing.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class TelResultParser extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public TelParsedResult parse(Result result) {
        String str;
        String massagedText = getMassagedText(result);
        if (!massagedText.startsWith(FinHTMLWebViewClient.URL_PREFIX_TEL) && !massagedText.startsWith("TEL:")) {
            return null;
        }
        if (massagedText.startsWith("TEL:")) {
            str = FinHTMLWebViewClient.URL_PREFIX_TEL + massagedText.substring(4);
        } else {
            str = massagedText;
        }
        int iIndexOf = massagedText.indexOf(63, 4);
        return new TelParsedResult(iIndexOf < 0 ? massagedText.substring(4) : massagedText.substring(4, iIndexOf), str, null);
    }
}
