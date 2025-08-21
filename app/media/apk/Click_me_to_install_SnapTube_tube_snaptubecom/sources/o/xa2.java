package o;

import com.snaptube.extractor.pluginlib.models.PageContext;
/* loaded from: classes4.dex */
public class xa2 {
    public PageContext a;
    public pd3 b;
    public boolean c;

    /* loaded from: classes4.dex */
    public static final class a {
        public PageContext a;
        public pd3 b;
        public boolean c;

        public xa2 d() {
            return new xa2(this);
        }

        public a e(boolean z) {
            this.c = z;
            return this;
        }

        public a f(PageContext pageContext) {
            this.a = pageContext;
            return this;
        }

        public a g(pd3 pd3Var) {
            this.b = pd3Var;
            return this;
        }

        public a() {
        }
    }

    public static a d() {
        return new a();
    }

    public PageContext a() {
        return this.a;
    }

    public pd3 b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void e(pd3 pd3Var) {
        this.b = pd3Var;
    }

    public xa2(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
    }
}
