package o;

import android.text.TextUtils;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class b10 extends s7 {
    public final AdsPos b;
    public final int c;

    public b10(gu4 gu4Var, AdsPos adsPos) {
        super(gu4Var);
        this.b = adsPos;
        this.c = v7.m(adsPos);
    }

    @Override // o.s7
    public boolean a() {
        gu4 gu4Var = this.a;
        if (gu4Var != null && !ru0.c(gu4Var.t())) {
            return true;
        }
        return false;
    }

    @Override // o.s7
    public boolean b() {
        b.d h = h();
        if (h != null && h.e > 0) {
            this.a.q(e(h, this.a.t()));
            return true;
        }
        return false;
    }

    public List d(b.d dVar) {
        int i;
        AdFlavor adFlavor;
        Card o2;
        int i2 = dVar.e;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            String str = g() + i3;
            if (i3 < dVar.i.size()) {
                i = ((Integer) dVar.i.get(i3)).intValue();
                adFlavor = AdFlavor.findByFlavor(i);
            } else {
                i = -1;
                adFlavor = null;
            }
            if (adFlavor == null) {
                o2 = v7.n(str, g(), this.c);
            } else {
                o2 = v7.o(str, g(), 28, i);
            }
            arrayList.add(o2);
        }
        return arrayList;
    }

    public final List e(b.d dVar, List list) {
        if (list != null && !list.isEmpty()) {
            k(list);
            f(list, d(dVar), dVar);
            i(list);
        }
        return list;
    }

    public abstract void f(List list, List list2, b.d dVar);

    public String g() {
        return this.b.pos();
    }

    public b.d h() {
        if (!PhoenixApplication.B().m()) {
            return null;
        }
        b.d Z = PhoenixApplication.B().x().Z(g());
        j(Z);
        return Z;
    }

    public final void k(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(g(), v7.a((Card) it2.next()))) {
                it2.remove();
            }
        }
    }

    public void i(List list) {
    }

    public void j(b.d dVar) {
    }
}
