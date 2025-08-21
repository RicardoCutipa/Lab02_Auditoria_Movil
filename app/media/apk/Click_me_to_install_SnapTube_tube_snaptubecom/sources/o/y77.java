package o;

import android.text.TextUtils;
/* loaded from: classes4.dex */
public class y77 {
    public String a;
    public int b;
    public int c;
    public String d;
    public y67 e;

    /* loaded from: classes4.dex */
    public static final class a {
        public String a;
        public int b;
        public int c;
        public String d;
        public y67 e;

        public a f(int i) {
            this.c = i;
            return this;
        }

        public a g(String str) {
            this.d = str;
            return this;
        }

        public a h(int i) {
            this.b = i;
            return this;
        }

        public y77 i() {
            return new y77(this);
        }

        public a j(y67 y67Var) {
            this.e = y67Var;
            return this;
        }

        public a k(String str) {
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y77) {
            return TextUtils.equals(this.a, ((y77) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "sharePkgName : " + this.a + "\nbgColor: " + this.b + "\napkLogo: " + this.c + "\napkName: " + this.d + "\nshareDest: " + this.e + "\n";
    }

    public y77(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }
}
