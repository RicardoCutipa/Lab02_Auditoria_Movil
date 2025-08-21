package o;

import android.content.Context;
import android.os.Handler;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.strategy.model.AppRes;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class o03 extends s40 {
    public static final a g = new a(null);
    public final Context d;
    public final Handler e;
    public final b f;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements j4 {
        public b() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            AppRes appRes;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1715091613:
                        if (str.equals("onUseClickAD")) {
                            AdLogV2Event l = AdLogAttributionCache.j().l(o03.this.n(jSONObject));
                            if (l != null) {
                                l.setAdForm(o03.this.j(jSONObject));
                            }
                            if (l != null) {
                                appRes = l.getAppRes();
                            } else {
                                appRes = null;
                            }
                            com.snaptube.ads_log_v2.b.g().j(l);
                            m03.b0().r(appRes, null, true);
                            if (nb3Var != null) {
                                nb3Var.a(str2, true, null, true);
                                return;
                            }
                            return;
                        }
                        return;
                    case -1301544078:
                        if (str.equals("trackUserClick")) {
                            String n = o03.this.n(jSONObject);
                            AdLogV2Event l2 = AdLogAttributionCache.j().l(n);
                            if (l2 == null) {
                                if (nb3Var != null) {
                                    nb3Var.a(str2, false, null, true);
                                    return;
                                }
                                return;
                            }
                            l2.setAdForm(o03.this.j(jSONObject));
                            AdLogAttributionCache.j().r(n, l2);
                            com.snaptube.ads_log_v2.b.g().j(l2);
                            if (nb3Var != null) {
                                nb3Var.a(str2, true, null, true);
                                return;
                            }
                            return;
                        }
                        return;
                    case 877868314:
                        if (str.equals("isAdPosEnabled") && nb3Var != null) {
                            nb3Var.a(str2, true, String.valueOf(m03.b0().y(o03.this.l(jSONObject))), true);
                            return;
                        }
                        return;
                    case 978035875:
                        if (str.equals("isAppInstalled") && nb3Var != null) {
                            nb3Var.a(str2, true, String.valueOf(m03.b0().b(o03.this.l(jSONObject))), true);
                            return;
                        }
                        return;
                    case 1787858265:
                        if (str.equals("isApkDownloaded") && nb3Var != null) {
                            nb3Var.a(str2, true, String.valueOf(m03.O(o03.this.l(jSONObject))), true);
                            return;
                        }
                        return;
                    case 2105792466:
                        if (str.equals("onUserClickCta")) {
                            String k = o03.this.k(jSONObject);
                            PlayerGuideAdPos l3 = o03.this.l(jSONObject);
                            if (k != null && k.length() != 0) {
                                m03.b0().g(l3, k);
                            } else {
                                m03.b0().z(l3);
                            }
                            if (nb3Var != null) {
                                nb3Var.a(str2, true, null, true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public o03(Context context, Handler handler) {
        cr3.f(context, "context");
        cr3.f(handler, "handler");
        this.d = context;
        this.e = handler;
        b bVar = new b();
        this.f = bVar;
        d("isApkDownloaded", bVar);
        d("isAdPosEnabled", bVar);
        d("isAppInstalled", bVar);
        d("onUserClickCta", bVar);
        d("trackUserClick", bVar);
        d("onUseClickAD", bVar);
    }

    public final AdForm j(JSONObject jSONObject) {
        String k = k(jSONObject);
        if (k == null) {
            return null;
        }
        try {
            return AdForm.valueOf(k);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("AdForm", null);
    }

    public final PlayerGuideAdPos l(JSONObject jSONObject) {
        String str = null;
        if (jSONObject != null) {
            str = jSONObject.optString(AdFbPostKey.AD_POS, null);
        }
        PlayerGuideAdPos i = m03.i(str);
        if (i == null) {
            return new PlayerGuideAdPos(str, m(jSONObject));
        }
        return i;
    }

    public final String m(JSONObject jSONObject) {
        String str = null;
        if (jSONObject != null) {
            str = jSONObject.optString(AdFbPostKey.AD_POS_PARENT, null);
        }
        if (str == null) {
            return "adpos_landing_page";
        }
        return str;
    }

    public final String n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("packageName", null);
    }
}
