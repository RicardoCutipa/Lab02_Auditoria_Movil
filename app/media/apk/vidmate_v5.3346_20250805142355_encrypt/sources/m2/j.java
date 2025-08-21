package m2;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import n1.q2;
/* compiled from: Utils.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final long f2497b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f2498c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d  reason: collision with root package name */
    public static j f2499d;

    /* renamed from: a  reason: collision with root package name */
    public final q2 f2500a;

    public j(q2 q2Var) {
        this.f2500a = q2Var;
    }

    public final boolean a(n2.a aVar) {
        if (TextUtils.isEmpty(aVar.f3188d)) {
            return true;
        }
        long j6 = aVar.f3190g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f2500a.getClass();
        if (aVar.f3189f + j6 < timeUnit.toSeconds(System.currentTimeMillis()) + f2497b) {
            return true;
        }
        return false;
    }
}
