package org.jsoup.select;

import javax.annotation.Nullable;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;
/* loaded from: classes5.dex */
public class Collector {

    /* loaded from: classes5.dex */
    public static class a implements NodeVisitor {
        public final Element a;
        public final Elements b;
        public final Evaluator c;

        public a(Element element, Elements elements, Evaluator evaluator) {
            this.a = element;
            this.b = elements;
            this.c = evaluator;
        }

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (this.c.matches(this.a, element)) {
                    this.b.add(element);
                }
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i) {
        }
    }

    /* loaded from: classes5.dex */
    public static class b implements NodeFilter {
        public Element a = null;
        public Element b = null;
        public final Evaluator c;

        public b(Evaluator evaluator) {
            this.c = evaluator;
        }

        public Element a(Element element, Element element2) {
            this.a = element;
            this.b = null;
            NodeTraversor.filter(this, element2);
            return this.b;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult head(Node node, int i) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (this.c.matches(this.a, element)) {
                    this.b = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult tail(Node node, int i) {
            return NodeFilter.FilterResult.CONTINUE;
        }
    }

    public static Elements collect(Evaluator evaluator, Element element) {
        Elements elements = new Elements();
        NodeTraversor.traverse(new a(element, elements, evaluator), element);
        return elements;
    }

    @Nullable
    public static Element findFirst(Evaluator evaluator, Element element) {
        return new b(evaluator).a(element, element);
    }
}
