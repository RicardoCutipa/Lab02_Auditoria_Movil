package o;

import android.window.BackEvent;
import androidx.annotation.DoNotInline;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class ak {
    public static final ak a = new ak();

    @DoNotInline
    @NotNull
    public final BackEvent a(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    @DoNotInline
    public final float b(@NotNull BackEvent backEvent) {
        cr3.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    @DoNotInline
    public final int c(@NotNull BackEvent backEvent) {
        cr3.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    @DoNotInline
    public final float d(@NotNull BackEvent backEvent) {
        cr3.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    @DoNotInline
    public final float e(@NotNull BackEvent backEvent) {
        cr3.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
