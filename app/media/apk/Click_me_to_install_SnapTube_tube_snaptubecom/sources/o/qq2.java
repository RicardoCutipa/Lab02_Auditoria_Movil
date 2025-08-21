package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class qq2 implements es8 {
    public final LinearLayout a;
    public final ImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final RecyclerView e;
    public final TextView f;
    public final TextView g;
    public final RelativeLayout h;

    public qq2(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, RelativeLayout relativeLayout) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = linearLayout2;
        this.e = recyclerView;
        this.f = textView;
        this.g = textView2;
        this.h = relativeLayout;
    }

    public static qq2 a(View view) {
        int i = R.id.iv_indicator;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_indicator);
        if (imageView != null) {
            i = R.id.iv_play;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_play);
            if (imageView2 != null) {
                i = R.id.ll_play_all;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_play_all);
                if (linearLayout != null) {
                    i = R.id.rv_playlist;
                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_playlist);
                    if (recyclerView != null) {
                        i = R.id.tv_list_all;
                        TextView textView = (TextView) fs8.a(view, R.id.tv_list_all);
                        if (textView != null) {
                            i = R.id.tv_play_all;
                            TextView textView2 = (TextView) fs8.a(view, R.id.tv_play_all);
                            if (textView2 != null) {
                                i = R.id.v_topbar;
                                RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, R.id.v_topbar);
                                if (relativeLayout != null) {
                                    return new qq2((LinearLayout) view, imageView, imageView2, linearLayout, recyclerView, textView, textView2, relativeLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static qq2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static qq2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_audio_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
