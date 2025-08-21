package org.jsoup.nodes;

import com.google.firebase.perf.FirebasePerformance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.helper.HttpConnection;
import org.jsoup.helper.Validate;
import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;
/* loaded from: classes5.dex */
public class FormElement extends Element {
    public final Elements k;

    public FormElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
        this.k = new Elements();
    }

    public FormElement addElement(Element element) {
        this.k.add(element);
        return this;
    }

    public Elements elements() {
        return this.k;
    }

    public List<Connection.KeyVal> formData() {
        Element selectFirst;
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = this.k.iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.tag().isFormSubmittable() && !next.hasAttr("disabled")) {
                String attr = next.attr("name");
                if (attr.length() != 0) {
                    String attr2 = next.attr("type");
                    if (!attr2.equalsIgnoreCase("button")) {
                        if ("select".equals(next.normalName())) {
                            Iterator<Element> it3 = next.select("option[selected]").iterator();
                            boolean z = false;
                            while (it3.hasNext()) {
                                arrayList.add(HttpConnection.KeyVal.create(attr, it3.next().val()));
                                z = true;
                            }
                            if (!z && (selectFirst = next.selectFirst("option")) != null) {
                                arrayList.add(HttpConnection.KeyVal.create(attr, selectFirst.val()));
                            }
                        } else if (!"checkbox".equalsIgnoreCase(attr2) && !"radio".equalsIgnoreCase(attr2)) {
                            arrayList.add(HttpConnection.KeyVal.create(attr, next.val()));
                        } else if (next.hasAttr("checked")) {
                            if (next.val().length() > 0) {
                                str = next.val();
                            } else {
                                str = "on";
                            }
                            arrayList.add(HttpConnection.KeyVal.create(attr, str));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // org.jsoup.nodes.Node
    public void q(Node node) {
        super.q(node);
        this.k.remove(node);
    }

    public Connection submit() {
        String baseUri;
        Connection.Method method;
        Connection newSession;
        if (hasAttr("action")) {
            baseUri = absUrl("action");
        } else {
            baseUri = baseUri();
        }
        Validate.notEmpty(baseUri, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        if (attr("method").equalsIgnoreCase(FirebasePerformance.HttpMethod.POST)) {
            method = Connection.Method.POST;
        } else {
            method = Connection.Method.GET;
        }
        Document ownerDocument = ownerDocument();
        if (ownerDocument != null) {
            newSession = ownerDocument.connection().newRequest();
        } else {
            newSession = Jsoup.newSession();
        }
        return newSession.url(baseUri).data(formData()).method(method);
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    /* renamed from: clone */
    public FormElement mo541clone() {
        return (FormElement) super.mo541clone();
    }
}
