package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import w.a;
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object obj = remoteActionCompat.f144a;
        if (aVar.h(1)) {
            obj = aVar.l();
        }
        remoteActionCompat.f144a = (IconCompat) obj;
        CharSequence charSequence = remoteActionCompat.f145b;
        if (aVar.h(2)) {
            charSequence = aVar.g();
        }
        remoteActionCompat.f145b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f146c;
        if (aVar.h(3)) {
            charSequence2 = aVar.g();
        }
        remoteActionCompat.f146c = charSequence2;
        Parcelable parcelable = remoteActionCompat.f147d;
        if (aVar.h(4)) {
            parcelable = aVar.j();
        }
        remoteActionCompat.f147d = (PendingIntent) parcelable;
        boolean z5 = remoteActionCompat.e;
        if (aVar.h(5)) {
            z5 = aVar.e();
        }
        remoteActionCompat.e = z5;
        boolean z6 = remoteActionCompat.f148f;
        if (aVar.h(6)) {
            z6 = aVar.e();
        }
        remoteActionCompat.f148f = z6;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f144a;
        aVar.m(1);
        aVar.t(iconCompat);
        CharSequence charSequence = remoteActionCompat.f145b;
        aVar.m(2);
        aVar.p(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f146c;
        aVar.m(3);
        aVar.p(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f147d;
        aVar.m(4);
        aVar.r(pendingIntent);
        boolean z5 = remoteActionCompat.e;
        aVar.m(5);
        aVar.n(z5);
        boolean z6 = remoteActionCompat.f148f;
        aVar.m(6);
        aVar.n(z6);
    }
}
