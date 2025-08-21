package androidx.work;

import android.content.Context;
import androidx.work.a;
import java.util.Collections;
import java.util.List;
import o.a59;
import o.dm3;
import o.gb4;
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements dm3 {
    public static final String a = gb4.f("WrkMgrInitializer");

    @Override // o.dm3
    /* renamed from: b */
    public a59 a(Context context) {
        gb4.c().a(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        a59.j(context, new a.b().a());
        return a59.h(context);
    }

    @Override // o.dm3
    public List dependencies() {
        return Collections.emptyList();
    }
}
