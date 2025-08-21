package o;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.dayuwuxian.safebox.R$id;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
/* loaded from: classes2.dex */
public final class il3 implements es8 {
    public final MotionLayout a;
    public final ExtendedFloatingActionButton b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final FrameLayout e;
    public final LinearLayout f;
    public final ImageView g;
    public final LinearLayout h;
    public final View i;

    public il3(MotionLayout motionLayout, ExtendedFloatingActionButton extendedFloatingActionButton, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, LinearLayout linearLayout3, ImageView imageView, LinearLayout linearLayout4, View view) {
        this.a = motionLayout;
        this.b = extendedFloatingActionButton;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = frameLayout;
        this.f = linearLayout3;
        this.g = imageView;
        this.h = linearLayout4;
        this.i = view;
    }

    public static il3 a(View view) {
        View a;
        int i = R$id.bt_add_secret;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) fs8.a(view, i);
        if (extendedFloatingActionButton != null) {
            i = R$id.fl_add_music;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                i = R$id.fl_add_photo;
                LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, i);
                if (linearLayout2 != null) {
                    i = R$id.fl_add_secret;
                    FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                    if (frameLayout != null) {
                        i = R$id.fl_add_video;
                        LinearLayout linearLayout3 = (LinearLayout) fs8.a(view, i);
                        if (linearLayout3 != null) {
                            i = R$id.iv_close_expand;
                            ImageView imageView = (ImageView) fs8.a(view, i);
                            if (imageView != null) {
                                i = R$id.ll_expand_items;
                                LinearLayout linearLayout4 = (LinearLayout) fs8.a(view, i);
                                if (linearLayout4 != null && (a = fs8.a(view, (i = R$id.view_dim_bg))) != null) {
                                    return new il3((MotionLayout) view, extendedFloatingActionButton, linearLayout, linearLayout2, frameLayout, linearLayout3, imageView, linearLayout4, a);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public MotionLayout b() {
        return this.a;
    }
}
