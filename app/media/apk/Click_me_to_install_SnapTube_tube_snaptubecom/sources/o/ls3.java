package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ls3 implements q28 {
    public final JSONObject a;
    public final JSONObject b;
    public final String c;

    public ls3(JSONObject jSONObject, String str) {
        this.a = jSONObject;
        this.b = jSONObject.getJSONObject("itemInfo").getJSONObject("itemStruct");
        this.c = str;
    }

    @Override // o.q28
    public DownloadInfo a() {
        JSONObject optJSONObject = this.b.optJSONObject("music");
        if (optJSONObject == null) {
            return null;
        }
        return r28.g(new VideoInfo(), optJSONObject, this.c);
    }

    @Override // o.q28
    public boolean b() {
        return this.b.has("imagePost");
    }

    @Override // o.q28
    public DownloadInfo c() {
        JSONObject optJSONObject = this.b.optJSONObject("video");
        if (optJSONObject == null) {
            return null;
        }
        return r28.h(new VideoInfo(), optJSONObject, this.c, true);
    }

    @Override // o.q28
    public List d() {
        JSONArray k;
        JSONArray k2 = ss3.k(this.b, "imagePost", "images");
        ArrayList arrayList = new ArrayList();
        if (k2 != null) {
            for (int i = 0; i < k2.length(); i++) {
                JSONObject optJSONObject = k2.optJSONObject(i);
                if (optJSONObject != null && (k = ss3.k(optJSONObject, "imageURL", "urlList")) != null && k.length() > 0) {
                    arrayList.add(r28.a(k.optString(0), this.c, i));
                }
            }
        }
        return arrayList;
    }

    @Override // o.q28
    public String e() {
        return ss3.o(this.b, "video", "cover");
    }

    @Override // o.q28
    public String f() {
        return ss3.o(this.b, "author", "avatarThumb");
    }

    @Override // o.q28
    public int g() {
        int j = ss3.j(this.b, "video", IntentUtil.DURATION);
        if (j <= 0) {
            return ss3.j(this.b, "music", IntentUtil.DURATION);
        }
        return j;
    }

    @Override // o.q28
    public DownloadInfo h() {
        return a();
    }

    @Override // o.q28
    public DownloadInfo i() {
        JSONObject optJSONObject = this.b.optJSONObject("video");
        if (optJSONObject == null) {
            return null;
        }
        return r28.h(new VideoInfo(), optJSONObject, this.c, false);
    }

    @Override // o.q28
    public String j() {
        return ss3.q(this.b.optJSONObject("author"), "uniqueId", "unique_id");
    }

    @Override // o.q28
    public String k() {
        return r28.e(this.b, this.a);
    }
}
