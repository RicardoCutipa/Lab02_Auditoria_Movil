package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.dayuwuxian.safebox.R$id;
/* loaded from: classes2.dex */
public final class c14 implements es8 {
    public final FrameLayout a;
    public final ImageView b;
    public final LinearLayout c;

    public c14(FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = linearLayout;
    }

    public static c14 a(View view) {
        int i = R$id.iv_lock_tip_close;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R$id.ll_lock_tip_container;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                return new c14((FrameLayout) view, imageView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
