package o;

import android.content.Context;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public abstract class a59 {
    public static a59 h(Context context) {
        return c59.q(context);
    }

    public static void j(Context context, androidx.work.a aVar) {
        c59.j(context, aVar);
    }

    public final r49 a(String str, ExistingWorkPolicy existingWorkPolicy, androidx.work.c cVar) {
        return b(str, existingWorkPolicy, Collections.singletonList(cVar));
    }

    public abstract r49 b(String str, ExistingWorkPolicy existingWorkPolicy, List list);

    public final fi5 c(androidx.work.e eVar) {
        return d(Collections.singletonList(eVar));
    }

    public abstract fi5 d(List list);

    public abstract fi5 e(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.d dVar);

    public fi5 f(String str, ExistingWorkPolicy existingWorkPolicy, androidx.work.c cVar) {
        return g(str, existingWorkPolicy, Collections.singletonList(cVar));
    }

    public abstract fi5 g(String str, ExistingWorkPolicy existingWorkPolicy, List list);

    public abstract i44 i(String str);
}
