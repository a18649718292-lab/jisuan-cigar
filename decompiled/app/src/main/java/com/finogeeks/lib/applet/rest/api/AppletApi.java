package com.finogeeks.lib.applet.rest.api;

import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.f.c.w;
import com.finogeeks.lib.applet.f.e.b;
import com.finogeeks.lib.applet.f.e.q.e;
import com.finogeeks.lib.applet.f.e.q.h;
import com.finogeeks.lib.applet.f.e.q.j;
import com.finogeeks.lib.applet.f.e.q.m;
import com.finogeeks.lib.applet.f.e.q.o;
import com.finogeeks.lib.applet.f.e.q.q;
import com.finogeeks.lib.applet.f.e.q.r;
import com.finogeeks.lib.applet.modules.p008favorite.req.AppletFavoriteStateChangeReq;
import com.finogeeks.lib.applet.modules.p008favorite.resp.AppletFavoriteStateChangeResp;
import com.finogeeks.lib.applet.modules.p008favorite.resp.AppletFavoriteStateResp;
import com.finogeeks.lib.applet.modules.p008favorite.resp.FavoriteAppletListResp;
import com.finogeeks.lib.applet.netdisk.NetDiskOldUploadResponse;
import com.finogeeks.lib.applet.netdisk.NetDiskUploadResponse;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoReq;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoVersionReq;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateAuthReq;
import com.finogeeks.lib.applet.p012rest.model.AppletTemplateListResp;
import com.finogeeks.lib.applet.p012rest.model.AppletTraceReportReq;
import com.finogeeks.lib.applet.p012rest.model.DomainCrtReq;
import com.finogeeks.lib.applet.p012rest.model.EncryptInfo;
import com.finogeeks.lib.applet.p012rest.model.FeedbackReq;
import com.finogeeks.lib.applet.p012rest.model.FinStoreApp;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionBatchReq;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionBatchResp;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionReq;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfigCipherText;
import com.finogeeks.lib.applet.p012rest.model.PrivacyDoc;
import com.finogeeks.lib.applet.p012rest.model.PrivacyInfoRest;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.finogeeks.lib.applet.p012rest.model.PrivateReportReq;
import com.finogeeks.lib.applet.p012rest.model.ReportConfig;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKeyReq;
import com.finogeeks.lib.applet.p012rest.model.UserCryptoKeyResp;
import com.finogeeks.lib.applet.rest.f;
import com.finogeeks.lib.applet.sdk.model.FetchBindAppletResponse;
import com.finogeeks.lib.applet.sdk.model.ParsedAppletInfo;
import com.finogeeks.lib.applet.sdk.model.SearchAppletResponse;
import com.finogeeks.lib.applet.utils.b0;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.k.i.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletApi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0007H'J*\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\rH'J(\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0010H'J(\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0010H'JS\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0002\u0010\u0017J\\\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u001b\u001a\u00020\u00152\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J@\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010!\u001a\u00020\"H'JL\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010$\u001a\u00020%H'J:\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190'0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\b\b\u0001\u0010(\u001a\u00020)H'JF\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190'0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010!\u001a\u00020\"H'JR\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190'0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010$\u001a\u00020%H'JF\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JF\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JF\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J2\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\b\b\u0001\u00102\u001a\u000203H'J8\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010'0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u00072\b\b\u0001\u00102\u001a\u000203H'Jn\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u00107\u001a\u00020\u00072\b\b\u0001\u00108\u001a\u00020\u00152\b\b\u0001\u00109\u001a\u00020:2\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J(\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010<\u001a\u00020=H'Jd\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010@\u001a\u00020\u00072\b\b\u0001\u0010A\u001a\u00020\u00072\b\b\u0003\u0010B\u001a\u00020\u00072\b\b\u0001\u0010C\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'Jj\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0'0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010@\u001a\u00020\u00072\b\b\u0001\u0010A\u001a\u00020\u00072\b\b\u0003\u0010B\u001a\u00020\u00072\b\b\u0001\u0010C\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J(\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010G\u001a\u00020HH'JR\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010K\u001a\u00020\u00152\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J>\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JF\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010O\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JZ\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010R\u001a\u00020\u00072\b\b\u0001\u0010S\u001a\u00020\u00072\b\b\u0001\u0010T\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JP\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010R\u001a\u00020\u00072\b\b\u0001\u0010S\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JZ\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J(\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0010H'J(\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0010H'Jd\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JH\u0010Z\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\\\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'J4\u0010]\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010N0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010^\u001a\u00020_2\b\b\u0003\u0010`\u001a\u00020\u0007H'J6\u0010a\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0015\u0018\u00010b0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010c\u001a\u00020dH'JF\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010g\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'JF\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010i\u001a\u00020j2\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010k\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u0007H'Jd\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010n\u001a\u00020\u00152\b\b\u0001\u0010o\u001a\u00020\u00152\b\b\u0001\u0010p\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001e\u001a\u00020\u00072\b\b\u0003\u0010\u001f\u001a\u00020\u00072\b\b\u0001\u0010q\u001a\u00020rH'JF\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010k\u001a\u00020\u00072\b\b\u0003\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001f\u001a\u00020\u00072\b\b\u0001\u0010u\u001a\u00020rH'¨\u0006v"}, d2 = {"Lcom/finogeeks/lib/applet/rest/api/AppletApi;", "", "appletFavoriteState", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "Lcom/finogeeks/lib/applet/modules/favorite/resp/AppletFavoriteStateResp;", "finAppStoreConfigJson", "", "appId", "currentUserId", "encryptedUserId", "appletTraceReport", "req", "Lcom/finogeeks/lib/applet/rest/model/AppletTraceReportReq;", "cancelFavoriteApplet", "Lcom/finogeeks/lib/applet/modules/favorite/resp/AppletFavoriteStateChangeResp;", "Lcom/finogeeks/lib/applet/modules/favorite/req/AppletFavoriteStateChangeReq;", "favoriteApplet", "favoriteAppletList", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "pageNo", "", "pageSize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", "getAppletInfo", "Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "deviceId", "version", "timestamp", "", "uuid", "sign", "hashcode", "grayAppletVersionReq", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionReq;", "mopQrCodeSign", "appletInfoReq", "Lcom/finogeeks/lib/applet/rest/model/AppletInfoReq;", "getAppletInfoV2", "Lcom/finogeeks/lib/applet/rest/model/EncryptInfo;", "appletInfoVersionReq", "Lcom/finogeeks/lib/applet/rest/model/AppletInfoVersionReq;", "getAppletPrivacy", "Lcom/finogeeks/lib/applet/rest/model/PrivacySetting;", "getAppletPrivacyDoc", "Lcom/finogeeks/lib/applet/rest/model/PrivacyDoc;", "getAppletPrivacyInfo", "Lcom/finogeeks/lib/applet/rest/model/PrivacyInfoRest;", "getAppletsInfo", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchResp;", "grayAppletVersionBatchReq", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionBatchReq;", "getAppletsInfoV2", "getBindApplets", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletResponse;", "appClass", "appStatus", "isForbiddden", "", "getDomainCrts", "domainCrtReq", "Lcom/finogeeks/lib/applet/rest/model/DomainCrtReq;", "getLatestFrameworkInfo", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "basicPackVersion", "organId", "sdkPlat", "sdkVer", "getLatestFrameworkInfoV2", "getLatestUserKey", "Lcom/finogeeks/lib/applet/rest/model/UserCryptoKeyResp;", "userCryptoKeyReq", "Lcom/finogeeks/lib/applet/rest/model/UserCryptoKeyReq;", "getLicenseConfig", "Lcom/finogeeks/lib/applet/rest/model/LicenseConfigCipherText;", "isSign", "getLicenseQPS", "getReportConfig", "Lcom/finogeeks/lib/applet/rest/model/ReportConfig;", "deviceUuid", "getTemplatesInfo", "Lcom/finogeeks/lib/applet/rest/model/AppletTemplateListResp;", "miniAppId", "userId", "templateIds", "getUserTemplatesList", "newAppletFavoriteState", "newCancelFavoriteApplet", "newFavoriteApplet", "newFavoriteAppletList", "parseAppletInfoFromWXQrCode", "Lcom/finogeeks/lib/applet/sdk/model/ParsedAppletInfo;", "qrcode", "report", "privateReportReq", "Lcom/finogeeks/lib/applet/rest/model/PrivateReportReq;", "contentEncoding", "reportTemplateAuthInfo", "", "templateAuthRequest", "Lcom/finogeeks/lib/applet/rest/model/AppletTemplateAuthReq;", "searchApplets", "Lcom/finogeeks/lib/applet/sdk/model/SearchAppletResponse;", "searchText", "submitFeedback", "feedbackReq", "Lcom/finogeeks/lib/applet/rest/model/FeedbackReq;", "nonce", "uploadFile", "Lcom/finogeeks/lib/applet/netdisk/NetDiskUploadResponse;", "fileCount", "index", "originId", "fileBody", "Lcom/finogeeks/lib/applet/externallib/okhttp3/MultipartBody$Part;", "uploadFileOld", "Lcom/finogeeks/lib/applet/netdisk/NetDiskOldUploadResponse;", "filePart", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface AppletApi {
    @m("runtime/app/file/upload")
    @j
    b<ApiResponse<NetDiskUploadResponse>> a(@h("fin-applet-store-config-json") String str, @r("fileCount") int i, @r("index") int i2, @r("originId") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4, @o w.b bVar);

    @m("runtime/api/proof")
    b<ApiResponse<String>> a(@h("fin-applet-store-config-json") String str, @r("timestamp") long j, @r("uuid") String str2, @r("sign") String str3);

    @m("runtime/favorite/add")
    b<ApiResponse<AppletFavoriteStateChangeResp>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletFavoriteStateChangeReq appletFavoriteStateChangeReq);

    @m("runtime/messages/subscribe")
    b<ApiResponse<Map<String, Integer>>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletTemplateAuthReq appletTemplateAuthReq);

    @m("runtime/web/replay/report")
    b<ApiResponse<Object>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletTraceReportReq appletTraceReportReq);

    @m("runtime/domain/crt")
    b<ApiResponse<String>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a DomainCrtReq domainCrtReq);

    @m("mop-feedback-svr/data")
    b<ApiResponse<Object>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a FeedbackReq feedbackReq, @r("timestamp") long j, @r("nonce") String str2, @r("sign") String str3);

    @m("runtime/data-report/apm/private")
    b<ApiResponse<ReportConfig>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a PrivateReportReq privateReportReq, @h("Content-Encoding") String str2);

    @m("runtime/crypto/get-latest-user-key")
    b<ApiResponse<UserCryptoKeyResp>> a(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a UserCryptoKeyReq userCryptoKeyReq);

    @e("runtime/control/config-info")
    b<ApiResponse<LicenseConfigCipherText>> a(@h("fin-applet-store-config-json") String str, @r("deviceId") String str2, @r("isSign") int i, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @e("runtime/sdk/mini-apps/list")
    b<ApiResponse<FetchBindAppletResponse>> a(@h("fin-applet-store-config-json") String str, @r("appClass") String str2, @r("appStatus") int i, @r("isForbiddden") boolean z, @r("pageNo") int i2, @r("pageSize") int i3, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @m("netDiskProxy/needCheckAuth/self")
    @j
    b<ApiResponse<NetDiskOldUploadResponse>> a(@h("fin-applet-store-config-json") String str, @r("nonce") String str2, @r("timestamp") long j, @r("sign") String str3, @o w.b bVar);

    @e("runtime/data-report/config")
    b<ApiResponse<ReportConfig>> a(@h("fin-applet-store-config-json") String str, @r("deviceUuid") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @m("runtime/app/version/info")
    b<ApiResponse<EncryptInfo<FinStoreApp>>> a(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @com.finogeeks.lib.applet.f.e.q.a AppletInfoVersionReq appletInfoVersionReq);

    @m("runtime/gray-release/batch/app")
    b<ApiResponse<EncryptInfo<GrayAppletVersionBatchResp>>> a(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @com.finogeeks.lib.applet.f.e.q.a GrayAppletVersionBatchReq grayAppletVersionBatchReq);

    @e("runtime/favorite/list")
    b<ApiResponse<FavoriteAppletListResp>> a(@h("fin-applet-store-config-json") String str, @r("currentUserId") String str2, @r("encryptedUserId") String str3, @r("pageNo") int i, @r("pageSize") int i2, @r("timestamp") long j, @r("uuid") String str4, @r("sign") String str5);

    @e("runtime/app/{appId}/{version}")
    b<ApiResponse<FinStoreApp>> a(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @q("appId") String str3, @q("version") int i, @r("timestamp") long j, @r("uuid") String str4, @r("sign") String str5);

    @e("runtime/messages/subscriptions")
    b<ApiResponse<AppletTemplateListResp>> a(@h("fin-applet-store-config-json") String str, @r("miniAppId") String str2, @r("userId") String str3, @r("timestamp") long j, @r("uuid") String str4, @r("sign") String str5);

    @m("runtime/gray-release/app")
    b<ApiResponse<EncryptInfo<FinStoreApp>>> a(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @h("hashcode") String str3, @com.finogeeks.lib.applet.f.e.q.a GrayAppletVersionReq grayAppletVersionReq);

    @e("finclip-app-ext-svr/favorite/list")
    b<ApiResponse<FavoriteAppletListResp>> a(@h("fin-applet-store-config-json") String str, @r("currentUserId") String str2, @r("encryptedUserId") String str3, @r("pageNo") Integer num, @r("pageSize") Integer num2);

    @e("finclip-app-ext-svr/favorite/state")
    b<ApiResponse<AppletFavoriteStateResp>> a(@h("fin-applet-store-config-json") String str, @r("appId") String str2, @r("currentUserId") String str3, @r("encryptedUserId") String str4);

    @e("runtime/messages/subscription-dialog")
    b<ApiResponse<AppletTemplateListResp>> a(@h("fin-applet-store-config-json") String str, @r("miniAppId") String str2, @r("userId") String str3, @r("templateIds") String str4, @r("timestamp") long j, @r("uuid") String str5, @r("sign") String str6);

    @m("runtime/build/app-info")
    b<ApiResponse<EncryptInfo<FinStoreApp>>> a(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @h("hashcode") String str3, @h("mop-qrcode-sign") String str4, @com.finogeeks.lib.applet.f.e.q.a AppletInfoReq appletInfoReq);

    @e("runtime/latest-basic-pack")
    b<ApiResponse<EncryptInfo<FrameworkInfo>>> a(@h("fin-applet-store-config-json") String str, @h("mop-basic-pack-version") String str2, @h("organId") String str3, @r("sdkPlat") String str4, @r("sdkVer") String str5, @r("timestamp") long j, @r("uuid") String str6, @r("sign") String str7);

    @m("runtime/favorite/del")
    b<ApiResponse<AppletFavoriteStateChangeResp>> b(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletFavoriteStateChangeReq appletFavoriteStateChangeReq);

    @e("runtime/privacy/setting/get/{appId}")
    b<ApiResponse<PrivacySetting>> b(@h("fin-applet-store-config-json") String str, @q("appId") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @m("runtime/gray-release/batch/app")
    b<ApiResponse<GrayAppletVersionBatchResp>> b(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @com.finogeeks.lib.applet.f.e.q.a GrayAppletVersionBatchReq grayAppletVersionBatchReq);

    @m("runtime/gray-release/app")
    b<ApiResponse<FinStoreApp>> b(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @h("hashcode") String str3, @com.finogeeks.lib.applet.f.e.q.a GrayAppletVersionReq grayAppletVersionReq);

    @e("runtime/favorite/state")
    b<ApiResponse<AppletFavoriteStateResp>> b(@h("fin-applet-store-config-json") String str, @r("appId") String str2, @r("currentUserId") String str3, @r("encryptedUserId") String str4, @r("timestamp") long j, @r("uuid") String str5, @r("sign") String str6);

    @m("runtime/build/app-info")
    b<ApiResponse<FinStoreApp>> b(@h("fin-applet-store-config-json") String str, @h("mop-device-id") String str2, @h("hashcode") String str3, @h("mop-qrcode-sign") String str4, @com.finogeeks.lib.applet.f.e.q.a AppletInfoReq appletInfoReq);

    @e("runtime/latest-basic-pack")
    b<ApiResponse<FrameworkInfo>> b(@h("fin-applet-store-config-json") String str, @h("mop-basic-pack-version") String str2, @h("organId") String str3, @r("sdkPlat") String str4, @r("sdkVer") String str5, @r("timestamp") long j, @r("uuid") String str6, @r("sign") String str7);

    @m("finclip-app-ext-svr/favorite/add")
    b<ApiResponse<AppletFavoriteStateChangeResp>> c(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletFavoriteStateChangeReq appletFavoriteStateChangeReq);

    @e("runtime/privacy/info/get/{appId}")
    b<ApiResponse<PrivacyInfoRest>> c(@h("fin-applet-store-config-json") String str, @q("appId") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @m("finclip-app-ext-svr/favorite/del")
    b<ApiResponse<AppletFavoriteStateChangeResp>> d(@h("fin-applet-store-config-json") String str, @com.finogeeks.lib.applet.f.e.q.a AppletFavoriteStateChangeReq appletFavoriteStateChangeReq);

    @e("runtime/privacy/doc/get/{appId}")
    b<ApiResponse<PrivacyDoc>> d(@h("fin-applet-store-config-json") String str, @q("appId") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @e("runtime/qrcode/app")
    b<ApiResponse<ParsedAppletInfo>> e(@h("fin-applet-store-config-json") String str, @r("qrcode") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    @e("runtime/search/app")
    b<ApiResponse<SearchAppletResponse>> f(@h("fin-applet-store-config-json") String str, @r("searchText") String str2, @r("timestamp") long j, @r("uuid") String str3, @r("sign") String str4);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.i.a$a */
    /* JADX INFO: compiled from: AppletApi.kt */
    public static final class a {
        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, String str3, int i, long j, String str4, String str5, int i2, Object obj) {
            String str6;
            String strA;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppletInfo");
            }
            long jCurrentTimeMillis = (i2 & 16) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
            if ((i2 & 32) != 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                str6 = string;
            } else {
                str6 = str4;
            }
            if ((i2 & 64) != 0) {
                strA = f.a(str, "timestamp=" + jCurrentTimeMillis, "uuid=" + str6);
            } else {
                strA = str5;
            }
            return appletApi.a(str, str2, str3, i, jCurrentTimeMillis, str6, strA);
        }

        public static /* synthetic */ b b(AppletApi appletApi, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, int i, Object obj) {
            String str8;
            String strA;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLatestFrameworkInfoV2");
            }
            String str9 = (i & 8) != 0 ? "Android" : str4;
            long jCurrentTimeMillis = (i & 32) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
            if ((i & 64) != 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                str8 = string;
            } else {
                str8 = str6;
            }
            if ((i & 128) != 0) {
                strA = f.a(str, "sdkPlat=" + str9, "sdkVer=" + str5, "timestamp=" + jCurrentTimeMillis, "uuid=" + str8);
            } else {
                strA = str7;
            }
            return appletApi.a(str, str2, str3, str9, str5, jCurrentTimeMillis, str8, strA);
        }

        public static /* synthetic */ b c(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppletPrivacyInfo");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.c(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b d(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getReportConfig");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "deviceUuid=" + str2, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.a(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b e(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseAppletInfoFromWXQrCode");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "qrcode=" + str2, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.e(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b f(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchApplets");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "searchText=" + str2, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.f(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, int i, long j, String str3, String str4, int i2, Object obj) {
            String str5;
            String strA;
            String[] strArr;
            if (obj == null) {
                int i3 = (i2 & 4) != 0 ? 0 : i;
                long jCurrentTimeMillis = (i2 & 8) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
                if ((i2 & 16) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str5 = string;
                } else {
                    str5 = str3;
                }
                if ((i2 & 32) != 0) {
                    SpreadBuilder spreadBuilder = new SpreadBuilder(4);
                    if (str2 != null) {
                        strArr = new String[]{"deviceId=" + str2};
                    } else {
                        strArr = new String[0];
                    }
                    spreadBuilder.addSpread(strArr);
                    spreadBuilder.add("isSign=" + i3);
                    spreadBuilder.add("timestamp=" + jCurrentTimeMillis);
                    spreadBuilder.add("uuid=" + str5);
                    strA = f.a(str, (String[]) spreadBuilder.toArray(new String[spreadBuilder.size()]));
                } else {
                    strA = str4;
                }
                return appletApi.a(str, str2, i3, jCurrentTimeMillis, str5, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLicenseConfig");
        }

        public static /* synthetic */ b b(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppletPrivacyDoc");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.d(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, long j, String str2, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLicenseQPS");
            }
            if ((i & 2) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 4) != 0) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str2, "UUID.randomUUID().toString()");
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                str3 = f.a(str, "timestamp=" + j2, "uuid=" + str4);
            }
            return appletApi.a(str, j2, str4, str3);
        }

        public static /* synthetic */ b b(AppletApi appletApi, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
            String str7;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i & 16) != 0 ? System.currentTimeMillis() : j;
                if ((i & 32) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str7 = string;
                } else {
                    str7 = str5;
                }
                if ((i & 64) != 0) {
                    strA = f.a(str, "appId=" + str2, "currentUserId=" + str3, "encryptedUserId=" + str4, "timestamp=" + jCurrentTimeMillis, "uuid=" + str7);
                } else {
                    strA = str6;
                }
                return appletApi.b(str, str2, str3, str4, jCurrentTimeMillis, str7, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newAppletFavoriteState");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, int i, Object obj) {
            String str8;
            String strA;
            if (obj == null) {
                String str9 = (i & 8) != 0 ? "Android" : str4;
                long jCurrentTimeMillis = (i & 32) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
                if ((i & 64) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str8 = string;
                } else {
                    str8 = str6;
                }
                if ((i & 128) != 0) {
                    strA = f.a(str, "sdkPlat=" + str9, "sdkVer=" + str5, "timestamp=" + jCurrentTimeMillis, "uuid=" + str8);
                } else {
                    strA = str7;
                }
                return appletApi.b(str, str2, str3, str9, str5, jCurrentTimeMillis, str8, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLatestFrameworkInfo");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, int i, boolean z, int i2, int i3, long j, String str3, String str4, int i4, Object obj) {
            String str5;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i4 & 64) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
                if ((i4 & 128) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str5 = string;
                } else {
                    str5 = str3;
                }
                if ((i4 & 256) != 0) {
                    strA = f.a(str, "appClass=" + str2, "appStatus=" + i, "isForbiddden=" + z, "pageNo=" + i2, "pageSize=" + i3, "timestamp=" + jCurrentTimeMillis, "uuid=" + str5);
                } else {
                    strA = str4;
                }
                return appletApi.a(str, str2, i, z, i2, i3, jCurrentTimeMillis, str5, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBindApplets");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, long j, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppletPrivacy");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str3, "UUID.randomUUID().toString()");
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = f.a(str, "timestamp=" + j2, "uuid=" + str5);
            }
            return appletApi.b(str, str2, j2, str5, str4);
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, int i, int i2, String str2, long j, String str3, String str4, w.b bVar, int i3, Object obj) {
            String str5;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i3 & 16) != 0 ? System.currentTimeMillis() / ((long) 1000) : j;
                if ((i3 & 32) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str5 = string;
                } else {
                    str5 = str3;
                }
                if ((i3 & 64) != 0) {
                    strA = f.a(str, "fileCount=" + i, "index=" + i2, "originId=" + str2, "timestamp=" + jCurrentTimeMillis, "uuid=" + str5);
                } else {
                    strA = str4;
                }
                return appletApi.a(str, i, i2, str2, jCurrentTimeMillis, str5, strA, bVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadFile");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, long j, String str3, w.b bVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadFileOld");
            }
            if ((i & 2) != 0) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str2, "UUID.randomUUID().toString()");
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                j = System.currentTimeMillis();
            }
            long j2 = j;
            if ((i & 8) != 0) {
                StringBuilder sb = new StringBuilder("nonce=");
                sb.append(str4);
                sb.append("&timestamp=");
                sb.append(j2);
                sb.append("&apiKey=");
                FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
                Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
                sb.append(finClipSDKCoreManagerB.getSDKCoreUploadKey());
                String strA = b0.a(sb.toString());
                Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(\"n…nce().sdkCoreUploadKey}\")");
                if (strA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                str3 = strA.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(str3, "(this as java.lang.String).toUpperCase()");
            }
            return appletApi.a(str, str4, j2, str3, bVar);
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, String str3, int i, int i2, long j, String str4, String str5, int i3, Object obj) {
            String str6;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i3 & 32) != 0 ? System.currentTimeMillis() : j;
                if ((i3 & 64) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str6 = string;
                } else {
                    str6 = str4;
                }
                if ((i3 & 128) != 0) {
                    strA = f.a(str, "currentUserId=" + str2, "encryptedUserId=" + str3, "pageNo=" + i, "pageSize=" + i2, "timestamp=" + jCurrentTimeMillis, "uuid=" + str6);
                } else {
                    strA = str5;
                }
                return appletApi.a(str, str2, str3, i, i2, jCurrentTimeMillis, str6, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newFavoriteAppletList");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, FeedbackReq feedbackReq, long j, String str2, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitFeedback");
            }
            if ((i & 4) != 0) {
                j = System.currentTimeMillis();
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(str2, "UUID.randomUUID().toString()");
            }
            String str4 = str2;
            if ((i & 16) != 0) {
                StringBuilder sb = new StringBuilder("nonce=");
                sb.append(str4);
                sb.append("&timestamp=");
                sb.append(j2);
                sb.append("&apiKey=");
                FinClipSDKCoreManager finClipSDKCoreManagerB = com.finogeeks.lib.applet.m.a.a.b();
                Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
                sb.append(finClipSDKCoreManagerB.getSDKCoreUploadKey());
                str3 = f.a(str, sb.toString());
            }
            return appletApi.a(str, feedbackReq, j2, str4, str3);
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, String str3, String str4, long j, String str5, String str6, int i, Object obj) {
            String str7;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i & 16) != 0 ? System.currentTimeMillis() : j;
                if ((i & 32) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str7 = string;
                } else {
                    str7 = str5;
                }
                if ((i & 64) != 0) {
                    strA = f.a(str, "miniAppId=" + str2, "templateIds=" + str4, "timestamp=" + jCurrentTimeMillis, "userId=" + str3, "uuid=" + str7);
                } else {
                    strA = str6;
                }
                return appletApi.a(str, str2, str3, str4, jCurrentTimeMillis, str7, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTemplatesInfo");
        }

        public static /* synthetic */ b a(AppletApi appletApi, String str, String str2, String str3, long j, String str4, String str5, int i, Object obj) {
            String str6;
            String strA;
            if (obj == null) {
                long jCurrentTimeMillis = (i & 8) != 0 ? System.currentTimeMillis() : j;
                if ((i & 16) != 0) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    str6 = string;
                } else {
                    str6 = str4;
                }
                if ((i & 32) != 0) {
                    strA = f.a(str, "miniAppId=" + str2, "timestamp=" + jCurrentTimeMillis, "userId=" + str3, "uuid=" + str6);
                } else {
                    strA = str5;
                }
                return appletApi.a(str, str2, str3, jCurrentTimeMillis, str6, strA);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserTemplatesList");
        }
    }
}
