package o;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ads_log_v2.AdLogV2Action;
import kotlin.text.StringsKt__StringsKt;
import o.yg3;
/* loaded from: classes3.dex */
public abstract class v68 {
    public static final a r = new a(null);
    public final yg3.a a;
    public long b;
    public long c;
    public long d;
    public float e;
    public boolean f;
    public String g;
    public long h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile boolean m;
    public volatile boolean n;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f669o;
    public volatile boolean p;
    public volatile boolean q;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public v68(yg3.a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = aVar;
        this.f = true;
    }

    public final void A(boolean z) {
        this.f669o = z;
    }

    public final void B(boolean z) {
        this.k = z;
    }

    public final void C(boolean z) {
        this.j = z;
    }

    public final void D(long j) {
        this.h = j;
    }

    public final void E(boolean z) {
        this.q = z;
    }

    public final void F(boolean z) {
        this.n = z;
    }

    public final void G(boolean z) {
        this.m = z;
    }

    public final void H(boolean z) {
        this.l = z;
    }

    public final boolean a(String str) {
        cr3.f(str, "action");
        String str2 = this.g;
        if (str2 == null || !StringsKt__StringsKt.R(str2, str, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        String str = this.g;
        if (str == null) {
            return false;
        }
        String str2 = AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER.name;
        cr3.e(str2, "AD_IMPRESSION_BEGIN_TO_RENDER.name");
        if (!StringsKt__StringsKt.R(str, str2, false, 2, null)) {
            String str3 = AdLogV2Action.AD_IMPRESSION_DISPLAY.name;
            cr3.e(str3, "AD_IMPRESSION_DISPLAY.name");
            if (!StringsKt__StringsKt.R(str, str3, false, 2, null)) {
                String str4 = AdLogV2Action.AD_IMPRESSION_VIEWABLE.name;
                cr3.e(str4, "AD_IMPRESSION_VIEWABLE.name");
                if (!StringsKt__StringsKt.R(str, str4, false, 2, null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean c() {
        return this.i;
    }

    public final long d() {
        return this.b;
    }

    public final boolean e() {
        return this.f;
    }

    public final float f() {
        return this.e;
    }

    public final long g() {
        return this.d;
    }

    public final long h() {
        return this.c;
    }

    public final boolean i() {
        return this.p;
    }

    public final boolean j() {
        return this.f669o;
    }

    public final boolean k() {
        return this.k;
    }

    public final boolean l() {
        return this.j;
    }

    public final yg3.a m() {
        return this.a;
    }

    public final long n() {
        return this.h;
    }

    public final boolean o() {
        return this.n;
    }

    public final boolean p() {
        return this.m;
    }

    public final boolean q() {
        return this.l;
    }

    public final boolean r() {
        return this.q;
    }

    public final void s(boolean z) {
        this.i = z;
    }

    public final void t(long j) {
        this.b = j;
    }

    public final void u(boolean z) {
        this.f = z;
    }

    public final void v(String str) {
        this.g = str;
    }

    public final void w(float f) {
        this.e = f;
    }

    public final void x(long j) {
        this.d = j;
    }

    public final void y(long j) {
        this.c = j;
    }

    public final void z(boolean z) {
        this.p = z;
    }
}
