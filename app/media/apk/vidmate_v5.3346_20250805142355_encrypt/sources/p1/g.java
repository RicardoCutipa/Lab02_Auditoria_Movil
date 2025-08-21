package p1;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g extends x4 {

    /* renamed from: d  reason: collision with root package name */
    public long f3563d;
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f3564f;

    /* renamed from: g  reason: collision with root package name */
    public AccountManager f3565g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f3566h;

    /* renamed from: i  reason: collision with root package name */
    public long f3567i;

    public g(m4 m4Var) {
        super(m4Var);
    }

    @Override // p1.x4
    public final boolean u() {
        Calendar calendar = Calendar.getInstance();
        this.f3563d = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(k3.e.c(lowerCase2, k3.e.c(lowerCase, 1)));
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.e = sb.toString();
        return false;
    }

    public final boolean v(Context context) {
        if (this.f3564f == null) {
            h();
            this.f3564f = Boolean.FALSE;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getPackageInfo("com.google.android.gms", 128);
                    this.f3564f = Boolean.TRUE;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f3564f.booleanValue();
    }

    public final long w() {
        s();
        return this.f3563d;
    }

    public final String x() {
        s();
        return this.e;
    }

    public final long y() {
        n();
        return this.f3567i;
    }
}
