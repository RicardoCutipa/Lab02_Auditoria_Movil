package o;

import androidx.lifecycle.LiveData;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public interface j83 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ LiveData a(j83 j83Var, String str, long j, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = TimeUnit.SECONDS.toMillis(8L);
                }
                return j83Var.b(str, j);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }

        public static /* synthetic */ LiveData b(j83 j83Var, String str, long j, long j2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = TimeUnit.SECONDS.toMillis(8L);
                }
                long j3 = j;
                if ((i & 4) != 0) {
                    j2 = TimeUnit.HOURS.toMillis(3L);
                }
                return j83Var.a(str, j3, j2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
    }

    LiveData a(String str, long j, long j2);

    LiveData b(String str, long j);

    void delete(String str);
}
