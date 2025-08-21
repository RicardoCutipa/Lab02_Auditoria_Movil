package i2;

import a2.f;
import a2.t;
import android.content.Context;
import android.os.Build;
import java.util.List;
import n1.t6;
import n1.u6;
import p1.d3;
import p1.f3;
import p1.m;
import s0.n;
import s2.f;
/* compiled from: DefaultHeartBeatInfo.java */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements f, d3, u3.b, f.a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1892a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final a f1893b = new a();

    /* renamed from: c  reason: collision with root package name */
    public static final a f1894c = new a();

    /* renamed from: d  reason: collision with root package name */
    public static final a f1895d = new a();

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = m.f3711a;
        return Long.valueOf(((t6) u6.f3088b.a()).a());
    }

    @Override // a2.f
    public Object c(t tVar) {
        return new b((Context) tVar.a(Context.class));
    }

    @Override // s2.f.a
    public String e(Context context) {
        int i6 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (i6 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        if (i6 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
            return "embedded";
        }
        return "";
    }

    @Override // p4.a
    public Object get() {
        List<n.a> list = n.f4357c;
        return 4;
    }
}
