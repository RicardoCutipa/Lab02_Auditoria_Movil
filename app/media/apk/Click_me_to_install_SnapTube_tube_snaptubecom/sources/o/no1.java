package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.base.ui.R$drawable;
/* loaded from: classes2.dex */
public final class no1 extends RecyclerView.l {
    public final oo1 a;
    public Drawable b;
    public int c;

    public no1(Context context, oo1 oo1Var) {
        cr3.f(context, "context");
        cr3.f(oo1Var, "callback");
        this.a = oo1Var;
        this.c = (int) mp3.a(16);
        this.b = ContextCompat.getDrawable(context, R$drawable.recycler_view_divider);
    }

    public final boolean f(View view, RecyclerView recyclerView) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition <= 0 || !this.a.b(childAdapterPosition) || !this.a.a(childAdapterPosition + 1)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        cr3.f(rect, "outRect");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        if (f(view, recyclerView)) {
            rect.bottom = (int) mp3.a(20);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        int i;
        cr3.f(canvas, com.snaptube.player_guide.c.a);
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        int paddingLeft = recyclerView.getPaddingLeft() + this.c;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.c;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            cr3.e(childAt, "child");
            if (f(childAt, recyclerView)) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                cr3.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.m mVar = (RecyclerView.m) layoutParams;
                if (i2 != childCount - 1) {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin + ((int) mp3.a(8));
                    Drawable drawable = this.b;
                    if (drawable != null) {
                        i = drawable.getIntrinsicHeight();
                    } else {
                        i = 0;
                    }
                    int i3 = i + bottom;
                    Drawable drawable2 = this.b;
                    if (drawable2 != null) {
                        drawable2.setAlpha((int) (childAt.getAlpha() * 255));
                    }
                    Drawable drawable3 = this.b;
                    if (drawable3 != null) {
                        drawable3.setBounds(paddingLeft, bottom + ((int) childAt.getTranslationY()), width, i3 + ((int) childAt.getTranslationY()));
                    }
                    Drawable drawable4 = this.b;
                    if (drawable4 != null) {
                        drawable4.draw(canvas);
                    }
                }
            }
        }
    }
}
