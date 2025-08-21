package o;

import android.content.Context;
import java.io.File;
import o.cn1;
/* loaded from: classes.dex */
public final class xq3 extends cn1 {

    /* loaded from: classes.dex */
    public class a implements cn1.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // o.cn1.a
        public File a() {
            File cacheDir = this.a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            if (this.b != null) {
                return new File(cacheDir, this.b);
            }
            return cacheDir;
        }
    }

    public xq3(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public xq3(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
