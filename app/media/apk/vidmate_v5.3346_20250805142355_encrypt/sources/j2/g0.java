package j2;

import android.content.Context;
import android.database.Cursor;
import android.util.Base64;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.ArrayList;
import java.util.List;
import n1.t6;
import n1.u6;
import o0.c;
import p1.d3;
import p1.f3;
import s0.i;
import s2.f;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements s1.a, a2.f, d3, u3.b, i.a, f.a {

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f2022a = new g0();

    /* renamed from: b  reason: collision with root package name */
    public static final g0 f2023b = new g0();

    /* renamed from: c  reason: collision with root package name */
    public static final g0 f2024c = new g0();

    /* renamed from: d  reason: collision with root package name */
    public static final g0 f2025d = new g0();
    public static final g0 e = new g0();

    /* renamed from: f  reason: collision with root package name */
    public static final g0 f2026f = new g0();

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = p1.m.f3711a;
        return Integer.valueOf((int) ((t6) u6.f3088b.a()).t());
    }

    @Override // s0.i.a
    public Object apply(Object obj) {
        byte[] decode;
        Cursor cursor = (Cursor) obj;
        l0.b bVar = s0.i.e;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            c.a a6 = o0.j.a();
            a6.b(cursor.getString(1));
            a6.c(v0.a.b(cursor.getInt(2)));
            String string = cursor.getString(3);
            if (string == null) {
                decode = null;
            } else {
                decode = Base64.decode(string, 0);
            }
            a6.f3266b = decode;
            arrayList.add(a6.a());
        }
        return arrayList;
    }

    @Override // a2.f
    public Object c(a2.t tVar) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0(tVar);
    }

    @Override // s2.f.a
    public String e(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName != null) {
            return FirebaseCommonRegistrar.b(installerPackageName);
        }
        return "";
    }

    @Override // p4.a
    public Object get() {
        s0.a aVar = s0.d.f4339a;
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // s1.a
    public Object then(s1.h hVar) {
        return null;
    }
}
