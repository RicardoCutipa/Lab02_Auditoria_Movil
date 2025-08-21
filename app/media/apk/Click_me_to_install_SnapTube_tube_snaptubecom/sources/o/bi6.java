package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;
import o.m17;
/* loaded from: classes2.dex */
public abstract class bi6 {
    public final long a;
    public final Format b;
    public final String c;
    public final long d;
    public final List e;
    public final rb6 f;

    /* loaded from: classes2.dex */
    public static class c extends bi6 {
        public final Uri g;
        public final long h;
        public final String i;
        public final rb6 j;
        public final pc7 k;

        public c(long j, Format format, String str, m17.e eVar, List list, String str2, long j2) {
            super(j, format, str, eVar, list);
            pc7 pc7Var;
            this.g = Uri.parse(str);
            rb6 c = eVar.c();
            this.j = c;
            this.i = str2;
            this.h = j2;
            if (c != null) {
                pc7Var = null;
            } else {
                pc7Var = new pc7(new rb6(null, 0L, j2));
            }
            this.k = pc7Var;
        }

        @Override // o.bi6
        public String g() {
            return this.i;
        }

        @Override // o.bi6
        public zb1 h() {
            return this.k;
        }

        @Override // o.bi6
        public rb6 i() {
            return this.j;
        }
    }

    public static bi6 k(long j, Format format, String str, m17 m17Var, List list) {
        return l(j, format, str, m17Var, list, null);
    }

    public static bi6 l(long j, Format format, String str, m17 m17Var, List list, String str2) {
        if (m17Var instanceof m17.e) {
            return new c(j, format, str, (m17.e) m17Var, list, str2, -1L);
        }
        if (m17Var instanceof m17.a) {
            return new b(j, format, str, (m17.a) m17Var, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String g();

    public abstract zb1 h();

    public abstract rb6 i();

    public rb6 j() {
        return this.f;
    }

    public bi6(long j, Format format, String str, m17 m17Var, List list) {
        List unmodifiableList;
        this.a = j;
        this.b = format;
        this.c = str;
        if (list == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(list);
        }
        this.e = unmodifiableList;
        this.f = m17Var.a(this);
        this.d = m17Var.b();
    }

    /* loaded from: classes2.dex */
    public static class b extends bi6 implements zb1 {
        public final m17.a g;

        public b(long j, Format format, String str, m17.a aVar, List list) {
            super(j, format, str, aVar, list);
            this.g = aVar;
        }

        @Override // o.zb1
        public long a(long j, long j2) {
            return this.g.e(j, j2);
        }

        @Override // o.zb1
        public rb6 b(long j) {
            return this.g.h(this, j);
        }

        @Override // o.zb1
        public long c(long j, long j2) {
            return this.g.f(j, j2);
        }

        @Override // o.zb1
        public int d(long j) {
            return this.g.d(j);
        }

        @Override // o.zb1
        public boolean e() {
            return this.g.i();
        }

        @Override // o.zb1
        public long f() {
            return this.g.c();
        }

        @Override // o.bi6
        public String g() {
            return null;
        }

        @Override // o.zb1
        public long getTimeUs(long j) {
            return this.g.g(j);
        }

        @Override // o.bi6
        public rb6 i() {
            return null;
        }

        @Override // o.bi6
        public zb1 h() {
            return this;
        }
    }
}
