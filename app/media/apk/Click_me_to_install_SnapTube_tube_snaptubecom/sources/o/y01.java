package o;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativeNetworkModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.PubnativePriorityRuleModel;
/* loaded from: classes3.dex */
public final class y01 {
    public static final y01 a = new y01();

    /* loaded from: classes3.dex */
    public static final class a implements PubnativeConfigManager.Listener {
        public final /* synthetic */ jh0 a;
        public final /* synthetic */ String b;
        public final /* synthetic */ float c;

        public a(jh0 jh0Var, String str, float f) {
            this.a = jh0Var;
            this.b = str;
            this.c = f;
        }

        @Override // net.pubnative.mediation.config.PubnativeConfigManager.Listener
        public final void onConfigLoaded(PubnativeConfigModel pubnativeConfigModel) {
            dd8 dd8Var = null;
            if (pubnativeConfigModel != null) {
                if (!(!pubnativeConfigModel.isNullOrEmpty())) {
                    pubnativeConfigModel = null;
                }
                if (pubnativeConfigModel != null) {
                    jh0 jh0Var = this.a;
                    String str = this.b;
                    float f = this.c;
                    String str2 = pubnativeConfigModel.version;
                    cr3.e(str2, "it.version");
                    jh0Var.resumeWith(Result.m508constructorimpl(new tp4(str2, y01.a.b(pubnativeConfigModel, str, f))));
                    dd8Var = dd8.a;
                }
            }
            if (dd8Var == null) {
                jh0 jh0Var2 = this.a;
                Result.a aVar = Result.Companion;
                jh0Var2.resumeWith(Result.m508constructorimpl(kotlin.c.a(up4.b(this.b, "pos_no_config", 12, null, 8, null))));
            }
        }
    }

    public final Object a(String str, float f, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        PubnativeConfigManager.getInstance(j78.a()).getConfig(j78.a(), "7ea75bf2a9aedf2f86ae351283c1910cf273643bbf7bc1d9bc490c4f6e5bd0f5", new HashMap(), new a(kh0Var, str, f));
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public final List b(PubnativeConfigModel pubnativeConfigModel, String str, float f) {
        List<PubnativePriorityRuleModel> list;
        List list2;
        sp4 sp4Var;
        List c;
        cr3.f(pubnativeConfigModel, "<this>");
        cr3.f(str, "placementUnit");
        PubnativePlacementModel placement = pubnativeConfigModel.getPlacement(str);
        if (placement != null && (list = placement.priority_rules) != null) {
            if (f >= 0.0f) {
                list2 = list;
            } else {
                list2 = null;
            }
            if (list2 != null && (c = a.c(list2, f)) != null) {
                list = c;
            }
            ArrayList arrayList = new ArrayList();
            for (PubnativePriorityRuleModel pubnativePriorityRuleModel : list) {
                PubnativeNetworkModel network = pubnativeConfigModel.getNetwork(pubnativePriorityRuleModel.network_code);
                if (network != null) {
                    cr3.e(network, "getNetwork(rule.network_code)");
                    String str2 = pubnativePriorityRuleModel.network_code;
                    cr3.e(str2, "rule.network_code");
                    String str3 = network.adapter;
                    if (str3 == null) {
                        str3 = "";
                    } else {
                        cr3.e(str3, "it.adapter ?: \"\"");
                    }
                    sp4Var = new sp4(str2, str3, network.params, pubnativePriorityRuleModel.is_active, tb6.b(pubnativePriorityRuleModel.expected_price, 0.0f), pubnativePriorityRuleModel.priority);
                } else {
                    sp4Var = null;
                }
                if (sp4Var != null) {
                    arrayList.add(sp4Var);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    public final List c(List list, float f) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((PubnativePriorityRuleModel) obj).expected_price >= f) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List<PubnativePriorityRuleModel> list2 = (List) pair.component1();
        List list3 = (List) pair.component2();
        ArrayList arrayList3 = new ArrayList(wu0.t(list2, 10));
        for (PubnativePriorityRuleModel pubnativePriorityRuleModel : list2) {
            PubnativePriorityRuleModel clone = pubnativePriorityRuleModel.clone();
            clone.priority = 1;
            arrayList3.add(clone);
        }
        return CollectionsKt___CollectionsKt.r0(arrayList3, list3);
    }
}
