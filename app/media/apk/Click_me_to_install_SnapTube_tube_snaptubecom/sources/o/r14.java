package o;

import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Node;
/* loaded from: classes5.dex */
public abstract class r14 extends Node {
    public Object d;

    @Override // org.jsoup.nodes.Node
    public String absUrl(String str) {
        y();
        return super.absUrl(str);
    }

    @Override // org.jsoup.nodes.Node
    public String attr(String str) {
        Validate.notNull(str);
        if (j()) {
            return super.attr(str);
        }
        return str.equals(nodeName()) ? (String) this.d : "";
    }

    @Override // org.jsoup.nodes.Node
    public final Attributes attributes() {
        y();
        return (Attributes) this.d;
    }

    @Override // org.jsoup.nodes.Node
    public String baseUri() {
        if (hasParent()) {
            return parent().baseUri();
        }
        return "";
    }

    @Override // org.jsoup.nodes.Node
    public int childNodeSize() {
        return 0;
    }

    @Override // org.jsoup.nodes.Node
    public List h() {
        return Node.c;
    }

    @Override // org.jsoup.nodes.Node
    public boolean hasAttr(String str) {
        y();
        return super.hasAttr(str);
    }

    @Override // org.jsoup.nodes.Node
    public final boolean j() {
        return this.d instanceof Attributes;
    }

    @Override // org.jsoup.nodes.Node
    public Node removeAttr(String str) {
        y();
        return super.removeAttr(str);
    }

    public String v() {
        return attr(nodeName());
    }

    public void w(String str) {
        attr(nodeName(), str);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: x */
    public r14 f(Node node) {
        r14 r14Var = (r14) super.f(node);
        if (j()) {
            r14Var.d = ((Attributes) this.d).clone();
        }
        return r14Var;
    }

    public final void y() {
        if (!j()) {
            Object obj = this.d;
            Attributes attributes = new Attributes();
            this.d = attributes;
            if (obj != null) {
                attributes.put(nodeName(), (String) obj);
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    public Node attr(String str, String str2) {
        if (!j() && str.equals(nodeName())) {
            this.d = str2;
        } else {
            y();
            super.attr(str, str2);
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Node empty() {
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public void g(String str) {
    }
}
