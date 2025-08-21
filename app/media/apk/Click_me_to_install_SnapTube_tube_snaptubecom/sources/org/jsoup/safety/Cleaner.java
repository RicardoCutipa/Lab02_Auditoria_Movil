package org.jsoup.safety;

import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
/* loaded from: classes5.dex */
public class Cleaner {
    public final Safelist a;

    /* loaded from: classes5.dex */
    public final class b implements NodeVisitor {
        public int a;
        public final Element b;
        public Element c;

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (Cleaner.this.a.c(element.normalName())) {
                    c d = Cleaner.this.d(element);
                    Element element2 = d.a;
                    this.c.appendChild(element2);
                    this.a += d.b;
                    this.c = element2;
                } else if (node != this.b) {
                    this.a++;
                }
            } else if (node instanceof TextNode) {
                this.c.appendChild(new TextNode(((TextNode) node).getWholeText()));
            } else if ((node instanceof DataNode) && Cleaner.this.a.c(node.parent().nodeName())) {
                this.c.appendChild(new DataNode(((DataNode) node).getWholeData()));
            } else {
                this.a++;
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i) {
            if ((node instanceof Element) && Cleaner.this.a.c(node.nodeName())) {
                this.c = this.c.parent();
            }
        }

        public b(Element element, Element element2) {
            this.a = 0;
            this.b = element;
            this.c = element2;
        }
    }

    /* loaded from: classes5.dex */
    public static class c {
        public Element a;
        public int b;

        public c(Element element, int i) {
            this.a = element;
            this.b = i;
        }
    }

    public Cleaner(Safelist safelist) {
        Validate.notNull(safelist);
        this.a = safelist;
    }

    public final int c(Element element, Element element2) {
        b bVar = new b(element, element2);
        NodeTraversor.traverse(bVar, element);
        return bVar.a;
    }

    public Document clean(Document document) {
        Validate.notNull(document);
        Document createShell = Document.createShell(document.baseUri());
        c(document.body(), createShell.body());
        createShell.outputSettings(document.outputSettings().clone());
        return createShell;
    }

    public final c d(Element element) {
        String tagName = element.tagName();
        Attributes attributes = new Attributes();
        Element element2 = new Element(Tag.valueOf(tagName), element.baseUri(), attributes);
        Iterator<Attribute> it2 = element.attributes().iterator();
        int i = 0;
        while (it2.hasNext()) {
            Attribute next = it2.next();
            if (this.a.b(tagName, element, next)) {
                attributes.put(next);
            } else {
                i++;
            }
        }
        attributes.addAll(this.a.a(tagName));
        return new c(element2, i);
    }

    public boolean isValid(Document document) {
        Validate.notNull(document);
        if (c(document.body(), Document.createShell(document.baseUri()).body()) == 0 && document.head().childNodes().isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isValidBodyHtml(String str) {
        Document createShell = Document.createShell("");
        Document createShell2 = Document.createShell("");
        ParseErrorList tracking = ParseErrorList.tracking(1);
        createShell2.body().insertChildren(0, Parser.parseFragment(str, createShell2.body(), "", tracking));
        if (c(createShell2.body(), createShell.body()) == 0 && tracking.isEmpty()) {
            return true;
        }
        return false;
    }

    @Deprecated
    public Cleaner(Whitelist whitelist) {
        Validate.notNull(whitelist);
        this.a = whitelist;
    }
}
