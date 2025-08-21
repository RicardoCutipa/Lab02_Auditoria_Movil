package o;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
/* loaded from: classes3.dex */
public class pe5 extends ad7 {
    public static final Pattern h = Pattern.compile("https?://(?:.*\\.)?ok\\.ru/video/(.*)$");

    public pe5() {
        super(SiteInjectCode.OKRU, new String[]{"(?:.*\\.)?ok\\.ru"}, new String[]{"/video/\\d+", "/dk?.*st\\.mvId=\\d+.*"});
    }

    public static List d(String str, JSONObject jSONObject) {
        InputSource inputSource = new InputSource();
        inputSource.setCharacterStream(new StringReader(jSONObject.getString("metadataEmbedded")));
        Document parse = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputSource);
        LinkedList linkedList = new LinkedList();
        NodeList elementsByTagName = parse.getElementsByTagName("Representation");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            Element element = (Element) elementsByTagName.item(i);
            String str2 = element.getAttribute("height") + " P";
            String attribute = element.getAttribute("mimeType");
            if (!oq7.g(attribute)) {
                attribute = DownloadInfo.EXT_MP4;
            } else {
                String[] split = attribute.trim().split("/");
                if (split.length == 2) {
                    attribute = split[1];
                }
            }
            String str3 = attribute;
            NodeList elementsByTagName2 = element.getElementsByTagName("BaseURL");
            if (elementsByTagName2.getLength() != 0) {
                linkedList.add(Format.fromSingleUrl(elementsByTagName2.item(0).getTextContent(), str, str2, str3, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36", str2, 0L));
            }
        }
        return linkedList;
    }

    public final VideoInfo b(String str) {
        VideoInfo videoInfo = new VideoInfo();
        JSONObject jSONObject = new JSONObject(new JSONObject(g63.a(uw3.d(Jsoup.parse(gz8.C(str, gz8.t(str, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"))), "div[data-module=OKVideo]", "data-options"))).getJSONObject("flashvars").getString(TtmlNode.TAG_METADATA));
        videoInfo.setFormats(c(str, jSONObject));
        JSONObject jSONObject2 = jSONObject.getJSONObject("movie");
        videoInfo.setTitle(jSONObject2.optString("title"));
        videoInfo.setDurationInSecond(jSONObject2.optInt(IntentUtil.DURATION));
        videoInfo.setThumbnailUrl(jSONObject2.optString("poster"));
        return videoInfo;
    }

    public final List c(String str, JSONObject jSONObject) {
        LinkedList linkedList = new LinkedList();
        if (jSONObject.has("metadataEmbedded")) {
            linkedList.addAll(d(str, jSONObject));
        } else {
            linkedList.addAll(e(str, jSONObject));
        }
        return linkedList;
    }

    public final List e(String str, JSONObject jSONObject) {
        JSONArray jSONArray = jSONObject.getJSONArray("videos");
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String optString = jSONObject2.optString("url");
            if (!h08.b(optString)) {
                String optString2 = jSONObject2.optString("name");
                if (h08.b(optString2)) {
                    optString2 = DownloadInfo.EXT_MP4;
                }
                String upperCase = optString2.toUpperCase();
                linkedList.add(Format.fromSingleUrl(optString, str, upperCase, DownloadInfo.EXT_MP4, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36", upperCase, 0L));
            }
        }
        return linkedList;
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        ExtractResult extractResult = new ExtractResult();
        Matcher matcher = h.matcher(pageContext.j());
        if (matcher.find()) {
            String group = matcher.group(1);
            extractResult.u(b("https://ok.ru/videoembed/" + group));
            return extractResult;
        }
        throw new ExtractException("url matcher failed.");
    }
}
