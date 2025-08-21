package o;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class b44 {
    public static final boolean a(ListPageResponse listPageResponse) {
        List<Card> list;
        if (listPageResponse != null) {
            list = listPageResponse.card;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }
}
