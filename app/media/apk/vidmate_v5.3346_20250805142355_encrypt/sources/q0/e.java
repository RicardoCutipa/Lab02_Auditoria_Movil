package q0;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.iid.FirebaseInstanceId;
import j2.k;
import j2.q;
import j2.r;
import java.util.concurrent.Executor;
import r0.f;
import r0.m;
import r0.n;
import s0.i;
import s1.g;
import s1.h;
/* compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* loaded from: classes.dex */
public final class e implements u3.b, g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4109a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4110b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4111c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4112d;
    public final Object e;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f4109a = i6;
        this.f4110b = obj;
        this.f4111c = obj2;
        this.f4112d = obj3;
        this.e = obj4;
    }

    @Override // p4.a
    public final Object get() {
        switch (this.f4109a) {
            case 0:
                u0.a aVar = (u0.a) ((p4.a) this.e).get();
                return new r0.d((Context) ((p4.a) this.f4110b).get(), (s0.c) ((p4.a) this.f4111c).get(), (f) ((p4.a) this.f4112d).get());
            case 1:
                return new m((Executor) ((p4.a) this.f4110b).get(), (s0.c) ((p4.a) this.f4111c).get(), (n) ((p4.a) this.f4112d).get(), (t0.b) ((p4.a) this.e).get());
            default:
                return new i((u0.a) ((p4.a) this.f4110b).get(), (u0.a) ((p4.a) this.f4111c).get(), (s0.d) ((p4.a) this.f4112d).get(), (s0.n) ((p4.a) this.e).get());
        }
    }

    @Override // s1.g
    public final h then(Object obj) {
        String str;
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f4110b;
        String str2 = (String) this.f4111c;
        String str3 = (String) this.f4112d;
        String str4 = (String) this.e;
        String str5 = (String) obj;
        r rVar = FirebaseInstanceId.f985j;
        String k6 = firebaseInstanceId.k();
        k kVar = firebaseInstanceId.f990c;
        synchronized (kVar) {
            if (kVar.f2035b == null) {
                kVar.d();
            }
            str = kVar.f2035b;
        }
        synchronized (rVar) {
            String b6 = q.b(str5, str, System.currentTimeMillis());
            if (b6 != null) {
                SharedPreferences.Editor edit = rVar.f2059a.edit();
                edit.putString(r.c(k6, str2, str3), b6);
                edit.commit();
            }
        }
        return s1.k.e(new j2.c(str4, str5));
    }
}
