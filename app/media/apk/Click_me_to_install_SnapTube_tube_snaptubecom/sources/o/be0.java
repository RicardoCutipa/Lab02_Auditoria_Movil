package o;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.DoNotInline;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class be0 {
    public static final be0 a = new be0();

    @JvmStatic
    @DoNotInline
    public static final void a(@NotNull Bundle bundle, @NotNull String str, @Nullable IBinder iBinder) {
        cr3.f(bundle, "bundle");
        cr3.f(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
