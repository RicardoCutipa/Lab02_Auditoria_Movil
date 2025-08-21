package o;

import android.view.View;
import com.snaptube.ads.R$id;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public interface bd3 {

    /* loaded from: classes3.dex */
    public static class a {
        public static List a(bd3 bd3Var, boolean z) {
            ArrayList arrayList = new ArrayList();
            if (bd3Var != null) {
                int[] ctaIds = bd3Var.getCtaIds();
                if (z && bd3Var.t()) {
                    ctaIds = new int[]{R$id.nativeAdCallToAction};
                }
                if (ctaIds != null) {
                    for (int i : ctaIds) {
                        View findViewById = ((View) bd3Var).findViewById(i);
                        if (findViewById != null) {
                            arrayList.add(findViewById);
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    boolean e();

    int[] getCtaIds();

    String getPlacementAlias();

    boolean t();
}
