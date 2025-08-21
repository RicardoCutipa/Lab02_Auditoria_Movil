package com.snaptube.video.videoextractor.impl;

import com.google.android.exoplayer2.offline.DownloadRequest;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.SoundCloudVideoExtractor;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.bg4;
import o.do8;
import o.gz8;
import o.h08;
import o.j73;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class SoundCloudVideoExtractor extends a {
    public static String g;
    public static List h = Arrays.asList(DownloadInfo.EXT_MP4, "m4a", "m4p", "m4b", "m4r", "m4r", "aac", "flv", "f4v", "f4a", "f4b", "webm", "ogg", "ogv", "oga", "ogx", "spx", "opus", "mkv", "mka", "mk3d", "avi", "divx", "mov", "asf", "wmv", "wma", "3gp", "3g2", "mp3", "flac", "ape", "wav", "f4f", "f4m", "m3u8", "smil");
    public static HashMap i = new HashMap<String, String>() { // from class: com.snaptube.video.videoextractor.impl.SoundCloudVideoExtractor.1
        {
            put("3gpp", "3gp");
            put("smptett+xml", TtmlNode.TAG_TT);
            put("ttaf+xml", "dfxp");
            put("x-flv", "flv");
            put("x-mp4-fragmented", DownloadInfo.EXT_MP4);
            put("x-ms-sami", "sami");
            put("x-ms-wmv", "wmv");
            put("mpegurl", "m3u8");
            put("vnd.apple.mpegurl", "m3u8");
            put("dash+xml", "mpd");
            put("f4m+xml", "f4m");
            put("hds+xml", "f4m");
            put("vnd.ms-sstr+xml", "ism");
            put("quicktime", "mov");
            put("x-wav", "wav");
        }
    };
    public static final Pattern j = Pattern.compile("<script[^>]+src=\"([^\"]+)\"");
    public static final Pattern k = Pattern.compile("client_id\\s*:\\s*\"([0-9a-zA-Z]{32})\"");
    public static final Pattern l = Pattern.compile("(?<=(?:com/tracks/))(\\d+)(?=(?:/\\?))");
    public static final Pattern m = Pattern.compile("soundcloud\\.com/(?<!stations/track)([\\w\\d-]+)?/((?!(?:tracks|albums|sets(?:/.+?)?|reposts|likes|spotlight)/?(?:$|[?#]))([\\w\\d-]+))?");
    public static final Pattern n = Pattern.compile("^(https|rt(m(pt[es]|fp)|sp[su])|mms|ftps)://.*$");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f491o = Pattern.compile("\\.(\\d+)\\.([0-9a-z]{3,4})(?=[/?])");
    public static final Pattern p = Pattern.compile("/(preview|playlist)/0/30/");

    public SoundCloudVideoExtractor() {
        super("(?:(www\\.|[m|on]\\.)?)soundcloud\\.com", "(?:(?:/(?!stations/track)([\\w\\d-]+)/(?!(?:tracks|albums|sets(?:/.+?)?|reposts|likes|spotlight)/?(?:$|[?#]))([\\w\\d-]+)/?([^?]+?)?(?:[?].*)?$)|(?:api(?:-v2)?\\.soundcloud\\.com/tracks/(\\d+)(?:/?\\?secret_token=([^&]+))?))", "^/(?!download$|search$|discover$)\\w+(\\/)?(\\?[\\w=&-]+)?$");
    }

    private boolean s(String str) {
        if (h08.b(str)) {
            return false;
        }
        return Pattern.compile("^/(?!download$|search$|discover$)\\w+(\\/)?(\\?[\\w=&-]+)?$").matcher(str).find();
    }

    public static /* synthetic */ int t(HashMap hashMap) {
        return Integer.parseInt((String) hashMap.get("abr"));
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        String str;
        try {
            String uri2 = uri.toString();
            String y = y(uri);
            if (!h08.b(y)) {
                uri2 = y;
            }
            int i2 = 0;
            while (true) {
                if (i2 < 2) {
                    try {
                        j73 n2 = n(q(uri2, p(map)), map);
                        if (n2 == null) {
                            continue;
                        } else {
                            if (i2 == 0) {
                                if (n2.h() != 401) {
                                }
                                z(map);
                            }
                            if (n2.h() != 403) {
                                str = n2.j();
                                break;
                            }
                            z(map);
                        }
                    } catch (IOException e) {
                        String message = e.getMessage();
                        if (i2 == 0 && !h08.b(message) && (message.contains("401") || message.contains("403"))) {
                            z(map);
                        } else {
                            throw e;
                        }
                    }
                    i2++;
                } else {
                    str = null;
                    break;
                }
            }
            if (!h08.b(str)) {
                VideoInfo o2 = o(g, new JSONObject(str), map);
                if (do8.f(o2)) {
                    return o2;
                }
                throw new ExtractException(0, "videoInfo is Null");
            }
            throw new ExtractException(6, "jsonStr is null,clientId =" + g);
        } catch (Exception e2) {
            if (!(e2 instanceof IOException)) {
                if (!(e2 instanceof JSONException)) {
                    if (e2 instanceof ExtractException) {
                        throw ((ExtractException) e2);
                    }
                    throw new ExtractException(0, e2.getMessage());
                }
                throw new ExtractException(6, e2.getMessage());
            }
            throw new ExtractException(14, e2.getMessage());
        }
    }

    public final void m(String str, HashMap hashMap, String str2, Boolean bool) {
        boolean z;
        String str3;
        Matcher matcher = f491o.matcher(str);
        while (true) {
            z = true;
            if (!matcher.find()) {
                break;
            }
            hashMap.put("abr", matcher.group(1));
        }
        ArrayList arrayList = new ArrayList();
        if (!h08.b(str2)) {
            arrayList.add(str2);
        }
        String str4 = (String) hashMap.get(Format.Fields.EXT);
        if (!h08.b(str4) && "aac".equals(str4)) {
            hashMap.put("abr", "256");
        }
        if (!h08.b(str4)) {
            arrayList.add(str4);
        }
        String str5 = (String) hashMap.get("abr");
        if (!h08.b(str5)) {
            arrayList.add(str5);
        }
        int i2 = 0;
        if (!r(hashMap) && !bool.booleanValue()) {
            z = false;
        }
        if (z) {
            arrayList.add(SnaptubeNetworkAdapter.PREVIEW_MODE);
        }
        if (DownloadRequest.TYPE_HLS.equals(str2)) {
            if ("aac".equals(str4)) {
                str3 = "m3u8";
            } else {
                str3 = "m3u8_native";
            }
        } else {
            str3 = "http";
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (i3 > 0) {
                sb.append("_");
                sb.append((String) arrayList.get(i3));
            } else {
                sb.append((String) arrayList.get(i3));
            }
        }
        hashMap.put("format_id", sb.toString());
        hashMap.put("protocol", str3);
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            i2 = -10;
        }
        sb2.append(i2);
        sb2.append("");
        hashMap.put("preference", sb2.toString());
    }

    public final j73 n(String str, Map map) {
        String str2;
        Map j2 = gz8.j(map);
        if (map != null) {
            str2 = (String) map.get("User-Agent");
        } else {
            str2 = null;
        }
        if (h08.b(str2)) {
            str2 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
        }
        return gz8.z(str, gz8.t(str, str2), j2);
    }

    public final VideoInfo o(String str, JSONObject jSONObject, Map map) {
        String string = jSONObject.getString("title");
        String v = v(jSONObject);
        ArrayList w = w(x(jSONObject, str, map));
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(string);
        videoInfo.setDownloadInfoList(w);
        videoInfo.setThumbnail(v);
        videoInfo.setDuration((int) (jSONObject.getLong(IntentUtil.DURATION) / 1000));
        return videoInfo;
    }

    public final String p(Map map) {
        if (!h08.b(g)) {
            return g;
        }
        z(map);
        return g;
    }

    public final String q(String str, String str2) {
        Matcher matcher;
        String str3 = "";
        try {
            if (l.matcher(str).find()) {
                String str4 = "https://api-v2.soundcloud.com/tracks/" + matcher.group(0);
                if (h08.b(str4)) {
                    new URL(str).getPath();
                }
                return str4;
            }
            Matcher matcher2 = m.matcher(str);
            if (matcher2.find()) {
                str3 = matcher2.group(1) + "/" + matcher2.group(2);
            }
            String str5 = "https://soundcloud.com/" + str3;
            return "https://api-v2.soundcloud.com/resolve?url=" + zb8.o(str5) + "&client_id=" + str2;
        } finally {
            if (h08.b("")) {
                new URL(str).getPath();
            }
        }
    }

    public final boolean r(HashMap hashMap) {
        return p.matcher((CharSequence) hashMap.get("url")).matches();
    }

    public final String u(String str) {
        String str2 = "";
        if (h08.b(str)) {
            return "";
        }
        HashMap hashMap = new HashMap();
        hashMap.put(MimeTypes.AUDIO_MP4, "m4a");
        hashMap.put(MimeTypes.AUDIO_MPEG, "mp3");
        if (!h08.b((CharSequence) hashMap.get(str))) {
            return str;
        }
        String[] split = str.split("/");
        if (split != null && split.length > 0) {
            str2 = split[split.length - 1].split(";")[0].trim().toLowerCase();
        }
        String str3 = (String) i.get(str2);
        if (!h08.b(str3)) {
            return str3;
        }
        return str2;
    }

    public final String v(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("user");
        String string = jSONObject.getString("artwork_url");
        if (h08.b(string)) {
            return optJSONObject.getString("avatar_url");
        }
        return string;
    }

    public final ArrayList w(ArrayList arrayList) {
        Comparator comparingInt;
        comparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: o.ai7
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                int t;
                t = SoundCloudVideoExtractor.t((HashMap) obj);
                return t;
            }
        });
        arrayList.sort(comparingInt);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            HashMap hashMap = (HashMap) it2.next();
            String str = (String) hashMap.get("url");
            String str2 = (String) hashMap.get(Format.Fields.EXT);
            if (bg4.d(str) && !"opus".equals(str2)) {
                String str3 = (String) hashMap.get("abr");
                DownloadInfo downloadInfo = new DownloadInfo();
                downloadInfo.setFormatExt(str2);
                downloadInfo.setPartList(Collections.singletonList(new DownloadPartInfo(null, Collections.singletonList(str), 0L)));
                downloadInfo.setMime((String) hashMap.get(Format.Fields.MIME));
                downloadInfo.setTag(str3);
                downloadInfo.setAlias(str3 + "K");
                arrayList2.add(downloadInfo);
            }
        }
        return arrayList2;
    }

    public final ArrayList x(JSONObject jSONObject, String str, Map map) {
        String str2;
        boolean z;
        int i2 = jSONObject.getInt("id");
        JSONArray jSONArray = jSONObject.getJSONObject("media").getJSONArray("transcodings");
        ArrayList arrayList = new ArrayList();
        int i3 = -1;
        while (true) {
            int i4 = i3 + 1;
            if (i3 < jSONArray.length() - 1) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                String optString = jSONObject2.optString("url");
                if (n.matcher(optString).matches() && !h08.b(optString)) {
                    String str3 = null;
                    try {
                        str3 = gz8.D(optString + "?track_id=" + i2 + "&client_id=" + str, null, gz8.j(map));
                    } catch (IOException unused) {
                    }
                    if (!h08.b(str3)) {
                        String optString2 = new JSONObject(str3).optString("url");
                        if (!optString2.isEmpty()) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(SnaptubeAdModel.KEY_FORMAT);
                            String string = jSONObject3.getString("protocol");
                            String string2 = jSONObject3.getString("mime_type");
                            if (DownloadRequest.TYPE_HLS.equals(string) && optString.contains("/hls")) {
                                string = DownloadRequest.TYPE_HLS;
                            }
                            String optString3 = jSONObject2.optString("preset");
                            if (!h08.b(optString3)) {
                                str2 = optString3.split("_")[0];
                            } else {
                                str2 = "";
                            }
                            if (!h.contains(str2)) {
                                str2 = u(jSONObject3.getString("mime_type"));
                            }
                            boolean z2 = jSONObject2.getBoolean("snipped");
                            HashMap hashMap = new HashMap();
                            hashMap.put("url", optString2);
                            hashMap.put(Format.Fields.EXT, str2);
                            hashMap.put(Format.Fields.MIME, string2);
                            if (string.equals(DownloadRequest.TYPE_PROGRESSIVE)) {
                                string = "http";
                            }
                            if (!z2 && !optString.contains("/preview/")) {
                                z = false;
                            } else {
                                z = true;
                            }
                            m(optString2, hashMap, string, Boolean.valueOf(z));
                            arrayList.add(hashMap);
                        }
                    }
                }
                i3 = i4;
            } else {
                return arrayList;
            }
        }
    }

    public final String y(URI uri) {
        if (s(uri.getPath())) {
            return gz8.l(uri.toString());
        }
        return null;
    }

    public final void z(Map map) {
        Matcher matcher = j.matcher(n("https://soundcloud.com/", map).j());
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(matcher.group(1));
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Matcher matcher2 = k.matcher(n((String) arrayList.get(size), map).j());
            if (matcher2.find()) {
                g = matcher2.group(1);
                return;
            }
        }
    }
}
