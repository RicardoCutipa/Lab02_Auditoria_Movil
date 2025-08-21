package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.bean.PhotoHeader;
/* loaded from: classes2.dex */
public class bs3 extends as3 {
    public static final SparseIntArray E;
    public final ConstraintLayout C;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.title, 1);
        sparseIntArray.put(R$id.size, 2);
        sparseIntArray.put(R$id.checkbox, 3);
    }

    public bs3(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 4, null, E));
    }

    @Override // o.as3
    public void L(PhotoHeader photoHeader) {
        this.B = photoHeader;
    }

    public void M() {
        synchronized (this) {
            this.D = 2L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public bs3(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        M();
    }
}
