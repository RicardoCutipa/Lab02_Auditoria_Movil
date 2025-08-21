package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import o.kc7;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class h extends kc7 {
    public static final String[] i = {"/[0-9a-z]+/[0-9a-z-]+\\.html"};
    public static final Pattern j = Pattern.compile("\\w+");
    public j h;

    public h() {
        super("filmywap.com", i);
        this.h = new j();
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        try {
            return this.h.b(new URI(z(document)), new HashMap());
        } catch (URISyntaxException e) {
            throw new ExtractException("url is wrong", e);
        }
    }

    public final String z(Document document) {
        Elements select = document.select("#main > div.rows > div.listed > a");
        if (!select.isEmpty()) {
            for (int i2 = 0; i2 < select.size(); i2++) {
                Element element = select.get(i2);
                if (element.absUrl("href").contains("joymovies.com")) {
                    return element.absUrl("href");
                }
            }
            throw new ExtractException("href not contain joymovies.com");
        }
        throw new ExtractException("not find download button");
    }
}
