package o;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public class gd8 implements cv4 {
    public static final gd8 a = new gd8();

    public static gd8 c() {
        return a;
    }

    @Override // o.cv4
    public boolean a(Object obj) {
        return true;
    }

    @Override // o.cv4
    public cv4.a b(Object obj, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(obj), new b(obj));
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public static final a a = new a();

        public static a b() {
            return a;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return gd8.c();
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b implements qc1 {
        public final Object a;

        public b(Object obj) {
            this.a = obj;
        }

        @Override // o.qc1
        public Class a() {
            return this.a.getClass();
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            aVar.f(this.a);
        }

        @Override // o.qc1
        public DataSource e() {
            return DataSource.LOCAL;
        }

        @Override // o.qc1
        public void b() {
        }

        @Override // o.qc1
        public void cancel() {
        }
    }
}
