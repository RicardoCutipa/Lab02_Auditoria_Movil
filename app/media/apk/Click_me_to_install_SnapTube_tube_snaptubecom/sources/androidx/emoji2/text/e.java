package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.provider.FontsContractCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.e;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import o.e01;
import o.e26;
import o.fp2;
import o.h68;
import o.va8;
/* loaded from: classes.dex */
public class e extends EmojiCompat.c {
    private static final a j = new a();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class a {
        @Nullable
        public Typeface a(@NonNull Context context, @NonNull FontsContractCompat.b bVar) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.a(context, null, new FontsContractCompat.b[]{bVar});
        }

        @NonNull
        public FontsContractCompat.a b(@NonNull Context context, @NonNull fp2 fp2Var) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.b(context, null, fp2Var);
        }

        public void c(@NonNull Context context, @NonNull Uri uri, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void d(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* loaded from: classes.dex */
    public static class b implements EmojiCompat.g {
        @NonNull
        private final Context a;
        @NonNull
        private final fp2 b;
        @NonNull
        private final a c;
        @NonNull
        private final Object d = new Object();
        @Nullable
        @GuardedBy("mLock")
        private Handler e;
        @Nullable
        @GuardedBy("mLock")
        private Executor f;
        @Nullable
        @GuardedBy("mLock")
        private ThreadPoolExecutor g;
        @Nullable
        @GuardedBy("mLock")
        private c h;
        @Nullable
        @GuardedBy("mLock")
        EmojiCompat.h i;
        @Nullable
        @GuardedBy("mLock")
        private ContentObserver j;
        @Nullable
        @GuardedBy("mLock")
        private Runnable k;

        /* loaded from: classes.dex */
        public class a extends ContentObserver {
            public a(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                b.this.d();
            }
        }

        public b(@NonNull Context context, @NonNull fp2 fp2Var, @NonNull a aVar) {
            e26.h(context, "Context cannot be null");
            e26.h(fp2Var, "FontRequest cannot be null");
            this.a = context.getApplicationContext();
            this.b = fp2Var;
            this.c = aVar;
        }

        private void b() {
            synchronized (this.d) {
                try {
                    this.i = null;
                    ContentObserver contentObserver = this.j;
                    if (contentObserver != null) {
                        this.c.d(this.a, contentObserver);
                        this.j = null;
                    }
                    Handler handler = this.e;
                    if (handler != null) {
                        handler.removeCallbacks(this.k);
                    }
                    this.e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f = null;
                    this.g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @WorkerThread
        private FontsContractCompat.b e() {
            try {
                FontsContractCompat.a b = this.c.b(this.a, this.b);
                if (b.c() == 0) {
                    FontsContractCompat.b[] b2 = b.b();
                    if (b2 != null && b2.length != 0) {
                        return b2[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b.c() + ")");
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }

        @RequiresApi(19)
        @WorkerThread
        private void f(Uri uri, long j) {
            synchronized (this.d) {
                try {
                    Handler handler = this.e;
                    if (handler == null) {
                        handler = e01.d();
                        this.e = handler;
                    }
                    if (this.j == null) {
                        a aVar = new a(handler);
                        this.j = aVar;
                        this.c.c(this.a, uri, aVar);
                    }
                    if (this.k == null) {
                        this.k = new Runnable() { // from class: androidx.emoji2.text.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                e.b.this.d();
                            }
                        };
                    }
                    handler.postDelayed(this.k, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.g
        @RequiresApi(19)
        public void a(@NonNull EmojiCompat.h hVar) {
            e26.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.d) {
                this.i = hVar;
            }
            d();
        }

        @RequiresApi(19)
        @WorkerThread
        public void c() {
            synchronized (this.d) {
                try {
                    if (this.i == null) {
                        return;
                    }
                    try {
                        FontsContractCompat.b e = e();
                        int b = e.b();
                        if (b == 2) {
                            synchronized (this.d) {
                                c cVar = this.h;
                                if (cVar != null) {
                                    long a2 = cVar.a();
                                    if (a2 >= 0) {
                                        f(e.d(), a2);
                                        return;
                                    }
                                }
                            }
                        }
                        if (b == 0) {
                            h68.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface a3 = this.c.a(this.a, e);
                            ByteBuffer f = va8.f(this.a, null, e.d());
                            if (f != null && a3 != null) {
                                h b2 = h.b(a3, f);
                                h68.b();
                                synchronized (this.d) {
                                    EmojiCompat.h hVar = this.i;
                                    if (hVar != null) {
                                        hVar.b(b2);
                                    }
                                }
                                b();
                                return;
                            }
                            throw new RuntimeException("Unable to open file.");
                        }
                        throw new RuntimeException("fetchFonts result is not OK. (" + b + ")");
                    } catch (Throwable th) {
                        synchronized (this.d) {
                            try {
                                EmojiCompat.h hVar2 = this.i;
                                if (hVar2 != null) {
                                    hVar2.a(th);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @RequiresApi(19)
        public void d() {
            synchronized (this.d) {
                try {
                    if (this.i == null) {
                        return;
                    }
                    if (this.f == null) {
                        ThreadPoolExecutor b = e01.b("emojiCompat");
                        this.g = b;
                        this.f = b;
                    }
                    this.f.execute(new Runnable() { // from class: androidx.emoji2.text.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            e.b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void g(@NonNull Executor executor) {
            synchronized (this.d) {
                this.f = executor;
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract long a();
    }

    public e(@NonNull Context context, @NonNull fp2 fp2Var) {
        super(new b(context, fp2Var, j));
    }

    @NonNull
    public e c(@NonNull Executor executor) {
        ((b) a()).g(executor);
        return this;
    }
}
