package o;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.android.HandlerContext;
/* loaded from: classes5.dex */
public final class eh implements gh4 {
    @Override // o.gh4
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // o.gh4
    public fh4 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HandlerContext(f13.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // o.gh4
    public int c() {
        return 1073741823;
    }
}
