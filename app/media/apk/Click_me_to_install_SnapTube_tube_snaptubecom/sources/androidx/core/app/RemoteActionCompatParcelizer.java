package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pl8 pl8Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) pl8Var.v(remoteActionCompat.a, 1);
        remoteActionCompat.b = pl8Var.l(remoteActionCompat.b, 2);
        remoteActionCompat.c = pl8Var.l(remoteActionCompat.c, 3);
        remoteActionCompat.d = (PendingIntent) pl8Var.r(remoteActionCompat.d, 4);
        remoteActionCompat.e = pl8Var.h(remoteActionCompat.e, 5);
        remoteActionCompat.f = pl8Var.h(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, pl8 pl8Var) {
        pl8Var.x(false, false);
        pl8Var.M(remoteActionCompat.a, 1);
        pl8Var.D(remoteActionCompat.b, 2);
        pl8Var.D(remoteActionCompat.c, 3);
        pl8Var.H(remoteActionCompat.d, 4);
        pl8Var.z(remoteActionCompat.e, 5);
        pl8Var.z(remoteActionCompat.f, 6);
    }
}
