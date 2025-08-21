package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.ExtractRuleException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.gz8;
import o.oq7;
import o.tq1;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class l extends a {
    public static final Pattern g = Pattern.compile("/tiktok/video\\?id=(\\d+).*");
    public static final String[] h = {"720p", "480p", "360p"};

    public l() {
        super("musical.ly", "/tiktok/video\\?id=(\\d+).*");
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        Matcher matcher = g.matcher(oq7.b(uri.toString(), ""));
        if (matcher.find()) {
            String A = gz8.A(String.format("http://api.snaptube.app/video/simple/list?ids[]=%s", matcher.group(1)));
            if (!oq7.f(A)) {
                try {
                    JSONArray jSONArray = new JSONArray(A);
                    if (jSONArray.length() != 0) {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        String string = jSONObject.getString("sourceKey");
                        String[] split = string.split("-");
                        videoInfo.setExpires(-1);
                        videoInfo.setTitle(jSONObject.getString("title"));
                        videoInfo.setThumbnail(jSONObject.getJSONObject("cover").getString("large"));
                        videoInfo.setDuration(jSONObject.getInt(IntentUtil.DURATION));
                        videoInfo.setMetaKey(split[0] + jSONObject.getLong("id"));
                        videoInfo.setDownloadInfoList(l(MobiuspaceVideoExtractor.l(string), jSONObject.getString("url")));
                        return videoInfo;
                    }
                    throw new ExtractRuleException("video not found");
                } catch (Exception unused) {
                    throw new ExtractRuleException("parse json failed!");
                }
            }
            throw new ExtractException("");
        }
        throw new ExtractRuleException("video id not found");
    }

    public final List l(String str, String str2) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str3 : h) {
            DownloadInfo c = tq1.c(str3, DownloadInfo.EXT_MP4, str2, String.format("http://d3rxegl586f1ks.cloudfront.net/%s/%s.mp4", str, "wm-wz-" + str3), 0L);
            c.setTag(str3);
            c.setMime(MimeTypes.VIDEO_MP4);
            c.setCodec(1);
            c.setQuality(Integer.valueOf(DownloadInfo.Quality.getQuality(str3)));
            arrayList.add(c);
        }
        return arrayList;
    }
}
