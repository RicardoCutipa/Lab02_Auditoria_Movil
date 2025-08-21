package com.snaptube.premium.ads.utils;

import com.snaptube.premium.ads.b;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.bp0;
import o.cr3;
import o.dd8;
import o.gu4;
import o.jv2;
import o.li0;
import o.v7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class AdCardInsertKt {
    public static final boolean a(int i, int i2, List list, b.d dVar, final gu4 gu4Var) {
        cr3.f(list, "adCards");
        cr3.f(dVar, "config");
        cr3.f(gu4Var, PubnativeInsightCrashModel.ERROR_ADAPTER);
        List t = gu4Var.t();
        cr3.e(t, "currentCards");
        return c(i, i2, t, list, dVar, new jv2() { // from class: com.snaptube.premium.ads.utils.AdCardInsertKt$insertCycleAdCard$2
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), (Card) obj2);
                return dd8.a;
            }

            public final void invoke(int i3, Card card) {
                String e = v7.e(card);
                ProductionEnv.d("feed_stream_insert", "插入列表 位置：" + i3 + ", placementID: " + e);
                gu4 gu4Var2 = gu4.this;
                cr3.e(card, "card");
                gu4Var2.k(i3, li0.f(card).k());
            }
        });
    }

    public static final boolean b(int i, final List list, List list2, b.d dVar) {
        cr3.f(list, "currentCards");
        cr3.f(list2, "adCards");
        cr3.f(dVar, "config");
        return c(i, list.size() - 1, list, list2, dVar, new jv2() { // from class: com.snaptube.premium.ads.utils.AdCardInsertKt$insertCycleAdCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), (Card) obj2);
                return dd8.a;
            }

            public final void invoke(int i2, @NotNull Card card) {
                cr3.f(card, "card");
                String e = v7.e(card);
                ProductionEnv.d("feed_stream_insert", "插入列表 位置：" + i2 + ", placementID: " + e);
                List<Card> list3 = list;
                Card k = li0.f(card).k();
                cr3.e(k, "card.newCardBuilder().build()");
                list3.add(i2, k);
            }
        });
    }

    public static final boolean c(int i, int i2, List list, List list2, b.d dVar, jv2 jv2Var) {
        cr3.f(list, "currentCards");
        cr3.f(list2, "adCards");
        cr3.f(dVar, "config");
        cr3.f(jv2Var, "addCardAction");
        int i3 = dVar.k;
        ProductionEnv.d("feed_stream_insert", "插入列表开始，间隔：" + i3);
        boolean z = false;
        if (dVar.k > 0 && !list.isEmpty() && !list2.isEmpty() && i >= 0 && i <= list.size() - 1 && i2 >= 0 && i2 <= list.size() - 1 && i2 >= i) {
            bp0 a = bp0.d.a(list2);
            int i4 = i + dVar.k + 1;
            while (i4 < list.size() && i4 <= i2) {
                jv2Var.invoke(Integer.valueOf(i4), a.b());
                i4 += dVar.k + 1;
                i2++;
                z = true;
            }
        }
        return z;
    }
}
