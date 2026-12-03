package com.dothantech.data;

import android.text.TextUtils;
import android.util.Xml;
import com.dothantech.common.ab;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class DzTagObject {
    public static final String XmlSerializerIndent = "    ";
    public static final String XmlSerializerNewLine = "\r\n";
    protected static final com.dothantech.common.e<DzTagObject> sEmptyChildren = new com.dothantech.common.e<>();
    public com.dothantech.common.e<DzTagObject> Children;
    public final String TagName;
    public a TagType;
    public String TagValue;

    public enum a {
        Attribute,
        Property,
        Container
    }

    public DzTagObject(String str) {
        this.TagValue = null;
        this.TagType = a.Property;
        this.Children = null;
        this.TagName = str;
    }

    public DzTagObject(String str, String str2, a aVar) {
        this.TagValue = null;
        a aVar2 = a.Property;
        this.Children = null;
        this.TagName = str;
        this.TagValue = str2;
        this.TagType = aVar;
    }

    public int hashCode() {
        return this.TagName.hashCode();
    }

    public static DzTagObject load(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next;
        if (!nextUntil(xmlPullParser, 2)) {
            return null;
        }
        DzTagObject dzTagObject = new DzTagObject(xmlPullParser.getName());
        int attributeCount = xmlPullParser.getAttributeCount();
        if (attributeCount > 0) {
            dzTagObject.Children = new com.dothantech.common.e<>();
            for (int i = 0; i < attributeCount; i++) {
                dzTagObject.Children.add(new DzTagObject(xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i), a.Attribute));
            }
        }
        do {
            next = xmlPullParser.next();
        } while (next == 9);
        if (next == 3) {
            dzTagObject.TagValue = "";
            return dzTagObject;
        }
        if (next == 4) {
            dzTagObject.TagValue = xmlPullParser.getText();
            next = xmlPullParser.next();
            if (next == 3) {
                return dzTagObject;
            }
            dzTagObject.TagValue = null;
        }
        while (next != 1) {
            if (next == 2) {
                DzTagObject dzTagObjectLoad = load(xmlPullParser);
                if (dzTagObjectLoad == null) {
                    return null;
                }
                if (dzTagObject.Children == null) {
                    dzTagObject.Children = new com.dothantech.common.e<>();
                }
                dzTagObject.Children.add(dzTagObjectLoad);
                dzTagObject.TagType = a.Container;
            } else {
                if (next == 3) {
                    break;
                }
                if (next != 4 && next != 9) {
                    return null;
                }
            }
            next = xmlPullParser.next();
        }
        return dzTagObject;
    }

    public static DzTagObject load(InputStream inputStream) throws XmlPullParserException {
        if (inputStream == null) {
            return null;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, "UTF-8");
            return load(xmlPullParserNewPullParser);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static DzTagObject load(String str) throws XmlPullParserException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setInput(new FileInputStream(str), "UTF-8");
            return load(xmlPullParserNewPullParser);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static DzTagObject valueOf(String str) throws XmlPullParserException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(byteArrayInputStream, "UTF-8");
        return load(xmlPullParserNewPullParser);
    }

    public boolean save(XmlSerializer xmlSerializer, String str) throws IOException {
        if (str != null) {
            xmlSerializer.text(str);
        }
        xmlSerializer.startTag(null, this.TagName);
        com.dothantech.common.e<DzTagObject> eVar = this.Children;
        if (eVar != null) {
            for (DzTagObject dzTagObject : eVar) {
                if (!dzTagObject.isAttribute()) {
                    break;
                }
                xmlSerializer.attribute(null, dzTagObject.TagName, ab.b(dzTagObject.TagValue));
            }
        }
        if (this.TagType == a.Container) {
            if (str != null) {
                xmlSerializer.text(XmlSerializerNewLine);
            }
            String str2 = str == null ? null : str + XmlSerializerIndent;
            for (DzTagObject dzTagObject2 : this.Children) {
                if (!dzTagObject2.isAttribute() && !dzTagObject2.save(xmlSerializer, str2)) {
                    return false;
                }
            }
            if (str != null) {
                xmlSerializer.text(str);
            }
        } else {
            xmlSerializer.text(ab.b(this.TagValue));
        }
        xmlSerializer.endTag(null, this.TagName);
        if (str == null) {
            return true;
        }
        xmlSerializer.text(XmlSerializerNewLine);
        return true;
    }

    public boolean save(OutputStream outputStream, String str) throws IOException {
        if (outputStream == null) {
            return false;
        }
        try {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(outputStream, "UTF-8");
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            if (str != null) {
                xmlSerializerNewSerializer.text(XmlSerializerNewLine);
            }
            if (!save(xmlSerializerNewSerializer, str)) {
                return false;
            }
            xmlSerializerNewSerializer.endDocument();
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean save(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(new FileOutputStream(str), "UTF-8");
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            xmlSerializerNewSerializer.text(XmlSerializerNewLine);
            if (!save(xmlSerializerNewSerializer, "")) {
                return false;
            }
            xmlSerializerNewSerializer.endDocument();
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String toString() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, "UTF-8");
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            if (!save(xmlSerializerNewSerializer, (String) null)) {
                return null;
            }
            xmlSerializerNewSerializer.endDocument();
            return byteArrayOutputStream.toString("UTF-8");
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean isAttribute() {
        return this.TagType == a.Attribute;
    }

    public String getProperty(String str) {
        return getProperty(str, true);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0013 A[SYNTHETIC] */
    public String getProperty(String str, boolean z) {
        if (this.Children == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (DzTagObject dzTagObject : this.Children) {
            int i = g.a[dzTagObject.TagType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    continue;
                } else if (str.equalsIgnoreCase(dzTagObject.TagName)) {
                    return dzTagObject.TagValue;
                }
            } else if (!z) {
                continue;
            } else if (str.equalsIgnoreCase(dzTagObject.TagName)) {
                return dzTagObject.TagValue;
            }
        }
        return null;
    }

    public String getContent() {
        String property = getProperty("Content");
        return TextUtils.isEmpty(property) ? this.TagValue : property;
    }

    public com.dothantech.common.e<DzTagObject> safeChildren() {
        com.dothantech.common.e<DzTagObject> eVar = this.Children;
        return eVar == null ? sEmptyChildren : eVar;
    }

    public DzTagObject getChild(String str) {
        if (this.Children == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (DzTagObject dzTagObject : this.Children) {
            if (str.equalsIgnoreCase(dzTagObject.TagName)) {
                return dzTagObject;
            }
        }
        return null;
    }

    public com.dothantech.common.e<DzTagObject> getChildren(String str) {
        com.dothantech.common.e<DzTagObject> eVar = new com.dothantech.common.e<>();
        if (this.Children == null || TextUtils.isEmpty(str)) {
            return eVar;
        }
        for (DzTagObject dzTagObject : this.Children) {
            if (str.equalsIgnoreCase(dzTagObject.TagName)) {
                eVar.add(dzTagObject);
            }
        }
        return eVar;
    }

    public static boolean nextUntil(XmlPullParser xmlPullParser, int i) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (eventType != i) {
            if (eventType == 1) {
                return false;
            }
            eventType = xmlPullParser.next();
        }
        return true;
    }
}
