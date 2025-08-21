package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.List;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class gy8 extends ao8 {

    /* loaded from: classes4.dex */
    public static class a implements q28 {
        public final JSONObject a;
        public final JSONObject b;
        public final String c;

        public a(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = jSONObject.getJSONObject("itemInfos");
            this.c = str;
        }

        @Override // o.q28
        public DownloadInfo a() {
            return null;
        }

        @Override // o.q28
        public boolean b() {
            return false;
        }

        @Override // o.q28
        public DownloadInfo c() {
            return null;
        }

        @Override // o.q28
        public List d() {
            return null;
        }

        @Override // o.q28
        public String e() {
            return ss3.o(this.b, "covers", 0);
        }

        @Override // o.q28
        public String f() {
            return ss3.o(this.a, "authorInfos", "covers", 0);
        }

        @Override // o.q28
        public int g() {
            return ss3.j(this.b, "video", "videoMeta", IntentUtil.DURATION);
        }

        @Override // o.q28
        public DownloadInfo h() {
            return null;
        }

        @Override // o.q28
        public DownloadInfo i() {
            String string = this.b.getJSONObject("video").getJSONArray("urls").getString(0);
            TikTokCodec videoCodec = TikTokCodec.getVideoCodec(false);
            return tq1.b(string, this.c, videoCodec.getAlias(), videoCodec);
        }

        @Override // o.q28
        public String j() {
            return ss3.o(this.a, "authorInfos", "nickName");
        }

        @Override // o.q28
        public String k() {
            return this.b.optString("text");
        }
    }

    @Override // o.nd7
    public String a(String str) {
        return "https://www.tiktok.com/embed/" + this.a;
    }

    @Override // o.nd7
    public String d() {
        return "extract_web_embed";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        Element elementById = Jsoup.parse(str).getElementById("__FRONTITY_CONNECT_STATE__");
        if (elementById != null) {
            JSONObject jSONObject = new JSONObject(elementById.data()).getJSONObject("source").getJSONObject("data");
            return f(new a(jSONObject.getJSONObject("/embed/" + this.a).getJSONObject("videoData"), str2), str2);
        }
        throw new ExtractException(6, "__FRONTITY_CONNECT_STATE_ not find");
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        String i = pageContext.i();
        try {
            pageContext.n(str);
            return gz8.v(pageContext, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36");
        } finally {
            pageContext.n(i);
        }
    }
}
