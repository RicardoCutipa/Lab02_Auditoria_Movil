package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.bean.PhotoHeader;
/* loaded from: classes2.dex */
public abstract class as3 extends ViewDataBinding {
    public final TextView A;
    public PhotoHeader B;
    public final ImageView y;
    public final TextView z;

    public as3(Object obj, View view, int i, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.y = imageView;
        this.z = textView;
        this.A = textView2;
    }

    public static as3 J(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        ec1.d();
        return K(layoutInflater, viewGroup, z, null);
    }

    public static as3 K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (as3) ViewDataBinding.z(layoutInflater, R$layout.item_photo_header, viewGroup, z, obj);
    }

    public PhotoHeader I() {
        return this.B;
    }

    public abstract void L(PhotoHeader photoHeader);
}
