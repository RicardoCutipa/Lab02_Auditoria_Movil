package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class re2 extends ao8 {
    public static final String[] c = {"7351144126450059040", "7351149742343391009", "7351153174894626592", "7318518857994389254"};

    /* loaded from: classes4.dex */
    public static final class a extends mz {
        public final JSONObject c;
        public final JSONObject d;
        public final JSONObject e;
        public final String f;

        public a(JSONObject jSONObject, String str) {
            super(jSONObject, str);
            JSONObject optJSONObject = jSONObject.optJSONObject("video");
            this.c = optJSONObject;
            if (optJSONObject != null) {
                this.d = jSONObject.optJSONObject("music");
                this.e = jSONObject.optJSONObject("author");
                this.f = str;
                return;
            }
            throw new ExtractException(9, "parseVideoFromAwemeItem: find video node fail.");
        }

        @Override // o.q28
        public DownloadInfo a() {
            DownloadInfo h = h();
            if (h == null && (h = i()) != null) {
                TikTokCodec tikTokCodec = TikTokCodec.CLASSIC_MP3;
                h.setTag(tikTokCodec.getTag());
                h.setAlias(tikTokCodec.getAlias());
            }
            return h;
        }

        @Override // o.mz, o.q28
        public boolean b() {
            if (!"multi_photo".equals(this.a.optString("content_type")) && !super.b()) {
                return false;
            }
            return true;
        }

        @Override // o.q28
        public DownloadInfo c() {
            return m(true);
        }

        @Override // o.q28
        public String e() {
            String str;
            if (b()) {
                str = l(this.d, "cover_medium", "cover_large", "cover_thumb");
            } else {
                str = null;
            }
            if (h08.b(str)) {
                return l(this.c, "cover");
            }
            return str;
        }

        @Override // o.q28
        public String f() {
            JSONObject jSONObject = this.e;
            if (jSONObject == null) {
                return null;
            }
            return ss3.p(ss3.k(jSONObject, "avatar_thumb", "url_list"));
        }

        @Override // o.q28
        public int g() {
            int optInt = this.c.optInt(IntentUtil.DURATION);
            if (optInt > 0) {
                return Math.max(optInt / 1000, 1);
            }
            JSONObject jSONObject = this.d;
            if (jSONObject != null) {
                return jSONObject.optInt(IntentUtil.DURATION);
            }
            return optInt;
        }

        @Override // o.q28
        public DownloadInfo h() {
            JSONObject jSONObject = this.d;
            if (jSONObject == null) {
                return null;
            }
            String l = l(jSONObject, "play_url");
            if (h08.b(l)) {
                return null;
            }
            DownloadInfo b = tq1.b(l, this.f, "mp3", TikTokCodec.CLASSIC_MP3);
            b.setThumbnail(l(this.d, "cover_thumb"));
            return b;
        }

        @Override // o.q28
        public DownloadInfo i() {
            return m(false);
        }

        @Override // o.q28
        public String j() {
            JSONObject jSONObject = this.e;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optString("unique_id");
        }

        public final DownloadInfo m(boolean z) {
            String str;
            JSONObject jSONObject = this.c;
            if (jSONObject == null) {
                return null;
            }
            if (z) {
                str = "play_addr";
            } else {
                str = "download_addr";
            }
            String l = l(jSONObject, str);
            if (h08.b(l)) {
                return null;
            }
            DownloadInfo b = tq1.b(l, this.f, DownloadInfo.EXT_MP4, TikTokCodec.getVideoCodec(z));
            b.setThumbnail(l(this.c, "cover"));
            return b;
        }
    }

    @Override // o.nd7
    public String a(String str) {
        return "https://api22-normal-c-alisg.tiktokv.com/aweme/v1/feed/?iid=7318518857994389254&device_id=7318517321748022790&app_name=musical_ly&version_code=350103&device_platform=android&device_type=SM-ASUS_Z01QD&os_version=9&aweme_id=" + this.a;
    }

    @Override // o.nd7
    public String d() {
        return "aweme_api";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                JSONArray jSONArray = jSONObject2.getJSONArray(j());
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    if (h08.a(jSONObject3.optString("aweme_id"), this.a)) {
                        jSONObject = jSONObject3;
                        break;
                    }
                    i++;
                }
                if (jSONObject != null) {
                    return l(jSONObject, str2);
                }
                throw new ExtractException(9, "FeedApiExtractor parse item not found");
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                String str3 = "parse aweme_list fail";
                if (jSONObject != null) {
                    str3 = ja2.a("parse aweme_list fail", jSONObject.optInt("status_code"), jSONObject.optString("status_msg"));
                }
                throw new ExtractException(9, str3, e);
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("User-Agent", "com.zhiliaoapp.musically/2023501030 (Linux; U; Android 9; en_US; SM-ASUS_Z01QD; Build/TD1A.220804.031; Cronet/58.0.2991.0)"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, "CykaBlyat=XD"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, "https://www.tiktok.com/"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_ACCEPT, "*/*"));
        arrayList.add(new HttpHeader("x-ladon", ""));
        return gz8.y(str, arrayList);
    }

    public String j() {
        return "aweme_list";
    }

    public String k() {
        BigInteger bigInteger = new BigInteger("7250000000000000000");
        BigInteger bigInteger2 = new BigInteger("7351147085025500000");
        return new BigInteger(bigInteger2.bitLength(), new SecureRandom()).mod(bigInteger2.subtract(bigInteger)).add(bigInteger).toString();
    }

    public final VideoInfo l(JSONObject jSONObject, String str) {
        return f(new a(jSONObject, str), str);
    }
}
