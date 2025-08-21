package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.premium.R;
import com.snaptube.ui.PreviewImageView;
import com.snaptube.ui.viewpager.NestedScrollableHost;
/* loaded from: classes4.dex */
public final class dr2 implements es8 {
    public final NestedScrollableHost a;
    public final PreviewImageView b;

    public dr2(NestedScrollableHost nestedScrollableHost, PreviewImageView previewImageView) {
        this.a = nestedScrollableHost;
        this.b = previewImageView;
    }

    public static dr2 a(View view) {
        PreviewImageView previewImageView = (PreviewImageView) fs8.a(view, R.id.image_view);
        if (previewImageView != null) {
            return new dr2((NestedScrollableHost) view, previewImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.image_view)));
    }

    public static dr2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static dr2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_image_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public NestedScrollableHost b() {
        return this.a;
    }
}
