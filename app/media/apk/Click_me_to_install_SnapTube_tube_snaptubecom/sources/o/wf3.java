package o;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.recyclerview.ExposureLinearLayoutManager;
import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes4.dex */
public interface wf3 {
    RecyclerView.LayoutManager a(Context context);

    Card b(SearchResult.Entity entity);

    void c(View view, RecyclerView recyclerView, RecyclerView.Adapter adapter);

    void d(boolean z);

    rx.c e(th3 th3Var, String str, String str2, String str3);

    void f(List list, boolean z, boolean z2, int i);

    List g(List list, boolean z);

    /* loaded from: classes4.dex */
    public static final class a {
        public static void a(wf3 wf3Var, View view, RecyclerView recyclerView, RecyclerView.Adapter adapter) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(recyclerView, "recyclerView");
            cr3.f(adapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        }

        public static List b(wf3 wf3Var, List list, boolean z) {
            cr3.f(list, "cards");
            return list;
        }

        public static RecyclerView.LayoutManager d(wf3 wf3Var, Context context) {
            cr3.f(context, "context");
            return new ExposureLinearLayoutManager(context);
        }

        public static void e(wf3 wf3Var, List list, boolean z, boolean z2, int i) {
            cr3.f(list, "cards");
        }

        public static void c(wf3 wf3Var, boolean z) {
        }
    }
}
