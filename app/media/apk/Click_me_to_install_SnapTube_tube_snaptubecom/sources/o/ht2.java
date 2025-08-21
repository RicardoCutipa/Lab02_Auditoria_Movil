package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ht2 implements es8 {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final FABBatchDownload c;
    public final ImageView d;
    public final Toolbar e;

    public ht2(ConstraintLayout constraintLayout, FrameLayout frameLayout, FABBatchDownload fABBatchDownload, ImageView imageView, Toolbar toolbar) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = fABBatchDownload;
        this.d = imageView;
        this.e = toolbar;
    }

    public static ht2 a(View view) {
        int i = R.id.content_fragment;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, R.id.content_fragment);
        if (frameLayout != null) {
            i = R.id.fab_batch_download;
            FABBatchDownload fABBatchDownload = (FABBatchDownload) fs8.a(view, R.id.fab_batch_download);
            if (fABBatchDownload != null) {
                i = R.id.iv_subscribe;
                ImageView imageView = (ImageView) fs8.a(view, R.id.iv_subscribe);
                if (imageView != null) {
                    i = R.id.toolbar;
                    Toolbar toolbar = (Toolbar) fs8.a(view, R.id.toolbar);
                    if (toolbar != null) {
                        return new ht2((ConstraintLayout) view, frameLayout, fABBatchDownload, imageView, toolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ht2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ht2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ytb_user, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
