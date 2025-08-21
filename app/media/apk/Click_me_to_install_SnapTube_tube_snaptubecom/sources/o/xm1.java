package o;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
/* loaded from: classes.dex */
public abstract class xm1 {
    public static final xm1 a = new a();
    public static final xm1 b = new b();
    public static final xm1 c = new c();
    public static final xm1 d = new d();
    public static final xm1 e = new e();

    /* loaded from: classes.dex */
    public class a extends xm1 {
        @Override // o.xm1
        public boolean a() {
            return true;
        }

        @Override // o.xm1
        public boolean b() {
            return true;
        }

        @Override // o.xm1
        public boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // o.xm1
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource != DataSource.RESOURCE_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class b extends xm1 {
        @Override // o.xm1
        public boolean a() {
            return false;
        }

        @Override // o.xm1
        public boolean b() {
            return false;
        }

        @Override // o.xm1
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // o.xm1
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class c extends xm1 {
        @Override // o.xm1
        public boolean a() {
            return true;
        }

        @Override // o.xm1
        public boolean b() {
            return false;
        }

        @Override // o.xm1
        public boolean c(DataSource dataSource) {
            if (dataSource != DataSource.DATA_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }

        @Override // o.xm1
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class d extends xm1 {
        @Override // o.xm1
        public boolean a() {
            return false;
        }

        @Override // o.xm1
        public boolean b() {
            return true;
        }

        @Override // o.xm1
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // o.xm1
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource != DataSource.RESOURCE_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class e extends xm1 {
        @Override // o.xm1
        public boolean a() {
            return true;
        }

        @Override // o.xm1
        public boolean b() {
            return true;
        }

        @Override // o.xm1
        public boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // o.xm1
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED) {
                return true;
            }
            return false;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
