package o;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class e05 {
    public int a;
    public int b;
    public long c;
    public double d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public double k;
    public int l;
    public int m;
    public float n = -1.0f;

    /* renamed from: o  reason: collision with root package name */
    public int f550o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 307200;
    public int t = 1;

    public int A() {
        return this.f550o;
    }

    public int B() {
        return this.p;
    }

    public int C() {
        return this.b;
    }

    public void D(int i) {
        this.b = i;
    }

    public void E(String str) {
        this.g = str;
    }

    public long F() {
        return this.c;
    }

    public void G(int i) {
        this.s = i;
    }

    public void H(String str) {
        this.i = str;
    }

    public double I() {
        return this.k;
    }

    public void J(int i) {
        this.r = i;
    }

    public boolean K() {
        if (this.q == 0) {
            return true;
        }
        return false;
    }

    public String L() {
        return this.e;
    }

    public void M(int i) {
        this.p = i;
    }

    public String N() {
        return this.h;
    }

    public String a() {
        return this.f;
    }

    public void b(int i) {
        this.t = Math.min(4, Math.max(1, i));
    }

    public int c() {
        return this.l;
    }

    public void d(double d) {
        this.d = d;
    }

    public void e(int i) {
        this.l = i;
    }

    public void f(long j) {
        this.c = j;
    }

    public void g(String str) {
        this.e = str;
    }

    public int h() {
        if (this.s < 0) {
            this.s = 307200;
        }
        long j = this.c;
        if (this.s > j) {
            this.s = (int) j;
        }
        return this.s;
    }

    public int i() {
        return this.q;
    }

    public int j() {
        return this.a;
    }

    public void k(int i) {
        this.a = i;
    }

    public void l(String str) {
        this.f = str;
    }

    public int m() {
        return this.r;
    }

    public int n() {
        return this.t;
    }

    public JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", j());
            jSONObject.put(IntentUtil.COVER_URL, a());
            jSONObject.put("cover_width", C());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, N());
            jSONObject.put("file_hash", p());
            jSONObject.put("resolution", L());
            jSONObject.put(Format.Fields.SIZE, F());
            jSONObject.put("video_duration", u());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, q());
            jSONObject.put("playable_download_url", z());
            jSONObject.put("if_playable_loading_show", A());
            jSONObject.put("remove_loading_page_type", B());
            jSONObject.put("fallback_endcard_judge", c());
            jSONObject.put("video_preload_size", h());
            jSONObject.put("reward_video_cached_type", i());
            jSONObject.put("execute_cached_type", m());
            jSONObject.put("endcard_render", r());
            jSONObject.put("replay_time", n());
            jSONObject.put("play_speed_ratio", x());
            if (I() > 0.0d) {
                jSONObject.put("start", I());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String p() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = g05.a(this.g);
        }
        return this.j;
    }

    public String q() {
        return this.g;
    }

    public int r() {
        return this.m;
    }

    public void s(int i) {
        this.m = i;
    }

    public void t(String str) {
        this.h = str;
    }

    public double u() {
        return this.d;
    }

    public void v(int i) {
        this.q = i;
    }

    public void w(String str) {
        this.j = str;
    }

    public float x() {
        return this.n;
    }

    public void y(int i) {
        this.f550o = i;
    }

    public String z() {
        return this.i;
    }
}
