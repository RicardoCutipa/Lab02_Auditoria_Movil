package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$id;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
/* loaded from: classes2.dex */
public class js2 extends is2 {
    public static final SparseIntArray K;
    public final ConstraintLayout I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.head_layout, 1);
        sparseIntArray.put(R$id.appbar, 2);
        sparseIntArray.put(R$id.toolbar_layout, 3);
        sparseIntArray.put(R$id.tb_header, 4);
        sparseIntArray.put(R$id.head_info, 5);
        sparseIntArray.put(R$id.tv_selected_amount, 6);
        sparseIntArray.put(R$id.layout_select, 7);
        sparseIntArray.put(R$id.iv_photo, 8);
        sparseIntArray.put(R$id.btn_select_size, 9);
        sparseIntArray.put(R$id.result_list, 10);
    }

    public js2(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 11, null, K));
    }

    public void I() {
        synchronized (this) {
            this.J = 1L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.J = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public js2(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (AppBarLayout) objArr[2], (TextView) objArr[9], (ConstraintLayout) objArr[5], (CoordinatorLayout) objArr[1], (AppCompatImageView) objArr[8], (LinearLayout) objArr[7], (RecyclerView) objArr[10], (Toolbar) objArr[4], (CollapsingToolbarLayout) objArr[3], (TextView) objArr[6]);
        this.J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        I();
    }
}
