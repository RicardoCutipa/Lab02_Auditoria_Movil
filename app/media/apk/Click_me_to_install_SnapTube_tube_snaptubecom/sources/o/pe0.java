package o;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public class pe0 implements cv4 {
    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(File file, int i, int i2, pj5 pj5Var) {
        return new cv4.a(new tc5(file), new a(file));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(File file) {
        return true;
    }

    /* loaded from: classes.dex */
    public static final class a implements qc1 {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // o.qc1
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            try {
                aVar.f(se0.a(this.a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.c(e);
            }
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
    public static class b implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new pe0();
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
