package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
/* loaded from: classes.dex */
public abstract class ListenableWorker {

    /* renamed from: a  reason: collision with root package name */
    public Context f202a;

    /* renamed from: b  reason: collision with root package name */
    public WorkerParameters f203b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f204c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f205d;
    public boolean e;

    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: androidx.work.ListenableWorker$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0002a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final androidx.work.b f206a = androidx.work.b.f222b;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && C0002a.class == obj.getClass()) {
                    return this.f206a.equals(((C0002a) obj).f206a);
                }
                return false;
            }

            public final int hashCode() {
                return this.f206a.hashCode() + (C0002a.class.getName().hashCode() * 31);
            }

            public final String toString() {
                StringBuilder c6 = c.b.c("Failure {mOutputData=");
                c6.append(this.f206a);
                c6.append('}');
                return c6.toString();
            }
        }

        /* loaded from: classes.dex */
        public static final class b extends a {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && b.class == obj.getClass()) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return b.class.getName().hashCode();
            }

            public final String toString() {
                return "Retry";
            }
        }

        /* loaded from: classes.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public final androidx.work.b f207a;

            public c() {
                this(androidx.work.b.f222b);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && c.class == obj.getClass()) {
                    return this.f207a.equals(((c) obj).f207a);
                }
                return false;
            }

            public final int hashCode() {
                return this.f207a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            public final String toString() {
                StringBuilder c6 = c.b.c("Success {mOutputData=");
                c6.append(this.f207a);
                c6.append('}');
                return c6.toString();
            }

            public c(androidx.work.b bVar) {
                this.f207a = bVar;
            }
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context != null) {
            if (workerParameters != null) {
                this.f202a = context;
                this.f203b = workerParameters;
                return;
            }
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        throw new IllegalArgumentException("Application Context is null");
    }

    public boolean a() {
        return this.e;
    }

    public void b() {
    }

    public abstract i0.c d();

    public final void f() {
        this.f204c = true;
        b();
    }
}
