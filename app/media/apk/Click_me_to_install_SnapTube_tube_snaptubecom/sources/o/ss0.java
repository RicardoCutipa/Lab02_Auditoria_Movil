package o;

import com.chad.library.adapter.base.entity.MultiItemEntity;
/* loaded from: classes2.dex */
public class ss0 implements MultiItemEntity {
    public String a;
    public int b;
    public CharSequence c;
    public String d;
    public String e;
    public int f;

    public ss0(String str, int i, CharSequence charSequence, String str2, int i2) {
        this.a = str;
        this.b = i;
        this.c = charSequence;
        this.d = str2;
        this.f = i2;
    }

    public String a() {
        return this.e;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }

    public CharSequence e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.f == ((ss0) obj).f) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        if (f() == 10) {
            return 2;
        }
        if (f() == 9) {
            return 3;
        }
        if (f() == 11) {
            return 4;
        }
        if (f() == 12) {
            return 5;
        }
        return 1;
    }

    public ss0(int i) {
        this.f = i;
    }
}
