package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
/* loaded from: classes5.dex */
public class Parser {
    public b a;
    public ParseErrorList b;
    public ParseSettings c;

    public Parser(b bVar) {
        this.a = bVar;
        this.c = bVar.c();
        this.b = ParseErrorList.noTracking();
    }

    public static Parser htmlParser() {
        return new Parser(new HtmlTreeBuilder());
    }

    public static Document parse(String str, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.h(new StringReader(str), str2, new Parser(htmlTreeBuilder));
    }

    public static Document parseBodyFragment(String str, String str2) {
        Document createShell = Document.createShell(str2);
        Element body = createShell.body();
        List<Node> parseFragment = parseFragment(str, body, str2);
        Node[] nodeArr = (Node[]) parseFragment.toArray(new Node[0]);
        for (int length = nodeArr.length - 1; length > 0; length--) {
            nodeArr[length].remove();
        }
        for (Node node : nodeArr) {
            body.appendChild(node);
        }
        return createShell;
    }

    public static List<Node> parseFragment(String str, Element element, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.i(str, element, str2, new Parser(htmlTreeBuilder));
    }

    public static List<Node> parseXmlFragment(String str, String str2) {
        XmlTreeBuilder xmlTreeBuilder = new XmlTreeBuilder();
        return xmlTreeBuilder.u(str, str2, new Parser(xmlTreeBuilder));
    }

    public static String unescapeEntities(String str, boolean z) {
        return new a(new CharacterReader(str), ParseErrorList.noTracking()).y(z);
    }

    public static Parser xmlParser() {
        return new Parser(new XmlTreeBuilder());
    }

    public ParseErrorList getErrors() {
        return this.b;
    }

    public b getTreeBuilder() {
        return this.a;
    }

    public boolean isContentForTagData(String str) {
        return getTreeBuilder().f(str);
    }

    public boolean isTrackErrors() {
        if (this.b.getMaxSize() > 0) {
            return true;
        }
        return false;
    }

    public Parser newInstance() {
        return new Parser(this);
    }

    public List<Node> parseFragmentInput(String str, Element element, String str2) {
        return this.a.i(str, element, str2, this);
    }

    public Document parseInput(String str, String str2) {
        return this.a.h(new StringReader(str), str2, this);
    }

    public Parser setTrackErrors(int i) {
        ParseErrorList noTracking;
        if (i > 0) {
            noTracking = ParseErrorList.tracking(i);
        } else {
            noTracking = ParseErrorList.noTracking();
        }
        this.b = noTracking;
        return this;
    }

    public Parser setTreeBuilder(b bVar) {
        this.a = bVar;
        bVar.a = this;
        return this;
    }

    public Parser settings(ParseSettings parseSettings) {
        this.c = parseSettings;
        return this;
    }

    public Document parseInput(Reader reader, String str) {
        return this.a.h(reader, str, this);
    }

    public ParseSettings settings() {
        return this.c;
    }

    public static List<Node> parseFragment(String str, Element element, String str2, ParseErrorList parseErrorList) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        Parser parser = new Parser(htmlTreeBuilder);
        parser.b = parseErrorList;
        return htmlTreeBuilder.i(str, element, str2, parser);
    }

    public Parser(Parser parser) {
        this.a = parser.a.g();
        this.b = new ParseErrorList(parser.b);
        this.c = new ParseSettings(parser.c);
    }
}
