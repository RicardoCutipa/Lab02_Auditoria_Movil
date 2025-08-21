package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class xn0 implements es8 {
    public final FrameLayout a;
    public final RelativeLayout b;
    public final View c;
    public final DownloadButton d;
    public final RecyclerView e;
    public final AppCompatImageView f;
    public final TextView g;
    public final TextView h;

    public xn0(FrameLayout frameLayout, RelativeLayout relativeLayout, View view, DownloadButton downloadButton, RecyclerView recyclerView, AppCompatImageView appCompatImageView, TextView textView, TextView textView2) {
        this.a = frameLayout;
        this.b = relativeLayout;
        this.c = view;
        this.d = downloadButton;
        this.e = recyclerView;
        this.f = appCompatImageView;
        this.g = textView;
        this.h = textView2;
    }

    public static xn0 a(View view) {
        int i = R.id.content_layout;
        RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, R.id.content_layout);
        if (relativeLayout != null) {
            i = R.id.divider_line;
            View a = fs8.a(view, R.id.divider_line);
            if (a != null) {
                i = R.id.download_button;
                DownloadButton downloadButton = (DownloadButton) fs8.a(view, R.id.download_button);
                if (downloadButton != null) {
                    i = R.id.format_listview;
                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, R.id.format_listview);
                    if (recyclerView != null) {
                        i = R.id.iv_arrow;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, R.id.iv_arrow);
                        if (appCompatImageView != null) {
                            i = R.id.tv_all;
                            TextView textView = (TextView) fs8.a(view, R.id.tv_all);
                            if (textView != null) {
                                i = R.id.tv_more_formats;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_more_formats);
                                if (textView2 != null) {
                                    return new xn0((FrameLayout) view, relativeLayout, a, downloadButton, recyclerView, appCompatImageView, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static xn0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static xn0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.choose_format_single_sample, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public FrameLayout b() {
        return this.a;
    }
}
