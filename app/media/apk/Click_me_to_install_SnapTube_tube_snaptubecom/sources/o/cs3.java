package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.google.android.material.imageview.ShapeableImageView;
/* loaded from: classes2.dex */
public abstract class cs3 extends ViewDataBinding {
    public final ShapeableImageView A;
    public final ShapeableImageView B;
    public final ShapeableImageView C;
    public final ShapeableImageView D;
    public final ProgressBar E;
    public final TextView F;
    public final TextView G;
    public PhotoResultModel$PhotoItem H;
    public final ImageView y;
    public final ImageView z;

    public cs3(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ShapeableImageView shapeableImageView, ShapeableImageView shapeableImageView2, ShapeableImageView shapeableImageView3, ShapeableImageView shapeableImageView4, ProgressBar progressBar, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.y = imageView;
        this.z = imageView2;
        this.A = shapeableImageView;
        this.B = shapeableImageView2;
        this.C = shapeableImageView3;
        this.D = shapeableImageView4;
        this.E = progressBar;
        this.F = textView;
        this.G = textView2;
    }

    public static cs3 J(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        ec1.d();
        return K(layoutInflater, viewGroup, z, null);
    }

    public static cs3 K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (cs3) ViewDataBinding.z(layoutInflater, R$layout.item_photo_result, viewGroup, z, obj);
    }

    public PhotoResultModel$PhotoItem I() {
        return this.H;
    }

    public abstract void L(PhotoResultModel$PhotoItem photoResultModel$PhotoItem);
}
