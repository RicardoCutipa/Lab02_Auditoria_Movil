package h;

import android.graphics.Insets;
import c.b;
/* compiled from: Insets.java */
/* loaded from: classes.dex */
public final class a {
    public static final a e = new a(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f1773a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1774b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1775c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1776d;

    /* compiled from: Insets.java */
    /* renamed from: h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0024a {
        public static Insets a(int i6, int i7, int i8, int i9) {
            return Insets.of(i6, i7, i8, i9);
        }
    }

    public a(int i6, int i7, int i8, int i9) {
        this.f1773a = i6;
        this.f1774b = i7;
        this.f1775c = i8;
        this.f1776d = i9;
    }

    public static a a(int i6, int i7, int i8, int i9) {
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return e;
        }
        return new a(i6, i7, i8, i9);
    }

    public final Insets b() {
        return C0024a.a(this.f1773a, this.f1774b, this.f1775c, this.f1776d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f1776d == aVar.f1776d && this.f1773a == aVar.f1773a && this.f1775c == aVar.f1775c && this.f1774b == aVar.f1774b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f1773a * 31) + this.f1774b) * 31) + this.f1775c) * 31) + this.f1776d;
    }

    public final String toString() {
        StringBuilder c6 = b.c("Insets{left=");
        c6.append(this.f1773a);
        c6.append(", top=");
        c6.append(this.f1774b);
        c6.append(", right=");
        c6.append(this.f1775c);
        c6.append(", bottom=");
        c6.append(this.f1776d);
        c6.append('}');
        return c6.toString();
    }
}
