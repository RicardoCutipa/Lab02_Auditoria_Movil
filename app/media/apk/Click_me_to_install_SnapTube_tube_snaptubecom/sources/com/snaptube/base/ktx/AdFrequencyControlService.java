package com.snaptube.base.ktx;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.base.ktx.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.b;
import kotlin.c;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.i14;
import o.i9;
import o.ke;
import o.n83;
import o.nf1;
import o.qi4;
import o.tu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdFrequencyControlService {
    public static final a f = new a(null);
    public static final i14 g = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final AdFrequencyControlService invoke() {
            return new AdFrequencyControlService();
        }
    });
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$adsManager$2
        @Override // o.tu2
        public final n83 invoke() {
            return ke.a(GlobalConfig.getAppContext());
        }
    });
    public final i14 b = b.b(new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$prefixPattern$2
        @Override // o.tu2
        @NotNull
        public final Regex invoke() {
            return new Regex("^[^#]+");
        }
    });
    public final i14 c = b.b(new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$suffixPattern$2
        @Override // o.tu2
        @NotNull
        public final Regex invoke() {
            return new Regex("[^_]+$");
        }
    });
    public final i14 d = b.b(new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$rules$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentHashMap<i9, List<a>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public final i14 e = b.b(new tu2() { // from class: com.snaptube.base.ktx.AdFrequencyControlService$cache$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentHashMap<i9, AdFrequencyControlData> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final AdFrequencyControlService a() {
            return (AdFrequencyControlService) AdFrequencyControlService.g.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static /* synthetic */ boolean c(AdFrequencyControlService adFrequencyControlService, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = AdBlockRuleConfigKt.DEFAULT_ALL_REGION;
        }
        return adFrequencyControlService.b(str, str2);
    }

    public final boolean b(String str, String str2) {
        cr3.f(str, "placementId");
        cr3.f(str2, "networkCode");
        ProductionEnv.d("AdFrequencyControlService", "request " + str + ", " + str2);
        if (e().m()) {
            Object j = j(str, str2);
            c.b(j);
            if (!((Boolean) j).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final Object d(i9 i9Var) {
        Object putIfAbsent;
        List<com.snaptube.base.ktx.a> list = (List) h().get(i9Var);
        if (list != null) {
            for (com.snaptube.base.ktx.a aVar : list) {
                ConcurrentHashMap f2 = f();
                Object obj = f2.get(i9Var);
                if (obj == null && (putIfAbsent = f2.putIfAbsent(i9Var, (obj = new AdFrequencyControlData(i9Var)))) != null) {
                    obj = putIfAbsent;
                }
                AdFrequencyControlData adFrequencyControlData = (AdFrequencyControlData) obj;
                if (aVar instanceof a.c) {
                    int b = adFrequencyControlData.b();
                    a.c cVar = (a.c) aVar;
                    int b2 = cVar.b();
                    ProductionEnv.d("AdFrequencyControlService", "Launch " + b + ", limit: " + b2);
                    if (adFrequencyControlData.b() >= cVar.b()) {
                        Result.a aVar2 = Result.Companion;
                        AdFrequencyControlType a2 = aVar.a();
                        int b3 = adFrequencyControlData.b();
                        int b4 = cVar.b();
                        return Result.m508constructorimpl(c.a(new AdFrequencyControlException("trigger " + a2 + "'s Launch frequency control cause of " + b3 + " >= " + b4)));
                    }
                } else if (aVar instanceof a.C0377a) {
                    adFrequencyControlData.f();
                    int a3 = adFrequencyControlData.a();
                    a.C0377a c0377a = (a.C0377a) aVar;
                    int b5 = c0377a.b();
                    ProductionEnv.d("AdFrequencyControlService", "Day " + a3 + ", limit: " + b5);
                    if (adFrequencyControlData.a() >= c0377a.b()) {
                        Result.a aVar3 = Result.Companion;
                        AdFrequencyControlType a4 = aVar.a();
                        int a5 = adFrequencyControlData.a();
                        int b6 = c0377a.b();
                        return Result.m508constructorimpl(c.a(new AdFrequencyControlException("trigger " + a4 + "'s Day frequency control cause of " + a5 + " >= " + b6)));
                    }
                } else if (aVar instanceof a.b) {
                    long currentTimeMillis = (System.currentTimeMillis() / TimeUnit.SECONDS.toMillis(1L)) - adFrequencyControlData.c();
                    a.b bVar = (a.b) aVar;
                    int b7 = bVar.b();
                    ProductionEnv.d("AdFrequencyControlService", "Interval " + currentTimeMillis + ", limit: " + b7);
                    if (currentTimeMillis < bVar.b()) {
                        Result.a aVar4 = Result.Companion;
                        AdFrequencyControlType a6 = aVar.a();
                        int b8 = bVar.b();
                        return Result.m508constructorimpl(c.a(new AdFrequencyControlException("trigger " + a6 + "'s Interval frequency control cause of " + currentTimeMillis + " < " + b8)));
                    }
                } else {
                    continue;
                }
            }
        }
        Result.a aVar5 = Result.Companion;
        return Result.m508constructorimpl(Boolean.TRUE);
    }

    public final n83 e() {
        return (n83) this.a.getValue();
    }

    public final ConcurrentHashMap f() {
        return (ConcurrentHashMap) this.e.getValue();
    }

    public final Regex g() {
        return (Regex) this.b.getValue();
    }

    public final ConcurrentHashMap h() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    public final Regex i() {
        return (Regex) this.c.getValue();
    }

    public final Object j(String str, String str2) {
        i9 i9Var = new i9(str, str2);
        Result result = null;
        if (!k(i9Var)) {
            i9Var = null;
        }
        if (i9Var != null) {
            Result m507boximpl = Result.m507boximpl(d(i9Var));
            if (Result.m513isFailureimpl(m507boximpl.m516unboximpl())) {
                result = m507boximpl;
            }
            if (result != null) {
                return result.m516unboximpl();
            }
        }
        Result.a aVar = Result.Companion;
        return Result.m508constructorimpl(Boolean.TRUE);
    }

    public final boolean k(i9 i9Var) {
        if (!h().containsKey(i9Var)) {
            h().put(i9Var, m(i9Var));
        }
        List list = (List) h().get(i9Var);
        if (list != null) {
            return !list.isEmpty();
        }
        return false;
    }

    public final boolean l(PubnativeAdModel pubnativeAdModel) {
        String networkCode;
        String adPos = pubnativeAdModel.getAdPos();
        if (adPos != null && adPos.length() != 0 && (networkCode = pubnativeAdModel.getNetworkCode()) != null && networkCode.length() != 0) {
            return true;
        }
        return false;
    }

    public final List m(i9 i9Var) {
        ArrayList arrayList = new ArrayList();
        if (!cr3.a(i9Var.b(), AdBlockRuleConfigKt.DEFAULT_ALL_REGION)) {
            arrayList.addAll(p(new i9(i9Var.a(), AdBlockRuleConfigKt.DEFAULT_ALL_REGION), AdFrequencyControlType.Position));
            arrayList.addAll(p(i9Var, AdFrequencyControlType.Source));
        } else {
            arrayList.addAll(p(i9Var, AdFrequencyControlType.Position));
        }
        return arrayList;
    }

    public final List n(String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        if (!wq7.M(str, "{", false, 2, null) || !wq7.w(str, "}", false, 2, null)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = 0;
        while (true) {
            charSequence = "";
            if (i >= length) {
                charSequence2 = "";
                break;
            } else if (str.charAt(i) == '{') {
                i++;
            } else {
                charSequence2 = str.subSequence(i, str.length());
                break;
            }
        }
        String obj = charSequence2.toString();
        if (obj == null) {
            return null;
        }
        int length2 = obj.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i2 = length2 - 1;
                if (obj.charAt(length2) == '}') {
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                } else {
                    charSequence = obj.subSequence(0, length2 + 1);
                    break;
                }
            }
        }
        String obj2 = charSequence.toString();
        if (obj2 == null) {
            return null;
        }
        return StringsKt__StringsKt.B0(obj2, new char[]{','}, false, 0, 6, null);
    }

    public final void o(String str, String str2) {
        Object putIfAbsent;
        Object putIfAbsent2;
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(str2, "networkCode");
        ProductionEnv.d("AdFrequencyControlService", "markImpression adPos " + str + ", " + str2);
        if (str.length() > 0 && k(new i9(str, AdBlockRuleConfigKt.DEFAULT_ALL_REGION))) {
            i9 i9Var = new i9(str, AdBlockRuleConfigKt.DEFAULT_ALL_REGION);
            ConcurrentHashMap f2 = f();
            Object obj = f2.get(i9Var);
            if (obj == null && (putIfAbsent2 = f2.putIfAbsent(i9Var, (obj = new AdFrequencyControlData(i9Var)))) != null) {
                obj = putIfAbsent2;
            }
            ((AdFrequencyControlData) obj).d();
        }
        if (str.length() > 0 && str2.length() > 0 && k(new i9(str, str2))) {
            i9 i9Var2 = new i9(str, str2);
            ConcurrentHashMap f3 = f();
            Object obj2 = f3.get(i9Var2);
            if (obj2 == null && (putIfAbsent = f3.putIfAbsent(i9Var2, (obj2 = new AdFrequencyControlData(i9Var2)))) != null) {
                obj2 = putIfAbsent;
            }
            ((AdFrequencyControlData) obj2).d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List p(o.i9 r8, com.snaptube.base.ktx.AdFrequencyControlType r9) {
        /*
            r7 = this;
            o.n83 r0 = r7.e()
            java.lang.String r1 = r8.a()
            java.lang.String r2 = r8.b()
            java.lang.String r3 = "global"
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 != 0) goto L1d
            java.lang.String r2 = r8.b()
            java.lang.String r2 = r7.r(r2)
            goto L21
        L1d:
            java.lang.String r2 = r8.b()
        L21:
            java.lang.String r0 = r0.c(r1, r2)
            java.lang.String r1 = "it"
            o.cr3.e(r0, r1)
            int r1 = r0.length()
            r2 = 0
            if (r1 <= 0) goto L32
            goto L33
        L32:
            r0 = r2
        L33:
            if (r0 == 0) goto La5
            java.util.List r0 = r7.n(r0)
            if (r0 == 0) goto La5
            r1 = 3
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.C0(r0, r1)
            if (r0 == 0) goto La5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L4c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto La9
            java.lang.Object r4 = r0.next()
            int r5 = r3 + 1
            if (r3 >= 0) goto L5d
            o.vu0.s()
        L5d:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.CharSequence r4 = kotlin.text.StringsKt__StringsKt.a1(r4)
            java.lang.String r4 = r4.toString()
            java.lang.Integer r4 = o.vq7.m(r4)
            if (r4 == 0) goto L9d
            int r6 = r4.intValue()
            if (r6 < 0) goto L74
            goto L75
        L74:
            r4 = r2
        L75:
            if (r4 == 0) goto L9d
            int r4 = r4.intValue()
            if (r3 == 0) goto L97
            r6 = 1
            if (r3 == r6) goto L91
            r6 = 2
            if (r3 != r6) goto L89
            com.snaptube.base.ktx.a$b r3 = new com.snaptube.base.ktx.a$b
            r3.<init>(r9, r8, r4)
            goto L9e
        L89:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Index out of boundary, only 3 params is supported currently."
            r8.<init>(r9)
            throw r8
        L91:
            com.snaptube.base.ktx.a$c r3 = new com.snaptube.base.ktx.a$c
            r3.<init>(r9, r4)
            goto L9e
        L97:
            com.snaptube.base.ktx.a$a r3 = new com.snaptube.base.ktx.a$a
            r3.<init>(r9, r4)
            goto L9e
        L9d:
            r3 = r2
        L9e:
            if (r3 == 0) goto La3
            r1.add(r3)
        La3:
            r3 = r5
            goto L4c
        La5:
            java.util.List r1 = o.vu0.j()
        La9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.base.ktx.AdFrequencyControlService.p(o.i9, com.snaptube.base.ktx.AdFrequencyControlType):java.util.List");
    }

    public final boolean q(PubnativeAdModel pubnativeAdModel) {
        cr3.f(pubnativeAdModel, "data");
        if (l(pubnativeAdModel) && e().M()) {
            String adPos = pubnativeAdModel.getAdPos();
            cr3.e(adPos, "data.adPos");
            String networkCode = pubnativeAdModel.getNetworkCode();
            cr3.e(networkCode, "data.networkCode");
            if (Result.m513isFailureimpl(j(adPos, networkCode))) {
                return true;
            }
        }
        return false;
    }

    public final String r(String str) {
        String value;
        qi4 find$default = Regex.find$default(g(), str, 0, 2, null);
        String str2 = "";
        String str3 = (find$default == null || (str3 = find$default.getValue()) == null) ? "" : "";
        qi4 find$default2 = Regex.find$default(i(), str, 0, 2, null);
        if (find$default2 != null && (value = find$default2.getValue()) != null) {
            str2 = value;
        }
        return str3 + "-" + str2;
    }
}
