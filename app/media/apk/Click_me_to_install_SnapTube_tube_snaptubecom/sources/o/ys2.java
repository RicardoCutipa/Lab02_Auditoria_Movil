package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import com.snaptube.premium.preview.video.view.ColumnWaveView;
/* loaded from: classes4.dex */
public final class ys2 implements es8 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final PlayGuideButton c;
    public final TextView d;
    public final ColumnWaveView e;

    public ys2(ConstraintLayout constraintLayout, ImageView imageView, PlayGuideButton playGuideButton, TextView textView, ColumnWaveView columnWaveView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = playGuideButton;
        this.d = textView;
        this.e = columnWaveView;
    }

    public static ys2 a(View view) {
        int i = R.id.iv_indicator;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_indicator);
        if (imageView != null) {
            i = R.id.play_guide_button;
            PlayGuideButton playGuideButton = (PlayGuideButton) fs8.a(view, R.id.play_guide_button);
            if (playGuideButton != null) {
                i = R.id.title;
                TextView textView = (TextView) fs8.a(view, R.id.title);
                if (textView != null) {
                    i = R.id.wave_view;
                    ColumnWaveView columnWaveView = (ColumnWaveView) fs8.a(view, R.id.wave_view);
                    if (columnWaveView != null) {
                        return new ys2((ConstraintLayout) view, imageView, playGuideButton, textView, columnWaveView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ys2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ys2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_video_as_audio_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
