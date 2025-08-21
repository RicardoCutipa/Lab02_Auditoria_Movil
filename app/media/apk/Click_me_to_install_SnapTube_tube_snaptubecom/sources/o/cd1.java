package o;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public final class cd1 implements cv4 {
    public final a a;

    /* loaded from: classes.dex */
    public interface a {
        Class a();

        void b(Object obj);

        Object c(String str);
    }

    public cd1(a aVar) {
        this.a = aVar;
    }

    @Override // o.cv4
    public boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // o.cv4
    public cv4.a b(Object obj, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(obj), new b(obj.toString(), this.a));
    }

    /* loaded from: classes.dex */
    public static final class b implements qc1 {
        public final String a;
        public final a b;
        public Object c;

        public b(String str, a aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // o.qc1
        public Class a() {
            return this.b.a();
        }

        @Override // o.qc1
        public void b() {
            try {
                this.b.b(this.c);
            } catch (IOException unused) {
            }
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            try {
                Object c = this.b.c(this.a);
                this.c = c;
                aVar.f(c);
            } catch (IllegalArgumentException e) {
                aVar.c(e);
            }
        }

        @Override // o.qc1
        public DataSource e() {
            return DataSource.LOCAL;
        }

        @Override // o.qc1
        public void cancel() {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements dv4 {
        public final a a = new a();

        /* loaded from: classes.dex */
        public class a implements a {
            public a() {
            }

            @Override // o.cd1.a
            public Class a() {
                return InputStream.class;
            }

            @Override // o.cd1.a
            /* renamed from: d */
            public void b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // o.cd1.a
            /* renamed from: e */
            public InputStream c(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf != -1) {
                        if (str.substring(0, indexOf).endsWith(";base64")) {
                            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                        }
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new cd1(this.a);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
