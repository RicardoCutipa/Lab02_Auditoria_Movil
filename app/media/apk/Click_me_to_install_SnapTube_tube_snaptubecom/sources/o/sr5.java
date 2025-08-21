package o;

import android.content.Context;
import android.view.accessibility.CaptioningManager;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
/* loaded from: classes3.dex */
public abstract class sr5 {
    public static final CaptionStyleCompat a(Context context) {
        cr3.f(context, "context");
        CaptioningManager captioningManager = (CaptioningManager) ContextCompat.getSystemService(context, CaptioningManager.class);
        if (captioningManager != null && captioningManager.isEnabled()) {
            CaptionStyleCompat a = CaptionStyleCompat.a(captioningManager.getUserStyle());
            cr3.e(a, "createFromCaptionStyle(c…tioningManager.userStyle)");
            return a;
        }
        CaptionStyleCompat captionStyleCompat = CaptionStyleCompat.g;
        cr3.e(captionStyleCompat, "{\n    CaptionStyleCompat.DEFAULT\n  }");
        return captionStyleCompat;
    }

    public static final float b(Context context) {
        cr3.f(context, "context");
        CaptioningManager captioningManager = (CaptioningManager) ContextCompat.getSystemService(context, CaptioningManager.class);
        if (captioningManager != null && captioningManager.isEnabled()) {
            return captioningManager.getFontScale();
        }
        return 1.0f;
    }
}
