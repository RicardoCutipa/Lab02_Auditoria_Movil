package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$id;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.progressindicator.LinearProgressIndicator;
/* loaded from: classes2.dex */
public class hs2 extends gs2 {
    public static final SparseIntArray M;
    public final ConstraintLayout K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R$id.head_layout, 1);
        sparseIntArray.put(R$id.appbar, 2);
        sparseIntArray.put(R$id.toolbar_layout, 3);
        sparseIntArray.put(R$id.tb_header, 4);
        sparseIntArray.put(R$id.head_info, 5);
        sparseIntArray.put(R$id.photo_size_tv, 6);
        sparseIntArray.put(R$id.photo_hint_tv, 7);
        sparseIntArray.put(R$id.progress_bar, 8);
        sparseIntArray.put(R$id.result_list, 9);
        sparseIntArray.put(R$id.ic_empty, 10);
        sparseIntArray.put(R$id.empty_info, 11);
        sparseIntArray.put(R$id.empty_group, 12);
    }

    public hs2(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 13, null, M));
    }

    public void I() {
        synchronized (this) {
            this.L = 1L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public hs2(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (AppBarLayout) objArr[2], (Group) objArr[12], (TextView) objArr[11], (ConstraintLayout) objArr[5], (CoordinatorLayout) objArr[1], (ImageView) objArr[10], (TextView) objArr[7], (TextView) objArr[6], (LinearProgressIndicator) objArr[8], (RecyclerView) objArr[9], (Toolbar) objArr[4], (CollapsingToolbarLayout) objArr[3]);
        this.L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        I();
    }
}
