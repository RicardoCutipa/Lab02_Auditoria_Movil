package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class j03 implements es8 {
    public final FrameLayout a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final FrameLayout e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;

    public j03(FrameLayout frameLayout, ImageView imageView, TextView textView, ImageView imageView2, FrameLayout frameLayout2, ImageView imageView3, TextView textView2, TextView textView3) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = frameLayout2;
        this.f = imageView3;
        this.g = textView2;
        this.h = textView3;
    }

    public static j03 a(View view) {
        int i = R.id.all_background;
        ImageView imageView = (ImageView) fs8.a(view, R.id.all_background);
        if (imageView != null) {
            i = R.id.call_to_action;
            TextView textView = (TextView) fs8.a(view, R.id.call_to_action);
            if (textView != null) {
                i = R.id.close;
                ImageView imageView2 = (ImageView) fs8.a(view, R.id.close);
                if (imageView2 != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = R.id.icon;
                    ImageView imageView3 = (ImageView) fs8.a(view, R.id.icon);
                    if (imageView3 != null) {
                        i = R.id.message;
                        TextView textView2 = (TextView) fs8.a(view, R.id.message);
                        if (textView2 != null) {
                            i = R.id.title;
                            TextView textView3 = (TextView) fs8.a(view, R.id.title);
                            if (textView3 != null) {
                                return new j03(frameLayout, imageView, textView, imageView2, frameLayout, imageView3, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static j03 b(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.guide_downloader_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
