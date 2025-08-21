package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
/* loaded from: classes5.dex */
public abstract class Node implements Cloneable {
    public static final List c = Collections.emptyList();
    public Node a;
    public int b;

    /* loaded from: classes5.dex */
    public static class a implements NodeVisitor {
        public final Appendable a;
        public final Document.OutputSettings b;

        public a(Appendable appendable, Document.OutputSettings outputSettings) {
            this.a = appendable;
            this.b = outputSettings;
            outputSettings.b();
        }

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i) {
            try {
                node.n(this.a, i, this.b);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i) {
            if (!node.nodeName().equals("#text")) {
                try {
                    node.o(this.a, i, this.b);
                } catch (IOException e) {
                    throw new SerializationException(e);
                }
            }
        }
    }

    public void a(int i, Node... nodeArr) {
        boolean z;
        Validate.notNull(nodeArr);
        if (nodeArr.length == 0) {
            return;
        }
        List h = h();
        Node parent = nodeArr[0].parent();
        if (parent != null && parent.childNodeSize() == nodeArr.length) {
            List h2 = parent.h();
            int length = nodeArr.length;
            while (true) {
                int i2 = length - 1;
                if (length > 0) {
                    if (nodeArr[i2] != h2.get(i2)) {
                        break;
                    }
                    length = i2;
                } else {
                    if (childNodeSize() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    parent.empty();
                    h.addAll(i, Arrays.asList(nodeArr));
                    int length2 = nodeArr.length;
                    while (true) {
                        int i3 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        nodeArr[i3].a = this;
                        length2 = i3;
                    }
                    if (!z || nodeArr[0].b != 0) {
                        p(i);
                        return;
                    }
                    return;
                }
            }
        }
        Validate.noNullElements(nodeArr);
        for (Node node : nodeArr) {
            r(node);
        }
        h.addAll(i, Arrays.asList(nodeArr));
        p(i);
    }

    public String absUrl(String str) {
        Validate.notEmpty(str);
        if (j() && attributes().hasKeyIgnoreCase(str)) {
            return StringUtil.resolve(baseUri(), attributes().getIgnoreCase(str));
        }
        return "";
    }

    public Node after(String str) {
        c(this.b + 1, str);
        return this;
    }

    public String attr(String str) {
        Validate.notNull(str);
        if (j()) {
            String ignoreCase = attributes().getIgnoreCase(str);
            return ignoreCase.length() > 0 ? ignoreCase : str.startsWith("abs:") ? absUrl(str.substring(4)) : "";
        }
        return "";
    }

    public abstract Attributes attributes();

    public int attributesSize() {
        if (j()) {
            return attributes().size();
        }
        return 0;
    }

    public void b(Node... nodeArr) {
        List h = h();
        for (Node node : nodeArr) {
            r(node);
            h.add(node);
            node.u(h.size() - 1);
        }
    }

    public abstract String baseUri();

    public Node before(String str) {
        c(this.b, str);
        return this;
    }

    public final void c(int i, String str) {
        Element element;
        Validate.notNull(str);
        Validate.notNull(this.a);
        if (parent() instanceof Element) {
            element = (Element) parent();
        } else {
            element = null;
        }
        this.a.a(i, (Node[]) org.jsoup.nodes.a.b(this).parseFragmentInput(str, element, baseUri()).toArray(new Node[0]));
    }

    public Node childNode(int i) {
        return (Node) h().get(i);
    }

    public abstract int childNodeSize();

    public List<Node> childNodes() {
        if (childNodeSize() == 0) {
            return c;
        }
        List h = h();
        ArrayList arrayList = new ArrayList(h.size());
        arrayList.addAll(h);
        return Collections.unmodifiableList(arrayList);
    }

    public List<Node> childNodesCopy() {
        List<Node> h = h();
        ArrayList arrayList = new ArrayList(h.size());
        for (Node node : h) {
            arrayList.add(node.clone());
        }
        return arrayList;
    }

    public Node clearAttributes() {
        if (j()) {
            Iterator<Attribute> it2 = attributes().iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
        return this;
    }

    public Node[] e() {
        return (Node[]) h().toArray(new Node[0]);
    }

    public abstract Node empty();

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public Node f(Node node) {
        int i;
        try {
            Node node2 = (Node) super.clone();
            node2.a = node;
            if (node == null) {
                i = 0;
            } else {
                i = this.b;
            }
            node2.b = i;
            return node2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Node filter(NodeFilter nodeFilter) {
        Validate.notNull(nodeFilter);
        NodeTraversor.filter(nodeFilter, this);
        return this;
    }

    public abstract void g(String str);

    public abstract List h();

    public boolean hasAttr(String str) {
        Validate.notNull(str);
        if (!j()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (attributes().hasKeyIgnoreCase(substring) && !absUrl(substring).isEmpty()) {
                return true;
            }
        }
        return attributes().hasKeyIgnoreCase(str);
    }

    public boolean hasParent() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public boolean hasSameValue(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return outerHtml().equals(((Node) obj).outerHtml());
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public <T extends Appendable> T html(T t) {
        m(t);
        return t;
    }

    public final Element i(Element element) {
        Elements children = element.children();
        if (children.size() > 0) {
            return i(children.get(0));
        }
        return element;
    }

    public abstract boolean j();

    public void k(Appendable appendable, int i, Document.OutputSettings outputSettings) {
        appendable.append('\n').append(StringUtil.padding(i * outputSettings.indentAmount()));
    }

    public void l() {
    }

    public void m(Appendable appendable) {
        NodeTraversor.traverse(new a(appendable, org.jsoup.nodes.a.a(this)), this);
    }

    public abstract void n(Appendable appendable, int i, Document.OutputSettings outputSettings);

    @Nullable
    public Node nextSibling() {
        Node node = this.a;
        if (node == null) {
            return null;
        }
        List h = node.h();
        int i = this.b + 1;
        if (h.size() <= i) {
            return null;
        }
        return (Node) h.get(i);
    }

    public abstract String nodeName();

    public abstract void o(Appendable appendable, int i, Document.OutputSettings outputSettings);

    public String outerHtml() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        m(borrowBuilder);
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    @Nullable
    public Document ownerDocument() {
        Node root = root();
        if (root instanceof Document) {
            return (Document) root;
        }
        return null;
    }

    public final void p(int i) {
        if (childNodeSize() == 0) {
            return;
        }
        List h = h();
        while (i < h.size()) {
            ((Node) h.get(i)).u(i);
            i++;
        }
    }

    @Nullable
    public Node parent() {
        return this.a;
    }

    @Nullable
    public final Node parentNode() {
        return this.a;
    }

    @Nullable
    public Node previousSibling() {
        Node node = this.a;
        if (node == null || this.b <= 0) {
            return null;
        }
        return (Node) node.h().get(this.b - 1);
    }

    public void q(Node node) {
        boolean z;
        if (node.a == this) {
            z = true;
        } else {
            z = false;
        }
        Validate.isTrue(z);
        int i = node.b;
        h().remove(i);
        p(i);
        node.a = null;
    }

    public void r(Node node) {
        node.t(this);
    }

    public void remove() {
        Validate.notNull(this.a);
        this.a.q(this);
    }

    public Node removeAttr(String str) {
        Validate.notNull(str);
        if (j()) {
            attributes().removeIgnoreCase(str);
        }
        return this;
    }

    public void replaceWith(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.a);
        this.a.s(this, node);
    }

    public Node root() {
        Node node = this;
        while (true) {
            Node node2 = node.a;
            if (node2 != null) {
                node = node2;
            } else {
                return node;
            }
        }
    }

    public void s(Node node, Node node2) {
        boolean z;
        if (node.a == this) {
            z = true;
        } else {
            z = false;
        }
        Validate.isTrue(z);
        Validate.notNull(node2);
        Node node3 = node2.a;
        if (node3 != null) {
            node3.q(node2);
        }
        int i = node.b;
        h().set(i, node2);
        node2.a = this;
        node2.u(i);
        node.a = null;
    }

    public void setBaseUri(String str) {
        Validate.notNull(str);
        g(str);
    }

    public Node shallowClone() {
        return f(null);
    }

    public int siblingIndex() {
        return this.b;
    }

    public List<Node> siblingNodes() {
        Node node = this.a;
        if (node == null) {
            return Collections.emptyList();
        }
        List<Node> h = node.h();
        ArrayList arrayList = new ArrayList(h.size() - 1);
        for (Node node2 : h) {
            if (node2 != this) {
                arrayList.add(node2);
            }
        }
        return arrayList;
    }

    public void t(Node node) {
        Validate.notNull(node);
        Node node2 = this.a;
        if (node2 != null) {
            node2.q(this);
        }
        this.a = node;
    }

    public String toString() {
        return outerHtml();
    }

    public Node traverse(NodeVisitor nodeVisitor) {
        Validate.notNull(nodeVisitor);
        NodeTraversor.traverse(nodeVisitor, this);
        return this;
    }

    public void u(int i) {
        this.b = i;
    }

    @Nullable
    public Node unwrap() {
        Node node;
        Validate.notNull(this.a);
        List h = h();
        if (h.size() > 0) {
            node = (Node) h.get(0);
        } else {
            node = null;
        }
        this.a.a(this.b, e());
        remove();
        return node;
    }

    public Node wrap(String str) {
        Element element;
        Validate.notEmpty(str);
        Node node = this.a;
        if (node != null && (node instanceof Element)) {
            element = (Element) node;
        } else if (this instanceof Element) {
            element = (Element) this;
        } else {
            element = null;
        }
        List<Node> parseFragmentInput = org.jsoup.nodes.a.b(this).parseFragmentInput(str, element, baseUri());
        Node node2 = parseFragmentInput.get(0);
        if (!(node2 instanceof Element)) {
            return this;
        }
        Element element2 = (Element) node2;
        Element i = i(element2);
        Node node3 = this.a;
        if (node3 != null) {
            node3.s(this, element2);
        }
        i.b(this);
        if (parseFragmentInput.size() > 0) {
            for (int i2 = 0; i2 < parseFragmentInput.size(); i2++) {
                Node node4 = parseFragmentInput.get(i2);
                if (element2 != node4) {
                    Node node5 = node4.a;
                    if (node5 != null) {
                        node5.q(node4);
                    }
                    element2.after(node4);
                }
            }
        }
        return this;
    }

    public Node after(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.a);
        this.a.a(this.b + 1, node);
        return this;
    }

    public Node before(Node node) {
        Validate.notNull(node);
        Validate.notNull(this.a);
        this.a.a(this.b, node);
        return this;
    }

    @Override // 
    public Node clone() {
        Node f = f(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(f);
        while (!linkedList.isEmpty()) {
            Node node = (Node) linkedList.remove();
            int childNodeSize = node.childNodeSize();
            for (int i = 0; i < childNodeSize; i++) {
                List h = node.h();
                Node f2 = ((Node) h.get(i)).f(node);
                h.set(i, f2);
                linkedList.add(f2);
            }
        }
        return f;
    }

    public Node attr(String str, String str2) {
        attributes().n(org.jsoup.nodes.a.b(this).settings().normalizeAttribute(str), str2);
        return this;
    }
}
