package o;

import android.util.SparseArray;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.ads.utils.AdCardInsertKt;
import com.snaptube.premium.app.PhoenixApplication;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class v7 {
    public static MixedListFragment.k a = new a();

    /* loaded from: classes4.dex */
    public class a implements MixedListFragment.k {
        @Override // com.snaptube.mixed_list.fragment.MixedListFragment.k
        public void a(gu4 gu4Var, RxBus.d dVar) {
            if (!PhoenixApplication.B().m() && gu4Var != null && gu4Var.getItemCount() != 0) {
                for (int i = 0; i < gu4Var.t().size(); i++) {
                    if (ri0.H((Card) gu4Var.t().get(i))) {
                        gu4Var.y(i);
                    }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdsPos.values().length];
            a = iArr;
            try {
                iArr[AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AdsPos.NATIVE_YOUTUBE_FEEDSTREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static String a(Card card) {
        return g(40003, card);
    }

    public static ln3 b(String str, int i, b.d dVar, int i2) {
        return d(str, i, dVar, i2);
    }

    public static ln3 c(String str, int i, b.d dVar) {
        return d(str, i, dVar, 0);
    }

    public static ln3 d(String str, int i, b.d dVar, int i2) {
        int i3 = dVar.e;
        int i4 = dVar.a + i2;
        int i5 = dVar.b;
        List list = dVar.c;
        if (list == null) {
            list = new ArrayList();
        }
        while (list.size() < i3) {
            list.add(Integer.valueOf(i5));
        }
        int i6 = dVar.e;
        String[] strArr = new String[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            strArr[i7] = str + i7;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        int i8 = i4;
        int i9 = 0;
        while (i4 < i && i9 < i3) {
            arrayList.add(Integer.valueOf(i4));
            sparseArray.put(i4, strArr[i9]);
            int intValue = ((Integer) list.get(i9)).intValue() + 1 + i4;
            i9++;
            i8 = i4;
            i4 = intValue;
        }
        return new ln3(i8, arrayList, sparseArray);
    }

    public static String e(Card card) {
        return g(20016, card);
    }

    public static Map f(Card card) {
        CardAnnotation next;
        if (!ri0.H(card)) {
            return null;
        }
        List<CardAnnotation> list = card.annotation;
        if (list != null) {
            try {
                Iterator<CardAnnotation> it2 = list.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    if (next.annotationId.intValue() == 30002) {
                    }
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
        return (Map) g03.a(next.stringValue, HashMap.class);
    }

    public static String g(int i, Card card) {
        List<CardAnnotation> list;
        if (ri0.H(card) && (list = card.annotation) != null) {
            for (CardAnnotation cardAnnotation : list) {
                if (cardAnnotation.annotationId.intValue() == i) {
                    return cardAnnotation.stringValue;
                }
            }
        }
        return null;
    }

    public static void h(gu4 gu4Var, String str, b.d dVar, int i, boolean z) {
        List t = gu4Var.t();
        if (t != null && !t.isEmpty()) {
            i(gu4Var, str, dVar, i, z, 0, t.size() - 1);
        }
    }

    public static void i(gu4 gu4Var, String str, b.d dVar, int i, boolean z, int i2, int i3) {
        int i4;
        Card card;
        int i5;
        int i6 = i2;
        List t = gu4Var.t();
        if (t != null && !t.isEmpty()) {
            int i7 = i3;
            if (l(i7, t.size()) || l(i6, t.size()) || !PhoenixApplication.B().m() || (i4 = dVar.e) <= 0) {
                return;
            }
            String[] strArr = new String[i4];
            for (int i8 = 0; i8 < i4; i8++) {
                strArr[i8] = str + String.valueOf(i8);
            }
            HashSet hashSet = new HashSet(Arrays.asList(strArr));
            HashMap hashMap = new HashMap();
            for (int i9 = 0; i9 < t.size(); i9++) {
                Card card2 = (Card) t.get(i9);
                String g = g(20016, card2);
                if (hashSet.contains(g)) {
                    hashMap.put(g, card2);
                }
            }
            int size = t.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (((Card) t.get(size)).cardId.intValue() == 1005) {
                        break;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            ln3 b2 = b(str, t.size(), dVar, i6);
            List a2 = b2.a();
            SparseArray c = b2.c();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i6 < t.size() && i6 <= i7 && (size < 0 || i6 <= size + 1)) {
                Card card3 = (Card) t.get(i6);
                boolean H = ri0.H(card3);
                if (card3.cardId.intValue() == 29) {
                    H = false;
                }
                boolean contains = a2.contains(Integer.valueOf(i6));
                if (contains) {
                    String str2 = (String) c.get(i6);
                    card = (Card) hashMap.get(str2);
                    if (card == null) {
                        int indexOf = a2.indexOf(Integer.valueOf(i6));
                        if (dVar.i.size() > indexOf && indexOf >= 0) {
                            i5 = ((Integer) dVar.i.get(indexOf)).intValue();
                        } else {
                            i5 = -1;
                        }
                        AdFlavor findByFlavor = AdFlavor.findByFlavor(i5);
                        if (findByFlavor == null) {
                            findByFlavor = AdFlavor.findByFlavor(dVar.h);
                        }
                        if (findByFlavor != null) {
                            card = o(str2, str, 28, i5);
                        } else {
                            card = n(str2, str, i);
                        }
                    }
                } else {
                    card = null;
                }
                Card card4 = card;
                if (H && !contains) {
                    gu4Var.y(i6);
                    i6--;
                    i7--;
                } else if (H && contains) {
                    gu4Var.L(i6, card4);
                    arrayList.add(card4);
                    i10 = i6;
                } else if (!H && contains) {
                    gu4Var.k(i6, card4);
                    i7++;
                    arrayList.add(card4);
                    i10 = i6;
                    i6++;
                }
                i6++;
            }
            if (arrayList.size() > 1) {
                AdCardInsertKt.a(i10, i7, arrayList.subList(1, arrayList.size()), dVar, gu4Var);
            }
        }
    }

    public static void j(gu4 gu4Var, String str, b.d dVar, int i, boolean z, int i2) {
        List t = gu4Var.t();
        if (ru0.c(t)) {
            return;
        }
        i(gu4Var, str, dVar, i, z, i2, t.size() - 1);
    }

    public static void k(gu4 gu4Var, String str) {
        List t = gu4Var.t();
        if (t == null || t.size() == 0 || !PhoenixApplication.B().m()) {
            return;
        }
        int b0 = PhoenixApplication.B().x().b0(str);
        if (AdFlavor.findByFlavor(b0) == null) {
            return;
        }
        Card o2 = o(str, str, 28, b0);
        Iterator it2 = t.iterator();
        int i = 0;
        int i2 = 0;
        while (it2.hasNext()) {
            Card card = (Card) it2.next();
            if (card.cardId.intValue() == 28) {
                it2.remove();
            } else if (i <= 0 && 1023 == card.cardId.intValue()) {
                i = i2 + 1;
            } else {
                i2++;
            }
        }
        gu4Var.k(i, o2);
    }

    public static boolean l(int i, int i2) {
        if (i < 0 || i > i2 - 1) {
            return true;
        }
        return false;
    }

    public static int m(AdsPos adsPos) {
        int i = b.a[adsPos.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 28;
            }
            throw new IllegalArgumentException("Can't find CardId for AdsPos: " + adsPos);
        }
        return 9005;
    }

    public static Card n(String str, String str2, int i) {
        return p(str, str2, i, null, -1, null, null);
    }

    public static Card o(String str, String str2, int i, int i2) {
        return p(str, str2, i, null, i2, null, null);
    }

    public static Card p(String str, String str2, int i, Map map, int i2, List list, List list2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation(20016, str, null, null, null, null));
        arrayList.add(new CardAnnotation(40002, null, Integer.valueOf(i2), null, null, null));
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        arrayList.add(new CardAnnotation(40003, str2, Integer.valueOf(i2), null, null, null));
        if (map != null) {
            try {
                arrayList.add(new CardAnnotation(Integer.valueOf((int) Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE), g03.e(map), null, null, null, null));
            } catch (Throwable unused) {
            }
        }
        Card.Builder independentContainer = new Card.Builder().cardId(Integer.valueOf(i)).annotation(arrayList).setIndependentContainer(true);
        if (list != null) {
            independentContainer.subcard(list);
        }
        return independentContainer.build();
    }
}
