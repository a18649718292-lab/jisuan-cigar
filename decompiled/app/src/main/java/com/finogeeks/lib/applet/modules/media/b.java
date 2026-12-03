package com.finogeeks.lib.applet.modules.media;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.x0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaDataItem.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();
    private Uri b;
    private String c;
    private ClipData.Item d;
    private String e;

    /* JADX INFO: compiled from: MediaDataItem.java */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public String c(Context context) {
        if (this.c == null && a() != null) {
            try {
                Uri uriA = a();
                String strC = s.c(context, uriA);
                this.c = strC;
                if (TextUtils.isEmpty(strC)) {
                    this.c = context.getContentResolver().getType(uriA);
                }
                if (TextUtils.isEmpty(this.c)) {
                    String strA = uriA.toString().startsWith("content://") ? s.a(context, uriA) : uriA.toString();
                    this.c = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strA.substring(strA.lastIndexOf(".") + 1));
                }
                String str = this.c;
                if (str != null) {
                    this.c = str.toLowerCase();
                }
            } catch (Exception e) {
                Log.e("MediaDataItem", "Failed to open resource input stream", e);
            }
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, 0);
        parcel.writeString(a(this.c));
        ClipData.Item item = this.d;
        if (item == null) {
            parcel.writeString("");
            parcel.writeString("");
            parcel.writeParcelable(null, 0);
        } else {
            parcel.writeString(a(item.getText()));
            parcel.writeString(a(this.d.getHtmlText()));
            parcel.writeParcelable(this.d.getUri(), 0);
        }
        parcel.writeString(a(this.e));
    }

    private b(ClipData.Item item, String str) {
        this.d = item;
        this.c = str;
    }

    private static String a(CharSequence charSequence) {
        return TextUtils.isEmpty(charSequence) ? "" : charSequence.toString();
    }

    public long b(Context context) {
        Uri uriA = a();
        if (uriA == null) {
            return 0L;
        }
        if (!uriA.toString().startsWith("content://")) {
            if (!uriA.toString().startsWith("file://")) {
                return 0L;
            }
            try {
                return new File(uriA.getPath()).length();
            } catch (Exception e) {
                Log.e("MediaDataItem", "## getFileName failed " + e.getMessage());
                return 0L;
            }
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uriA, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                return cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
            }
            if (cursorQuery == null) {
                return 0L;
            }
        } catch (Exception e2) {
            Log.e("MediaDataItem", "cursor.getString " + e2.getMessage());
            if (cursorQuery == null) {
                return 0L;
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return 0L;
    }

    public b(Uri uri) {
        this.b = uri;
    }

    private b(Parcel parcel) {
        this.b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.c = b(parcel.readString());
        String strB = b(parcel.readString());
        String strB2 = b(parcel.readString());
        Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        if (!TextUtils.isEmpty(strB) || !TextUtils.isEmpty(strB2) || uri != null) {
            this.d = new ClipData.Item(strB, strB2, null, uri);
        }
        this.e = b(parcel.readString());
    }

    public Uri a() {
        Uri uri = this.b;
        if (uri != null) {
            return uri;
        }
        ClipData.Item item = this.d;
        if (item != null) {
            return item.getUri();
        }
        return null;
    }

    public String a(Context context) {
        Uri uriA;
        if (this.e == null && a() != null && (uriA = a()) != null) {
            if (uriA.toString().startsWith("content://")) {
                String strA = s.a(context, uriA);
                this.e = strA;
                if (TextUtils.isEmpty(strA)) {
                    List<String> pathSegments = uriA.getPathSegments();
                    this.e = ((Object) pathSegments.get(pathSegments.size() - 1)) + "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(c(context));
                }
            } else if (uriA.toString().startsWith("file://")) {
                try {
                    this.e = uriA.getLastPathSegment();
                } catch (Exception e) {
                    Log.e("MediaDataItem", "## getFileName failed " + e.getMessage());
                }
                if (TextUtils.isEmpty(this.e)) {
                    this.e = null;
                }
            }
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public static List<b> a(Intent intent) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (intent != null) {
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                if (clipData.getDescription() == null || clipData.getDescription().getMimeTypeCount() == 0) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (int i = 0; i < clipData.getDescription().getMimeTypeCount(); i++) {
                        arrayList.add(clipData.getDescription().getMimeType(i));
                    }
                    if (1 == arrayList.size() && ((String) arrayList.get(0)).endsWith("/*")) {
                        arrayList = null;
                    }
                }
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    ClipData.Item itemAt = clipData.getItemAt(i2);
                    if (arrayList != null) {
                        if (i2 < arrayList.size()) {
                            str = (String) arrayList.get(i2);
                        } else {
                            str = (String) arrayList.get(0);
                        }
                        TextUtils.equals(str, "text/uri-list");
                    }
                    arrayList2.add(new b(itemAt, (String) null));
                }
            } else if (intent.getData() != null) {
                arrayList2.add(new b(intent.getData()));
            }
        }
        return arrayList2;
    }

    public static ArrayList<b> a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(b.class.getClassLoader());
        if (!bundle.containsKey("android.intent.extra.STREAM")) {
            return null;
        }
        ArrayList<b> arrayList = new ArrayList<>();
        try {
            Object obj = bundle.get("android.intent.extra.STREAM");
            if (obj instanceof Uri) {
                arrayList.add(new b((Uri) obj));
            } else if (obj instanceof List) {
                for (Object obj2 : (List) obj) {
                    if (obj2 instanceof Uri) {
                        arrayList.add(new b((Uri) obj2));
                    }
                }
            }
        } catch (Exception e) {
            Log.e("MediaDataItem", "Fail to extract the extra stream: " + e.getMessage());
        }
        return arrayList;
    }

    public static ArrayList<b> a(Context context, List<b> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<b> arrayList = new ArrayList<>();
        for (b bVar : list) {
            String strA = bVar.a(context);
            String strC = bVar.c(context);
            if (strC == null) {
                strC = "";
            }
            if ("text/vnd.android.intent".equals(strC)) {
                Log.e("MediaDataItem", "Unsupported mime type: " + strC + ", skip " + strA);
            } else if (bVar.a() != null || (!"text/plain".equals(strC) && !"text/html".equals(strC))) {
                if (bVar.a() != null) {
                    if (x0.a(context, bVar.a(), strC) == null) {
                        FLog.d("MediaDataItem", "file not found");
                    } else if (bVar.b(context) >= 1099511627776L) {
                        FLog.d("MediaDataItem", "file is too large");
                    } else {
                        arrayList.add(bVar);
                    }
                }
            }
        }
        return arrayList;
    }
}
