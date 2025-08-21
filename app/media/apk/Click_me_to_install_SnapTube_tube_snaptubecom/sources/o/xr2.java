package o;

import android.gesture.GestureOverlayView;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.dayuwuxian.clean.R$id;
import com.google.android.material.appbar.MaterialToolbar;
/* loaded from: classes2.dex */
public class xr2 extends wr2 {
    public static final SparseIntArray M;
    public final ConstraintLayout K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R$id.vp_photos, 1);
        sparseIntArray.put(R$id.tb_header, 2);
        sparseIntArray.put(R$id.cl_selector, 3);
        sparseIntArray.put(R$id.tv_keep, 4);
        sparseIntArray.put(R$id.cb_select, 5);
        sparseIntArray.put(R$id.tv_select, 6);
        sparseIntArray.put(R$id.v_scroll_bg, 7);
        sparseIntArray.put(R$id.vp_photo_gesture, 8);
        sparseIntArray.put(R$id.vp_photo_indicator, 9);
        sparseIntArray.put(R$id.iv_photo, 10);
        sparseIntArray.put(R$id.cb_bottom, 11);
        sparseIntArray.put(R$id.border, 12);
    }

    public xr2(dc1 dc1Var, View view) {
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

    public xr2(dc1 dc1Var, View view, Object[] objArr) {
        super(dc1Var, view, 0, (View) objArr[12], (CheckBox) objArr[11], (CheckBox) objArr[5], (ConstraintLayout) objArr[3], (ImageFilterView) objArr[10], (MaterialToolbar) objArr[2], (TextView) objArr[4], (TextView) objArr[6], (View) objArr[7], (GestureOverlayView) objArr[8], (ViewPager2) objArr[9], (ViewPager2) objArr[1]);
        this.L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        H(view);
        I();
    }
}
