package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import javax.annotation.Nullable;
import o.r14;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.helper.DataUtil;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
/* loaded from: classes5.dex */
public class Document extends Element {
    public static final Evaluator q = new Evaluator.Tag("title");
    public Connection k;
    public OutputSettings l;
    public Parser m;
    public QuirksMode n;

    /* renamed from: o  reason: collision with root package name */
    public final String f700o;
    public boolean p;

    /* loaded from: classes5.dex */
    public static class OutputSettings implements Cloneable {
        public Entities.CoreCharset d;
        public Entities.EscapeMode a = Entities.EscapeMode.base;
        public Charset b = DataUtil.UTF_8;
        public final ThreadLocal c = new ThreadLocal();
        public boolean e = true;
        public boolean f = false;
        public int g = 1;
        public Syntax h = Syntax.html;

        /* loaded from: classes5.dex */
        public enum Syntax {
            html,
            xml
        }

        public CharsetEncoder a() {
            CharsetEncoder charsetEncoder = (CharsetEncoder) this.c.get();
            if (charsetEncoder == null) {
                return b();
            }
            return charsetEncoder;
        }

        public CharsetEncoder b() {
            CharsetEncoder newEncoder = this.b.newEncoder();
            this.c.set(newEncoder);
            this.d = Entities.CoreCharset.byName(newEncoder.charset().name());
            return newEncoder;
        }

        public Charset charset() {
            return this.b;
        }

        public Entities.EscapeMode escapeMode() {
            return this.a;
        }

        public int indentAmount() {
            return this.g;
        }

        public boolean outline() {
            return this.f;
        }

        public boolean prettyPrint() {
            return this.e;
        }

        public Syntax syntax() {
            return this.h;
        }

        public OutputSettings charset(Charset charset) {
            this.b = charset;
            return this;
        }

        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.charset(this.b.name());
                outputSettings.a = Entities.EscapeMode.valueOf(this.a.name());
                return outputSettings;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        public OutputSettings escapeMode(Entities.EscapeMode escapeMode) {
            this.a = escapeMode;
            return this;
        }

        public OutputSettings indentAmount(int i) {
            Validate.isTrue(i >= 0);
            this.g = i;
            return this;
        }

        public OutputSettings outline(boolean z) {
            this.f = z;
            return this;
        }

        public OutputSettings prettyPrint(boolean z) {
            this.e = z;
            return this;
        }

        public OutputSettings syntax(Syntax syntax) {
            this.h = syntax;
            return this;
        }

        public OutputSettings charset(String str) {
            charset(Charset.forName(str));
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document(String str) {
        super(Tag.valueOf("#root", ParseSettings.htmlDefault), str);
        this.l = new OutputSettings();
        this.n = QuirksMode.noQuirks;
        this.p = false;
        this.f700o = str;
        this.m = Parser.htmlParser();
    }

    public static Document createShell(String str) {
        Validate.notNull(str);
        Document document = new Document(str);
        document.m = document.parser();
        Element appendElement = document.appendElement("html");
        appendElement.appendElement("head");
        appendElement.appendElement("body");
        return document;
    }

    public final void J() {
        if (this.p) {
            OutputSettings.Syntax syntax = outputSettings().syntax();
            if (syntax == OutputSettings.Syntax.html) {
                Element selectFirst = selectFirst("meta[charset]");
                if (selectFirst != null) {
                    selectFirst.attr("charset", charset().displayName());
                } else {
                    head().appendElement("meta").attr("charset", charset().displayName());
                }
                select("meta[name=charset]").remove();
            } else if (syntax == OutputSettings.Syntax.xml) {
                Node node = (Node) h().get(0);
                if (node instanceof XmlDeclaration) {
                    XmlDeclaration xmlDeclaration = (XmlDeclaration) node;
                    if (xmlDeclaration.name().equals("xml")) {
                        xmlDeclaration.attr("encoding", charset().displayName());
                        if (xmlDeclaration.hasAttr("version")) {
                            xmlDeclaration.attr("version", "1.0");
                            return;
                        }
                        return;
                    }
                    XmlDeclaration xmlDeclaration2 = new XmlDeclaration("xml", false);
                    xmlDeclaration2.attr("version", "1.0");
                    xmlDeclaration2.attr("encoding", charset().displayName());
                    prependChild(xmlDeclaration2);
                    return;
                }
                XmlDeclaration xmlDeclaration3 = new XmlDeclaration("xml", false);
                xmlDeclaration3.attr("version", "1.0");
                xmlDeclaration3.attr("encoding", charset().displayName());
                prependChild(xmlDeclaration3);
            }
        }
    }

    public final Element K() {
        for (Element element : A()) {
            if (element.normalName().equals("html")) {
                return element;
            }
        }
        return appendElement("html");
    }

    public final void L(String str, Element element) {
        Elements elementsByTag = getElementsByTag(str);
        Element first = elementsByTag.first();
        if (elementsByTag.size() > 1) {
            ArrayList<Node> arrayList = new ArrayList();
            for (int i = 1; i < elementsByTag.size(); i++) {
                Element element2 = elementsByTag.get(i);
                arrayList.addAll(element2.h());
                element2.remove();
            }
            for (Node node : arrayList) {
                first.appendChild(node);
            }
        }
        if (first.parent() != null && !first.parent().equals(element)) {
            element.appendChild(first);
        }
    }

    public final void M(Element element) {
        ArrayList arrayList = new ArrayList();
        for (Node node : element.f) {
            if (node instanceof TextNode) {
                TextNode textNode = (TextNode) node;
                if (!textNode.isBlank()) {
                    arrayList.add(textNode);
                }
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Node node2 = (Node) arrayList.get(size);
            element.q(node2);
            body().prependChild(new TextNode(" "));
            body().prependChild(node2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.jsoup.nodes.Element body() {
        /*
            r5 = this;
            org.jsoup.nodes.Element r0 = r5.K()
            java.util.List r1 = r0.A()
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "body"
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()
            org.jsoup.nodes.Element r2 = (org.jsoup.nodes.Element) r2
            java.lang.String r4 = r2.normalName()
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L30
            java.lang.String r3 = "frameset"
            java.lang.String r4 = r2.normalName()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto Lc
        L30:
            return r2
        L31:
            org.jsoup.nodes.Element r0 = r0.appendElement(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.Document.body():org.jsoup.nodes.Element");
    }

    public void charset(Charset charset) {
        updateMetaCharsetElement(true);
        this.l.charset(charset);
        J();
    }

    public Connection connection() {
        Connection connection = this.k;
        return connection == null ? Jsoup.newSession() : connection;
    }

    public Element createElement(String str) {
        return new Element(Tag.valueOf(str, ParseSettings.preserveCase), baseUri());
    }

    @Nullable
    public DocumentType documentType() {
        for (Node node : this.f) {
            if (node instanceof DocumentType) {
                return (DocumentType) node;
            }
            if (!(node instanceof r14)) {
                return null;
            }
        }
        return null;
    }

    public Element head() {
        Element K = K();
        for (Element element : K.A()) {
            if (element.normalName().equals("head")) {
                return element;
            }
        }
        return K.prependElement("head");
    }

    public String location() {
        return this.f700o;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public String nodeName() {
        return "#document";
    }

    public Document normalise() {
        Element K = K();
        Element head = head();
        body();
        M(head);
        M(K);
        M(this);
        L("head", K);
        L("body", K);
        J();
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public String outerHtml() {
        return super.html();
    }

    public OutputSettings outputSettings() {
        return this.l;
    }

    public Parser parser() {
        return this.m;
    }

    public QuirksMode quirksMode() {
        return this.n;
    }

    @Override // org.jsoup.nodes.Element
    public Element text(String str) {
        body().text(str);
        return this;
    }

    public String title() {
        Element selectFirst = head().selectFirst(q);
        return selectFirst != null ? StringUtil.normaliseWhitespace(selectFirst.text()).trim() : "";
    }

    public void updateMetaCharsetElement(boolean z) {
        this.p = z;
    }

    public Document outputSettings(OutputSettings outputSettings) {
        Validate.notNull(outputSettings);
        this.l = outputSettings;
        return this;
    }

    public Document parser(Parser parser) {
        this.m = parser;
        return this;
    }

    public Document quirksMode(QuirksMode quirksMode) {
        this.n = quirksMode;
        return this;
    }

    public boolean updateMetaCharsetElement() {
        return this.p;
    }

    public Document connection(Connection connection) {
        Validate.notNull(connection);
        this.k = connection;
        return this;
    }

    public void title(String str) {
        Validate.notNull(str);
        Element selectFirst = head().selectFirst(q);
        if (selectFirst == null) {
            selectFirst = head().appendElement("title");
        }
        selectFirst.text(str);
    }

    public Charset charset() {
        return this.l.charset();
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    /* renamed from: clone */
    public Document mo541clone() {
        Document document = (Document) super.mo541clone();
        document.l = this.l.clone();
        return document;
    }
}
