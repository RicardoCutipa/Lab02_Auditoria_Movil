package o;

import android.os.Environment;
import android.os.StatFs;
import com.snaptube.premium.configs.Config;
/* loaded from: classes3.dex */
public abstract class eh2 {

    /* loaded from: classes3.dex */
    public interface a {
        boolean a();
    }

    /* loaded from: classes3.dex */
    public static class b implements a {
        public static long b() {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        }

        @Override // o.eh2.a
        public boolean a() {
            boolean z;
            if (!Config.h()) {
                if (b() < 268435456 && "mounted".equals(Environment.getExternalStorageState())) {
                    z = true;
                } else {
                    z = false;
                }
                Config.D6(z);
                return z;
            }
            return Config.i2();
        }
    }

    public static final a a() {
        return new b();
    }
}
