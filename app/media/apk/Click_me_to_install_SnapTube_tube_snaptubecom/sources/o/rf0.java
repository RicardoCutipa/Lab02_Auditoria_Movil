package o;

import java.io.File;
/* loaded from: classes2.dex */
public abstract class rf0 implements Comparable {
    public final String a;
    public final long b;
    public final long c;
    public final boolean d;
    public final File e;
    public final long f;

    public rf0(String str, long j, long j2, long j3, File file) {
        boolean z;
        this.a = str;
        this.b = j;
        this.c = j2;
        if (file != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = file;
        this.f = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(rf0 rf0Var) {
        if (!this.a.equals(rf0Var.a)) {
            return this.a.compareTo(rf0Var.a);
        }
        int i = ((this.b - rf0Var.b) > 0L ? 1 : ((this.b - rf0Var.b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        if (i < 0) {
            return -1;
        }
        return 1;
    }

    public boolean b() {
        return !this.d;
    }

    public boolean c() {
        if (this.c == -1) {
            return true;
        }
        return false;
    }
}
