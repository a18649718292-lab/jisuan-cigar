package com.finogeeks.lib.applet.modules.ext;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.constraintlayout.motion.widget.Key;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.umeng.analytics.pro.bt;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a,\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\f\u001a\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a\u001a\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0001\u001a\u0010\u0010(\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\u0001\u001a\u000e\u0010)\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u0012\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010\u0001\u001a\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010&2\b\u0010+\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010-\u001a\u00020\u0015*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010&\u001a\f\u0010.\u001a\u00020\u0015*\u0004\u0018\u00010\u0017\u001a\n\u0010/\u001a\u00020\u0001*\u00020\u0017\u001a\f\u00100\u001a\u0004\u0018\u00010\u0001*\u00020\u0017\u001a\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170&*\u00020\u00172\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u001a\f\u00104\u001a\u00020\u0015*\u0004\u0018\u00010\u0017\u001a\f\u00105\u001a\u00020\"*\u0004\u0018\u00010\u0017\u001a\f\u00106\u001a\u0004\u0018\u00010\u0001*\u00020\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005\"#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0005\"\u0015\u0010\u000b\u001a\u00020\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0010\u001a\u00020\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f\"\u0015\u0010\u0012\u001a\u00020\f*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u00067"}, d2 = {"TAG", "", "extMap", "", "getExtMap", "()Ljava/util/Map;", "mimeTypeMap", "getMimeTypeMap", "multiMimeTypeMap", "", "getMultiMimeTypeMap", "GB", "", "", "getGB", "(Ljava/lang/Number;)J", "KB", "getKB", "MB", "getMB", "adjustImageOrientation", "", "srcFile", "Ljava/io/File;", "dstFile", Key.ROTATION, "", "compressImageToTargetSize", "srcFilePath", "dstFilePath", "format", "Landroid/graphics/Bitmap$CompressFormat;", "targetSize", "fixImageOrientation", "", "srcImagePath", "dstPath", "getAssociatedMimeTypesByMimeType", "", "mimeType", "getExtByMimeType", "getImageRotation", "getMimeTypeByExt", "ext", "getMimeTypesByExt", "delete", "deleteWithParent", "getFileExtension", "getMimeType", "listAllFiles", "filter", "Ljava/io/FileFilter;", "mkdirsIfNotExists", "notExists", "toBase64", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class n {
    private static final Map<String, String> a;
    private static final Map<String, List<String>> b;
    private static final Map<String, String> c;

    /* JADX INFO: compiled from: File.kt */
    static final class a extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ FileFilter b;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FileFilter fileFilter, List list) {
            super(1);
            this.b = fileFilter;
            this.c = list;
        }

        public final void a(File file) {
            File[] fileArrListFiles;
            Intrinsics.checkParameterIsNotNull(file, "file");
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File f : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(f, "f");
                if (f.isDirectory()) {
                    a(f);
                } else {
                    FileFilter fileFilter = this.b;
                    if (fileFilter == null || fileFilter.accept(f)) {
                        this.c.add(f);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            a(file);
            return Unit.INSTANCE;
        }
    }

    static {
        Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("apk", "application/vnd.android.package-archive"), TuplesKt.to("3gp", "video/3gpp"), TuplesKt.to("ai", "application/postscript"), TuplesKt.to("aif", "audio/x-aiff"), TuplesKt.to("aifc", "audio/x-aiff"), TuplesKt.to("aiff", "audio/x-aiff"), TuplesKt.to("asc", "text/plain"), TuplesKt.to("atom", "application/atom+xml"), TuplesKt.to("au", "audio/basic"), TuplesKt.to("avi", "video/x-msvideo"), TuplesKt.to("bcpio", "application/x-bcpio"), TuplesKt.to("bin", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("bmp", "image/bmp"), TuplesKt.to("cdf", "application/x-netcdf"), TuplesKt.to("cgm", "image/cgm"), TuplesKt.to("class", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("cpio", "application/x-cpio"), TuplesKt.to("cpt", "application/mac-compactpro"), TuplesKt.to("csh", "application/x-csh"), TuplesKt.to("css", "text/css"), TuplesKt.to("dcr", "application/x-director"), TuplesKt.to("dif", "video/x-dv"), TuplesKt.to("dir", "application/x-director"), TuplesKt.to("djv", "image/vnd.djvu"), TuplesKt.to("djvu", "image/vnd.djvu"), TuplesKt.to("dll", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("dmg", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("dms", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("doc", "application/msword"), TuplesKt.to("dtd", "application/xml-dtd"), TuplesKt.to("dv", "video/x-dv"), TuplesKt.to("dvi", "application/x-dvi"), TuplesKt.to("dxr", "application/x-director"), TuplesKt.to("eps", "application/postscript"), TuplesKt.to("etx", "text/x-setext"), TuplesKt.to("exe", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("ez", "application/andrew-inset"), TuplesKt.to("flv", "video/x-flv"), TuplesKt.to("gif", "image/gif"), TuplesKt.to("gram", "application/srgs"), TuplesKt.to("grxml", "application/srgs+xml"), TuplesKt.to("gtar", "application/x-gtar"), TuplesKt.to("gz", "application/x-gzip"), TuplesKt.to("hdf", "application/x-hdf"), TuplesKt.to("hqx", "application/mac-binhex40"), TuplesKt.to("htm", "text/html"), TuplesKt.to("html", "text/html"), TuplesKt.to("ice", "x-conference/x-cooltalk"), TuplesKt.to("ico", "image/x-icon"), TuplesKt.to("ics", "text/calendar"), TuplesKt.to("ief", "image/ief"), TuplesKt.to("ifb", "text/calendar"), TuplesKt.to("iges", "model/iges"), TuplesKt.to("igs", "model/iges"), TuplesKt.to("jnlp", "application/x-java-jnlp-file"), TuplesKt.to("jp2", "image/jp2"), TuplesKt.to("jpe", "image/jpeg"), TuplesKt.to("jpeg", "image/jpeg"), TuplesKt.to("jpg", "image/jpeg"), TuplesKt.to("js", "application/javascript"), TuplesKt.to("kar", "audio/midi"), TuplesKt.to("latex", "application/x-latex"), TuplesKt.to("lha", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("lzh", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("m3u", "audio/x-mpegurl"), TuplesKt.to("m4a", "audio/mp4"), TuplesKt.to("m4p", "audio/mp4"), TuplesKt.to("m4u", "video/vnd.mpegurl"), TuplesKt.to("m4v", "video/x-m4v"), TuplesKt.to("mac", "image/x-macpaint"), TuplesKt.to("man", "application/x-troff-man"), TuplesKt.to("mathml", "application/mathml+xml"), TuplesKt.to("me", "application/x-troff-me"), TuplesKt.to("mesh", "model/mesh"), TuplesKt.to("mid", "audio/midi"), TuplesKt.to("midi", "audio/midi"), TuplesKt.to("mif", "application/vnd.mif"), TuplesKt.to("mov", "video/quicktime"), TuplesKt.to("movie", "video/x-sgi-movie"), TuplesKt.to("mp2", "audio/mpeg"), TuplesKt.to("mp3", "audio/mpeg"), TuplesKt.to("mp4", "video/mp4"), TuplesKt.to("mpe", "video/mpeg"), TuplesKt.to("mpeg", "video/mpeg"), TuplesKt.to("mpg", "video/mpeg"), TuplesKt.to("mpga", "audio/mpeg"), TuplesKt.to("ms", "application/x-troff-ms"), TuplesKt.to("msh", "model/mesh"), TuplesKt.to("mxu", "video/vnd.mpegurl"), TuplesKt.to("nc", "application/x-netcdf"), TuplesKt.to("oda", "application/oda"), TuplesKt.to("ogg", "application/ogg"), TuplesKt.to("ogv", "video/ogv"), TuplesKt.to("pbm", "image/x-portable-bitmap"), TuplesKt.to("pct", "image/pict"), TuplesKt.to("pdb", "chemical/x-pdb"), TuplesKt.to("pdf", "application/pdf"), TuplesKt.to("pgm", "image/x-portable-graymap"), TuplesKt.to("pgn", "application/x-chess-pgn"), TuplesKt.to("pic", "image/pict"), TuplesKt.to("pict", "image/pict"), TuplesKt.to("png", "image/png"), TuplesKt.to("pnm", "image/x-portable-anymap"), TuplesKt.to("pnt", "image/x-macpaint"), TuplesKt.to("pntg", "image/x-macpaint"), TuplesKt.to("ppm", "image/x-portable-pixmap"), TuplesKt.to("ppt", "application/vnd.ms-powerpoint"), TuplesKt.to("ps", "application/postscript"), TuplesKt.to("qt", "video/quicktime"), TuplesKt.to("qti", "image/x-quicktime"), TuplesKt.to("qtif", "image/x-quicktime"), TuplesKt.to("ra", "audio/x-pn-realaudio"), TuplesKt.to("ram", "audio/x-pn-realaudio"), TuplesKt.to("ras", "image/x-cmu-raster"), TuplesKt.to("rdf", "application/rdf+xml"), TuplesKt.to("rgb", "image/x-rgb"), TuplesKt.to("rm", "application/vnd.rn-realmedia"), TuplesKt.to("roff", "application/x-troff"), TuplesKt.to("rtf", "text/rtf"), TuplesKt.to("rtx", "text/richtext"), TuplesKt.to("sgm", "text/sgml"), TuplesKt.to("sgml", "text/sgml"), TuplesKt.to("sh", "application/x-sh"), TuplesKt.to("shar", "application/x-shar"), TuplesKt.to("silo", "model/mesh"), TuplesKt.to("sit", "application/x-stuffit"), TuplesKt.to("skd", "application/x-koan"), TuplesKt.to("skm", "application/x-koan"), TuplesKt.to("skp", "application/x-koan"), TuplesKt.to("skt", "application/x-koan"), TuplesKt.to("smi", "application/smil"), TuplesKt.to("smil", "application/smil"), TuplesKt.to("snd", "audio/basic"), TuplesKt.to("so", FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM), TuplesKt.to("spl", "application/x-futuresplash"), TuplesKt.to("src", "application/x-wais-source"), TuplesKt.to("sv4cpio", "application/x-sv4cpio"), TuplesKt.to("sv4crc", "application/x-sv4crc"), TuplesKt.to("svg", "image/svg+xml"), TuplesKt.to("swf", "application/x-shockwave-flash"), TuplesKt.to(bt.aG, "application/x-troff"), TuplesKt.to("tar", "application/x-tar"), TuplesKt.to("tcl", "application/x-tcl"), TuplesKt.to("tex", "application/x-tex"), TuplesKt.to("texi", "application/x-texinfo"), TuplesKt.to("texinfo", "application/x-texinfo"), TuplesKt.to("tif", "image/tiff"), TuplesKt.to("tiff", "image/tiff"), TuplesKt.to("tr", "application/x-troff"), TuplesKt.to("tsv", "text/tab-separated-values"), TuplesKt.to("txt", "text/plain"), TuplesKt.to("ustar", "application/x-ustar"), TuplesKt.to("vcd", "application/x-cdlink"), TuplesKt.to("vrml", "model/vrml"), TuplesKt.to("vxml", "application/voicexml+xml"), TuplesKt.to("wav", "audio/x-wav"), TuplesKt.to("wbmp", "image/vnd.wap.wbmp"), TuplesKt.to("wbxml", "application/vnd.wap.wbxml"), TuplesKt.to("webm", "video/webm"), TuplesKt.to("wml", "text/vnd.wap.wml"), TuplesKt.to("wmlc", "application/vnd.wap.wmlc"), TuplesKt.to("wmls", "text/vnd.wap.wmlscript"), TuplesKt.to("wmlsc", "application/vnd.wap.wmlscriptc"), TuplesKt.to("wmv", "video/x-ms-wmv"), TuplesKt.to("wrl", "model/vrml"), TuplesKt.to("xbm", "image/x-xbitmap"), TuplesKt.to("xht", "application/xhtml+xml"), TuplesKt.to("xhtml", "application/xhtml+xml"), TuplesKt.to("xls", "application/vnd.ms-excel"), TuplesKt.to("xml", "application/xml"), TuplesKt.to("xpm", "image/x-xpixmap"), TuplesKt.to("xsl", "application/xsl"), TuplesKt.to("xslt", "application/xslt+xml"), TuplesKt.to("xul", "application/vnd.mozilla.xul+xml"), TuplesKt.to("xwd", "image/x-xwindowdump"), TuplesKt.to("xyz", "chemical/x-xyz"), TuplesKt.to("zip", "application/zip"), TuplesKt.to("doc", "application/msword"), TuplesKt.to("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"), TuplesKt.to("xls", "application/vnd.ms-excel"), TuplesKt.to("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"), TuplesKt.to("ppt", "application/vnd.ms-powerpoint"), TuplesKt.to("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"), TuplesKt.to("pdf", "application/pdf"), TuplesKt.to("mp3", "audio/mpeg"));
        a = mapMapOf;
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        for (Map.Entry<String, String> entry : mapMapOf.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), CollectionsKt.mutableListOf(entry.getValue())));
        }
        List<Pair> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        for (Pair pair : mutableList) {
            if (Intrinsics.areEqual((String) pair.getFirst(), "mp3")) {
                ((List) pair.getSecond()).add("audio/mp3");
                for (Pair pair2 : mutableList) {
                    if (Intrinsics.areEqual((String) pair2.getFirst(), "mp3")) {
                        ((List) pair2.getSecond()).add("audio/x-mp3");
                        for (Pair pair3 : mutableList) {
                            if (Intrinsics.areEqual((String) pair3.getFirst(), "mp3")) {
                                ((List) pair3.getSecond()).add("audio/x-mpeg");
                                for (Pair pair4 : mutableList) {
                                    if (Intrinsics.areEqual((String) pair4.getFirst(), "mp3")) {
                                        ((List) pair4.getSecond()).add("audio/x-mpg");
                                        for (Pair pair5 : mutableList) {
                                            if (Intrinsics.areEqual((String) pair5.getFirst(), "mp4")) {
                                                ((List) pair5.getSecond()).add("audio/mp4");
                                                Unit unit = Unit.INSTANCE;
                                                Map<String, List<String>> map = MapsKt.toMap(mutableList);
                                                b = map;
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Map.Entry<String, List<String>> entry2 : map.entrySet()) {
                                                    String key = entry2.getKey();
                                                    List<String> value = entry2.getValue();
                                                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                                                    Iterator<T> it = value.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList3.add(TuplesKt.to((String) it.next(), key));
                                                    }
                                                    CollectionsKt.addAll(arrayList2, arrayList3);
                                                }
                                                ArrayList arrayList4 = new ArrayList();
                                                for (Object obj : arrayList2) {
                                                    if (!Intrinsics.areEqual((String) ((Pair) obj).getFirst(), FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM)) {
                                                        arrayList4.add(obj);
                                                    }
                                                }
                                                c = MapsKt.toMap(arrayList4);
                                                return;
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final List<String> a(String mimeType) {
        Intrinsics.checkParameterIsNotNull(mimeType, "mimeType");
        String strB = b(mimeType);
        if (strB != null) {
            return d(strB);
        }
        return null;
    }

    public static final String b(String mimeType) {
        Intrinsics.checkParameterIsNotNull(mimeType, "mimeType");
        return c.get(mimeType);
    }

    public static final String c(String str) {
        return a.get(str);
    }

    public static final List<String> d(String str) {
        return b.get(str);
    }

    public static final void e(File file) {
        if (file == null || file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static final boolean f(File file) {
        if (file == null) {
            return true;
        }
        return !file.exists();
    }

    public static final String g(File toBase64) throws Throwable {
        FileInputStream fileInputStream;
        Intrinsics.checkParameterIsNotNull(toBase64, "$this$toBase64");
        String strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(toBase64);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        strEncodeToString = Base64.encodeToString(bArr, 0, fileInputStream.read(bArr), 0);
                        fileInputStream.close();
                    } catch (FileNotFoundException e) {
                        e = e;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return strEncodeToString;
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return strEncodeToString;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (FileNotFoundException e4) {
                e = e4;
                fileInputStream = null;
            } catch (IOException e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
            return strEncodeToString;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
        }
    }

    public static final String b(File getFileExtension) {
        Intrinsics.checkParameterIsNotNull(getFileExtension, "$this$getFileExtension");
        String absolutePath = getFileExtension.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "absolutePath");
        return StringsKt.substringAfterLast(absolutePath, ".", "");
    }

    public static final float c(File srcFile) {
        Intrinsics.checkParameterIsNotNull(srcFile, "srcFile");
        int iA = new com.finogeeks.lib.applet.externallib.subscaleview.d.a(srcFile.getAbsolutePath()).a("Orientation", 1);
        if (iA == 3) {
            return 180.0f;
        }
        if (iA != 6) {
            return iA != 8 ? 0.0f : 270.0f;
        }
        return 90.0f;
    }

    public static final String d(File getMimeType) {
        Intrinsics.checkParameterIsNotNull(getMimeType, "$this$getMimeType");
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(b(getMimeType));
    }

    public static final List<File> a(File listAllFiles, FileFilter fileFilter) {
        Intrinsics.checkParameterIsNotNull(listAllFiles, "$this$listAllFiles");
        ArrayList arrayList = new ArrayList();
        new a(fileFilter, arrayList).a(listAllFiles);
        return arrayList;
    }

    public static final void a(List<? extends File> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            a((File) it.next());
        }
    }

    public static final void a(File file) {
        if (file == null) {
            return;
        }
        File parentFile = file.getParentFile();
        file.delete();
        if (parentFile == null) {
            return;
        }
        String[] list = parentFile.list();
        if (list == null || list.length == 0) {
            a(parentFile);
        }
    }

    public static final void a(String str, String str2, Bitmap.CompressFormat compressFormat, long j) throws Throwable {
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2) || compressFormat == null || j < 1) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            long length = file.length();
            if (length >= 1 && length > j) {
                int iCeil = (int) Math.ceil(Math.sqrt(length / j));
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inSampleSize = iCeil;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                File file2 = new File(str2);
                com.finogeeks.lib.applet.utils.s.a(file2, bitmapDecodeFile, compressFormat, 100);
                long length2 = file2.length();
                Log.d("File", "compressImageToTargetSize sample compressed : " + length2);
                if (length2 <= j) {
                    return;
                }
                Matrix matrix = new Matrix();
                matrix.setScale(0.99f, 0.99f);
                Bitmap bitmap = bitmapDecodeFile;
                while (length2 > j) {
                    Intrinsics.checkExpressionValueIsNotNull(bitmap, "bitmap");
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    com.finogeeks.lib.applet.utils.s.a(file2, bitmap, compressFormat, 100);
                    length2 = file2.length();
                    Log.d("File", "compressImageToTargetSize fine compressed : " + length2);
                }
            }
        }
    }

    public static final boolean a(String srcImagePath, String dstPath, float f) {
        Intrinsics.checkParameterIsNotNull(srcImagePath, "srcImagePath");
        Intrinsics.checkParameterIsNotNull(dstPath, "dstPath");
        if (TextUtils.isEmpty(dstPath)) {
            FLog.d$default("File", "fixImageOrientation dstPath cannot be null", null, 4, null);
            return false;
        }
        File file = new File(srcImagePath);
        if (!file.exists()) {
            FLog.d$default("File", "fixImageOrientation Source file does not exist", null, 4, null);
            return false;
        }
        if (f == 0.0f) {
            if (!Intrinsics.areEqual(srcImagePath, dstPath)) {
                FilesKt.copyTo$default(file, new File(dstPath), true, 0, 4, null);
            }
            FLog.d$default("File", "fixImageOrientation no need adjustImageOrientation", null, 4, null);
            return true;
        }
        File file2 = new File(dstPath);
        File file3 = new File(file2.getParent(), "temp_" + file2.getName());
        try {
            FilesKt.copyTo$default(file, file3, true, 0, 4, null);
            a(file3, file2, f);
            return true;
        } catch (IOException e) {
            FLog.d("File", "fixImageOrientation Failed to copy and fix image orientation", e);
            return false;
        } finally {
            try {
                file3.delete();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    private static final void a(File file, File file2, float f) {
        FLog.d$default("File", "fixImageOrientation need adjustImageOrientation", null, 4, null);
        if (f != 0.0f) {
            Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
            Matrix matrix = new Matrix();
            matrix.postRotate(f);
            Intrinsics.checkExpressionValueIsNotNull(bitmap, "bitmap");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                bitmap.recycle();
                bitmapCreateBitmap.recycle();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }
}
