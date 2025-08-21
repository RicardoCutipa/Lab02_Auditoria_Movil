package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.search.HomeSearchTextViewSwitcher;
/* loaded from: classes4.dex */
public final class e53 implements es8 {
    public final View a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final HomeSearchTextViewSwitcher e;

    public e53(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, HomeSearchTextViewSwitcher homeSearchTextViewSwitcher) {
        this.a = view;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = homeSearchTextViewSwitcher;
    }

    public static e53 a(View view) {
        int i = R.id.ic_left_icon;
        ImageView imageView = (ImageView) fs8.a(view, R.id.ic_left_icon);
        if (imageView != null) {
            i = R.id.iv_search;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_search);
            if (imageView2 != null) {
                i = R.id.iv_search_decoration;
                ImageView imageView3 = (ImageView) fs8.a(view, R.id.iv_search_decoration);
                if (imageView3 != null) {
                    i = R.id.search_box_edit;
                    HomeSearchTextViewSwitcher homeSearchTextViewSwitcher = (HomeSearchTextViewSwitcher) fs8.a(view, R.id.search_box_edit);
                    if (homeSearchTextViewSwitcher != null) {
                        return new e53(view, imageView, imageView2, imageView3, homeSearchTextViewSwitcher);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e53 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.home_search_layout, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
