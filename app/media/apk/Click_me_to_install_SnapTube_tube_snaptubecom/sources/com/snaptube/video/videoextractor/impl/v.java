package com.snaptube.video.videoextractor.impl;

import com.google.android.exoplayer2.offline.DownloadRequest;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import o.gz8;
import o.kc7;
import o.oq7;
import o.rq1;
import o.tq1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class v extends kc7 {
    public static final Pattern h = Pattern.compile("vod_title_page_config\\s*=\\s*(.*?)</script>", 32);

    public v() {
        super("vimeo.com", "/\\d+", "/\\d+/.*", "/channels/staffpicks", "/channels/staffpicks/\\d+", "/ondemand/\\w+", "/ondemand/(?!discover$|startselling$)[^/]+/\\d+");
    }

    public static VideoInfo z(JSONObject jSONObject, String str) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(15L));
        JSONObject jSONObject2 = jSONObject.getJSONObject("video");
        videoInfo.setTitle(jSONObject2.getString("title"));
        videoInfo.setDuration(jSONObject2.getInt(IntentUtil.DURATION));
        videoInfo.setThumbnail(jSONObject2.getJSONObject("thumbs").getString("base") + "_320.jpg");
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject3 = jSONObject.getJSONObject(AdActivity.REQUEST_KEY_EXTRA);
        if (jSONObject3.has("expires")) {
            videoInfo.setExpires(jSONObject3.getInt("expires"));
        }
        JSONArray jSONArray = jSONObject3.getJSONObject("files").getJSONArray(DownloadRequest.TYPE_PROGRESSIVE);
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i);
            String string = jSONObject4.getString("url");
            String k = gz8.k(string);
            String format = String.format("%s - %s", jSONObject4.getString(Format.Fields.QUALITY).toUpperCase(), k.toUpperCase());
            DownloadInfo e = tq1.e(format, k, str, Collections.singletonList(string), 0L);
            e.setTag(String.format("%s", format));
            arrayList.add(e);
        }
        Collections.sort(arrayList, new rq1());
        videoInfo.setDownloadInfoList(arrayList);
        return videoInfo;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        String str;
        Element first = document.select(".player.js-player").first();
        if (first != null) {
            str = first.dataset().get("config-url");
        } else {
            Matcher matcher = h.matcher(document.html());
            if (matcher.find()) {
                try {
                    str = new JSONObject(matcher.group(1)).getJSONObject("player").getString(PubnativeConfigModel.ConfigContract.CONFIG_URL);
                } catch (JSONException unused) {
                    throw new IOException("cannot parser config");
                }
            } else {
                str = null;
            }
        }
        if (!oq7.h(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(gz8.A(str));
            tq1.p(map);
            return z(jSONObject, document.baseUri());
        } catch (JSONException unused2) {
            throw new IOException("cannot parser config");
        }
    }

    @Override // o.kc7
    public String w(DownloadInfo downloadInfo, int i) {
        return downloadInfo.getTag();
    }
}
