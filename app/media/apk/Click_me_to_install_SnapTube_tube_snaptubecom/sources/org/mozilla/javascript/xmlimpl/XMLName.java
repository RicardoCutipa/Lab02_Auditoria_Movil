package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xmlimpl.XmlNode;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class XMLName extends Ref {
    static final long serialVersionUID = 3832176310755686977L;
    private boolean isAttributeName;
    private boolean isDescendants;
    private XmlNode.QName qname;
    private XMLObjectImpl xmlObject;

    private XMLName() {
    }

    public static boolean accept(Object obj) {
        try {
            String scriptRuntime = ScriptRuntime.toString(obj);
            int length = scriptRuntime.length();
            if (length == 0 || !isNCNameStartChar(scriptRuntime.charAt(0))) {
                return false;
            }
            for (int i = 1; i != length; i++) {
                if (!isNCNameChar(scriptRuntime.charAt(i))) {
                    return false;
                }
            }
            return true;
        } catch (EcmaError e) {
            if ("TypeError".equals(e.getName())) {
                return false;
            }
            throw e;
        }
    }

    private void addAttributes(XMLList xMLList, XML xml) {
        addMatchingAttributes(xMLList, xml);
    }

    private void addDescendantAttributes(XMLList xMLList, XML xml) {
        if (xml.isElement()) {
            addMatchingAttributes(xMLList, xml);
            for (XML xml2 : xml.getChildren()) {
                addDescendantAttributes(xMLList, xml2);
            }
        }
    }

    private void addDescendantChildren(XMLList xMLList, XML xml) {
        if (xml.isElement()) {
            XML[] children = xml.getChildren();
            for (int i = 0; i < children.length; i++) {
                if (matches(children[i])) {
                    xMLList.addToList(children[i]);
                }
                addDescendantChildren(xMLList, children[i]);
            }
        }
    }

    public static XMLName create(String str, String str2) {
        if (str2 != null) {
            int length = str2.length();
            if (length != 0) {
                char charAt = str2.charAt(0);
                if (charAt == '*') {
                    if (length == 1) {
                        return formStar();
                    }
                } else if (charAt == '@') {
                    XMLName formProperty = formProperty("", str2.substring(1));
                    formProperty.setAttributeName();
                    return formProperty;
                }
            }
            return formProperty(str, str2);
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public static XMLName formProperty(XmlNode.Namespace namespace, String str) {
        if (str != null && str.equals("*")) {
            str = null;
        }
        XMLName xMLName = new XMLName();
        xMLName.qname = XmlNode.QName.create(namespace, str);
        return xMLName;
    }

    public static XMLName formStar() {
        XMLName xMLName = new XMLName();
        xMLName.qname = XmlNode.QName.create(null, null);
        return xMLName;
    }

    private static boolean isNCNameChar(int i) {
        if ((i & (-128)) == 0) {
            if (i >= 97) {
                if (i > 122) {
                    return false;
                }
                return true;
            } else if (i >= 65) {
                if (i > 90 && i != 95) {
                    return false;
                }
                return true;
            } else if (i >= 48) {
                if (i > 57) {
                    return false;
                }
                return true;
            } else if (i != 45 && i != 46) {
                return false;
            } else {
                return true;
            }
        } else if ((i & (-8192)) == 0) {
            if (!isNCNameStartChar(i) && i != 183 && (768 > i || i > 879)) {
                return false;
            }
            return true;
        } else if (!isNCNameStartChar(i) && (8255 > i || i > 8256)) {
            return false;
        } else {
            return true;
        }
    }

    private static boolean isNCNameStartChar(int i) {
        if ((i & (-128)) == 0) {
            if (i >= 97) {
                return i <= 122;
            } else if (i >= 65) {
                return i <= 90 || i == 95;
            }
        } else if ((i & (-8192)) == 0) {
            return (192 <= i && i <= 214) || (216 <= i && i <= 246) || ((248 <= i && i <= 767) || ((880 <= i && i <= 893) || 895 <= i));
        }
        return (8204 <= i && i <= 8205) || (8304 <= i && i <= 8591) || ((11264 <= i && i <= 12271) || ((12289 <= i && i <= 55295) || ((63744 <= i && i <= 64975) || ((65008 <= i && i <= 65533) || (65536 <= i && i <= 983039)))));
    }

    public void addDescendants(XMLList xMLList, XML xml) {
        if (isAttributeName()) {
            matchDescendantAttributes(xMLList, xml);
        } else {
            matchDescendantChildren(xMLList, xml);
        }
    }

    public void addMatches(XMLList xMLList, XML xml) {
        if (isDescendants()) {
            addDescendants(xMLList, xml);
        } else if (isAttributeName()) {
            addAttributes(xMLList, xml);
        } else {
            XML[] children = xml.getChildren();
            if (children != null) {
                for (int i = 0; i < children.length; i++) {
                    if (matches(children[i])) {
                        xMLList.addToList(children[i]);
                    }
                }
            }
            xMLList.setTargets(xml, toQname());
        }
    }

    public void addMatchingAttributes(XMLList xMLList, XML xml) {
        if (xml.isElement()) {
            XML[] attributes = xml.getAttributes();
            for (int i = 0; i < attributes.length; i++) {
                if (matches(attributes[i])) {
                    xMLList.addToList(attributes[i]);
                }
            }
        }
    }

    @Override // org.mozilla.javascript.Ref
    public boolean delete(Context context) {
        XMLObjectImpl xMLObjectImpl = this.xmlObject;
        if (xMLObjectImpl == null) {
            return true;
        }
        xMLObjectImpl.deleteXMLProperty(this);
        return !this.xmlObject.hasXMLProperty(this);
    }

    @Override // org.mozilla.javascript.Ref
    public Object get(Context context) {
        XMLObjectImpl xMLObjectImpl = this.xmlObject;
        if (xMLObjectImpl != null) {
            return xMLObjectImpl.getXMLProperty(this);
        }
        throw ScriptRuntime.undefReadError(Undefined.instance, toString());
    }

    public XMLList getMyValueOn(XML xml) {
        XMLList newXMLList = xml.newXMLList();
        addMatches(newXMLList, xml);
        return newXMLList;
    }

    @Override // org.mozilla.javascript.Ref
    public boolean has(Context context) {
        XMLObjectImpl xMLObjectImpl = this.xmlObject;
        if (xMLObjectImpl == null) {
            return false;
        }
        return xMLObjectImpl.hasXMLProperty(this);
    }

    public void initXMLObject(XMLObjectImpl xMLObjectImpl) {
        if (xMLObjectImpl != null) {
            if (this.xmlObject == null) {
                this.xmlObject = xMLObjectImpl;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalArgumentException();
    }

    public boolean isAttributeName() {
        return this.isAttributeName;
    }

    public boolean isDescendants() {
        return this.isDescendants;
    }

    public String localName() {
        if (this.qname.getLocalName() == null) {
            return "*";
        }
        return this.qname.getLocalName();
    }

    public XMLList matchDescendantAttributes(XMLList xMLList, XML xml) {
        xMLList.setTargets(xml, null);
        addDescendantAttributes(xMLList, xml);
        return xMLList;
    }

    public XMLList matchDescendantChildren(XMLList xMLList, XML xml) {
        xMLList.setTargets(xml, null);
        addDescendantChildren(xMLList, xml);
        return xMLList;
    }

    public final boolean matches(XML xml) {
        String str;
        XmlNode.QName nodeQname = xml.getNodeQname();
        if (nodeQname.getNamespace() != null) {
            str = nodeQname.getNamespace().getUri();
        } else {
            str = null;
        }
        if (this.isAttributeName) {
            if (!xml.isAttribute()) {
                return false;
            }
            if ((uri() == null || uri().equals(str)) && (localName().equals("*") || localName().equals(nodeQname.getLocalName()))) {
                return true;
            }
            return false;
        }
        if (uri() == null || (xml.isElement() && uri().equals(str))) {
            if (localName().equals("*")) {
                return true;
            }
            if (xml.isElement() && localName().equals(nodeQname.getLocalName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean matchesElement(XmlNode.QName qName) {
        if (uri() == null || uri().equals(qName.getNamespace().getUri())) {
            if (!localName().equals("*") && !localName().equals(qName.getLocalName())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean matchesLocalName(String str) {
        if (!localName().equals("*") && !localName().equals(str)) {
            return false;
        }
        return true;
    }

    @Override // org.mozilla.javascript.Ref
    public Object set(Context context, Object obj) {
        XMLObjectImpl xMLObjectImpl = this.xmlObject;
        if (xMLObjectImpl != null) {
            if (!this.isDescendants) {
                xMLObjectImpl.putXMLProperty(this, obj);
                return obj;
            }
            throw Kit.codeBug();
        }
        throw ScriptRuntime.undefWriteError(Undefined.instance, toString(), obj);
    }

    public void setAttributeName() {
        this.isAttributeName = true;
    }

    @Deprecated
    public void setIsDescendants() {
        this.isDescendants = true;
    }

    public void setMyValueOn(XML xml, Object obj) {
        XMLObjectImpl makeXmlFromString;
        if (obj == null) {
            obj = "null";
        } else if (obj instanceof Undefined) {
            obj = "undefined";
        }
        if (isAttributeName()) {
            xml.setAttribute(this, obj);
        } else if (uri() == null && localName().equals("*")) {
            xml.setChildren(obj);
        } else {
            if (obj instanceof XMLObjectImpl) {
                XMLObjectImpl xMLObjectImpl = (XMLObjectImpl) obj;
                boolean z = xMLObjectImpl instanceof XML;
                makeXmlFromString = xMLObjectImpl;
                if (z) {
                    boolean isAttribute = ((XML) xMLObjectImpl).isAttribute();
                    makeXmlFromString = xMLObjectImpl;
                    if (isAttribute) {
                        makeXmlFromString = xml.makeXmlFromString(this, xMLObjectImpl.toString());
                    }
                }
                if (makeXmlFromString instanceof XMLList) {
                    for (int i = 0; i < makeXmlFromString.length(); i++) {
                        XMLList xMLList = (XMLList) makeXmlFromString;
                        XML item = xMLList.item(i);
                        if (item.isAttribute()) {
                            xMLList.replace(i, xml.makeXmlFromString(this, item.toString()));
                        }
                    }
                }
            } else {
                makeXmlFromString = xml.makeXmlFromString(this, ScriptRuntime.toString(obj));
            }
            XMLList propertyList = xml.getPropertyList(this);
            if (propertyList.length() == 0) {
                xml.appendChild(makeXmlFromString);
                return;
            }
            for (int i2 = 1; i2 < propertyList.length(); i2++) {
                xml.removeChild(propertyList.item(i2).childIndex());
            }
            xml.replace(propertyList.item(0).childIndex(), makeXmlFromString);
        }
    }

    public final XmlNode.QName toQname() {
        return this.qname;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.isDescendants) {
            sb.append("..");
        }
        if (this.isAttributeName) {
            sb.append('@');
        }
        if (uri() == null) {
            sb.append('*');
            if (localName().equals("*")) {
                return sb.toString();
            }
        } else {
            sb.append('\"');
            sb.append(uri());
            sb.append('\"');
        }
        sb.append(':');
        sb.append(localName());
        return sb.toString();
    }

    public String uri() {
        if (this.qname.getNamespace() == null) {
            return null;
        }
        return this.qname.getNamespace().getUri();
    }

    public static XMLName formProperty(String str, String str2) {
        return formProperty(XmlNode.Namespace.create(str), str2);
    }

    public static XMLName create(XmlNode.QName qName, boolean z, boolean z2) {
        XMLName xMLName = new XMLName();
        xMLName.qname = qName;
        xMLName.isAttributeName = z;
        xMLName.isDescendants = z2;
        return xMLName;
    }

    @Deprecated
    public static XMLName create(XmlNode.QName qName) {
        return create(qName, false, false);
    }
}
