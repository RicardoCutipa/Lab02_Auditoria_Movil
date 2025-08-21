package o;

import android.content.ContentValues;
/* loaded from: classes4.dex */
public final class m84 {
    public static final a e = new a(null);
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public m84(String str, String str2, int i, long j) {
        cr3.f(str, "filePath");
        cr3.f(str2, "originPath");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }

    public final long a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final ContentValues e() {
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("file_path", this.a);
        contentValues.put("origin_path", this.b);
        contentValues.put("file_type", Integer.valueOf(this.c));
        contentValues.put("created_time", Long.valueOf(this.d));
        return contentValues;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m84)) {
            return false;
        }
        m84 m84Var = (m84) obj;
        if (cr3.a(this.a, m84Var.a) && cr3.a(this.b, m84Var.b) && this.c == m84Var.c && this.d == m84Var.d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + gq5.a(this.d);
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        long j = this.d;
        return "LockFile(filePath=" + str + ", originPath=" + str2 + ", fileType=" + i + ", createdTime=" + j + ")";
    }

    public /* synthetic */ m84(String str, String str2, int i, long j, int i2, nf1 nf1Var) {
        this(str, str2, i, (i2 & 8) != 0 ? System.currentTimeMillis() : j);
    }
}
