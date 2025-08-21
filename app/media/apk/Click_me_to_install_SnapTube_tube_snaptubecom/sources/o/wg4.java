package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.model.MpdItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class wg4 {
    public static List a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Document parse = Jsoup.parse(str);
            Elements elementsByTag = parse.getElementsByTag("Period");
            long b = b(parse, elementsByTag);
            for (int i = 0; i < elementsByTag.size(); i++) {
                Elements elementsByTag2 = elementsByTag.get(i).getElementsByTag("AdaptationSet");
                for (int i2 = 0; i2 < elementsByTag2.size(); i2++) {
                    Element element = elementsByTag2.get(i2);
                    Elements elementsByTag3 = element.getElementsByTag("Representation");
                    for (int i3 = 0; i3 < elementsByTag3.size(); i3++) {
                        Element element2 = elementsByTag3.get(i3);
                        Elements elementsByTag4 = element2.getElementsByTag("BaseURL");
                        if (!elementsByTag4.isEmpty()) {
                            String attr = element2.attr("mimeType");
                            if (attr.isEmpty()) {
                                attr = element.attr("mimeType");
                            }
                            String text = elementsByTag4.get(0).text();
                            if (!h08.b(text)) {
                                MpdItem mpdItem = new MpdItem();
                                mpdItem.t(text);
                                mpdItem.q(i);
                                mpdItem.n(i2);
                                mpdItem.s(i3);
                                mpdItem.p(attr);
                                mpdItem.r(element2.attr("FBQualityLabel"));
                                mpdItem.u(mc5.a(element2.attr("width")));
                                mpdItem.o(mc5.a(element2.attr("height")));
                                mpdItem.l(element2.attr("codecs"));
                                mpdItem.m(b);
                                arrayList.add(mpdItem);
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static long b(Element element, Elements elements) {
        Element g = uw3.g(element, "MPD");
        if (g != null) {
            String attr = g.attr("mediaPresentationDuration");
            if (h08.b(attr) && !elements.isEmpty()) {
                attr = elements.get(0).attr(IntentUtil.DURATION);
            }
            return c(attr);
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
        if (r5 != 'S') goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long c(java.lang.String r10) {
        /*
            r0 = 0
            if (r10 == 0) goto L63
            java.lang.String r2 = "PT"
            boolean r2 = r10.startsWith(r2)
            if (r2 != 0) goto Ld
            goto L63
        Ld:
            r2 = 2
            java.lang.String r10 = r10.substring(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            r4 = 0
        L19:
            int r5 = r10.length()
            if (r4 >= r5) goto L63
            char r5 = r10.charAt(r4)
            r6 = 48
            if (r5 < r6) goto L2b
            r6 = 57
            if (r5 <= r6) goto L2f
        L2b:
            r6 = 46
            if (r5 != r6) goto L33
        L2f:
            r2.append(r5)
            goto L60
        L33:
            int r6 = r2.length()
            if (r6 != 0) goto L3a
            goto L60
        L3a:
            java.lang.String r6 = r2.toString()
            double r6 = java.lang.Double.parseDouble(r6)
            r8 = 72
            if (r5 == r8) goto L57
            r8 = 77
            if (r5 == r8) goto L52
            r8 = 83
            if (r5 == r8) goto L4f
            goto L5d
        L4f:
            long r5 = (long) r6
            long r0 = r0 + r5
            goto L5d
        L52:
            r8 = 4633641066610819072(0x404e000000000000, double:60.0)
        L54:
            double r6 = r6 * r8
            goto L4f
        L57:
            r8 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto L54
        L5d:
            r2.setLength(r3)
        L60:
            int r4 = r4 + 1
            goto L19
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.wg4.c(java.lang.String):long");
    }

    public static List d(String str) {
        try {
            return a(gz8.A(str));
        } catch (IOException unused) {
            return new ArrayList();
        }
    }
}
