package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ms3 implements es8 {
    public final View a;
    public final ImageFilterView b;
    public final TextView c;

    public ms3(View view, ImageFilterView imageFilterView, TextView textView) {
        this.a = view;
        this.b = imageFilterView;
        this.c = textView;
    }

    public static ms3 a(View view) {
        int i = R.id.share_icon_view;
        ImageFilterView imageFilterView = (ImageFilterView) fs8.a(view, R.id.share_icon_view);
        if (imageFilterView != null) {
            i = R.id.share_name_tv;
            TextView textView = (TextView) fs8.a(view, R.id.share_name_tv);
            if (textView != null) {
                return new ms3(view, imageFilterView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ms3 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.item_sys_share_view, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }
}
