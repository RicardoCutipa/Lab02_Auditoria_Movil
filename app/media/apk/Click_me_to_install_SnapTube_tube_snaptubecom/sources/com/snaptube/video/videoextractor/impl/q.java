package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.MpdItem;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.do8;
import o.gz8;
import o.h08;
import o.kc7;
import o.ss3;
import o.tq1;
import o.wg4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class q extends kc7 {
    public static final Pattern h = Pattern.compile("^/(?:(r|user)/([^/]+))?/comments/([^/]+)(?:/[^/]+)*/?$");
    public static final Pattern i = Pattern.compile("^/r/([^/]+)/s/([^/?#&]+)(?:[/?#&].*)?$");

    public q() {
        super("^(\\w+\\.)?reddit(media)?\\.com$", "^/(?:(r|user)/([^/]+))?/comments/([^/]+)(?:/[^/]+)*/?$", "^/r/([^/]+)/s/([^/?#&]+)(?:[/?#&].*)?$");
    }

    public final String A(String str) {
        return gz8.A(String.format("https://www.reddit.com/%s/.json", str));
    }

    public VideoInfo B(String str, String str2, JSONObject jSONObject) {
        VideoInfo G = G(str, str2, jSONObject);
        if (!do8.f(G)) {
            G = H(str, str2, jSONObject);
        }
        if (!do8.f(G)) {
            G = J(str, jSONObject);
        }
        if (do8.f(G)) {
            G.setTitle(jSONObject.optString("title"));
            G.setThumbnail(M(jSONObject.optString(Format.Fields.THUMBNAIL)));
        }
        return G;
    }

    public final String C(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("https?://v\\.redd\\.it/([^/?#&]+)").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    public final JSONObject D(JSONArray jSONArray) {
        if (ss3.g(jSONArray)) {
            return null;
        }
        JSONObject optJSONObject = jSONArray.optJSONObject(0);
        int optInt = optJSONObject.optInt("width") * optJSONObject.optInt("height");
        for (int i2 = 1; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject2 = jSONArray.optJSONObject(i2);
            int optInt2 = optJSONObject2.optInt("width") * optJSONObject2.optInt("height");
            if (optInt2 > optInt) {
                optJSONObject = optJSONObject2;
                optInt = optInt2;
            }
        }
        return optJSONObject;
    }

    public String E(String str, String str2) {
        if (!h08.b(str2) && !str2.startsWith("http")) {
            try {
                URI uri = new URI(str);
                String path = uri.getPath();
                int lastIndexOf = path.lastIndexOf(47);
                int lastIndexOf2 = path.lastIndexOf(".mpd");
                if (lastIndexOf != -1 && lastIndexOf2 != -1) {
                    return new URI(uri.getScheme(), uri.getHost(), path.substring(0, lastIndexOf + 1) + str2, null).toString();
                }
            } catch (URISyntaxException unused) {
            }
        }
        return str2;
    }

    public final List F(String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (h08.b(str2)) {
            return arrayList;
        }
        List d = wg4.d(str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        for (int i2 = 0; i2 < d.size(); i2++) {
            MpdItem mpdItem = (MpdItem) d.get(i2);
            if (mpdItem.f() != null && mpdItem.f().contains("video/")) {
                z = true;
            } else {
                z = false;
            }
            if (!hashSet.contains(mpdItem.j()) && ((!z || !hashSet2.contains(Integer.valueOf(mpdItem.e()))) && (z || hashSet3.isEmpty()))) {
                if (z) {
                    hashSet.add(mpdItem.j());
                    hashSet2.add(Integer.valueOf(mpdItem.e()));
                } else {
                    hashSet3.add(mpdItem.j());
                }
                String E = E(str2, mpdItem.j());
                DownloadInfo c = tq1.c(K(mpdItem.e()), gz8.k(E), str, E, 0L);
                c.setMime(mpdItem.f());
                if (z) {
                    c.setTag("RD_VIDEO_MIX_" + c.getAlias());
                } else {
                    c.setTag("RD_AUDIO_MIX_m4a_" + i2);
                    c.setAlias("m4a");
                    c.setFormatExt("m4a");
                }
                arrayList.add(c);
            }
        }
        return arrayList;
    }

    public final VideoInfo G(String str, String str2, JSONObject jSONObject) {
        JSONObject l;
        String o2 = ss3.o(jSONObject, "url");
        if (h08.b(o2)) {
            return null;
        }
        try {
            URI uri = new URI(o2);
            if (!uri.getHost().contains("reddit.com")) {
                return null;
            }
            String path = uri.getPath();
            if (!path.contains("/" + str2) || (l = ss3.l(jSONObject, "media_metadata")) == null) {
                return null;
            }
            VideoInfo videoInfo = new VideoInfo();
            try {
                List<DownloadInfo> arrayList = new ArrayList<>();
                Iterator it2 = l.keySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    JSONObject optJSONObject = l.optJSONObject((String) it2.next());
                    String optString = optJSONObject.optString("e");
                    if ("RedditVideo".equals(optString)) {
                        List<DownloadInfo> F = F(str, M(optJSONObject.optString("dashUrl")));
                        if (!F.isEmpty()) {
                            arrayList = F;
                            break;
                        }
                    } else if ("Image".equals(optString)) {
                        String o3 = ss3.o(optJSONObject, "s", "u");
                        if (!h08.b(o3)) {
                            arrayList.add(m(str, M(o3)));
                        }
                    }
                }
                videoInfo.setDownloadInfoList(arrayList);
            } catch (Exception unused) {
            }
            return videoInfo;
        } catch (Exception unused2) {
            return null;
        }
    }

    public final VideoInfo H(String str, String str2, JSONObject jSONObject) {
        JSONObject l = ss3.l(jSONObject, "crosspost_parent_list", "secure_media", "reddit_video");
        if (l == null) {
            l = ss3.l(jSONObject, "secure_media", "reddit_video");
        }
        if (l != null) {
            VideoInfo videoInfo = new VideoInfo();
            String optString = l.optString("fallback_url");
            String optString2 = l.optString("dash_url");
            String C = C(optString);
            if (C != null) {
                str2 = C;
            }
            if (h08.b(optString2)) {
                optString2 = "https://v.redd.it/" + str2 + "/DASHPlaylist.mpd";
            }
            String M = M(optString2);
            if (M.contains(".mpd")) {
                videoInfo.setDownloadInfoList(F(str, M));
            }
            return videoInfo;
        }
        return null;
    }

    public final void I(String str, JSONObject jSONObject, List list) {
        String o2 = ss3.o(jSONObject, "source", "url");
        if (h08.b(o2)) {
            JSONArray k = ss3.k(jSONObject, "resolutions");
            if (!ss3.g(k)) {
                o2 = ss3.o(D(k), "url");
            }
        }
        if (!h08.b(o2)) {
            list.add(m(str, M(o2)));
        }
    }

    public final VideoInfo J(String str, JSONObject jSONObject) {
        JSONArray k = ss3.k(jSONObject, SnaptubeNetworkAdapter.PREVIEW_MODE, "images");
        if (!ss3.g(k)) {
            VideoInfo videoInfo = new VideoInfo();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < k.length(); i2++) {
                JSONObject optJSONObject = k.optJSONObject(i2);
                L(str, optJSONObject, arrayList);
                if (!arrayList.isEmpty()) {
                    break;
                }
                I(str, optJSONObject, arrayList);
            }
            videoInfo.setDownloadInfoList(arrayList);
            return videoInfo;
        }
        return null;
    }

    public final String K(int i2) {
        String str = i2 + "P";
        if (i2 == 0) {
            return "MP4 High Quality";
        }
        return str;
    }

    public final void L(String str, JSONObject jSONObject, List list) {
        JSONArray k = ss3.k(jSONObject, "variants", DownloadInfo.EXT_MP4, "resolutions");
        if (ss3.g(k)) {
            return;
        }
        for (int i2 = 0; i2 < k.length(); i2++) {
            JSONObject optJSONObject = k.optJSONObject(i2);
            String optString = optJSONObject.optString("url");
            if (!h08.b(optString)) {
                list.add(z(str, K(optJSONObject.optInt("height")), M(optString)));
            }
        }
    }

    public final String M(String str) {
        if (!h08.b(str)) {
            return Jsoup.parse(str).text();
        }
        return str;
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        String str;
        String path = uri.getPath();
        String uri2 = uri.toString();
        if (y(path)) {
            uri2 = gz8.l(uri2);
            try {
                path = new URI(uri2).getPath();
            } catch (URISyntaxException e) {
                throw new ExtractException(1, e.getMessage());
            }
        }
        Matcher matcher = h.matcher(path);
        if (matcher.matches()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            String group3 = matcher.group(3);
            if (group != null && group2 != null) {
                str = group + "/" + group2 + "/comments/" + group3;
            } else {
                str = "comments/" + group3;
            }
            try {
                VideoInfo B = B(uri2, group3, ss3.l(new JSONArray(A(str)), 0, "data", "children", 0, "data"));
                if (do8.f(B)) {
                    q(B, uri2);
                    return B;
                }
                throw new ExtractException(6, "video info is null");
            } catch (JSONException e2) {
                throw new ExtractException(9, e2.getMessage());
            }
        }
        throw new ExtractException(1, "url not match");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        return null;
    }

    @Override // o.kc7
    public void s(DownloadInfo downloadInfo, int i2) {
        if (downloadInfo.getTag() == null || h08.a(downloadInfo.getTag(), "default")) {
            super.s(downloadInfo, i2);
        }
    }

    @Override // o.kc7
    public boolean y(String str) {
        return i.matcher(str).find();
    }

    public final DownloadInfo z(String str, String str2, String str3) {
        DownloadInfo e = tq1.e(str2, DownloadInfo.EXT_MP4, str, Collections.singletonList(str3), 0L);
        e.setMime(MimeTypes.VIDEO_MP4);
        return e;
    }
}
