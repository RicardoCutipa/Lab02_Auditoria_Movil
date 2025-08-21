package org.jsoup.parser;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.premium.history.model.HistoryError;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.HtmlTreeBuilderState;
import org.jsoup.parser.Token;
/* loaded from: classes5.dex */
public class HtmlTreeBuilder extends b {
    public static final int MaxScopeSearchDepth = 100;
    public HtmlTreeBuilderState l;
    public HtmlTreeBuilderState m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public Element f701o;
    public FormElement p;
    public Element q;
    public ArrayList r;
    public ArrayList s;
    public List t;
    public Token.g u;
    public boolean v;
    public boolean w;
    public boolean x;
    public String[] y = {null};
    public static final String[] z = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final String[] A = {"ol", "ul"};
    public static final String[] B = {"button"};
    public static final String[] C = {"html", "table"};
    public static final String[] D = {"optgroup", "option"};
    public static final String[] E = {"dd", "dt", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc"};
    public static final String[] F = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] G = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", TtmlNode.TAG_BR, "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", TtmlNode.TAG_DIV, "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", MetricTracker.Object.INPUT, "isindex", "li", ActionType.LINK, "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", TtmlNode.TAG_P, "param", "plaintext", "pre", "script", "section", "select", TtmlNode.TAG_STYLE, "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    public static boolean q0(ArrayList arrayList, Element element) {
        int i;
        int size = arrayList.size();
        int i2 = size - 1;
        if (i2 >= 256) {
            i = size - 257;
        } else {
            i = 0;
        }
        while (i2 >= i) {
            if (((Element) arrayList.get(i2)) == element) {
                return true;
            }
            i2--;
        }
        return false;
    }

    public void A() {
        C(false);
    }

    public void A0(Element element) {
        this.e.add(element);
    }

    public void B(String str) {
        while (StringUtil.inSorted(a().normalName(), E)) {
            if (str == null || !b(str)) {
                t0();
            } else {
                return;
            }
        }
    }

    public void B0(Element element) {
        p(element);
        this.r.add(element);
    }

    public void C(boolean z2) {
        String[] strArr;
        if (z2) {
            strArr = F;
        } else {
            strArr = E;
        }
        while (StringUtil.inSorted(a().normalName(), strArr)) {
            t0();
        }
    }

    public void C0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.s.add(htmlTreeBuilderState);
    }

    public Element D(String str) {
        for (int size = this.r.size() - 1; size >= 0; size--) {
            Element element = (Element) this.r.get(size);
            if (element != null) {
                if (element.normalName().equals(str)) {
                    return element;
                }
            } else {
                return null;
            }
        }
        return null;
    }

    public void D0(Element element, int i) {
        p(element);
        try {
            this.r.add(i, element);
        } catch (IndexOutOfBoundsException unused) {
            this.r.add(element);
        }
    }

    public String E() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void E0() {
        /*
            r7 = this;
            org.jsoup.nodes.Element r0 = r7.k0()
            if (r0 == 0) goto L61
            boolean r1 = r7.r0(r0)
            if (r1 == 0) goto Ld
            goto L61
        Ld:
            java.util.ArrayList r1 = r7.r
            int r1 = r1.size()
            int r2 = r1 + (-12)
            r3 = 0
            if (r2 >= 0) goto L19
            r2 = 0
        L19:
            r4 = 1
            int r1 = r1 - r4
            r5 = r1
        L1c:
            if (r5 != r2) goto L1f
            goto L32
        L1f:
            java.util.ArrayList r0 = r7.r
            int r5 = r5 + (-1)
            java.lang.Object r0 = r0.get(r5)
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            if (r0 == 0) goto L31
            boolean r6 = r7.r0(r0)
            if (r6 == 0) goto L1c
        L31:
            r4 = 0
        L32:
            if (r4 != 0) goto L3e
            java.util.ArrayList r0 = r7.r
            int r5 = r5 + 1
            java.lang.Object r0 = r0.get(r5)
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
        L3e:
            org.jsoup.helper.Validate.notNull(r0)
            java.lang.String r2 = r0.normalName()
            org.jsoup.nodes.Element r2 = r7.e0(r2)
            int r4 = r0.attributesSize()
            if (r4 <= 0) goto L5a
            org.jsoup.nodes.Attributes r4 = r2.attributes()
            org.jsoup.nodes.Attributes r6 = r0.attributes()
            r4.addAll(r6)
        L5a:
            java.util.ArrayList r4 = r7.r
            r4.set(r5, r2)
            if (r5 != r1) goto L31
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilder.E0():void");
    }

    public Document F() {
        return this.d;
    }

    public void F0(Element element) {
        for (int size = this.r.size() - 1; size >= 0; size--) {
            if (((Element) this.r.get(size)) == element) {
                this.r.remove(size);
                return;
            }
        }
    }

    public FormElement G() {
        return this.p;
    }

    public boolean G0(Element element) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((Element) this.e.get(size)) == element) {
                this.e.remove(size);
                return true;
            }
        }
        return false;
    }

    public Element H(String str) {
        int i;
        int size = this.e.size();
        int i2 = size - 1;
        if (i2 >= 256) {
            i = size - 257;
        } else {
            i = 0;
        }
        while (i2 >= i) {
            Element element = (Element) this.e.get(i2);
            if (element.normalName().equals(str)) {
                return element;
            }
            i2--;
        }
        return null;
    }

    public Element H0() {
        int size = this.r.size();
        if (size > 0) {
            return (Element) this.r.remove(size - 1);
        }
        return null;
    }

    public Element I() {
        return this.f701o;
    }

    public void I0(Element element, Element element2) {
        J0(this.r, element, element2);
    }

    public List J() {
        return this.t;
    }

    public final void J0(ArrayList arrayList, Element element, Element element2) {
        boolean z2;
        int lastIndexOf = arrayList.lastIndexOf(element);
        if (lastIndexOf != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Validate.isTrue(z2);
        arrayList.set(lastIndexOf, element2);
    }

    public ArrayList K() {
        return this.e;
    }

    public void K0(Element element, Element element2) {
        J0(this.e, element, element2);
    }

    public boolean L(String str) {
        return O(str, B);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void L0() {
        int i;
        String str;
        char c;
        HtmlTreeBuilderState htmlTreeBuilderState;
        int size = this.e.size();
        int i2 = size - 1;
        if (i2 >= 256) {
            i = size - 257;
        } else {
            i = 0;
        }
        if (this.e.size() == 0) {
            R0(HtmlTreeBuilderState.InBody);
        }
        boolean z2 = false;
        while (i2 >= i) {
            Element element = (Element) this.e.get(i2);
            if (i2 == i) {
                if (this.x) {
                    element = this.q;
                }
                z2 = true;
            }
            if (element != null) {
                str = element.normalName();
            } else {
                str = "";
            }
            str.hashCode();
            switch (str.hashCode()) {
                case -1644953643:
                    if (str.equals("frameset")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1321546630:
                    if (str.equals("template")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -906021636:
                    if (str.equals("select")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -636197633:
                    if (str.equals("colgroup")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3696:
                    if (str.equals("td")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3700:
                    if (str.equals("th")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3710:
                    if (str.equals("tr")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3029410:
                    if (str.equals("body")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3198432:
                    if (str.equals("head")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 3213227:
                    if (str.equals("html")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 110115790:
                    if (str.equals("table")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 110157846:
                    if (str.equals("tbody")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 110277346:
                    if (str.equals("tfoot")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 110326868:
                    if (str.equals("thead")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 552573414:
                    if (str.equals("caption")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    R0(HtmlTreeBuilderState.InFrameset);
                    return;
                case 1:
                    HtmlTreeBuilderState w = w();
                    Validate.notNull(w, "Bug: no template insertion mode on stack!");
                    R0(w);
                    return;
                case 2:
                    R0(HtmlTreeBuilderState.InSelect);
                    return;
                case 3:
                    R0(HtmlTreeBuilderState.InColumnGroup);
                    return;
                case 4:
                case 5:
                    if (!z2) {
                        R0(HtmlTreeBuilderState.InCell);
                        return;
                    }
                    break;
                case 6:
                    R0(HtmlTreeBuilderState.InRow);
                    return;
                case 7:
                    R0(HtmlTreeBuilderState.InBody);
                    return;
                case '\b':
                    if (!z2) {
                        R0(HtmlTreeBuilderState.InHead);
                        return;
                    }
                    break;
                case '\t':
                    if (this.f701o == null) {
                        htmlTreeBuilderState = HtmlTreeBuilderState.BeforeHead;
                    } else {
                        htmlTreeBuilderState = HtmlTreeBuilderState.AfterHead;
                    }
                    R0(htmlTreeBuilderState);
                    return;
                case '\n':
                    R0(HtmlTreeBuilderState.InTable);
                    return;
                case 11:
                case '\f':
                case '\r':
                    R0(HtmlTreeBuilderState.InTableBody);
                    return;
                case 14:
                    R0(HtmlTreeBuilderState.InCaption);
                    return;
            }
            if (z2) {
                R0(HtmlTreeBuilderState.InBody);
                return;
            }
            i2--;
        }
    }

    public boolean M(String str) {
        return O(str, A);
    }

    public void M0(FormElement formElement) {
        this.p = formElement;
    }

    public boolean N(String str) {
        return O(str, null);
    }

    public void N0(boolean z2) {
        this.w = z2;
    }

    public boolean O(String str, String[] strArr) {
        return R(str, z, strArr);
    }

    public void O0(Element element) {
        this.f701o = element;
    }

    public boolean P(String[] strArr) {
        return S(strArr, z, null);
    }

    public HtmlTreeBuilderState P0() {
        return this.l;
    }

    public boolean Q(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            String normalName = ((Element) this.e.get(size)).normalName();
            if (normalName.equals(str)) {
                return true;
            }
            if (!StringUtil.inSorted(normalName, D)) {
                return false;
            }
        }
        Validate.fail("Should not be reachable");
        return false;
    }

    public int Q0() {
        return this.s.size();
    }

    public final boolean R(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.y;
        strArr3[0] = str;
        return S(strArr3, strArr, strArr2);
    }

    public void R0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.l = htmlTreeBuilderState;
    }

    public final boolean S(String[] strArr, String[] strArr2, String[] strArr3) {
        int i;
        int size = this.e.size();
        int i2 = size - 1;
        if (i2 > 100) {
            i = size + HistoryError.ERROR_UPLOAD_INTERVAL;
        } else {
            i = 0;
        }
        while (i2 >= i) {
            String normalName = ((Element) this.e.get(i2)).normalName();
            if (StringUtil.inSorted(normalName, strArr)) {
                return true;
            }
            if (StringUtil.inSorted(normalName, strArr2)) {
                return false;
            }
            if (strArr3 != null && StringUtil.inSorted(normalName, strArr3)) {
                return false;
            }
            i2--;
        }
        return false;
    }

    public boolean T(String str) {
        return R(str, C, null);
    }

    public Element U(Token.h hVar) {
        if (hVar.A() && !hVar.l.isEmpty() && hVar.l.deduplicate(this.h) > 0) {
            d("Dropped duplicate attribute(s) in tag [%s]", hVar.c);
        }
        if (hVar.B()) {
            Element Y = Y(hVar);
            this.e.add(Y);
            this.c.x(TokeniserState.Data);
            this.c.n(this.u.m().D(Y.tagName()));
            return Y;
        }
        Element element = new Element(n(hVar.C(), this.h), null, this.h.b(hVar.l));
        V(element);
        return element;
    }

    public void V(Element element) {
        c0(element);
        this.e.add(element);
    }

    public void W(Token.c cVar) {
        Node textNode;
        Element a = a();
        String normalName = a.normalName();
        String q = cVar.q();
        if (cVar.f()) {
            textNode = new CDataNode(q);
        } else if (f(normalName)) {
            textNode = new DataNode(q);
        } else {
            textNode = new TextNode(q);
        }
        a.appendChild(textNode);
    }

    public void X(Token.d dVar) {
        c0(new Comment(dVar.s()));
    }

    public Element Y(Token.h hVar) {
        Tag n = n(hVar.C(), this.h);
        Element element = new Element(n, null, this.h.b(hVar.l));
        c0(element);
        if (hVar.B()) {
            if (n.isKnownTag()) {
                if (!n.isEmpty()) {
                    this.c.t("Tag [%s] cannot be self closing; not a void tag", n.normalName());
                }
            } else {
                n.c();
            }
        }
        return element;
    }

    public FormElement Z(Token.h hVar, boolean z2, boolean z3) {
        FormElement formElement = new FormElement(n(hVar.C(), this.h), null, this.h.b(hVar.l));
        if (z3) {
            if (!p0("template")) {
                M0(formElement);
            }
        } else {
            M0(formElement);
        }
        c0(formElement);
        if (z2) {
            this.e.add(formElement);
        }
        return formElement;
    }

    public void a0(Node node) {
        Element element;
        Element H = H("table");
        boolean z2 = false;
        if (H != null) {
            if (H.parent() != null) {
                element = H.parent();
                z2 = true;
            } else {
                element = o(H);
            }
        } else {
            element = (Element) this.e.get(0);
        }
        if (z2) {
            Validate.notNull(H);
            H.before(node);
            return;
        }
        element.appendChild(node);
    }

    public void b0() {
        this.r.add(null);
    }

    @Override // org.jsoup.parser.b
    public ParseSettings c() {
        return ParseSettings.htmlDefault;
    }

    public final void c0(Node node) {
        FormElement formElement;
        if (this.e.isEmpty()) {
            this.d.appendChild(node);
        } else if (f0() && StringUtil.inSorted(a().normalName(), HtmlTreeBuilderState.b.C)) {
            a0(node);
        } else {
            a().appendChild(node);
        }
        if (node instanceof Element) {
            Element element = (Element) node;
            if (element.tag().isFormListed() && (formElement = this.p) != null) {
                formElement.addElement(element);
            }
        }
    }

    public void d0(Element element, Element element2) {
        boolean z2;
        int lastIndexOf = this.e.lastIndexOf(element);
        if (lastIndexOf != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Validate.isTrue(z2);
        this.e.add(lastIndexOf + 1, element2);
    }

    @Override // org.jsoup.parser.b
    public void e(Reader reader, String str, Parser parser) {
        super.e(reader, str, parser);
        this.l = HtmlTreeBuilderState.Initial;
        this.m = null;
        this.n = false;
        this.f701o = null;
        this.p = null;
        this.q = null;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new Token.g();
        this.v = true;
        this.w = false;
        this.x = false;
    }

    public Element e0(String str) {
        Element element = new Element(n(str, this.h), null);
        V(element);
        return element;
    }

    @Override // org.jsoup.parser.b
    public boolean f(String str) {
        if (!str.equals("script") && !str.equals(TtmlNode.TAG_STYLE)) {
            return false;
        }
        return true;
    }

    public boolean f0() {
        return this.w;
    }

    public boolean g0() {
        return this.x;
    }

    public boolean h0(Element element) {
        return q0(this.r, element);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
        if (r6.equals("iframe") == false) goto L8;
     */
    @Override // org.jsoup.parser.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List i(java.lang.String r3, org.jsoup.nodes.Element r4, java.lang.String r5, org.jsoup.parser.Parser r6) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilder.i(java.lang.String, org.jsoup.nodes.Element, java.lang.String, org.jsoup.parser.Parser):java.util.List");
    }

    public final boolean i0(Element element, Element element2) {
        if (element.normalName().equals(element2.normalName()) && element.attributes().equals(element2.attributes())) {
            return true;
        }
        return false;
    }

    @Override // org.jsoup.parser.b
    public boolean j(Token token) {
        this.g = token;
        return this.l.process(token, this);
    }

    public boolean j0(Element element) {
        return StringUtil.inSorted(element.normalName(), G);
    }

    public Element k0() {
        if (this.r.size() > 0) {
            ArrayList arrayList = this.r;
            return (Element) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    public void l0() {
        this.m = this.l;
    }

    public void m0(Element element) {
        if (this.n) {
            return;
        }
        String absUrl = element.absUrl("href");
        if (absUrl.length() != 0) {
            this.f = absUrl;
            this.n = true;
            this.d.setBaseUri(absUrl);
        }
    }

    @Override // org.jsoup.parser.b
    /* renamed from: n0 */
    public HtmlTreeBuilder g() {
        return new HtmlTreeBuilder();
    }

    public Element o(Element element) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((Element) this.e.get(size)) == element) {
                return (Element) this.e.get(size - 1);
            }
        }
        return null;
    }

    public void o0() {
        this.t = new ArrayList();
    }

    public void p(Element element) {
        int i = 0;
        for (int size = this.r.size() - 1; size >= 0; size--) {
            Element element2 = (Element) this.r.get(size);
            if (element2 != null) {
                if (i0(element, element2)) {
                    i++;
                }
                if (i == 3) {
                    this.r.remove(size);
                    return;
                }
            } else {
                return;
            }
        }
    }

    public boolean p0(String str) {
        if (H(str) != null) {
            return true;
        }
        return false;
    }

    @Override // org.jsoup.parser.b
    public /* bridge */ /* synthetic */ boolean processStartTag(String str, Attributes attributes) {
        return super.processStartTag(str, attributes);
    }

    public void q() {
        while (!this.r.isEmpty() && H0() != null) {
        }
    }

    public final void r(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            Element element = (Element) this.e.get(size);
            if (!StringUtil.in(element.normalName(), strArr) && !element.normalName().equals("html")) {
                this.e.remove(size);
            } else {
                return;
            }
        }
    }

    public boolean r0(Element element) {
        return q0(this.e, element);
    }

    public void s() {
        r("tbody", "tfoot", "thead", "template");
    }

    public HtmlTreeBuilderState s0() {
        return this.m;
    }

    public void t() {
        r("table", "template");
    }

    public Element t0() {
        return (Element) this.e.remove(this.e.size() - 1);
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.l + ", currentElement=" + a() + '}';
    }

    public void u() {
        r("tr", "template");
    }

    public void u0(String str) {
        for (int size = this.e.size() - 1; size >= 0 && !((Element) this.e.get(size)).normalName().equals(str); size--) {
            this.e.remove(size);
        }
    }

    public void v(String str) {
        B(str);
        if (!str.equals(a().normalName())) {
            x(P0());
        }
        v0(str);
    }

    public Element v0(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            Element element = (Element) this.e.get(size);
            this.e.remove(size);
            if (element.normalName().equals(str)) {
                return element;
            }
        }
        return null;
    }

    public HtmlTreeBuilderState w() {
        if (this.s.size() > 0) {
            ArrayList arrayList = this.s;
            return (HtmlTreeBuilderState) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    public void w0(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            this.e.remove(size);
            if (StringUtil.inSorted(((Element) this.e.get(size)).normalName(), strArr)) {
                return;
            }
        }
    }

    public void x(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.a.getErrors().canAddError()) {
            this.a.getErrors().add(new ParseError(this.b, "Unexpected %s token [%s] when in state [%s]", this.g.o(), this.g, htmlTreeBuilderState));
        }
    }

    public HtmlTreeBuilderState x0() {
        if (this.s.size() > 0) {
            ArrayList arrayList = this.s;
            return (HtmlTreeBuilderState) arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public void y(boolean z2) {
        this.v = z2;
    }

    public int y0(Element element) {
        for (int i = 0; i < this.r.size(); i++) {
            if (element == this.r.get(i)) {
                return i;
            }
        }
        return -1;
    }

    public boolean z() {
        return this.v;
    }

    public boolean z0(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.g = token;
        return htmlTreeBuilderState.process(token, this);
    }
}
