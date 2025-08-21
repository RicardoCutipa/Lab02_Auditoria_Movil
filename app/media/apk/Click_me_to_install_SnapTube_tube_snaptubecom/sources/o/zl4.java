package o;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.PlayerState;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class zl4 {
    public final bf9 a;

    public zl4(bf9 bf9Var) {
        this.a = bf9Var;
    }

    public static zl4 g(hc hcVar) {
        bf9 bf9Var = (bf9) hcVar;
        zh9.c(hcVar, "AdSession is null");
        zh9.k(bf9Var);
        zh9.h(bf9Var);
        zh9.g(bf9Var);
        zh9.m(bf9Var);
        zl4 zl4Var = new zl4(bf9Var);
        bf9Var.w().j(zl4Var);
        return zl4Var;
    }

    public void a(InteractionType interactionType) {
        zh9.c(interactionType, "InteractionType is null");
        zh9.f(this.a);
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, "interactionType", interactionType);
        this.a.w().f("adUserInteraction", jSONObject);
    }

    public void b() {
        zh9.f(this.a);
        this.a.w().d("bufferFinish");
    }

    public void c() {
        zh9.f(this.a);
        this.a.w().d("bufferStart");
    }

    public void d() {
        zh9.f(this.a);
        this.a.w().d("complete");
    }

    public final void e(float f) {
        if (f > 0.0f) {
            return;
        }
        throw new IllegalArgumentException("Invalid Media duration");
    }

    public final void f(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            return;
        }
        throw new IllegalArgumentException("Invalid Media volume");
    }

    public void h() {
        zh9.f(this.a);
        this.a.w().d("firstQuartile");
    }

    public void i() {
        zh9.f(this.a);
        this.a.w().d(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public void j() {
        zh9.f(this.a);
        this.a.w().d(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public void k(PlayerState playerState) {
        zh9.c(playerState, "PlayerState is null");
        zh9.f(this.a);
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, RemoteConfigConstants$ResponseFieldKey.STATE, playerState);
        this.a.w().f("playerStateChange", jSONObject);
    }

    public void l() {
        zh9.f(this.a);
        this.a.w().d(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public void m() {
        zh9.f(this.a);
        this.a.w().d("skipped");
    }

    public void n(float f, float f2) {
        e(f);
        f(f2);
        zh9.f(this.a);
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, IntentUtil.DURATION, Float.valueOf(f));
        ng9.h(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        ng9.h(jSONObject, "deviceVolume", Float.valueOf(gi9.d().c()));
        this.a.w().f("start", jSONObject);
    }

    public void o() {
        zh9.f(this.a);
        this.a.w().d("thirdQuartile");
    }

    public void p(float f) {
        f(f);
        zh9.f(this.a);
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, "mediaPlayerVolume", Float.valueOf(f));
        ng9.h(jSONObject, "deviceVolume", Float.valueOf(gi9.d().c()));
        this.a.w().f("volumeChange", jSONObject);
    }
}
