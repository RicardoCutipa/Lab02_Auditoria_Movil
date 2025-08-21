package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.kc7;
import o.oq7;
import o.tq1;
import o.uw3;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class n extends kc7 {
    public static final Pattern h = Pattern.compile("_palcoq.push\\((.*?)\\);");
    public static final Pattern i = Pattern.compile("palcomp3.com/[-_\\w]+/([-_\\w]+)");

    public n() {
        super("m.palcomp3.com", "/[-_\\w]+/[-_\\w]+");
        super.k("palcomp3");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        ArrayList arrayList = new ArrayList();
        videoInfo.setThumbnail(uw3.c(document, "img.art-foto", "src"));
        String baseUri = document.baseUri();
        Matcher matcher = i.matcher(baseUri);
        Matcher matcher2 = h.matcher(document.html());
        if (matcher2.find() && matcher.find()) {
            String group = matcher.group(1);
            JSONArray jSONArray = new JSONArray(matcher2.group(1));
            JSONArray jSONArray2 = jSONArray.getJSONObject(jSONArray.length() - 1).getJSONArray("musicas");
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                if (jSONObject.getString("dns").equals(group)) {
                    videoInfo.setTitle(jSONObject.getString("nome"));
                    String string = jSONObject.getString("mp3");
                    if (oq7.h(string)) {
                        arrayList.add(tq1.g(string, baseUri));
                    }
                } else {
                    i2++;
                }
            }
        }
        videoInfo.setDownloadInfoList(arrayList);
        return videoInfo;
    }

    @Override // o.kc7
    public String u() {
        return "palcomp3.com/[-_\\w]+/([-_\\w]+)";
    }
}
