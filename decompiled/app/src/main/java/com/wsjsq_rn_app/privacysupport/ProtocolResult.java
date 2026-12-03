package com.wsjsq_rn_app.privacysupport;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ProtocolResult {
    private String content;
    private String name;
    private boolean opened;
    private List<ProtocolInfo> protocolList;
    private String url;

    public boolean isOpened() {
        return this.opened;
    }

    public void setOpened(boolean z) {
        this.opened = z;
    }

    public String getContent() {
        return this.content;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public List<ProtocolInfo> getProtocolList() {
        return this.protocolList;
    }

    public void setProtocolList(List<ProtocolInfo> list) {
        this.protocolList = list;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public static ProtocolResult obtain(String str) {
        str.hashCode();
        switch (str) {
            case "policy":
                return obtainPolicy();
            case "user":
                return obtainUser();
            case "first":
                return obtainFirst();
            case "third":
                return obtainThirdSDK();
            default:
                return null;
        }
    }

    private static ProtocolResult obtainFirst() {
        ProtocolResult protocolResult = new ProtocolResult();
        protocolResult.setOpened(true);
        protocolResult.setName("协议弹窗");
        protocolResult.setContent("<!DOCTYPE html>\n<html>\n<h2 style=\"text-align: center;\">用户协议与隐私政策</h2>\n<p>请你务必审慎阅读、充分理解\"用户协议\"与\"隐私政策\"各条款，包括但不限于:为了更好的向你提供服务，我们需要收集你的设备标识、操作日志等信息用于分析、优化应用性能。</p>\n<p>\n你可阅读《用户协议》与《隐私政策》了解详细信息。如果你同意，请点击下面按钮开始接受我们的服务，拒绝则自动退出应用。</p>\n</html>");
        ArrayList arrayList = new ArrayList();
        arrayList.add(ProtocolInfo.obtainUser());
        arrayList.add(ProtocolInfo.obtainPolicy());
        arrayList.add(ProtocolInfo.obtainThirdSDK());
        protocolResult.setProtocolList(arrayList);
        return protocolResult;
    }

    private static ProtocolResult obtainUser() {
        ProtocolResult protocolResult = new ProtocolResult();
        protocolResult.setOpened(true);
        protocolResult.setName("用户协议");
        protocolResult.setUrl("https://www.wsjsq.net/privacy.html?user=2");
        protocolResult.setContent("<!DOCTYPE html>\n<html>\n<h2 style=\"text-align: center;\">用户协议</h2>\n<p>\n    请您充分阅读并理解《用户协议》巴拉巴拉。</p>\n<p>巴拉巴拉巴拉巴拉:</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉巴拉巴拉：</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉</p>\n</html>");
        return protocolResult;
    }

    private static ProtocolResult obtainPolicy() {
        ProtocolResult protocolResult = new ProtocolResult();
        protocolResult.setOpened(true);
        protocolResult.setName("隐私政策");
        protocolResult.setUrl("https://www.wsjsq.net/privacy.html");
        protocolResult.setContent("<!DOCTYPE html>\n<html>\n<h2 style=\"text-align: center;\">隐私政策</h2>\n<p>\n    请您充分阅读并理解《隐私政策》巴拉巴拉。</p>\n<p>巴拉巴拉巴拉巴拉:</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉巴拉巴拉：</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉</p>\n</html>");
        return protocolResult;
    }

    private static ProtocolResult obtainThirdSDK() {
        ProtocolResult protocolResult = new ProtocolResult();
        protocolResult.setOpened(true);
        protocolResult.setName("第三方信息共享清单");
        protocolResult.setContent("<!DOCTYPE html>\n<html>\n<h2 style=\"text-align: center;\">第三方信息共享清单</h2>\n<p>\n    请您充分阅读并理解《第三方SDK信息》巴拉巴拉。</p>\n<p>巴拉巴拉巴拉巴拉:</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉:</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉巴拉</p>\n<h4>巴拉巴拉巴拉巴拉：</h4>\n<p>巴拉巴拉巴拉巴拉巴拉巴拉</p>\n</html>");
        return protocolResult;
    }
}
