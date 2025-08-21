package o;

import android.content.SharedPreferences;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public class hj7 {

    /* loaded from: classes4.dex */
    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        /* renamed from: o.hj7$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0526a {
            public int a;
            public int b;
            public int c;
            public int d;
            public int e;
            public int f;
            public int g;

            public a h() {
                return new a(this);
            }

            public C0526a i(int i) {
                this.a = i;
                return this;
            }

            public C0526a j(int i) {
                this.e = i;
                return this;
            }

            public C0526a k(int i) {
                this.d = i;
                return this;
            }

            public C0526a l(int i) {
                this.c = i;
                return this;
            }

            public C0526a m(int i) {
                this.g = i;
                return this;
            }

            public C0526a n(int i) {
                this.b = i;
                return this;
            }

            public C0526a o(int i) {
                this.f = i;
                return this;
            }
        }

        public int h() {
            return this.a;
        }

        public int i() {
            return this.e;
        }

        public int j() {
            return this.d;
        }

        public int k() {
            return this.c;
        }

        public int l() {
            return this.g;
        }

        public int m() {
            return this.a * this.b;
        }

        public int n() {
            return this.f;
        }

        public a(C0526a c0526a) {
            this.a = c0526a.a;
            this.b = c0526a.b;
            this.c = c0526a.c;
            this.d = c0526a.d;
            this.e = c0526a.e;
            this.f = c0526a.f;
            this.g = c0526a.g;
        }
    }

    public static a a() {
        return new a.C0526a().i(5).n(2).l(60).k(24).j(38).m(16).o(8).h();
    }

    public static a b() {
        return new a.C0526a().i(4).n(2).l(60).k(32).j(48).m(24).o(16).h();
    }

    public static a c() {
        return new a.C0526a().i(5).n(1).l(60).k(20).j(32).m(16).o(8).h();
    }

    public static a d() {
        return new a.C0526a().i(5).n(2).l(60).k(24).j(38).m(16).o(8).h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static a e() {
        char c;
        a b;
        SharedPreferences sharedPreferences = PhoenixApplication.B().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        String string = sharedPreferences.getString("key.speeddial_template", "single_row");
        switch (string.hashCode()) {
            case -1074341483:
                if (string.equals("middle")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 102742843:
                if (string.equals("large")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 109548807:
                if (string.equals("small")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 913967459:
                if (string.equals("single_row")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    b = d();
                } else {
                    b = a();
                }
            } else {
                b = c();
            }
        } else {
            b = b();
        }
        int i = sharedPreferences.getInt("key.speeddial_column_num", 0);
        if (i != 0) {
            b.a = i;
        }
        int i2 = sharedPreferences.getInt("key.speeddial_row_num", 0);
        if (i2 != 0) {
            b.b = i2;
        }
        int i3 = sharedPreferences.getInt("key.speeddial_item_width", 0);
        if (i3 != 0) {
            b.c = i3;
        }
        int i4 = sharedPreferences.getInt("key.speeddial_icon_width", 0);
        if (i4 != 0) {
            b.d = i4;
        }
        int i5 = sharedPreferences.getInt("key.speeddial_icon_back_width", 0);
        if (i5 != 0) {
            b.e = i5;
        }
        int i6 = sharedPreferences.getInt("key.speeddial_recycler_horizontal_margin", 0);
        if (i6 != 0) {
            b.g = i6;
        }
        int i7 = sharedPreferences.getInt("key.speeddial_vertical_spacing", 0);
        if (i7 != 0) {
            b.f = i7;
        }
        return b;
    }
}
