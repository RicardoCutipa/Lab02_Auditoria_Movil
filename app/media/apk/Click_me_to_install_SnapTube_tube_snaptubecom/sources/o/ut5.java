package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ut5 extends ao8 {

    /* loaded from: classes4.dex */
    public static class a extends mz {
        public final JSONObject c;
        public final JSONObject d;

        public a(JSONObject jSONObject, String str) {
            super(jSONObject, str);
            this.c = jSONObject.optJSONObject("author_info");
            this.d = jSONObject.optJSONObject("video_info");
        }

        @Override // o.q28
        public DownloadInfo a() {
            DownloadInfo c = c();
            if (c != null) {
                TikTokCodec tikTokCodec = TikTokCodec.CLASSIC_MP3;
                c.setTag(tikTokCodec.getTag());
                c.setAlias(tikTokCodec.getAlias());
            }
            return c;
        }

        @Override // o.q28
        public DownloadInfo c() {
            String l = l(this.a, "video_info");
            if (h08.b(l)) {
                return null;
            }
            return tq1.b(l, this.b, DownloadInfo.EXT_MP4, TikTokCodec.getVideoCodec(true));
        }

        @Override // o.q28
        public String e() {
            return "";
        }

        @Override // o.q28
        public String f() {
            return ss3.o(this.c, "avatar_url_list", 0);
        }

        @Override // o.q28
        public int g() {
            return ss3.j(this.d, "meta", IntentUtil.DURATION) / 1000;
        }

        @Override // o.q28
        public DownloadInfo h() {
            return null;
        }

        @Override // o.q28
        public DownloadInfo i() {
            return null;
        }

        @Override // o.q28
        public String j() {
            return ss3.o(this.c, "unique_id");
        }
    }

    @Override // o.nd7
    public String a(String str) {
        return "https://www.tiktok.com/player/api/v1/items?item_ids=" + this.a + "&language=en&aid=1284app_name=tiktok_webdevice_platform=web_pc&referer=&screen_width=1512&screen_height=982&browser_language=en&browser_platform=MacIntel&browser_name=Mozilla&browser_version=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
    }

    @Override // o.nd7
    public String d() {
        return "player_api";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        JSONObject l = ss3.l(new JSONObject(str), "items", 0);
        if (l != null) {
            if (h08.a(l.optString("id"), this.a)) {
                return f(new a(l, str2), str2);
            }
            throw new ExtractException(6, "response video id not match");
        }
        throw new ExtractException(6, "player api item not found");
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        return gz8.x(str, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36");
    }
}
