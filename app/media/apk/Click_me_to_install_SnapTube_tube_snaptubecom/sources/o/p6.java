package o;

import android.content.Context;
import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class p6 {

    /* loaded from: classes.dex */
    public static final class a {
        public final Object a;

        public a(Object obj) {
            this.a = obj;
        }

        public final Object a() {
            return this.a;
        }
    }

    public abstract Intent createIntent(Context context, Object obj);

    @Nullable
    public a getSynchronousResult(@NotNull Context context, Object obj) {
        cr3.f(context, "context");
        return null;
    }

    public abstract Object parseResult(int i, Intent intent);
}
