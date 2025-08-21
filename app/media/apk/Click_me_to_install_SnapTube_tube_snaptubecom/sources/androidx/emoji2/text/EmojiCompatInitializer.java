package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import o.dm3;
import o.e01;
import o.h68;
import o.ig1;
import o.j24;
import o.jg1;
import o.vo;
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements dm3 {

    @RequiresApi(19)
    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.c {
        public a(Context context) {
            super(new b(context));
            b(1);
        }
    }

    @RequiresApi(19)
    /* loaded from: classes.dex */
    public static class b implements EmojiCompat.g {
        private final Context a;

        /* loaded from: classes.dex */
        public class a extends EmojiCompat.h {
            final /* synthetic */ EmojiCompat.h a;
            final /* synthetic */ ThreadPoolExecutor b;

            public a(EmojiCompat.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.a = hVar;
                this.b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void a(@Nullable Throwable th) {
                try {
                    this.a.a(th);
                } finally {
                    this.b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void b(@NonNull h hVar) {
                try {
                    this.a.b(hVar);
                } finally {
                    this.b.shutdown();
                }
            }
        }

        public b(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.EmojiCompat.g
        public void a(@NonNull final EmojiCompat.h hVar) {
            final ThreadPoolExecutor b = e01.b("EmojiCompatInitializer");
            b.execute(new Runnable() { // from class: androidx.emoji2.text.c
                @Override // java.lang.Runnable
                public final void run() {
                    EmojiCompatInitializer.b.this.d(hVar, b);
                }
            });
        }

        @WorkerThread
        /* renamed from: c */
        public void d(@NonNull EmojiCompat.h hVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                e a2 = androidx.emoji2.text.a.a(this.a);
                if (a2 != null) {
                    a2.c(threadPoolExecutor);
                    a2.a().a(new a(hVar, threadPoolExecutor));
                    return;
                }
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            } catch (Throwable th) {
                hVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                h68.a("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.h()) {
                    EmojiCompat.b().k();
                }
            } finally {
                h68.b();
            }
        }
    }

    @Override // o.dm3
    @NonNull
    /* renamed from: b */
    public Boolean a(@NonNull Context context) {
        EmojiCompat.g(new a(context));
        c(context);
        return Boolean.TRUE;
    }

    @RequiresApi(19)
    public void c(@NonNull Context context) {
        final Lifecycle lifecycle = ((j24) vo.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new jg1() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // o.jg1
            public /* synthetic */ void F(j24 j24Var) {
                ig1.c(this, j24Var);
            }

            @Override // o.jg1
            public void M(@NonNull j24 j24Var) {
                EmojiCompatInitializer.this.d();
                lifecycle.d(this);
            }

            @Override // o.jg1
            public /* synthetic */ void onDestroy(j24 j24Var) {
                ig1.b(this, j24Var);
            }

            @Override // o.jg1
            public /* synthetic */ void onStart(j24 j24Var) {
                ig1.e(this, j24Var);
            }

            @Override // o.jg1
            public /* synthetic */ void onStop(j24 j24Var) {
                ig1.f(this, j24Var);
            }

            @Override // o.jg1
            public /* synthetic */ void u(j24 j24Var) {
                ig1.a(this, j24Var);
            }
        });
    }

    @RequiresApi(19)
    public void d() {
        e01.d().postDelayed(new c(), 500L);
    }

    @Override // o.dm3
    @NonNull
    public List<Class<? extends dm3>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
