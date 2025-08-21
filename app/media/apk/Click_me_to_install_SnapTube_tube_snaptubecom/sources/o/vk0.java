package o;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Result;
/* loaded from: classes5.dex */
public final class vk0 {
    public static final vk0 a = new vk0();
    public static final kotlin.collections.c b = new kotlin.collections.c();
    public static int c;
    public static final int d;

    static {
        Object m508constructorimpl;
        int i;
        try {
            Result.a aVar = Result.Companion;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            cr3.e(property, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");
            m508constructorimpl = Result.m508constructorimpl(vq7.m(property));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = null;
        }
        Integer num = (Integer) m508constructorimpl;
        if (num != null) {
            i = num.intValue();
        } else {
            i = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }
        d = i;
    }

    public final void a(char[] cArr) {
        cr3.f(cArr, "array");
        synchronized (this) {
            try {
                int i = c;
                if (cArr.length + i < d) {
                    c = i + cArr.length;
                    b.addLast(cArr);
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final char[] b() {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) b.m();
            if (cArr != null) {
                c -= cArr.length;
            } else {
                cArr = null;
            }
        }
        if (cArr == null) {
            return new char[128];
        }
        return cArr;
    }
}
