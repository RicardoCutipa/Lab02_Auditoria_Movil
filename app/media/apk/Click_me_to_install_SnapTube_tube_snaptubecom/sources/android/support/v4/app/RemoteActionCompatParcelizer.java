package android.support.v4.app;

import androidx.annotation.RestrictTo;
import androidx.core.app.RemoteActionCompat;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pl8 pl8Var) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(pl8Var);
    }

    public static void write(RemoteActionCompat remoteActionCompat, pl8 pl8Var) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, pl8Var);
    }
}
