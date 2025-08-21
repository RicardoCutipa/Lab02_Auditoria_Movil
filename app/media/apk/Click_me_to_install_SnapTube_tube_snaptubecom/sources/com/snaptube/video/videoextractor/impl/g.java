package com.snaptube.video.videoextractor.impl;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.ba2;
import o.be2;
import o.bk5;
import o.do8;
import o.eb2;
import o.fc2;
import o.g78;
import o.gc2;
import o.gq6;
import o.gz8;
import o.h08;
import o.hc2;
import o.ic2;
import o.jc2;
import o.k47;
import o.k78;
import o.k81;
import o.kn8;
import o.lb1;
import o.lu3;
import o.mu3;
import o.su0;
import o.zb8;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes4.dex */
public class g extends a implements ba2 {
    public static final Pattern A;
    public static final Pattern B;
    public static final Pattern C;
    public static final Pattern D;
    public static final Pattern E;
    public static final Pattern F;
    public static final Pattern G;
    public static final Pattern H;
    public static final Pattern I;
    public static final Pattern[] J;
    public static final String[] K;
    public static final Pattern L;
    public static final Pattern M;
    public static final Pattern N;
    public static final Pattern[] O;
    public static final Pattern P;
    public static final Pattern Q;
    public static final Pattern R;
    public static final Pattern S;
    public static final Pattern T;
    public static final Pattern U;
    public static final Pattern[] V;
    public static final Pattern W;
    public static final Pattern X;
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static final Pattern l;
    public static final Pattern m;
    public static final Pattern n;

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f492o;
    public static final Pattern p;
    public static final Pattern q;
    public static final Pattern r;
    public static final Pattern s;
    public static final Pattern t;
    public static final Pattern u;
    public static final Pattern v;
    public static final Pattern w;
    public static final Pattern x;
    public static final Pattern y;
    public static final Pattern z;
    public final List g;
    public final Pattern[] h;

    static {
        Pattern compile = Pattern.compile("/(?:[^/]+/photos/[^/]+/(\\d+)|photo.php.*?[?&]?fbid=(\\d+)).*");
        i = compile;
        Pattern compile2 = Pattern.compile("(?:.*#!)?/groups/\\d+\\?(?:.*&)?id=(\\d+).*");
        j = compile2;
        Pattern compile3 = Pattern.compile("^/groups/([^/?#]+)/?(\\?.*)?$");
        k = compile3;
        Pattern compile4 = Pattern.compile("(?:.*#!)?/groups/[^/]+/(?:permalink|posts)/(?:[0-9a-f]+)?(?:/.*|\\?.*)?");
        l = compile4;
        Pattern compile5 = Pattern.compile("(?:.*#!)?/[^/]+/posts/(pfbid[A-Za-z0-9]+|\\d+).*");
        m = compile5;
        Pattern compile6 = Pattern.compile("^/[^/]+/posts/(?:[^/]+/)+[^/]+/?(?:\\?.*)?$");
        n = compile6;
        f492o = Pattern.compile("data-store=(?:\\\\)?\"([^\"]*videoID(?:.*?))(?:\\\\)?\"");
        p = Pattern.compile("videoID.*?mp4.*?url\\([^;]+;([^&]+)");
        q = Pattern.compile("imgsrc.*?(https.*?)&quot");
        r = Pattern.compile("href=[\\\\/\"\\w]*photos?.*?url[^;]+;([^&]+)");
        s = Pattern.compile("\"background-image:url\\(([^()]*)\\)\"");
        t = Pattern.compile("background-image: url\\(&#039;([^()]*)&#039;\\)");
        u = Pattern.compile("video_redirect[^\\?]+\\?src=([^\"]+)");
        v = Pattern.compile("href=[\\\\]*\"[\\\\\\/]*[\\w\\.]*[\\\\\\/]*photos.*?url[^;]+;([^&]+)");
        Pattern compile7 = Pattern.compile("(?:.*#!)?/share(?:/[vprg])?/[\\w-]{10,}(?:/.*|\\?.*)?");
        w = compile7;
        Pattern compile8 = Pattern.compile("/photo/?\\?.*fbid=(\\w+).*");
        x = compile8;
        Pattern compile9 = Pattern.compile("(?:.*#!)?/permalink\\.php/?\\?.*story_fbid=(\\w+).*");
        y = compile9;
        Pattern compile10 = Pattern.compile("(?:.*#!)?/story\\.php/?\\?.*story_fbid=(\\w+).*");
        z = compile10;
        Pattern compile11 = Pattern.compile("(?:.*#!)?/video\\.php/?\\?.*v=(\\d+).*");
        A = compile11;
        Pattern compile12 = Pattern.compile("(?:.*#!)?/[^/]+/videos/(\\d+)(?:/.*|\\?.*)?");
        B = compile12;
        Pattern compile13 = Pattern.compile("(?:.*#!)?/[^/]+/videos/[^/]+/(\\d+)(?:/.*|\\?.*)?");
        C = compile13;
        Pattern compile14 = Pattern.compile("(?:.*#!)?/watch/?.*v=(\\d+).*");
        D = compile14;
        Pattern compile15 = Pattern.compile("(?:.*#!)?/reel/(\\d+).*");
        E = compile15;
        Pattern compile16 = Pattern.compile("(?:.*#!)?.*no_source_facebook_id=(\\d+).*");
        F = compile16;
        Pattern compile17 = Pattern.compile("(?:.*#!)?/stories/(\\d+)/[^/]+(?:/.*)?");
        G = compile17;
        Pattern compile18 = Pattern.compile("^/((?!search|home|help|reg|bookmarks|watch)[^/?]+)(/?|/?\\?.*)$");
        H = compile18;
        I = Pattern.compile("data-sjs>(\\{.*?(\"initialRouteInfo\".*?\"privacy\"\\s*:\\s*true|StoryAttachmentUnavailableStyleRenderer|This content isn't available right now?).*?\\})</script>");
        J = new Pattern[]{compile9, compile10, compile11, compile12, compile13, compile14, compile15};
        K = new String[]{"(?:.*#!)?/permalink\\.php/?\\?.*story_fbid=(\\d+).*&id=(\\d+).*&substory_index=(\\d+)", "(?:.*#!)?/permalink\\.php/?\\?.*story_fbid=(\\w+).*&id=(\\d+).*", "(?:.*#!)?/story\\.php/?\\?.*story_fbid=(\\w+).*&id=(\\d+).*&substory_index=(\\d+)", "(?:.*#!)?/story\\.php/?\\?.*story_fbid=(\\w+).*&id=(\\d+).*", "(?:.*#!)?/story\\.php/?\\?.*id=(\\d+).*&story_fbid=(\\w+).*", compile11.pattern(), compile12.pattern(), compile13.pattern(), "/(?:[^/]*)?/photos/[^/]+/(\\d+)(?:/.*|\\?.*)?", compile14.pattern(), compile15.pattern(), compile16.pattern(), "(?:.*#!)?/(\\d+)/posts/[^/]+(?:/.*)?", compile17.pattern(), compile5.pattern(), compile6.pattern(), compile2.pattern(), compile3.pattern(), compile4.pattern(), compile7.pattern(), "/([\\w-]{10,})/?(?:\\?.*)?", compile8.pattern(), compile.pattern(), compile18.pattern(), bk5.a.pattern()};
        L = Pattern.compile("(?:.*#!)?/(?:permalink|story)\\.php\\?.*story_fbid=(\\d+).*&substory_index=(\\d+).*&id=(\\d+)");
        M = Pattern.compile("\"story_body_container.*?header(.*?)footer");
        N = Pattern.compile("\"story-popup-metadata(.*?)MPhotoActionbar");
        O = new Pattern[]{compile4};
        P = Pattern.compile("data-sjs>(\\{.*?(?:dash_manifest|StoryAttachmentPhotoStyleRenderer|StoryAttachmentAlbumColumnStyleRenderer|StoryAttachmentShareStyleRenderer|StoryAttachmentVideoStyleRenderer|playable_url(?:_quality_hd)?).*?\\})</script>");
        Q = Pattern.compile("data-sjs>.*?(\\{(?=.*?\\b(XFBGroupsCometTabsNavigationHeaderRenderer|XFBGroupsCometEntityMenuEmbeddedHeaderRenderer)\\b)(?=.*?\\bcover_renderer\\b)(?=.*?\\bGroupsCometCoverPhotoRenderer\\b).*?\\})</script>");
        R = Pattern.compile("\"dash_manifest\":\"(.*?MPD.*?)\",");
        S = Pattern.compile("data-extra=\"([^\"]*)\"\\s?data-video-url=\"([^\"]*)\"[^<>]*><img src=\"([^\"]*)\"");
        Pattern compile19 = Pattern.compile("\"__typename\":\"Video\",\"preferred_thumbnail\":\\{\"image\":(\\{.*?\\}),");
        T = compile19;
        Pattern compile20 = Pattern.compile("\"thumbnailImage\":(\\{.*?\\}),");
        U = compile20;
        V = new Pattern[]{compile19, compile20};
        W = Pattern.compile("data-sjs.*>(\\{\"require\":\\[\\[\"(?:ScheduledServerJSWithCSS|ScheduledServerJS)\",.*RelayPrefetchedStreamCache.*)</script>");
        X = Pattern.compile("^https://www.facebook.com/watch/?$");
    }

    public g() {
        this(null);
    }

    public static boolean E(String str) {
        return Pattern.compile("\\d+").matcher(str).matches();
    }

    public static String N(Element element) {
        Elements elementsByAttributeValue = element.getElementsByAttributeValue("property", "og:image");
        if (elementsByAttributeValue == null) {
            elementsByAttributeValue = element.getElementsByAttributeValue("name", "twitter:image");
        }
        if (elementsByAttributeValue != null && elementsByAttributeValue.size() > 0) {
            return elementsByAttributeValue.get(0).attr("content");
        }
        return null;
    }

    public static String Q(Element element) {
        Elements elementsByAttributeValue = element.getElementsByAttributeValue("property", "og:title");
        if (elementsByAttributeValue == null) {
            elementsByAttributeValue = element.getElementsByAttributeValue("name", "twitter:title");
        }
        if (elementsByAttributeValue != null && elementsByAttributeValue.size() > 0) {
            return elementsByAttributeValue.get(0).attr("content");
        }
        return null;
    }

    public static String R(String str) {
        for (Pattern pattern : J) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static void U(String str, String str2, Exception exc, Map map) {
        String str3;
        if (!kn8.j().d().k()) {
            return;
        }
        Object obj = map.get("web_host");
        if ((obj instanceof String) && obj != "") {
            str3 = (String) obj;
        } else {
            str3 = "Facebook";
        }
        g78 property = k78.b().d().setProperty("url", str2).setProperty("web_host", str3);
        property.setProperty("external_type", "lib_" + str).setProperty("error", exc.getMessage()).a();
    }

    public final String A(String str) {
        String i2 = zb8.i(str);
        if (h08.b(i2)) {
            try {
                return new URL(str).getFile();
            } catch (MalformedURLException unused) {
            }
        }
        return i2;
    }

    public final VideoInfo B(String str, String str2) {
        if (!h08.b(str)) {
            VideoInfo videoInfo = null;
            try {
                e = null;
                videoInfo = C(str, str2);
            } catch (ExtractException e) {
                e = e;
            }
            if (kn8.j().d().k() && H.matcher(zb8.i(str2)).matches()) {
                videoInfo = M(videoInfo, str, str2);
            }
            if (videoInfo == null && e != null) {
                throw e;
            }
            return videoInfo;
        }
        throw new ExtractException(5, "content not found html is empty");
    }

    public final VideoInfo C(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String V2;
        String str7;
        String str8 = "";
        try {
            try {
                try {
                    List arrayList = new ArrayList();
                    Matcher matcher = P.matcher(str);
                    if (matcher.find()) {
                        String group = matcher.group(1);
                        VideoInfo v2 = com.snaptube.video.videoextractor.impl.facebook.a.v(group, str2, "media");
                        v2.setTitle(hc2.d(group));
                        return v2;
                    }
                    Matcher matcher2 = R.matcher(str);
                    if (matcher2.find()) {
                        try {
                            String I2 = I(matcher2.group(1));
                            if (!h08.b(I2)) {
                                arrayList = com.snaptube.video.videoextractor.impl.facebook.b.h(I2, "", str2);
                            }
                            str6 = P(str);
                            str4 = "dash_manifest_v1";
                        } catch (JSONException unused) {
                            str8 = "dash_manifest_v1";
                            throw new ExtractException(6, "parse config error, type = " + str8);
                        } catch (Exception e) {
                            e = e;
                            str8 = "dash_manifest_v1";
                            throw new ExtractException(0, "type = " + str8, e);
                        }
                    } else {
                        Matcher matcher3 = f492o.matcher(str);
                        if (matcher3.find()) {
                            str4 = "data_store";
                            arrayList = z(matcher3.group(1), str2);
                            Matcher matcher4 = p.matcher(str);
                            if (matcher4.find()) {
                                str6 = V(matcher4.group(1));
                            }
                            str6 = null;
                        } else {
                            Matcher matcher5 = q.matcher(str);
                            if (matcher5.find()) {
                                str4 = "photo_line";
                                V2 = I(D(I(matcher5.group(1))));
                                arrayList = com.snaptube.video.videoextractor.impl.facebook.b.i(V2, str2);
                            } else {
                                Matcher matcher6 = r.matcher(str);
                                if (matcher6.find()) {
                                    str4 = "story_permalink_view_photo";
                                    V2 = V(matcher6.group(1));
                                    arrayList = com.snaptube.video.videoextractor.impl.facebook.b.i(V2, str2);
                                } else {
                                    Matcher matcher7 = W.matcher(str);
                                    if (matcher7.find()) {
                                        str4 = "stream_cache_media";
                                        do {
                                            try {
                                                VideoInfo f = com.snaptube.video.videoextractor.impl.facebook.a.f(matcher7.group(1), str2, "_stream_cache_media");
                                                if (f != null) {
                                                    return f;
                                                }
                                            } catch (JSONException unused2) {
                                            }
                                        } while (matcher7.find());
                                        Matcher matcher8 = Q.matcher(str);
                                        if (matcher8.find()) {
                                            str4 = "group_banner";
                                            arrayList = com.snaptube.video.videoextractor.impl.facebook.a.k(matcher8.group(1), str2);
                                        }
                                    } else {
                                        Matcher matcher9 = S.matcher(str);
                                        if (matcher9.find()) {
                                            try {
                                                String D2 = D(matcher9.group(1));
                                                String D3 = D(matcher9.group(2));
                                                String D4 = D(matcher9.group(3));
                                                if (!h08.b(D3)) {
                                                    arrayList.add(com.snaptube.video.videoextractor.impl.facebook.b.m(D3, str2, "SD", "SD"));
                                                }
                                                if (!h08.b(D2)) {
                                                    String string = new JSONObject(D2).getString("dash_manifest");
                                                    if (!h08.b(string)) {
                                                        arrayList = com.snaptube.video.videoextractor.impl.facebook.b.h(string, "", str2);
                                                    }
                                                }
                                                str6 = D4;
                                                str4 = "dash_manifest_html";
                                            } catch (JSONException unused3) {
                                                str8 = "dash_manifest_html";
                                                throw new ExtractException(6, "parse config error, type = " + str8);
                                            } catch (Exception e2) {
                                                e = e2;
                                                str8 = "dash_manifest_html";
                                                throw new ExtractException(0, "type = " + str8, e);
                                            }
                                        } else {
                                            Matcher matcher10 = u.matcher(str);
                                            if (!matcher10.find()) {
                                                str3 = "";
                                            } else {
                                                str3 = "multi_videos";
                                                int i2 = 1;
                                                do {
                                                    try {
                                                        String group2 = matcher10.group(1);
                                                        if (group2.charAt(group2.length() - 1) == '\\') {
                                                            group2 = group2.substring(0, group2.length() - 1);
                                                        }
                                                        String decode = URLDecoder.decode(H(group2), "utf-8");
                                                        String str9 = DownloadInfo.ALIAS_MP4;
                                                        if (i2 > 1) {
                                                            str9 = DownloadInfo.ALIAS_MP4 + "-" + i2;
                                                        }
                                                        arrayList.add(com.snaptube.video.videoextractor.impl.facebook.b.m(decode, str2, str9, str9));
                                                        i2++;
                                                    } catch (JSONException unused4) {
                                                        str8 = "multi_photos";
                                                        throw new ExtractException(6, "parse config error, type = " + str8);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str8 = "multi_photos";
                                                        throw new ExtractException(0, "type = " + str8, e);
                                                    }
                                                } while (matcher10.find());
                                            }
                                            Matcher matcher11 = v.matcher(str);
                                            if (matcher11.find()) {
                                                str3 = "multi_photos";
                                                int i3 = 1;
                                                do {
                                                    String V3 = V(matcher11.group(1));
                                                    String str10 = "JPG";
                                                    if (i3 > 1) {
                                                        str10 = "JPG-" + i3;
                                                    }
                                                    if (i3 <= 1) {
                                                        str5 = "";
                                                    } else {
                                                        str5 = str10;
                                                    }
                                                    arrayList.add(com.snaptube.video.videoextractor.impl.facebook.b.m(V3, str2, str10, str5));
                                                    i3++;
                                                } while (matcher11.find());
                                                str4 = str3;
                                            } else {
                                                str4 = str3;
                                            }
                                        }
                                    }
                                    str6 = null;
                                }
                            }
                            str6 = V2;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("no format found, parseType = ");
                        if (h08.b(str4)) {
                            str7 = "NULL";
                        } else {
                            str7 = str4;
                        }
                        sb.append(str7);
                        String sb2 = sb.toString();
                        if (I.matcher(str).find()) {
                            sb2 = "content unavailable";
                        }
                        throw new ExtractException(6, sb2);
                    }
                    return com.snaptube.video.videoextractor.impl.facebook.a.a(str6, arrayList, 0, "_" + str4);
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (JSONException unused5) {
            }
        } catch (ExtractException e5) {
            throw e5;
        } catch (UnsupportedEncodingException e6) {
            throw new ExtractException(6, "parse error", e6);
        }
    }

    public final String D(String str) {
        return Jsoup.parse(str).text();
    }

    public final boolean F(Pattern pattern) {
        for (Pattern pattern2 : O) {
            if (h08.a(pattern2.pattern(), pattern.pattern())) {
                return true;
            }
        }
        return false;
    }

    public final boolean G(String str) {
        if (!h08.b(str) && G.matcher(str).matches()) {
            return true;
        }
        return false;
    }

    public final String H(String str) {
        return D(I(str));
    }

    public final String I(String str) {
        return new JSONObject(String.format("{\"value\":\"%s\"}", str)).getString("value");
    }

    public final boolean J(String str, String str2) {
        if (!"fb.watch".equalsIgnoreCase(str) && (str2 == null || !w.matcher(str2).matches())) {
            return false;
        }
        return true;
    }

    public final VideoInfo K(PageContext pageContext, String str, String str2) {
        String i2 = pageContext.i();
        pageContext.n(L(str));
        try {
            return t(pageContext, str2);
        } finally {
            pageContext.n(i2);
        }
    }

    public final String L(String str) {
        Matcher matcher = Pattern.compile("((?:https?://)[^/]+/.*?)#!(.+)").matcher(str);
        if (matcher.matches()) {
            str = zb8.f(matcher.group(1), matcher.group(2));
        }
        Matcher matcher2 = F.matcher(str);
        if (matcher2.matches()) {
            return String.format("https://www.facebook.com/watch?v=%s", matcher2.group(1));
        }
        return str;
    }

    public final VideoInfo M(VideoInfo videoInfo, String str, String str2) {
        String attr;
        DownloadInfo downloadInfo;
        Element head = Jsoup.parse(str, str2).head();
        Elements elementsByAttributeValue = head.getElementsByAttributeValue("property", "al:android:url");
        if (elementsByAttributeValue == null) {
            elementsByAttributeValue = head.getElementsByAttributeValue("property", "al:ios:url");
        }
        if (elementsByAttributeValue != null && elementsByAttributeValue.size() != 0 && (attr = elementsByAttributeValue.get(0).attr("content")) != null && attr.startsWith("fb://profile/")) {
            String N2 = N(head);
            if (!h08.b(N2)) {
                downloadInfo = com.snaptube.video.videoextractor.impl.facebook.b.k(N2, str2);
            } else {
                downloadInfo = null;
            }
            if (downloadInfo != null) {
                if (videoInfo == null) {
                    videoInfo = new VideoInfo();
                }
                if (h08.b(videoInfo.getAvatar())) {
                    videoInfo.setAvatar(N2);
                }
                if (videoInfo.getDownloadInfoList() == null) {
                    videoInfo.setDownloadInfoList(new ArrayList());
                }
                videoInfo.getDownloadInfoList().add(0, downloadInfo);
                String Q2 = Q(head);
                if (h08.b(videoInfo.getArtist())) {
                    videoInfo.setArtist(Q2);
                }
                if (h08.b(videoInfo.getTitle())) {
                    videoInfo.setTitle(Q2);
                }
            }
        }
        return videoInfo;
    }

    public final String O(String str) {
        String str2;
        String i2 = zb8.i(str);
        Pattern[] patternArr = this.h;
        int length = patternArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                Matcher matcher = patternArr[i3].matcher(i2);
                if (matcher.find()) {
                    try {
                        str2 = matcher.group(1);
                        break;
                    } catch (Exception unused) {
                        continue;
                    }
                }
                i3++;
            } else {
                str2 = null;
                break;
            }
        }
        if (h08.b(str2)) {
            return String.valueOf(System.currentTimeMillis());
        }
        return str2;
    }

    public final String P(String str) {
        try {
            for (Pattern pattern : V) {
                Matcher matcher = pattern.matcher(str);
                if (matcher.find()) {
                    return new JSONObject(matcher.group(1)).optString("uri");
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void S(PageContext pageContext) {
        pageContext.j("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3");
    }

    public final VideoInfo T(PageContext pageContext, ba2 ba2Var) {
        String i2 = pageContext.i();
        if (h08.b(pageContext.g())) {
            try {
                URI create = URI.create(i2);
                if (J(create.getHost(), create.getPath())) {
                    Map y2 = y(i2, pageContext);
                    String str = (String) y2.get("key_url");
                    String str2 = (String) y2.get("key_html");
                    if (!h08.b(str)) {
                        pageContext.n(str);
                        pageContext.m(str);
                    }
                    if (str2 != null) {
                        pageContext.l(str2);
                    }
                }
            } catch (Exception unused) {
            }
        }
        try {
            return ba2Var.d(pageContext);
        } finally {
            pageContext.n(i2);
        }
    }

    public final String V(String str) {
        if (str.startsWith("https\\3a")) {
            return k81.b(D(str));
        }
        return x(str);
    }

    public final void W(VideoInfo videoInfo, String str) {
        if (videoInfo == null) {
            return;
        }
        String extractType = videoInfo.getExtractType();
        if (!h08.b(extractType)) {
            videoInfo.setExtractType(str + "_" + extractType);
            return;
        }
        videoInfo.setExtractType(str);
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        VideoInfo T2;
        o(uri, map);
        PageContext pageContext = new PageContext(uri.toString(), map);
        Iterator it2 = this.g.iterator();
        Exception exc = null;
        VideoInfo videoInfo = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ba2 ba2Var = (ba2) it2.next();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    if (ba2Var instanceof mu3) {
                        T2 = ba2Var.d(pageContext);
                    } else {
                        T2 = T(pageContext, ba2Var);
                    }
                    videoInfo = T2;
                    if (videoInfo != null) {
                        try {
                            String type = ba2Var.getType();
                            if (videoInfo != null && !h08.b(videoInfo.getExtractType())) {
                                type = type + "_" + videoInfo.getExtractType();
                            }
                            a.j(g(), type, pageContext, System.currentTimeMillis() - currentTimeMillis, do8.f(videoInfo));
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            String type2 = ba2Var.getType();
                            if (videoInfo != null && !h08.b(videoInfo.getExtractType())) {
                                type2 = type2 + "_" + videoInfo.getExtractType();
                            }
                            a.j(g(), type2, pageContext, System.currentTimeMillis() - currentTimeMillis, do8.f(videoInfo));
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                if ("extract_native".equals(ba2Var.getType()) && exc == null) {
                    exc = e;
                }
                U(ba2Var.getType(), pageContext.i(), e, map);
                try {
                    String type3 = ba2Var.getType();
                    if (videoInfo != null && !h08.b(videoInfo.getExtractType())) {
                        type3 = type3 + "_" + videoInfo.getExtractType();
                    }
                    a.j(g(), type3, pageContext, System.currentTimeMillis() - currentTimeMillis, do8.f(videoInfo));
                } catch (Exception unused3) {
                }
            }
            if (do8.f(videoInfo)) {
                W(videoInfo, ba2Var.getType());
                videoInfo.setSource(uri.toString());
                break;
            }
        }
        if (!do8.f(videoInfo)) {
            if (exc instanceof ExtractException) {
                int errorCode = ((ExtractException) exc).getErrorCode();
                if (errorCode != 14) {
                    errorCode = 101;
                }
                throw new ExtractException(errorCode, exc.getMessage(), exc);
            } else if (exc != null) {
                throw new ExtractException(0, exc.getMessage(), exc);
            } else {
                throw new ExtractException(0, "no exception throw!!!");
            }
        }
        return videoInfo;
    }

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        return u(pageContext);
    }

    @Override // o.ba2
    public String getType() {
        return "extract_native";
    }

    public final void l(URI uri, Map map) {
        if (uri == null || map == null || !eb2.b(map, "enable_story_api")) {
            return;
        }
        boolean G2 = G(zb8.j(uri));
        for (ba2 ba2Var : this.g) {
            if ("extract_story_api".equals(ba2Var.getType())) {
                if (!G2) {
                    this.g.remove(ba2Var);
                    return;
                }
                return;
            }
        }
        if (G2) {
            this.g.add(new gq6());
        }
    }

    public final Map m(PageContext pageContext) {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpRequest.KEY_USE_HOST_APP_REQUEST, pageContext.b(HttpRequest.KEY_USE_HOST_APP_REQUEST));
        hashMap.put(HttpRequest.KEY_HTTP_PROTOCOL, pageContext.b(HttpRequest.KEY_HTTP_PROTOCOL));
        return hashMap;
    }

    public final List n(PageContext pageContext, String str, boolean z2) {
        ArrayList arrayList = new ArrayList();
        String h = pageContext.h(SiteExtractLog.INFO_COOKIE);
        if (h08.b(h)) {
            h = kn8.j().m(pageContext.i());
        }
        if (!h08.b(h)) {
            arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, h));
        }
        if (h08.b(str)) {
            str = pageContext.h("userAgent");
        }
        if (!h08.b(str)) {
            arrayList.add(new HttpHeader("User-Agent", str));
        }
        String h2 = pageContext.h("accept");
        if (!h08.b(h2)) {
            arrayList.add(new HttpHeader("sec-fetch-site", "none"));
            arrayList.add(new HttpHeader("sec-fetch-user", "?1"));
            arrayList.add(new HttpHeader("sec-fetch-mode", "navigate"));
            arrayList.add(new HttpHeader(HttpHeader.KEY_ACCEPT, h2));
            String h3 = pageContext.h(HttpHeader.KEY_ACCEPT_ENCODING);
            if (z2 && !h08.b(h3)) {
                arrayList.add(new HttpHeader(HttpHeader.KEY_ACCEPT_ENCODING, h3));
            }
        }
        return arrayList;
    }

    public final void o(URI uri, Map map) {
        List<String> c = eb2.c(map);
        if (!su0.d(c)) {
            ArrayList arrayList = new ArrayList();
            for (String str : c) {
                for (ba2 ba2Var : this.g) {
                    if (h08.a(ba2Var.getType(), str)) {
                        arrayList.add(ba2Var);
                    }
                }
            }
            this.g.clear();
            this.g.addAll(arrayList);
            return;
        }
        l(uri, map);
    }

    public final void p(PageContext pageContext, String str) {
        String i2 = pageContext.i();
        try {
            try {
                if (!X.matcher(gz8.p(str, n(pageContext, be2.c(i2), false), m(pageContext))).matches()) {
                    return;
                }
                throw new ExtractException(1, "watch url not valid");
            } catch (IOException e) {
                throw new ExtractException(14, e.getMessage());
            }
        } finally {
            pageContext.n(i2);
        }
    }

    public final Pattern[] q(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        Pattern[] patternArr = new Pattern[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            patternArr[i2] = Pattern.compile(strArr[i2]);
        }
        return patternArr;
    }

    public final String r(String str) {
        if (h08.b(str)) {
            return str;
        }
        try {
            URL url = new URL(str);
            String path = url.getPath();
            if (!path.startsWith("/login") && !path.startsWith("/index")) {
                return str;
            }
            String str2 = (String) zb8.m(url.getQuery()).get(ES6Iterator.NEXT_METHOD);
            if (h08.b(str2)) {
                return str;
            }
            return r(zb8.n(str2));
        } catch (MalformedURLException unused) {
            return str;
        }
    }

    public final VideoInfo s(PageContext pageContext) {
        String group;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z3;
        boolean z4;
        Pattern[] patternArr;
        String i2 = pageContext.i();
        Matcher matcher = i.matcher(zb8.i(i2));
        boolean find = matcher.find();
        String A2 = A(i2);
        if (!find) {
            Matcher matcher2 = L.matcher(A2);
            if (matcher2.find()) {
                str4 = matcher2.group(1);
                str6 = matcher2.group(2);
                str5 = matcher2.group(3);
                if (str5 == null) {
                    str3 = String.format("https://www.facebook.com/video.php?v=%s", str4);
                    z3 = true;
                } else {
                    if (str6 != null) {
                        str3 = String.format("https://m.facebook.com/permalink.php?story_fbid=%s&id=%s&substory_index=%s", str4, str5, str6);
                    } else {
                        str3 = String.format("https://m.facebook.com/permalink.php?story_fbid=%s&id=%s", str4, str5);
                    }
                    z3 = false;
                }
                z4 = true;
            } else {
                str3 = i2;
                str4 = null;
                str5 = null;
                str6 = null;
                z3 = false;
                z4 = false;
            }
            if (!z4) {
                for (Pattern pattern : this.h) {
                    Matcher matcher3 = pattern.matcher(A2);
                    if (matcher3.find()) {
                        try {
                            str = matcher3.group(1);
                        } catch (Exception unused) {
                            str = str4;
                        }
                        if (matcher3.groupCount() >= 2) {
                            str5 = matcher3.group(2);
                        }
                        if (matcher3.groupCount() >= 3) {
                            str6 = matcher3.group(3);
                        }
                        if (F(pattern)) {
                            str2 = str3;
                        } else if (str5 == null) {
                            str2 = String.format("https://www.facebook.com/video.php?v=%s", str);
                            z3 = true;
                        } else if (str6 != null) {
                            str2 = String.format("https://m.facebook.com/permalink.php?story_fbid=%s&id=%s&substory_index=%s", str, str5, str6);
                        } else {
                            str2 = String.format("https://m.facebook.com/permalink.php?story_fbid=%s&id=%s", str, str5);
                        }
                        z2 = z3;
                    }
                }
            }
            str2 = str3;
            str = str4;
            z2 = z3;
        } else {
            if (matcher.group(1) != null) {
                group = matcher.group(1);
            } else {
                group = matcher.group(2);
            }
            z2 = false;
            str = group;
            str2 = i2;
        }
        if (!h08.b(str) && !E(str)) {
            throw new ExtractException(6, "videoId match error");
        }
        if (str2 != null) {
            try {
                return K(pageContext, str2, str);
            } catch (Exception e) {
                if (z2) {
                    String format = String.format("https://www.facebook.com/watch?v=%s", str);
                    p(pageContext, format);
                    return K(pageContext, format, str);
                }
                throw e;
            }
        }
        return null;
    }

    public final VideoInfo t(PageContext pageContext, String str) {
        String i2 = pageContext.i();
        String f = pageContext.f();
        S(pageContext);
        try {
            if (h08.b(f)) {
                String h = pageContext.h("User-Agent");
                if (h08.b(h)) {
                    h = be2.c(i2);
                }
                f = gz8.D(i2, n(pageContext, h, true), m(pageContext));
            }
            pageContext.l(null);
            VideoInfo B2 = B(f, i2);
            w(B2, str, i2, f);
            return B2;
        } catch (IOException e) {
            throw new ExtractException(14, "request fail", e);
        }
    }

    public final VideoInfo u(PageContext pageContext) {
        try {
            pageContext.n(be2.e(pageContext.i()));
            return K(pageContext, pageContext.i(), O(pageContext.i()));
        } catch (Exception e) {
            VideoInfo v2 = v(pageContext);
            if (do8.f(v2)) {
                return v2;
            }
            try {
                VideoInfo s2 = s(pageContext);
                if (s2 != null) {
                    s2.setExtractType("common_" + s2.getExtractType());
                    return s2;
                }
            } catch (Exception unused) {
            }
            if (e instanceof ExtractException) {
                throw ((ExtractException) e);
            }
            throw new ExtractException(0, e.getMessage());
        }
    }

    public final VideoInfo v(PageContext pageContext) {
        String i2 = pageContext.i();
        String f = be2.f(i2);
        if (!h08.a(i2, f)) {
            pageContext.n(f);
            try {
                VideoInfo K2 = K(pageContext, pageContext.i(), O(pageContext.i()));
                if (K2 != null) {
                    K2.setExtractType("hostswitch_" + K2.getExtractType());
                    pageContext.n(i2);
                    return K2;
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                pageContext.n(i2);
                throw th;
            }
            pageContext.n(i2);
            return null;
        }
        return null;
    }

    public final void w(VideoInfo videoInfo, String str, String str2, String str3) {
        videoInfo.setSource(str2);
        if (h08.b(videoInfo.getTitle())) {
            videoInfo.setTitle(hc2.a(str3, str));
        }
    }

    public final String x(String str) {
        return k81.b(D(I(str)));
    }

    public final Map y(String str, PageContext pageContext) {
        String host = URI.create(str).getHost();
        HashMap hashMap = new HashMap();
        S(pageContext);
        String e = be2.e(str);
        Map o2 = gz8.o(e, be2.b(host, n(pageContext, be2.c(e), true)), false, m(pageContext));
        String str2 = (String) o2.get("key_url");
        String r2 = r(str2);
        if (h08.a(r2, str2)) {
            hashMap.put("key_html", o2.get("key_html"));
        }
        hashMap.put("key_url", r2);
        return hashMap;
    }

    public final List z(String str, String str2) {
        String H2;
        if (str.contains(";src&quot;:&quot;https:\\\\\\/\\\\\\/")) {
            try {
                H2 = H(str);
            } catch (JSONException unused) {
                H2 = H(str.replaceAll("\\-\\\\\\-\\\\", "--"));
            }
        } else if (str.contains(";src&quot;:&quot;https:\\/\\/")) {
            H2 = D(str);
        } else {
            try {
                H2 = H(str);
            } catch (JSONException unused2) {
                H2 = H(str.replaceAll("\\-\\\\\\-\\\\", "--"));
            }
        }
        JSONObject jSONObject = new JSONObject(H2);
        String string = jSONObject.getString("src");
        String string2 = jSONObject.getString("dashManifest");
        if (!h08.b(string2)) {
            return com.snaptube.video.videoextractor.impl.facebook.b.h(string2, string, str2);
        }
        return com.snaptube.video.videoextractor.impl.facebook.b.j(string, str2, DownloadInfo.ALIAS_MP4);
    }

    public g(ba2 ba2Var) {
        super("(?:.*\\.)?(?:facebook.com|fb.watch)", K);
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        k("facebook");
        this.h = q(i());
        arrayList.add(new mu3());
        arrayList.add(this);
        arrayList.add(new fc2());
        arrayList.add(new bk5());
        arrayList.add(new lb1());
        arrayList.add(new gc2());
        arrayList.add(new ic2());
        if (ba2Var != null) {
            arrayList.add(ba2Var);
        }
        if (kn8.j().d().k()) {
            List b = k47.c().b(2);
            if (!b.isEmpty()) {
                arrayList.addAll(b);
            }
            arrayList.add(new jc2());
            return;
        }
        su0.c(arrayList, new jc2(), 5);
        arrayList.add(new lu3());
    }
}
