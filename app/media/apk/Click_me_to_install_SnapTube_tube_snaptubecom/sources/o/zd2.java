package o;

import android.view.MotionEvent;
import com.snaptube.exoplayer.fastseek.DisplayPortion;
import com.snaptube.exoplayer.impl.BasePlayerView;
/* loaded from: classes3.dex */
public final class zd2 {
    public static final zd2 a = new zd2();

    public static final DisplayPortion a(MotionEvent motionEvent, BasePlayerView basePlayerView) {
        cr3.f(motionEvent, "e");
        cr3.f(basePlayerView, "playerView");
        double width = basePlayerView.getWidth();
        if (motionEvent.getX() < width / 3.0d) {
            return DisplayPortion.LEFT;
        }
        if (motionEvent.getX() > (width * 2.0d) / 3.0d) {
            return DisplayPortion.RIGHT;
        }
        return DisplayPortion.MIDDLE;
    }
}
