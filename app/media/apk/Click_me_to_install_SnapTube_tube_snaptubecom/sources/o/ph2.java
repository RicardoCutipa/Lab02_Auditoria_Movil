package o;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public class ph2 implements cv4 {
    public final d a;

    /* loaded from: classes.dex */
    public static class b extends a {

        /* loaded from: classes.dex */
        public class a implements d {
            @Override // o.ph2.d
            public Class a() {
                return ParcelFileDescriptor.class;
            }

            @Override // o.ph2.d
            /* renamed from: d */
            public void b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            @Override // o.ph2.d
            /* renamed from: e */
            public ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        Class a();

        void b(Object obj);

        Object c(File file);
    }

    /* loaded from: classes.dex */
    public static class e extends a {

        /* loaded from: classes.dex */
        public class a implements d {
            @Override // o.ph2.d
            public Class a() {
                return InputStream.class;
            }

            @Override // o.ph2.d
            /* renamed from: d */
            public void b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // o.ph2.d
            /* renamed from: e */
            public InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public ph2(d dVar) {
        this.a = dVar;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(File file, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(file), new c(file, this.a));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(File file) {
        return true;
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public final d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // o.dv4
        public final cv4 c(fx4 fx4Var) {
            return new ph2(this.a);
        }

        @Override // o.dv4
        public final void a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements qc1 {
        public final File a;
        public final d b;
        public Object c;

        public c(File file, d dVar) {
            this.a = file;
            this.b = dVar;
        }

        @Override // o.qc1
        public Class a() {
            return this.b.a();
        }

        @Override // o.qc1
        public void b() {
            Object obj = this.c;
            if (obj != null) {
                try {
                    this.b.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            try {
                Object c = this.b.c(this.a);
                this.c = c;
                aVar.f(c);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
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
}
