package com.mbridge.msdk.newreward.function.d.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.d.c.d;
import com.mbridge.msdk.newreward.function.d.c.e;
import com.mbridge.msdk.newreward.function.d.c.i;
import com.mbridge.msdk.newreward.function.d.c.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class b {
    private String A;
    private int B;
    private int C;
    private List<CampaignEx> D;
    private int E;
    private long G;
    private Map<String, Object> H;
    private String I;
    private int a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private boolean h;
    private int j;
    private String k;
    private String l;
    private String m;
    private String n;

    /* renamed from: o  reason: collision with root package name */
    private int f314o;
    private long p;
    private long q;
    private long r;
    private double s;
    private int t;
    private List<a> u;
    private JSONObject v;
    private d<?> w;
    private Context z;
    private long i = 30000;
    private int x = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    private int y = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    private int F = 0;

    public b(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final int A() {
        return this.C;
    }

    public final int B() {
        return this.B;
    }

    public final List<CampaignEx> C() {
        return this.D;
    }

    public final int D() {
        int i = this.E;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public final int E() {
        return this.F;
    }

    public final Map<String, Object> F() {
        if (this.H == null) {
            this.H = new HashMap();
        }
        return this.H;
    }

    public final long G() {
        return this.G;
    }

    public final String H() {
        return this.I;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final String f() {
        return this.g;
    }

    public final boolean g() {
        return this.h;
    }

    public final int h() {
        return this.j;
    }

    public final String i() {
        return this.k;
    }

    public final String j() {
        return this.l;
    }

    public final String k() {
        return this.m;
    }

    public final String l() {
        return this.n;
    }

    public final int m() {
        return this.f314o;
    }

    public final long n() {
        return this.p;
    }

    public final long o() {
        return this.q;
    }

    public final long p() {
        return this.r;
    }

    public final double q() {
        return this.s;
    }

    public final int r() {
        return this.t;
    }

    public final List<a> s() {
        return this.u;
    }

    public final JSONObject t() {
        return this.v;
    }

    public final d<?> u() {
        d<?> dVar = this.w;
        if (dVar != null) {
            return dVar;
        }
        String str = this.A;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.w == null) {
            if (com.mbridge.msdk.newreward.function.h.a.b(str)) {
                this.w = new e(this, null);
            } else {
                this.w = new i(this, null);
            }
        }
        return this.w;
    }

    public final int v() {
        return this.x;
    }

    public final Context w() {
        return this.z;
    }

    public final boolean x() {
        List<a> list;
        boolean z;
        boolean z2;
        d<?> dVar = this.w;
        if ((dVar != null && !dVar.c()) || (list = this.u) == null || list.isEmpty()) {
            return false;
        }
        int size = this.u.size();
        Iterator<a> it2 = this.u.iterator();
        int i = 0;
        while (true) {
            boolean z3 = true;
            if (!it2.hasNext()) {
                break;
            }
            a next = it2.next();
            n d = next.d();
            if (d != null && !d.c()) {
                z = false;
            } else {
                z = true;
            }
            d<?> f = next.f();
            if (f != null && !f.c()) {
                z2 = false;
            } else {
                z2 = true;
            }
            d<?> c = next.c();
            if (c != null && !c.c()) {
                z3 = false;
            }
            if (z && z2 && z3) {
                i++;
            }
        }
        if (i != size) {
            return false;
        }
        return true;
    }

    public final boolean y() {
        boolean z;
        List<a> list;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.p > System.currentTimeMillis()) {
            z = true;
        } else {
            z = false;
        }
        boolean x = x();
        d<?> dVar = this.w;
        if ((dVar == null || dVar.c()) && (list = this.u) != null && !list.isEmpty()) {
            int size = this.u.size();
            int i = 0;
            for (a aVar : this.u) {
                n d = aVar.d();
                if (d != null && !d.d()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                d<?> f = aVar.f();
                if (f != null && !f.d()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                d<?> c = aVar.c();
                if (c != null && !c.d()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z3 && z4 && z5) {
                    i++;
                }
            }
            if (i == size) {
                z2 = true;
                if (!z && x && z2) {
                    return true;
                }
                return false;
            }
        }
        z2 = false;
        if (!z) {
        }
        return false;
    }

    public final String z() {
        return this.A;
    }

    public final void a(String str) {
        this.e = str;
    }

    public final void b(String str) {
        this.f = str;
    }

    public final void c(String str) {
        this.g = str;
    }

    public final void d(String str) {
        this.k = str;
    }

    public final void e(String str) {
        this.l = str;
    }

    public final void f(String str) {
        this.m = str;
    }

    public final void g(String str) {
        this.n = str;
    }

    public final void h(String str) {
        this.A = str;
    }

    public final void i(int i) {
        this.F = i;
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final void b(int i) {
        this.f314o = i;
    }

    public final void c(long j) {
        this.q = j;
    }

    public final void d(long j) {
        this.r = j;
    }

    public final void e(int i) {
        this.y = i;
    }

    public final void f(int i) {
        this.C = i;
    }

    public final void g(int i) {
        this.B = i;
    }

    public final void h(int i) {
        this.E = i;
    }

    public final void i(String str) {
        this.I = str;
    }

    public final void a(long j) {
        this.i = j;
    }

    public final void b(long j) {
        this.p = j;
    }

    public final void c(int i) {
        this.t = i;
    }

    public final void d(int i) {
        this.x = i;
    }

    public final void e(long j) {
        this.G = j;
    }

    public final void a(int i) {
        this.j = i;
    }

    public final void b(List<CampaignEx> list) {
        this.D = list;
    }

    public final void a(double d) {
        this.s = d;
    }

    public final void a(List<a> list) {
        this.u = list;
    }

    public final void a(JSONObject jSONObject) {
        this.v = jSONObject;
    }
}
