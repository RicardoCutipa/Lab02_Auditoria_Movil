package o;

import android.graphics.Point;
import android.view.Display;
import androidx.annotation.RequiresApi;
import com.google.firebase.messaging.Constants$ScionAnalytics$MessageType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@RequiresApi(17)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo/on1;", "", "<init>", "()V", "Landroid/view/Display;", Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION, "Landroid/graphics/Point;", "point", "Lo/dd8;", "a", "(Landroid/view/Display;Landroid/graphics/Point;)V", "window_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public final class on1 {
    @NotNull
    public static final on1 a = new on1();

    private on1() {
    }

    public final void a(@NotNull Display display, @NotNull Point point) {
        cr3.f(display, Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION);
        cr3.f(point, "point");
        display.getRealSize(point);
    }
}
