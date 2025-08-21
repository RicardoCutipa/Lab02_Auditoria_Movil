package org.jsoup.parser;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.carousel.ActionType;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.parser.Token;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                return true;
            }
            if (token.h()) {
                htmlTreeBuilder.X(token.b());
            } else if (token.i()) {
                Token.e c = token.c();
                DocumentType documentType = new DocumentType(htmlTreeBuilder.h.normalizeTag(c.p()), c.r(), c.s());
                documentType.setPubSysKey(c.q());
                htmlTreeBuilder.F().appendChild(documentType);
                if (c.t()) {
                    htmlTreeBuilder.F().quirksMode(Document.QuirksMode.quirks);
                }
                htmlTreeBuilder.R0(HtmlTreeBuilderState.BeforeHtml);
            } else {
                htmlTreeBuilder.R0(HtmlTreeBuilderState.BeforeHtml);
                return htmlTreeBuilder.j(token);
            }
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.e0("html");
            htmlTreeBuilder.R0(HtmlTreeBuilderState.BeforeHead);
            return htmlTreeBuilder.j(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.l() && token.e().F().equals("html")) {
                htmlTreeBuilder.U(token.e());
                htmlTreeBuilder.R0(HtmlTreeBuilderState.BeforeHead);
                return true;
            } else if (token.k() && StringUtil.inSorted(token.d().F(), b.e)) {
                return anythingElse(token, htmlTreeBuilder);
            } else {
                if (token.k()) {
                    htmlTreeBuilder.x(this);
                    return false;
                }
                return anythingElse(token, htmlTreeBuilder);
            }
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.l() && token.e().F().equals("html")) {
                return HtmlTreeBuilderState.InBody.process(token, htmlTreeBuilder);
            } else {
                if (token.l() && token.e().F().equals("head")) {
                    htmlTreeBuilder.O0(htmlTreeBuilder.U(token.e()));
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InHead);
                    return true;
                } else if (token.k() && StringUtil.inSorted(token.d().F(), b.e)) {
                    htmlTreeBuilder.l("head");
                    return htmlTreeBuilder.j(token);
                } else if (token.k()) {
                    htmlTreeBuilder.x(this);
                    return false;
                } else {
                    htmlTreeBuilder.l("head");
                    return htmlTreeBuilder.j(token);
                }
            }
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        public final boolean g(Token token, org.jsoup.parser.b bVar) {
            bVar.k("head");
            return bVar.j(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            }
            int i = a.a[token.a.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return g(token, htmlTreeBuilder);
                        }
                        String F = token.d().F();
                        if (F.equals("head")) {
                            htmlTreeBuilder.t0();
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.AfterHead);
                        } else if (StringUtil.inSorted(F, b.c)) {
                            return g(token, htmlTreeBuilder);
                        } else {
                            if (F.equals("template")) {
                                if (!htmlTreeBuilder.p0(F)) {
                                    htmlTreeBuilder.x(this);
                                } else {
                                    htmlTreeBuilder.C(true);
                                    if (!F.equals(htmlTreeBuilder.a().normalName())) {
                                        htmlTreeBuilder.x(this);
                                    }
                                    htmlTreeBuilder.v0(F);
                                    htmlTreeBuilder.q();
                                    htmlTreeBuilder.x0();
                                    htmlTreeBuilder.L0();
                                }
                            } else {
                                htmlTreeBuilder.x(this);
                                return false;
                            }
                        }
                    } else {
                        Token.h e = token.e();
                        String F2 = e.F();
                        if (F2.equals("html")) {
                            return HtmlTreeBuilderState.InBody.process(token, htmlTreeBuilder);
                        }
                        if (StringUtil.inSorted(F2, b.a)) {
                            Element Y = htmlTreeBuilder.Y(e);
                            if (F2.equals("base") && Y.hasAttr("href")) {
                                htmlTreeBuilder.m0(Y);
                            }
                        } else if (F2.equals("meta")) {
                            htmlTreeBuilder.Y(e);
                        } else if (F2.equals("title")) {
                            HtmlTreeBuilderState.c(e, htmlTreeBuilder);
                        } else if (StringUtil.inSorted(F2, b.b)) {
                            HtmlTreeBuilderState.b(e, htmlTreeBuilder);
                        } else if (F2.equals("noscript")) {
                            htmlTreeBuilder.U(e);
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.InHeadNoscript);
                        } else if (F2.equals("script")) {
                            htmlTreeBuilder.c.x(TokeniserState.ScriptData);
                            htmlTreeBuilder.l0();
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.Text);
                            htmlTreeBuilder.U(e);
                        } else if (F2.equals("head")) {
                            htmlTreeBuilder.x(this);
                            return false;
                        } else if (F2.equals("template")) {
                            htmlTreeBuilder.U(e);
                            htmlTreeBuilder.b0();
                            htmlTreeBuilder.y(false);
                            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTemplate;
                            htmlTreeBuilder.R0(htmlTreeBuilderState);
                            htmlTreeBuilder.C0(htmlTreeBuilderState);
                        } else {
                            return g(token, htmlTreeBuilder);
                        }
                    }
                } else {
                    htmlTreeBuilder.x(this);
                    return false;
                }
            } else {
                htmlTreeBuilder.X(token.b());
            }
            return true;
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.x(this);
            htmlTreeBuilder.W(new Token.c().p(token.toString()));
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.i()) {
                htmlTreeBuilder.x(this);
                return true;
            } else if (token.l() && token.e().F().equals("html")) {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.k() && token.d().F().equals("noscript")) {
                    htmlTreeBuilder.t0();
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InHead);
                    return true;
                } else if (!HtmlTreeBuilderState.f(token) && !token.h() && (!token.l() || !StringUtil.inSorted(token.e().F(), b.f))) {
                    if (token.k() && token.d().F().equals(TtmlNode.TAG_BR)) {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                    if ((token.l() && StringUtil.inSorted(token.e().F(), b.K)) || token.k()) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    return anythingElse(token, htmlTreeBuilder);
                } else {
                    return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                }
            }
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.l("body");
            htmlTreeBuilder.y(true);
            return htmlTreeBuilder.j(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return true;
            } else if (token.l()) {
                Token.h e = token.e();
                String F = e.F();
                if (F.equals("html")) {
                    return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
                }
                if (F.equals("body")) {
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.y(false);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InBody);
                    return true;
                } else if (F.equals("frameset")) {
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InFrameset);
                    return true;
                } else if (StringUtil.inSorted(F, b.g)) {
                    htmlTreeBuilder.x(this);
                    Element I = htmlTreeBuilder.I();
                    htmlTreeBuilder.A0(I);
                    htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                    htmlTreeBuilder.G0(I);
                    return true;
                } else if (F.equals("head")) {
                    htmlTreeBuilder.x(this);
                    return false;
                } else {
                    anythingElse(token, htmlTreeBuilder);
                    return true;
                }
            } else if (token.k()) {
                String F2 = token.d().F();
                if (StringUtil.inSorted(F2, b.d)) {
                    anythingElse(token, htmlTreeBuilder);
                    return true;
                } else if (F2.equals("template")) {
                    htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                    return true;
                } else {
                    htmlTreeBuilder.x(this);
                    return false;
                }
            } else {
                anythingElse(token, htmlTreeBuilder);
                return true;
            }
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        public boolean anyOtherEndTag(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String str = token.d().c;
            ArrayList K = htmlTreeBuilder.K();
            if (htmlTreeBuilder.H(str) == null) {
                htmlTreeBuilder.x(this);
                return false;
            }
            int size = K.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Element element = (Element) K.get(size);
                if (element.normalName().equals(str)) {
                    htmlTreeBuilder.B(str);
                    if (!htmlTreeBuilder.b(str)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.v0(str);
                } else if (htmlTreeBuilder.j0(element)) {
                    htmlTreeBuilder.x(this);
                    return false;
                } else {
                    size--;
                }
            }
            return true;
        }

        public final boolean g(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            Token.g d = token.d();
            String F = d.F();
            F.hashCode();
            char c = 65535;
            switch (F.hashCode()) {
                case -1321546630:
                    if (F.equals("template")) {
                        c = 0;
                        break;
                    }
                    break;
                case 112:
                    if (F.equals(TtmlNode.TAG_P)) {
                        c = 1;
                        break;
                    }
                    break;
                case 3152:
                    if (F.equals(TtmlNode.TAG_BR)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3200:
                    if (F.equals("dd")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3216:
                    if (F.equals("dt")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3273:
                    if (F.equals("h1")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3274:
                    if (F.equals("h2")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3275:
                    if (F.equals("h3")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3276:
                    if (F.equals("h4")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3277:
                    if (F.equals("h5")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3278:
                    if (F.equals("h6")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 3453:
                    if (F.equals("li")) {
                        c = 11;
                        break;
                    }
                    break;
                case 3029410:
                    if (F.equals("body")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 3148996:
                    if (F.equals("form")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 3213227:
                    if (F.equals("html")) {
                        c = 14;
                        break;
                    }
                    break;
                case 3536714:
                    if (F.equals(TtmlNode.TAG_SPAN)) {
                        c = 15;
                        break;
                    }
                    break;
                case 1869063452:
                    if (F.equals("sarcasm")) {
                        c = 16;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                    break;
                case 1:
                    if (!htmlTreeBuilder.L(F)) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.l(F);
                        return htmlTreeBuilder.j(d);
                    }
                    htmlTreeBuilder.B(F);
                    if (!htmlTreeBuilder.b(F)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.v0(F);
                    break;
                case 2:
                    htmlTreeBuilder.x(this);
                    htmlTreeBuilder.l(TtmlNode.TAG_BR);
                    return false;
                case 3:
                case 4:
                    if (!htmlTreeBuilder.N(F)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.B(F);
                    if (!htmlTreeBuilder.b(F)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.v0(F);
                    break;
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                    String[] strArr = b.i;
                    if (!htmlTreeBuilder.P(strArr)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.B(F);
                    if (!htmlTreeBuilder.b(F)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.w0(strArr);
                    break;
                case 11:
                    if (!htmlTreeBuilder.M(F)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.B(F);
                    if (!htmlTreeBuilder.b(F)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.v0(F);
                    break;
                case '\f':
                    if (!htmlTreeBuilder.N("body")) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.AfterBody);
                    break;
                case '\r':
                    if (!htmlTreeBuilder.p0("template")) {
                        FormElement G = htmlTreeBuilder.G();
                        htmlTreeBuilder.M0(null);
                        if (G != null && htmlTreeBuilder.N(F)) {
                            htmlTreeBuilder.A();
                            if (!htmlTreeBuilder.b(F)) {
                                htmlTreeBuilder.x(this);
                            }
                            htmlTreeBuilder.G0(G);
                            break;
                        } else {
                            htmlTreeBuilder.x(this);
                            return false;
                        }
                    } else if (!htmlTreeBuilder.N(F)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    } else {
                        htmlTreeBuilder.A();
                        if (!htmlTreeBuilder.b(F)) {
                            htmlTreeBuilder.x(this);
                        }
                        htmlTreeBuilder.v0(F);
                        break;
                    }
                case 14:
                    if (htmlTreeBuilder.k("body")) {
                        return htmlTreeBuilder.j(d);
                    }
                    break;
                case 15:
                case 16:
                    return anyOtherEndTag(token, htmlTreeBuilder);
                default:
                    if (StringUtil.inSorted(F, b.s)) {
                        return h(token, htmlTreeBuilder);
                    }
                    if (StringUtil.inSorted(F, b.r)) {
                        if (!htmlTreeBuilder.N(F)) {
                            htmlTreeBuilder.x(this);
                            return false;
                        }
                        htmlTreeBuilder.A();
                        if (!htmlTreeBuilder.b(F)) {
                            htmlTreeBuilder.x(this);
                        }
                        htmlTreeBuilder.v0(F);
                        break;
                    } else if (StringUtil.inSorted(F, b.m)) {
                        if (!htmlTreeBuilder.N("name")) {
                            if (!htmlTreeBuilder.N(F)) {
                                htmlTreeBuilder.x(this);
                                return false;
                            }
                            htmlTreeBuilder.A();
                            if (!htmlTreeBuilder.b(F)) {
                                htmlTreeBuilder.x(this);
                            }
                            htmlTreeBuilder.v0(F);
                            htmlTreeBuilder.q();
                            break;
                        }
                    } else {
                        return anyOtherEndTag(token, htmlTreeBuilder);
                    }
                    break;
            }
            return true;
        }

        public final boolean h(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String F = token.d().F();
            ArrayList K = htmlTreeBuilder.K();
            boolean z = false;
            int i = 0;
            while (i < 8) {
                Element D = htmlTreeBuilder.D(F);
                if (D == null) {
                    return anyOtherEndTag(token, htmlTreeBuilder);
                }
                if (!htmlTreeBuilder.r0(D)) {
                    htmlTreeBuilder.x(this);
                    htmlTreeBuilder.F0(D);
                    return true;
                } else if (!htmlTreeBuilder.N(D.normalName())) {
                    htmlTreeBuilder.x(this);
                    return z;
                } else {
                    if (htmlTreeBuilder.a() != D) {
                        htmlTreeBuilder.x(this);
                    }
                    int size = K.size();
                    Element element = null;
                    int i2 = -1;
                    Element element2 = null;
                    int i3 = 1;
                    boolean z2 = false;
                    while (true) {
                        if (i3 >= size || i3 >= 64) {
                            break;
                        }
                        Element element3 = (Element) K.get(i3);
                        if (element3 == D) {
                            element2 = (Element) K.get(i3 - 1);
                            i2 = htmlTreeBuilder.y0(element3);
                            z2 = true;
                        } else if (z2 && htmlTreeBuilder.j0(element3)) {
                            element = element3;
                            break;
                        }
                        i3++;
                    }
                    if (element == null) {
                        htmlTreeBuilder.v0(D.normalName());
                        htmlTreeBuilder.F0(D);
                        return true;
                    }
                    Element element4 = element;
                    Element element5 = element4;
                    for (int i4 = 0; i4 < 3; i4++) {
                        if (htmlTreeBuilder.r0(element4)) {
                            element4 = htmlTreeBuilder.o(element4);
                        }
                        if (!htmlTreeBuilder.h0(element4)) {
                            htmlTreeBuilder.G0(element4);
                        } else if (element4 == D) {
                            break;
                        } else {
                            Element element6 = new Element(htmlTreeBuilder.n(element4.nodeName(), ParseSettings.preserveCase), htmlTreeBuilder.E());
                            htmlTreeBuilder.I0(element4, element6);
                            htmlTreeBuilder.K0(element4, element6);
                            if (element5 == element) {
                                i2 = htmlTreeBuilder.y0(element6) + 1;
                            }
                            if (element5.parent() != null) {
                                element5.remove();
                            }
                            element6.appendChild(element5);
                            element4 = element6;
                            element5 = element4;
                        }
                    }
                    if (element2 != null) {
                        if (StringUtil.inSorted(element2.normalName(), b.t)) {
                            if (element5.parent() != null) {
                                element5.remove();
                            }
                            htmlTreeBuilder.a0(element5);
                        } else {
                            if (element5.parent() != null) {
                                element5.remove();
                            }
                            element2.appendChild(element5);
                        }
                    }
                    Element element7 = new Element(D.tag(), htmlTreeBuilder.E());
                    element7.attributes().addAll(D.attributes());
                    element7.appendChildren(element.childNodes());
                    element.appendChild(element7);
                    htmlTreeBuilder.F0(D);
                    htmlTreeBuilder.D0(element7, i2);
                    htmlTreeBuilder.G0(D);
                    htmlTreeBuilder.d0(element, element7);
                    i++;
                    z = false;
                }
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final boolean i(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            char c;
            String str;
            FormElement G;
            Token.h e = token.e();
            String F = e.F();
            F.hashCode();
            switch (F.hashCode()) {
                case -1644953643:
                    if (F.equals("frameset")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1377687758:
                    if (F.equals("button")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1191214428:
                    if (F.equals("iframe")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1010136971:
                    if (F.equals("option")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1003243718:
                    if (F.equals("textarea")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -906021636:
                    if (F.equals("select")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -80773204:
                    if (F.equals("optgroup")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 97:
                    if (F.equals("a")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3200:
                    if (F.equals("dd")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 3216:
                    if (F.equals("dt")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 3273:
                    if (F.equals("h1")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 3274:
                    if (F.equals("h2")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 3275:
                    if (F.equals("h3")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 3276:
                    if (F.equals("h4")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 3277:
                    if (F.equals("h5")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 3278:
                    if (F.equals("h6")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 3338:
                    if (F.equals("hr")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 3453:
                    if (F.equals("li")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 3646:
                    if (F.equals("rp")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 3650:
                    if (F.equals("rt")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 111267:
                    if (F.equals("pre")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 114276:
                    if (F.equals("svg")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 118811:
                    if (F.equals("xmp")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 3029410:
                    if (F.equals("body")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 3148996:
                    if (F.equals("form")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 3213227:
                    if (F.equals("html")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 3344136:
                    if (F.equals("math")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 3386833:
                    if (F.equals("nobr")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 3536714:
                    if (F.equals(TtmlNode.TAG_SPAN)) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 100313435:
                    if (F.equals(AppearanceType.IMAGE)) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case 100358090:
                    if (F.equals(MetricTracker.Object.INPUT)) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 110115790:
                    if (F.equals("table")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case 181975684:
                    if (F.equals("listing")) {
                        c = ' ';
                        break;
                    }
                    c = 65535;
                    break;
                case 1973234167:
                    if (F.equals("plaintext")) {
                        c = '!';
                        break;
                    }
                    c = 65535;
                    break;
                case 2091304424:
                    if (F.equals("isindex")) {
                        c = '\"';
                        break;
                    }
                    c = 65535;
                    break;
                case 2115613112:
                    if (F.equals("noembed")) {
                        c = '#';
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
                    htmlTreeBuilder.x(this);
                    ArrayList K = htmlTreeBuilder.K();
                    if (K.size() == 1 || ((K.size() > 2 && !((Element) K.get(1)).normalName().equals("body")) || !htmlTreeBuilder.z())) {
                        return false;
                    }
                    Element element = (Element) K.get(1);
                    if (element.parent() != null) {
                        element.remove();
                    }
                    while (K.size() > 1) {
                        K.remove(K.size() - 1);
                    }
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InFrameset);
                    return true;
                case 1:
                    if (htmlTreeBuilder.L("button")) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.k("button");
                        htmlTreeBuilder.j(e);
                        break;
                    } else {
                        htmlTreeBuilder.E0();
                        htmlTreeBuilder.U(e);
                        htmlTreeBuilder.y(false);
                        break;
                    }
                case 2:
                    htmlTreeBuilder.y(false);
                    HtmlTreeBuilderState.b(e, htmlTreeBuilder);
                    break;
                case 3:
                case 6:
                    if (htmlTreeBuilder.b("option")) {
                        htmlTreeBuilder.k("option");
                    }
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.U(e);
                    break;
                case 4:
                    htmlTreeBuilder.U(e);
                    if (!e.B()) {
                        htmlTreeBuilder.c.x(TokeniserState.Rcdata);
                        htmlTreeBuilder.l0();
                        htmlTreeBuilder.y(false);
                        htmlTreeBuilder.R0(HtmlTreeBuilderState.Text);
                        break;
                    }
                    break;
                case 5:
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.y(false);
                    if (!e.k) {
                        HtmlTreeBuilderState P0 = htmlTreeBuilder.P0();
                        if (!P0.equals(HtmlTreeBuilderState.InTable) && !P0.equals(HtmlTreeBuilderState.InCaption) && !P0.equals(HtmlTreeBuilderState.InTableBody) && !P0.equals(HtmlTreeBuilderState.InRow) && !P0.equals(HtmlTreeBuilderState.InCell)) {
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.InSelect);
                            break;
                        } else {
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.InSelectInTable);
                            break;
                        }
                    }
                    break;
                case 7:
                    if (htmlTreeBuilder.D("a") != null) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.k("a");
                        Element H = htmlTreeBuilder.H("a");
                        if (H != null) {
                            htmlTreeBuilder.F0(H);
                            htmlTreeBuilder.G0(H);
                        }
                    }
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.B0(htmlTreeBuilder.U(e));
                    break;
                case '\b':
                case '\t':
                    int i = 0;
                    htmlTreeBuilder.y(false);
                    ArrayList K2 = htmlTreeBuilder.K();
                    int size = K2.size();
                    int i2 = size - 1;
                    if (i2 >= 24) {
                        i = size - 25;
                    }
                    while (true) {
                        if (i2 >= i) {
                            Element element2 = (Element) K2.get(i2);
                            if (StringUtil.inSorted(element2.normalName(), b.k)) {
                                htmlTreeBuilder.k(element2.normalName());
                            } else if (!htmlTreeBuilder.j0(element2) || StringUtil.inSorted(element2.normalName(), b.j)) {
                                i2--;
                            }
                        }
                    }
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.U(e);
                    break;
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    if (StringUtil.inSorted(htmlTreeBuilder.a().normalName(), b.i)) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.t0();
                    }
                    htmlTreeBuilder.U(e);
                    break;
                case 16:
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.Y(e);
                    htmlTreeBuilder.y(false);
                    break;
                case 17:
                    htmlTreeBuilder.y(false);
                    ArrayList K3 = htmlTreeBuilder.K();
                    int size2 = K3.size() - 1;
                    while (true) {
                        if (size2 > 0) {
                            Element element3 = (Element) K3.get(size2);
                            if (element3.normalName().equals("li")) {
                                htmlTreeBuilder.k("li");
                            } else if (!htmlTreeBuilder.j0(element3) || StringUtil.inSorted(element3.normalName(), b.j)) {
                                size2--;
                            }
                        }
                    }
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.U(e);
                    break;
                case 18:
                case 19:
                    if (htmlTreeBuilder.N("ruby")) {
                        htmlTreeBuilder.A();
                        if (!htmlTreeBuilder.b("ruby")) {
                            htmlTreeBuilder.x(this);
                            htmlTreeBuilder.u0("ruby");
                        }
                        htmlTreeBuilder.U(e);
                        break;
                    }
                    break;
                case 20:
                case ' ':
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.b.u("\n");
                    htmlTreeBuilder.y(false);
                    break;
                case 21:
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.U(e);
                    break;
                case 22:
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.y(false);
                    HtmlTreeBuilderState.b(e, htmlTreeBuilder);
                    break;
                case 23:
                    htmlTreeBuilder.x(this);
                    ArrayList K4 = htmlTreeBuilder.K();
                    if (K4.size() == 1 || ((K4.size() > 2 && !((Element) K4.get(1)).normalName().equals("body")) || htmlTreeBuilder.p0("template"))) {
                        return false;
                    }
                    htmlTreeBuilder.y(false);
                    Element element4 = (Element) K4.get(1);
                    if (e.A()) {
                        Iterator<Attribute> it2 = e.l.iterator();
                        while (it2.hasNext()) {
                            Attribute next = it2.next();
                            if (!element4.hasAttr(next.getKey())) {
                                element4.attributes().put(next);
                            }
                        }
                        break;
                    }
                    break;
                case 24:
                    if (htmlTreeBuilder.G() != null && !htmlTreeBuilder.p0("template")) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.v(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.Z(e, true, true);
                    break;
                    break;
                case 25:
                    htmlTreeBuilder.x(this);
                    if (htmlTreeBuilder.p0("template")) {
                        return false;
                    }
                    if (htmlTreeBuilder.K().size() > 0) {
                        Element element5 = (Element) htmlTreeBuilder.K().get(0);
                        if (e.A()) {
                            Iterator<Attribute> it3 = e.l.iterator();
                            while (it3.hasNext()) {
                                Attribute next2 = it3.next();
                                if (!element5.hasAttr(next2.getKey())) {
                                    element5.attributes().put(next2);
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 26:
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.U(e);
                    break;
                case 27:
                    htmlTreeBuilder.E0();
                    if (htmlTreeBuilder.N("nobr")) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.k("nobr");
                        htmlTreeBuilder.E0();
                    }
                    htmlTreeBuilder.B0(htmlTreeBuilder.U(e));
                    break;
                case 28:
                    htmlTreeBuilder.E0();
                    htmlTreeBuilder.U(e);
                    break;
                case 29:
                    if (htmlTreeBuilder.H("svg") == null) {
                        return htmlTreeBuilder.j(e.D("img"));
                    }
                    htmlTreeBuilder.U(e);
                    break;
                case 30:
                    htmlTreeBuilder.E0();
                    if (!htmlTreeBuilder.Y(e).attr("type").equalsIgnoreCase(SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN)) {
                        htmlTreeBuilder.y(false);
                        break;
                    }
                    break;
                case 31:
                    if (htmlTreeBuilder.F().quirksMode() != Document.QuirksMode.quirks && htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.y(false);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InTable);
                    break;
                case '!':
                    if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.k(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.c.x(TokeniserState.PLAINTEXT);
                    break;
                case '\"':
                    htmlTreeBuilder.x(this);
                    if (htmlTreeBuilder.G() != null) {
                        return false;
                    }
                    htmlTreeBuilder.l("form");
                    if (e.z("action") && (G = htmlTreeBuilder.G()) != null && e.z("action")) {
                        G.attributes().put("action", e.l.get("action"));
                    }
                    htmlTreeBuilder.l("hr");
                    htmlTreeBuilder.l("label");
                    if (e.z("prompt")) {
                        str = e.l.get("prompt");
                    } else {
                        str = "This is a searchable index. Enter search keywords: ";
                    }
                    htmlTreeBuilder.j(new Token.c().p(str));
                    Attributes attributes = new Attributes();
                    if (e.A()) {
                        Iterator<Attribute> it4 = e.l.iterator();
                        while (it4.hasNext()) {
                            Attribute next3 = it4.next();
                            if (!StringUtil.inSorted(next3.getKey(), b.p)) {
                                attributes.put(next3);
                            }
                        }
                    }
                    attributes.put("name", "isindex");
                    htmlTreeBuilder.processStartTag(MetricTracker.Object.INPUT, attributes);
                    htmlTreeBuilder.k("label");
                    htmlTreeBuilder.l("hr");
                    htmlTreeBuilder.k("form");
                    break;
                case '#':
                    HtmlTreeBuilderState.b(e, htmlTreeBuilder);
                    break;
                default:
                    if (!Tag.isKnownTag(F)) {
                        htmlTreeBuilder.U(e);
                    } else if (StringUtil.inSorted(F, b.n)) {
                        htmlTreeBuilder.E0();
                        htmlTreeBuilder.Y(e);
                        htmlTreeBuilder.y(false);
                    } else if (StringUtil.inSorted(F, b.h)) {
                        if (htmlTreeBuilder.L(TtmlNode.TAG_P)) {
                            htmlTreeBuilder.k(TtmlNode.TAG_P);
                        }
                        htmlTreeBuilder.U(e);
                    } else if (StringUtil.inSorted(F, b.g)) {
                        return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                    } else {
                        if (StringUtil.inSorted(F, b.l)) {
                            htmlTreeBuilder.E0();
                            htmlTreeBuilder.B0(htmlTreeBuilder.U(e));
                        } else if (StringUtil.inSorted(F, b.m)) {
                            htmlTreeBuilder.E0();
                            htmlTreeBuilder.U(e);
                            htmlTreeBuilder.b0();
                            htmlTreeBuilder.y(false);
                        } else if (StringUtil.inSorted(F, b.f702o)) {
                            htmlTreeBuilder.Y(e);
                        } else if (StringUtil.inSorted(F, b.q)) {
                            htmlTreeBuilder.x(this);
                            return false;
                        } else {
                            htmlTreeBuilder.E0();
                            htmlTreeBuilder.U(e);
                            break;
                        }
                    }
                    break;
            }
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                    htmlTreeBuilder.X(token.b());
                    return true;
                case 2:
                    htmlTreeBuilder.x(this);
                    return false;
                case 3:
                    return i(token, htmlTreeBuilder);
                case 4:
                    return g(token, htmlTreeBuilder);
                case 5:
                    Token.c a = token.a();
                    if (a.q().equals(HtmlTreeBuilderState.a)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    } else if (htmlTreeBuilder.z() && HtmlTreeBuilderState.f(a)) {
                        htmlTreeBuilder.E0();
                        htmlTreeBuilder.W(a);
                        return true;
                    } else {
                        htmlTreeBuilder.E0();
                        htmlTreeBuilder.W(a);
                        htmlTreeBuilder.y(false);
                        return true;
                    }
                case 6:
                    if (htmlTreeBuilder.Q0() > 0) {
                        return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InTemplate);
                    }
                    return true;
                default:
                    return true;
            }
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.g()) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.j()) {
                htmlTreeBuilder.x(this);
                htmlTreeBuilder.t0();
                htmlTreeBuilder.R0(htmlTreeBuilder.s0());
                return htmlTreeBuilder.j(token);
            } else if (token.k()) {
                htmlTreeBuilder.t0();
                htmlTreeBuilder.R0(htmlTreeBuilder.s0());
                return true;
            } else {
                return true;
            }
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        public boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.x(this);
            htmlTreeBuilder.N0(true);
            htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            htmlTreeBuilder.N0(false);
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.g() && StringUtil.inSorted(htmlTreeBuilder.a().normalName(), b.C)) {
                htmlTreeBuilder.o0();
                htmlTreeBuilder.l0();
                htmlTreeBuilder.R0(HtmlTreeBuilderState.InTableText);
                return htmlTreeBuilder.j(token);
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.l()) {
                Token.h e = token.e();
                String F = e.F();
                if (F.equals("caption")) {
                    htmlTreeBuilder.t();
                    htmlTreeBuilder.b0();
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InCaption);
                } else if (F.equals("colgroup")) {
                    htmlTreeBuilder.t();
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InColumnGroup);
                } else if (F.equals("col")) {
                    htmlTreeBuilder.t();
                    htmlTreeBuilder.l("colgroup");
                    return htmlTreeBuilder.j(token);
                } else if (StringUtil.inSorted(F, b.u)) {
                    htmlTreeBuilder.t();
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InTableBody);
                } else if (StringUtil.inSorted(F, b.v)) {
                    htmlTreeBuilder.t();
                    htmlTreeBuilder.l("tbody");
                    return htmlTreeBuilder.j(token);
                } else if (F.equals("table")) {
                    htmlTreeBuilder.x(this);
                    if (!htmlTreeBuilder.T(F)) {
                        return false;
                    }
                    htmlTreeBuilder.v0(F);
                    htmlTreeBuilder.L0();
                    if (htmlTreeBuilder.P0() == HtmlTreeBuilderState.InTable) {
                        htmlTreeBuilder.U(e);
                        return true;
                    }
                    return htmlTreeBuilder.j(token);
                } else if (StringUtil.inSorted(F, b.w)) {
                    return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                } else {
                    if (F.equals(MetricTracker.Object.INPUT)) {
                        if (e.A() && e.l.get("type").equalsIgnoreCase(SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN)) {
                            htmlTreeBuilder.Y(e);
                        } else {
                            return anythingElse(token, htmlTreeBuilder);
                        }
                    } else if (F.equals("form")) {
                        htmlTreeBuilder.x(this);
                        if (htmlTreeBuilder.G() != null || htmlTreeBuilder.p0("template")) {
                            return false;
                        }
                        htmlTreeBuilder.Z(e, false, false);
                    } else {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                }
                return true;
            } else if (token.k()) {
                String F2 = token.d().F();
                if (F2.equals("table")) {
                    if (!htmlTreeBuilder.T(F2)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.v0("table");
                    htmlTreeBuilder.L0();
                } else if (StringUtil.inSorted(F2, b.B)) {
                    htmlTreeBuilder.x(this);
                    return false;
                } else if (F2.equals("template")) {
                    htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                } else {
                    return anythingElse(token, htmlTreeBuilder);
                }
                return true;
            } else if (token.j()) {
                if (htmlTreeBuilder.b("html")) {
                    htmlTreeBuilder.x(this);
                }
                return true;
            } else {
                return anythingElse(token, htmlTreeBuilder);
            }
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.a == Token.TokenType.Character) {
                Token.c a = token.a();
                if (a.q().equals(HtmlTreeBuilderState.a)) {
                    htmlTreeBuilder.x(this);
                    return false;
                }
                htmlTreeBuilder.J().add(a.q());
                return true;
            }
            if (htmlTreeBuilder.J().size() > 0) {
                for (String str : htmlTreeBuilder.J()) {
                    if (!HtmlTreeBuilderState.d(str)) {
                        htmlTreeBuilder.x(this);
                        if (StringUtil.inSorted(htmlTreeBuilder.a().normalName(), b.C)) {
                            htmlTreeBuilder.N0(true);
                            htmlTreeBuilder.z0(new Token.c().p(str), HtmlTreeBuilderState.InBody);
                            htmlTreeBuilder.N0(false);
                        } else {
                            htmlTreeBuilder.z0(new Token.c().p(str), HtmlTreeBuilderState.InBody);
                        }
                    } else {
                        htmlTreeBuilder.W(new Token.c().p(str));
                    }
                }
                htmlTreeBuilder.o0();
            }
            htmlTreeBuilder.R0(htmlTreeBuilder.s0());
            return htmlTreeBuilder.j(token);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.k() && token.d().F().equals("caption")) {
                if (!htmlTreeBuilder.T(token.d().F())) {
                    htmlTreeBuilder.x(this);
                    return false;
                }
                htmlTreeBuilder.A();
                if (!htmlTreeBuilder.b("caption")) {
                    htmlTreeBuilder.x(this);
                }
                htmlTreeBuilder.v0("caption");
                htmlTreeBuilder.q();
                htmlTreeBuilder.R0(HtmlTreeBuilderState.InTable);
                return true;
            } else if ((token.l() && StringUtil.inSorted(token.e().F(), b.A)) || (token.k() && token.d().F().equals("table"))) {
                htmlTreeBuilder.x(this);
                if (htmlTreeBuilder.k("caption")) {
                    return htmlTreeBuilder.j(token);
                }
                return true;
            } else if (token.k() && StringUtil.inSorted(token.d().F(), b.L)) {
                htmlTreeBuilder.x(this);
                return false;
            } else {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            }
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (!htmlTreeBuilder.b("colgroup")) {
                htmlTreeBuilder.x(this);
                return false;
            }
            htmlTreeBuilder.t0();
            htmlTreeBuilder.R0(HtmlTreeBuilderState.InTable);
            htmlTreeBuilder.j(token);
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
            if (r6.equals("template") == false) goto L37;
         */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean process(org.jsoup.parser.Token r10, org.jsoup.parser.HtmlTreeBuilder r11) {
            /*
                r9 = this;
                r0 = 0
                java.lang.String r1 = "template"
                java.lang.String r2 = "html"
                r3 = 2
                boolean r4 = org.jsoup.parser.HtmlTreeBuilderState.access$100(r10)
                r5 = 1
                if (r4 == 0) goto L15
                org.jsoup.parser.Token$c r10 = r10.a()
                r11.W(r10)
                return r5
            L15:
                int[] r4 = org.jsoup.parser.HtmlTreeBuilderState.a.a
                org.jsoup.parser.Token$TokenType r6 = r10.a
                int r6 = r6.ordinal()
                r4 = r4[r6]
                if (r4 == r5) goto Lc1
                if (r4 == r3) goto Lbd
                r6 = 3
                if (r4 == r6) goto L74
                r3 = 4
                if (r4 == r3) goto L3d
                r0 = 6
                if (r4 == r0) goto L31
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L31:
                boolean r0 = r11.b(r2)
                if (r0 == 0) goto L38
                return r5
            L38:
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L3d:
                org.jsoup.parser.Token$g r2 = r10.d()
                java.lang.String r2 = r2.F()
                r2.hashCode()
                boolean r1 = r2.equals(r1)
                if (r1 != 0) goto L6e
                java.lang.String r1 = "colgroup"
                boolean r1 = r2.equals(r1)
                if (r1 != 0) goto L5b
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L5b:
                boolean r10 = r11.b(r2)
                if (r10 != 0) goto L65
                r11.x(r9)
                return r0
            L65:
                r11.t0()
                org.jsoup.parser.HtmlTreeBuilderState r10 = org.jsoup.parser.HtmlTreeBuilderState.InTable
                r11.R0(r10)
                goto Lc8
            L6e:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                r11.z0(r10, r0)
                goto Lc8
            L74:
                org.jsoup.parser.Token$h r4 = r10.e()
                java.lang.String r6 = r4.F()
                r6.hashCode()
                r7 = -1
                int r8 = r6.hashCode()
                switch(r8) {
                    case -1321546630: goto L9d;
                    case 98688: goto L92;
                    case 3213227: goto L89;
                    default: goto L87;
                }
            L87:
                r0 = -1
                goto La4
            L89:
                boolean r0 = r6.equals(r2)
                if (r0 != 0) goto L90
                goto L87
            L90:
                r0 = 2
                goto La4
            L92:
                java.lang.String r0 = "col"
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L9b
                goto L87
            L9b:
                r0 = 1
                goto La4
            L9d:
                boolean r1 = r6.equals(r1)
                if (r1 != 0) goto La4
                goto L87
            La4:
                switch(r0) {
                    case 0: goto Lb7;
                    case 1: goto Lb3;
                    case 2: goto Lac;
                    default: goto La7;
                }
            La7:
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            Lac:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InBody
                boolean r10 = r11.z0(r10, r0)
                return r10
            Lb3:
                r11.Y(r4)
                goto Lc8
            Lb7:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                r11.z0(r10, r0)
                goto Lc8
            Lbd:
                r11.x(r9)
                goto Lc8
            Lc1:
                org.jsoup.parser.Token$d r10 = r10.b()
                r11.X(r10)
            Lc8:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.AnonymousClass12.process(org.jsoup.parser.Token, org.jsoup.parser.HtmlTreeBuilder):boolean");
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InTable);
        }

        public final boolean g(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (!htmlTreeBuilder.T("tbody") && !htmlTreeBuilder.T("thead") && !htmlTreeBuilder.N("tfoot")) {
                htmlTreeBuilder.x(this);
                return false;
            }
            htmlTreeBuilder.s();
            htmlTreeBuilder.k(htmlTreeBuilder.a().normalName());
            return htmlTreeBuilder.j(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i = a.a[token.a.ordinal()];
            if (i != 3) {
                if (i != 4) {
                    return anythingElse(token, htmlTreeBuilder);
                }
                String F = token.d().F();
                if (StringUtil.inSorted(F, b.J)) {
                    if (!htmlTreeBuilder.T(F)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.s();
                    htmlTreeBuilder.t0();
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InTable);
                    return true;
                } else if (F.equals("table")) {
                    return g(token, htmlTreeBuilder);
                } else {
                    if (StringUtil.inSorted(F, b.E)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    return anythingElse(token, htmlTreeBuilder);
                }
            }
            Token.h e = token.e();
            String F2 = e.F();
            if (F2.equals("tr")) {
                htmlTreeBuilder.s();
                htmlTreeBuilder.U(e);
                htmlTreeBuilder.R0(HtmlTreeBuilderState.InRow);
                return true;
            } else if (StringUtil.inSorted(F2, b.x)) {
                htmlTreeBuilder.x(this);
                htmlTreeBuilder.l("tr");
                return htmlTreeBuilder.j(e);
            } else if (StringUtil.inSorted(F2, b.D)) {
                return g(token, htmlTreeBuilder);
            } else {
                return anythingElse(token, htmlTreeBuilder);
            }
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InTable);
        }

        public final boolean g(Token token, org.jsoup.parser.b bVar) {
            if (bVar.k("tr")) {
                return bVar.j(token);
            }
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.l()) {
                Token.h e = token.e();
                String F = e.F();
                if (StringUtil.inSorted(F, b.x)) {
                    htmlTreeBuilder.u();
                    htmlTreeBuilder.U(e);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InCell);
                    htmlTreeBuilder.b0();
                    return true;
                } else if (StringUtil.inSorted(F, b.F)) {
                    return g(token, htmlTreeBuilder);
                } else {
                    return anythingElse(token, htmlTreeBuilder);
                }
            } else if (token.k()) {
                String F2 = token.d().F();
                if (F2.equals("tr")) {
                    if (!htmlTreeBuilder.T(F2)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.u();
                    htmlTreeBuilder.t0();
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InTableBody);
                    return true;
                } else if (F2.equals("table")) {
                    return g(token, htmlTreeBuilder);
                } else {
                    if (StringUtil.inSorted(F2, b.u)) {
                        if (htmlTreeBuilder.T(F2) && htmlTreeBuilder.T("tr")) {
                            htmlTreeBuilder.u();
                            htmlTreeBuilder.t0();
                            htmlTreeBuilder.R0(HtmlTreeBuilderState.InTableBody);
                            return true;
                        }
                        htmlTreeBuilder.x(this);
                        return false;
                    } else if (StringUtil.inSorted(F2, b.G)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    } else {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                }
            } else {
                return anythingElse(token, htmlTreeBuilder);
            }
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
        }

        public final void g(HtmlTreeBuilder htmlTreeBuilder) {
            if (htmlTreeBuilder.T("td")) {
                htmlTreeBuilder.k("td");
            } else {
                htmlTreeBuilder.k("th");
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.k()) {
                String F = token.d().F();
                if (StringUtil.inSorted(F, b.x)) {
                    if (!htmlTreeBuilder.T(F)) {
                        htmlTreeBuilder.x(this);
                        htmlTreeBuilder.R0(HtmlTreeBuilderState.InRow);
                        return false;
                    }
                    htmlTreeBuilder.A();
                    if (!htmlTreeBuilder.b(F)) {
                        htmlTreeBuilder.x(this);
                    }
                    htmlTreeBuilder.v0(F);
                    htmlTreeBuilder.q();
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InRow);
                    return true;
                } else if (StringUtil.inSorted(F, b.y)) {
                    htmlTreeBuilder.x(this);
                    return false;
                } else if (StringUtil.inSorted(F, b.z)) {
                    if (!htmlTreeBuilder.T(F)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    g(htmlTreeBuilder);
                    return htmlTreeBuilder.j(token);
                } else {
                    return anythingElse(token, htmlTreeBuilder);
                }
            } else if (token.l() && StringUtil.inSorted(token.e().F(), b.A)) {
                if (!htmlTreeBuilder.T("td") && !htmlTreeBuilder.T("th")) {
                    htmlTreeBuilder.x(this);
                    return false;
                }
                g(htmlTreeBuilder);
                return htmlTreeBuilder.j(token);
            } else {
                return anythingElse(token, htmlTreeBuilder);
            }
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.x(this);
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                    htmlTreeBuilder.X(token.b());
                    break;
                case 2:
                    htmlTreeBuilder.x(this);
                    return false;
                case 3:
                    Token.h e = token.e();
                    String F = e.F();
                    if (F.equals("html")) {
                        return htmlTreeBuilder.z0(e, HtmlTreeBuilderState.InBody);
                    }
                    if (F.equals("option")) {
                        if (htmlTreeBuilder.b("option")) {
                            htmlTreeBuilder.k("option");
                        }
                        htmlTreeBuilder.U(e);
                        break;
                    } else if (F.equals("optgroup")) {
                        if (htmlTreeBuilder.b("option")) {
                            htmlTreeBuilder.k("option");
                        }
                        if (htmlTreeBuilder.b("optgroup")) {
                            htmlTreeBuilder.k("optgroup");
                        }
                        htmlTreeBuilder.U(e);
                        break;
                    } else if (F.equals("select")) {
                        htmlTreeBuilder.x(this);
                        return htmlTreeBuilder.k("select");
                    } else if (StringUtil.inSorted(F, b.H)) {
                        htmlTreeBuilder.x(this);
                        if (!htmlTreeBuilder.Q("select")) {
                            return false;
                        }
                        htmlTreeBuilder.k("select");
                        return htmlTreeBuilder.j(e);
                    } else if (!F.equals("script") && !F.equals("template")) {
                        return anythingElse(token, htmlTreeBuilder);
                    } else {
                        return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                    }
                    break;
                case 4:
                    String F2 = token.d().F();
                    F2.hashCode();
                    char c = 65535;
                    switch (F2.hashCode()) {
                        case -1321546630:
                            if (F2.equals("template")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1010136971:
                            if (F2.equals("option")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -906021636:
                            if (F2.equals("select")) {
                                c = 2;
                                break;
                            }
                            break;
                        case -80773204:
                            if (F2.equals("optgroup")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                        case 1:
                            if (htmlTreeBuilder.b("option")) {
                                htmlTreeBuilder.t0();
                                break;
                            } else {
                                htmlTreeBuilder.x(this);
                                break;
                            }
                        case 2:
                            if (!htmlTreeBuilder.Q(F2)) {
                                htmlTreeBuilder.x(this);
                                return false;
                            }
                            htmlTreeBuilder.v0(F2);
                            htmlTreeBuilder.L0();
                            break;
                        case 3:
                            if (htmlTreeBuilder.b("option") && htmlTreeBuilder.o(htmlTreeBuilder.a()) != null && htmlTreeBuilder.o(htmlTreeBuilder.a()).normalName().equals("optgroup")) {
                                htmlTreeBuilder.k("option");
                            }
                            if (htmlTreeBuilder.b("optgroup")) {
                                htmlTreeBuilder.t0();
                                break;
                            } else {
                                htmlTreeBuilder.x(this);
                                break;
                            }
                            break;
                        default:
                            return anythingElse(token, htmlTreeBuilder);
                    }
                case 5:
                    Token.c a = token.a();
                    if (a.q().equals(HtmlTreeBuilderState.a)) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.W(a);
                    break;
                case 6:
                    if (!htmlTreeBuilder.b("html")) {
                        htmlTreeBuilder.x(this);
                        break;
                    }
                    break;
                default:
                    return anythingElse(token, htmlTreeBuilder);
            }
            return true;
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.l() && StringUtil.inSorted(token.e().F(), b.I)) {
                htmlTreeBuilder.x(this);
                htmlTreeBuilder.v0("select");
                htmlTreeBuilder.L0();
                return htmlTreeBuilder.j(token);
            } else if (token.k() && StringUtil.inSorted(token.d().F(), b.I)) {
                htmlTreeBuilder.x(this);
                if (htmlTreeBuilder.T(token.d().F())) {
                    htmlTreeBuilder.v0("select");
                    htmlTreeBuilder.L0();
                    return htmlTreeBuilder.j(token);
                }
                return false;
            } else {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InSelect);
            }
        }
    },
    InTemplate { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
                    break;
                case 3:
                    String F = token.e().F();
                    if (StringUtil.inSorted(F, b.M)) {
                        htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                        break;
                    } else if (StringUtil.inSorted(F, b.N)) {
                        htmlTreeBuilder.x0();
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
                        htmlTreeBuilder.C0(htmlTreeBuilderState);
                        htmlTreeBuilder.R0(htmlTreeBuilderState);
                        return htmlTreeBuilder.j(token);
                    } else if (F.equals("col")) {
                        htmlTreeBuilder.x0();
                        HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InColumnGroup;
                        htmlTreeBuilder.C0(htmlTreeBuilderState2);
                        htmlTreeBuilder.R0(htmlTreeBuilderState2);
                        return htmlTreeBuilder.j(token);
                    } else if (F.equals("tr")) {
                        htmlTreeBuilder.x0();
                        HtmlTreeBuilderState htmlTreeBuilderState3 = HtmlTreeBuilderState.InTableBody;
                        htmlTreeBuilder.C0(htmlTreeBuilderState3);
                        htmlTreeBuilder.R0(htmlTreeBuilderState3);
                        return htmlTreeBuilder.j(token);
                    } else if (!F.equals("td") && !F.equals("th")) {
                        htmlTreeBuilder.x0();
                        HtmlTreeBuilderState htmlTreeBuilderState4 = HtmlTreeBuilderState.InBody;
                        htmlTreeBuilder.C0(htmlTreeBuilderState4);
                        htmlTreeBuilder.R0(htmlTreeBuilderState4);
                        return htmlTreeBuilder.j(token);
                    } else {
                        htmlTreeBuilder.x0();
                        HtmlTreeBuilderState htmlTreeBuilderState5 = HtmlTreeBuilderState.InRow;
                        htmlTreeBuilder.C0(htmlTreeBuilderState5);
                        htmlTreeBuilder.R0(htmlTreeBuilderState5);
                        return htmlTreeBuilder.j(token);
                    }
                case 4:
                    if (token.d().F().equals("template")) {
                        htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                        break;
                    } else {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                case 6:
                    if (!htmlTreeBuilder.p0("template")) {
                        return true;
                    }
                    htmlTreeBuilder.x(this);
                    htmlTreeBuilder.v0("template");
                    htmlTreeBuilder.q();
                    htmlTreeBuilder.x0();
                    htmlTreeBuilder.L0();
                    if (htmlTreeBuilder.P0() == HtmlTreeBuilderState.InTemplate || htmlTreeBuilder.Q0() >= 12) {
                        return true;
                    }
                    return htmlTreeBuilder.j(token);
            }
            return true;
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.l() && token.e().F().equals("html")) {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.k() && token.d().F().equals("html")) {
                    if (htmlTreeBuilder.g0()) {
                        htmlTreeBuilder.x(this);
                        return false;
                    }
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.AfterAfterBody);
                    return true;
                } else if (token.j()) {
                    return true;
                } else {
                    htmlTreeBuilder.x(this);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InBody);
                    return htmlTreeBuilder.j(token);
                }
            }
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.l()) {
                Token.h e = token.e();
                String F = e.F();
                F.hashCode();
                char c = 65535;
                switch (F.hashCode()) {
                    case -1644953643:
                        if (F.equals("frameset")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3213227:
                        if (F.equals("html")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 97692013:
                        if (F.equals("frame")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1192721831:
                        if (F.equals("noframes")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        htmlTreeBuilder.U(e);
                        break;
                    case 1:
                        return htmlTreeBuilder.z0(e, HtmlTreeBuilderState.InBody);
                    case 2:
                        htmlTreeBuilder.Y(e);
                        break;
                    case 3:
                        return htmlTreeBuilder.z0(e, HtmlTreeBuilderState.InHead);
                    default:
                        htmlTreeBuilder.x(this);
                        return false;
                }
            } else if (token.k() && token.d().F().equals("frameset")) {
                if (htmlTreeBuilder.b("html")) {
                    htmlTreeBuilder.x(this);
                    return false;
                }
                htmlTreeBuilder.t0();
                if (!htmlTreeBuilder.g0() && !htmlTreeBuilder.b("frameset")) {
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.AfterFrameset);
                }
            } else if (token.j()) {
                if (!htmlTreeBuilder.b("html")) {
                    htmlTreeBuilder.x(this);
                }
            } else {
                htmlTreeBuilder.x(this);
                return false;
            }
            return true;
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.f(token)) {
                htmlTreeBuilder.W(token.a());
                return true;
            } else if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (token.i()) {
                htmlTreeBuilder.x(this);
                return false;
            } else if (token.l() && token.e().F().equals("html")) {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.k() && token.d().F().equals("html")) {
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.AfterAfterFrameset);
                    return true;
                } else if (token.l() && token.e().F().equals("noframes")) {
                    return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                } else {
                    if (token.j()) {
                        return true;
                    }
                    htmlTreeBuilder.x(this);
                    return false;
                }
            }
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (!token.i() && (!token.l() || !token.e().F().equals("html"))) {
                if (HtmlTreeBuilderState.f(token)) {
                    Element v0 = htmlTreeBuilder.v0("html");
                    htmlTreeBuilder.W(token.a());
                    if (v0 != null) {
                        htmlTreeBuilder.e.add(v0);
                        Element selectFirst = v0.selectFirst("body");
                        if (selectFirst != null) {
                            htmlTreeBuilder.e.add(selectFirst);
                            return true;
                        }
                        return true;
                    }
                    return true;
                } else if (token.j()) {
                    return true;
                } else {
                    htmlTreeBuilder.x(this);
                    htmlTreeBuilder.R0(HtmlTreeBuilderState.InBody);
                    return htmlTreeBuilder.j(token);
                }
            } else {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            }
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.h()) {
                htmlTreeBuilder.X(token.b());
                return true;
            } else if (!token.i() && !HtmlTreeBuilderState.f(token) && (!token.l() || !token.e().F().equals("html"))) {
                if (token.j()) {
                    return true;
                }
                if (token.l() && token.e().F().equals("noframes")) {
                    return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InHead);
                }
                htmlTreeBuilder.x(this);
                return false;
            } else {
                return htmlTreeBuilder.z0(token, HtmlTreeBuilderState.InBody);
            }
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.24
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return true;
        }
    };
    
    public static final String a = String.valueOf((char) 0);

    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            a = iArr;
            try {
                iArr[Token.TokenType.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Token.TokenType.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Token.TokenType.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Token.TokenType.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Token.TokenType.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final String[] a = {"base", "basefont", "bgsound", "command", ActionType.LINK};
        public static final String[] b = {"noframes", TtmlNode.TAG_STYLE};
        public static final String[] c = {"body", TtmlNode.TAG_BR, "html"};
        public static final String[] d = {"body", TtmlNode.TAG_BR, "html"};
        public static final String[] e = {"body", TtmlNode.TAG_BR, "head", "html"};
        public static final String[] f = {"basefont", "bgsound", ActionType.LINK, "meta", "noframes", TtmlNode.TAG_STYLE};
        public static final String[] g = {"base", "basefont", "bgsound", "command", ActionType.LINK, "meta", "noframes", "script", TtmlNode.TAG_STYLE, "template", "title"};
        public static final String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", TtmlNode.TAG_P, "section", "summary", "ul"};
        public static final String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
        public static final String[] j = {"address", TtmlNode.TAG_DIV, TtmlNode.TAG_P};
        public static final String[] k = {"dd", "dt"};
        public static final String[] l = {"b", "big", "code", "em", "font", "i", "s", "small", "strike", "strong", TtmlNode.TAG_TT, "u"};
        public static final String[] m = {"applet", "marquee", "object"};
        public static final String[] n = {"area", TtmlNode.TAG_BR, "embed", "img", "keygen", "wbr"};

        /* renamed from: o  reason: collision with root package name */
        public static final String[] f702o = {"param", "source", "track"};
        public static final String[] p = {"action", "name", "prompt"};
        public static final String[] q = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] r = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
        public static final String[] s = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", TtmlNode.TAG_TT, "u"};
        public static final String[] t = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] u = {"tbody", "tfoot", "thead"};
        public static final String[] v = {"td", "th", "tr"};
        public static final String[] w = {"script", TtmlNode.TAG_STYLE, "template"};
        public static final String[] x = {"td", "th"};
        public static final String[] y = {"body", "caption", "col", "colgroup", "html"};
        public static final String[] z = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] A = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] B = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] C = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        public static final String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        public static final String[] F = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        public static final String[] G = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        public static final String[] H = {MetricTracker.Object.INPUT, "keygen", "textarea"};
        public static final String[] I = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] J = {"tbody", "tfoot", "thead"};
        public static final String[] K = {"head", "noscript"};
        public static final String[] L = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] M = {"base", "basefont", "bgsound", ActionType.LINK, "meta", "noframes", "script", TtmlNode.TAG_STYLE, "template", "title"};
        public static final String[] N = {"caption", "colgroup", "tbody", "tfoot", "thead"};
    }

    public static void b(Token.h hVar, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.c.x(TokeniserState.Rawtext);
        htmlTreeBuilder.l0();
        htmlTreeBuilder.R0(Text);
        htmlTreeBuilder.U(hVar);
    }

    public static void c(Token.h hVar, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.c.x(TokeniserState.Rcdata);
        htmlTreeBuilder.l0();
        htmlTreeBuilder.R0(Text);
        htmlTreeBuilder.U(hVar);
    }

    public static boolean d(String str) {
        return StringUtil.isBlank(str);
    }

    public static boolean f(Token token) {
        if (token.g()) {
            return StringUtil.isBlank(token.a().q());
        }
        return false;
    }

    public abstract boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder);
}
