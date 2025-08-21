package o;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public class je0 implements cv4 {
    public final b a;

    /* loaded from: classes.dex */
    public interface b {
        Class a();

        Object b(byte[] bArr);
    }

    public je0(b bVar) {
        this.a = bVar;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(byte[] bArr, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(bArr), new c(bArr, this.a));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(byte[] bArr) {
        return true;
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {

        /* renamed from: o.je0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0532a implements b {
            public C0532a() {
            }

            @Override // o.je0.b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // o.je0.b
            /* renamed from: c */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new je0(new C0532a());
        }

        @Override // o.dv4
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public static class c implements qc1 {
        public final byte[] a;
        public final b b;

        public c(byte[] bArr, b bVar) {
            this.a = bArr;
            this.b = bVar;
        }

        @Override // o.qc1
        public Class a() {
            return this.b.a();
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            aVar.f(this.b.b(this.a));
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

    /* loaded from: classes.dex */
    public static class d implements dv4 {

        /* loaded from: classes.dex */
        public class a implements b {
            public a() {
            }

            @Override // o.je0.b
            public Class a() {
                return InputStream.class;
            }

            @Override // o.je0.b
            /* renamed from: c */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new je0(new a());
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
