package z2;

import android.app.Application;
import android.content.Context;
import java.util.Arrays;
import y4.f;
/* compiled from: BuglyUtil.kt */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: b  reason: collision with root package name */
    public static int f4850b;

    /* renamed from: a  reason: collision with root package name */
    public static final a f4849a = new a();

    /* renamed from: c  reason: collision with root package name */
    public static c f4851c = u1.a.f4482t;

    public final void a(Application application, boolean z5) {
        f.f(application, "ctx");
        int i6 = 1;
        if (application.getSharedPreferences("bugly", 0).getBoolean("switch", true) && f4850b == 0) {
            try {
                Class.forName("com.tencent.bugly.crashreport.CrashReport");
                f4851c = b.f4852a;
                h(application, z5);
            } catch (Throwable th) {
                th.printStackTrace();
                i6 = -1;
            }
            f4850b = i6;
        }
    }

    @Override // z2.c
    public final void b(String... strArr) {
        f.f(strArr, "params");
        f4851c.b((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // z2.c
    public final void d(String str) {
        f4851c.d(str);
    }

    @Override // z2.c
    public final void f(Throwable th) {
        f4851c.f(th);
    }

    @Override // z2.c
    public final void h(Context context, boolean z5) {
        f.f(context, "ctx");
        f4851c.h(context, z5);
    }
}
