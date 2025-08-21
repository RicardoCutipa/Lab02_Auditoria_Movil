package androidx.recyclerview.widget;

import android.view.View;
/* loaded from: classes.dex */
public abstract class RebindReportingHolderV2 extends BaseViewHolder {
    public RebindReportingHolderV2(View view) {
        super(view);
    }

    public static boolean P(int i) {
        int[] iArr = {1, 2, 32};
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr[i2];
            if ((i & i3) == i3) {
                return true;
            }
        }
        return false;
    }

    public final void O(int i) {
        if (P(i)) {
            onRebind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    public void addFlags(int i) {
        super.addFlags(i);
        O(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    public void offsetPosition(int i, boolean z) {
        super.offsetPosition(i, z);
        onRebind();
    }

    public abstract void onRebind();

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    public void setFlags(int i, int i2) {
        super.setFlags(i, i2);
        O(i & i2);
    }

    public String whoAmI() {
        return "I'm the good one";
    }
}
