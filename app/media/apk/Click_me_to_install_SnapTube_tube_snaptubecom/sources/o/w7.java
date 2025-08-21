package o;

import android.text.TextUtils;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public final class w7 {
    public static final w7 a = new w7();

    public final boolean a(Card card, String str) {
        List<CardAnnotation> list;
        if (!ri0.H(card) || (list = card.annotation) == null || !(!list.isEmpty()) || !TextUtils.equals(str, card.annotation.get(0).stringValue)) {
            return false;
        }
        return true;
    }

    public final void b(gu4 gu4Var, String str, boolean z) {
        cr3.f(str, "placementId");
        if (gu4Var == null) {
            return;
        }
        List t = gu4Var.t();
        if (ru0.c(t)) {
            return;
        }
        LinkedList linkedList = new LinkedList(t);
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            Card card = (Card) it2.next();
            cr3.e(card, "card");
            if (a(card, str)) {
                linkedList.remove(card);
                gu4Var.J(linkedList, z);
                return;
            }
        }
        int size = linkedList.size();
        for (int i = 0; i < size; i++) {
            Card card2 = (Card) linkedList.get(i);
            cr3.e(card2, "card");
            Card d = d(card2, str);
            if (d != null) {
                linkedList.remove(i);
                linkedList.add(i, d);
                gu4Var.J(linkedList, z);
                return;
            }
        }
    }

    public final void c(gu4 gu4Var, int i) {
        if (gu4Var == null) {
            return;
        }
        List t = gu4Var.t();
        if (ru0.c(t)) {
            return;
        }
        LinkedList linkedList = new LinkedList(t);
        if (i >= 0 && i < linkedList.size()) {
            linkedList.remove(i);
            gu4Var.J(linkedList, gu4Var.v());
        }
    }

    public final Card d(Card card, String str) {
        List<Card> list = card.subcard;
        if (ru0.c(list)) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            Card card2 = list.get(i);
            cr3.e(card2, "child");
            if (a(card2, str) || d(card2, str) != null) {
                LinkedList linkedList = new LinkedList(list);
                linkedList.remove(i);
                return card.newBuilder().subcard(linkedList).build();
            }
        }
        return null;
    }
}
