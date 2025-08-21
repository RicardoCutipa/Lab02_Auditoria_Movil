package o;

import android.os.Bundle;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class bu2 {
    public final JSONObject a;
    public final JSONObject b;
    public final boolean c;

    public bu2(JSONObject jSONObject) {
        cr3.f(jSONObject, "jsonObject");
        this.a = jSONObject.optJSONObject("splash");
        this.b = jSONObject.optJSONObject(NativeAdPresenter.DOWNLOAD);
        this.c = jSONObject.optBoolean("enable", true);
    }

    public final boolean b() {
        return this.c;
    }

    public final float c(String str, Bundle bundle) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(999.0f);
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "estimated_min_accumulated_amount", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("estimated_min_accumulated_amount");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("estimated_min_accumulated_amount");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONArray d(java.lang.String r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "adPos"
            o.cr3.f(r6, r0)
            org.json.JSONArray r0 = o.cu2.b()
            org.json.JSONObject r1 = a(r5, r6)
            if (r1 == 0) goto L9c
            org.json.JSONObject r6 = r1.optJSONObject(r6)
            r2 = 0
            java.lang.String r3 = "time_interval_in_adpos"
            if (r6 == 0) goto L22
            java.lang.String r4 = "adPosConfig"
            o.cr3.e(r6, r4)
            java.lang.Object r7 = o.cu2.c(r6, r3, r7)
            goto L23
        L22:
            r7 = r2
        L23:
            if (r7 != 0) goto L34
            if (r6 == 0) goto L2d
            java.lang.Object r6 = r6.opt(r3)
            r7 = r6
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 != 0) goto L34
            java.lang.Object r7 = r1.opt(r3)
        L34:
            if (r7 != 0) goto L38
        L36:
            r2 = r0
            goto L98
        L38:
            boolean r6 = r7 instanceof org.json.JSONArray
            if (r6 != 0) goto L3d
            goto L3e
        L3d:
            r2 = r7
        L3e:
            org.json.JSONArray r2 = (org.json.JSONArray) r2
            if (r2 != 0) goto L98
            java.lang.Class<org.json.JSONArray> r6 = org.json.JSONArray.class
            o.ex3 r6 = o.ve6.b(r6)
            java.lang.Class r1 = java.lang.Long.TYPE
            o.ex3 r1 = o.ve6.b(r1)
            boolean r1 = o.cr3.a(r6, r1)
            if (r1 == 0) goto L5c
            java.lang.String r6 = r7.toString()
            o.vq7.o(r6)
            goto L36
        L5c:
            java.lang.Class r1 = java.lang.Integer.TYPE
            o.ex3 r1 = o.ve6.b(r1)
            boolean r1 = o.cr3.a(r6, r1)
            if (r1 == 0) goto L70
            java.lang.String r6 = r7.toString()
            o.vq7.m(r6)
            goto L36
        L70:
            java.lang.Class r1 = java.lang.Double.TYPE
            o.ex3 r1 = o.ve6.b(r1)
            boolean r1 = o.cr3.a(r6, r1)
            if (r1 == 0) goto L84
            java.lang.String r6 = r7.toString()
            o.uq7.j(r6)
            goto L36
        L84:
            java.lang.Class r1 = java.lang.Float.TYPE
            o.ex3 r1 = o.ve6.b(r1)
            boolean r6 = o.cr3.a(r6, r1)
            if (r6 == 0) goto L36
            java.lang.String r6 = r7.toString()
            o.uq7.k(r6)
            goto L36
        L98:
            if (r2 != 0) goto L9b
            goto L9c
        L9b:
            r0 = r2
        L9c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.bu2.d(java.lang.String, android.os.Bundle):org.json.JSONArray");
    }

    public final float e(String str) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(1.0f);
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "max_remain_prepay_amount", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("max_remain_prepay_amount");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("max_remain_prepay_amount");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    public final long f(String str) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = 60L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_background_stay_second", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_background_stay_second");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_background_stay_second");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final long g(String str) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = 720L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_imp_second_between_full_screen_ad", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_imp_second_between_full_screen_ad");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_imp_second_between_full_screen_ad");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final long h(String str, Bundle bundle) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = -1L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_impression_seconds_for_reward", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_impression_seconds_for_reward");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_impression_seconds_for_reward");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final long i(String str, Bundle bundle) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = 600L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_prepay_minute", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_prepay_minute");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_prepay_minute");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final float j(String str, Bundle bundle) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(-999.0f);
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_total_amount_to_prepay", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_total_amount_to_prepay");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_total_amount_to_prepay");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    public final long k(String str, Bundle bundle) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = 0L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_total_download_count", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_total_download_count");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_total_download_count");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final long l(String str) {
        Object obj;
        Long l;
        cr3.f(str, AdFbPostKey.AD_POS);
        Long l2 = 500L;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Long l3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "min_waited_millis_reward_no_fill", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("min_waited_millis_reward_no_fill");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("min_waited_millis_reward_no_fill");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Long)) {
                    l = null;
                } else {
                    l = obj;
                }
                Long l4 = l;
                if (l4 == null) {
                    ex3 b = ve6.b(Long.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        Long o2 = vq7.o(obj.toString());
                        if (o2 instanceof Long) {
                            l3 = o2;
                        }
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                    if (l3 != null) {
                        l2 = l3;
                    }
                } else {
                    l2 = l4;
                }
            }
        }
        return l2.longValue();
    }

    public final float m(String str, Bundle bundle) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(Float.MAX_VALUE);
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "next_prepay_min_remaining_repayment", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("next_prepay_min_remaining_repayment");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("next_prepay_min_remaining_repayment");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    public final JSONObject n(String str) {
        if (fu2.c().contains(str)) {
            return this.a;
        }
        if (fu2.a().contains(str)) {
            return this.b;
        }
        return null;
    }

    public final float o(String str) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(1.0f);
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "per_prepay_amount", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("per_prepay_amount");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("per_prepay_amount");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    public final float p(String str, Bundle bundle) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float f2 = (Float) cu2.a().get(str);
        if (f2 == null) {
            f2 = Float.valueOf(0.5f);
        }
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f3 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, BidResponsed.KEY_PRICE, bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt(BidResponsed.KEY_PRICE);
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt(BidResponsed.KEY_PRICE);
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f4 = f;
                if (f4 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f3 = k;
                        }
                    }
                    if (f3 != null) {
                        f2 = f3;
                    }
                } else {
                    f2 = f4;
                }
            }
        }
        return f2.floatValue();
    }

    public final float q(String str, Bundle bundle) {
        Object obj;
        Float f;
        cr3.f(str, AdFbPostKey.AD_POS);
        Float valueOf = Float.valueOf(p(str, bundle));
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Float f2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "prepay_repayment_unit_price", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("prepay_repayment_unit_price");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("prepay_repayment_unit_price");
                }
            }
            if (obj != null) {
                if (!(obj instanceof Float)) {
                    f = null;
                } else {
                    f = obj;
                }
                Float f3 = f;
                if (f3 == null) {
                    ex3 b = ve6.b(Float.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        Float k = uq7.k(obj.toString());
                        if (k instanceof Float) {
                            f2 = k;
                        }
                    }
                    if (f2 != null) {
                        valueOf = f2;
                    }
                } else {
                    valueOf = f3;
                }
            }
        }
        return valueOf.floatValue();
    }

    public final boolean r(String str) {
        Object obj;
        cr3.f(str, AdFbPostKey.AD_POS);
        Boolean bool = Boolean.FALSE;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Boolean bool2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "need_update_millis_when_impression", null);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("need_update_millis_when_impression");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("need_update_millis_when_impression");
                }
            }
            if (obj != null) {
                if (obj instanceof Boolean) {
                    bool2 = obj;
                }
                Boolean bool3 = bool2;
                if (bool3 == null) {
                    ex3 b = ve6.b(Boolean.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                } else {
                    bool = bool3;
                }
            }
        }
        return bool.booleanValue();
    }

    public final boolean s(String str, Bundle bundle) {
        Object obj;
        cr3.f(str, AdFbPostKey.AD_POS);
        Boolean bool = Boolean.FALSE;
        JSONObject n = n(str);
        if (n != null) {
            JSONObject optJSONObject = n.optJSONObject(str);
            Boolean bool2 = null;
            if (optJSONObject != null) {
                cr3.e(optJSONObject, "adPosConfig");
                obj = cu2.c(optJSONObject, "use_old_frequency", bundle);
            } else {
                obj = null;
            }
            if (obj == null) {
                if (optJSONObject != null) {
                    obj = optJSONObject.opt("use_old_frequency");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = n.opt("use_old_frequency");
                }
            }
            if (obj != null) {
                if (obj instanceof Boolean) {
                    bool2 = obj;
                }
                Boolean bool3 = bool2;
                if (bool3 == null) {
                    ex3 b = ve6.b(Boolean.class);
                    if (cr3.a(b, ve6.b(Long.TYPE))) {
                        vq7.o(obj.toString());
                    } else if (cr3.a(b, ve6.b(Integer.TYPE))) {
                        vq7.m(obj.toString());
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        uq7.j(obj.toString());
                    } else if (cr3.a(b, ve6.b(Float.TYPE))) {
                        uq7.k(obj.toString());
                    }
                } else {
                    bool = bool3;
                }
            }
        }
        return bool.booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bu2(String str) {
        this(new JSONObject(str));
        cr3.f(str, "jsonString");
    }
}
