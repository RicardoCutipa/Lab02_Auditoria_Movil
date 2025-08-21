package o;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes4.dex */
public final class xz2 extends RecyclerView.l {
    public final int[] a;
    public final Drawable b;

    public xz2(int[] iArr, Drawable drawable) {
        cr3.f(iArr, "groupStartIndexs");
        cr3.f(drawable, "drawable");
        this.a = iArr;
        this.b = drawable;
    }

    public final boolean f(int i) {
        return ArraysKt___ArraysKt.q(this.a, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int intrinsicHeight;
        cr3.f(rect, "outRect");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        if (!f(recyclerView.getChildAdapterPosition(view)) || (intrinsicHeight = this.b.getIntrinsicHeight()) <= 0) {
            return;
        }
        rect.set(0, intrinsicHeight, 0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        cr3.f(canvas, com.snaptube.player_guide.c.a);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (f(i)) {
                this.b.setBounds(paddingLeft, childAt.getTop() - this.b.getIntrinsicHeight(), width, childAt.getTop());
                this.b.draw(canvas);
            }
        }
    }
}
