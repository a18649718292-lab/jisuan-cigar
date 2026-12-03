package com.finogeeks.lib.applet.media.p006video.p007player.model;

import android.util.Patterns;
import android.webkit.URLUtil;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.m.a.a;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.p000enum.DecoderType;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.URLUtils;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.j;
import com.google.gson.Gson;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlayerOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0003\b\u0093\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u0000 Û\u00012\u00020\u0001:\nÛ\u0001Ü\u0001Ý\u0001Þ\u0001ß\u0001B\u00ad\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0005\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 \u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0005\u0012\b\b\u0002\u00102\u001a\u00020\u0005\u0012\b\b\u0002\u00103\u001a\u000204¢\u0006\u0002\u00105J\n\u0010\u009a\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0011HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010 \u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¥\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¦\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010§\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\u0010\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020!0 HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010²\u0001\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0002\u0010OJ\n\u0010³\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010·\u0001\u001a\u00020\u0003HÆ\u0003J\u0012\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0005HÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010½\u0001\u001a\u000204HÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\fHÆ\u0003J\n\u0010À\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Á\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Â\u0001\u001a\u00020\u0003HÆ\u0003J¾\u0003\u0010Ã\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 2\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u000204HÆ\u0001¢\u0006\u0003\u0010Ä\u0001J\u0015\u0010Å\u0001\u001a\u00020\u00032\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010>\u001a\u0004\u0018\u00010\u00052\b\u0010Ç\u0001\u001a\u00030È\u0001J\u0012\u0010v\u001a\u0004\u0018\u00010\u00052\b\u0010Ç\u0001\u001a\u00030È\u0001J\n\u0010É\u0001\u001a\u00020)HÖ\u0001J\u0007\u0010Ê\u0001\u001a\u00020\u0003J\u0007\u0010Ë\u0001\u001a\u00020\u0003J¬\u0001\u0010Ì\u0001\u001a\u00030Í\u00012\u0007\u0010Î\u0001\u001a\u00020\u00002\u0011\b\u0002\u0010Ï\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 2A\u0010Ð\u0001\u001a<\u0012\u0016\u0012\u00140\u0005¢\u0006\u000f\bÒ\u0001\u0012\n\bÓ\u0001\u0012\u0005\b\b(Ó\u0001\u0012\u0018\u0012\u0016\u0018\u00010\u0001¢\u0006\u000f\bÒ\u0001\u0012\n\bÓ\u0001\u0012\u0005\b\b(Ô\u0001\u0012\u0005\u0012\u00030Í\u00010Ñ\u00012C\b\u0002\u0010Õ\u0001\u001a<\u0012\u0016\u0012\u00140)¢\u0006\u000f\bÒ\u0001\u0012\n\bÓ\u0001\u0012\u0005\b\b(Ö\u0001\u0012\u0016\u0012\u00140\u0000¢\u0006\u000f\bÒ\u0001\u0012\n\bÓ\u0001\u0012\u0005\b\b(×\u0001\u0012\u0005\u0012\u00030Í\u0001\u0018\u00010Ñ\u0001J \u0010Ø\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010Ç\u0001\u001a\u00030È\u00012\t\u0010Ù\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J\n\u0010Ú\u0001\u001a\u00020\u0005HÖ\u0001R\u001a\u0010-\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010.\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00107\"\u0004\b;\u00109R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00107\"\u0004\b=\u00109R\u001a\u00102\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00107\"\u0004\bC\u00109R\u001a\u0010\"\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00107\"\u0004\bE\u00109R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u0010\n\u0002\u0010R\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010*\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u00107\"\u0004\bX\u00109R\u001a\u0010#\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00107\"\u0004\bZ\u00109R\u001a\u0010%\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u00107\"\u0004\b\\\u00109R\u001a\u0010$\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u00107\"\u0004\b^\u00109R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u00107\"\u0004\bc\u00109R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u00107\"\u0004\be\u00109R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u00107\"\u0004\bg\u00109R\u001a\u0010,\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010?\"\u0004\bi\u0010AR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010?\"\u0004\bk\u0010AR\"\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010G\"\u0004\bm\u0010IR\u001a\u00100\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00107\"\u0004\bo\u00109R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010?\"\u0004\bq\u0010AR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010?\"\u0004\bw\u0010AR\u001a\u0010\u001e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u00107\"\u0004\by\u00109R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u00107\"\u0004\b{\u00109R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u00107\"\u0004\b}\u00109R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00107\"\u0004\b\u007f\u00109R\u001c\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u00107\"\u0005\b\u0081\u0001\u00109R\u001c\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u00107\"\u0005\b\u0083\u0001\u00109R\u001c\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u00107\"\u0005\b\u0085\u0001\u00109R\u001c\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u00107\"\u0005\b\u0087\u0001\u00109R\u001c\u0010\u001c\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u00107\"\u0005\b\u0089\u0001\u00109R\u001c\u0010\u001d\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u00107\"\u0005\b\u008b\u0001\u00109R\u001c\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010?\"\u0005\b\u008d\u0001\u0010AR \u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010?\"\u0005\b\u0093\u0001\u0010AR\u001c\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010?\"\u0005\b\u0095\u0001\u0010AR\u001c\u0010&\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u00107\"\u0005\b\u0097\u0001\u00109R\u001c\u0010'\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u00107\"\u0005\b\u0099\u0001\u00109¨\u0006à\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "", "isSameLayer", "", "videoPlayerId", "", "position", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "style", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;", "src", "duration", "", "autoplay", "loop", "muted", "initialTime", "", "poster", ProtocolActivity.EXTRA_TITLE, "controls", "showProgress", "showFullscreenBtn", "showPlayBtn", "showCenterPlayBtn", "showMuteBtn", "showBottomProgress", "showCastingButton", "showScreenLockButton", "showSnapshotButton", "showBackgroundPlaybackButton", "danmuList", "", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;", "danmuBtn", "enableDanmu", "enableProgressGesture", "enablePlayGesture", "vslideGesture", "vslideGestureInFullscreen", "direction", "", "enableAutoRotation", "playBtnPosition", "objectFit", "autoPauseIfNavigate", "autoPauseIfOpenNative", "pictureInPictureMode", "pictureInPictureShowProgress", "pictureInPictureInitPosition", "backgroundPoster", "decoderType", "Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;", "(ZLjava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;Ljava/lang/String;JZZZFLjava/lang/String;Ljava/lang/String;ZZZZZZZZZZZLjava/util/List;ZZZZZZLjava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;)V", "getAutoPauseIfNavigate", "()Z", "setAutoPauseIfNavigate", "(Z)V", "getAutoPauseIfOpenNative", "setAutoPauseIfOpenNative", "getAutoplay", "setAutoplay", "getBackgroundPoster", "()Ljava/lang/String;", "setBackgroundPoster", "(Ljava/lang/String;)V", "getControls", "setControls", "getDanmuBtn", "setDanmuBtn", "getDanmuList", "()Ljava/util/List;", "setDanmuList", "(Ljava/util/List;)V", "getDecoderType", "()Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;", "setDecoderType", "(Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;)V", "getDirection", "()Ljava/lang/Integer;", "setDirection", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDuration", "()J", "setDuration", "(J)V", "getEnableAutoRotation", "setEnableAutoRotation", "getEnableDanmu", "setEnableDanmu", "getEnablePlayGesture", "setEnablePlayGesture", "getEnableProgressGesture", "setEnableProgressGesture", "getInitialTime", "()F", "setInitialTime", "(F)V", "setSameLayer", "getLoop", "setLoop", "getMuted", "setMuted", "getObjectFit", "setObjectFit", "getPictureInPictureInitPosition", "setPictureInPictureInitPosition", "getPictureInPictureMode", "setPictureInPictureMode", "getPictureInPictureShowProgress", "setPictureInPictureShowProgress", "getPlayBtnPosition", "setPlayBtnPosition", "getPosition", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "setPosition", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;)V", "getPoster", "setPoster", "getShowBackgroundPlaybackButton", "setShowBackgroundPlaybackButton", "getShowBottomProgress", "setShowBottomProgress", "getShowCastingButton", "setShowCastingButton", "getShowCenterPlayBtn", "setShowCenterPlayBtn", "getShowFullscreenBtn", "setShowFullscreenBtn", "getShowMuteBtn", "setShowMuteBtn", "getShowPlayBtn", "setShowPlayBtn", "getShowProgress", "setShowProgress", "getShowScreenLockButton", "setShowScreenLockButton", "getShowSnapshotButton", "setShowSnapshotButton", "getSrc", "setSrc", "getStyle", "()Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;", "setStyle", "(Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;)V", "getTitle", "setTitle", "getVideoPlayerId", "setVideoPlayerId", "getVslideGesture", "setVslideGesture", "getVslideGestureInFullscreen", "setVslideGestureInFullscreen", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;Ljava/lang/String;JZZZFLjava/lang/String;Ljava/lang/String;ZZZZZZZZZZZLjava/util/List;ZZZZZZLjava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/media/video/player/enum/DecoderType;)Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "equals", "other", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "hashCode", "isPopMode", "isPushMode", "mergeOptions", "", "patchOptions", "keys", "onValueChanged", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "onComplete", "count", "optionsAfterMerge", "resolveLocalImagePath", "path", "toString", "Companion", "DanmakuItem", "ObjectFit", "PlayBtnPosition", "Style", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PlayerOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SRC_NOT_EXISTS = "src not exists@";
    private boolean autoPauseIfNavigate;
    private boolean autoPauseIfOpenNative;
    private boolean autoplay;
    private String backgroundPoster;
    private boolean controls;
    private boolean danmuBtn;
    private List<DanmakuItem> danmuList;
    private DecoderType decoderType;
    private Integer direction;
    private long duration;
    private boolean enableAutoRotation;
    private boolean enableDanmu;
    private boolean enablePlayGesture;
    private boolean enableProgressGesture;
    private float initialTime;
    private boolean isSameLayer;
    private boolean loop;
    private boolean muted;
    private String objectFit;
    private String pictureInPictureInitPosition;
    private List<String> pictureInPictureMode;
    private boolean pictureInPictureShowProgress;
    private String playBtnPosition;
    private Position position;
    private String poster;
    private boolean showBackgroundPlaybackButton;
    private boolean showBottomProgress;
    private boolean showCastingButton;
    private boolean showCenterPlayBtn;
    private boolean showFullscreenBtn;
    private boolean showMuteBtn;
    private boolean showPlayBtn;
    private boolean showProgress;
    private boolean showScreenLockButton;
    private boolean showSnapshotButton;
    private String src;
    private Style style;
    private String title;
    private String videoPlayerId;
    private boolean vslideGesture;
    private boolean vslideGestureInFullscreen;

    /* JADX INFO: compiled from: PlayerOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Companion;", "", "()V", "SRC_NOT_EXISTS", "", "fromJson", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "json", "gson", "Lcom/google/gson/Gson;", "handleVideoUrl", "src", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final PlayerOptions fromJson(Host host, String json, Gson gson) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(json, "json");
            Intrinsics.checkParameterIsNotNull(gson, "gson");
            PlayerOptions playerOptions = (PlayerOptions) gson.fromJson(json, PlayerOptions.class);
            playerOptions.setSrc(PlayerOptions.INSTANCE.handleVideoUrl(host, playerOptions.getSrc()));
            if (!Intrinsics.areEqual(playerOptions.getPlayBtnPosition(), PlayBtnPosition.CENTER.getValue())) {
                playerOptions.setPlayBtnPosition(PlayBtnPosition.BOTTOM.getValue());
            }
            if (playerOptions.getPictureInPictureMode() == null) {
                playerOptions.setPictureInPictureMode(CollectionsKt.emptyList());
            }
            Intrinsics.checkExpressionValueIsNotNull(playerOptions, "options.apply {\n        …emptyList()\n            }");
            return playerOptions;
        }

        public final String handleVideoUrl(Host host, String src) {
            File localFile;
            Intrinsics.checkParameterIsNotNull(host, "host");
            FLog.d$default("PlayerOptions", "handleVideoUrl src = " + src, null, 4, null);
            if (src == null || src.length() == 0) {
                return "";
            }
            AppConfig appConfig = host.getAppConfig();
            String strA = URLUtils.a.a(src);
            FLog.d$default("PlayerOptions", "handleVideoUrl tempSrc = " + strA, null, 4, null);
            if (Patterns.WEB_URL.matcher(strA).matches()) {
                return src;
            }
            if (a.a(appConfig.getAppId())) {
                localFile = d1.c(host, src);
                if (!localFile.exists()) {
                    localFile = appConfig.getLocalFile(host.getF0(), src);
                }
            } else {
                localFile = appConfig.getLocalFile(host.getF0(), src);
            }
            if (n.f(localFile)) {
                FLog.e$default("PlayerOptions", "handleVideoUrl: file not exists, src = " + src, null, 4, null);
                return PlayerOptions.SRC_NOT_EXISTS + src;
            }
            String strD = localFile != null ? n.d(localFile) : null;
            if (h.a(strD != null ? Boolean.valueOf(StringsKt.startsWith$default(strD, "video", false, 2, (Object) null)) : null)) {
                if (h.a(strD != null ? Boolean.valueOf(StringsKt.startsWith$default(strD, "audio", false, 2, (Object) null)) : null)) {
                    return src;
                }
            }
            if (localFile == null) {
                Intrinsics.throwNpe();
            }
            String absolutePath = localFile.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file!!.absolutePath");
            return absolutePath;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlayerOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\rHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;", "", "text", "", "time", "", TypedValues.Custom.S_COLOR, "(Ljava/lang/String;JLjava/lang/String;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "colorValue", "", "getColorValue", "()I", "getText", "setText", "getTime", "()J", "setTime", "(J)V", "timeInMills", "getTimeInMills", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class DanmakuItem {
        private String color;
        private String text;
        private long time;

        public DanmakuItem() {
            this(null, 0L, null, 7, null);
        }

        public DanmakuItem(String text, long j, String color) {
            Intrinsics.checkParameterIsNotNull(text, "text");
            Intrinsics.checkParameterIsNotNull(color, "color");
            this.text = text;
            this.time = j;
            this.color = color;
        }

        public static /* synthetic */ DanmakuItem copy$default(DanmakuItem danmakuItem, String str, long j, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = danmakuItem.text;
            }
            if ((i & 2) != 0) {
                j = danmakuItem.time;
            }
            if ((i & 4) != 0) {
                str2 = danmakuItem.color;
            }
            return danmakuItem.copy(str, j, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        public final DanmakuItem copy(String text, long time, String color) {
            Intrinsics.checkParameterIsNotNull(text, "text");
            Intrinsics.checkParameterIsNotNull(color, "color");
            return new DanmakuItem(text, time, color);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DanmakuItem)) {
                return false;
            }
            DanmakuItem danmakuItem = (DanmakuItem) other;
            return Intrinsics.areEqual(this.text, danmakuItem.text) && this.time == danmakuItem.time && Intrinsics.areEqual(this.color, danmakuItem.color);
        }

        public final String getColor() {
            return this.color;
        }

        public final int getColorValue() {
            try {
                return ColorUtil.parseColor(this.color);
            } catch (Throwable unused) {
                return -1;
            }
        }

        public final String getText() {
            return this.text;
        }

        public final long getTime() {
            return this.time;
        }

        public final long getTimeInMills() {
            return this.time * ((long) 1000);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = str != null ? str.hashCode() : 0;
            long j = this.time;
            int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            String str2 = this.color;
            return i + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setColor(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.color = str;
        }

        public final void setText(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.text = str;
        }

        public final void setTime(long j) {
            this.time = j;
        }

        public String toString() {
            return "DanmakuItem(text=" + this.text + ", time=" + this.time + ", color=" + this.color + ")";
        }

        public /* synthetic */ DanmakuItem(String str, long j, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? "" : str2);
        }
    }

    /* JADX INFO: compiled from: PlayerOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$ObjectFit;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CONTAIN", "FILL", "COVER", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum ObjectFit {
        CONTAIN("contain"),
        FILL("fill"),
        COVER("cover");

        private final String value;

        ObjectFit(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: PlayerOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$PlayBtnPosition;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BOTTOM", "CENTER", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum PlayBtnPosition {
        BOTTOM("bottom"),
        CENTER("center");

        private final String value;

        PlayBtnPosition(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: PlayerOptions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;", "", "borderRadius", "", "borderWidth", "(Ljava/lang/Float;Ljava/lang/Float;)V", "getBorderRadius", "()Ljava/lang/Float;", "setBorderRadius", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getBorderWidth", "setBorderWidth", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Float;)Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$Style;", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class Style {
        private Float borderRadius;
        private Float borderWidth;

        public Style(Float f, Float f2) {
            this.borderRadius = f;
            this.borderWidth = f2;
        }

        public static /* synthetic */ Style copy$default(Style style, Float f, Float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = style.borderRadius;
            }
            if ((i & 2) != 0) {
                f2 = style.borderWidth;
            }
            return style.copy(f, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float getBorderRadius() {
            return this.borderRadius;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getBorderWidth() {
            return this.borderWidth;
        }

        public final Style copy(Float borderRadius, Float borderWidth) {
            return new Style(borderRadius, borderWidth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Style)) {
                return false;
            }
            Style style = (Style) other;
            return Intrinsics.areEqual((Object) this.borderRadius, (Object) style.borderRadius) && Intrinsics.areEqual((Object) this.borderWidth, (Object) style.borderWidth);
        }

        public final Float getBorderRadius() {
            return this.borderRadius;
        }

        public final Float getBorderWidth() {
            return this.borderWidth;
        }

        public int hashCode() {
            Float f = this.borderRadius;
            int iHashCode = (f != null ? f.hashCode() : 0) * 31;
            Float f2 = this.borderWidth;
            return iHashCode + (f2 != null ? f2.hashCode() : 0);
        }

        public final void setBorderRadius(Float f) {
            this.borderRadius = f;
        }

        public final void setBorderWidth(Float f) {
            this.borderWidth = f;
        }

        public String toString() {
            return "Style(borderRadius=" + this.borderRadius + ", borderWidth=" + this.borderWidth + ")";
        }
    }

    public PlayerOptions(boolean z, String videoPlayerId, Position position, Style style, String src, long j, boolean z2, boolean z3, boolean z4, float f, String poster, String title, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, List<DanmakuItem> danmuList, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, Integer num, boolean z22, String playBtnPosition, String objectFit, boolean z23, boolean z24, List<String> list, boolean z25, String pictureInPictureInitPosition, String backgroundPoster, DecoderType decoderType) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        Intrinsics.checkParameterIsNotNull(src, "src");
        Intrinsics.checkParameterIsNotNull(poster, "poster");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(danmuList, "danmuList");
        Intrinsics.checkParameterIsNotNull(playBtnPosition, "playBtnPosition");
        Intrinsics.checkParameterIsNotNull(objectFit, "objectFit");
        Intrinsics.checkParameterIsNotNull(pictureInPictureInitPosition, "pictureInPictureInitPosition");
        Intrinsics.checkParameterIsNotNull(backgroundPoster, "backgroundPoster");
        Intrinsics.checkParameterIsNotNull(decoderType, "decoderType");
        this.isSameLayer = z;
        this.videoPlayerId = videoPlayerId;
        this.position = position;
        this.style = style;
        this.src = src;
        this.duration = j;
        this.autoplay = z2;
        this.loop = z3;
        this.muted = z4;
        this.initialTime = f;
        this.poster = poster;
        this.title = title;
        this.controls = z5;
        this.showProgress = z6;
        this.showFullscreenBtn = z7;
        this.showPlayBtn = z8;
        this.showCenterPlayBtn = z9;
        this.showMuteBtn = z10;
        this.showBottomProgress = z11;
        this.showCastingButton = z12;
        this.showScreenLockButton = z13;
        this.showSnapshotButton = z14;
        this.showBackgroundPlaybackButton = z15;
        this.danmuList = danmuList;
        this.danmuBtn = z16;
        this.enableDanmu = z17;
        this.enableProgressGesture = z18;
        this.enablePlayGesture = z19;
        this.vslideGesture = z20;
        this.vslideGestureInFullscreen = z21;
        this.direction = num;
        this.enableAutoRotation = z22;
        this.playBtnPosition = playBtnPosition;
        this.objectFit = objectFit;
        this.autoPauseIfNavigate = z23;
        this.autoPauseIfOpenNative = z24;
        this.pictureInPictureMode = list;
        this.pictureInPictureShowProgress = z25;
        this.pictureInPictureInitPosition = pictureInPictureInitPosition;
        this.backgroundPoster = backgroundPoster;
        this.decoderType = decoderType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void mergeOptions$default(PlayerOptions playerOptions, PlayerOptions playerOptions2, List list, Function2 function2, Function2 function3, int i, Object obj) throws IllegalAccessException {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            function3 = null;
        }
        playerOptions.mergeOptions(playerOptions2, list, function2, function3);
    }

    private final String resolveLocalImagePath(Host host, String path) {
        if (path != null && !StringsKt.isBlank(path) && !URLUtil.isNetworkUrl(path) && !j.a(path)) {
            AppConfig appConfig = host.getAppConfig();
            String localFileAbsolutePath = appConfig.getLocalFileAbsolutePath(host.getF0().getApplicationContext(), path);
            if (localFileAbsolutePath != null && localFileAbsolutePath.length() != 0) {
                return localFileAbsolutePath;
            }
            if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null) && a.a(appConfig.getAppId())) {
                File streamLoadFile = d1.c(host, StringsKt.removePrefix(path, (CharSequence) "/"));
                if (streamLoadFile.exists()) {
                    Intrinsics.checkExpressionValueIsNotNull(streamLoadFile, "streamLoadFile");
                    return streamLoadFile.getAbsolutePath();
                }
            }
        }
        return path;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSameLayer() {
        return this.isSameLayer;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getInitialTime() {
        return this.initialTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPoster() {
        return this.poster;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getControls() {
        return this.controls;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getShowProgress() {
        return this.showProgress;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowFullscreenBtn() {
        return this.showFullscreenBtn;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getShowPlayBtn() {
        return this.showPlayBtn;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShowCenterPlayBtn() {
        return this.showCenterPlayBtn;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowMuteBtn() {
        return this.showMuteBtn;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getShowBottomProgress() {
        return this.showBottomProgress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVideoPlayerId() {
        return this.videoPlayerId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getShowCastingButton() {
        return this.showCastingButton;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getShowScreenLockButton() {
        return this.showScreenLockButton;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getShowSnapshotButton() {
        return this.showSnapshotButton;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getShowBackgroundPlaybackButton() {
        return this.showBackgroundPlaybackButton;
    }

    public final List<DanmakuItem> component24() {
        return this.danmuList;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getDanmuBtn() {
        return this.danmuBtn;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getEnableDanmu() {
        return this.enableDanmu;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getEnableProgressGesture() {
        return this.enableProgressGesture;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getEnablePlayGesture() {
        return this.enablePlayGesture;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getVslideGesture() {
        return this.vslideGesture;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Position getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getVslideGestureInFullscreen() {
        return this.vslideGestureInFullscreen;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Integer getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final boolean getEnableAutoRotation() {
        return this.enableAutoRotation;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getPlayBtnPosition() {
        return this.playBtnPosition;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getObjectFit() {
        return this.objectFit;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final boolean getAutoPauseIfNavigate() {
        return this.autoPauseIfNavigate;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getAutoPauseIfOpenNative() {
        return this.autoPauseIfOpenNative;
    }

    public final List<String> component37() {
        return this.pictureInPictureMode;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final boolean getPictureInPictureShowProgress() {
        return this.pictureInPictureShowProgress;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getPictureInPictureInitPosition() {
        return this.pictureInPictureInitPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getBackgroundPoster() {
        return this.backgroundPoster;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final DecoderType getDecoderType() {
        return this.decoderType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoplay() {
        return this.autoplay;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getLoop() {
        return this.loop;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMuted() {
        return this.muted;
    }

    public final PlayerOptions copy(boolean isSameLayer, String videoPlayerId, Position position, Style style, String src, long duration, boolean autoplay, boolean loop, boolean muted, float initialTime, String poster, String title, boolean controls, boolean showProgress, boolean showFullscreenBtn, boolean showPlayBtn, boolean showCenterPlayBtn, boolean showMuteBtn, boolean showBottomProgress, boolean showCastingButton, boolean showScreenLockButton, boolean showSnapshotButton, boolean showBackgroundPlaybackButton, List<DanmakuItem> danmuList, boolean danmuBtn, boolean enableDanmu, boolean enableProgressGesture, boolean enablePlayGesture, boolean vslideGesture, boolean vslideGestureInFullscreen, Integer direction, boolean enableAutoRotation, String playBtnPosition, String objectFit, boolean autoPauseIfNavigate, boolean autoPauseIfOpenNative, List<String> pictureInPictureMode, boolean pictureInPictureShowProgress, String pictureInPictureInitPosition, String backgroundPoster, DecoderType decoderType) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        Intrinsics.checkParameterIsNotNull(src, "src");
        Intrinsics.checkParameterIsNotNull(poster, "poster");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(danmuList, "danmuList");
        Intrinsics.checkParameterIsNotNull(playBtnPosition, "playBtnPosition");
        Intrinsics.checkParameterIsNotNull(objectFit, "objectFit");
        Intrinsics.checkParameterIsNotNull(pictureInPictureInitPosition, "pictureInPictureInitPosition");
        Intrinsics.checkParameterIsNotNull(backgroundPoster, "backgroundPoster");
        Intrinsics.checkParameterIsNotNull(decoderType, "decoderType");
        return new PlayerOptions(isSameLayer, videoPlayerId, position, style, src, duration, autoplay, loop, muted, initialTime, poster, title, controls, showProgress, showFullscreenBtn, showPlayBtn, showCenterPlayBtn, showMuteBtn, showBottomProgress, showCastingButton, showScreenLockButton, showSnapshotButton, showBackgroundPlaybackButton, danmuList, danmuBtn, enableDanmu, enableProgressGesture, enablePlayGesture, vslideGesture, vslideGestureInFullscreen, direction, enableAutoRotation, playBtnPosition, objectFit, autoPauseIfNavigate, autoPauseIfOpenNative, pictureInPictureMode, pictureInPictureShowProgress, pictureInPictureInitPosition, backgroundPoster, decoderType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerOptions)) {
            return false;
        }
        PlayerOptions playerOptions = (PlayerOptions) other;
        return this.isSameLayer == playerOptions.isSameLayer && Intrinsics.areEqual(this.videoPlayerId, playerOptions.videoPlayerId) && Intrinsics.areEqual(this.position, playerOptions.position) && Intrinsics.areEqual(this.style, playerOptions.style) && Intrinsics.areEqual(this.src, playerOptions.src) && this.duration == playerOptions.duration && this.autoplay == playerOptions.autoplay && this.loop == playerOptions.loop && this.muted == playerOptions.muted && Float.compare(this.initialTime, playerOptions.initialTime) == 0 && Intrinsics.areEqual(this.poster, playerOptions.poster) && Intrinsics.areEqual(this.title, playerOptions.title) && this.controls == playerOptions.controls && this.showProgress == playerOptions.showProgress && this.showFullscreenBtn == playerOptions.showFullscreenBtn && this.showPlayBtn == playerOptions.showPlayBtn && this.showCenterPlayBtn == playerOptions.showCenterPlayBtn && this.showMuteBtn == playerOptions.showMuteBtn && this.showBottomProgress == playerOptions.showBottomProgress && this.showCastingButton == playerOptions.showCastingButton && this.showScreenLockButton == playerOptions.showScreenLockButton && this.showSnapshotButton == playerOptions.showSnapshotButton && this.showBackgroundPlaybackButton == playerOptions.showBackgroundPlaybackButton && Intrinsics.areEqual(this.danmuList, playerOptions.danmuList) && this.danmuBtn == playerOptions.danmuBtn && this.enableDanmu == playerOptions.enableDanmu && this.enableProgressGesture == playerOptions.enableProgressGesture && this.enablePlayGesture == playerOptions.enablePlayGesture && this.vslideGesture == playerOptions.vslideGesture && this.vslideGestureInFullscreen == playerOptions.vslideGestureInFullscreen && Intrinsics.areEqual(this.direction, playerOptions.direction) && this.enableAutoRotation == playerOptions.enableAutoRotation && Intrinsics.areEqual(this.playBtnPosition, playerOptions.playBtnPosition) && Intrinsics.areEqual(this.objectFit, playerOptions.objectFit) && this.autoPauseIfNavigate == playerOptions.autoPauseIfNavigate && this.autoPauseIfOpenNative == playerOptions.autoPauseIfOpenNative && Intrinsics.areEqual(this.pictureInPictureMode, playerOptions.pictureInPictureMode) && this.pictureInPictureShowProgress == playerOptions.pictureInPictureShowProgress && Intrinsics.areEqual(this.pictureInPictureInitPosition, playerOptions.pictureInPictureInitPosition) && Intrinsics.areEqual(this.backgroundPoster, playerOptions.backgroundPoster) && Intrinsics.areEqual(this.decoderType, playerOptions.decoderType);
    }

    public final boolean getAutoPauseIfNavigate() {
        return this.autoPauseIfNavigate;
    }

    public final boolean getAutoPauseIfOpenNative() {
        return this.autoPauseIfOpenNative;
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final String getBackgroundPoster() {
        return this.backgroundPoster;
    }

    public final boolean getControls() {
        return this.controls;
    }

    public final boolean getDanmuBtn() {
        return this.danmuBtn;
    }

    public final List<DanmakuItem> getDanmuList() {
        return this.danmuList;
    }

    public final DecoderType getDecoderType() {
        return this.decoderType;
    }

    public final Integer getDirection() {
        return this.direction;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getEnableAutoRotation() {
        return this.enableAutoRotation;
    }

    public final boolean getEnableDanmu() {
        return this.enableDanmu;
    }

    public final boolean getEnablePlayGesture() {
        return this.enablePlayGesture;
    }

    public final boolean getEnableProgressGesture() {
        return this.enableProgressGesture;
    }

    public final float getInitialTime() {
        return this.initialTime;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final String getObjectFit() {
        return this.objectFit;
    }

    public final String getPictureInPictureInitPosition() {
        return this.pictureInPictureInitPosition;
    }

    public final List<String> getPictureInPictureMode() {
        return this.pictureInPictureMode;
    }

    public final boolean getPictureInPictureShowProgress() {
        return this.pictureInPictureShowProgress;
    }

    public final String getPlayBtnPosition() {
        return this.playBtnPosition;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final boolean getShowBackgroundPlaybackButton() {
        return this.showBackgroundPlaybackButton;
    }

    public final boolean getShowBottomProgress() {
        return this.showBottomProgress;
    }

    public final boolean getShowCastingButton() {
        return this.showCastingButton;
    }

    public final boolean getShowCenterPlayBtn() {
        return this.showCenterPlayBtn;
    }

    public final boolean getShowFullscreenBtn() {
        return this.showFullscreenBtn;
    }

    public final boolean getShowMuteBtn() {
        return this.showMuteBtn;
    }

    public final boolean getShowPlayBtn() {
        return this.showPlayBtn;
    }

    public final boolean getShowProgress() {
        return this.showProgress;
    }

    public final boolean getShowScreenLockButton() {
        return this.showScreenLockButton;
    }

    public final boolean getShowSnapshotButton() {
        return this.showSnapshotButton;
    }

    public final String getSrc() {
        return this.src;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoPlayerId() {
        return this.videoPlayerId;
    }

    public final boolean getVslideGesture() {
        return this.vslideGesture;
    }

    public final boolean getVslideGestureInFullscreen() {
        return this.vslideGestureInFullscreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v127 */
    /* JADX WARN: Type inference failed for: r2v128 */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r2v130 */
    /* JADX WARN: Type inference failed for: r2v131 */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135 */
    /* JADX WARN: Type inference failed for: r2v136 */
    /* JADX WARN: Type inference failed for: r2v137 */
    /* JADX WARN: Type inference failed for: r2v138 */
    /* JADX WARN: Type inference failed for: r2v139 */
    /* JADX WARN: Type inference failed for: r2v140 */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39, types: [int] */
    /* JADX WARN: Type inference failed for: r2v41, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v47, types: [int] */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r2v56, types: [int] */
    /* JADX WARN: Type inference failed for: r2v58, types: [int] */
    /* JADX WARN: Type inference failed for: r2v60, types: [int] */
    /* JADX WARN: Type inference failed for: r2v62, types: [int] */
    /* JADX WARN: Type inference failed for: r2v64, types: [int] */
    /* JADX WARN: Type inference failed for: r2v69, types: [int] */
    /* JADX WARN: Type inference failed for: r2v77, types: [int] */
    /* JADX WARN: Type inference failed for: r2v79, types: [int] */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    public int hashCode() {
        boolean z = this.isSameLayer;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.videoPlayerId;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        Position position = this.position;
        int iHashCode2 = (iHashCode + (position != null ? position.hashCode() : 0)) * 31;
        Style style = this.style;
        int iHashCode3 = (iHashCode2 + (style != null ? style.hashCode() : 0)) * 31;
        String str2 = this.src;
        int iHashCode4 = str2 != null ? str2.hashCode() : 0;
        long j = this.duration;
        int i2 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        boolean z2 = this.autoplay;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (i2 + r2) * 31;
        boolean z3 = this.loop;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        boolean z4 = this.muted;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int iFloatToIntBits = (((i4 + r4) * 31) + Float.floatToIntBits(this.initialTime)) * 31;
        String str3 = this.poster;
        int iHashCode5 = (iFloatToIntBits + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z5 = this.controls;
        ?? r5 = z5;
        if (z5) {
            r5 = 1;
        }
        int i5 = (iHashCode6 + r5) * 31;
        boolean z6 = this.showProgress;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i6 = (i5 + r6) * 31;
        boolean z7 = this.showFullscreenBtn;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i7 = (i6 + r7) * 31;
        boolean z8 = this.showPlayBtn;
        ?? r8 = z8;
        if (z8) {
            r8 = 1;
        }
        int i8 = (i7 + r8) * 31;
        boolean z9 = this.showCenterPlayBtn;
        ?? r9 = z9;
        if (z9) {
            r9 = 1;
        }
        int i9 = (i8 + r9) * 31;
        boolean z10 = this.showMuteBtn;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (i9 + r10) * 31;
        boolean z11 = this.showBottomProgress;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.showCastingButton;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (i11 + r12) * 31;
        boolean z13 = this.showScreenLockButton;
        ?? r13 = z13;
        if (z13) {
            r13 = 1;
        }
        int i13 = (i12 + r13) * 31;
        boolean z14 = this.showSnapshotButton;
        ?? r14 = z14;
        if (z14) {
            r14 = 1;
        }
        int i14 = (i13 + r14) * 31;
        boolean z15 = this.showBackgroundPlaybackButton;
        ?? r15 = z15;
        if (z15) {
            r15 = 1;
        }
        int i15 = (i14 + r15) * 31;
        List<DanmakuItem> list = this.danmuList;
        int iHashCode7 = (i15 + (list != null ? list.hashCode() : 0)) * 31;
        boolean z16 = this.danmuBtn;
        ?? r16 = z16;
        if (z16) {
            r16 = 1;
        }
        int i16 = (iHashCode7 + r16) * 31;
        boolean z17 = this.enableDanmu;
        ?? r17 = z17;
        if (z17) {
            r17 = 1;
        }
        int i17 = (i16 + r17) * 31;
        boolean z18 = this.enableProgressGesture;
        ?? r18 = z18;
        if (z18) {
            r18 = 1;
        }
        int i18 = (i17 + r18) * 31;
        boolean z19 = this.enablePlayGesture;
        ?? r19 = z19;
        if (z19) {
            r19 = 1;
        }
        int i19 = (i18 + r19) * 31;
        boolean z20 = this.vslideGesture;
        ?? r20 = z20;
        if (z20) {
            r20 = 1;
        }
        int i20 = (i19 + r20) * 31;
        boolean z21 = this.vslideGestureInFullscreen;
        ?? r21 = z21;
        if (z21) {
            r21 = 1;
        }
        int i21 = (i20 + r21) * 31;
        Integer num = this.direction;
        int iHashCode8 = (i21 + (num != null ? num.hashCode() : 0)) * 31;
        boolean z22 = this.enableAutoRotation;
        ?? r22 = z22;
        if (z22) {
            r22 = 1;
        }
        int i22 = (iHashCode8 + r22) * 31;
        String str5 = this.playBtnPosition;
        int iHashCode9 = (i22 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.objectFit;
        int iHashCode10 = (iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z23 = this.autoPauseIfNavigate;
        ?? r23 = z23;
        if (z23) {
            r23 = 1;
        }
        int i23 = (iHashCode10 + r23) * 31;
        boolean z24 = this.autoPauseIfOpenNative;
        ?? r24 = z24;
        if (z24) {
            r24 = 1;
        }
        int i24 = (i23 + r24) * 31;
        List<String> list2 = this.pictureInPictureMode;
        int iHashCode11 = (i24 + (list2 != null ? list2.hashCode() : 0)) * 31;
        boolean z25 = this.pictureInPictureShowProgress;
        int i25 = (iHashCode11 + (z25 ? 1 : z25)) * 31;
        String str7 = this.pictureInPictureInitPosition;
        int iHashCode12 = (i25 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.backgroundPoster;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        DecoderType decoderType = this.decoderType;
        return iHashCode13 + (decoderType != null ? decoderType.hashCode() : 0);
    }

    public final boolean isPopMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("pop")) : null), (Object) true);
    }

    public final boolean isPushMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("push")) : null), (Object) true);
    }

    public final boolean isSameLayer() {
        return this.isSameLayer;
    }

    public final void mergeOptions(PlayerOptions patchOptions, List<String> keys, Function2<? super String, Object, Unit> onValueChanged, Function2<? super Integer, ? super PlayerOptions, Unit> onComplete) throws IllegalAccessException {
        List<Field> list;
        Field it;
        Intrinsics.checkParameterIsNotNull(patchOptions, "patchOptions");
        Intrinsics.checkParameterIsNotNull(onValueChanged, "onValueChanged");
        if (patchOptions.src.length() > 0 && (!Intrinsics.areEqual(patchOptions.src, this.src))) {
            float f = this.initialTime;
            if (f > 0) {
                patchOptions.initialTime = f;
            }
        }
        if (keys == null || keys.isEmpty()) {
            Field[] declaredFields = PlayerOptions.class.getDeclaredFields();
            Intrinsics.checkExpressionValueIsNotNull(declaredFields, "PlayerOptions::class.java.declaredFields");
            list = ArraysKt.toList(declaredFields);
        } else {
            list = new ArrayList();
            for (String str : keys) {
                Field[] declaredFields2 = PlayerOptions.class.getDeclaredFields();
                Intrinsics.checkExpressionValueIsNotNull(declaredFields2, "PlayerOptions::class.java.declaredFields");
                int length = declaredFields2.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        it = null;
                        break;
                    }
                    it = declaredFields2[i];
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (Intrinsics.areEqual(it.getName(), str)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (it != null) {
                    list.add(it);
                }
            }
        }
        int i2 = 0;
        for (Field field : list) {
            Intrinsics.checkExpressionValueIsNotNull(field, "field");
            if (!Modifier.isFinal(field.getModifiers())) {
                field.setAccessible(true);
                Object obj = field.get(patchOptions);
                Object obj2 = field.get(this);
                if ((Intrinsics.areEqual(field.getName(), "direction") && (!Intrinsics.areEqual(obj, obj2))) || ((Intrinsics.areEqual(field.getName(), "initialTime") && obj != null) || (obj != null && !obj.equals(obj2)))) {
                    field.set(this, obj);
                    String name = field.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "field.name");
                    onValueChanged.invoke(name, obj);
                    i2++;
                }
                field.setAccessible(false);
            }
        }
        if (onComplete != null) {
            onComplete.invoke(Integer.valueOf(i2), this);
        }
    }

    public final void setAutoPauseIfNavigate(boolean z) {
        this.autoPauseIfNavigate = z;
    }

    public final void setAutoPauseIfOpenNative(boolean z) {
        this.autoPauseIfOpenNative = z;
    }

    public final void setAutoplay(boolean z) {
        this.autoplay = z;
    }

    public final void setBackgroundPoster(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.backgroundPoster = str;
    }

    public final void setControls(boolean z) {
        this.controls = z;
    }

    public final void setDanmuBtn(boolean z) {
        this.danmuBtn = z;
    }

    public final void setDanmuList(List<DanmakuItem> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.danmuList = list;
    }

    public final void setDecoderType(DecoderType decoderType) {
        Intrinsics.checkParameterIsNotNull(decoderType, "<set-?>");
        this.decoderType = decoderType;
    }

    public final void setDirection(Integer num) {
        this.direction = num;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEnableAutoRotation(boolean z) {
        this.enableAutoRotation = z;
    }

    public final void setEnableDanmu(boolean z) {
        this.enableDanmu = z;
    }

    public final void setEnablePlayGesture(boolean z) {
        this.enablePlayGesture = z;
    }

    public final void setEnableProgressGesture(boolean z) {
        this.enableProgressGesture = z;
    }

    public final void setInitialTime(float f) {
        this.initialTime = f;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
    }

    public final void setObjectFit(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.objectFit = str;
    }

    public final void setPictureInPictureInitPosition(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.pictureInPictureInitPosition = str;
    }

    public final void setPictureInPictureMode(List<String> list) {
        this.pictureInPictureMode = list;
    }

    public final void setPictureInPictureShowProgress(boolean z) {
        this.pictureInPictureShowProgress = z;
    }

    public final void setPlayBtnPosition(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.playBtnPosition = str;
    }

    public final void setPosition(Position position) {
        this.position = position;
    }

    public final void setPoster(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.poster = str;
    }

    public final void setSameLayer(boolean z) {
        this.isSameLayer = z;
    }

    public final void setShowBackgroundPlaybackButton(boolean z) {
        this.showBackgroundPlaybackButton = z;
    }

    public final void setShowBottomProgress(boolean z) {
        this.showBottomProgress = z;
    }

    public final void setShowCastingButton(boolean z) {
        this.showCastingButton = z;
    }

    public final void setShowCenterPlayBtn(boolean z) {
        this.showCenterPlayBtn = z;
    }

    public final void setShowFullscreenBtn(boolean z) {
        this.showFullscreenBtn = z;
    }

    public final void setShowMuteBtn(boolean z) {
        this.showMuteBtn = z;
    }

    public final void setShowPlayBtn(boolean z) {
        this.showPlayBtn = z;
    }

    public final void setShowProgress(boolean z) {
        this.showProgress = z;
    }

    public final void setShowScreenLockButton(boolean z) {
        this.showScreenLockButton = z;
    }

    public final void setShowSnapshotButton(boolean z) {
        this.showSnapshotButton = z;
    }

    public final void setSrc(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.src = str;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setTitle(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoPlayerId(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.videoPlayerId = str;
    }

    public final void setVslideGesture(boolean z) {
        this.vslideGesture = z;
    }

    public final void setVslideGestureInFullscreen(boolean z) {
        this.vslideGestureInFullscreen = z;
    }

    public String toString() {
        return "PlayerOptions(isSameLayer=" + this.isSameLayer + ", videoPlayerId=" + this.videoPlayerId + ", position=" + this.position + ", style=" + this.style + ", src=" + this.src + ", duration=" + this.duration + ", autoplay=" + this.autoplay + ", loop=" + this.loop + ", muted=" + this.muted + ", initialTime=" + this.initialTime + ", poster=" + this.poster + ", title=" + this.title + ", controls=" + this.controls + ", showProgress=" + this.showProgress + ", showFullscreenBtn=" + this.showFullscreenBtn + ", showPlayBtn=" + this.showPlayBtn + ", showCenterPlayBtn=" + this.showCenterPlayBtn + ", showMuteBtn=" + this.showMuteBtn + ", showBottomProgress=" + this.showBottomProgress + ", showCastingButton=" + this.showCastingButton + ", showScreenLockButton=" + this.showScreenLockButton + ", showSnapshotButton=" + this.showSnapshotButton + ", showBackgroundPlaybackButton=" + this.showBackgroundPlaybackButton + ", danmuList=" + this.danmuList + ", danmuBtn=" + this.danmuBtn + ", enableDanmu=" + this.enableDanmu + ", enableProgressGesture=" + this.enableProgressGesture + ", enablePlayGesture=" + this.enablePlayGesture + ", vslideGesture=" + this.vslideGesture + ", vslideGestureInFullscreen=" + this.vslideGestureInFullscreen + ", direction=" + this.direction + ", enableAutoRotation=" + this.enableAutoRotation + ", playBtnPosition=" + this.playBtnPosition + ", objectFit=" + this.objectFit + ", autoPauseIfNavigate=" + this.autoPauseIfNavigate + ", autoPauseIfOpenNative=" + this.autoPauseIfOpenNative + ", pictureInPictureMode=" + this.pictureInPictureMode + ", pictureInPictureShowProgress=" + this.pictureInPictureShowProgress + ", pictureInPictureInitPosition=" + this.pictureInPictureInitPosition + ", backgroundPoster=" + this.backgroundPoster + ", decoderType=" + this.decoderType + ")";
    }

    public /* synthetic */ PlayerOptions(boolean z, String str, Position position, Style style, String str2, long j, boolean z2, boolean z3, boolean z4, float f, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, List list, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, Integer num, boolean z22, String str5, String str6, boolean z23, boolean z24, List list2, boolean z25, String str7, String str8, DecoderType decoderType, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, str, position, style, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? 0.0f : f, (i & 1024) != 0 ? "" : str3, (i & 2048) != 0 ? "" : str4, (i & 4096) != 0 ? true : z5, (i & 8192) != 0 ? true : z6, (i & 16384) != 0 ? true : z7, (32768 & i) != 0 ? true : z8, (65536 & i) != 0 ? true : z9, (131072 & i) != 0 ? false : z10, (262144 & i) != 0 ? true : z11, (524288 & i) != 0 ? false : z12, (1048576 & i) != 0 ? false : z13, (2097152 & i) != 0 ? false : z14, (4194304 & i) != 0 ? true : z15, (8388608 & i) != 0 ? CollectionsKt.emptyList() : list, (16777216 & i) != 0 ? false : z16, (33554432 & i) != 0 ? false : z17, (67108864 & i) != 0 ? true : z18, (134217728 & i) != 0 ? false : z19, (268435456 & i) != 0 ? false : z20, (536870912 & i) != 0 ? true : z21, (1073741824 & i) != 0 ? null : num, (i & Integer.MIN_VALUE) != 0 ? false : z22, (i2 & 1) != 0 ? PlayBtnPosition.BOTTOM.getValue() : str5, (i2 & 2) != 0 ? ObjectFit.CONTAIN.getValue() : str6, (i2 & 4) != 0 ? true : z23, (i2 & 8) != 0 ? true : z24, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? false : z25, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? DecoderType.MEDIA_PLAYER : decoderType);
    }

    public final String getBackgroundPoster(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return resolveLocalImagePath(host, this.backgroundPoster);
    }

    public final String getPoster(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        return resolveLocalImagePath(host, this.poster);
    }
}
