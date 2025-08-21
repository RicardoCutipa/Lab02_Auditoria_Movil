package o;

import android.net.Uri;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public final class zt7 {
    public static final zt7 a = new zt7();
    public static final HashMap b = new HashMap();

    public static final String c(NetworkMixedListFragment networkMixedListFragment, int i) {
        cr3.f(networkMixedListFragment, "fragment");
        String fragment = networkMixedListFragment.toString();
        cr3.e(fragment, "fragment.toString()");
        String m = networkMixedListFragment.m();
        if (m == null) {
            m = "";
        }
        Uri.Builder buildUpon = Uri.parse(m).buildUpon();
        cr3.e(buildUpon, "parse(fragment.url ?: \"\")\n      .buildUpon()");
        String uri = kf8.c(buildUpon, "scene", "stream_detail").build().toString();
        cr3.e(uri, "parse(fragment.url ?: \"\"…build()\n      .toString()");
        List t = networkMixedListFragment.o3().t();
        cr3.e(t, "fragment.adapter.cards");
        t34 t34Var = new t34(fragment, uri, CollectionsKt___CollectionsKt.M0(t), i, networkMixedListFragment.U4());
        b.put(fragment, t34Var);
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("SyncListHelper", "put <-- " + t34Var);
        }
        return fragment;
    }

    public static final void g(RecyclerView recyclerView, t34 t34Var) {
        cr3.f(recyclerView, "$this_apply");
        cr3.f(t34Var, "$listInfo");
        if (!ViewCompat.isAttachedToWindow(recyclerView)) {
            return;
        }
        recyclerView.scrollToPosition(t34Var.b());
    }

    public final t34 b(String str) {
        cr3.f(str, "key");
        return (t34) b.get(str);
    }

    public final void d(String str, t34 t34Var) {
        cr3.f(str, "key");
        cr3.f(t34Var, "listInfo");
        HashMap hashMap = b;
        hashMap.put(str, t34Var);
        if (ProductionEnv.isLoggable()) {
            int size = hashMap.size();
            ProductionEnv.d("SyncListHelper", "putListInfoFromKey() --> list size: " + size + ", key: " + str + ", listInfo:" + t34Var);
        }
    }

    public final void e(String str) {
        cr3.f(str, "key");
        t34 t34Var = (t34) b.remove(str);
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("SyncListHelper", "remove --> listInfo:" + t34Var);
        }
    }

    public final void f(NetworkMixedListFragment networkMixedListFragment, final t34 t34Var, boolean z) {
        Integer num;
        final RecyclerView w3;
        List t;
        cr3.f(networkMixedListFragment, "fragment");
        cr3.f(t34Var, "listInfo");
        if (!networkMixedListFragment.O3() && !networkMixedListFragment.y4()) {
            gu4 o3 = networkMixedListFragment.o3();
            if (o3 != null && (t = o3.t()) != null) {
                num = Integer.valueOf(t.size());
            } else {
                num = null;
            }
            int size = t34Var.a().size();
            ProductionEnv.debugLog("SyncListHelper", "Sync.  currentCardSize:" + num + ", newCardSize:" + size);
            networkMixedListFragment.g5(t34Var.c());
            networkMixedListFragment.n4(Boolean.valueOf(t34Var.d()));
            networkMixedListFragment.o3().J(t34Var.a(), t34Var.d());
            if (t34Var.b() >= 0 && (w3 = networkMixedListFragment.w3()) != null) {
                if (z) {
                    w3.smoothScrollToPosition(t34Var.b());
                    q18.a.postDelayed(new Runnable() { // from class: o.yt7
                        @Override // java.lang.Runnable
                        public final void run() {
                            zt7.g(RecyclerView.this, t34Var);
                        }
                    }, 200L);
                    return;
                }
                w3.scrollToPosition(t34Var.b());
                return;
            }
            return;
        }
        ProductionEnv.debugLog("SyncListHelper", "Sync list unnecessary. The fragment is refreshing.");
    }
}
