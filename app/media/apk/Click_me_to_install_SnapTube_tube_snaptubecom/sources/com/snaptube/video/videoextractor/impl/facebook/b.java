package com.snaptube.video.videoextractor.impl.facebook;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.gz8;
import o.h08;
import o.kn8;
import o.tq1;
import org.jsoup.Jsoup;
/* loaded from: classes4.dex */
public class b {
    public static final Pattern a = Pattern.compile("codecs=\"([^\"]*)\".*?mimeType=\"(video/[^\"]*)\".*?FBQualityLabel=\"([^\"]*)\".*?<BaseURL>(.*?)</BaseURL>");
    public static final Pattern b = Pattern.compile("mimeType=\"(audio/[^\"]*)\".*?<BaseURL>(.*?)</BaseURL>");

    public static DownloadInfo a(FacebookCodec.FBVideo fBVideo, String str, String str2, int i) {
        String alias = fBVideo.getAlias();
        String tag = fBVideo.getTag();
        if (i > 0) {
            tag = tag + "-" + i;
        }
        DownloadInfo m = m(str, str2, alias, tag);
        m.setMime(fBVideo.getMime());
        return m;
    }

    public static DownloadInfo b(String str, String str2, int i) {
        FacebookCodec.FBVideo fBVideo = FacebookCodec.FBVideo.FB_HD;
        if (kn8.j().d().h()) {
            fBVideo = FacebookCodec.FBVideo.FB_HD_720P;
        }
        return a(fBVideo, str, str2, i);
    }

    public static DownloadInfo c(String str, String str2, int i) {
        String alias;
        DownloadInfo k = k(str, str2);
        if (i > 0) {
            alias = k.getAlias() + "-" + i;
        } else {
            alias = k.getAlias();
        }
        k.setTag(alias);
        return k;
    }

    public static DownloadInfo d(String str, String str2, int i) {
        FacebookCodec.FBVideo fBVideo = FacebookCodec.FBVideo.FB_SD;
        if (kn8.j().d().h()) {
            fBVideo = FacebookCodec.FBVideo.FB_SD_480P;
        }
        return a(fBVideo, str, str2, i);
    }

    public static DownloadInfo e(String str, String str2) {
        return b(str, str2, 0);
    }

    public static DownloadInfo f(String str, String str2) {
        return d(str, str2, 0);
    }

    public static List g(List list) {
        if (list.isEmpty()) {
            return list;
        }
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it2.next();
            hashMap.put(downloadInfo.getAlias(), downloadInfo);
        }
        return new ArrayList(hashMap.values());
    }

    public static List h(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (!h08.b(str2)) {
            arrayList.add(l(str2, str3, DownloadInfo.ALIAS_MP4));
        }
        arrayList.addAll(q(str, str3));
        arrayList.addAll(n(str, str3));
        return arrayList;
    }

    public static List i(String str, String str2) {
        return Collections.singletonList(k(str, str2));
    }

    public static List j(String str, String str2, String str3) {
        return Collections.singletonList(l(str, str2, str3));
    }

    public static DownloadInfo k(String str, String str2) {
        return tq1.g(str, str2);
    }

    public static DownloadInfo l(String str, String str2, String str3) {
        DownloadInfo g = tq1.g(str, str2);
        g.setTag(str3);
        return g;
    }

    public static DownloadInfo m(String str, String str2, String str3, String str4) {
        DownloadInfo h = tq1.h(str3, gz8.k(str), str, str2);
        h.setTag(str4);
        return h;
    }

    public static List n(String str, String str2) {
        FacebookCodec.FBAudio codecByMime;
        ArrayList arrayList = new ArrayList();
        Matcher matcher = b.matcher(str);
        if (matcher.find() && (codecByMime = FacebookCodec.FBAudio.getCodecByMime(matcher.group(1))) != null) {
            String text = Jsoup.parse(matcher.group(2)).text();
            DownloadInfo h = tq1.h(codecByMime.getAlias(), gz8.k(text), text, str2);
            h.setAlias(codecByMime.getAlias());
            h.setTag(codecByMime.getTag());
            h.setMime(codecByMime.getMime());
            h.setFormatExt("m4a");
            arrayList.add(h);
        }
        return g(arrayList);
    }

    public static int o(String str) {
        if (h08.b(str)) {
            return 0;
        }
        if (str.contains("vp09")) {
            return 9;
        }
        if (str.contains("av01")) {
            return 1;
        }
        if (!str.contains("avc1")) {
            return 0;
        }
        return 2;
    }

    public static String p(String str) {
        if (h08.b(str)) {
            return str;
        }
        String[] split = str.split("\\.");
        if (split.length >= 1) {
            return split[0];
        }
        return str;
    }

    public static List q(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = a.matcher(str);
        LinkedList<DownloadInfo> linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (!h08.b(group)) {
                String group2 = matcher.group(2);
                String group3 = matcher.group(3);
                String b2 = FacebookCodec.b(group3);
                String text = Jsoup.parse(matcher.group(4)).text();
                DownloadInfo h = tq1.h(group3, gz8.k(text), text, str2);
                h.setTag(b2);
                h.setMime(group2);
                h.setCodec(Integer.valueOf(o(group)));
                h.setCodecStandard(p(group));
                if (group.contains("vp09")) {
                    linkedList2.add(h);
                } else {
                    linkedList.add(h);
                }
            }
        }
        LinkedList linkedList3 = new LinkedList();
        for (DownloadInfo downloadInfo : linkedList) {
            if (MimeTypes.VIDEO_MP4.equals(downloadInfo.getMime())) {
                linkedList3.add(downloadInfo);
            }
        }
        if (!linkedList3.isEmpty()) {
            arrayList.addAll(linkedList3);
        } else if (!linkedList.isEmpty()) {
            arrayList.addAll(linkedList);
        } else {
            arrayList.addAll(linkedList2);
        }
        return g(arrayList);
    }
}
