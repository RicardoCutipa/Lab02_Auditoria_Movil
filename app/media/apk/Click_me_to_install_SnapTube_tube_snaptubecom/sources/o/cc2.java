package o;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public abstract class cc2 implements ba2 {
    public static final Pattern a = Pattern.compile("width:(\\d+)px;height:(\\d+)px");
    public static final Pattern b = Pattern.compile("s\\.handle\\((.*?)\\);");

    public static List o(String str) {
        JSONArray optJSONArray;
        Matcher matcher = b.matcher(str);
        if (matcher.find()) {
            str = matcher.group(1);
        }
        JSONArray optJSONArray2 = new JSONObject(str).optJSONArray("instances");
        if (optJSONArray2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray2.length(); i++) {
            JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i);
            if (optJSONArray3 != null && (optJSONArray = optJSONArray3.optJSONArray(1)) != null && "VideoConfig".equals(optJSONArray.optString(0))) {
                arrayList.add(optJSONArray3.getJSONArray(2).getJSONObject(0));
            }
        }
        return arrayList;
    }

    public abstract String a(PageContext pageContext);

    public final List b(List list, boolean z) {
        if (su0.d(list)) {
            return null;
        }
        if (!z) {
            return ((com.snaptube.video.videoextractor.impl.facebook.c) list.get(0)).h();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((com.snaptube.video.videoextractor.impl.facebook.c) it2.next()).g());
        }
        return arrayList;
    }

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        String a2 = a(pageContext);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36"));
        arrayList.add(new HttpHeader("sec-fetch-mode", "navigate"));
        arrayList.add(new HttpHeader("sec-fetch-site", "none"));
        arrayList.add(new HttpHeader("sec-fetch-user", "?1"));
        try {
            String C = gz8.C(a2, arrayList);
            if (!h08.b(C)) {
                return p(pageContext, a2, C);
            }
            throw new ExtractException(4, "html is empty");
        } catch (IOException e) {
            throw new ExtractException(14, e.getMessage(), e);
        }
    }

    public final String e(Document document) {
        Elements select = document.select("script");
        if (select == null || select.size() == 0) {
            return null;
        }
        Element element = null;
        for (int size = select.size() - 1; size >= 0; size--) {
            Element element2 = select.get(size);
            if (element2.data().contains(".mp4")) {
                element = element2;
            }
        }
        if (element == null) {
            return null;
        }
        return element.data();
    }

    public final boolean f(Element element) {
        if (element.hasAttr("data-src")) {
            return true;
        }
        Elements parents = element.parents();
        if (parents == null) {
            return false;
        }
        Iterator<Element> it2 = parents.iterator();
        while (it2.hasNext()) {
            if ("a".equals(it2.next().tag().getName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(List list, List list2) {
        int size;
        int size2;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (list2 == null) {
            size2 = 0;
        } else {
            size2 = list2.size();
        }
        if (size + size2 <= 1) {
            return false;
        }
        return true;
    }

    public final String h(Document document) {
        Element body;
        Elements elementsByAttributeValue;
        if (document == null || (body = document.body()) == null || (elementsByAttributeValue = body.getElementsByAttributeValue("role", "img")) == null || elementsByAttributeValue.size() != 1) {
            return null;
        }
        return elementsByAttributeValue.attr("aria-label");
    }

    public final List i(List list) {
        Object obj;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                gm5 s = com.snaptube.video.videoextractor.impl.facebook.a.s(ss3.l((JSONObject) it2.next(), "videoData", 0), 0);
                if (s != null && (obj = s.b) != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        throw new NullPointerException("videoConfigs");
    }

    public final String j(Element element) {
        if (element == null) {
            return null;
        }
        String attr = element.attr("src");
        if (h08.b(attr)) {
            return element.attr("href");
        }
        return attr;
    }

    public final List k(Document document, String str) {
        List<Element> l = l(document);
        if (su0.d(l)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Element element : l) {
            if (f(element)) {
                arrayList.add(element.attr("src"));
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(com.snaptube.video.videoextractor.impl.facebook.b.c((String) arrayList.get(i), str, i));
        }
        return arrayList2;
    }

    public final List l(Document document) {
        int i;
        int i2;
        Elements select = document.select("img");
        if (select.size() == 0) {
            select = document.select("link[as=image]");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = select.iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.hasAttr("width")) {
                i = mc5.a(next.attr("width"));
                i2 = mc5.a(next.attr("height"));
            } else {
                if (next.hasAttr(TtmlNode.TAG_STYLE)) {
                    String attr = next.attr(TtmlNode.TAG_STYLE);
                    if (!h08.b(attr)) {
                        Matcher matcher = a.matcher(attr);
                        if (matcher.find()) {
                            int a2 = mc5.a(matcher.group(1));
                            i2 = mc5.a(matcher.group(2));
                            i = a2;
                        }
                    }
                }
                i = 0;
                i2 = 0;
            }
            if ((i > 50 && i2 > 50) || (i == 0 && i2 == 0)) {
                if (!h08.b(j(next))) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final String m(Document document) {
        List<Element> l = l(document);
        if (su0.d(l)) {
            return null;
        }
        for (Element element : l) {
            if (!f(element)) {
                return j(element);
            }
        }
        return null;
    }

    public final String n(Document document) {
        Elements select = document.select(TtmlNode.TAG_P);
        if (select.size() == 0) {
            return null;
        }
        return select.get(0).text();
    }

    public final VideoInfo p(PageContext pageContext, String str, String str2) {
        boolean z;
        Document parse = Jsoup.parse(str2, pageContext.i());
        ArrayList arrayList = new ArrayList();
        List k = k(parse, str);
        su0.a(arrayList, k);
        String e = e(parse);
        if (!h08.b(e)) {
            VideoInfo f = com.snaptube.video.videoextractor.impl.facebook.a.f(e, pageContext.i(), "");
            if (do8.f(f)) {
                if (!f.isMultiMedia()) {
                    f.setThumbnail(m(parse));
                }
                f.setTitle(n(parse));
                f.setArtist(h(parse));
                return f;
            }
            List q = q(e);
            z = g(k, q);
            su0.a(arrayList, b(q, z));
        } else {
            z = false;
        }
        if (!su0.d(arrayList)) {
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setDownloadInfoList(arrayList);
            videoInfo.setTitle(n(parse));
            videoInfo.setThumbnail(m(parse));
            videoInfo.setMultiMedia(z);
            videoInfo.setArtist(h(parse));
            return videoInfo;
        }
        throw new ExtractException(6, "parse empty");
    }

    public final List q(String str) {
        List o2 = o(str);
        if (o2 != null && !o2.isEmpty()) {
            return i(o2);
        }
        return null;
    }
}
