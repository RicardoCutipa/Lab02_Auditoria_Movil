package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public abstract class yr3 extends ViewDataBinding {
    public final ShapeableImageView A;
    public final TextView B;
    public PhotoInfo C;
    public final CheckBox y;
    public final TextView z;

    public yr3(Object obj, View view, int i, CheckBox checkBox, TextView textView, ShapeableImageView shapeableImageView, TextView textView2) {
        super(obj, view, i);
        this.y = checkBox;
        this.z = textView;
        this.A = shapeableImageView;
        this.B = textView2;
    }

    public static yr3 J(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        ec1.d();
        return K(layoutInflater, viewGroup, z, null);
    }

    public static yr3 K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (yr3) ViewDataBinding.z(layoutInflater, R$layout.item_photo_detail, viewGroup, z, obj);
    }

    public PhotoInfo I() {
        return this.C;
    }

    public abstract void L(PhotoInfo photoInfo);
}
