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
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.gz8;
import o.oq7;
import o.tq1;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class MobiuspaceVideoExtractor extends a {
    public static final Pattern g = Pattern.compile("/video\\?id=(\\d+).*");
    public static final Pattern h = Pattern.compile("/video\\?sourceKey=(.*)&videoId=(\\d+).*");
    public static final String[] i = {"720p", "480p", "360p"};

    /* loaded from: classes4.dex */
    public enum VideoTag {
        TAG_720P("720p", "22"),
        TAG_480P("480p", "43"),
        TAG_360P("360p", "18");
        
        private String format;
        private String tag;

        VideoTag(String str, String str2) {
            this.format = str;
            this.tag = str2;
        }

        public static String getTag(String str) {
            VideoTag[] values;
            for (VideoTag videoTag : values()) {
                if (videoTag.format.equalsIgnoreCase(str)) {
                    return videoTag.tag;
                }
            }
            return null;
        }
    }

    public MobiuspaceVideoExtractor() {
        super("video.mobiuspace.com", "/video\\?id=(\\d+).*", "/video\\?sourceKey=(.*)&videoId=(\\d+).*");
    }

    public static String l(String str) {
        if (str != null) {
            String[] split = str.split("-", 2);
            if (split.length < 2) {
                return str;
            }
            if ("instagram".equals(split[0])) {
                return "ins-" + split[1];
            } else if ("youtube".equals(split[0])) {
                return "ytb-" + split[1];
            } else if (SnaptubeNativeAdModel.NETWORK_NAME.equals(split[0])) {
                return split[1];
            } else {
                if ("ugc".equals(split[0])) {
                    return split[1];
                }
                return str;
            }
        }
        throw new RuntimeException("sourceKey is null");
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        String group;
        String str;
        String string;
        VideoInfo videoInfo = new VideoInfo();
        boolean o2 = o(uri.toString());
        if (!o2) {
            Matcher matcher = g.matcher(oq7.b(uri.toString(), ""));
            if (matcher.find()) {
                str = matcher.group(1);
                group = null;
            } else {
                throw new ExtractRuleException("video id not found");
            }
        } else {
            Matcher matcher2 = h.matcher(uri.toString());
            if (matcher2.find()) {
                String group2 = matcher2.group(2);
                group = matcher2.group(1);
                str = group2;
            } else {
                throw new ExtractException("white gloves pattern match failed");
            }
        }
        JSONObject m = m(str);
        p(videoInfo, m, o2);
        if (!o2 && "whiteGloves".equals(m.getString(MediationEventBus.PARAM_PROVIDER))) {
            group = m.getString("sourceKey");
            o2 = true;
        }
        if (!o2) {
            group = m.getString("sourceKey");
        }
        String l = l(group);
        if (o2) {
            string = uri.toString();
        } else {
            string = m.getString("url");
        }
        videoInfo.setDownloadInfoList(n(l, string, "wm-"));
        return videoInfo;
    }

    public final JSONObject m(String str) {
        String A = gz8.A(String.format("http://api.snaptube.app/video/simple/list?ids[]=%s", str));
        if (!oq7.f(A)) {
            try {
                JSONArray jSONArray = new JSONArray(A);
                if (jSONArray.length() != 0) {
                    return jSONArray.getJSONObject(0);
                }
                throw new ExtractRuleException("video not found");
            } catch (Exception unused) {
                throw new ExtractRuleException("parse json failed!");
            }
        }
        throw new ExtractException("resp is black");
    }

    public final List n(String str, String str2, String str3) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str4 : i) {
            DownloadInfo c = tq1.c(str4, DownloadInfo.EXT_MP4, str2, String.format("http://d3rxegl586f1ks.cloudfront.net/%s/%s.mp4", str, str3 + str4), 0L);
            c.setMime(MimeTypes.VIDEO_MP4);
            c.setTag(VideoTag.getTag(str4));
            c.setCodec(1);
            c.setQuality(Integer.valueOf(DownloadInfo.Quality.getQuality(str4)));
            arrayList.add(c);
        }
        return arrayList;
    }

    public final boolean o(String str) {
        return h.matcher(str).find();
    }

    public final void p(VideoInfo videoInfo, JSONObject jSONObject, boolean z) {
        StringBuilder sb;
        String[] split = jSONObject.getString("sourceKey").split("-", 2);
        videoInfo.setExpires(-1);
        videoInfo.setTitle(jSONObject.getString("title"));
        videoInfo.setThumbnail(jSONObject.getJSONObject("cover").getString("large"));
        videoInfo.setDuration(jSONObject.getInt(IntentUtil.DURATION));
        if (z) {
            sb = new StringBuilder();
            sb.append("wg");
        } else {
            sb = new StringBuilder();
            sb.append(split[0]);
        }
        sb.append(jSONObject.getLong("id"));
        videoInfo.setMetaKey(sb.toString());
    }
}
