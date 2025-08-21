package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class bf6 extends ao8 {

    /* loaded from: classes4.dex */
    public static final class a implements q28 {
        public final JSONObject a;
        public final String b;

        public a(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        private DownloadInfo l(boolean z) {
            JSONObject l;
            String str;
            JSONObject jSONObject = this.a;
            if (jSONObject == null || (l = ss3.l(jSONObject, "video", "video_play_info")) == null) {
                return null;
            }
            if (z) {
                str = "play_addr";
            } else {
                str = "download_addr";
            }
            String p = ss3.p(l.optJSONArray(str));
            if (h08.b(p)) {
                return null;
            }
            DownloadInfo b = tq1.b(p, this.b, DownloadInfo.EXT_MP4, TikTokCodec.getVideoCodec(z));
            b.setThumbnail(ss3.p(ss3.k(this.a, "video", "video_cover", "cover")));
            return b;
        }

        @Override // o.q28
        public DownloadInfo a() {
            return h();
        }

        @Override // o.q28
        public boolean b() {
            return this.a.has(AppearanceType.IMAGE);
        }

        @Override // o.q28
        public DownloadInfo c() {
            return l(true);
        }

        @Override // o.q28
        public List d() {
            JSONArray optJSONArray;
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return null;
            }
            JSONArray k = ss3.k(jSONObject, AppearanceType.IMAGE, "images");
            ArrayList arrayList = new ArrayList();
            if (k != null) {
                for (int i = 0; i < k.length(); i++) {
                    JSONObject optJSONObject = k.optJSONObject(i);
                    if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray(CampaignEx.JSON_KEY_IMAGE_URL)) != null && optJSONArray.length() > 0) {
                        arrayList.add(r28.a(optJSONArray.optString(0), this.b, i));
                    }
                }
            }
            return arrayList;
        }

        @Override // o.q28
        public String e() {
            return ss3.p(ss3.k(this.a, "video", "video_cover", "cover"));
        }

        @Override // o.q28
        public String f() {
            return ss3.p(ss3.k(this.a, "creator", "base", "avatar_thumb"));
        }

        @Override // o.q28
        public int g() {
            int j = ss3.j(this.a, "video", "video_play_info", IntentUtil.DURATION);
            if (j <= 0) {
                return ss3.j(this.a, "music", "basic", IntentUtil.DURATION);
            }
            return j;
        }

        @Override // o.q28
        public DownloadInfo h() {
            JSONArray k;
            JSONObject jSONObject = this.a;
            if (jSONObject == null || (k = ss3.k(jSONObject, "music", "basic", "music_play", "play_url")) == null || k.length() <= 0) {
                return null;
            }
            String optString = k.optString(0);
            if (h08.b(optString)) {
                return null;
            }
            DownloadInfo b = tq1.b(optString, this.b, "mp3", TikTokCodec.CLASSIC_MP3);
            JSONArray k2 = ss3.k(this.a, "music", "basic", "cover_thumb");
            if (k2 != null && k2.length() > 0) {
                b.setThumbnail(k2.optString(0));
            }
            return b;
        }

        @Override // o.q28
        public DownloadInfo i() {
            return l(false);
        }

        @Override // o.q28
        public String j() {
            return ss3.o(this.a, "creator", "base", "unique_id");
        }

        @Override // o.q28
        public String k() {
            return r28.d(this.a);
        }
    }

    @Override // o.nd7
    public String a(String str) {
        return "https://www.tiktok.com/api/reflow/item/detail/?item_id=" + this.a + "&app_id=1233&itemId=" + this.a + "&aid=1988&aid=1988&app_language=en&app_name=tiktok_web&browser_language=en&browser_name=Mozilla&browser_online=true&browser_platform=MacIntel&channel=tiktok_web&cookie_enabled=true&coverFormat=0&device_platform=web_mobile&focus_state=true&from_page=user&history_len=1&is_fullscreen=true&is_page_visible=true&language=en&os=ios&region=BR&screen_height=932&screen_height=430&sourceType=33&traffic_type=0&user_info_type=1&webcast_language=en";
    }

    @Override // o.nd7
    public String d() {
        return "api_reflow_item_detail";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        JSONObject jSONObject;
        Exception e;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e2) {
            jSONObject = null;
            e = e2;
        }
        try {
            return f(new a(jSONObject.getJSONObject("item_info").getJSONObject("item_basic"), str2), str2);
        } catch (Exception e3) {
            e = e3;
            String str3 = "parse content fail";
            if (jSONObject != null) {
                str3 = ja2.a("parse content fail", jSONObject.optInt("status_code"), jSONObject.optString("status_msg"));
            }
            throw new ExtractException(9, str3, e);
        }
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, "https://www.tiktok.com/"));
        return gz8.y(str, arrayList);
    }
}
