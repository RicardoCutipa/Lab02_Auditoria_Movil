package i3;

import android.content.SharedPreferences;
import com.nemo.vidmate.MyApplication;
import y4.g;
/* compiled from: AppInstallLifecycleDataHost.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final q4.f f1899a = c1.a.m(C0029a.f1901a);

    /* renamed from: b  reason: collision with root package name */
    public static final q4.f f1900b = c1.a.m(b.f1902a);

    /* compiled from: AppInstallLifecycleDataHost.kt */
    /* renamed from: i3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0029a extends g implements x4.a<SharedPreferences> {

        /* renamed from: a  reason: collision with root package name */
        public static final C0029a f1901a = new C0029a();

        public C0029a() {
            super(0);
        }

        @Override // x4.a
        public final SharedPreferences invoke() {
            return MyApplication.f1031g.getSharedPreferences("host_appdata.dt", 0);
        }
    }

    /* compiled from: AppInstallLifecycleDataHost.kt */
    /* loaded from: classes.dex */
    public static final class b extends g implements x4.a<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f1902a = new b();

        public b() {
            super(0);
        }

        @Override // x4.a
        public final Integer invoke() {
            q4.f fVar = a.f1899a;
            int i6 = ((SharedPreferences) fVar.a()).getInt("k_ratio", -1);
            if (i6 <= 0) {
                z4.c.f4854a.getClass();
                i6 = z4.c.f4855b.a().nextInt(10000) + 1;
                ((SharedPreferences) fVar.a()).edit().putInt("k_ratio", i6).commit();
            }
            Integer valueOf = Integer.valueOf(i6);
            int intValue = valueOf.intValue();
            y4.f.f("AppInstallLifecycleDataHost, uvRatio - " + intValue, "msg");
            return valueOf;
        }
    }
}
