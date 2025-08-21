package o;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public class ds3 extends cs3 {
    public static final SparseIntArray K;
    public final ConstraintLayout I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.icon_iv, 1);
        sparseIntArray.put(R$id.title_tv, 2);
        sparseIntArray.put(R$id.photo_size_tv, 3);
        sparseIntArray.put(R$id.arrow_iv, 4);
        sparseIntArray.put(R$id.photo_pb, 5);
        sparseIntArray.put(R$id.photo_1_iv, 6);
        sparseIntArray.put(R$id.photo_2_iv, 7);
        sparseIntArray.put(R$id.photo_3_iv, 8);
        sparseIntArray.put(R$id.photo_4_iv, 9);
    }

    public ds3(dc1 dc1Var, View view) {
        this(dc1Var, view, ViewDataBinding.C(dc1Var, view, 10, null, K));
    }

    @Override // o.cs3
    public void L(PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
        this.H = photoResultModel$PhotoItem;
    }

    public void M() {
        synchronized (this) {
            this.J = 2L;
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

    public ds3(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (ImageView) objArr[4], (ImageView) objArr[1], (ShapeableImageView) objArr[6], (ShapeableImageView) objArr[7], (ShapeableImageView) objArr[8], (ShapeableImageView) objArr[9], (ProgressBar) objArr[5], (TextView) objArr[3], (TextView) objArr[2]);
        this.J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        M();
    }
}
