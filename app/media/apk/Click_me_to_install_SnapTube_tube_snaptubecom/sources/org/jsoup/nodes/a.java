package org.jsoup.nodes;

import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.helper.W3CDom;
import org.jsoup.nodes.Document;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;
/* loaded from: classes5.dex */
public final class a {
    public static Document.OutputSettings a(Node node) {
        Document ownerDocument = node.ownerDocument();
        if (ownerDocument == null) {
            ownerDocument = new Document("");
        }
        return ownerDocument.outputSettings();
    }

    public static Parser b(Node node) {
        Document ownerDocument = node.ownerDocument();
        if (ownerDocument != null && ownerDocument.parser() != null) {
            return ownerDocument.parser();
        }
        return new Parser(new HtmlTreeBuilder());
    }

    public static List c(String str, Element element, Class cls) {
        Validate.notEmpty(str);
        Validate.notNull(element);
        Validate.notNull(cls);
        W3CDom w3CDom = new W3CDom();
        return w3CDom.sourceNodes(w3CDom.selectXpath(str, w3CDom.fromJsoup(element)), cls);
    }
}
