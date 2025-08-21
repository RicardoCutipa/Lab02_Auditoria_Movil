package s1;

import android.os.Looper;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final a f4361a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final t f4362b = new t();

    /* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
    /* loaded from: classes.dex */
    public static final class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public final o1.a f4363a = new o1.a(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f4363a.post(runnable);
        }
    }
}
