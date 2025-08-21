package o;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes2.dex */
public final class to7 extends RecyclerView.l {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final or3 e;
    public final int f;

    public to7(int i, int i2, int i3, boolean z, or3 or3Var) {
        cr3.f(or3Var, "callback");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = or3Var;
        this.f = -2;
    }

    public final int f(int i) {
        if (this.e.a(i)) {
            return this.f;
        }
        int h = this.e.h(i);
        if (h == -1) {
            return i;
        }
        return (i - 1) - h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int i;
        cr3.f(rect, "outRect");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition >= 0 && childAdapterPosition < i) {
            childAdapterPosition = f(childAdapterPosition);
        }
        int i2 = this.f;
        if (childAdapterPosition != i2) {
            int i3 = this.c;
            int i4 = this.a;
            rect.left = ((childAdapterPosition % i3) * i4) / i3;
            rect.right = i4 - ((((childAdapterPosition % i3) + 1) * i4) / i3);
        }
        if (childAdapterPosition == i2) {
            rect.top = 0;
            rect.bottom = 0;
        } else {
            int i5 = this.c;
            if (childAdapterPosition < i5) {
                rect.top = 0;
                rect.bottom = this.b / 2;
            } else if (childAdapterPosition >= (i / i5) * i5) {
                rect.top = this.b / 2;
                rect.bottom = 0;
            } else {
                int i6 = this.b;
                rect.top = i6 / 2;
                rect.bottom = i6 / 2;
            }
        }
        if (this.d) {
            r92.l(rect);
        }
    }
}
