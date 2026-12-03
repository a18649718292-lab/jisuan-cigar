package com.finogeeks.mop.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.google.gson.Gson;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.network.ai.g0;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import com.umeng.analytics.pro.bt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BluetoothPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000÷\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\b*\u0005u©\u0001¯\u0001\b\u0007\u0018\u00002\u00020\u0001:\u0002µ\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ/\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010!J'\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010&J;\u0010*\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u00072\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010'2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b,\u0010\u001eJ\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b-\u0010\u001eJ\u0019\u0010.\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u0010!J\u001f\u00101\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b1\u0010\u001eJ'\u00102\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u00103J/\u00104\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u0010\u0015J\u0017\u00105\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b5\u0010/J7\u00107\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0'H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010!J\u001f\u0010;\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010\u001eJ\u001f\u0010<\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b<\u0010\u001eJ\u001f\u0010=\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b=\u0010\u001eJ\u000f\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010>\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010\u001eJ\u0017\u0010@\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b@\u0010/J\u0017\u0010A\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010/J\u001f\u0010B\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bB\u0010\u001eJ#\u0010E\u001a\u0004\u0018\u00010D2\b\u0010C\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bG\u0010\u001eJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bH\u0010\u001eJ\u001d\u0010K\u001a\u00020\n2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\n2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bM\u0010LJ\u001d\u0010O\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u0010¢\u0006\u0004\bO\u0010PJ)\u0010Q\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bQ\u00103J)\u0010S\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010R\u001a\u00020\u0016H\u0003¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bU\u0010\u001eJ=\u0010X\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\n0VH\u0002¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bZ\u0010\u001eJ'\u0010[\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b]\u0010\u001eJ'\u0010^\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b^\u0010\\J\u0019\u0010_\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b_\u0010/J\u0019\u0010`\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b`\u0010/J\u0019\u0010a\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\ba\u0010/J)\u0010b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010R\u001a\u00020\u0016H\u0003¢\u0006\u0004\bb\u0010TJ\u001f\u0010c\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bc\u0010\u001eJ\u0013\u0010e\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\bg\u0010fJ\u0013\u0010h\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\bh\u0010fJ\u0013\u0010i\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\bi\u0010fJ\u0013\u0010j\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\bj\u0010fJ\u0013\u0010k\u001a\u00020$*\u00020dH\u0002¢\u0006\u0004\bk\u0010fR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u001c\u0010z\u001a\b\u0012\u0004\u0012\u00020y0x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R!\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020~0|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\"\u0010\u0083\u0001\u001a\r \u0082\u0001*\u0005\u0018\u00010\u0081\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R%\u0010\u0087\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R$\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020}0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R$\u0010\u008d\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020}0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0088\u0001R%\u0010\u008f\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u008e\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0088\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0093\u0001R\u0018\u0010\u0094\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010tR\u0018\u0010\u0095\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010tR\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010{R(\u0010\u009e\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020$\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001e\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020~0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010rR\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R$\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010\u0088\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010°\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001e\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020~0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010rR\u001b\u0010³\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¢\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010¥\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/finogeeks/mop/bluetooth/BluetoothPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "", "onCreate", "()V", "onDestroy", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "addBLEPeripheralService", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "type", "bluetoothDeviceTypeDesc", "(I)Ljava/lang/String;", "state", "bondStateDesc", "", "checkBeforeExecute", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)Z", "Lkotlin/Function0;", "onAllow", "onDisallow", "checkBluetoothScopeAllowed", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Z", "closeBLEConnection", "closeBLEPeripheralServer", "closeBluetoothAdapter", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "connectionStateDesc", "createBLEConnection", "createBLEPeripheralServer", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "dispatchEvent", "doCreateBLEPeripheralServer", "onOpen", "doOpenBluetoothAdapter", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function0;)V", "status", "gattStatusDesc", "getBLEDeviceCharacteristics", "getBLEDeviceRSSI", "getBLEDeviceServices", "getBeacons", "()Lorg/json/JSONObject;", "getBluetoothAdapterState", "getBluetoothDevices", "getConnectedBluetoothDevices", g0.g, "Landroid/bluetooth/BluetoothDevice;", "getDevice", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)Landroid/bluetooth/BluetoothDevice;", "makeBluetoothPair", "notifyBLECharacteristicValueChange", "available", "discovering", "onBeaconServiceChanged", "(ZZ)V", "onBluetoothAdapterStateChange", "params", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "openBluetoothAdapter", "retryTimes", "readBLECharacteristicValue", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;I)V", "removeBLEPeripheralService", "Lkotlin/Function1;", "requestCallback", "requestBluetoothScopePermission", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function1;)V", "setBLEMTU", "startBLEPeripheralAdvertising", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "startBeaconDiscovery", "startBluetoothDevicesDiscovery", "stopBLEPeripheralAdvertising", "stopBeaconDiscovery", "stopBluetoothDevicesDiscovery", "writeBLECharacteristicValue", "writeBLEPeripheralCharacteristicValue", "Landroid/bluetooth/BluetoothGattCharacteristic;", "supportsIndicate", "(Landroid/bluetooth/BluetoothGattCharacteristic;)Z", "supportsNotify", "supportsRead", "supportsWrite", "supportsWriteDefault", "supportsWriteNoResponse", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Ljava/util/LinkedList;", "Landroid/bluetooth/le/AdvertiseCallback;", "advertiseCallbackList", "Ljava/util/LinkedList;", "allowDuplicatesKey", "Z", "com/finogeeks/mop/bluetooth/BluetoothPlugin$beaconReceiver$1", "beaconReceiver", "Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$beaconReceiver$1;", "", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Beacon;", "beacons", "Ljava/util/List;", "Ljava/util/HashMap;", "Landroid/bluetooth/BluetoothGatt;", "Ljava/lang/Runnable;", "bleConnectionTimeoutWatchDogs", "Ljava/util/HashMap;", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "", "Landroid/bluetooth/BluetoothGattServer;", "bluetoothGattServers", "Ljava/util/Map;", "bluetoothGatts", "Landroid/bluetooth/BluetoothManager;", "bluetoothManager", "Landroid/bluetooth/BluetoothManager;", "connectedBluetoothGatts", "Lcom/finogeeks/mop/bluetooth/Device;", "foundDevices", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isInit", "isScanning", "lastAvailable", "Ljava/lang/Boolean;", "lastDiscovering", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "noInitCheckApiList", "Lkotlin/Pair;", "pendingOpenBluetoothAdapterPair", "Lkotlin/Pair;", "readBLECharacteristicTaskList", "readBLECharacteristicValueCallback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "readRemoteRssiCallbacks", "readingCharacteristicTask", "Ljava/lang/Runnable;", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Region;", AgConnectInfo.AgConnectKey.REGION, "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Region;", "com/finogeeks/mop/bluetooth/BluetoothPlugin$scanCallback$1", "scanCallback", "Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$scanCallback$1;", "", "searchDevices", "Ljava/util/Set;", "com/finogeeks/mop/bluetooth/BluetoothPlugin$stateReceiver$1", "stateReceiver", "Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$stateReceiver$1;", "writeBLECharacteristicTaskList", "writeBLECharacteristicValueCallback", "writingCharacteristicTask", "Companion", "bluetooth_release"}, k = 1, mv = {1, 4, 0})
public final class BluetoothPlugin extends AppletApi {
    private static final a.C0218a H;
    private static final a.C0218a I;
    private static final a.C0218a J;
    private static final a.C0218a K;
    private static final a.C0218a L;
    private static final a.C0218a M;
    private static final a.C0218a N;
    private static final a.C0218a O;
    private static final a.C0218a P;
    private static final a.C0218a Q;
    private static final a.C0218a R;
    private static final a.C0218a S;
    private static final a.C0218a T;
    private static final a.C0218a U;
    private static final a.C0218a V;
    private static final a.C0218a W;
    private static final a.C0218a X;
    private final LinkedList<AdvertiseCallback> A;
    private final List<String> B;
    private Pair<String, Boolean> C;
    private List<? extends com.finogeeks.mop.externallib.altbeacon.beacon.c> D;
    private com.finogeeks.mop.externallib.altbeacon.beacon.l E;
    private final Host F;
    private final FragmentActivity a;
    private final Gson b;
    private final BluetoothAdapter c;
    private final BluetoothManager d;
    private boolean e;
    private boolean f;
    private final Map<String, BluetoothGattServer> g;
    private final Map<String, BluetoothGatt> h;
    private final Map<String, BluetoothGatt> i;
    private final Map<String, ICallback> j;
    private final z k;
    private final c l;
    private final Handler m;
    private final HashMap<BluetoothGatt, Runnable> n;
    private ICallback o;
    private LinkedList<Runnable> p;
    private Runnable q;
    private ICallback r;
    private LinkedList<Runnable> s;
    private Runnable t;
    private Boolean u;
    private Boolean v;
    private final Map<String, Device> w;
    private final Set<String> x;
    private boolean y;
    private final t z;
    public static final a Y = new a(null);
    private static final a.C0218a G = new a.C0218a(0, "", "正常");

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001_B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0011\u0010\u001d\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u0011\u0010\u001f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0011\u0010!\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\tR\u0011\u0010#\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR\u0011\u0010%\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u0011\u0010'\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u0011\u0010)\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0011\u0010+\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0011\u0010-\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u0011\u0010/\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\tR\u0011\u00101\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u0011\u00103\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\tR\u0011\u00105\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\tR\u0011\u00107\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\tR\u000e\u00109\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020SX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$Companion;", "", "()V", "ACTION_BEACON_UPDATE", "", "ADD_BLE_PERIPHERAL_SERVICE", "B_ERR_ALREADY_START", "Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$Companion$Err;", "getB_ERR_ALREADY_START", "()Lcom/finogeeks/mop/bluetooth/BluetoothPlugin$Companion$Err;", "B_ERR_INVALID_DATA", "getB_ERR_INVALID_DATA", "B_ERR_LOCATION_UNAVAILABLE", "getB_ERR_LOCATION_UNAVAILABLE", "B_ERR_NOT_START", "getB_ERR_NOT_START", "B_ERR_SERVICE_UNAVAILABLE", "getB_ERR_SERVICE_UNAVAILABLE", "B_ERR_SYS_ERR", "getB_ERR_SYS_ERR", "B_ERR_UNSUPPORT", "getB_ERR_UNSUPPORT", "CLOSE_BLE_CONNECTION", "CLOSE_BLE_PERIPHERAL_SERVER", "CLOSE_BLUETOOTH_ADAPTER", "CREATE_BLE_CONNECTION", "CREATE_BLE_PERIPHERAL_SERVER", "ERR_ALREADY_CONNET", "getERR_ALREADY_CONNET", "ERR_AUTH_DENY", "getERR_AUTH_DENY", "ERR_CONNECTION_FAIL", "getERR_CONNECTION_FAIL", "ERR_INVALID_DATA", "getERR_INVALID_DATA", "ERR_NOT_AVAILABLE", "getERR_NOT_AVAILABLE", "ERR_NOT_INIT", "getERR_NOT_INIT", "ERR_NO_CHARACTERISTIC", "getERR_NO_CHARACTERISTIC", "ERR_NO_CONNECTION", "getERR_NO_CONNECTION", "ERR_NO_DEVICE", "getERR_NO_DEVICE", "ERR_NO_SERVICE", "getERR_NO_SERVICE", "ERR_OK", "getERR_OK", "ERR_OPERATE_TIME_OUT", "getERR_OPERATE_TIME_OUT", "ERR_PROPERTY_NOT_SUPPORT", "getERR_PROPERTY_NOT_SUPPORT", "ERR_SYSTEM_ERROR", "getERR_SYSTEM_ERROR", "ERR_SYSTEM_NOT_SUPPORT", "getERR_SYSTEM_NOT_SUPPORT", "GET_BEACONS", "GET_BLE_DEVICE_CHARACTERISTICS", "GET_BLE_DEVICE_RSSI", "GET_BLE_DEVICE_SERVICES", "GET_BLUETOOTH_ADAPTER_STATE", "GET_BLUETOOTH_DEVICES", "GET_CONNECTED_BLUETOOTH_DEVICES", "MAKE_BLUETOOTH_PAIR", "NOTIFY_BLE_CHARACTERISTIC_VALUE_CHANGE", "ON_BEACON_SERVICE_CHANGE", "ON_BEACON_UPDATE", "ON_BLE_CHARACTERISTIC_VALUE_CHANGE", "ON_BLE_CONNECTION_STATE_CHANGE", "ON_BLE_PERIPHERAL_CONNECTION_STATE_CHANGED", "ON_BLUETOOTH_ADAPTER_STATE_CHANGE", "ON_BLUETOOTH_DEVICE_FOUND", "ON_CHARACTERISTIC_READ_REQUEST", "ON_CHARACTERISTIC_SUBSCRIBED", "ON_CHARACTERISTIC_UNSUBSCRIBED", "ON_CHARACTERISTIC_WRITE_REQUEST", "OPEN_BLUETOOTH_ADAPTER", "READ_BLE_CHARACTERISTIC_VALUE", "READ_WRITE_TIME_DELAY", "", "REMOVE_BLE_PERIPHERAL_SERVICE", "REQUEST_ENABLE_BT", "", "RETRY_TIMES_MAX", "SET_BLE_MTU", "START_BEACON_DISCOVERY", "START_BLE_PERIPHERAL_ADVERTISING", "START_BLUETOOTH_DEVICES_DISCOVERY", "STOP_BEACON_DISCOVERY", "STOP_BLE_PERIPHERAL_ADVERTISING", "STOP_BLUETOOTH_DEVICES_DISCOVERY", "TAG", "WRITE_BLE_CHARACTERISTIC_VALUE", "WRITE_BLE_PERIPHERAL_CHARACTERISTIC_VALUE", "Err", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
    public static final class a {

        /* JADX INFO: renamed from: com.finogeeks.mop.bluetooth.BluetoothPlugin$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        public static final class C0218a {
            private final int a;
            private final String b;
            private final String c;

            public C0218a(int i, String errMsg, String desc) {
                Intrinsics.checkParameterIsNotNull(errMsg, "errMsg");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.a = i;
                this.b = errMsg;
                this.c = desc;
            }

            public final JSONObject a() {
                return new JSONObject().put("errCode", this.a).put("errMsg", this.b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0218a)) {
                    return false;
                }
                C0218a c0218a = (C0218a) obj;
                return this.a == c0218a.a && Intrinsics.areEqual(this.b, c0218a.b) && Intrinsics.areEqual(this.c, c0218a.c);
            }

            public int hashCode() {
                int i = this.a * 31;
                String str = this.b;
                int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.c;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Err(errCode=" + this.a + ", errMsg=" + this.b + ", desc=" + this.c + ")";
            }

            public final JSONObject a(String extraErrMessage) throws JSONException {
                Intrinsics.checkParameterIsNotNull(extraErrMessage, "extraErrMessage");
                JSONObject jSONObjectPut = new JSONObject().put("errCode", this.a).put("errMsg", this.b + ',' + extraErrMessage);
                Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"errCod…essage\"\n                )");
                return jSONObjectPut;
            }
        }

        private a() {
        }

        public final C0218a a() {
            return BluetoothPlugin.T;
        }

        public final C0218a b() {
            return BluetoothPlugin.W;
        }

        public final C0218a c() {
            return BluetoothPlugin.H;
        }

        public final C0218a d() {
            return BluetoothPlugin.K;
        }

        public final C0218a e() {
            return BluetoothPlugin.R;
        }

        public final C0218a f() {
            return BluetoothPlugin.J;
        }

        public final C0218a g() {
            return BluetoothPlugin.G;
        }

        public final C0218a h() {
            return BluetoothPlugin.Q;
        }

        public final C0218a i() {
            return BluetoothPlugin.P;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class a0 implements Runnable {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ int d;

        a0(JSONObject jSONObject, ICallback iCallback, int i) {
            this.b = jSONObject;
            this.c = iCallback;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BluetoothPlugin.this.b(this.b, this.c, this.d + 1);
            BluetoothPlugin.this.t = null;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class b extends Lambda implements Function2<Boolean, Integer, Integer> {
        public static final b a = new b();

        b() {
            super(2);
        }

        public final int a(Boolean bool, int i) {
            if (Intrinsics.areEqual((Object) bool, (Object) true)) {
                return i;
            }
            return 0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Boolean bool, Integer num) {
            return Integer.valueOf(a(bool, num.intValue()));
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    public static final class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(intent, "intent");
            String action = intent.getAction();
            if (action != null && action.hashCode() == -556170533 && action.equals("ACTION_BEACON_UPDATE")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("beacons");
                Log.d("BluetoothPlugin", "ACTION_BEACON_UPDATE:" + parcelableArrayListExtra);
                BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
                if (parcelableArrayListExtra == null) {
                    Intrinsics.throwNpe();
                }
                bluetoothPlugin.D = parcelableArrayListExtra;
                BluetoothPlugin bluetoothPlugin2 = BluetoothPlugin.this;
                bluetoothPlugin2.a("onBeaconUpdate", bluetoothPlugin2.j());
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class d extends Lambda implements Function1<Boolean, Unit> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public final void a(boolean z) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"connectDevice", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ BluetoothDevice d;
        final /* synthetic */ g e;
        final /* synthetic */ ICallback f;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class a implements Runnable {
            final /* synthetic */ BluetoothGatt b;

            a(BluetoothGatt bluetoothGatt) {
                this.b = bluetoothGatt;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Log.e("BluetoothPlugin", "createBLEConnection timeout deviceId:" + e.this.b + ";gatt:" + this.b.hashCode() + ";connected:" + BluetoothPlugin.this.i.containsKey(e.this.b) + ";timeout:" + e.this.c + "ms");
                this.b.disconnect();
                this.b.close();
                if (((BluetoothGatt) BluetoothPlugin.this.h.get(e.this.b)) == this.b) {
                    BluetoothPlugin.this.h.remove(e.this.b);
                }
                if (((BluetoothGatt) BluetoothPlugin.this.i.get(e.this.b)) == this.b) {
                    BluetoothPlugin.this.i.remove(e.this.b);
                }
                Log.d("BluetoothPlugin", "createBLEConnection bluetoothGatts.REMOVED!!!");
                BluetoothPlugin.this.n.remove(this.b);
                e.this.f.onFail(BluetoothPlugin.Y.h().a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, long j, BluetoothDevice bluetoothDevice, g gVar, ICallback iCallback) {
            super(0);
            this.b = str;
            this.c = j;
            this.d = bluetoothDevice;
            this.e = gVar;
            this.f = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BluetoothGatt bluetoothGatt;
            Log.d("BluetoothPlugin", "connectDevice start deviceId:" + this.b + ";autoConnect:false;transport:LE;timeout:" + this.c + "ms;isScanning:" + BluetoothPlugin.this.f);
            try {
                bluetoothGatt = this.d.connectGatt(BluetoothPlugin.this.getContext(), false, this.e, 2);
            } catch (Exception e) {
                Log.w("BluetoothPlugin", "LE transport failed, trying auto transport", e);
                bluetoothGatt = this.d.connectGatt(BluetoothPlugin.this.getContext(), false, this.e);
            }
            Log.d("BluetoothPlugin", "createBLEConnection new bluetoothGatt:" + bluetoothGatt.hashCode());
            if (this.c > 0) {
                a aVar = new a(bluetoothGatt);
                BluetoothPlugin.this.m.postDelayed(aVar, this.c);
                HashMap map = BluetoothPlugin.this.n;
                Intrinsics.checkExpressionValueIsNotNull(bluetoothGatt, "bluetoothGatt");
                map.put(bluetoothGatt, aVar);
            }
            Map map2 = BluetoothPlugin.this.h;
            String deviceId = this.b;
            Intrinsics.checkExpressionValueIsNotNull(deviceId, "deviceId");
            Intrinsics.checkExpressionValueIsNotNull(bluetoothGatt, "bluetoothGatt");
            map2.put(deviceId, bluetoothGatt);
            Log.d("BluetoothPlugin", "createBLEConnection:" + this.b + " bluetoothGatts.keys:[" + CollectionsKt.joinToString$default(BluetoothPlugin.this.h.keySet(), null, null, null, 0, null, null, 63, null) + ']');
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class f implements Runnable {
        final /* synthetic */ e a;

        f(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke2();
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"com/finogeeks/mop/bluetooth/BluetoothPlugin$createBLEConnection$gattCallback$1", "Landroid/bluetooth/BluetoothGattCallback;", "onCharacteristicChanged", "", "gatt", "Landroid/bluetooth/BluetoothGatt;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "onCharacteristicRead", "status", "", "onCharacteristicWrite", "onConnectionStateChange", "newState", "onReadRemoteRssi", "rssi", "onServicesDiscovered", "bluetooth_release"}, k = 1, mv = {1, 1, 16})
    public static final class g extends BluetoothGattCallback {
        final /* synthetic */ String b;
        final /* synthetic */ ICallback c;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class a implements Runnable {
            final /* synthetic */ int b;
            final /* synthetic */ BluetoothGatt c;
            final /* synthetic */ BluetoothGattCharacteristic d;

            a(int i, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                this.b = i;
                this.c = bluetoothGatt;
                this.d = bluetoothGattCharacteristic;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int i = this.b;
                if (i == 0) {
                    ICallback iCallback = BluetoothPlugin.this.o;
                    if (iCallback != null) {
                        iCallback.onSuccess(BluetoothPlugin.Y.g().a());
                    }
                    BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
                    JSONObject jSONObject = new JSONObject();
                    BluetoothDevice device = this.c.getDevice();
                    Intrinsics.checkExpressionValueIsNotNull(device, "gatt.device");
                    JSONObject jSONObjectPut = jSONObject.put("deviceId", device.getAddress());
                    BluetoothGattService service = this.d.getService();
                    Intrinsics.checkExpressionValueIsNotNull(service, "characteristic.service");
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("serviceId", com.finogeeks.mop.bluetooth.a.a(service.getUuid().toString())).put("characteristicId", com.finogeeks.mop.bluetooth.a.a(this.d.getUuid().toString())).put("value", Base64.encodeToString(this.d.getValue(), 2));
                    Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut2, "JSONObject().put(\"device…                        )");
                    bluetoothPlugin.a("onBLECharacteristicValueChange", jSONObjectPut2);
                } else if (i != 257) {
                    ICallback iCallback2 = BluetoothPlugin.this.o;
                    if (iCallback2 != null) {
                        iCallback2.onFail(BluetoothPlugin.Y.i().a());
                    }
                } else {
                    ICallback iCallback3 = BluetoothPlugin.this.o;
                    if (iCallback3 != null) {
                        iCallback3.onFail(BluetoothPlugin.Y.i().a());
                    }
                }
                BluetoothPlugin.this.o = null;
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class b implements Runnable {
            final /* synthetic */ int b;

            b(int i) {
                this.b = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.b;
                if (i == 0) {
                    ICallback iCallback = BluetoothPlugin.this.r;
                    if (iCallback != null) {
                        iCallback.onSuccess(BluetoothPlugin.Y.g().a());
                    }
                } else if (i != 257) {
                    ICallback iCallback2 = BluetoothPlugin.this.r;
                    if (iCallback2 != null) {
                        iCallback2.onFail(BluetoothPlugin.Y.i().a());
                    }
                } else {
                    ICallback iCallback3 = BluetoothPlugin.this.r;
                    if (iCallback3 != null) {
                        iCallback3.onFail(BluetoothPlugin.Y.i().a());
                    }
                }
                BluetoothPlugin.this.r = null;
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class c implements Runnable {
            final /* synthetic */ int b;

            c(int i) {
                this.b = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.b;
                if (i == 133) {
                    Log.e("BluetoothPlugin", "Connection failed with status 133 - possible device not in range or busy");
                    g.this.c.onFail(BluetoothPlugin.Y.d().a());
                } else {
                    if (i == 257) {
                        g.this.c.onFail(BluetoothPlugin.Y.d().a());
                        return;
                    }
                    Log.e("BluetoothPlugin", "Connection failed with unknown status: " + this.b);
                    g.this.c.onFail(BluetoothPlugin.Y.b().a());
                }
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.this.c.onSuccess(BluetoothPlugin.Y.g().a());
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class e extends Lambda implements Function1<BluetoothGattService, String> {
            public static final e a = new e();

            e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(BluetoothGattService it) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                return com.finogeeks.mop.bluetooth.a.a(it.getUuid().toString());
            }
        }

        g(String str, ICallback iCallback) {
            this.b = str;
            this.c = iCallback;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) throws JSONException {
            Intrinsics.checkParameterIsNotNull(gatt, "gatt");
            Intrinsics.checkParameterIsNotNull(characteristic, "characteristic");
            Log.d("BluetoothPlugin", "createBLEConnection onCharacteristicChanged gatt:" + gatt.hashCode());
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            JSONObject jSONObject = new JSONObject();
            BluetoothDevice device = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device, "gatt.device");
            JSONObject jSONObjectPut = jSONObject.put("deviceId", device.getAddress());
            BluetoothGattService service = characteristic.getService();
            Intrinsics.checkExpressionValueIsNotNull(service, "characteristic.service");
            JSONObject jSONObjectPut2 = jSONObjectPut.put("serviceId", com.finogeeks.mop.bluetooth.a.a(service.getUuid().toString())).put("characteristicId", com.finogeeks.mop.bluetooth.a.a(characteristic.getUuid().toString())).put("value", Base64.encodeToString(characteristic.getValue(), 2));
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut2, "JSONObject().put(\"device…c.value, Base64.NO_WRAP))");
            bluetoothPlugin.a("onBLECharacteristicValueChange", jSONObjectPut2);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            Intrinsics.checkParameterIsNotNull(gatt, "gatt");
            Intrinsics.checkParameterIsNotNull(characteristic, "characteristic");
            Log.d("BluetoothPlugin", "onCharacteristicRead status:" + status);
            BluetoothPlugin.this.m.post(new a(status, gatt, characteristic));
            if (!BluetoothPlugin.this.p.isEmpty()) {
                Handler handler = BluetoothPlugin.this.m;
                Runnable runnable = (Runnable) BluetoothPlugin.this.p.remove(0);
                BluetoothPlugin.this.q = runnable;
                handler.postDelayed(runnable, 200L);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            Log.d("BluetoothPlugin", "onCharacteristicWrite status:" + status);
            BluetoothPlugin.this.m.post(new b(status));
            if (!BluetoothPlugin.this.s.isEmpty()) {
                Handler handler = BluetoothPlugin.this.m;
                Runnable runnable = (Runnable) BluetoothPlugin.this.s.remove(0);
                BluetoothPlugin.this.t = runnable;
                handler.postDelayed(runnable, 200L);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) throws JSONException {
            Intrinsics.checkParameterIsNotNull(gatt, "gatt");
            StringBuilder sb = new StringBuilder("onConnectionStateChange deviceId:");
            sb.append(this.b);
            sb.append(";status:");
            sb.append(status);
            sb.append(g4.k);
            sb.append(BluetoothPlugin.this.d(status));
            sb.append(");newState:");
            sb.append(newState);
            sb.append(g4.k);
            sb.append(BluetoothPlugin.this.c(newState));
            sb.append(");gatt:");
            sb.append(gatt.hashCode());
            sb.append(";device:");
            BluetoothDevice device = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device, "gatt.device");
            sb.append(device.getAddress());
            sb.append(";name:");
            BluetoothDevice device2 = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device2, "gatt.device");
            sb.append(device2.getName());
            sb.append(";type:");
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            BluetoothDevice device3 = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device3, "gatt.device");
            sb.append(bluetoothPlugin.a(device3.getType()));
            sb.append(";bondState:");
            BluetoothPlugin bluetoothPlugin2 = BluetoothPlugin.this;
            BluetoothDevice device4 = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device4, "gatt.device");
            sb.append(bluetoothPlugin2.b(device4.getBondState()));
            Log.d("BluetoothPlugin", sb.toString());
            BluetoothPlugin bluetoothPlugin3 = BluetoothPlugin.this;
            JSONObject jSONObject = new JSONObject();
            BluetoothDevice device5 = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device5, "gatt.device");
            JSONObject jSONObjectPut = jSONObject.put("deviceId", device5.getAddress()).put("connected", newState == 2);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"device…State == STATE_CONNECTED)");
            bluetoothPlugin3.a("onBLEConnectionStateChange", jSONObjectPut);
            if (status == 0 && newState == 2) {
                Log.d("BluetoothPlugin", "onConnectionStateChange discoverServices(start) deviceId:" + this.b + ";result:" + gatt.discoverServices() + ";gatt:" + gatt.hashCode());
                Map map = BluetoothPlugin.this.i;
                String deviceId = this.b;
                Intrinsics.checkExpressionValueIsNotNull(deviceId, "deviceId");
                map.put(deviceId, gatt);
                Runnable runnable = (Runnable) BluetoothPlugin.this.n.remove(gatt);
                if (runnable != null) {
                    BluetoothPlugin.this.m.removeCallbacks(runnable);
                }
            } else if (((BluetoothGatt) BluetoothPlugin.this.i.get(this.b)) == gatt) {
                BluetoothPlugin.this.i.remove(this.b);
            }
            if (status != 0) {
                Runnable runnable2 = (Runnable) BluetoothPlugin.this.n.remove(gatt);
                if (runnable2 != null) {
                    BluetoothPlugin.this.m.removeCallbacks(runnable2);
                }
                if (((BluetoothGatt) BluetoothPlugin.this.h.get(this.b)) == gatt) {
                    BluetoothPlugin.this.h.remove(this.b);
                }
                if (((BluetoothGatt) BluetoothPlugin.this.i.get(this.b)) == gatt) {
                    BluetoothPlugin.this.i.remove(this.b);
                }
                try {
                    gatt.disconnect();
                } catch (Exception unused) {
                }
                try {
                    gatt.close();
                } catch (Exception unused2) {
                }
                BluetoothPlugin.this.a.runOnUiThread(new c(status));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
            Intrinsics.checkParameterIsNotNull(gatt, "gatt");
            Log.d("BluetoothPlugin", "createBLEConnection onReadRemoteRssi gatt:" + gatt.hashCode());
            Map map = BluetoothPlugin.this.j;
            BluetoothDevice device = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device, "gatt.device");
            ICallback iCallback = (ICallback) map.get(device.getAddress());
            StringBuilder sb = new StringBuilder("onReadRemoteRssi:");
            BluetoothDevice device2 = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device2, "gatt.device");
            sb.append(device2.getAddress());
            sb.append(',');
            sb.append(rssi);
            Log.d("BluetoothPlugin", sb.toString());
            if (iCallback != null) {
                iCallback.onSuccess(new JSONObject().put("RSSI", rssi));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt gatt, int status) {
            Intrinsics.checkParameterIsNotNull(gatt, "gatt");
            Log.d("BluetoothPlugin", "createBLEConnection onServicesDiscovered gatt:" + gatt.hashCode());
            List<BluetoothGattService> services = gatt.getServices();
            String strJoinToString$default = services != null ? CollectionsKt.joinToString$default(services, null, null, null, 0, null, e.a, 31, null) : null;
            StringBuilder sb = new StringBuilder("onServicesDiscovered deviceId:");
            BluetoothDevice device = gatt.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device, "gatt.device");
            sb.append(device.getAddress());
            sb.append(";status:");
            sb.append(status);
            sb.append(g4.k);
            sb.append(BluetoothPlugin.this.d(status));
            sb.append(");serviceCount:");
            List<BluetoothGattService> services2 = gatt.getServices();
            sb.append(services2 != null ? services2.size() : 0);
            sb.append(";services:");
            sb.append(strJoinToString$default);
            Log.d("BluetoothPlugin", sb.toString());
            BluetoothPlugin.this.a.runOnUiThread(new d());
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ICallback iCallback) {
            super(0);
            this.b = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BluetoothPlugin.this.c == null || !BluetoothPlugin.this.c.isEnabled()) {
                this.b.onFail(BluetoothPlugin.Y.f().a());
            } else {
                BluetoothPlugin.this.b(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ JSONObject c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.b = str;
            this.c = jSONObject;
            this.d = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BluetoothPlugin.this.b(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class j extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ICallback iCallback, String str) {
            super(1);
            this.a = iCallback;
            this.b = str;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            CallbackHandlerKt.unauthorized(this.a, this.b, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(ICallback iCallback, String str) {
            super(0);
            this.a = iCallback;
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CallbackHandlerKt.disableAuthorized(this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException {
            BluetoothPlugin.this.n(this.b, this.c);
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class m extends Lambda implements Function1<String[], Unit> {
        final /* synthetic */ ICallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ICallback iCallback) {
            super(1);
            this.a = iCallback;
        }

        public final void a(String[] it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.a.onFail(BluetoothPlugin.Y.a().a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(ICallback iCallback) {
            super(0);
            this.a = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onFail(BluetoothPlugin.Y.a().a());
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    public static final class o extends BluetoothGattServerCallback {
        final /* synthetic */ String b;

        o(String str) {
            this.b = str;
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onCharacteristicReadRequest(BluetoothDevice device, int i, int i2, BluetoothGattCharacteristic characteristic) throws JSONException {
            Intrinsics.checkParameterIsNotNull(device, "device");
            Intrinsics.checkParameterIsNotNull(characteristic, "characteristic");
            BluetoothGattServer bluetoothGattServer = (BluetoothGattServer) BluetoothPlugin.this.g.get(this.b);
            if (bluetoothGattServer != null) {
                bluetoothGattServer.sendResponse(device, i, 0, i2, characteristic.getValue());
            }
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            JSONObject jSONObjectPut = new JSONObject().put("serverId", this.b);
            BluetoothGattService service = characteristic.getService();
            Intrinsics.checkExpressionValueIsNotNull(service, "characteristic.service");
            JSONObject jSONObjectPut2 = jSONObjectPut.put("serviceId", com.finogeeks.mop.bluetooth.a.a(service.getUuid().toString())).put("characteristicId", com.finogeeks.mop.bluetooth.a.a(characteristic.getUuid().toString()));
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut2, "JSONObject()\n           …ring().uuidToUpperCase())");
            bluetoothPlugin.a("onCharacteristicReadRequest", jSONObjectPut2);
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onCharacteristicWriteRequest(BluetoothDevice device, int i, BluetoothGattCharacteristic characteristic, boolean z, boolean z2, int i2, byte[] value) throws JSONException {
            BluetoothGattServer bluetoothGattServer;
            Intrinsics.checkParameterIsNotNull(device, "device");
            Intrinsics.checkParameterIsNotNull(characteristic, "characteristic");
            Intrinsics.checkParameterIsNotNull(value, "value");
            if (z2 && (bluetoothGattServer = (BluetoothGattServer) BluetoothPlugin.this.g.get(this.b)) != null) {
                bluetoothGattServer.sendResponse(device, i, 0, i2, value);
            }
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            JSONObject jSONObjectPut = new JSONObject().put("serverId", this.b);
            BluetoothGattService service = characteristic.getService();
            Intrinsics.checkExpressionValueIsNotNull(service, "characteristic.service");
            JSONObject jSONObjectPut2 = jSONObjectPut.put("serviceId", com.finogeeks.mop.bluetooth.a.a(service.getUuid().toString())).put("characteristicId", com.finogeeks.mop.bluetooth.a.a(characteristic.getUuid().toString())).put("value", Base64.encodeToString(value, 2));
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut2, "JSONObject()\n           …g(value, Base64.NO_WRAP))");
            bluetoothPlugin.a("onCharacteristicWriteRequest", jSONObjectPut2);
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onConnectionStateChange(BluetoothDevice device, int i, int i2) throws JSONException {
            Intrinsics.checkParameterIsNotNull(device, "device");
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            JSONObject jSONObjectPut = new JSONObject().put("deviceId", device.getAddress()).put("serverId", this.b).put("connected", i2 == 2);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject()\n           …State == STATE_CONNECTED)");
            bluetoothPlugin.a("onBLEPeripheralConnectionStateChanged", jSONObjectPut);
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "scopeResult", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class p extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0 b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BluetoothPlugin.this.e = true;
                p.this.b.invoke();
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                p pVar = p.this;
                ICallback iCallback = pVar.c;
                if (iCallback != null) {
                    iCallback.onFail(CallbackHandlerKt.apiFail(pVar.d, "bluetooth_connect permission fail"));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Function0 function0, ICallback iCallback, String str) {
            super(1);
            this.b = function0;
            this.c = iCallback;
            this.d = str;
        }

        public final void a(boolean z) {
            if (!z) {
                ICallback iCallback = this.c;
                if (iCallback != null) {
                    iCallback.onFail(BluetoothPlugin.Y.c().a());
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 31) {
                BluetoothPlugin.this.e = true;
                this.b.invoke();
                return;
            }
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_BLUETOOTH);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            PermissionKt.askForPermissions(BluetoothPlugin.this.a, bean.getDetailDesc(BluetoothPlugin.this.F), "android.permission.BLUETOOTH_CONNECT").onGranted(new a()).onDenied(new b()).go();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class q extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(ICallback iCallback) {
            super(0);
            this.a = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ICallback iCallback = this.a;
            if (iCallback != null) {
                iCallback.onSuccess(BluetoothPlugin.Y.g().a());
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class r implements Runnable {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ int d;

        r(JSONObject jSONObject, ICallback iCallback, int i) {
            this.b = jSONObject;
            this.c = iCallback;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BluetoothPlugin.this.a(this.b, this.c, this.d + 1);
            BluetoothPlugin.this.q = null;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class s extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(Function1 function1, ICallback iCallback) {
            super(1);
            this.a = function1;
            this.b = iCallback;
        }

        public final void a(boolean z) {
            if (z) {
                this.a.invoke(true);
                return;
            }
            ICallback iCallback = this.b;
            if (iCallback != null) {
                iCallback.onFail(BluetoothPlugin.Y.c().a());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    public static final class t extends ScanCallback {
        t() {
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0147  */
        /* JADX WARN: Code duplicated, block: B:58:0x015e  */
        /* JADX WARN: Code duplicated, block: B:68:0x019c  */
        private final void a(List<ScanResult> list) throws JSONException {
            Iterator it;
            ScanRecord scanRecord;
            List listEmptyList;
            ScanRecord scanRecord2;
            String str;
            ScanRecord scanRecord3;
            Map mapEmptyMap;
            Map<ParcelUuid, byte[]> serviceData;
            String deviceName;
            List<ParcelUuid> serviceUuids;
            SparseArray<byte[]> manufacturerSpecificData;
            String strEncodeToString;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ScanResult scanResult = (ScanResult) it2.next();
                BluetoothDevice device = scanResult.getDevice();
                Intrinsics.checkExpressionValueIsNotNull(device, "result.device");
                String address = device.getAddress();
                BluetoothDevice device2 = scanResult.getDevice();
                Intrinsics.checkExpressionValueIsNotNull(device2, "result.device");
                String name = device2.getName();
                if (name == null) {
                    ScanRecord scanRecord4 = scanResult.getScanRecord();
                    name = scanRecord4 != null ? scanRecord4.getDeviceName() : null;
                }
                String str2 = name != null ? name : "";
                BluetoothDevice device3 = scanResult.getDevice();
                Intrinsics.checkExpressionValueIsNotNull(device3, "result.device");
                String address2 = device3.getAddress();
                Intrinsics.checkExpressionValueIsNotNull(address2, "result.device.address");
                int rssi = scanResult.getRssi();
                Boolean boolValueOf = Build.VERSION.SDK_INT >= 26 ? Boolean.valueOf(scanResult.isConnectable()) : null;
                ScanRecord scanRecord5 = scanResult.getScanRecord();
                if (scanRecord5 == null || (manufacturerSpecificData = scanRecord5.getManufacturerSpecificData()) == null) {
                    it = it2;
                } else {
                    if (manufacturerSpecificData.size() > 0) {
                        LinkedList<byte[]> linkedList = new LinkedList();
                        int size = manufacturerSpecificData.size();
                        int i = 0;
                        while (i < size) {
                            int iKeyAt = manufacturerSpecificData.keyAt(i);
                            Iterator it3 = it2;
                            byte[] bArrValueAt = manufacturerSpecificData.valueAt(i);
                            SparseArray<byte[]> sparseArray = manufacturerSpecificData;
                            byte[] bArr = new byte[2];
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBufferWrap.order(ByteOrder.nativeOrder());
                            byteBufferWrap.asShortBuffer().put((short) iKeyAt);
                            byte[] bArr2 = new byte[bArrValueAt.length + 2];
                            System.arraycopy(bArr, 0, bArr2, 0, 2);
                            System.arraycopy(bArrValueAt, 0, bArr2, 2, bArrValueAt.length);
                            linkedList.add(bArr2);
                            i++;
                            manufacturerSpecificData = sparseArray;
                            size = size;
                            it2 = it3;
                        }
                        it = it2;
                        Iterator it4 = linkedList.iterator();
                        int length = 0;
                        while (it4.hasNext()) {
                            length += ((byte[]) it4.next()).length;
                        }
                        byte[] bArr3 = new byte[length];
                        int length2 = 0;
                        for (byte[] bArr4 : linkedList) {
                            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                            length2 += bArr4.length;
                        }
                        strEncodeToString = Base64.encodeToString(bArr3, 2);
                    } else {
                        it = it2;
                        strEncodeToString = "";
                    }
                    String str3 = strEncodeToString != null ? strEncodeToString : "";
                    scanRecord = scanResult.getScanRecord();
                    if (scanRecord != null || (serviceUuids = scanRecord.getServiceUuids()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(serviceUuids, 10));
                        Iterator<T> it5 = serviceUuids.iterator();
                        while (it5.hasNext()) {
                            arrayList2.add(com.finogeeks.mop.bluetooth.a.a(((ParcelUuid) it5.next()).toString()));
                        }
                        listEmptyList = arrayList2;
                    }
                    scanRecord2 = scanResult.getScanRecord();
                    if (scanRecord2 != null || (deviceName = scanRecord2.getDeviceName()) == null) {
                        str = "";
                    } else {
                        str = deviceName;
                    }
                    scanRecord3 = scanResult.getScanRecord();
                    if (scanRecord3 != null || (serviceData = scanRecord3.getServiceData()) == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(serviceData.size()));
                        Iterator<T> it6 = serviceData.entrySet().iterator();
                        while (it6.hasNext()) {
                            Map.Entry entry = (Map.Entry) it6.next();
                            linkedHashMap.put(entry.toString(), entry.getValue());
                        }
                        mapEmptyMap = linkedHashMap;
                    }
                    arrayList.add(TuplesKt.to(address, new Device(str2, address2, rssi, boolValueOf, str3, listEmptyList, str, mapEmptyMap)));
                    it2 = it;
                }
                scanRecord = scanResult.getScanRecord();
                if (scanRecord != null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                scanRecord2 = scanResult.getScanRecord();
                if (scanRecord2 != null) {
                    str = "";
                } else {
                    str = "";
                }
                scanRecord3 = scanResult.getScanRecord();
                if (scanRecord3 != null) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                arrayList.add(TuplesKt.to(address, new Device(str2, address2, rssi, boolValueOf, str3, listEmptyList, str, mapEmptyMap)));
                it2 = it;
            }
            Map map = MapsKt.toMap(arrayList);
            if (!BluetoothPlugin.this.y) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map.entrySet()) {
                    if (!BluetoothPlugin.this.x.contains(entry2.getKey())) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                map = linkedHashMap2;
            }
            if (!map.isEmpty()) {
                BluetoothPlugin.this.x.addAll(map.keySet());
                BluetoothPlugin.this.w.putAll(map);
                JSONArray jSONArray = new JSONArray(BluetoothPlugin.this.b.toJson(map.values()));
                BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
                JSONObject jSONObjectPut = new JSONObject().put("devices", jSONArray);
                Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"devices\", jsonArray)");
                bluetoothPlugin.a("onBluetoothDeviceFound", jSONObjectPut);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> results) throws JSONException {
            Intrinsics.checkParameterIsNotNull(results, "results");
            Log.d("BluetoothPlugin", "onBatchScanResults:" + results);
            a(results);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            Log.e("BluetoothPlugin", "onScanFailed:" + i);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult result) throws JSONException {
            Intrinsics.checkParameterIsNotNull(result, "result");
            Log.d("BluetoothPlugin", "onScanResult:" + result);
            a(CollectionsKt.listOf(result));
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"doStartBLEPeripheralAdvertising", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        public static final class a extends AdvertiseCallback {
            a() {
            }

            @Override // android.bluetooth.le.AdvertiseCallback
            public void onStartFailure(int i) {
                super.onStartFailure(i);
                Log.e("BluetoothPlugin", "startBlePeripheralAdvertising failed:" + i);
                u.this.c.onFail();
            }

            @Override // android.bluetooth.le.AdvertiseCallback
            public void onStartSuccess(AdvertiseSettings advertiseSettings) {
                super.onStartSuccess(advertiseSettings);
                Log.d("BluetoothPlugin", "startBlePeripheralAdvertising success");
                u.this.c.onSuccess(new JSONObject());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:47:0x00da  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException {
            ArrayList arrayList;
            int i;
            int i2;
            String strOptString = this.b.optString("powerLevel", "medium");
            JSONObject jSONObject = this.b.getJSONObject("advertiseRequest");
            boolean zOptBoolean = jSONObject.optBoolean("connectable", true);
            String strOptString2 = jSONObject.optString("deviceName");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("serviceUuids");
            ArrayList<JSONObject> arrayList2 = null;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i3 = 0; i3 < length; i3++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i3));
                }
            } else {
                arrayList = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("manufacturerData");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                ArrayList arrayList3 = new ArrayList(length2);
                for (int i4 = 0; i4 < length2; i4++) {
                    arrayList3.add(jSONArrayOptJSONArray2.getJSONObject(i4));
                }
                arrayList2 = arrayList3;
            }
            BluetoothAdapter bluetoothAdapter = BluetoothPlugin.this.c;
            Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter, "bluetoothAdapter");
            BluetoothLeAdvertiser bluetoothLeAdvertiser = bluetoothAdapter.getBluetoothLeAdvertiser();
            if (strOptString2 != null && strOptString2.length() != 0) {
                BluetoothAdapter bluetoothAdapter2 = BluetoothPlugin.this.c;
                Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter2, "bluetoothAdapter");
                bluetoothAdapter2.setName(strOptString2);
            }
            a aVar = new a();
            AdvertiseSettings.Builder connectable = new AdvertiseSettings.Builder().setConnectable(zOptBoolean);
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 107348) {
                    if (iHashCode == 3202466 && strOptString.equals("high")) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                } else if (strOptString.equals("low")) {
                    i = 0;
                } else {
                    i = 1;
                }
            } else {
                i = 1;
            }
            AdvertiseSettings.Builder advertiseMode = connectable.setAdvertiseMode(i);
            if (strOptString != null) {
                int iHashCode2 = strOptString.hashCode();
                if (iHashCode2 != 107348) {
                    if (iHashCode2 == 3202466 && strOptString.equals("high")) {
                        i2 = 3;
                    } else {
                        i2 = 2;
                    }
                } else if (strOptString.equals("low")) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 2;
            }
            AdvertiseSettings advertiseSettingsBuild = advertiseMode.setTxPowerLevel(i2).build();
            AdvertiseData.Builder builder = new AdvertiseData.Builder();
            if (strOptString2 != null && strOptString2.length() != 0) {
                builder.setIncludeDeviceName(true);
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    builder.addServiceUuid(ParcelUuid.fromString(com.finogeeks.mop.bluetooth.a.a((String) it.next())));
                }
            }
            if (arrayList2 != null) {
                for (JSONObject jSONObject2 : arrayList2) {
                    String manufacturerId = jSONObject2.getString("manufacturerId");
                    String string = jSONObject2.getString("manufacturerSpecificData");
                    Intrinsics.checkExpressionValueIsNotNull(manufacturerId, "manufacturerId");
                    builder.addManufacturerData(Integer.parseInt(StringsKt.removePrefix(manufacturerId, (CharSequence) "0x"), CharsKt.checkRadix(16)), Base64.decode(string, 0));
                }
            }
            bluetoothLeAdvertiser.startAdvertising(advertiseSettingsBuild, builder.build(), aVar);
            BluetoothPlugin.this.A.add(aVar);
            Log.d("BluetoothPlugin", "startBlePeripheralAdvertising:" + jSONObject);
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ u a;
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(u uVar, ICallback iCallback) {
            super(0);
            this.a = uVar;
            this.b = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                this.a.invoke2();
            } catch (Exception e) {
                Log.e("BluetoothPlugin", "invoke", e);
                if (e instanceof IllegalArgumentException) {
                    this.b.onFail(BluetoothPlugin.Y.e().a());
                } else {
                    this.b.onFail(BluetoothPlugin.Y.i().a());
                }
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allowed", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class w extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ v c;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                w.this.c.invoke2();
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                w.this.b.onFail(BluetoothPlugin.Y.i().a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(ICallback iCallback, v vVar) {
            super(1);
            this.b = iCallback;
            this.c = vVar;
        }

        public final void a(boolean z) {
            if (!z) {
                this.b.onFail(BluetoothPlugin.Y.i().a());
                return;
            }
            if (Build.VERSION.SDK_INT < 31) {
                this.c.invoke2();
                return;
            }
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_BLUETOOTH);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            PermissionKt.askForPermissions(BluetoothPlugin.this.a, bean.getDetailDesc(BluetoothPlugin.this.F), "android.permission.BLUETOOTH_ADVERTISE").onGranted(new a()).onDenied(new b()).go();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(JSONObject jSONObject, ICallback iCallback) {
            super(0);
            this.b = jSONObject;
            this.c = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00d2  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException {
            ArrayList arrayList;
            JSONArray jSONArrayOptJSONArray = this.b.optJSONArray("services");
            ArrayList arrayList2 = null;
            int i = 0;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i2));
                }
            } else {
                arrayList = null;
            }
            boolean zOptBoolean = this.b.optBoolean("allowDuplicatesKey", false);
            long jOptLong = this.b.optLong(bt.aS, 0L);
            String strOptString = this.b.optString("powerLevel", "medium");
            BluetoothPlugin.this.y = zOptBoolean;
            Log.d("BluetoothPlugin", "start scan");
            BluetoothAdapter bluetoothAdapter = BluetoothPlugin.this.c;
            Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter, "bluetoothAdapter");
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                if (arrayList != null) {
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList2.add(new ScanFilter.Builder().setServiceUuid(new ParcelUuid(UUID.fromString(com.finogeeks.mop.bluetooth.a.a((String) it.next())))).build());
                        } catch (Exception unused) {
                            this.c.onFail(BluetoothPlugin.Y.e().a());
                            return;
                        }
                    }
                }
                ScanSettings.Builder builder = new ScanSettings.Builder();
                if (strOptString != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != 107348) {
                        if (iHashCode == 3202466 && strOptString.equals("high")) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                    } else if (!strOptString.equals("low")) {
                        i = 1;
                    }
                } else {
                    i = 1;
                }
                bluetoothLeScanner.startScan(arrayList2, builder.setScanMode(i).setReportDelay(jOptLong).build(), BluetoothPlugin.this.z);
            }
            BluetoothPlugin.this.f = true;
            BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
            bluetoothPlugin.b(true, bluetoothPlugin.f);
            this.c.onSuccess(BluetoothPlugin.Y.g().a());
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allowed", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class y extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ x c;

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws JSONException {
                y.this.c.invoke2();
            }
        }

        /* JADX INFO: compiled from: BluetoothPlugin.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                y.this.b.onFail(BluetoothPlugin.Y.i().a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(ICallback iCallback, x xVar) {
            super(1);
            this.b = iCallback;
            this.c = xVar;
        }

        public final void a(boolean z) throws JSONException {
            if (!z) {
                this.b.onFail(BluetoothPlugin.Y.i().a());
                return;
            }
            if (Build.VERSION.SDK_INT < 31) {
                this.c.invoke2();
                return;
            }
            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_BLUETOOTH);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
            PermissionKt.askForPermissions(BluetoothPlugin.this.a, bean.getDetailDesc(BluetoothPlugin.this.F), "android.permission.BLUETOOTH_SCAN").onGranted(new a()).onDenied(new b()).go();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BluetoothPlugin.kt */
    public static final class z extends BroadcastReceiver {
        z() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws JSONException {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(intent, "intent");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == -1530327060) {
                if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
                    BluetoothPlugin bluetoothPlugin = BluetoothPlugin.this;
                    bluetoothPlugin.b(intExtra == 12, bluetoothPlugin.f);
                    BluetoothPlugin bluetoothPlugin2 = BluetoothPlugin.this;
                    bluetoothPlugin2.a(intExtra == 12, bluetoothPlugin2.E != null);
                    return;
                }
                return;
            }
            if (iHashCode == 2116862345 && action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                Integer numValueOf = bluetoothDevice != null ? Integer.valueOf(bluetoothDevice.getBondState()) : null;
                if (numValueOf != null && numValueOf.intValue() == 11) {
                    return;
                }
                if ((numValueOf != null && numValueOf.intValue() == 12) || numValueOf == null) {
                    return;
                }
                numValueOf.intValue();
            }
        }
    }

    static {
        new a.C0218a(-1, "already connet", "已连接");
        H = new a.C0218a(103, "auth deny", "无蓝牙权限");
        I = new a.C0218a(10000, "not init", "未初始化蓝牙适配器");
        J = new a.C0218a(10001, "not available", "当前蓝牙适配器不可用");
        new a.C0218a(10002, "no device", "没有找到指定设备");
        K = new a.C0218a(Error.ErrorCodeInvalidDeviceType, "connection fail", "连接失败");
        L = new a.C0218a(Error.ErrorCodeDeviceNumLimit, "no service ", "没有找到指定服务");
        M = new a.C0218a(Error.ErrorCodeLicenseDomainInvalid, "no characteristic", "没有找到指定特征");
        N = new a.C0218a(Error.ErrorCodeInvalidSdkVersion, "no connection", "当前连接已断开");
        O = new a.C0218a(Error.ErrorCodeQRCodeInvalid, "property not support", "当前特征不支持此操作");
        P = new a.C0218a(Error.ErrorCodeQRApiServerMismatched, "system error", "其余所有系统上报的异常");
        new a.C0218a(Error.ErrorCodeApiServerLimit, "system not support", "Android 系统特有，系统版本低于 4.3 不支持 BLE");
        Q = new a.C0218a(10012, "operate time out", "连接超时");
        R = new a.C0218a(10013, "invalid_data", "连接 deviceId 为空或者是格式不正确");
        new a.C0218a(Error.ErrorCodeAppIdInvalid, "unsupport", "系统或设备不支持");
        S = new a.C0218a(Error.ErrorCodeOfflineAppKeyInvalid, "bluetooth service unavailable", "蓝牙服务不可用");
        T = new a.C0218a(Error.ErrorCodeAppApiServerMismatched, "location service unavailable", "位置服务不可用");
        U = new a.C0218a(Error.ErrorCodeEncryptAppInfoEmpty, "already start", "已经开始搜索");
        V = new a.C0218a(Error.ErrorCodeDecryptAppInfoEmpty, "not startBeaconDiscovery", "还未开始搜索");
        W = new a.C0218a(Error.ErrorCodeAppInfoTypeNoMatch, "system error", "系统错误");
        X = new a.C0218a(Error.ErrorCodeAppInfoTypeEmpty, "invalid data", "参数不正确");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.F = host;
        FragmentActivity activity = host.getL();
        this.a = activity;
        this.b = new Gson();
        this.c = BluetoothAdapter.getDefaultAdapter();
        Object systemService = activity.getSystemService(UserMessageType.BLUETOOTH);
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        }
        this.d = (BluetoothManager) systemService;
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        z zVar = new z();
        this.k = zVar;
        c cVar = new c();
        this.l = cVar;
        this.m = new Handler(Looper.getMainLooper());
        this.n = new HashMap<>();
        this.p = new LinkedList<>();
        this.s = new LinkedList<>();
        this.w = new LinkedHashMap();
        this.x = new LinkedHashSet();
        this.z = new t();
        this.A = new LinkedList<>();
        this.B = CollectionsKt.listOf((Object[]) new String[]{"onBLEPeripheralConnectionStateChanged", "createBLEPeripheralServer", "addBLEPeripheralService", "stopBLEPeripheralAdvertising", "onCharacteristicReadRequest", "onCharacteristicSubscribed", "onCharacteristicUnsubscribed", "startBeaconDiscovery", "stopBeaconDiscovery", "onBeaconUpdate", "onBeaconServiceChange", "getBeacons"});
        this.D = CollectionsKt.emptyList();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        ContextKt.registerReceiverCompat(context, zVar, intentFilter, null, null);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("ACTION_BEACON_UPDATE");
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        ContextKt.registerReceiverCompat(context2, cVar, intentFilter2, CommonKt.broadcastPermission(context3), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int i2) {
        if (i2 == 1) {
            return "CLASSIC";
        }
        if (i2 != 2) {
            return i2 != 3 ? "UNKNOWN" : "DUAL";
        }
        return "LE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(int i2) {
        switch (i2) {
            case 10:
                return "BOND_NONE";
            case 11:
                return "BOND_BONDING";
            case 12:
                return "BOND_BONDED";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c(int i2) {
        if (i2 == 0) {
            return "STATE_DISCONNECTED";
        }
        if (i2 == 1) {
            return "STATE_CONNECTING";
        }
        if (i2 != 2) {
            return i2 != 3 ? "UNKNOWN" : "STATE_DISCONNECTING";
        }
        return "STATE_CONNECTED";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(int i2) {
        if (i2 == 0) {
            return "GATT_SUCCESS";
        }
        if (i2 == 8) {
            return "GATT_CONN_TIMEOUT";
        }
        if (i2 == 19) {
            return "GATT_CONN_TERMINATE_PEER_USER";
        }
        if (i2 == 22) {
            return "GATT_CONN_TERMINATE_LOCAL_HOST";
        }
        if (i2 == 34) {
            return "GATT_CONN_LMP_TIMEOUT";
        }
        if (i2 == 62) {
            return "GATT_CONN_FAIL_ESTABLISH";
        }
        if (i2 != 133) {
            return i2 != 257 ? "UNKNOWN" : "GATT_FAILURE";
        }
        return "GATT_ERROR";
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("BluetoothPlugin", "invoke (event:" + event + " params:" + param + g4.l, null, 4, null);
        if (a(appId, event, callback)) {
            a(appId, event, param, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (requestCode == 1002) {
            if (resultCode == -1) {
                callback.onSuccess(G.a());
            } else {
                CallbackHandlerKt.unauthorized$default(callback, "", null, 2, null);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
        Log.d("BluetoothPlugin", "onCreate");
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() throws JSONException {
        if (this.e) {
            a((ICallback) null);
        }
        getContext().unregisterReceiver(this.k);
        getContext().unregisterReceiver(this.l);
        Set<Map.Entry<BluetoothGatt, Runnable>> setEntrySet = this.n.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "bleConnectionTimeoutWatchDogs.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            this.m.removeCallbacks((Runnable) ((Map.Entry) it.next()).getValue());
        }
        this.n.clear();
        Log.d("BluetoothPlugin", "onDestroy");
        super.onDestroy();
    }

    private final void j(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("deviceId");
        String strOptString2 = jSONObject.optString("pin");
        jSONObject.optLong("timeout", 20000L);
        BluetoothDevice bluetoothDeviceA = a(strOptString, iCallback);
        if (bluetoothDeviceA != null) {
            bluetoothDeviceA.setPin(Base64.decode(strOptString2, 0));
            bluetoothDeviceA.createBond();
            iCallback.onSuccess(G.a());
        }
    }

    private final void k(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        List<BluetoothGattDescriptor> descriptors;
        String string = jSONObject.getString("deviceId");
        BluetoothGatt bluetoothGatt = this.i.get(string);
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("serviceId"));
        String strA2 = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("characteristicId"));
        boolean z2 = jSONObject.getBoolean("state");
        jSONObject.optString("type", "indication");
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(strA));
        if (service == null) {
            iCallback.onFail(L.a());
            return;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(strA2));
        if (characteristic == null) {
            iCallback.onFail(M.a());
            return;
        }
        boolean characteristicNotification = bluetoothGatt.setCharacteristicNotification(characteristic, z2);
        Log.d("BluetoothPlugin", "notifyBLECharacteristicValueChange " + string + ' ' + z2 + " res:" + characteristicNotification);
        if (characteristicNotification && (descriptors = characteristic.getDescriptors()) != null && (!descriptors.isEmpty())) {
            for (BluetoothGattDescriptor it : descriptors) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                it.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                for (int i2 = 0; !bluetoothGatt.writeDescriptor(it) && i2 < 1000000; i2++) {
                }
            }
        }
        if (characteristicNotification) {
            iCallback.onSuccess(G.a());
        } else {
            iCallback.onFail();
        }
    }

    private final void l(JSONObject jSONObject, ICallback iCallback) {
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("serverId"));
        BluetoothGattServer bluetoothGattServer = this.g.get(strA);
        if (bluetoothGattServer == null) {
            iCallback.onFail(L.a());
            return;
        }
        String strA2 = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("serviceId"));
        BluetoothGattService service = bluetoothGattServer.getService(UUID.fromString(strA2));
        if (service == null) {
            iCallback.onFail(L.a());
            return;
        }
        bluetoothGattServer.removeService(service);
        this.g.remove(strA);
        Log.d("BluetoothPlugin", "removeBlePeripheralService:" + strA + ',' + strA2);
        iCallback.onSuccess(G.a());
    }

    private final void m(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String string = jSONObject.getString("deviceId");
        int i2 = jSONObject.getInt("mtu");
        BluetoothGatt bluetoothGatt = this.i.get(string);
        if (i2 < 22) {
            iCallback.onFail(R.a("DEFAULT_MIN_MTU=22"));
            return;
        }
        if (i2 > 512) {
            iCallback.onFail(R.a("DEFAULT_MAX_MTU=512"));
            return;
        }
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        if (bluetoothGatt.requestMtu(i2)) {
            Log.d("BluetoothPlugin", "setBLEMTU " + string + " success");
            iCallback.onSuccess(new JSONObject().put("mtu", i2));
            return;
        }
        Log.e("BluetoothPlugin", "setBLEMTU " + string + " fail");
        iCallback.onFail(P.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        ArrayList arrayList;
        if (this.E != null) {
            iCallback.onFail(U.a());
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uuids");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i2));
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                iCallback.onFail(X.a());
                return;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(com.finogeeks.mop.externallib.altbeacon.beacon.h.a(UUID.fromString(com.finogeeks.mop.bluetooth.a.a((String) it.next()))));
            }
            this.E = new com.finogeeks.mop.externallib.altbeacon.beacon.l("myRegion", arrayList2);
            Intent intent = new Intent(getContext(), (Class<?>) BeaconService.class);
            intent.setAction("startBeaconDiscovery");
            com.finogeeks.mop.externallib.altbeacon.beacon.l lVar = this.E;
            if (lVar == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.os.Parcelable");
            }
            intent.putExtra(AgConnectInfo.AgConnectKey.REGION, (Parcelable) lVar);
            getContext().startService(intent);
            a(true, true);
            Log.d("BluetoothPlugin", "startBeaconDiscovery:" + arrayList);
            iCallback.onSuccess(G.a());
        } catch (Exception unused) {
            iCallback.onFail(X.a());
        }
    }

    private final void o(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        List<BluetoothDevice> connectedDevices;
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("serverId"));
        BluetoothGattServer bluetoothGattServer = this.g.get(strA);
        if (bluetoothGattServer == null) {
            iCallback.onFail(L.a());
            return;
        }
        String strA2 = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("serviceId"));
        BluetoothGattService service = bluetoothGattServer.getService(UUID.fromString(strA2));
        if (service == null) {
            iCallback.onFail(L.a());
            return;
        }
        String strA3 = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("characteristicId"));
        String string = jSONObject.getString("value");
        boolean zOptBoolean = jSONObject.optBoolean("needNotify");
        jSONObject.optInt("callbackId");
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(strA3));
        if (characteristic != null) {
            characteristic.setValue(Base64.decode(string, 0));
        } else {
            characteristic = new BluetoothGattCharacteristic(UUID.fromString(strA3), 0, 0);
            characteristic.setValue(Base64.decode(string, 0));
            service.addCharacteristic(characteristic);
        }
        if (zOptBoolean && (connectedDevices = bluetoothGattServer.getConnectedDevices()) != null) {
            Iterator<T> it = connectedDevices.iterator();
            while (it.hasNext()) {
                bluetoothGattServer.notifyCharacteristicChanged((BluetoothDevice) it.next(), characteristic, true);
            }
        }
        Log.d("BluetoothPlugin", "writeBLEPeripheralCharacteristicValue:" + strA + ',' + strA2);
        iCallback.onSuccess(G.a());
    }

    private final void e(ICallback iCallback) {
        BluetoothAdapter bluetoothAdapter = this.c;
        Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter, "bluetoothAdapter");
        BluetoothLeAdvertiser bluetoothLeAdvertiser = bluetoothAdapter.getBluetoothLeAdvertiser();
        Iterator<T> it = this.A.iterator();
        while (it.hasNext()) {
            bluetoothLeAdvertiser.stopAdvertising((AdvertiseCallback) it.next());
        }
        this.A.clear();
        if (iCallback != null) {
            iCallback.onSuccess(new JSONObject());
        }
        Log.d("BluetoothPlugin", "stopBlePeripheralAdvertising");
    }

    private final void f(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String deviceId = jSONObject.getString("deviceId");
        BluetoothGatt bluetoothGatt = this.i.get(deviceId);
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        boolean remoteRssi = bluetoothGatt.readRemoteRssi();
        Log.d("BluetoothPlugin", "getBLEDeviceRSSI");
        Map<String, ICallback> map = this.j;
        Intrinsics.checkExpressionValueIsNotNull(deviceId, "deviceId");
        map.put(deviceId, iCallback);
        if (remoteRssi) {
            return;
        }
        iCallback.onFail(P.a());
    }

    private final void g(ICallback iCallback) throws JSONException {
        Log.d("BluetoothPlugin", "stop scan");
        BluetoothAdapter bluetoothAdapter = this.c;
        Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter, "bluetoothAdapter");
        BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner != null) {
            bluetoothLeScanner.stopScan(this.z);
        }
        this.x.clear();
        this.f = false;
        b(true, false);
        if (iCallback != null) {
            iCallback.onSuccess(new JSONObject());
        }
    }

    private final void h(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        JSONObject jSONObjectJ = j();
        Log.d("BluetoothPlugin", "getBeacons:" + jSONObjectJ);
        iCallback.onSuccess(jSONObjectJ);
    }

    private final void i(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        ArrayList<String> arrayList;
        String name;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("services");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i2));
            }
        } else {
            arrayList = null;
        }
        List list = CollectionsKt.toList(this.i.values());
        ArrayList<BluetoothGatt> arrayList2 = new ArrayList();
        for (Object obj : list) {
            BluetoothGatt bluetoothGatt = (BluetoothGatt) obj;
            if (arrayList != null) {
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    for (String str : arrayList) {
                        List<BluetoothGattService> services = bluetoothGatt.getServices();
                        if (services != null) {
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(services, 10));
                            for (BluetoothGattService it : services) {
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                arrayList3.add(com.finogeeks.mop.bluetooth.a.a(it.getUuid().toString()));
                            }
                            if (arrayList3.contains(com.finogeeks.mop.bluetooth.a.a(str))) {
                            }
                        }
                    }
                }
            }
            arrayList2.add(obj);
        }
        StringBuilder sb = new StringBuilder("getConnectedBluetoothDevices ");
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((BluetoothGatt) it2.next()).getDevice());
        }
        sb.append(arrayList4);
        Log.d("BluetoothPlugin", sb.toString());
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (BluetoothGatt bluetoothGatt2 : arrayList2) {
            BluetoothDevice device = bluetoothGatt2.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device, "it.device");
            String name2 = device.getName();
            if (name2 == null || name2.length() == 0) {
                name = "unknown device";
            } else {
                BluetoothDevice device2 = bluetoothGatt2.getDevice();
                Intrinsics.checkExpressionValueIsNotNull(device2, "it.device");
                name = device2.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "it.device.name");
            }
            JSONObject jSONObjectPut = new JSONObject().put("name", name);
            BluetoothDevice device3 = bluetoothGatt2.getDevice();
            Intrinsics.checkExpressionValueIsNotNull(device3, "it.device");
            jSONArray.put(jSONObjectPut.put("deviceId", device3.getAddress()));
        }
        iCallback.onSuccess(jSONObject2.put("devices", jSONArray));
    }

    private final void d(ICallback iCallback) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("devices", new JSONArray(this.b.toJson(this.w.values())));
        Log.d("BluetoothPlugin", "getBluetoothDevices:" + jSONObjectPut);
        iCallback.onSuccess(jSONObjectPut);
    }

    private final void c(String str, String str2, ICallback iCallback) {
        Log.d("BluetoothPlugin", "openBluetoothAdapter");
        a(str, str2, iCallback, new q(iCallback));
    }

    private final void d(JSONObject jSONObject, ICallback iCallback) {
        String strOptString = jSONObject.optString("deviceId");
        Log.d("BluetoothPlugin", "createBLEConnection called with deviceId: " + strOptString);
        StringBuilder sb = new StringBuilder("createBLEConnection bluetoothAdapter enabled: ");
        BluetoothAdapter bluetoothAdapter = this.c;
        sb.append(bluetoothAdapter != null ? Boolean.valueOf(bluetoothAdapter.isEnabled()) : null);
        Log.d("BluetoothPlugin", sb.toString());
        BluetoothAdapter bluetoothAdapter2 = this.c;
        if (bluetoothAdapter2 != null && bluetoothAdapter2.isEnabled()) {
            long jMin = Math.min(jSONObject.optLong("timeout", 32000L), 32000L);
            BluetoothDevice bluetoothDeviceA = a(strOptString, iCallback);
            if (bluetoothDeviceA != null) {
                Log.d("BluetoothPlugin", "createBLEConnection: device found, attempting to connect, name:" + bluetoothDeviceA.getName() + ", address:" + bluetoothDeviceA.getAddress() + ", type:" + a(bluetoothDeviceA.getType()) + ", bondState:" + b(bluetoothDeviceA.getBondState()) + ", timeout:" + jMin + "ms");
                e eVar = new e(strOptString, jMin, bluetoothDeviceA, new g(strOptString, iCallback), iCallback);
                BluetoothGatt bluetoothGattRemove = this.h.remove(strOptString);
                StringBuilder sb2 = new StringBuilder("createBLEConnection old bluetoothGatt:");
                sb2.append(bluetoothGattRemove != null ? Integer.valueOf(bluetoothGattRemove.hashCode()) : null);
                Log.d("BluetoothPlugin", sb2.toString());
                if (bluetoothGattRemove != null) {
                    Runnable runnableRemove = this.n.remove(bluetoothGattRemove);
                    if (runnableRemove != null) {
                        this.m.removeCallbacks(runnableRemove);
                    }
                    Log.d("BluetoothPlugin", "createBLEConnection closing previous gatt before reconnect;deviceId:" + strOptString + ";gatt:" + bluetoothGattRemove.hashCode());
                    bluetoothGattRemove.disconnect();
                    bluetoothGattRemove.close();
                    this.m.postDelayed(new f(eVar), 1000L);
                    return;
                }
                eVar.invoke2();
                return;
            }
            return;
        }
        Log.e("BluetoothPlugin", "createBLEConnection bluetooth adapter not available or disabled");
        iCallback.onFail(J.a());
    }

    private final void c(ICallback iCallback) throws JSONException {
        BluetoothAdapter bluetoothAdapter = this.c;
        Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapter, "bluetoothAdapter");
        JSONObject jSONObjectPut = new JSONObject().put("discovering", this.f).put("available", bluetoothAdapter.getState() == 12);
        Log.d("BluetoothPlugin", "getBluetoothAdapterState:" + jSONObjectPut);
        iCallback.onSuccess(jSONObjectPut);
    }

    public final void b(boolean z2, boolean z3) throws JSONException {
        if (Intrinsics.areEqual(this.u, Boolean.valueOf(z2)) && Intrinsics.areEqual(this.v, Boolean.valueOf(z3))) {
            return;
        }
        if (z2) {
            Pair<String, Boolean> pair = this.C;
            if (pair != null) {
                c(pair.getFirst(), "openBluetoothAdapter", null);
            }
            this.C = null;
        }
        if (this.e) {
            JSONObject jSONObjectPut = new JSONObject().put("available", z2).put("discovering", z3);
            Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"availa…iscovering\", discovering)");
            a("onBluetoothAdapterStateChange", jSONObjectPut);
        }
        this.u = Boolean.valueOf(z2);
        this.v = Boolean.valueOf(z3);
    }

    private final void g(JSONObject jSONObject, ICallback iCallback) {
        BluetoothGatt bluetoothGatt = this.i.get(jSONObject.getString("deviceId"));
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        Intrinsics.checkExpressionValueIsNotNull(services, "bluetoothGatt.services");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(services, 10));
        for (BluetoothGattService it : services) {
            JSONObject jSONObject2 = new JSONObject();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            arrayList.add(jSONObject2.put("uuid", com.finogeeks.mop.bluetooth.a.a(it.getUuid().toString())).put("isPrimary", it.getType() == 0));
        }
        Log.d("BluetoothPlugin", "getBLEDeviceServices:" + arrayList);
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            jSONArray.put((JSONObject) it2.next());
        }
        iCallback.onSuccess(jSONObject3.put("services", jSONArray));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (com.finogeeks.mop.externallib.altbeacon.beacon.c cVar : this.D) {
            jSONArray.put(new JSONObject().put("uuid", cVar.e().toString()).put("major", cVar.f().b()).put("minor", cVar.g().b()).put("accuracy", cVar.c()).put("proximity", 0).put("rssi", cVar.h()));
        }
        JSONObject jSONObjectPut = jSONObject.put("beacons", jSONArray);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"beacon…\n            }\n        })");
        return jSONObjectPut;
    }

    public final void a(String event, JSONObject params) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Log.d("BluetoothPlugin", "onEvent:" + event + ',' + params);
        HostBase.sendToServiceJSBridge$default(this.F, event, params.toString(), null, null, 12, null);
    }

    private final boolean a(String str, String str2, ICallback iCallback) {
        if (Intrinsics.areEqual(str2, "openBluetoothAdapter")) {
            BluetoothAdapter bluetoothAdapter = this.c;
            if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
                a(str, str2, (ICallback) null, d.a);
                this.C = new Pair<>(str, true);
                iCallback.onFail(J.a());
                return false;
            }
        } else {
            if (Intrinsics.areEqual(str2, "createBLEPeripheralServer")) {
                return true;
            }
            if (!this.e && !this.B.contains(str2)) {
                iCallback.onFail(I.a());
                return false;
            }
            BluetoothAdapter bluetoothAdapter2 = this.c;
            if (bluetoothAdapter2 != null && bluetoothAdapter2.isEnabled()) {
                if (!a(this, str, (Function0) null, (Function0) null, 6, (Object) null)) {
                    if (Intrinsics.areEqual(str2, "startBluetoothDevicesDiscovery")) {
                        iCallback.onFail(P.a());
                        return false;
                    }
                    iCallback.onSuccess(G.a().put("available", false));
                    return false;
                }
            } else {
                if (CollectionsKt.listOf((Object[]) new String[]{"startBeaconDiscovery", "stopBeaconDiscovery", "getBeacons"}).contains(str2)) {
                    iCallback.onFail(S.a());
                } else if (Intrinsics.areEqual(str2, "getBluetoothAdapterState")) {
                    iCallback.onSuccess(G.a().put("available", false).put("discovering", false));
                } else {
                    iCallback.onFail(J.a());
                }
                return false;
            }
        }
        return true;
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) {
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("serverId"));
        BluetoothGattServer bluetoothGattServer = this.g.get(strA);
        if (bluetoothGattServer == null) {
            iCallback.onFail(L.a());
            return;
        }
        bluetoothGattServer.close();
        e(iCallback);
        Log.d("BluetoothPlugin", "closeBlePeripheralServer:" + strA);
    }

    private final void f(ICallback iCallback) throws JSONException {
        if (this.E == null) {
            if (iCallback != null) {
                iCallback.onFail(V.a());
                return;
            }
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) BeaconService.class);
        intent.setAction("stopBeaconDiscovery");
        getContext().startService(intent);
        this.D = CollectionsKt.emptyList();
        a(true, false);
        this.E = null;
        Log.d("BluetoothPlugin", "stopBeaconDiscovery");
        if (iCallback != null) {
            iCallback.onSuccess(G.a());
        }
    }

    private final boolean c(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic.getProperties() & 2) != 0;
    }

    private final boolean f(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic.getProperties() & 4) != 0;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"openBluetoothAdapter", "closeBluetoothAdapter", "startBluetoothDevicesDiscovery", "stopBluetoothDevicesDiscovery", "getConnectedBluetoothDevices", "getBluetoothDevices", "getBluetoothAdapterState", "makeBluetoothPair", "writeBLECharacteristicValue", "setBLEMTU", "readBLECharacteristicValue", "notifyBLECharacteristicValueChange", "getBLEDeviceServices", "getBLEDeviceRSSI", "getBLEDeviceCharacteristics", "createBLEConnection", "closeBLEConnection", "createBLEPeripheralServer", "closeBLEPeripheralServer", "addBLEPeripheralService", "removeBLEPeripheralService", "startBLEPeripheralAdvertising", "stopBLEPeripheralAdvertising", "writeBLEPeripheralCharacteristicValue", "startBeaconDiscovery", "stopBeaconDiscovery", "getBeacons"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        x xVar = new x(jSONObject, iCallback);
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.a, str);
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_BLUETOOTH);
        appletScopeManager.requestScope(this.F, scopeRequest, new y(iCallback, xVar));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void a(String str, String str2, JSONObject jSONObject, ICallback iCallback) {
        try {
            switch (str2.hashCode()) {
                case -2061245567:
                    if (str2.equals("closeBLEConnection")) {
                        b(jSONObject, iCallback);
                    }
                    break;
                case -1689170086:
                    if (str2.equals("makeBluetoothPair")) {
                        j(jSONObject, iCallback);
                    }
                    break;
                case -1453299522:
                    if (str2.equals("createBLEPeripheralServer")) {
                        b(str, str2, iCallback);
                    }
                    break;
                case -1292995619:
                    if (str2.equals("getBLEDeviceCharacteristics")) {
                        e(jSONObject, iCallback);
                    }
                    break;
                case -1233661590:
                    if (str2.equals("stopBeaconDiscovery")) {
                        f(iCallback);
                    }
                    break;
                case -1063449094:
                    if (str2.equals("writeBLECharacteristicValue")) {
                        b(this, jSONObject, iCallback, 0, 4, null);
                    }
                    break;
                case -1044911399:
                    if (str2.equals("closeBluetoothAdapter")) {
                        a(iCallback);
                    }
                    break;
                case -1006462498:
                    if (str2.equals("writeBLEPeripheralCharacteristicValue")) {
                        o(jSONObject, iCallback);
                    }
                    break;
                case -473759710:
                    if (str2.equals("removeBLEPeripheralService")) {
                        l(jSONObject, iCallback);
                    }
                    break;
                case -177914214:
                    if (str2.equals("getBluetoothAdapterState")) {
                        c(iCallback);
                    }
                    break;
                case 64407381:
                    if (str2.equals("setBLEMTU")) {
                        m(jSONObject, iCallback);
                    }
                    break;
                case 210587583:
                    if (str2.equals("addBLEPeripheralService")) {
                        a(jSONObject, iCallback);
                    }
                    break;
                case 215866481:
                    if (str2.equals("readBLECharacteristicValue")) {
                        a(this, jSONObject, iCallback, 0, 4, (Object) null);
                    }
                    break;
                case 262047631:
                    if (str2.equals("stopBLEPeripheralAdvertising")) {
                        e(iCallback);
                    }
                    break;
                case 323226175:
                    if (str2.equals("stopBluetoothDevicesDiscovery")) {
                        g(iCallback);
                    }
                    break;
                case 457828274:
                    if (str2.equals("getBLEDeviceRSSI")) {
                        f(jSONObject, iCallback);
                    }
                    break;
                case 481145410:
                    if (str2.equals("closeBLEPeripheralServer")) {
                        c(jSONObject, iCallback);
                    }
                    break;
                case 790324418:
                    if (str2.equals("getConnectedBluetoothDevices")) {
                        i(jSONObject, iCallback);
                    }
                    break;
                case 802093177:
                    if (str2.equals("getBeacons")) {
                        h(jSONObject, iCallback);
                    }
                    break;
                case 1484597701:
                    if (str2.equals("getBluetoothDevices")) {
                        d(iCallback);
                    }
                    break;
                case 1576663519:
                    if (str2.equals("startBluetoothDevicesDiscovery")) {
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        if (PermissionKt.isPermissionGranted(context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
                            b(str, jSONObject, iCallback);
                        } else {
                            AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION);
                            if (bean == null) {
                                Intrinsics.throwNpe();
                            }
                            PermissionKt.askForPermissions(this.a, bean.getDetailDesc(this.F), "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION").onGranted(new i(str, jSONObject, iCallback)).onDenied(new j(iCallback, str2)).onDisallowByApplet((Function0<Unit>) new k(iCallback, str2)).go();
                        }
                    }
                    break;
                case 1641031421:
                    if (str2.equals("createBLEConnection")) {
                        d(jSONObject, iCallback);
                    }
                    break;
                case 1687954415:
                    if (str2.equals("startBLEPeripheralAdvertising")) {
                        a(str, jSONObject, iCallback);
                    }
                    break;
                case 1735241305:
                    if (str2.equals("getBLEDeviceServices")) {
                        g(jSONObject, iCallback);
                    }
                    break;
                case 1934018826:
                    if (str2.equals("startBeaconDiscovery")) {
                        Context context2 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        if (PermissionKt.isPermissionGranted(context2, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
                            n(jSONObject, iCallback);
                        } else {
                            AppletScopeBean bean2 = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION);
                            if (bean2 == null) {
                                Intrinsics.throwNpe();
                            }
                            PermissionKt.askForPermissions(this.a, bean2.getDetailDesc(this.F), "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION").onGranted(new l(jSONObject, iCallback)).onDenied(new m(iCallback)).onDisallowByApplet((Function0<Unit>) new n(iCallback)).go();
                        }
                    }
                    break;
                case 2099203883:
                    if (str2.equals("openBluetoothAdapter")) {
                        c(str, str2, iCallback);
                    }
                    break;
                case 2131134132:
                    if (str2.equals("notifyBLECharacteristicValueChange")) {
                        k(jSONObject, iCallback);
                    }
                    break;
            }
        } catch (Exception e2) {
            Log.e("BluetoothPlugin", "invoke", e2);
            if (e2 instanceof IllegalArgumentException) {
                iCallback.onFail(R.a());
            } else {
                iCallback.onFail(P.a());
            }
        }
    }

    private final void b(String str, String str2, ICallback iCallback) {
        a(str, str2, iCallback, new h(iCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ICallback iCallback) {
        String strA = com.finogeeks.mop.bluetooth.a.a(UUID.randomUUID().toString());
        BluetoothGattServer bluetoothGattServer = this.d.openGattServer(this.a, new o(strA));
        Map<String, BluetoothGattServer> map = this.g;
        Intrinsics.checkExpressionValueIsNotNull(bluetoothGattServer, "bluetoothGattServer");
        map.put(strA, bluetoothGattServer);
        Log.d("BluetoothPlugin", "createBlePeripheralServer:" + strA);
        iCallback.onSuccess(new JSONObject().put("serverId", strA));
    }

    static /* synthetic */ void b(BluetoothPlugin bluetoothPlugin, JSONObject jSONObject, ICallback iCallback, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        bluetoothPlugin.b(jSONObject, iCallback, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(JSONObject jSONObject, ICallback iCallback, int i2) {
        Log.d("BluetoothPlugin", "writeBLECharacteristicValue param:" + jSONObject);
        try {
            if (jSONObject.has("deviceId") && !jSONObject.isNull("deviceId")) {
                String deviceId = jSONObject.optString("deviceId");
                Intrinsics.checkExpressionValueIsNotNull(deviceId, "deviceId");
                if (deviceId.length() == 0) {
                    iCallback.onFail(R.a());
                    return;
                }
                if (jSONObject.has("serviceId") && !jSONObject.isNull("serviceId")) {
                    if (jSONObject.has("characteristicId") && !jSONObject.isNull("characteristicId")) {
                        if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                            BluetoothGatt bluetoothGatt = this.i.get(deviceId);
                            if (bluetoothGatt == null) {
                                iCallback.onFail(N.a());
                                return;
                            }
                            String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("serviceId"));
                            String strA2 = com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("characteristicId"));
                            String strOptString = jSONObject.optString("writeType");
                            String string = jSONObject.getString("value");
                            try {
                                UUID.fromString(strA);
                                UUID.fromString(strA2);
                                BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(strA));
                                if (service == null) {
                                    iCallback.onFail(L.a());
                                    return;
                                }
                                BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(strA2));
                                if (characteristic == null) {
                                    iCallback.onFail(M.a());
                                    return;
                                }
                                try {
                                    byte[] bArrDecode = Base64.decode(string, 0);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        characteristic.setWriteType((strOptString != null && strOptString.hashCode() == 265772641 && strOptString.equals("writeNoResponse")) ? 1 : 2);
                                    }
                                    if ((Intrinsics.areEqual(strOptString, "writeNoResponse") && !f(characteristic)) || ((Intrinsics.areEqual(strOptString, "write") && !e(characteristic)) || !d(characteristic))) {
                                        iCallback.onFail(O.a());
                                        return;
                                    }
                                    characteristic.setValue(bArrDecode);
                                    if (bluetoothGatt.writeCharacteristic(characteristic)) {
                                        this.r = iCallback;
                                        return;
                                    }
                                    a0 a0Var = new a0(jSONObject, iCallback, i2);
                                    if (i2 == 0) {
                                        this.s.add(a0Var);
                                        return;
                                    } else if (i2 > 3) {
                                        iCallback.onFail(Q.a());
                                        return;
                                    } else {
                                        this.s.add(0, a0Var);
                                        this.m.postDelayed(a0Var, 200L);
                                        return;
                                    }
                                } catch (IllegalArgumentException unused) {
                                    iCallback.onFail(R.a());
                                    return;
                                }
                            } catch (IllegalArgumentException unused2) {
                                iCallback.onFail(R.a());
                                return;
                            }
                        }
                        iCallback.onFail(R.a());
                        return;
                    }
                    iCallback.onFail(R.a());
                    return;
                }
                iCallback.onFail(R.a());
                return;
            }
            iCallback.onFail(R.a());
        } catch (Exception unused3) {
            iCallback.onFail(P.a());
        }
    }

    private final boolean d(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return e(bluetoothGattCharacteristic) || f(bluetoothGattCharacteristic);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String string = jSONObject.getString("deviceId");
        Log.d("BluetoothPlugin", "closeBLEConnection:" + string + " , start");
        BluetoothGatt bluetoothGatt = this.i.get(string);
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        bluetoothGatt.disconnect();
        bluetoothGatt.close();
        JSONObject jSONObjectPut = new JSONObject().put("deviceId", string).put("connected", false);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"device… .put(\"connected\", false)");
        a("onBLEConnectionStateChange", jSONObjectPut);
        this.h.remove(string);
        this.i.remove(string);
        Log.d("BluetoothPlugin", "closeBLEConnection bluetoothGatts.REMOVED!!!");
        Log.d("BluetoothPlugin", "closeBLEConnection:" + string + " , end");
        iCallback.onSuccess(G.a());
    }

    private final boolean b(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic.getProperties() & 16) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean a(BluetoothPlugin bluetoothPlugin, String str, Function0 function0, Function0 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return bluetoothPlugin.a(str, (Function0<Unit>) function0, (Function0<Unit>) function1);
    }

    private final boolean a(String str, Function0<Unit> function0, Function0<Unit> function1) {
        Unit unitInvoke;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, str);
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_BLUETOOTH);
        boolean zIsAllowed = bean != null ? appletScopeManager.isAllowed(bean) : false;
        if (zIsAllowed) {
            if (function0 != null) {
                unitInvoke = function0.invoke();
            }
        } else if (function1 != null) {
            unitInvoke = function1.invoke();
        }
        return zIsAllowed;
    }

    private final void a(String str, String str2, ICallback iCallback, Function0<Unit> function0) {
        a(str, str2, iCallback, new p(function0, iCallback, str2));
    }

    private final void a(ICallback iCallback) throws JSONException {
        g((ICallback) null);
        f((ICallback) null);
        e((ICallback) null);
        Iterator<Map.Entry<String, BluetoothGattServer>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().close();
        }
        this.g.clear();
        Iterator<Map.Entry<String, BluetoothGatt>> it2 = this.h.entrySet().iterator();
        while (it2.hasNext()) {
            BluetoothGatt value = it2.next().getValue();
            value.disconnect();
            value.close();
        }
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.w.clear();
        this.o = null;
        this.p.clear();
        Runnable runnable = this.q;
        if (runnable != null) {
            Handler handler = this.m;
            if (runnable == null) {
                Intrinsics.throwNpe();
            }
            handler.removeCallbacks(runnable);
        }
        this.r = null;
        this.s.clear();
        Runnable runnable2 = this.t;
        if (runnable2 != null) {
            Handler handler2 = this.m;
            if (runnable2 == null) {
                Intrinsics.throwNpe();
            }
            handler2.removeCallbacks(runnable2);
        }
        this.e = false;
        Log.d("BluetoothPlugin", "closeBluetoothAdapter");
        if (iCallback != null) {
            iCallback.onSuccess(G.a());
        }
    }

    private final void e(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        ArrayList arrayList;
        String string = jSONObject.getString("deviceId");
        BluetoothGatt bluetoothGatt = this.i.get(string);
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(com.finogeeks.mop.bluetooth.a.a(jSONObject.getString("serviceId"))));
        if (service == null) {
            iCallback.onFail(L.a());
            return;
        }
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        if (characteristics != null) {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(characteristics, 10));
            for (BluetoothGattCharacteristic it : characteristics) {
                JSONObject jSONObject2 = new JSONObject();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                arrayList.add(jSONObject2.put("uuid", com.finogeeks.mop.bluetooth.a.a(it.getUuid().toString())).put("properties", new JSONObject().put("read", c(it)).put("write", d(it)).put("notify", b(it)).put("indicate", a(it)).put("writeNoResponse", f(it)).put("writeDefault", e(it))));
            }
        } else {
            arrayList = null;
        }
        Log.d("BluetoothPlugin", "getBLEDeviceCharacteristics " + string + ' ' + arrayList);
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put((JSONObject) it2.next());
            }
        }
        iCallback.onSuccess(jSONObject3.put("characteristics", jSONArray));
    }

    private final boolean e(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic.getProperties() & 8) != 0;
    }

    private final BluetoothDevice a(String str, ICallback iCallback) {
        Log.d("BluetoothPlugin", "getDevice called with address: " + str);
        if (str == null || str.length() == 0) {
            Log.e("BluetoothPlugin", "getDevice: address is null or empty");
            iCallback.onFail(R.a());
            return null;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            Log.e("BluetoothPlugin", "getDevice: invalid bluetooth address format: " + str);
            iCallback.onFail(R.a());
            return null;
        }
        try {
            BluetoothDevice remoteDevice = this.c.getRemoteDevice(str);
            Log.d("BluetoothPlugin", "getDevice: successfully created remote device for " + str);
            return remoteDevice;
        } catch (Exception e2) {
            Log.e("BluetoothPlugin", "getDevice exception for address: " + str, e2);
            iCallback.onFail(P.a());
            return null;
        }
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        int i2;
        Boolean write;
        byte[] bytes;
        byte[] bytes2;
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("serverId"));
        BluetoothGattServer bluetoothGattServer = this.g.get(strA);
        if (bluetoothGattServer == null) {
            iCallback.onFail(L.a());
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("service");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail(R.a());
            return;
        }
        BluetoothService bluetoothService = (BluetoothService) this.b.fromJson(jSONObjectOptJSONObject.toString(), BluetoothService.class);
        BluetoothGattService bluetoothGattService = new BluetoothGattService(UUID.fromString(com.finogeeks.mop.bluetooth.a.a(bluetoothService.getUuid())), 0);
        b bVar = b.a;
        for (BluetoothCharacteristic bluetoothCharacteristic : bluetoothService.getCharacteristics()) {
            b bVar2 = b.a;
            CharacteristicProperties properties = bluetoothCharacteristic.getProperties();
            int iA = bVar2.a(properties != null ? Boolean.valueOf(properties.getIndicate()) : null, 32);
            b bVar3 = b.a;
            CharacteristicProperties properties2 = bluetoothCharacteristic.getProperties();
            int iA2 = iA | bVar3.a(properties2 != null ? Boolean.valueOf(properties2.getNotify()) : null, 16);
            b bVar4 = b.a;
            CharacteristicProperties properties3 = bluetoothCharacteristic.getProperties();
            int iA3 = iA2 | bVar4.a(properties3 != null ? Boolean.valueOf(properties3.getRead()) : null, 2);
            b bVar5 = b.a;
            CharacteristicProperties properties4 = bluetoothCharacteristic.getProperties();
            int iA4 = bVar5.a(properties4 != null ? Boolean.valueOf(properties4.getWrite()) : null, 8) | iA3;
            b bVar6 = b.a;
            CharacteristicProperties properties5 = bluetoothCharacteristic.getProperties();
            int iA5 = iA4 | bVar6.a(properties5 != null ? Boolean.valueOf(properties5.getWriteNoResponse()) : null, 4);
            b bVar7 = b.a;
            CharacteristicPermission permission = bluetoothCharacteristic.getPermission();
            int iA6 = bVar7.a(permission != null ? Boolean.valueOf(permission.getReadable()) : null, 1);
            b bVar8 = b.a;
            CharacteristicPermission permission2 = bluetoothCharacteristic.getPermission();
            int iA7 = iA6 | bVar8.a(permission2 != null ? Boolean.valueOf(permission2.getWriteable()) : null, 16);
            b bVar9 = b.a;
            CharacteristicPermission permission3 = bluetoothCharacteristic.getPermission();
            int iA8 = iA7 | bVar9.a(permission3 != null ? Boolean.valueOf(permission3.getReadEncryptionRequired()) : null, 2);
            b bVar10 = b.a;
            CharacteristicPermission permission4 = bluetoothCharacteristic.getPermission();
            BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(UUID.fromString(com.finogeeks.mop.bluetooth.a.a(bluetoothCharacteristic.getUuid())), iA5, iA8 | bVar10.a(permission4 != null ? Boolean.valueOf(permission4.getWriteEncryptionRequired()) : null, 32));
            if (bluetoothCharacteristic.getValue() != null) {
                if (Intrinsics.areEqual((Object) bluetoothCharacteristic.isBase64(), (Object) true)) {
                    bytes2 = Base64.decode(bluetoothCharacteristic.getValue(), 0);
                } else {
                    String value = bluetoothCharacteristic.getValue();
                    Charset charset = Charsets.UTF_8;
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    bytes2 = value.getBytes(charset);
                    Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                }
                bluetoothGattCharacteristic.setValue(bytes2);
            }
            List<CharacteristicDescriptor> descriptors = bluetoothCharacteristic.getDescriptors();
            if (descriptors != null) {
                for (CharacteristicDescriptor characteristicDescriptor : descriptors) {
                    b bVar11 = b.a;
                    DescriptorPermission permission5 = characteristicDescriptor.getPermission();
                    int iA9 = bVar11.a(permission5 != null ? permission5.getRead() : null, 1);
                    b bVar12 = b.a;
                    DescriptorPermission permission6 = characteristicDescriptor.getPermission();
                    if (permission6 != null) {
                        write = permission6.getWrite();
                        i2 = 16;
                    } else {
                        i2 = 16;
                        write = null;
                    }
                    BluetoothGattDescriptor bluetoothGattDescriptor = new BluetoothGattDescriptor(UUID.fromString(com.finogeeks.mop.bluetooth.a.a(characteristicDescriptor.getUuid())), iA9 | bVar12.a(write, i2));
                    Log.d("BluetoothPlugin", "addBLEPeripheralService it.value:" + characteristicDescriptor.getValue());
                    if (characteristicDescriptor.getValue() != null) {
                        Log.d("BluetoothPlugin", "addBLEPeripheralService it.value.decode:" + Base64.decode(characteristicDescriptor.getValue(), 0));
                        if (Intrinsics.areEqual((Object) characteristicDescriptor.isBase64(), (Object) true)) {
                            bytes = Base64.decode(characteristicDescriptor.getValue(), 0);
                        } else {
                            String value2 = characteristicDescriptor.getValue();
                            Charset charset2 = Charsets.UTF_8;
                            if (value2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                            bytes = value2.getBytes(charset2);
                            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                        }
                        bluetoothGattDescriptor.setValue(bytes);
                    }
                    bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor);
                }
            }
            bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic);
        }
        bluetoothGattServer.addService(bluetoothGattService);
        Log.d("BluetoothPlugin", "addBlePeripheralService:" + strA + ',' + jSONObjectOptJSONObject);
        iCallback.onSuccess(G.a());
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        v vVar = new v(new u(jSONObject, iCallback), iCallback);
        AppletScopeManager appletScopeManager = new AppletScopeManager(this.a, str);
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_BLUETOOTH);
        appletScopeManager.requestScope(this.F, scopeRequest, new w(iCallback, vVar));
    }

    static /* synthetic */ void a(BluetoothPlugin bluetoothPlugin, JSONObject jSONObject, ICallback iCallback, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        bluetoothPlugin.a(jSONObject, iCallback, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject, ICallback iCallback, int i2) {
        Log.d("BluetoothPlugin", "readBLECharacteristicValue param:" + jSONObject);
        String strOptString = jSONObject.optString("deviceId");
        if (strOptString == null || strOptString.length() == 0) {
            iCallback.onFail(X.a());
            return;
        }
        Log.d("BluetoothPlugin", "readBLECharacteristicValue bluetoothGatts:[" + CollectionsKt.joinToString$default(this.i.keySet(), null, null, null, 0, null, null, 63, null) + "] deviceId:" + strOptString);
        BluetoothGatt bluetoothGatt = this.i.get(strOptString);
        if (bluetoothGatt == null) {
            iCallback.onFail(N.a());
            return;
        }
        String strA = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("serviceId"));
        if (strA == null || strA.length() == 0) {
            iCallback.onFail(X.a());
            return;
        }
        String strA2 = com.finogeeks.mop.bluetooth.a.a(jSONObject.optString("characteristicId"));
        if (strA2 == null || strA2.length() == 0) {
            iCallback.onFail(X.a());
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(strA));
        if (service == null) {
            iCallback.onFail(L.a());
            return;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(strA2));
        if (characteristic == null) {
            iCallback.onFail(M.a());
            return;
        }
        if (!c(characteristic)) {
            iCallback.onFail(O.a());
            return;
        }
        if (bluetoothGatt.readCharacteristic(characteristic)) {
            this.o = iCallback;
            return;
        }
        r rVar = new r(jSONObject, iCallback, i2);
        if (i2 == 0) {
            this.p.add(rVar);
        } else if (i2 > 3) {
            iCallback.onFail(Q.a());
        } else {
            this.p.add(0, rVar);
            this.m.postDelayed(rVar, 200L);
        }
    }

    public final void a(boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("available", z2).put("discovering", z3);
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPut, "JSONObject().put(\"availa…iscovering\", discovering)");
        a("onBeaconServiceChange", jSONObjectPut);
    }

    private final void a(String str, String str2, ICallback iCallback, Function1<? super Boolean, Unit> function1) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, str);
        ScopeRequest scopeRequest = new ScopeRequest();
        scopeRequest.addScope(AppletScopeBean.SCOPE_BLUETOOTH);
        appletScopeManager.requestScope(this.F, scopeRequest, new s(function1, iCallback));
    }

    private final boolean a(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return (bluetoothGattCharacteristic.getProperties() & 32) != 0;
    }
}
