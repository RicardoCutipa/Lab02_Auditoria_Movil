package o;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.dayuwuxian.clean.R$id;
/* loaded from: classes2.dex */
public class o5 extends n5 {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R$id.nav_host_fragment, 1);
    }

    public o5(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 2, null, B));
    }

    public void I() {
        synchronized (this) {
            this.A = 1L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public o5(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (FragmentContainerView) objArr[1]);
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        I();
    }
}
