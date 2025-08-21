package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URI;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.gz8;
import o.oq7;
import o.tq1;
import o.uw3;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class j extends a {
    public static final String[] g = {"/episode/[\\w-]+/?\\d*", "/movie/[\\w-]+/?"};
    public static final Pattern h = Pattern.compile("joymovies\\.com/[\\w]+/([\\w-]+).*?-full-[a-z]+-download.*?/(\\d*)");
    public static final Pattern i = Pattern.compile("Duration.*?strong>\\s+(\\d+)");
    public static final Pattern j = Pattern.compile("-full-[a-z]+-download.*?(/?)(\\d*)");

    public j() {
        super("joymovies.com", g);
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new HttpHeader("referer", "http://joymovies.com/"));
        String q = q(uri.toString());
        return l(Jsoup.parse(gz8.C(q, linkedList), q));
    }

    public VideoInfo l(Document document) {
        VideoInfo videoInfo = new VideoInfo();
        m(videoInfo, document);
        p(videoInfo, document);
        o(videoInfo, document);
        n(videoInfo, document);
        return videoInfo;
    }

    public final void m(VideoInfo videoInfo, Document document) {
        String k;
        String upperCase;
        Elements select = document.select("div.download_btn");
        if (!select.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            for (int i2 = 0; i2 < select.size(); i2++) {
                String c = uw3.c(select.get(i2), "a", "href");
                long j2 = 0;
                if (c.contains("bp.blogspot.com")) {
                    c = gz8.l(c);
                    while (true) {
                        k = DownloadInfo.EXT_MP4;
                        for (HttpHeader httpHeader : gz8.u(c, null)) {
                            if ("Content-Length".equalsIgnoreCase(httpHeader.getName())) {
                                j2 = Long.valueOf(httpHeader.getValue()).longValue();
                            } else if ("Content-Type".equalsIgnoreCase(httpHeader.getName())) {
                                String[] split = httpHeader.getValue().split("/");
                                if (split.length == 2) {
                                    k = split[1];
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (i2 == 0) {
                        upperCase = "720P";
                    } else {
                        upperCase = "360P";
                    }
                } else {
                    k = gz8.k(c);
                    upperCase = k.toUpperCase();
                }
                linkedList.add(tq1.c(upperCase, k, document.baseUri(), c, j2));
            }
            videoInfo.setDownloadInfoList(linkedList);
            return;
        }
        throw new ExtractException("not find download button");
    }

    public final void n(VideoInfo videoInfo, Element element) {
        Elements select = element.select("div.mvic-info");
        if (!select.isEmpty()) {
            Matcher matcher = i.matcher(select.get(0).html());
            if (!matcher.find()) {
                return;
            }
            videoInfo.setDuration(Integer.valueOf(matcher.group(1)).intValue() * 60);
            return;
        }
        throw new ExtractException("not find div.mvic-info");
    }

    public final void o(VideoInfo videoInfo, Document document) {
        videoInfo.setThumbnail(uw3.d(document, "meta[property=og:image]", "content"));
    }

    public final void p(VideoInfo videoInfo, Document document) {
        Matcher matcher = h.matcher(document.baseUri());
        if (matcher.find()) {
            if (document.baseUri().contains("episode")) {
                videoInfo.setTitle(r(matcher, document));
                return;
            } else if (document.baseUri().contains("movie")) {
                videoInfo.setTitle(s(matcher));
                return;
            } else {
                throw new ExtractException("url not supported");
            }
        }
        throw new ExtractException("not find video title");
    }

    public final String q(String str) {
        Matcher matcher = j.matcher(str);
        if (matcher.find()) {
            if (oq7.g(matcher.group(2)) && oq7.g(matcher.group(1))) {
                return str + "/";
            }
            return str;
        }
        throw new ExtractException("uri match failed");
    }

    public final String r(Matcher matcher, Document document) {
        String group = matcher.group(2);
        boolean g2 = oq7.g(group);
        Elements select = document.select("div.ml-item > a");
        if (select.isEmpty()) {
            return matcher.group(1);
        }
        for (int i2 = 0; i2 < select.size(); i2++) {
            Element element = select.get(i2);
            if (element.attr("href").contains(group) || g2) {
                return matcher.group(1) + " - " + element.attr("title") + " - " + (i2 + 1);
            }
        }
        throw new ExtractException("not find episode title");
    }

    public final String s(Matcher matcher) {
        return matcher.group(1);
    }
}
