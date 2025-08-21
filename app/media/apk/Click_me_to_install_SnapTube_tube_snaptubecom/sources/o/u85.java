package o;

import android.app.PendingIntent;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
/* loaded from: classes.dex */
public class u85 extends NotificationCompat.g {
    int[] e = null;
    MediaSessionCompat.Token f;
    PendingIntent g;

    @Override // androidx.core.app.NotificationCompat.g
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void b(m65 m65Var) {
        t85.d(m65Var.a(), t85.b(t85.a(), this.e, this.f));
    }

    @Override // androidx.core.app.NotificationCompat.g
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public RemoteViews d(m65 m65Var) {
        return null;
    }

    @Override // androidx.core.app.NotificationCompat.g
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public RemoteViews e(m65 m65Var) {
        return null;
    }

    public u85 h(PendingIntent pendingIntent) {
        this.g = pendingIntent;
        return this;
    }

    public u85 i(MediaSessionCompat.Token token) {
        this.f = token;
        return this;
    }

    public u85 j(int... iArr) {
        this.e = iArr;
        return this;
    }

    public u85 k(boolean z) {
        return this;
    }
}
