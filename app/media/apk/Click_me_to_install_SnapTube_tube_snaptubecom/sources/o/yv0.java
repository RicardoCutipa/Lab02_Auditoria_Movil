package o;

import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.ads.utils.AdCardInsertKt;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
/* loaded from: classes3.dex */
public class yv0 extends b10 {
    public yv0(gu4 gu4Var, AdsPos adsPos) {
        super(gu4Var, adsPos);
    }

    @Override // o.b10
    public void f(List list, List list2, b.d dVar) {
        ln3 c = v7.c(this.b.pos(), list.size(), dVar);
        List a = c.a();
        int b = c.b();
        for (int i = 0; i < a.size(); i++) {
            list.add(((Integer) a.get(i)).intValue(), (Card) list2.get(i));
        }
        if (list2.size() > 1) {
            AdCardInsertKt.b(b, list, list2.subList(1, list2.size()), dVar);
        }
    }
}
