package o;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.wandoujia.m3u8download.model.MasterPlaylist;
import com.wandoujia.m3u8download.model.VariantStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class hb1 extends ad7 {
    public static final String[][] h = {new String[]{"stream_audio_url", MimeTypes.BASE_TYPE_AUDIO, "100000", MBridgeConstans.ENDCARD_URL_TYPE_PL}, new String[]{"1080", "1080P HD", "770000", "16"}, new String[]{"720", "720P HD", "270000", "15"}, new String[]{"480", "480P", "110000", "14"}, new String[]{"380", "380P", "57000", "13"}, new String[]{"288", "288P", "56000", "12"}, new String[]{"240", "240P", "31000", "11"}, new String[]{"184", "184P", "33000", "10"}, new String[]{"144", "144P", "13400", DbParams.GZIP_DATA_ENCRYPT}, new String[]{"112", "112P", "11400", "8"}};
    public static final Pattern i = Pattern.compile("__PLAYER_CONFIG__\\s*=\\s*(\\{.+?\\});");
    public static final Pattern j = Pattern.compile("dailymotion\\.com(?:/\\w+)?/video/([\\w\\d_-]+)");

    public hb1() {
        super(null, new String[]{"www\\.dailymotion\\.com"}, new String[]{"(?:/\\w+)?/video/[^/]+"});
    }

    public final String b(String str) {
        Matcher matcher = j.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new ExtractException(6, "extract video id failed. " + str);
    }

    public List c(List list) {
        if (list == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format = (Format) it2.next();
            if (!hashSet.contains(format.getAlias())) {
                arrayList.add(format);
                hashSet.add(format.getAlias());
            }
        }
        return arrayList;
    }

    public final Map d(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
        hashMap.put("User-Agent", arrayList);
        try {
            str2 = CookieManager.getInstance().getCookie(str);
        } catch (Throwable unused) {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str2);
            hashMap.put(HttpHeader.KEY_COOKIE, arrayList2);
        }
        return hashMap;
    }

    public final void e(String str, String str2, List list) {
        MasterPlaylist d;
        String name;
        String name2;
        int bandwidth;
        try {
            String A = gz8.A(str2);
            if (hw5.c(A) && (d = hw5.d(A)) != null && d.getVariantStreams() != null && !d.getVariantStreams().isEmpty()) {
                for (VariantStream variantStream : d.getVariantStreams()) {
                    String resolution = variantStream.getResolution();
                    String str3 = "";
                    if (!TextUtils.isEmpty(resolution)) {
                        str3 = resolution.split(SnapAdConstants.KEY_X)[1];
                    }
                    String[] k = k(str3);
                    if (k != null || !TextUtils.isEmpty(variantStream.getName())) {
                        Format format = new Format();
                        format.setExt(CampaignEx.JSON_KEY_ST_TS);
                        format.setDownloadUrl(d.getResUrl(variantStream.getUri()));
                        format.setHeaders(d(str2));
                        if (k != null) {
                            name = k[0];
                        } else {
                            name = variantStream.getName();
                        }
                        format.setTag(name);
                        format.setMime(str);
                        if (k != null) {
                            name2 = k[1];
                        } else {
                            name2 = variantStream.getName();
                        }
                        format.setAlias(name2);
                        if (k != null) {
                            bandwidth = Integer.parseInt(k[3]);
                        } else {
                            bandwidth = variantStream.getBandwidth();
                        }
                        format.setQuality(bandwidth);
                        list.add(format);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        SiteExtractLog siteExtractLog = new SiteExtractLog();
        try {
            ExtractResult extractResult = new ExtractResult();
            extractResult.r(pageContext);
            extractResult.u(j(pageContext, siteExtractLog));
            return extractResult;
        } catch (Exception e) {
            siteExtractLog.setExtractInfo(pageContext.j(), 0, e.getMessage(), e.toString());
            if (!(e instanceof IOException)) {
                if (!(e instanceof JSONException)) {
                    if (e instanceof ExtractException) {
                        ExtractException extractException = (ExtractException) e;
                        siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_CODE, Integer.valueOf(extractException.getErrorCode()));
                        extractException.setSiteExtractLog(siteExtractLog);
                        throw e;
                    }
                    throw new ExtractException(0, e, siteExtractLog);
                }
                siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_CODE, 6);
                throw new ExtractException(6, e, siteExtractLog);
            }
            throw new ExtractException(14, e);
        }
    }

    public final String f(String str) {
        Matcher matcher = i.matcher(str);
        if (matcher.find()) {
            JSONObject jSONObject = new JSONObject(matcher.group(1)).getJSONObject("context");
            String string = jSONObject.getString("metadata_template_url");
            if (TextUtils.isEmpty(string)) {
                return jSONObject.getString("metadata_template_url1");
            }
            return string;
        }
        throw new ExtractException(6, "player config not matched");
    }

    public final String g(JSONObject jSONObject) {
        Iterator<String> keys;
        String str = null;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("posters");
            if (jSONObject2 == null) {
                keys = null;
            } else {
                keys = jSONObject2.keys();
            }
            if (keys != null) {
                while (keys.hasNext()) {
                    String next = keys.next();
                    str = jSONObject2.getString(next);
                    if (!next.equals("360")) {
                        if (next.equals("480")) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return str;
    }

    public final List h(JSONObject jSONObject, long j2) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONArray jSONArray = jSONObject.getJSONArray(next);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 < jSONArray.length()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    String string = jSONObject2.getString("type");
                    if (TextUtils.equals(MimeTypes.VIDEO_MP4, string) || TextUtils.equals(MimeTypes.APPLICATION_M3U8, string)) {
                        String string2 = jSONObject2.getString("url");
                        if (ag4.l(string2)) {
                            if (ax5.c(ax5.a()) >= 4860000) {
                                e(string, string2, arrayList);
                            }
                        } else {
                            String[] k = k(next);
                            Format format = new Format();
                            format.setTag(next);
                            format.setExt(DownloadInfo.EXT_MP4);
                            format.setDownloadUrl(string2);
                            format.setHeaders(d(string2));
                            if (k != null) {
                                next = k[1];
                            }
                            format.setAlias(next);
                            if (k != null) {
                                i2 = Integer.parseInt(k[3]);
                            }
                            format.setQuality(i2);
                            arrayList.add(format);
                        }
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0016 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.extractor.pluginlib.models.VideoInfo i(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            java.lang.String r5 = r4.f(r5)     // Catch: org.json.JSONException -> L5 com.snaptube.extractor.pluginlib.common.ExtractException -> La
            goto Lf
        L5:
            r5 = move-exception
            r5.printStackTrace()
            goto Le
        La:
            r5 = move-exception
            r5.printStackTrace()
        Le:
            r5 = 0
        Lf:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r1 = 6
            if (r0 == 0) goto L46
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.UnsupportedEncodingException -> L3b
            r5.<init>()     // Catch: java.io.UnsupportedEncodingException -> L3b
            java.lang.String r0 = "https://www.dailymotion.com/player/metadata/video/"
            r5.append(r0)     // Catch: java.io.UnsupportedEncodingException -> L3b
            r5.append(r7)     // Catch: java.io.UnsupportedEncodingException -> L3b
            java.lang.String r7 = "?embedder="
            r5.append(r7)     // Catch: java.io.UnsupportedEncodingException -> L3b
            java.lang.String r7 = "UTF-8"
            java.lang.String r6 = java.net.URLEncoder.encode(r6, r7)     // Catch: java.io.UnsupportedEncodingException -> L3b
            r5.append(r6)     // Catch: java.io.UnsupportedEncodingException -> L3b
            java.lang.String r6 = "&integration=inline&GK_PV5_NEON=1"
            r5.append(r6)     // Catch: java.io.UnsupportedEncodingException -> L3b
            java.lang.String r5 = r5.toString()     // Catch: java.io.UnsupportedEncodingException -> L3b
            goto L4c
        L3b:
            r5 = move-exception
            com.snaptube.extractor.pluginlib.common.ExtractException r6 = new com.snaptube.extractor.pluginlib.common.ExtractException
            java.lang.String r5 = r5.getMessage()
            r6.<init>(r1, r5)
            throw r6
        L46:
            java.lang.String r6 = ":videoId"
            java.lang.String r5 = r5.replace(r6, r7)
        L4c:
            org.json.JSONObject r6 = new org.json.JSONObject
            java.lang.String r5 = o.gz8.A(r5)
            r6.<init>(r5)
            java.lang.String r5 = "error"
            org.json.JSONObject r5 = r6.optJSONObject(r5)
            java.lang.String r7 = "title"
            if (r5 != 0) goto Lb8
            java.lang.String r5 = "mode"
            java.lang.String r5 = r6.getString(r5)
            java.lang.String r0 = "live"
            boolean r5 = r0.equalsIgnoreCase(r5)
            if (r5 != 0) goto Lae
            java.lang.String r5 = "duration"
            long r2 = r6.getLong(r5)
            java.lang.String r5 = "qualities"
            org.json.JSONObject r5 = r6.getJSONObject(r5)
            java.util.List r5 = r4.h(r5, r2)
            if (r5 == 0) goto La6
            int r0 = r5.size()
            if (r0 <= 0) goto La6
            java.util.List r5 = r4.c(r5)
            com.snaptube.extractor.pluginlib.models.VideoInfo r0 = new com.snaptube.extractor.pluginlib.models.VideoInfo
            r0.<init>()
            r0.setFormats(r5)
            r0.sortFormatsByOrder()
            java.lang.String r5 = r4.g(r6)
            r0.setThumbnailUrl(r5)
            r0.setDurationInSecond(r2)
            java.lang.String r5 = r6.getString(r7)
            r0.setTitle(r5)
            return r0
        La6:
            com.snaptube.extractor.pluginlib.common.ExtractException r5 = new com.snaptube.extractor.pluginlib.common.ExtractException
            java.lang.String r6 = "formats is empty"
            r5.<init>(r1, r6)
            throw r5
        Lae:
            com.snaptube.extractor.pluginlib.common.ExtractException r5 = new com.snaptube.extractor.pluginlib.common.ExtractException
            r6 = 17
            java.lang.String r7 = "no support live stream"
            r5.<init>(r6, r7)
            throw r5
        Lb8:
            java.lang.String r5 = r5.optString(r7)
            com.snaptube.extractor.pluginlib.common.ExtractException r6 = new com.snaptube.extractor.pluginlib.common.ExtractException
            r7 = 8
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hb1.i(java.lang.String, java.lang.String, java.lang.String):com.snaptube.extractor.pluginlib.models.VideoInfo");
    }

    public final VideoInfo j(PageContext pageContext, SiteExtractLog siteExtractLog) {
        String g = p73.g(pageContext, "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", siteExtractLog);
        siteExtractLog.putInfo("body", g);
        if (!TextUtils.isEmpty(g)) {
            return i(g, pageContext.j(), b(pageContext.j()));
        }
        throw new ExtractException(5, "html is empty", siteExtractLog);
    }

    public final String[] k(String str) {
        String[][] strArr;
        for (String[] strArr2 : h) {
            if (strArr2[0].equals(str)) {
                return strArr2;
            }
        }
        return null;
    }
}
