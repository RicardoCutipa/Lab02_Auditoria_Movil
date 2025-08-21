package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes3.dex */
public class uj8 extends ad7 {
    public uj8() {
        super(SiteInjectCode.VK, new String[]{"m.vk.com", "vk.com"}, new String[]{"/video.*\\d*_\\d*(\\?.*)?", "/wall-?\\d+_\\d+(\\?.*)?", "/video_ext.php(\\?.*)?", "/.*\\.mp3(\\?.*)?"});
    }

    public final VideoInfo b(String str, Map map) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("5b2a8728-d737-4f24-a37e-5202d067c7d1")) {
                return d(str);
            }
            String str2 = (String) map.get(SiteExtractLog.INFO_COOKIE);
            HashMap hashMap = new HashMap();
            hashMap.put("User-Agent", (String) map.get("userAgent"));
            if (oq7.h(str2)) {
                hashMap.put(HttpHeader.KEY_COOKIE, str2);
            }
            Document parse = Jsoup.parse(p73.j(str, hashMap), str);
            String f = f(parse);
            if (oq7.h(f)) {
                map.put("title", f);
            }
            Elements elementsByTag = parse.getElementsByTag("video");
            if (elementsByTag.size() == 0) {
                Iterator<Element> it2 = parse.getElementsByTag("iframe").iterator();
                while (it2.hasNext()) {
                    Element next = it2.next();
                    String attr = next.attr("src");
                    if (next.className().equals("vv_inline_video") && oq7.h(attr)) {
                        try {
                            if (attr.startsWith("//")) {
                                attr = "https:" + attr;
                            }
                            if (test(attr)) {
                                return b(attr, map);
                            }
                            Youtube youtube = new Youtube();
                            if (!youtube.isUrlSupported(attr)) {
                                return null;
                            }
                            PageContext pageContext = new PageContext();
                            pageContext.r(attr);
                            return youtube.extract(pageContext, null).j();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                String b = tw3.b(parse, ".pi_medias a[href^=/video]", "href");
                if (TextUtils.isEmpty(b)) {
                    return null;
                }
                return b(b, map);
            }
            VideoInfo videoInfo = new VideoInfo();
            Element first = elementsByTag.first();
            String a = uw3.a(first, "poster");
            if (a != null) {
                videoInfo.setThumbnailUrl(a);
            }
            if (map.containsKey("title")) {
                videoInfo.setTitle((String) map.get("title"));
            }
            Elements elementsByTag2 = first.getElementsByTag("source");
            ArrayList arrayList = new ArrayList();
            Iterator<Element> it3 = elementsByTag2.iterator();
            while (it3.hasNext()) {
                Format c = c(it3.next());
                if (c != null) {
                    arrayList.add(c);
                }
            }
            videoInfo.setFormats(arrayList);
            return videoInfo;
        }
        throw new IllegalArgumentException("url is empty");
    }

    public final Format c(Element element) {
        String d;
        String b = uw3.b(element, "type");
        String a = uw3.a(element, "src");
        if (TextUtils.isEmpty(a) || (d = p73.d(a)) == null || !d.equals(DownloadInfo.EXT_MP4) || !b.equals(MimeTypes.VIDEO_MP4)) {
            return null;
        }
        String e = e(a);
        Format format = new Format();
        format.setDownloadUrl(a);
        format.setAlias(e);
        format.setExt(d);
        return format;
    }

    public final VideoInfo d(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("data");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                JSONObject jSONObject = new JSONObject(queryParameter);
                String string = jSONObject.getString("title");
                String string2 = jSONObject.getString("file");
                VideoInfo videoInfo = new VideoInfo();
                ArrayList arrayList = new ArrayList();
                Format format = new Format();
                format.setDownloadUrl(string2);
                format.setAlias(string);
                format.setExt(p73.d(string2));
                arrayList.add(format);
                videoInfo.setTitle(string);
                videoInfo.setFormats(arrayList);
                return videoInfo;
            } catch (JSONException e) {
                throw new IllegalArgumentException("wrong data format", e);
            }
        }
        throw new IllegalArgumentException("url " + str + " doesn't have data parameter");
    }

    public final String e(String str) {
        if (oq7.g(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\.(\\d+)\\.mp4").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1) + "P";
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        ExtractResult extractResult = new ExtractResult();
        extractResult.r(pageContext);
        HashMap hashMap = new HashMap();
        String i = pageContext.i("userAgent");
        String i2 = pageContext.i(SiteExtractLog.INFO_COOKIE);
        if (TextUtils.isEmpty(i2)) {
            i2 = CookieManager.getInstance().getCookie(pageContext.j());
        }
        if (TextUtils.isEmpty(i)) {
            i = "Mozilla/5.0 (Linux;  Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/79.0.3945.116 Mobile Safari/537.36";
        }
        hashMap.put("userAgent", i);
        hashMap.put(SiteExtractLog.INFO_COOKIE, i2);
        extractResult.u(b(pageContext.j(), hashMap));
        extractResult.r(pageContext);
        return extractResult;
    }

    public final String f(Document document) {
        Elements elementsByClass = document.getElementsByClass("vv_summary");
        if (elementsByClass != null && elementsByClass.size() != 0) {
            return elementsByClass.first().text();
        }
        return null;
    }
}
