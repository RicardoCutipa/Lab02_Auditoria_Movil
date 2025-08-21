package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.do8;
import o.kc7;
import o.oq7;
import o.tq1;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class c extends kc7 {
    public static final Pattern h = Pattern.compile("javascript:dr\\.mirrorPlay\\((\\d+)\\);");
    public static final Pattern i = Pattern.compile("\\(mirror\\s+==\\s+(\\d+)\\)\\s+\\{\\s+.*\\s*dr\\.mirrorPlayer\\(\"([^\"]+)\"\\)");

    public c() {
        super("animeyt.tv", "/ver/[\\w-]+");
    }

    public Map A(Elements elements) {
        HashMap hashMap = new HashMap();
        if (elements != null) {
            Iterator<Element> it2 = elements.iterator();
            while (it2.hasNext()) {
                Element next = it2.next();
                Matcher matcher = h.matcher(next.attr("href"));
                if (matcher.find()) {
                    hashMap.put(matcher.group(1), next.text());
                }
            }
        }
        return hashMap;
    }

    public Map B(String str, Map map) {
        HashMap hashMap = new HashMap();
        Matcher matcher = i.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                hashMap.put(map.get(group), matcher.group(2));
            }
        }
        return hashMap;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        do8.c(document, videoInfo);
        z(videoInfo, document);
        return videoInfo;
    }

    public void z(VideoInfo videoInfo, Document document) {
        Map B = B(document.html(), A(document.select(".ver-anime__mirror")));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : B.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (oq7.i(str2) && !str2.contains("api.animeyt.tv")) {
                arrayList.add(tq1.e("Opción " + str + " MP4", DownloadInfo.EXT_MP4, document.baseUri(), Collections.singletonList(str2), 0L));
            }
        }
        videoInfo.setDownloadInfoList(arrayList);
    }
}
