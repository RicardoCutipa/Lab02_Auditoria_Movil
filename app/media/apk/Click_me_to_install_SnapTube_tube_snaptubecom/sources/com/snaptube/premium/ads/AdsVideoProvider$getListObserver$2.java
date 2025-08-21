package com.snaptube.premium.ads;

import com.snaptube.premium.ads.AdsVideoProvider;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.vu0;
import o.vu2;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0001*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "kotlin.jvm.PlatformType", "it", "", "Lcom/snaptube/premium/ads/AdsVideoProvider$b;", "invoke", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class AdsVideoProvider$getListObserver$2 extends Lambda implements vu2 {
    final /* synthetic */ ArrayList<Integer> $positions;
    final /* synthetic */ ArrayList<Integer> $positionsStyle;
    final /* synthetic */ AdsVideoProvider this$0;

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdsVideoProvider.Style.values().length];
            try {
                iArr[AdsVideoProvider.Style.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdsVideoProvider.Style.MINI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdsVideoProvider.Style.COLLECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsVideoProvider$getListObserver$2(ArrayList<Integer> arrayList, AdsVideoProvider adsVideoProvider, ArrayList<Integer> arrayList2) {
        super(1);
        this.$positions = arrayList;
        this.$positionsStyle = arrayList2;
    }

    @Override // o.vu2
    public final List<AdsVideoProvider.b> invoke(ListPageResponse listPageResponse) {
        Card d;
        List<Card> list = listPageResponse.card;
        int size = list != null ? list.size() : 0;
        ProductionEnv.debugLog("AdsVideoProvider", "Fetched " + size + " AdsVideo");
        List<Card> list2 = listPageResponse.card;
        if (list2 != null && !list2.isEmpty()) {
            List<Card> list3 = listPageResponse.card;
            cr3.e(list3, "it.card");
            List M0 = CollectionsKt___CollectionsKt.M0(list3);
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> arrayList2 = this.$positions;
            ArrayList<Integer> arrayList3 = this.$positionsStyle;
            int size2 = arrayList2.size();
            for (int i = 0; i < size2 && !M0.isEmpty(); i++) {
                int i2 = a.a[AdsVideoProvider.a(null, arrayList3, i).ordinal()];
                if (i2 == 1) {
                    Object remove = M0.remove(0);
                    cr3.e(remove, "cards.removeAt(0)");
                    d = AdsVideoProvider.d(null, (Card) remove);
                } else if (i2 == 2) {
                    Object remove2 = M0.remove(0);
                    cr3.e(remove2, "cards.removeAt(0)");
                    d = AdsVideoProvider.e(null, (Card) remove2);
                } else if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                } else {
                    d = AdsVideoProvider.c(null, M0);
                }
                if (d == null) {
                    break;
                }
                Integer num = arrayList2.get(i);
                cr3.e(num, "positions[i]");
                arrayList.add(new AdsVideoProvider.b(num.intValue(), d));
            }
            return arrayList;
        }
        return vu0.j();
    }
}
