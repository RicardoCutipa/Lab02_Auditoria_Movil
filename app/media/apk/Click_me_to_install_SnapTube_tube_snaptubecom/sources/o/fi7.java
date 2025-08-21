package o;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.wandoujia.base.R$bool;
/* loaded from: classes4.dex */
public final class fi7 extends RecyclerView.l {
    public final int a;
    public final boolean b;
    public final int c;

    public /* synthetic */ fi7(int i, boolean z, int i2, int i3, nf1 nf1Var) {
        this(i, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i2);
    }

    public final boolean f(int i, int i2, int i3) {
        int i4 = i3 % i2;
        if (i4 == 0) {
            if (i >= i3 - i2) {
                return true;
            }
            return false;
        } else if (i >= i3 - i4) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean g(int i, RecyclerView recyclerView) {
        cr3.f(recyclerView, "parent");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            cr3.c(adapter);
            int itemCount = adapter.getItemCount();
            if ((itemCount - i) - 1 >= spanCount) {
                return false;
            }
            return f(i, spanCount, itemCount);
        } else if (!(layoutManager instanceof LinearLayoutManager)) {
            return false;
        } else {
            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
            cr3.c(adapter2);
            if (i != adapter2.getItemCount() - 1) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        cr3.f(rect, "outRect");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (!g(childAdapterPosition, recyclerView) || this.b) {
            rect.bottom = (int) mp3.a(this.a);
        }
        if (!h(childAdapterPosition, recyclerView) || this.b) {
            if (!i(view)) {
                rect.right = (int) mp3.a(this.c);
            } else {
                rect.left = (int) mp3.a(this.c);
            }
        }
    }

    public final boolean h(int i, RecyclerView recyclerView) {
        cr3.f(recyclerView, "parent");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            if ((i + 1) % ((GridLayoutManager) layoutManager).getSpanCount() == 0) {
                return true;
            }
            return false;
        } else if (layoutManager instanceof LinearLayoutManager) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean i(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return view.getResources().getBoolean(R$bool.is_right_to_left);
    }

    public fi7(int i, boolean z, int i2) {
        this.a = i;
        this.b = z;
        this.c = i2;
    }
}
