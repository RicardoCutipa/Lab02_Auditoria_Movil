package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.ui.widget.StickyLayout;
/* loaded from: classes2.dex */
public class fs2 extends es2 {
    public static final SparseIntArray I;
    public final ConstraintLayout G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R$id.tb_header, 1);
        sparseIntArray.put(R$id.detail_list, 2);
        sparseIntArray.put(R$id.layout_delete, 3);
        sparseIntArray.put(R$id.view_delete_bg, 4);
        sparseIntArray.put(R$id.btn_delete, 5);
        sparseIntArray.put(R$id.ic_empty, 6);
        sparseIntArray.put(R$id.empty_info, 7);
        sparseIntArray.put(R$id.empty_group, 8);
    }

    public fs2(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 9, null, I));
    }

    public void I() {
        synchronized (this) {
            this.H = 1L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.H = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public fs2(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (TextView) objArr[5], (StickyLayout) objArr[2], (Group) objArr[8], (TextView) objArr[7], (ImageView) objArr[6], (FrameLayout) objArr[3], (Toolbar) objArr[1], (View) objArr[4]);
        this.H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        I();
    }
}
