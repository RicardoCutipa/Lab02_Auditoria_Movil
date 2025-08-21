package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Token;
/* loaded from: classes5.dex */
public class XmlTreeBuilder extends b {

    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            a = iArr;
            try {
                iArr[Token.TokenType.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Token.TokenType.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Token.TokenType.Comment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Token.TokenType.Character.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Token.TokenType.Doctype.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void s(Node node) {
        a().appendChild(node);
    }

    @Override // org.jsoup.parser.b
    public ParseSettings c() {
        return ParseSettings.preserveCase;
    }

    @Override // org.jsoup.parser.b
    public void e(Reader reader, String str, Parser parser) {
        super.e(reader, str, parser);
        this.e.add(this.d);
        this.d.outputSettings().syntax(Document.OutputSettings.Syntax.xml).escapeMode(Entities.EscapeMode.xhtml).prettyPrint(false);
    }

    @Override // org.jsoup.parser.b
    public List i(String str, Element element, String str2, Parser parser) {
        return u(str, str2, parser);
    }

    @Override // org.jsoup.parser.b
    public boolean j(Token token) {
        switch (a.a[token.a.ordinal()]) {
            case 1:
                o(token.e());
                return true;
            case 2:
                v(token.d());
                return true;
            case 3:
                q(token.b());
                return true;
            case 4:
                p(token.a());
                return true;
            case 5:
                r(token.c());
                return true;
            case 6:
                return true;
            default:
                Validate.fail("Unexpected token type: " + token.a);
                return true;
        }
    }

    public Element o(Token.h hVar) {
        Tag n = n(hVar.C(), this.h);
        if (hVar.A()) {
            hVar.l.deduplicate(this.h);
        }
        Element element = new Element(n, null, this.h.b(hVar.l));
        s(element);
        if (hVar.B()) {
            if (!n.isKnownTag()) {
                n.c();
            }
        } else {
            this.e.add(element);
        }
        return element;
    }

    public void p(Token.c cVar) {
        Node textNode;
        String q = cVar.q();
        if (cVar.f()) {
            textNode = new CDataNode(q);
        } else {
            textNode = new TextNode(q);
        }
        s(textNode);
    }

    @Override // org.jsoup.parser.b
    public /* bridge */ /* synthetic */ boolean processStartTag(String str, Attributes attributes) {
        return super.processStartTag(str, attributes);
    }

    public void q(Token.d dVar) {
        XmlDeclaration asXmlDeclaration;
        Comment comment = new Comment(dVar.s());
        if (dVar.d && comment.isXmlDeclaration() && (asXmlDeclaration = comment.asXmlDeclaration()) != null) {
            comment = asXmlDeclaration;
        }
        s(comment);
    }

    public void r(Token.e eVar) {
        DocumentType documentType = new DocumentType(this.h.normalizeTag(eVar.p()), eVar.r(), eVar.s());
        documentType.setPubSysKey(eVar.q());
        s(documentType);
    }

    @Override // org.jsoup.parser.b
    /* renamed from: t */
    public XmlTreeBuilder g() {
        return new XmlTreeBuilder();
    }

    public List u(String str, String str2, Parser parser) {
        e(new StringReader(str), str2, parser);
        m();
        return this.d.childNodes();
    }

    public final void v(Token.g gVar) {
        Element element;
        String normalizeTag = this.h.normalizeTag(gVar.b);
        int size = this.e.size();
        int i = size - 1 >= 256 ? size - 257 : 0;
        int size2 = this.e.size() - 1;
        while (true) {
            if (size2 >= i) {
                element = (Element) this.e.get(size2);
                if (element.nodeName().equals(normalizeTag)) {
                    break;
                }
                size2--;
            } else {
                element = null;
                break;
            }
        }
        if (element == null) {
            return;
        }
        for (int size3 = this.e.size() - 1; size3 >= 0; size3--) {
            Element element2 = (Element) this.e.get(size3);
            this.e.remove(size3);
            if (element2 == element) {
                return;
            }
        }
    }
}
