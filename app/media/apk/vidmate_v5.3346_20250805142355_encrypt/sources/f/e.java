package f;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.video.fun.app.R;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f1242a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f1243b;

    /* renamed from: c  reason: collision with root package name */
    public final n[] f1244c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1245d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1246f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1247g;
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public int f1248h;

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f1249i;

    /* renamed from: j  reason: collision with root package name */
    public PendingIntent f1250j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1251k;

    public e(String str, PendingIntent pendingIntent) {
        IconCompat b6 = IconCompat.b("", R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.e = true;
        this.f1243b = b6;
        if (b6.e() == 2) {
            this.f1248h = b6.d();
        }
        this.f1249i = h.b(str);
        this.f1250j = pendingIntent;
        this.f1242a = bundle;
        this.f1244c = null;
        this.f1245d = true;
        this.f1246f = 0;
        this.e = true;
        this.f1247g = false;
        this.f1251k = false;
    }
}
