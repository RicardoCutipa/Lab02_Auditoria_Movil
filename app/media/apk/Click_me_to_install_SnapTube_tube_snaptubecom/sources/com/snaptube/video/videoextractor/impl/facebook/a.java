package com.snaptube.video.videoextractor.impl.facebook;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.facebook.c;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.List;
import o.dc2;
import o.gm5;
import o.h08;
import o.oq7;
import o.ss3;
import o.su0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class a {

    /* renamed from: com.snaptube.video.videoextractor.impl.facebook.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0466a {
        public JSONObject a;
        public String b;

        public C0466a(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }
    }

    public static VideoInfo a(String str, List list, int i, String str2) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(list);
        if (str != null) {
            videoInfo.setThumbnail(str);
        }
        videoInfo.setDuration(i);
        videoInfo.setExtractType(str2);
        return videoInfo;
    }

    public static JSONObject b(JSONArray jSONArray) {
        return ss3.l(jSONArray, 3, 1, "__bbox", DbParams.KEY_CHANNEL_RESULT, "data");
    }

    public static JSONObject c(JSONObject jSONObject) {
        JSONArray k;
        JSONObject jSONObject2 = jSONObject;
        JSONObject optJSONObject = jSONObject2.optJSONObject("video");
        if (optJSONObject != null) {
            JSONObject l = ss3.l(optJSONObject, "story", AdFbPostKey.ATTACHMENTS, 0, "media");
            if (l == null) {
                l = ss3.l(optJSONObject, "creation_story", AdFbPostKey.ATTACHMENTS, 0, "media");
            }
            if (l == null) {
                l = ss3.l(optJSONObject, "creation_story", "short_form_video_context", "playback_video");
            }
            if ((l != null || (optJSONObject.optString("browser_native_sd_url") == null && optJSONObject.optString("browser_native_hd_url") == null && optJSONObject.optJSONObject("videoDeliveryResponseFragment") == null)) && optJSONObject.optJSONObject("videoDeliveryLegacyFields ") == null) {
                optJSONObject = l;
            }
        } else {
            optJSONObject = null;
        }
        JSONObject l2 = ss3.l(jSONObject2, "user", "timeline_list_feed_units", "edges", 0);
        if (l2 != null) {
            jSONObject2 = l2;
        }
        if (optJSONObject == null) {
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("node");
            if (optJSONObject2 == null) {
                optJSONObject2 = ss3.l(jSONObject2, "group", "group_hoisted_feed", "edges", 1, "node");
            }
            optJSONObject = o(optJSONObject2);
        }
        if (optJSONObject == null) {
            optJSONObject = ss3.l(jSONObject2, "video_home_www_feed", "video_home_sections", "edges", 0, "node", "feed_section_renderer", "section", "section_components", "edges", 0, "node", "feed_unit", AdFbPostKey.ATTACHMENTS, 0, "media");
        }
        if (optJSONObject == null && (k = ss3.k(jSONObject2, "node", "comet_sections", "content", "story", AdFbPostKey.ATTACHMENTS, 0, "styles", "attachment", "all_subattachments", "nodes")) != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < k.length(); i++) {
                JSONObject l3 = ss3.l(k.optJSONObject(i), "media");
                if (l3 != null) {
                    jSONArray.put(l3);
                }
            }
            if (jSONArray.length() > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("medias", jSONArray);
                return jSONObject3;
            }
        }
        if (optJSONObject == null) {
            return q(jSONObject2);
        }
        return optJSONObject;
    }

    public static JSONArray d(JSONObject jSONObject) {
        JSONArray jSONArray = jSONObject.getJSONArray("require");
        try {
            return jSONArray.getJSONArray(0).getJSONArray(3).getJSONObject(0).getJSONObject("__bbox").getJSONArray("require");
        } catch (JSONException unused) {
            return jSONArray;
        }
    }

    public static String e(String str, String str2) {
        if (!h08.b(str2)) {
            return str + "_" + str2;
        }
        return str;
    }

    public static VideoInfo f(String str, String str2, String str3) {
        try {
            return v(str, str2, str3);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String g(JSONObject jSONObject) {
        return ss3.o(jSONObject, "video", "creation_story", "short_form_video_context", "video_owner", "username");
    }

    public static int h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        int optInt = jSONObject.optInt("playable_duration_in_ms") / 1000;
        if (optInt == 0) {
            return (int) jSONObject.optDouble("length_in_second");
        }
        return optInt;
    }

    public static dc2 i(JSONObject jSONObject) {
        String o2 = ss3.o(jSONObject, "videoDeliveryLegacyFields", "dash_manifest_xml_string");
        if (h08.b(o2)) {
            o2 = ss3.e(jSONObject, "dash_manifest", "playlist");
        }
        String o3 = ss3.o(jSONObject, "videoDeliveryLegacyFields", "browser_native_sd_url");
        if (h08.b(o3)) {
            o3 = ss3.e(jSONObject, "browser_native_sd_url", "playable_url", "sd_src");
        }
        String o4 = ss3.o(jSONObject, "videoDeliveryLegacyFields", "browser_native_hd_url");
        if (h08.b(o4)) {
            o4 = ss3.e(jSONObject, "browser_native_hd_url", "playable_url_quality_hd", "hd_src");
        }
        return new dc2(o3, o4, o2, jSONObject.optString("url"));
    }

    public static dc2 j(JSONObject jSONObject) {
        String str;
        String str2;
        JSONObject l = ss3.l(jSONObject, "videoDeliveryResponseFragment", "videoDeliveryResponseResult");
        String str3 = "";
        if (l == null) {
            str = "";
            str2 = str;
        } else {
            str = ss3.o(l, "dash_manifests", 0, "manifest_xml");
            JSONArray k = ss3.k(l, "progressive_urls");
            if (!ss3.g(k)) {
                str2 = "";
                for (int i = 0; i < k.length(); i++) {
                    JSONObject jSONObject2 = k.getJSONObject(i);
                    String o2 = ss3.o(jSONObject2, TtmlNode.TAG_METADATA, Format.Fields.QUALITY);
                    String o3 = ss3.o(jSONObject2, "progressive_url");
                    if ("SD".equalsIgnoreCase(o2)) {
                        str3 = o3;
                    } else if ("HD".equalsIgnoreCase(o2)) {
                        str2 = o3;
                    }
                }
            } else {
                str2 = "";
            }
        }
        return new dc2(str3, str2, str, jSONObject.optString("url"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005d, code lost:
        r2.add(com.snaptube.video.videoextractor.impl.facebook.b.c(r6, r7, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
        r6 = o.ss3.q(o.ss3.l(b(r4), "group", "profile_header_renderer", "group", "cover_renderer", "cover_photo_content", "photo", io.intercom.android.sdk.models.carousel.AppearanceType.IMAGE), "uri");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005b, code lost:
        if (o.h08.b(r6) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List k(java.lang.String r6, java.lang.String r7) {
        /*
            r0 = 1
            r1 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L67
            r3.<init>(r6)     // Catch: java.lang.Exception -> L67
            org.json.JSONArray r6 = d(r3)     // Catch: java.lang.Exception -> L67
            r3 = 0
        L11:
            int r4 = r6.length()     // Catch: java.lang.Exception -> L67
            if (r3 >= r4) goto L67
            org.json.JSONArray r4 = r6.optJSONArray(r3)     // Catch: java.lang.Exception -> L67
            java.lang.String r5 = "RelayPrefetchedStreamCache"
            boolean r5 = o.ss3.f(r4, r5)     // Catch: java.lang.Exception -> L67
            if (r5 == 0) goto L65
            org.json.JSONObject r6 = b(r4)     // Catch: java.lang.Exception -> L67
            r3 = 7
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L67
            java.lang.String r4 = "group"
            r3[r1] = r4     // Catch: java.lang.Exception -> L67
            java.lang.String r5 = "profile_header_renderer"
            r3[r0] = r5     // Catch: java.lang.Exception -> L67
            r0 = 2
            r3[r0] = r4     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "cover_renderer"
            r4 = 3
            r3[r4] = r0     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "cover_photo_content"
            r4 = 4
            r3[r4] = r0     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "photo"
            r4 = 5
            r3[r4] = r0     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "image"
            r4 = 6
            r3[r4] = r0     // Catch: java.lang.Exception -> L67
            org.json.JSONObject r6 = o.ss3.l(r6, r3)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "uri"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L67
            java.lang.String r6 = o.ss3.q(r6, r0)     // Catch: java.lang.Exception -> L67
            boolean r0 = o.h08.b(r6)     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L67
            com.snaptube.video.videoextractor.model.DownloadInfo r6 = com.snaptube.video.videoextractor.impl.facebook.b.c(r6, r7, r1)     // Catch: java.lang.Exception -> L67
            r2.add(r6)     // Catch: java.lang.Exception -> L67
            goto L67
        L65:
            int r3 = r3 + r0
            goto L11
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.video.videoextractor.impl.facebook.a.k(java.lang.String, java.lang.String):java.util.List");
    }

    public static String l(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject("preferred_thumbnail").getJSONObject(AppearanceType.IMAGE).getString("uri");
        } catch (JSONException unused) {
            return null;
        }
    }

    public static C0466a m(String str) {
        JSONObject b;
        JSONObject c;
        try {
            JSONArray d = d(new JSONObject(str));
            for (int i = 0; i < d.length(); i++) {
                JSONArray jSONArray = d.getJSONArray(i);
                if (ss3.f(jSONArray, "RelayPrefetchedStreamCache") && (c = c((b = b(jSONArray)))) != null) {
                    return new C0466a(c, g(b));
                }
            }
        } catch (JSONException unused) {
        }
        return n(str);
    }

    public static C0466a n(String str) {
        try {
            return new C0466a(new JSONObject(ss3.a(str, str.indexOf("\"dash_manifest\":"), 1)), null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject o(JSONObject jSONObject) {
        JSONObject l = ss3.l(jSONObject, "comet_sections", "content", "story");
        if (l == null) {
            return null;
        }
        JSONObject l2 = ss3.l(l, AdFbPostKey.ATTACHMENTS, 0, "styles", "attachment", "media");
        if (l2 == null) {
            l2 = ss3.l(l, "attached_story", AdFbPostKey.ATTACHMENTS, 0, "styles", "attachment", "media");
        }
        if (l2 == null) {
            return ss3.l(l, AdFbPostKey.ATTACHMENTS, 0, "styles", "attachment", "style_infos", 0, "fb_shorts_story", "short_form_video_context", "playback_video");
        }
        return l2;
    }

    public static c p(VideoInfo videoInfo, JSONObject jSONObject, String str, String str2, int i) {
        String l;
        c t;
        String str3;
        String alias;
        String alias2;
        c cVar = null;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("__typename");
        if ("Photo".equals(optString)) {
            str3 = str2 + "_photo";
            l = ss3.o(jSONObject, "photo_image", "uri");
            if (h08.b(l)) {
                l = ss3.o(jSONObject, AppearanceType.IMAGE, "uri");
            }
            if (h08.b(l)) {
                l = ss3.o(jSONObject, "viewer_image", "uri");
            }
            if (h08.b(l)) {
                l = ss3.o(jSONObject, "comet_photo_attachment_resolution_renderer", AppearanceType.IMAGE, "uri");
            }
            if (!h08.b(l)) {
                DownloadInfo k = b.k(l, str);
                if (i > 0) {
                    alias2 = k.getAlias() + "-" + i;
                } else {
                    alias2 = k.getAlias();
                }
                k.setTag(alias2);
                cVar = c.m(k);
            }
        } else if (!"Video".equals(optString) && !h08.b(optString)) {
            if ("GenericAttachmentMedia".equals(optString)) {
                str3 = str2 + "_generic";
                l = ss3.o(jSONObject, "large_share_image", "uri");
                if (h08.b(l)) {
                    l = ss3.o(jSONObject, "cropped_image", "uri");
                }
                if (!h08.b(l)) {
                    DownloadInfo l2 = b.l(l, str, "JPG");
                    if (i > 0) {
                        alias = l2.getAlias() + "-" + i;
                    } else {
                        alias = l2.getAlias();
                    }
                    l2.setTag(alias);
                    l2.setMime("image/jpg");
                    cVar = c.m(l2);
                }
            } else {
                throw new ExtractException(6, "media: extract failed:" + optString + ", extractType = " + str2);
            }
        } else {
            String str4 = str2 + "_video";
            l = l(jSONObject);
            gm5 s = s(jSONObject, i);
            if (s != null) {
                str4 = e(str4, s.a);
                t = (c) s.b;
            } else {
                t = t(jSONObject.optJSONObject("video_grid_renderer"), i);
            }
            cVar = t;
            str3 = str4;
            videoInfo.setDuration(h(jSONObject));
        }
        if (h08.b(videoInfo.getThumbnail()) && !h08.b(l)) {
            videoInfo.setThumbnail(l);
        }
        videoInfo.setExtractType(str3);
        return cVar;
    }

    public static JSONObject q(JSONObject jSONObject) {
        JSONArray k = ss3.k(jSONObject, "bucket", "unified_stories", "edges");
        if (k == null) {
            k = ss3.k(jSONObject, "bucket", "unified_stories_with_notes", "edges");
        }
        if (k == null) {
            k = ss3.k(jSONObject, "viewer", "lasso_blue_feed", "edges");
        }
        if (k != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < k.length(); i++) {
                JSONObject l = ss3.l(k.optJSONObject(i), "node", AdFbPostKey.ATTACHMENTS, 0, "media");
                if (l != null) {
                    jSONArray.put(l);
                }
            }
            if (jSONArray.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("medias", jSONArray);
                return jSONObject2;
            }
            return null;
        }
        return null;
    }

    public static c r(dc2 dc2Var, int i) {
        c.b l = c.l();
        String a = dc2Var.a();
        String c = dc2Var.c();
        if (!oq7.j(a)) {
            List n = b.n(a, c);
            if (su0.e(n)) {
                l.b((DownloadInfo) n.get(0));
            }
            List q = b.q(a, c);
            if (su0.e(q)) {
                l.c(q);
            }
        }
        if (!oq7.j(dc2Var.d())) {
            l.f(b.d(dc2Var.d(), c, i));
        }
        if (!oq7.j(dc2Var.b())) {
            l.d(b.b(dc2Var.b(), c, i));
        }
        return l.a();
    }

    public static gm5 s(JSONObject jSONObject, int i) {
        String str;
        if (jSONObject == null) {
            return null;
        }
        dc2 i2 = i(jSONObject);
        if (!i2.e()) {
            i2 = j(jSONObject);
        }
        c r = r(i2, i);
        if (!r.k()) {
            return null;
        }
        String l = l(jSONObject);
        if (!oq7.j(l)) {
            r.q(l);
        }
        if (r.r()) {
            str = "manifest";
        } else {
            str = "";
        }
        return gm5.a(str, r);
    }

    public static c t(JSONObject jSONObject, int i) {
        return u(jSONObject, i);
    }

    public static c u(JSONObject jSONObject, int i) {
        JSONObject optJSONObject;
        gm5 s;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("video")) == null || (s = s(optJSONObject, i)) == null) {
            return null;
        }
        return (c) s.b;
    }

    public static VideoInfo v(String str, String str2, String str3) {
        C0466a m = m(str);
        if (m != null) {
            VideoInfo w = w(m.a, str2, str3);
            if (w != null && h08.b(w.getArtist())) {
                w.setArtist(m.b);
            }
            return w;
        }
        throw new ExtractException(6, "mediaData == null");
    }

    public static VideoInfo w(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(new ArrayList());
        videoInfo.setSingleVideoAllDownloadInfoList(new ArrayList());
        JSONArray optJSONArray = jSONObject.optJSONArray("medias");
        ArrayList<c> arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                su0.b(arrayList, p(videoInfo, optJSONArray.optJSONObject(i), str, str2, i));
            }
        } else {
            su0.b(arrayList, p(videoInfo, jSONObject, str, str2, 0));
        }
        if (arrayList.size() == 1) {
            videoInfo.getDownloadInfoList().addAll(((c) arrayList.get(0)).h());
            videoInfo.getSingleVideoAllDownloadInfoList().addAll(((c) arrayList.get(0)).e());
        } else if (arrayList.size() > 1) {
            for (c cVar : arrayList) {
                videoInfo.getDownloadInfoList().add(cVar.g());
            }
            videoInfo.setMultiMedia(true);
        }
        if (!videoInfo.getDownloadInfoList().isEmpty()) {
            return videoInfo;
        }
        throw new ExtractException(6, "media: extract failed, extractType = " + videoInfo.getExtractType());
    }
}
