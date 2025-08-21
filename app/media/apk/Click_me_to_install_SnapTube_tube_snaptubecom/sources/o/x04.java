package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$layout;
/* loaded from: classes4.dex */
public final class x04 implements es8 {
    public final View a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final View e;

    public x04(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, View view2) {
        this.a = view;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = view2;
    }

    public static x04 a(View view) {
        View a;
        int i = R$id.iv_cover;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R$id.iv_music_cd;
            ImageView imageView2 = (ImageView) fs8.a(view, i);
            if (imageView2 != null) {
                i = R$id.iv_music_cover;
                ImageView imageView3 = (ImageView) fs8.a(view, i);
                if (imageView3 != null && (a = fs8.a(view, (i = R$id.v_shadow_cover))) != null) {
                    return new x04(view, imageView, imageView2, imageView3, a);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static x04 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R$layout.layout_files_download_thumb, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
