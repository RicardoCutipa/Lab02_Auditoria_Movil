package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import o.g63;
import o.gz8;
import o.kc7;
import o.oq7;
import o.tq1;
import o.uw3;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
/* loaded from: classes4.dex */
public class e extends kc7 {
    public static final String[] h = {"/Episode/.*?\\.html", "/Video/.*?\\.html"};

    public e() {
        super("live.cima4u.tv", h);
    }

    public final List A(String str, String str2) {
        LinkedList linkedList = new LinkedList();
        JSONObject jSONObject = new JSONObject(new JSONObject(g63.a(uw3.d(Jsoup.parse(gz8.C(uw3.c(Jsoup.parse(gz8.G(str, gz8.t(str2, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"), null)), "iframe", "src"), gz8.t(str, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"))), "div[data-module=OKVideo]", "data-options"))).getJSONObject("flashvars").getString(TtmlNode.TAG_METADATA));
        InputSource inputSource = new InputSource();
        inputSource.setCharacterStream(new StringReader(jSONObject.getString("metadataEmbedded")));
        try {
            NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputSource).getElementsByTagName("Representation");
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                Element element = (Element) elementsByTagName.item(i);
                String str3 = element.getAttribute("height") + " P";
                String attribute = element.getAttribute("mimeType");
                if (!oq7.g(attribute)) {
                    attribute = DownloadInfo.EXT_MP4;
                } else {
                    String[] split = attribute.trim().split("/");
                    if (split.length == 2) {
                        attribute = split[1];
                    }
                }
                String str4 = attribute;
                NodeList elementsByTagName2 = element.getElementsByTagName("BaseURL");
                if (elementsByTagName2.getLength() != 0) {
                    String textContent = elementsByTagName2.item(0).getTextContent();
                    System.out.println(textContent);
                    linkedList.add(tq1.c(str3, str4, str, textContent, z(textContent, str2)));
                }
            }
            return linkedList;
        } catch (ParserConfigurationException e) {
            throw new ExtractException("parse xml error", e);
        } catch (SAXException e2) {
            throw new ExtractException("parse sax error", e2);
        }
    }

    public final VideoInfo B(Document document, VideoInfo videoInfo) {
        Map C = C(document);
        if (!C.isEmpty() && C.containsKey("ok")) {
            videoInfo.setDownloadInfoList(A((String) C.get("ok"), document.baseUri()));
            return videoInfo;
        }
        throw new ExtractException("not found the source site");
    }

    public final Map C(Document document) {
        HashMap hashMap = new HashMap();
        Iterator<org.jsoup.nodes.Element> it2 = document.select("div.watchSectionServers > div.container > div a").iterator();
        while (it2.hasNext()) {
            org.jsoup.nodes.Element next = it2.next();
            String lowerCase = next.text().trim().toLowerCase(Locale.ENGLISH);
            hashMap.put(lowerCase, "http://live.cima4u.tv/structure/server.php?id=" + next.attr("data-link"));
        }
        return hashMap;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        String h2 = uw3.h(document, "div.movieSection > div.breadCrumbs > div#mpbreadcrumbs > a");
        if (oq7.i(h2)) {
            videoInfo.setTitle(h2);
            String c = uw3.c(document, "div.movieSection > div.container > div.poster > img", "src");
            String c2 = uw3.c(document, "div.movieSection > div.container > div.poster > img", "data-src");
            if (oq7.i(c) || oq7.i(c2)) {
                if (!oq7.i(c)) {
                    c = c2;
                }
                videoInfo.setThumbnail(c);
            }
            return B(document, videoInfo);
        }
        throw new ExtractException("could not find title");
    }

    public final long z(String str, String str2) {
        try {
            return gz8.r(str, true, gz8.t(str2, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36")).longValue();
        } catch (IOException unused) {
            return 0L;
        }
    }
}
