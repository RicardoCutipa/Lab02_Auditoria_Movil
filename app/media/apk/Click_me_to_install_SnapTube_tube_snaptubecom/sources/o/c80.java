package o;

import android.content.Context;
import com.snaptube.ad.frequency.core.AbsFrequencyRepository;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public abstract class c80 extends AbsFrequencyRepository {
    public final Context h;

    /* loaded from: classes3.dex */
    public final class a implements b.d {
        public final HashMap a = new HashMap();

        /* renamed from: o.c80$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public /* synthetic */ class C0503a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[AdLogV2Action.values().length];
                try {
                    iArr[AdLogV2Action.AD_IMPRESSION_SCENE_TRACK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdLogV2Action.AD_CLOSE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AdLogV2Action.AD_IMPRESSION_NETWORK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public a() {
        }

        @Override // com.snaptube.ads_log_v2.b.d
        public void a(AdLogV2Event adLogV2Event) {
            int i;
            boolean z;
            if (adLogV2Event != null) {
                c80 c80Var = c80.this;
                String adPosToParent = AdsPos.adPosToParent(adLogV2Event.getRealAdPos());
                AdLogV2Action action = adLogV2Event.getAction();
                if (action == null) {
                    i = -1;
                } else {
                    i = C0503a.a[action.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ProductionEnv.d("FrequencyRepository", "adImpression=" + adPosToParent);
                            HashMap hashMap = this.a;
                            cr3.e(adPosToParent, AdFbPostKey.AD_POS_PARENT);
                            hashMap.put(adPosToParent, b(adLogV2Event));
                            boolean r = c80Var.e().r(adPosToParent);
                            if (cr3.a(adPosToParent, AdsPos.START_DOWNLOAD_INTERSTITIAL.pos())) {
                                if (!c80Var.x(adPosToParent) && !r) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                c80Var.o(adPosToParent, z, !r);
                                return;
                            } else if (r) {
                                AbsFrequencyRepository.u(c80Var, adPosToParent, 0L, 2, null);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (!fu2.b().contains(adPosToParent) && cr3.a(this.a.get(adPosToParent), b(adLogV2Event))) {
                        ProductionEnv.d("FrequencyRepository", "adClose=" + adPosToParent);
                        cr3.e(adPosToParent, AdFbPostKey.AD_POS_PARENT);
                        AbsFrequencyRepository.u(c80Var, adPosToParent, 0L, 2, null);
                        return;
                    } else {
                        return;
                    }
                }
                Map<String, Object> extras = adLogV2Event.getExtras();
                if (extras == null) {
                    extras = new HashMap<>();
                }
                cr3.e(adPosToParent, AdFbPostKey.AD_POS_PARENT);
                extras.put("arg4", c80Var.y(adPosToParent));
                adLogV2Event.setExtras(extras);
                String title = adLogV2Event.getTitle();
                String desc = adLogV2Event.getDesc();
                ProductionEnv.d("FrequencyRepository", "adImpressionScene=" + adPosToParent + ",title=" + title + ",subTitle=" + desc);
            }
        }

        public final String b(AdLogV2Event adLogV2Event) {
            String adPlacementId = adLogV2Event.getAdPlacementId();
            Object obj = adLogV2Event.getExtras().get("ad_request_id");
            return adPlacementId + "-" + obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c80(Context context, bu2 bu2Var) {
        super(context, bu2Var);
        cr3.f(context, "context");
        cr3.f(bu2Var, "config");
        this.h = context;
        com.snaptube.ads_log_v2.b.g().b(new a());
    }

    public final boolean x(String str) {
        if (System.currentTimeMillis() - g() >= TimeUnit.MINUTES.toMillis(e().i(str, null))) {
            return true;
        }
        return false;
    }

    public final String y(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long h = h(str);
        float l = l();
        float f = f();
        float k = k();
        return "currentMillis=" + currentTimeMillis + ",lastImpressionMillis=" + h + ",totalAmount=" + l + ",currentAmount=" + f + ",prepaidAmount=" + k;
    }

    public final Context z() {
        return this.h;
    }
}
