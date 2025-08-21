package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dayuwuxian.safebox.R$id;
import com.recyclerview_fastscroll.views.FastScrollRecyclerView;
/* loaded from: classes2.dex */
public final class qr2 implements es8 {
    public final FrameLayout a;
    public final dd6 b;
    public final t04 c;
    public final c14 d;
    public final ProgressBar e;
    public final SwipeRefreshLayout f;
    public final FastScrollRecyclerView g;

    public qr2(FrameLayout frameLayout, dd6 dd6Var, t04 t04Var, c14 c14Var, ProgressBar progressBar, SwipeRefreshLayout swipeRefreshLayout, FastScrollRecyclerView fastScrollRecyclerView) {
        this.a = frameLayout;
        this.b = dd6Var;
        this.c = t04Var;
        this.d = c14Var;
        this.e = progressBar;
        this.f = swipeRefreshLayout;
        this.g = fastScrollRecyclerView;
    }

    public static qr2 a(View view) {
        int i = R$id.bt_reback_top;
        View a = fs8.a(view, i);
        if (a != null) {
            dd6 a2 = dd6.a(a);
            i = R$id.lay_empty;
            View a3 = fs8.a(view, i);
            if (a3 != null) {
                t04 a4 = t04.a(a3);
                i = R$id.layout_lock_tip;
                View a5 = fs8.a(view, i);
                if (a5 != null) {
                    c14 a6 = c14.a(a5);
                    i = R$id.pb_loading;
                    ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
                    if (progressBar != null) {
                        i = R$id.refresh_fragment_media_list_refresh;
                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) fs8.a(view, i);
                        if (swipeRefreshLayout != null) {
                            i = R$id.rv_media;
                            FastScrollRecyclerView fastScrollRecyclerView = (FastScrollRecyclerView) fs8.a(view, i);
                            if (fastScrollRecyclerView != null) {
                                return new qr2((FrameLayout) view, a2, a4, a6, progressBar, swipeRefreshLayout, fastScrollRecyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
