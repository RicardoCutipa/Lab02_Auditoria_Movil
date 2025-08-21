package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.exception.HttpRedirectException;
import com.snaptube.video.videoextractor.impl.f;
import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadInfoContainer;
import com.snaptube.video.videoextractor.model.MpdItem;
import com.snaptube.video.videoextractor.model.OfficialStatus;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.Pair;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.library.request.PubnativeAsset;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.bn3;
import o.br6;
import o.do8;
import o.eb2;
import o.fn3;
import o.fq6;
import o.g78;
import o.gq6;
import o.gz8;
import o.h08;
import o.hn3;
import o.ia2;
import o.j73;
import o.ja2;
import o.ju3;
import o.k47;
import o.k78;
import o.kc7;
import o.kn8;
import o.la2;
import o.oi6;
import o.oq7;
import o.ss3;
import o.su0;
import o.t51;
import o.tq1;
import o.uw3;
import o.wg4;
import o.xn3;
import o.y18;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.helper.HttpConnection;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class i extends kc7 implements oi6 {
    public boolean h;
    public br6 i;
    public String j;
    public Pair k;
    public static final int l = com.snaptube.video.videoextractor.impl.a.e.nextInt(10);
    public static final Pattern[] m = {Pattern.compile("/p/([-\\w]+)"), Pattern.compile("/reels?/([-\\w]+)"), Pattern.compile("/tv/([-\\w]+)")};
    public static final Pattern n = Pattern.compile("window\\.__additionalDataLoaded\\(.*?,(\\{.*)\\);</script>");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f493o = Pattern.compile("(?:.*#!)?/stories/([^/]+)/([\\d_]+)(?:[?/][^/]*)?$");
    public static final Pattern p = Pattern.compile("(?:.*#!)?/stories/([^/]+)(?:/\\w+)?(?:/?|/?(?:\\?|%3F).*)$");
    public static final Pattern q = Pattern.compile("(?:.*#!)?/s/(\\w+)(?:[?/][^/]*)?$");
    public static final Pattern r = Pattern.compile("^/([^/?]+)(?:/?|/?(?:\\?|%3F).*)$");
    public static final Pattern s = Pattern.compile("^/([^/]+)/reels(?:/?|/?(?:\\?|%3F).*)$");
    public static final Pattern t = Pattern.compile("<script.*?>(requireLazy\\(\\[\"TimeSliceImpl\".*shortcode_media.*)\\s*</script>");
    public static final Pattern u = Pattern.compile("\"contextJSON\":(\"\\{.*\\}\")");
    public static final Pattern v = Pattern.compile("\"X-IG-App-ID\":\\s?\"(\\d+)\"");
    public static final Pattern w = Pattern.compile("\\?id=(\\d+)");
    public static final Pattern x = Pattern.compile("\"media_id\":\\s?\"(\\d+)\"");
    public static final Pattern y = Pattern.compile("\"profile_id\":\"([^\"]+)\"");
    public static final Pattern z = Pattern.compile("/reels?/[^/]+(?:/$|/\\?[^/]*)?$");
    public static final Pattern A = Pattern.compile("/reels/audio/(\\d+)/?\\??.*");
    public static final Pattern B = Pattern.compile("/share(?:/[^/?#]+){1,3}(?:/|\\?(?!/)|$)");
    public static final Pattern C = Pattern.compile("^/[^/]+/profilecard/.*$");
    public static int[] D = {640, 750, 1080};
    public static final String[] E = {"parse_document"};
    public static final ThreadLocal F = new ThreadLocal();
    public static final BigInteger G = new BigInteger(String.valueOf(64));
    public static final Pattern[] H = {Pattern.compile(",\"lsd\":\"([\\w-.]*)\","), Pattern.compile("\\[\"LSD\",\\[\\],\\{\"token\":\"([\\w-.]*)\"")};
    public static final Pattern[] I = {Pattern.compile("\"instapp:owner_user_id\" content=\"([\\d]+)\" "), Pattern.compile("\"(?:user_id|media_owner_id|owner_id)\":\"([\\d]+)\"")};
    public static final Pattern J = Pattern.compile("\"media_type\":([\\d]+)");
    public static final Pattern K = Pattern.compile("=\"(?:twitter|og):image\" content=\"([^\"]*)\"");

    /* loaded from: classes4.dex */
    public class b extends fn3 {
        public final String d;

        @Override // o.fn3
        public VideoInfo a(String str) {
            ExtractException extractException;
            String str2;
            try {
                String e = e();
                if (!h08.b(e)) {
                    try {
                        str2 = d(e);
                    } catch (ExtractException e2) {
                        try {
                            String j = hn3.j(this.d);
                            if (!h08.b(j)) {
                                str2 = j;
                            } else {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            extractException = e2;
                            th = th;
                            if (extractException == null && h08.b(null)) {
                                throw extractException;
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        extractException = null;
                        if (extractException == null) {
                        }
                        throw th;
                    }
                } else {
                    str2 = null;
                }
                String a = fq6.a(this.d, eb2.d(this.b, "custom_arg"), str2);
                if (!h08.b(a)) {
                    JSONObject jSONObject = new JSONObject(a);
                    int optInt = jSONObject.optInt("code");
                    if (optInt == 200) {
                        JSONArray jSONArray = jSONObject.getJSONArray(DbParams.KEY_CHANNEL_RESULT);
                        LinkedList linkedList = new LinkedList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String optString = jSONObject2.optString("type");
                            String optString2 = jSONObject2.optString("url");
                            String a2 = com.snaptube.video.videoextractor.impl.f.a(optString2, i);
                            String optString3 = jSONObject2.optString("cover");
                            if (gq6.e(optString)) {
                                optString3 = optString2;
                            }
                            DownloadInfo a3 = tq1.a(optString2, optString3, this.d, a2);
                            gq6.f(a3, optString);
                            linkedList.add(a3);
                        }
                        if (!linkedList.isEmpty()) {
                            VideoInfo videoInfo = new VideoInfo();
                            if (linkedList.size() == 1) {
                                xn3.a(linkedList);
                            }
                            videoInfo.setDownloadInfoList(linkedList);
                            videoInfo.setThumbnail(null);
                            videoInfo.setTitle(c(this.d));
                            videoInfo.setExtractType("extract_story_api");
                            return videoInfo;
                        }
                        throw new ExtractException(101, "story api success with no meida!");
                    }
                    throw new ExtractException(101, "stroy api failed, code is " + optInt);
                }
                throw new ExtractException(101, "stroy api extract failed");
            } catch (IOException e3) {
                throw eb2.f(e3, 14, "stroy api request failed");
            } catch (JSONException unused) {
                throw new ExtractException(101, "stroy api parse failed");
            }
        }

        public final String c(String str) {
            Matcher matcher = Pattern.compile("stories/(.*?)\\?").matcher(str);
            if (matcher.find()) {
                return matcher.group(1).replace("/", " - ");
            }
            return str;
        }

        public final String d(String str) {
            String obj;
            try {
                String G1 = i.this.G1(this.d, this.b, str);
                if (!h08.b(G1)) {
                    JSONObject jSONObject = new JSONObject(G1).getJSONObject("data").getJSONObject("user");
                    if (!jSONObject.optBoolean("is_private")) {
                        try {
                            obj = jSONObject.getString("id");
                        } catch (Exception unused) {
                            obj = jSONObject.get("id").toString();
                        }
                        if (!h08.b(obj)) {
                            return obj;
                        }
                        throw new ExtractException(101, "parse profile user id fail");
                    }
                    throw new ExtractException(101, "user page is private");
                }
                throw new ExtractException(101, "profile api request failed");
            } catch (IOException unused2) {
                throw new ExtractException(14, "profile api request failed");
            }
        }

        public final String e() {
            String str;
            Matcher matcher = i.f493o.matcher(this.d);
            if (matcher.find()) {
                str = matcher.group(1);
            } else {
                str = null;
            }
            if (h08.a(str, "highlights")) {
                return null;
            }
            return str;
        }

        public b(Map map, String str) {
            super(map, i.f493o, i.q);
            this.d = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public int a;
        public boolean b;
        public boolean c;
        public long d;
        public long e;

        public c() {
            this.a = 0;
            this.b = false;
            this.c = false;
        }

        public void d(boolean z) {
            if (!z || this.b || this.a != 1) {
                return;
            }
            throw new ExtractException("login required!", (la2) null, 101);
        }

        public void e() {
            if (!g()) {
                return;
            }
            throw new ExtractException("Extract timeout!", (la2) null, 14);
        }

        public c f(Map map) {
            long j;
            this.a = 0;
            this.d = System.currentTimeMillis();
            Long a = eb2.a(map);
            if (a != null) {
                j = a.longValue();
            } else {
                j = -1;
            }
            this.e = j;
            this.b = i.N0(map);
            boolean e = eb2.e(map);
            this.c = e;
            if (e) {
                map.put("INSTAGRAM_MULTI_SELECT_ENABLED", Boolean.TRUE);
            }
            return this;
        }

        public boolean g() {
            if (this.e > 0 && System.currentTimeMillis() > this.d + this.e) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class d extends fn3 {
        public final String d;

        @Override // o.fn3
        public VideoInfo a(String str) {
            VideoInfo v1;
            String C = gz8.C(this.d, i.this.z0(this.d, this.b, true));
            int indexOf = C.indexOf("\"xdt_api__v1__feed__reels_media\":{");
            if (indexOf >= 0) {
                String a = ss3.a(C, indexOf + 34, 1);
                if (!h08.b(a)) {
                    JSONArray jSONArray = new JSONObject(a).getJSONArray("reels_media");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i);
                        if (optJSONObject != null && (v1 = i.v1(optJSONObject.optJSONArray("items"), this.d)) != null) {
                            v1.setExtractType("story_direct");
                            return v1;
                        }
                    }
                    throw new ExtractException("parse VideoInfo from xdt_api__v1__feed__reels_media failed!");
                }
                throw new ExtractException("xdt_api__v1__feed__reels_media value is not a json");
            }
            throw new ExtractException("xdt_api__v1__feed__reels_media not found!");
        }

        @Override // o.fn3
        public boolean b(String str) {
            if (super.b(str) && i.N0(this.b)) {
                return true;
            }
            return false;
        }

        public d(String str, Map map) {
            super(map, i.p, i.f493o);
            this.d = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends fn3 {
        @Override // o.fn3
        public VideoInfo a(String str) {
            g a;
            hn3 hn3Var = new hn3(str, this.c);
            String g = hn3Var.g();
            JSONObject jSONObject = new JSONObject(hn3Var.m(g)).getJSONObject("reels").getJSONObject(g);
            VideoInfo v1 = i.v1(jSONObject.getJSONArray("items"), hn3Var.e());
            if (v1 != null) {
                v1.setExtractType("feed_api");
                if (oq7.g(v1.getTitle())) {
                    v1.setTitle(c(jSONObject));
                }
                if (oq7.g(v1.getArtist()) && (a = g.a(jSONObject.optJSONObject("user"))) != null) {
                    v1.setArtist(a.b);
                    v1.setAvatar(a.d);
                }
            }
            return v1;
        }

        @Override // o.fn3
        public boolean b(String str) {
            if (super.b(str) && i.N0(this.b)) {
                return true;
            }
            return false;
        }

        public final String c(JSONObject jSONObject) {
            String str;
            JSONObject optJSONObject = jSONObject.optJSONObject("user");
            String optString = jSONObject.optString("strong_id__");
            if (optJSONObject != null) {
                str = optJSONObject.optString("username");
            } else {
                str = "";
            }
            if (oq7.g(optString)) {
                return str;
            }
            if (oq7.g(str)) {
                return optString;
            }
            return str + " - " + optString;
        }

        public e(Map map) {
            super(map, i.f493o, i.q);
        }
    }

    /* loaded from: classes4.dex */
    public class f extends fn3 {
        @Override // o.fn3
        public VideoInfo a(String str) {
            return i.this.j0(str, this.c);
        }

        @Override // o.fn3
        public boolean b(String str) {
            if (super.b(str) && i.N0(this.b)) {
                return true;
            }
            return false;
        }

        public f(Map map) {
            super(map, i.f493o);
        }
    }

    /* loaded from: classes4.dex */
    public static class g {
        public String a;
        public String b;
        public String c;
        public String d;
        public int e;
        public int f;

        public g() {
        }

        public static g a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("username");
            if (oq7.j(optString)) {
                return null;
            }
            g gVar = new g();
            gVar.b = optString;
            gVar.a = jSONObject.optString("id");
            gVar.d = jSONObject.optString("profile_pic_url");
            gVar.c = jSONObject.optString("full_name");
            gVar.e = b(jSONObject.optJSONObject("edge_owner_to_timeline_media"));
            gVar.f = b(jSONObject.optJSONObject("edge_followed_by"));
            return gVar;
        }

        public static int b(JSONObject jSONObject) {
            if (jSONObject == null) {
                return -1;
            }
            return jSONObject.optInt(GuardianManager.COUNT, -1);
        }
    }

    public i() {
        this(false);
    }

    public static boolean B0(Map map) {
        if (map == null) {
            return false;
        }
        String str = (String) map.get(SiteExtractLog.INFO_COOKIE);
        if (h08.b(str)) {
            return false;
        }
        return str.contains("ds_user_id");
    }

    public static f.a B1(List list) {
        if (list.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i : D) {
            hashSet.add(Integer.valueOf(i));
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            f.a aVar = (f.a) it2.next();
            if (hashSet.contains(Integer.valueOf(aVar.b))) {
                return aVar;
            }
        }
        int i2 = D[0];
        f.a aVar2 = (f.a) list.get(0);
        int abs = Math.abs(aVar2.b - i2);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            f.a aVar3 = (f.a) it3.next();
            int abs2 = Math.abs(aVar3.b - i2);
            if (abs2 < abs) {
                aVar2 = aVar3;
                abs = abs2;
            }
        }
        return aVar2;
    }

    public static List C1(List list, String str) {
        if (str != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (str.equalsIgnoreCase(((HttpHeader) it2.next()).getName())) {
                    it2.remove();
                }
            }
            return list;
        }
        throw new NullPointerException("key");
    }

    public static void D1(String str, String str2, Exception exc, Map map) {
        Throwable b2 = y18.b(exc);
        g78 property = k78.b().c().setEventName("Extract").setAction("inner_fail").setProperty("url", str2);
        property.setProperty("external_type", "lib_" + str).setProperty("error", y0(exc, map)).setProperty("msg", y18.c(b2)).a();
    }

    public static void F(List list) {
        list.add(new HttpHeader("X-IG-App-ID", "1217981644879628"));
        list.add(new HttpHeader("X-ASBD-ID", "198387"));
        list.add(new HttpHeader("X-IG-WWW-Claim", MBridgeConstans.ENDCARD_URL_TYPE_PL));
        list.add(new HttpHeader(HttpHeader.KEY_ORIGIN, "https://www.instagram.com"));
        list.add(new HttpHeader(HttpHeader.KEY_ACCEPT, "*/*"));
    }

    public static String F0(String str) {
        for (String str2 : str.split(";")) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                String trim = split[0].trim();
                String trim2 = split[1].trim();
                if ("csrftoken".equals(trim)) {
                    return trim2;
                }
            }
        }
        return "";
    }

    public static ExtractException H(String str, Throwable th, String str2, int i) {
        if (th != null) {
            str = str + ", error = " + th.getMessage();
        }
        if (str2 == null || str2.length() < 500) {
            str = str + ", data = " + str2;
        }
        return new ExtractException(str, th, null, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
        if (r4.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String H0(java.lang.String r4) {
        /*
            r0 = 1
            java.net.URI r4 = java.net.URI.create(r4)
            java.lang.String r4 = r4.getPath()
            java.util.regex.Pattern r1 = com.snaptube.video.videoextractor.impl.i.r
            java.util.regex.Matcher r1 = r1.matcher(r4)
            boolean r2 = r1.matches()
            if (r2 != 0) goto L1b
            java.util.regex.Pattern r1 = com.snaptube.video.videoextractor.impl.i.s
            java.util.regex.Matcher r1 = r1.matcher(r4)
        L1b:
            boolean r4 = r1.matches()
            r2 = 0
            if (r4 == 0) goto L87
            java.lang.String r4 = r1.group(r0)
            boolean r1 = o.h08.b(r4)
            if (r1 != 0) goto L87
            r4.hashCode()
            r1 = -1
            int r3 = r4.hashCode()
            switch(r3) {
                case -1884266413: goto L79;
                case 112: goto L70;
                case 115: goto L65;
                case 3714: goto L5a;
                case 3496474: goto L4f;
                case 108390809: goto L44;
                case 357304895: goto L39;
                default: goto L37;
            }
        L37:
            r0 = -1
            goto L83
        L39:
            java.lang.String r0 = "highlights"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L42
            goto L37
        L42:
            r0 = 6
            goto L83
        L44:
            java.lang.String r0 = "reels"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4d
            goto L37
        L4d:
            r0 = 5
            goto L83
        L4f:
            java.lang.String r0 = "reel"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L58
            goto L37
        L58:
            r0 = 4
            goto L83
        L5a:
            java.lang.String r0 = "tv"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L63
            goto L37
        L63:
            r0 = 3
            goto L83
        L65:
            java.lang.String r0 = "s"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L6e
            goto L37
        L6e:
            r0 = 2
            goto L83
        L70:
            java.lang.String r3 = "p"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L83
            goto L37
        L79:
            java.lang.String r0 = "stories"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L82
            goto L37
        L82:
            r0 = 0
        L83:
            switch(r0) {
                case 0: goto L87;
                case 1: goto L87;
                case 2: goto L87;
                case 3: goto L87;
                case 4: goto L87;
                case 5: goto L87;
                case 6: goto L87;
                default: goto L86;
            }
        L86:
            return r4
        L87:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.video.videoextractor.impl.i.H0(java.lang.String):java.lang.String");
    }

    public static void H1(String str, DownloadInfo downloadInfo) {
        String i;
        if (str != null && downloadInfo != null && downloadInfo.getPartList() != null && (i = zb8.i(str)) != null && InstagramCodec.isVideoExt(downloadInfo.getFormatExt()) && z.matcher(i).matches()) {
            tq1.q(downloadInfo, InstagramCodec.CLASSIC_REEL_VIDEO);
        }
    }

    public static String I0(String str) {
        if (str == null) {
            return str;
        }
        return str.replace(Format.DOWNLOAD_HTTPS, Format.DOWNLOAD_HTTP);
    }

    public static DownloadInfo J0(f.a aVar, String str) {
        if (aVar == null) {
            return null;
        }
        String b2 = xn3.b(aVar.a);
        String str2 = aVar.a;
        return tq1.a(str2, str2, str, b2);
    }

    public static String J1(String str) {
        if (!h08.b(str)) {
            BigInteger bigInteger = new BigInteger(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            for (char c2 : str.toCharArray()) {
                bigInteger = bigInteger.multiply(G).add(new BigInteger(String.valueOf("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".indexOf(c2))));
            }
            return bigInteger.toString();
        }
        return null;
    }

    public static DownloadInfoContainer K(String str, String str2) {
        if (str != null) {
            String I0 = I0(str);
            String k = gz8.k(I0);
            String upperCase = k.toUpperCase();
            String b2 = xn3.b(I0);
            DownloadInfo c2 = tq1.c(upperCase, k, str2, I0, 0L);
            c2.setTag(b2);
            return DownloadInfoContainer.a(c2);
        }
        throw new NullPointerException("imageUrl");
    }

    public static boolean L0(String str) {
        String[] split = str.split("/");
        if (split.length > 0 && split[split.length - 1].startsWith("0_0_0_")) {
            return true;
        }
        return false;
    }

    public static DownloadInfo L1(f.b bVar, String str) {
        if (bVar == null) {
            return null;
        }
        return tq1.a(bVar.b, bVar.a, str, xn3.b(bVar.a));
    }

    public static VideoInfo M(String str, String str2, String str3) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(K(str2, str).a);
        videoInfo.setThumbnail(str2);
        videoInfo.setTitle(str);
        videoInfo.setExtractType(str3);
        return videoInfo;
    }

    public static boolean M0(Exception exc) {
        if (!(exc instanceof ExtractException)) {
            return false;
        }
        int errorCode = ((ExtractException) exc).getErrorCode();
        if (errorCode != 15 && errorCode != 17) {
            return false;
        }
        return true;
    }

    public static String[] N(boolean z2) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("(?:/[^/]+)?/(?:p|reels?|tv)/.+(?:/?|/?(?:\\?|%3F).*)$");
        linkedList.add(B.pattern());
        linkedList.add(f493o.pattern());
        linkedList.add(q.pattern());
        linkedList.add(p.pattern());
        if (z2) {
            linkedList.add(r.pattern());
        }
        linkedList.add(A.pattern());
        linkedList.add(s.pattern());
        linkedList.add(C.pattern());
        return (String[]) linkedList.toArray(new String[linkedList.size()]);
    }

    public static boolean N0(Map map) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        String str = (String) map.get(SiteExtractLog.INFO_COOKIE);
        if (oq7.f(str) || !str.contains("sessionid")) {
            return false;
        }
        return true;
    }

    public static boolean O0(Map map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("INSTAGRAM_MULTI_SELECT_ENABLED");
        if (!(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean Q0(String str) {
        String i = zb8.i(str);
        for (Pattern pattern : m) {
            Matcher matcher = pattern.matcher(i);
            if (matcher.find()) {
                if (matcher.group(1).length() <= 28) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    private boolean R0(String str) {
        Pattern[] patternArr = {f493o, q};
        for (int i = 0; i < 2; i++) {
            if (patternArr[i].matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ int S0(f.a aVar) {
        return aVar.b * aVar.c;
    }

    public static void T(String str) {
        if (!h08.b(str)) {
            return;
        }
        throw new ExtractException("No username found!", (la2) null, 15);
    }

    public static Pair U(List list) {
        if (list.size() == 1) {
            ArrayList arrayList = new ArrayList(((DownloadInfoContainer) list.get(0)).a);
            xn3.a(arrayList);
            return new Pair(arrayList, Boolean.FALSE);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            DownloadInfoContainer downloadInfoContainer = (DownloadInfoContainer) it2.next();
            if (!downloadInfoContainer.b) {
                arrayList2.add(downloadInfoContainer.a.get(0));
            }
        }
        xn3.a(arrayList2);
        return new Pair(arrayList2, Boolean.TRUE);
    }

    public static DownloadInfo U0(MpdItem mpdItem, String str) {
        String h;
        String k = gz8.k(mpdItem.j());
        String b2 = bn3.b(mpdItem.h());
        InstagramCodec a2 = bn3.a(b2);
        if (a2 != null) {
            h = a2.getAlias();
        } else if (MimeTypes.AUDIO_MP4.equals(mpdItem.f())) {
            InstagramCodec instagramCodec = InstagramCodec.INS_M4A;
            h = instagramCodec.getAlias();
            b2 = instagramCodec.getTag();
            k = "m4a";
        } else {
            h = mpdItem.h();
        }
        DownloadInfo c2 = tq1.c(h, k, str, mpdItem.j(), 0L);
        c2.setTag(b2);
        return c2;
    }

    public static String V0(String str) {
        return new JSONObject("{\"key\":" + str + "}").getString("key");
    }

    public static void W0(JSONObject jSONObject, VideoInfo videoInfo) {
        if (videoInfo != null && jSONObject != null) {
            if (oq7.j(videoInfo.getTitle())) {
                videoInfo.setTitle(n1(jSONObject));
            }
            if (oq7.j(videoInfo.getThumbnail())) {
                videoInfo.setThumbnail(l1(jSONObject));
            }
            if (videoInfo.getDuration() == 0) {
                videoInfo.setDuration(a1(jSONObject));
            }
            q0(videoInfo, g.a(jSONObject.optJSONObject("owner")));
        }
    }

    public static DownloadInfoContainer Y0(String str, JSONObject jSONObject) {
        String I0 = I0(jSONObject.getString("display_url"));
        String k = gz8.k(I0);
        String upperCase = k.toUpperCase();
        String optString = jSONObject.optString("thumbnail_src");
        if (h08.b(optString)) {
            optString = t0(jSONObject.optJSONArray("display_resources"));
        }
        if (h08.b(optString)) {
            optString = I0;
        }
        String I02 = I0(optString);
        String b2 = xn3.b(I02);
        String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL);
        if (oq7.j(optString2)) {
            try {
                optString2 = jSONObject.getJSONArray("video_resources").getJSONObject(0).getString("src");
            } catch (JSONException unused) {
            }
        }
        String str2 = optString2;
        if (!oq7.j(str2) && !L0(str2)) {
            String k2 = gz8.k(str2);
            DownloadInfo c2 = tq1.c(k2.toUpperCase(), k2, str, str2, 0L);
            c2.setThumbnail(I02);
            c2.setTag(b2);
            H1(str, c2);
            return DownloadInfoContainer.a(c2);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("dash_info");
        if (optJSONObject != null && optJSONObject.has("video_dash_manifest")) {
            List<MpdItem> a2 = wg4.a(optJSONObject.optString("video_dash_manifest"));
            boolean g2 = kn8.j().d().g();
            if (!a2.isEmpty() && g2) {
                ArrayList arrayList = new ArrayList();
                for (MpdItem mpdItem : a2) {
                    DownloadInfo U0 = U0(mpdItem, str);
                    U0.setThumbnail(I02);
                    arrayList.add(U0);
                }
                return DownloadInfoContainer.b(arrayList);
            }
        }
        if (!jSONObject.optBoolean("is_video")) {
            DownloadInfo c3 = tq1.c(upperCase, k, str, I0, 0L);
            c3.setTag(b2);
            return DownloadInfoContainer.a(c3);
        }
        throw new ExtractException(6, "can`t find valid video url");
    }

    public static List Z0(JSONObject jSONObject, String str) {
        LinkedList linkedList = new LinkedList();
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("edge_sidecar_to_children");
            if (optJSONObject == null) {
                linkedList.add(Y0(str, jSONObject));
            } else {
                JSONArray optJSONArray = optJSONObject.optJSONArray("edges");
                ExtractException extractException = null;
                for (int i = 0; i < optJSONArray.length(); i++) {
                    try {
                        linkedList.add(Y0(str, optJSONArray.getJSONObject(i).optJSONObject("node")));
                    } catch (ExtractException e2) {
                        if (extractException == null) {
                            extractException = e2;
                        }
                    }
                }
                if (linkedList.isEmpty() && extractException != null) {
                    throw extractException;
                }
            }
        }
        return linkedList;
    }

    public static int a1(JSONObject jSONObject) {
        if (jSONObject != null) {
            return Double.valueOf(jSONObject.optDouble("video_duration")).intValue();
        }
        return 0;
    }

    public static JSONObject b1(String str) {
        Matcher matcher = t.matcher(str);
        while (matcher.find()) {
            Matcher matcher2 = u.matcher(matcher.group(1));
            if (matcher2.find()) {
                return new JSONObject(V0(matcher2.group(1))).getJSONObject("gql_data");
            }
        }
        return null;
    }

    public static f.a d1(JSONObject jSONObject, boolean z2) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        Comparator comparingInt;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("image_versions2")) == null || (optJSONArray = optJSONObject.optJSONArray("candidates")) == null || optJSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject jSONObject2 = (JSONObject) optJSONArray.get(i);
            f.a aVar = new f.a();
            aVar.a = jSONObject2.optString("url");
            aVar.b = jSONObject2.optInt("width");
            aVar.c = jSONObject2.optInt("height");
            if (oq7.i(aVar.a)) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        comparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: o.bo3
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                int S0;
                S0 = com.snaptube.video.videoextractor.impl.i.S0((f.a) obj);
                return S0;
            }
        });
        arrayList.sort(comparingInt);
        if (z2) {
            return B1(arrayList);
        }
        return (f.a) arrayList.get(arrayList.size() - 1);
    }

    public static void e1(String str, JSONObject jSONObject, List list) {
        f.a d1 = d1(jSONObject, false);
        if (d1 != null) {
            list.add(J0(d1, str));
        }
    }

    public static Integer f1(JSONObject jSONObject, String str, String str2) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject(str)) != null) {
            return Integer.valueOf(optJSONObject.optInt(str2));
        }
        return 0;
    }

    public static String j1(String str, boolean z2) {
        String i = zb8.i(str);
        for (Pattern pattern : m) {
            Matcher matcher = pattern.matcher(i);
            if (matcher.find()) {
                String group = matcher.group(1);
                if (z2 && group.length() > 28) {
                    return group.substring(0, group.length() - 28);
                }
                return group;
            }
        }
        return null;
    }

    public static VideoInfo k1(String str, String str2) {
        Matcher matcher = J.matcher(str2);
        if (matcher.find() && Integer.parseInt(matcher.group(0)) == 1) {
            Matcher matcher2 = K.matcher(str2);
            if (matcher2.find()) {
                String group = matcher2.group(0);
                if (!h08.b(group)) {
                    return M(str, group, "simple_image");
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static String l1(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("display_url");
        }
        return null;
    }

    public static String m1(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("caption")) == null) {
            return null;
        }
        return (String) optJSONObject.opt("text");
    }

    public static String n1(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString("title");
            if (oq7.j(optString)) {
                try {
                    optString = jSONObject.getJSONObject("edge_media_to_caption").getJSONArray("edges").getJSONObject(0).getJSONObject("node").getString("text");
                } catch (JSONException unused) {
                }
                if (oq7.j(optString)) {
                    String optString2 = jSONObject.optString("shortcode");
                    if (oq7.j(optString2)) {
                        return jSONObject.optString("id");
                    }
                    return optString2;
                }
                return optString;
            }
            return optString;
        }
        return null;
    }

    public static String o1(JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("username", str);
        if (jSONObject != null) {
            jSONObject2.put("biography", jSONObject.optString("biography"));
            jSONObject2.put("full_name", jSONObject.optString("full_name"));
            jSONObject2.put("edge_followed_by", f1(jSONObject, "edge_followed_by", GuardianManager.COUNT));
            jSONObject2.put("edge_follow", f1(jSONObject, "edge_follow", GuardianManager.COUNT));
            jSONObject2.put("media_count", f1(jSONObject, "edge_owner_to_timeline_media", GuardianManager.COUNT));
        }
        return jSONObject2.toString();
    }

    public static String p1(JSONObject jSONObject) {
        String optString = jSONObject.optString("profile_pic_url_hd");
        if (h08.b(optString)) {
            return jSONObject.optString("profile_pic_url");
        }
        return optString;
    }

    public static void q0(VideoInfo videoInfo, g gVar) {
        if (videoInfo != null && gVar != null) {
            videoInfo.setArtist(gVar.b);
            videoInfo.setAvatar(gVar.d);
        }
    }

    public static f.b q1(JSONObject jSONObject) {
        JSONArray optJSONArray;
        f.b bVar = null;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("video_versions")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject jSONObject2 = (JSONObject) optJSONArray.get(i);
            f.b bVar2 = new f.b();
            bVar2.b = jSONObject2.optString("url");
            bVar2.c = jSONObject2.optInt("width");
            bVar2.d = jSONObject2.optInt("height");
            if (oq7.i(bVar2.b)) {
                arrayList.add(bVar2);
            }
        }
        if (!arrayList.isEmpty()) {
            bVar = u0(arrayList);
            f.a d1 = d1(jSONObject, true);
            if (d1 != null) {
                bVar.a = d1.a;
            }
        }
        return bVar;
    }

    public static VideoInfo r0(VideoInfo videoInfo, Map map) {
        if (do8.f(videoInfo) && !O0(map)) {
            List<DownloadInfo> downloadInfoList = videoInfo.getDownloadInfoList();
            if (downloadInfoList.size() > 1) {
                videoInfo.setDownloadInfoList(Collections.singletonList(downloadInfoList.get(0)));
            }
        }
        return videoInfo;
    }

    public static void r1(String str, JSONObject jSONObject, List list) {
        f.b q1 = q1(jSONObject);
        if (q1 != null) {
            list.add(L1(q1, str));
        }
    }

    public static JSONObject s0(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && str.equals(optJSONObject.optString("id"))) {
                    return optJSONObject;
                }
            }
        }
        return null;
    }

    public static String t0(JSONArray jSONArray) {
        String str = null;
        if (jSONArray == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String string = jSONObject.getString("src");
            int i3 = jSONObject.getInt("config_width");
            hashMap.put(Integer.valueOf(i3), string);
            if (i3 < i) {
                i = i3;
                str = string;
            }
        }
        for (int i4 : D) {
            String str2 = (String) hashMap.get(Integer.valueOf(i4));
            if (str2 != null) {
                return str2;
            }
        }
        return str;
    }

    public static f.b u0(List list) {
        f.b bVar = (f.b) list.get(0);
        int i = bVar.c * bVar.d;
        for (int i2 = 1; i2 < list.size(); i2++) {
            f.b bVar2 = (f.b) list.get(i2);
            int i3 = bVar2.c * bVar2.d;
            if (i3 > i) {
                bVar = bVar2;
                i = i3;
            }
        }
        return bVar;
    }

    public static String v0(VideoInfo videoInfo) {
        try {
            return videoInfo.getDownloadInfoList().get(0).getPartList().get(0).getUrlList().get(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public static VideoInfo v1(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        boolean z2 = false;
        JSONObject jSONObject = jSONArray.getJSONObject(0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (!jSONObject2.has("media_type") && jSONObject2.has("media")) {
                jSONObject2 = jSONObject2.getJSONObject("media");
            }
            int optInt = jSONObject2.optInt("media_type");
            if (optInt == 1) {
                e1(str, jSONObject2, arrayList);
            } else if (optInt == 2) {
                r1(str, jSONObject2, arrayList);
            } else {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("carousel_media");
                if (jSONArray2 == null || jSONArray2.length() == 0) {
                    return null;
                }
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                    int optInt2 = jSONObject3.optInt("media_type");
                    if (optInt2 == 1) {
                        e1(str, jSONObject3, arrayList);
                    } else if (optInt2 == 2) {
                        r1(str, jSONObject3, arrayList);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            z2 = true;
        }
        videoInfo.setMultiMedia(z2);
        if (arrayList.size() == 1) {
            xn3.a(arrayList);
        }
        videoInfo.setDownloadInfoList(arrayList);
        String m1 = m1(jSONObject);
        if (oq7.i(m1)) {
            videoInfo.setTitle(m1);
        }
        videoInfo.setDuration(a1(jSONObject));
        g a2 = g.a(jSONObject.optJSONObject("user"));
        if (a2 != null) {
            videoInfo.setArtist(a2.b);
            videoInfo.setAvatar(a2.d);
        }
        if (!do8.f(videoInfo)) {
            return null;
        }
        return videoInfo;
    }

    public static VideoInfo x1(JSONArray jSONArray, String str, String str2) {
        JSONObject s0 = s0(jSONArray, str2);
        if (s0 == null) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(Y0(str, s0).a);
        W0(s0, videoInfo);
        return videoInfo;
    }

    public static String y0(Exception exc, Map map) {
        la2 extractInfo;
        StringBuilder sb = new StringBuilder(exc.toString());
        if (map != null) {
            String str = (String) map.get(SiteExtractLog.INFO_COOKIE);
            if (h08.b(str)) {
                sb.append(", cookie empty");
            } else {
                sb.append(", sId:");
                sb.append(str.contains("sessionid"));
            }
        }
        if ((exc instanceof ExtractException) && (extractInfo = ((ExtractException) exc).getExtractInfo()) != null && extractInfo.b() != null) {
            sb.append(", body:");
            sb.append(extractInfo.b().get("body"));
        }
        return sb.toString();
    }

    public static VideoInfo y1(JSONObject jSONObject, String str) {
        VideoInfo videoInfo = new VideoInfo();
        Pair U = U(Z0(jSONObject, str));
        videoInfo.setDownloadInfoList((List) U.b);
        videoInfo.setMultiMedia(((Boolean) U.a).booleanValue());
        W0(jSONObject, videoInfo);
        return videoInfo;
    }

    public final List A0(String str, Map map, boolean z2, boolean z3) {
        String str2 = (String) map.get(SiteExtractLog.INFO_COOKIE);
        String str3 = (String) map.get("userAgent");
        if (oq7.f(str3) || z2) {
            str3 = x();
        }
        List t2 = gz8.t(v(str), str3);
        if (z3 && oq7.h(str2)) {
            String e2 = t51.e(str2, "dpr");
            if (!h08.b(e2)) {
                str2 = e2;
            }
            t2.add(new HttpHeader(HttpHeader.KEY_COOKIE, str2));
        }
        return t2;
    }

    public final JSONArray A1(Map map, String str) {
        String str2;
        String J1 = J1(j1(str, true));
        if (h08.b(J1)) {
            J1 = F1(str, map);
        }
        if (!h08.b(J1)) {
            List z0 = z0(str, map, false);
            F(z0);
            try {
                String C2 = gz8.C(L(J1), z0);
                try {
                    return new JSONObject(C2).getJSONArray("items");
                } catch (JSONException e2) {
                    if (P0(C2)) {
                        str2 = "not-logged-in";
                    } else {
                        str2 = "";
                    }
                    throw new ExtractException("parse media api response fail: " + str2, e2, la2.a(str, C2), 101);
                }
            } catch (IOException e3) {
                if (e3 instanceof HttpRedirectException) {
                    O(((HttpRedirectException) e3).getFirstLocation(), map);
                }
                throw new ExtractException("request media api fail", e3, null, 14);
            }
        }
        throw new ExtractException("request media api fail: mediaId is null");
    }

    public final String C0(String str, String str2, Map map) {
        Pair pair = this.k;
        if (pair != null && str2.equals(pair.b)) {
            return (String) this.k.a;
        }
        String X0 = X0(str2, gz8.C(str, A0(str, map, false, false)));
        if (!h08.b(X0)) {
            return X0;
        }
        return this.j;
    }

    public final URI D0(URI uri) {
        String path = uri.getPath();
        if (h08.b(path)) {
            return uri;
        }
        if (!B.matcher(path).matches()) {
            return uri;
        }
        if (!path.endsWith("/")) {
            try {
                String scheme = uri.getScheme();
                String authority = uri.getAuthority();
                uri = new URI(scheme, authority, uri.getPath() + "/", uri.getQuery(), uri.getFragment());
            } catch (URISyntaxException unused) {
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("sec-fetch-site", "none"));
        arrayList.add(new HttpHeader("sec-fetch-mode", "navigate"));
        arrayList.add(new HttpHeader("sec-fetch-dest", "document"));
        try {
            String m2 = gz8.m(uri.toString(), arrayList);
            if (h08.b(m2)) {
                return uri;
            }
            return URI.create(m2);
        } catch (IOException e2) {
            throw new ExtractException(14, "share link redirect fail", e2);
        }
    }

    public final String E0(String str, String str2) {
        String j1;
        OfficialStatus h1;
        if (h08.b(j1(str, false))) {
            return str2;
        }
        String str3 = "https://i.instagram.com/api/v1/web/get_ruling_for_content/?content_type=MEDIA&target_id=" + J1(j1);
        ArrayList arrayList = new ArrayList();
        try {
            HttpRequest e2 = gz8.e(str3);
            e2.setAllowErrorHttpCode(true);
            F(arrayList);
            e2.addAllHeaders(arrayList);
            j73 w2 = gz8.w(e2);
            if (w2 != null && (h1 = h1(new JSONObject(w2.j()))) != null) {
                return h1.toString();
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    public final void E1(String str, String str2, Exception exc, Map map, VideoInfo videoInfo) {
        Object obj;
        if (l < 1) {
            if (map != null) {
                obj = map.get("EXTRACT_POS");
            } else {
                obj = null;
            }
            Throwable b2 = y18.b(exc);
            k78.b().a().setProperty("event_url", str2).setProperty(SiteExtractLog.INFO_HOST, g()).setProperty("extractor_type", str).setProperty("is_logined", Boolean.valueOf(B0(map))).setProperty("error", y0(exc, map)).setProperty("error_no", Integer.valueOf(y18.a(b2))).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, b2.getMessage()).setProperty("content_url", v0(videoInfo)).setProperty("position_source", obj).a();
        }
    }

    public final String F1(String str, Map map) {
        try {
            Document parse = Jsoup.parse(gz8.C(str, z0(str, map, true)), str);
            if (parse == null) {
                return null;
            }
            return g1(parse);
        } catch (IOException e2) {
            throw new ExtractException("refresh media id fail", e2, null, 14);
        }
    }

    public final List G(String str, Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("x-ig-app-id", "936619743392459"));
        arrayList.add(new HttpHeader("referer", str));
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36"));
        arrayList.add(new HttpHeader("Content-Type", HttpConnection.FORM_URL_ENCODED));
        String str2 = (String) map.get(SiteExtractLog.INFO_COOKIE);
        if (!h08.b(str2)) {
            arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, str2));
        }
        String l0 = l0(str2);
        if (!h08.b(l0)) {
            arrayList.add(new HttpHeader("x-csrftoken", l0));
        }
        return arrayList;
    }

    public final g G0(String str, Map map) {
        JSONObject optJSONObject;
        String j1 = j1(str, false);
        if (h08.b(j1)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("include_logged_out", true);
        jSONObject.put("include_reel", true);
        jSONObject.put("shortcode", j1);
        try {
            JSONObject jSONObject2 = new JSONObject(gz8.C("https://www.instagram.com/graphql/query/?doc_id=17867389474812335&variables=" + zb8.o(jSONObject.toString()), z0(str, map, false))).getJSONObject("data").getJSONObject("shortcode_media").getJSONObject("owner");
            g gVar = new g();
            gVar.a = jSONObject2.getString("id");
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("reel");
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("user")) != null) {
                gVar.b = optJSONObject.optString("username");
                gVar.d = optJSONObject.optString("profile_pic_url");
            }
            return gVar;
        } catch (IOException e2) {
            throw new ExtractException("Request user id by shortcode failed", e2, null, 14);
        } catch (JSONException e3) {
            throw new ExtractException("Parse user id by shortcode failed", e3, null, 6);
        }
    }

    public final String G1(String str, Map map, String str2) {
        List z0 = z0(str, map, false);
        C1(z0, SiteExtractLog.INFO_COOKIE);
        z0.add(new HttpHeader("x-ig-app-id", "1217981644879628"));
        z0.add(new HttpHeader("Content-Type", "application/json"));
        j73 y2 = gz8.y("https://www.instagram.com/api/v1/users/web_profile_info/?username=" + str2, z0);
        if (y2 != null && gz8.I(y2.h())) {
            return y2.j();
        }
        throw new IOException("request profile api fail");
    }

    public final String I(String str, VideoInfo videoInfo) {
        if (videoInfo == null) {
            return str;
        }
        String extractType = videoInfo.getExtractType();
        if (h08.b(extractType)) {
            return str;
        }
        return str + "_" + extractType;
    }

    public final String I1(String str, Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append("https://www.google.com/search?q=");
        sb.append(zb8.o("www.instagram.com/" + str));
        String sb2 = sb.toString();
        try {
            Matcher matcher = Pattern.compile(String.format("href=\"(https://www.instagram.com/%s/(p|reel|tv|reels)/[^/]+/)", str)).matcher(gz8.C(sb2, z0(sb2, map, false)));
            if (matcher.find()) {
                return matcher.group(1);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public final List J(URI uri, c cVar, Map map) {
        List c2 = eb2.c(map);
        if (!c2.isEmpty()) {
            return c2;
        }
        LinkedList linkedList = new LinkedList();
        if (cVar.c) {
            linkedList.add("extract_web_embed");
            linkedList.add("extract_graphql_post_api");
            linkedList.add("extract_music_api");
            linkedList.add("extract_clips_user_api");
            linkedList.add("extract_snaptik_api");
            linkedList.add("extract_save_insta");
            if (this.h) {
                linkedList.add("extract_user_profile_info_by_name");
            }
            linkedList.add("extract_graphql_api_v2");
            return linkedList;
        }
        String path = uri.getPath();
        if (this.h && C.matcher(path).matches()) {
            linkedList.add("extract_user_profile_card");
            return linkedList;
        }
        linkedList.add("extract_path_match");
        linkedList.add("extract_extra");
        if (cVar.b) {
            linkedList.add("extract_media_api");
        }
        linkedList.add("extract_graphql_api");
        linkedList.add("extract_graphql_api_v2");
        linkedList.add("extract_web_embed");
        linkedList.add("extract_music_api");
        linkedList.add("extract_graphql_post_api");
        if (this.h) {
            linkedList.add("extract_user_profile_info_by_name");
            linkedList.add("extract_user_profile_info_by_id");
        }
        su0.c(linkedList, "extract_save_insta", 5);
        linkedList.add("extract_clips_user_api");
        linkedList.add("extract_web");
        return linkedList;
    }

    public final c K0(Map map) {
        c cVar = new c();
        F.set(cVar);
        cVar.f(map);
        return cVar;
    }

    public final void K1(Document document, VideoInfo videoInfo, String str) {
        if (h08.b(str)) {
            return;
        }
        String k = gz8.k(str);
        if (h08.b(k)) {
            return;
        }
        videoInfo.setDownloadInfoList(tq1.i(k.toUpperCase(), k, document.baseUri(), Collections.singletonList(str), 0L));
    }

    public final String L(String str) {
        return "https://www.instagram.com/api/v1/media/" + str + "/info/";
    }

    public final void O(String str, Map map) {
        if (!h08.b(str) && map != null) {
            String h = zb8.h(str);
            if (!h08.b(h) && h.contains("/login")) {
                map.remove(SiteExtractLog.INFO_COOKIE);
            }
        }
    }

    public final void P(String str) {
        if (!str.contains(".jpg?") && !str.contains(".mp4")) {
            throw new ExtractException("No media in html!");
        }
    }

    public final boolean P0(String str) {
        if (!oq7.g(str) && str.contains("not-logged-in")) {
            return true;
        }
        return false;
    }

    public final boolean Q(Exception exc) {
        if (exc == null) {
            return false;
        }
        String message = exc.getMessage();
        if (!h08.b(message) && message.contains("Unauthorized")) {
            return true;
        }
        if (!(exc instanceof ExtractException) || ((ExtractException) exc).getErrorCode() < 100) {
            return false;
        }
        return true;
    }

    public final void R(String str) {
        if (!h08.b(str)) {
            if (str.length() > 11) {
                ((c) F.get()).a = 2;
                return;
            }
            return;
        }
        throw new ExtractException("Shortcode is null!", (la2) null, 15);
    }

    public final void S(boolean z2) {
        ((c) F.get()).d(z2);
    }

    public final JSONObject T0(String str) {
        Matcher matcher = n.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return new JSONObject(matcher.group(1));
    }

    public final VideoInfo V(String str, Map map) {
        String i = zb8.i(str);
        if (i != null && s.matcher(i).find()) {
            String H0 = H0(str);
            T(H0);
            String G1 = G1(str, map, H0);
            if (!h08.b(G1)) {
                g a2 = g.a(new JSONObject(G1).getJSONObject("data").getJSONObject("user"));
                if (a2 != null && !h08.b(a2.a)) {
                    VideoInfo v1 = v1(new JSONObject(gz8.G("https://www.instagram.com/api/v1/clips/user/", G(str, map), String.format("include_feed_video=true&page_size=9&target_user_id=%s", a2.a))).getJSONArray("items"), str);
                    v1.setArtist(a2.b);
                    v1.setAvatar(a2.d);
                    return v1;
                }
                throw new ExtractException(6, "user id not found");
            }
            throw new ExtractException(14, "profile info data fail");
        }
        throw new ExtractException(15, "url not match");
    }

    public final VideoInfo W(Document document, Map map) {
        String[] strArr;
        String html = document.html();
        Exception exc = null;
        VideoInfo videoInfo = null;
        for (String str : E) {
            try {
                videoInfo = z1(document, html, str);
            } catch (Exception e2) {
                if (exc == null) {
                    exc = e2;
                }
            }
            if (do8.f(videoInfo)) {
                videoInfo.setExtractType(str);
                break;
            }
            continue;
        }
        if (!do8.f(videoInfo)) {
            i1(html);
            if (exc == null) {
                if (P0(document.select("html").attr("class"))) {
                    ExtractException extractException = new ExtractException("cannot get download url: not-logged-in");
                    extractException.setErrorCode(100);
                    throw extractException;
                }
                throw new ExtractException("cannot parse valid video", (la2) null, 0);
            }
            throw eb2.f(exc, 0, "parse video with error");
        }
        Object obj = map.get("retry_tv_url");
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            String str2 = videoInfo.getDownloadInfoList().get(0).getPartList().get(0).getUrlList().get(0);
            if (!h08.b(str2) && !gz8.K(str2, false)) {
                throw new ExtractException("download url is unreachable");
            }
        }
        return videoInfo;
    }

    public final VideoInfo X(String str, Map map) {
        String j1 = j1(str, false);
        R(j1);
        String C2 = gz8.C("https://www.instagram.com/p/" + j1 + "/embed/", z0(str, map, true));
        X0(j1, C2);
        VideoInfo u1 = u1(str, C2);
        if (u1 == null && (u1 = c1(str, C2)) == null) {
            u1 = k1(str, C2);
        }
        if (u1 == null) {
            P(C2);
        }
        try {
            S(true);
        } catch (ExtractException unused) {
            if (u1 != null) {
                u1.setExtractType(I("status_error", u1));
            }
        }
        return u1;
    }

    public final String X0(String str, String str2) {
        for (Pattern pattern : H) {
            Matcher matcher = pattern.matcher(str2);
            if (matcher.find()) {
                String group = matcher.group(1);
                if (!h08.b(group)) {
                    this.k = new Pair(str, group);
                    return group;
                }
            }
        }
        return null;
    }

    public final VideoInfo Y(String str, Map map) {
        String j1 = j1(str, false);
        R(j1);
        S(true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("shortcode", j1);
        jSONObject.put("child_comment_count", 3);
        jSONObject.put("parent_comment_count", 40);
        jSONObject.put("parent_comment_count", 24);
        jSONObject.put("has_threaded_comments", true);
        return s1(str, gz8.C("https://www.instagram.com/graphql/query/?doc_id=8845758582119845&variables=" + zb8.o(jSONObject.toString()), z0(str, map, false)), "xdt_shortcode_media");
    }

    public final VideoInfo Z(String str, Map map) {
        String j1 = j1(str, false);
        R(j1);
        S(true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("shortcode", j1);
        return s1(str, gz8.C("https://www.instagram.com/graphql/query/?doc_id=24852649951017035&variables=" + zb8.o(jSONObject.toString()), z0(str, map, false)), "xdt_shortcode_media");
    }

    @Override // o.oi6
    public HttpRequest a(HttpRequest httpRequest) {
        httpRequest.setFollowRedirectBehavior(2);
        return httpRequest;
    }

    public final VideoInfo a0(String str, Map map) {
        ExtractException extractException;
        VideoInfo videoInfo;
        String j1 = j1(str, false);
        R(j1);
        S(true);
        String C0 = C0(str, j1, map);
        if (!h08.b(C0)) {
            List A0 = A0(str, map, false, false);
            A0.add(new HttpHeader("Content-Type", HttpConnection.FORM_URL_ENCODED));
            A0.add(new HttpHeader("x-fb-lsd", C0));
            A0.add(new HttpHeader("x-ig-app-id", "1217981644879628"));
            A0.add(new HttpHeader("x-asbd-id", "129477"));
            A0.add(new HttpHeader("sec-fetch-site", "same-origin"));
            try {
                videoInfo = s1(str, gz8.G("https://www.instagram.com/api/graphql", A0, "lsd=" + C0 + "&variables=" + zb8.o(String.format("{\"shortcode\":\"%s\",\"fetch_comment_count\":40,\"fetch_related_profile_media_count\":3,\"parent_comment_count\":24,\"child_comment_count\":3,\"fetch_like_count\":10,\"fetch_tagged_user_count\":null,\"fetch_preview_comment_count\":2,\"has_threaded_comments\":true,\"hoisted_comment_id\":null,\"hoisted_reply_id\":null}", j1)) + "&doc_id=7341532402634560"), "xdt_shortcode_media");
                extractException = null;
            } catch (ExtractException e2) {
                extractException = e2;
                videoInfo = null;
            }
            if (do8.f(videoInfo)) {
                this.j = C0;
                return videoInfo;
            }
            this.j = null;
            this.k = null;
            if (extractException != null) {
                throw extractException;
            }
            throw new ExtractException("No valid videoInfo!");
        }
        throw new ExtractException("GraphqlPostApi: lsd is empty");
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        try {
            return i0(K0(map), D0(uri), map);
        } finally {
            F.remove();
        }
    }

    public final VideoInfo b0(String str, Map map) {
        JSONArray A1 = A1(map, str);
        if (A1 != null) {
            VideoInfo v1 = v1(A1, str);
            if (do8.f(v1)) {
                return v1;
            }
            throw new ExtractException("media api parse video info fail", la2.a(str, A1.toString()));
        }
        throw new ExtractException("media api query items fail");
    }

    public final VideoInfo c0(String str, Map map) {
        String str2;
        String optString;
        String optString2;
        String optString3;
        String str3;
        Matcher matcher = A.matcher(zb8.i(str));
        if (matcher.find()) {
            str2 = matcher.group(1);
        } else {
            str2 = null;
        }
        if (!h08.b(str2)) {
            JSONObject jSONObject = new JSONObject(gz8.G("https://www.instagram.com/api/v1/clips/music/", G(str, map), String.format("audio_cluster_id=%s&original_sound_audio_asset_id=%s", str2, str2))).getJSONObject(TtmlNode.TAG_METADATA);
            JSONObject optJSONObject = jSONObject.optJSONObject("original_sound_info");
            if (optJSONObject != null) {
                str3 = optJSONObject.getString("progressive_download_url");
                optString = optJSONObject.optString("original_audio_title") + "_" + optJSONObject.optString("audio_asset_id");
                optString2 = ss3.o(optJSONObject, "ig_artist", "username");
                optString3 = ss3.o(optJSONObject, "ig_artist", "profile_pic_url");
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("music_info").getJSONObject("music_asset_info");
                String string = jSONObject2.getString("progressive_download_url");
                optString = jSONObject2.optString("title");
                optString2 = jSONObject2.optString("display_artist");
                optString3 = jSONObject2.optString("cover_artwork_thumbnail_uri");
                str3 = string;
            }
            VideoInfo videoInfo = new VideoInfo();
            DownloadInfo g2 = tq1.g(str3, str);
            g2.setTag(InstagramCodec.INS_M4A.getTag());
            videoInfo.setDownloadInfoList(Collections.singletonList(g2));
            videoInfo.setTitle(optString);
            videoInfo.setArtist(optString2);
            videoInfo.setAvatar(optString3);
            videoInfo.setExtractType("reels_audio");
            return videoInfo;
        }
        throw new ExtractException(15, "no audio id");
    }

    public final VideoInfo c1(String str, String str2) {
        Elements elementsByClass;
        Elements elementsByClass2 = Jsoup.parse(str2, str).getElementsByClass("Embed");
        if (elementsByClass2 != null && !elementsByClass2.isEmpty()) {
            Element element = elementsByClass2.get(0);
            if ("GraphImage".equals(element.attr("data-media-type")) && (elementsByClass = element.getElementsByClass("EmbeddedMediaImage")) != null && !elementsByClass.isEmpty()) {
                String attr = elementsByClass.get(0).attr("src");
                if (!h08.b(attr)) {
                    VideoInfo M = M(str, attr, "embed_image");
                    M.setArtist(uw3.i(element, ".UsernameText"));
                    Element g2 = uw3.g(element, ".Avatar", ".CollabAvatar");
                    if (g2 != null) {
                        M.setAvatar(uw3.e(g2, "img", "src"));
                    }
                    return M;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final VideoInfo d0(String str, Map map) {
        String str2;
        JSONObject jSONObject;
        if (C.matcher(URI.create(str).getPath()).matches()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpHeader("sec-fetch-site", "same-origin"));
            arrayList.add(new HttpHeader("sec-fetch-mode", "navigate"));
            arrayList.add(new HttpHeader("sec-fetch-dest", "document"));
            Matcher matcher = y.matcher(gz8.C(str, arrayList));
            if (matcher.find()) {
                str2 = matcher.group(1);
            } else {
                str2 = null;
            }
            if (!h08.b(str2)) {
                new JSONObject().put("id", str2);
                String str3 = "https://www.instagram.com/graphql/query/?doc_id=9418111908221703&variables=" + zb8.o(jSONObject.toString());
                String C2 = gz8.C(str3, G(str3, map));
                if (!h08.b(C2)) {
                    JSONObject l2 = ss3.l(new JSONObject(C2), "data", "fetch__XDTUserDict");
                    if (l2 != null) {
                        String q2 = ss3.q(l2, "profile_pic_url_hd", "profile_pic_url");
                        if (!h08.b(q2)) {
                            VideoInfo M = M(str, q2, "");
                            String optString = l2.optString("username");
                            if (!h08.b(optString)) {
                                M.setTitle(optString);
                            }
                            if (do8.f(M)) {
                                return M;
                            }
                        } else {
                            throw new ExtractException(9, "imageUrl is empty ");
                        }
                    } else {
                        throw new ExtractException(9, "fetch__XDTUserDict is null");
                    }
                } else {
                    throw new ExtractException(14, "profileJson is empty");
                }
            } else {
                throw new ExtractException(14, "profile id not found");
            }
        }
        throw new ExtractException(6, "profile not found");
    }

    public final VideoInfo e0(String str, Map map) {
        String str2;
        if (str.contains("instagram.com/p/")) {
            str2 = str.replace("instagram.com/p/", "instagram.com/tv/");
        } else {
            str2 = null;
        }
        if (str.contains("instagram.com/reel/")) {
            str2 = str.replace("instagram.com/reel/", "instagram.com/tv/");
        }
        if (h08.b(str2)) {
            return null;
        }
        URI create = URI.create(str2);
        HashMap hashMap = new HashMap(map);
        hashMap.remove(SiteExtractLog.INFO_COOKIE);
        hashMap.put("retry_tv_url", Boolean.TRUE);
        return h0(create, hashMap);
    }

    @Override // com.snaptube.video.videoextractor.impl.a
    public String f() {
        return "(?:cdninstagram|help.instagram).com";
    }

    public final VideoInfo f0(String str, Map map) {
        if (this.i == null) {
            this.i = new br6();
        }
        return this.i.d(new PageContext(str, map));
    }

    public final VideoInfo g0(String str, Map map) {
        String H0 = H0(str);
        T(H0);
        return w1(str, G1(str, map, H0), H0);
    }

    public final String g1(Document document) {
        Matcher matcher = w.matcher(document.select("head>meta[property=al:ios:url").attr("content"));
        if (matcher.find()) {
            return matcher.group(1);
        }
        Matcher matcher2 = x.matcher(document.html());
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return "";
    }

    public final VideoInfo h0(URI uri, Map map) {
        return super.b(uri, map);
    }

    public final OfficialStatus h1(JSONObject jSONObject) {
        String optString = jSONObject.optString("status");
        String optString2 = jSONObject.optString("title");
        String optString3 = jSONObject.optString(PubnativeAsset.DESCRIPTION);
        String optString4 = jSONObject.optString("message");
        if (h08.b(optString2) && h08.b(optString3) && h08.b(optString4)) {
            return null;
        }
        OfficialStatus b2 = OfficialStatus.b(oq7.a(RequestTimeModel.DELIMITER, optString, optString2), oq7.a(RequestTimeModel.DELIMITER, optString3, optString4));
        kn8.j().e().g(b2);
        return b2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:14|15|(13:37|38|(2:40|(2:42|(1:44)))|45|18|(2:20|(1:22)(1:23))|(1:25)|26|27|(1:29)(1:33)|30|31|32)|17|18|(0)|(0)|26|27|(0)(0)|30|31|32) */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:14:0x0067, B:16:0x006f, B:18:0x0077, B:25:0x008c, B:27:0x0095, B:29:0x009b, B:30:0x00a3, B:32:0x00b4), top: B:63:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:14:0x0067, B:16:0x006f, B:18:0x0077, B:25:0x008c, B:27:0x0095, B:29:0x009b, B:30:0x00a3, B:32:0x00b4), top: B:63:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd A[Catch: Exception -> 0x00d4, TryCatch #4 {Exception -> 0x00d4, blocks: (B:33:0x00b8, B:35:0x00cd, B:38:0x00d8), top: B:69:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe A[Catch: Exception -> 0x010b, TryCatch #3 {Exception -> 0x010b, blocks: (B:40:0x00e9, B:42:0x00fe, B:43:0x0102), top: B:67:0x00e9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.video.videoextractor.model.VideoInfo i0(com.snaptube.video.videoextractor.impl.i.c r26, java.net.URI r27, java.util.Map r28) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.video.videoextractor.impl.i.i0(com.snaptube.video.videoextractor.impl.i$c, java.net.URI, java.util.Map):com.snaptube.video.videoextractor.model.VideoInfo");
    }

    public final void i1(String str) {
        if (h08.b(str)) {
            return;
        }
        Matcher matcher = Pattern.compile("xdt_async_get_ruling_for_media_content_logged_out(?:_v\\d+)?\":(\\{[^}]+\\})").matcher(str);
        if (matcher.find()) {
            h1(new JSONObject(matcher.group(1)));
        }
    }

    public final VideoInfo j0(String str, String str2) {
        hn3 hn3Var = new hn3(str, str2);
        if (!hn3Var.l()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(hn3Var.h());
            jSONObject.put("reel_ids", jSONArray);
            jSONObject.put("precomposed_overlay", false);
            VideoInfo x1 = x1(new JSONObject(gz8.C("https://www.instagram.com/graphql/query/?query_hash=303a4ae99711322310f25250d988f3b7&variables=" + zb8.o(jSONObject.toString()), hn3Var.b())).getJSONObject("data").getJSONArray("reels_media").getJSONObject(0).getJSONArray("items"), str, hn3Var.f());
            if (x1 != null) {
                x1.setExtractType("graphql_api");
            }
            return x1;
        }
        throw new ExtractException("GraphqlApi can not support highlight!", (la2) null, 15);
    }

    public final VideoInfo k0(URI uri, Map map, String str) {
        String uri2 = uri.toString();
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1533936894:
                if (str.equals("extract_web_retry_tv")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1233835179:
                if (str.equals("extract_graphql_api_v2")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1214031680:
                if (str.equals("extract_clips_user_api")) {
                    c2 = 2;
                    break;
                }
                break;
            case -938981079:
                if (str.equals("extract_snaptik_api")) {
                    c2 = 3;
                    break;
                }
                break;
            case -748130047:
                if (str.equals("extract_media_api")) {
                    c2 = 4;
                    break;
                }
                break;
            case -514736753:
                if (str.equals("extract_graphql_post_api")) {
                    c2 = 5;
                    break;
                }
                break;
            case -435384466:
                if (str.equals("extract_user_profile_info_by_name")) {
                    c2 = 6;
                    break;
                }
                break;
            case -276451630:
                if (str.equals("extract_extra")) {
                    c2 = 7;
                    break;
                }
                break;
            case 500104894:
                if (str.equals("extract_user_profile_info_by_id")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 594974704:
                if (str.equals("extract_web_embed")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 828359174:
                if (str.equals("extract_graphql_api")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1354404764:
                if (str.equals("extract_user_profile_card")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1796531906:
                if (str.equals("extract_music_api")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1811447721:
                if (str.equals("extract_path_match")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1823190678:
                if (str.equals("extract_web")) {
                    c2 = 14;
                    break;
                }
                break;
            case 2041709591:
                if (str.equals("extract_save_insta")) {
                    c2 = 15;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return e0(uri2, map);
            case 1:
                return Z(uri2, map);
            case 2:
                return V(uri2, map);
            case 3:
                return k47.c().a(new PageContext(uri2, map), 1);
            case 4:
                return b0(uri2, map);
            case 5:
                return a0(uri2, map);
            case 6:
                return g0(uri2, map);
            case 7:
                return ju3.a(map);
            case '\b':
                return n0(uri2, map);
            case '\t':
                return X(uri2, map);
            case '\n':
                return Y(uri2, map);
            case 11:
                return d0(uri2, map);
            case '\f':
                return c0(uri2, map);
            case '\r':
                return o0(uri2, map);
            case 14:
                return h0(uri, map);
            case 15:
                return f0(uri2, map);
            default:
                return null;
        }
    }

    public final String l0(String str) {
        if (!h08.b(str)) {
            String F0 = F0(str);
            if (!h08.b(F0)) {
                return F0;
            }
        }
        return t51.c(gz8.x("https://www.instagram.com", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36").e(), "csrftoken");
    }

    public final VideoInfo m0(String str, String str2, String str3, Map map) {
        if (!h08.b(str2)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str2);
            jSONObject.put("first", 12);
            String C2 = gz8.C("https://www.instagram.com/graphql/query/?doc_id=17991233890457762&variables=" + zb8.o(jSONObject.toString()), z0(str, map, false));
            if (!h08.b(str3)) {
                str2 = str3;
            }
            return w1(str, C2, str2);
        }
        return null;
    }

    public final VideoInfo n0(String str, Map map) {
        String H0 = H0(str);
        T(H0);
        String I1 = I1(H0, map);
        if (!h08.b(I1)) {
            g G0 = G0(I1, map);
            if (G0 != null && !h08.b(G0.a)) {
                VideoInfo m0 = m0(str, G0.a, H0, map);
                if (m0 != null && h08.b(m0.getThumbnail())) {
                    m0.setThumbnail(G0.d);
                }
                return m0;
            }
            throw new ExtractException("Get user from shortcode failed!");
        }
        throw new ExtractException("Google search: no post found!");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        try {
            return W(document, map);
        } catch (ExtractException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new ExtractException(e3.getClass().getSimpleName(), e3);
        }
    }

    public final VideoInfo o0(String str, Map map) {
        String i = zb8.i(str);
        ArrayList<fn3> arrayList = new ArrayList();
        arrayList.add(new e(map));
        arrayList.add(new d(str, map));
        if (eb2.b(map, "enable_story_api") && !N0(map)) {
            arrayList.add(new b(map, str));
        }
        arrayList.add(new f(map));
        Exception exc = null;
        for (fn3 fn3Var : arrayList) {
            if (fn3Var.b(i)) {
                try {
                    return fn3Var.a(i);
                } catch (Exception e2) {
                    if (exc == null) {
                        exc = e2;
                    }
                }
            }
        }
        if (exc == null) {
            if (!R0(i)) {
                return null;
            }
            throw new ExtractException(101, "story extract need login");
        }
        throw ja2.c(exc, 0, str, null);
    }

    public final void p0(Document document, VideoInfo videoInfo) {
        int lastIndexOf;
        if (videoInfo != null && oq7.j(videoInfo.getTitle())) {
            videoInfo.setTitle(uw3.h(document, "head>title"));
            if (!oq7.j(videoInfo.getTitle())) {
                return;
            }
            String j1 = j1(document.baseUri(), false);
            if (!oq7.j(j1)) {
                String title = videoInfo.getTitle();
                if (oq7.i(title) && (lastIndexOf = title.lastIndexOf(8226)) > 0) {
                    title = title.substring(0, lastIndexOf).trim();
                }
                videoInfo.setTitle(title + "_" + j1);
            }
        }
    }

    @Override // o.kc7
    public void r(List list) {
        gz8.b(list);
    }

    public final VideoInfo s1(String str, String str2, String str3) {
        if (!h08.b(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (!jSONObject.optBoolean("require_login")) {
                    JSONObject optJSONObject = jSONObject.getJSONObject("data").optJSONObject(str3);
                    if (optJSONObject == null) {
                        ((c) F.get()).a = 1;
                        throw H("Value is null for " + str3, null, str2, 100);
                    }
                    return y1(optJSONObject, str);
                }
                throw new ExtractException(str2, (la2) null, 101);
            } catch (JSONException e2) {
                throw H("Parse json failed!", e2, str2, 6);
            }
        }
        throw new ExtractException("data is empty", (la2) null, 9);
    }

    @Override // o.kc7
    public void t(VideoInfo videoInfo) {
        for (int i = 0; i < videoInfo.getDownloadInfoList().size(); i++) {
            DownloadInfo downloadInfo = videoInfo.getDownloadInfoList().get(i);
            if (!xn3.d(downloadInfo.getTag())) {
                downloadInfo.setTag(tq1.m(downloadInfo, i));
            }
        }
    }

    public final VideoInfo t1(Document document) {
        VideoInfo videoInfo = new VideoInfo();
        do8.c(document, videoInfo);
        String attr = document.select("head>meta[property=og:video:secure_url]").attr("content");
        if (oq7.j(attr)) {
            attr = document.select("head>meta[property=og:video]").attr("content");
        }
        if (!oq7.j(attr)) {
            p0(document, videoInfo);
            K1(document, videoInfo, attr);
        }
        return videoInfo;
    }

    public final VideoInfo u1(String str, String str2) {
        JSONObject T0 = T0(str2);
        if (T0 == null) {
            T0 = b1(str2);
        }
        if (T0 != null) {
            return y1(T0.getJSONObject("shortcode_media"), str);
        }
        return null;
    }

    public final int w0(OfficialStatus officialStatus) {
        if (!h08.a(officialStatus.d(), "fail")) {
            if (h08.b(officialStatus.c()) || !officialStatus.c().contains("Media cannot be found")) {
                return 0;
            }
            return 12;
        }
        return 12;
    }

    public final VideoInfo w1(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject(str2).getJSONObject("data").getJSONObject("user");
            JSONArray jSONArray = jSONObject.getJSONObject("edge_owner_to_timeline_media").getJSONArray("edges");
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < jSONArray.length(); i++) {
                linkedList.addAll(Z0(jSONArray.getJSONObject(i).getJSONObject("node"), str));
            }
            String p1 = p1(jSONObject);
            if (linkedList.isEmpty()) {
                if (!h08.b(p1)) {
                    linkedList.add(K(p1, str));
                } else {
                    throw new ExtractException("Get profile failed: no media found!");
                }
            }
            VideoInfo videoInfo = new VideoInfo();
            Pair U = U(linkedList);
            videoInfo.setDownloadInfoList((List) U.b);
            videoInfo.setMultiMedia(((Boolean) U.a).booleanValue());
            videoInfo.setTitle(o1(jSONObject, str3));
            videoInfo.setArtist(str3);
            videoInfo.setThumbnail(p1);
            videoInfo.setAvatar(p1);
            return videoInfo;
        } catch (JSONException e2) {
            throw H("Parse profile failed!", e2, str2, 6);
        }
    }

    @Override // o.kc7
    public String x() {
        return "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    }

    public final int x0(Exception exc, boolean z2) {
        int i;
        OfficialStatus c2 = kn8.j().e().c();
        if (c2 != null) {
            i = w0(c2);
        } else {
            i = 0;
        }
        if (i != 0) {
            return i;
        }
        if (z2) {
            return 101;
        }
        if (xn3.e(ia2.a())) {
            return 105;
        }
        if (!(exc instanceof ExtractException)) {
            return 0;
        }
        return ((ExtractException) exc).getErrorCode();
    }

    public final List z0(String str, Map map, boolean z2) {
        return A0(str, map, z2, true);
    }

    public final VideoInfo z1(Document document, String str, String str2) {
        str2.hashCode();
        if (!str2.equals("parse_document")) {
            return null;
        }
        return t1(document);
    }

    public i(boolean z2) {
        super("instagram.com", N(z2));
        this.j = null;
        this.k = null;
        this.h = z2;
        k("instagram");
    }

    public i(String str, String... strArr) {
        super(str, strArr);
        this.h = false;
        this.j = null;
        this.k = null;
    }
}
