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
public final class zs2 implements es8 {
    public final LinearLayout a;
    public final ImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final RelativeLayout e;
    public final RecyclerView f;
    public final TextView g;
    public final TextView h;

    public zs2(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = linearLayout2;
        this.e = relativeLayout;
        this.f = recyclerView;
        this.g = textView;
        this.h = textView2;
    }

    public static zs2 a(View view) {
        int i = R.id.iv_indicator;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_indicator);
        if (imageView != null) {
            i = R.id.iv_play;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_play);
            if (imageView2 != null) {
                i = R.id.ll_play_all;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_play_all);
                if (linearLayout != null) {
                    i = R.id.rl_topbar;
                    RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, R.id.rl_topbar);
                    if (relativeLayout != null) {
                        i = R.id.rv_playlist;
                        RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.rv_playlist);
                        if (recyclerView != null) {
                            i = R.id.tv_list_all;
                            TextView textView = (TextView) fs8.a(view, R.id.tv_list_all);
                            if (textView != null) {
                                i = R.id.tv_play_all;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_play_all);
                                if (textView2 != null) {
                                    return new zs2((LinearLayout) view, imageView, imageView2, linearLayout, relativeLayout, recyclerView, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static zs2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static zs2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_video_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public LinearLayout b() {
        return this.a;
    }
}
