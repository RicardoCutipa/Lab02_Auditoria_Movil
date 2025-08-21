package o;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
/* loaded from: classes.dex */
public abstract class ek3 {

    /* loaded from: classes.dex */
    public static final class a {
        public final MemoryCache$Key a;
        public final boolean b;
        public final DataSource c;
        public final boolean d;

        public a(MemoryCache$Key memoryCache$Key, boolean z, DataSource dataSource, boolean z2) {
            cr3.f(dataSource, "dataSource");
            this.a = memoryCache$Key;
            this.b = z;
            this.c = dataSource;
            this.d = z2;
        }

        public final DataSource a() {
            return this.c;
        }

        public final boolean b() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (cr3.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode;
            MemoryCache$Key memoryCache$Key = this.a;
            if (memoryCache$Key == null) {
                hashCode = 0;
            } else {
                hashCode = memoryCache$Key.hashCode();
            }
            int i = hashCode * 31;
            boolean z = this.b;
            int i2 = 1;
            int i3 = z;
            if (z != 0) {
                i3 = 1;
            }
            int hashCode2 = (((i + i3) * 31) + this.c.hashCode()) * 31;
            boolean z2 = this.d;
            if (!z2) {
                i2 = z2 ? 1 : 0;
            }
            return hashCode2 + i2;
        }

        public String toString() {
            return "Metadata(memoryCacheKey=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", isPlaceholderMemoryCacheKeyPresent=" + this.d + ')';
        }
    }

    public ek3() {
    }

    public abstract Drawable a();

    public abstract dk3 b();

    public /* synthetic */ ek3(nf1 nf1Var) {
        this();
    }
}
