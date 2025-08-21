package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public class zr3 extends yr3 {
    public static final SparseIntArray F;
    public final ConstraintLayout D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.preview, 1);
        sparseIntArray.put(R$id.label, 2);
        sparseIntArray.put(R$id.checkbox, 3);
        sparseIntArray.put(R$id.size, 4);
    }

    public zr3(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 5, null, F));
    }

    @Override // o.yr3
    public void L(PhotoInfo photoInfo) {
        this.C = photoInfo;
    }

    public void M() {
        synchronized (this) {
            this.E = 2L;
        }
        F();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void i() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean s() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zr3(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (CheckBox) objArr[3], (TextView) objArr[2], (ShapeableImageView) objArr[1], (TextView) objArr[4]);
        this.E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        M();
    }
}
