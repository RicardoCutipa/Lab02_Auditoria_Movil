package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o.a22;
import o.e26;
import o.pt;
import o.wa8;
@AnyThread
/* loaded from: classes.dex */
public class EmojiCompat {
    private static final Object n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f48o = new Object();
    @Nullable
    @GuardedBy("INSTANCE_LOCK")
    private static volatile EmojiCompat p;
    @NonNull
    @GuardedBy("mInitLock")
    private final Set<e> b;
    @NonNull
    private final b e;
    @NonNull
    final g f;
    final boolean g;
    final boolean h;
    @Nullable
    final int[] i;
    private final boolean j;
    private final int k;
    private final int l;
    private final d m;
    @NonNull
    private final ReadWriteLock a = new ReentrantReadWriteLock();
    @GuardedBy("mInitLock")
    private volatile int c = 3;
    @NonNull
    private final Handler d = new Handler(Looper.getMainLooper());

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface CodepointSequenceMatchResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface LoadStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface ReplaceStrategy {
    }

    @RequiresApi(19)
    /* loaded from: classes.dex */
    public static final class a extends b {
        private volatile androidx.emoji2.text.d b;
        private volatile androidx.emoji2.text.h c;

        /* renamed from: androidx.emoji2.text.EmojiCompat$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0019a extends h {
            public C0019a() {
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void a(@Nullable Throwable th) {
                a.this.a.m(th);
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void b(@NonNull androidx.emoji2.text.h hVar) {
                a.this.d(hVar);
            }
        }

        public a(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        public void a() {
            try {
                this.a.f.a(new C0019a());
            } catch (Throwable th) {
                this.a.m(th);
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        public CharSequence b(@NonNull CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return this.b.h(charSequence, i, i2, i3, z);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        public void c(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.a.g);
        }

        public void d(@NonNull androidx.emoji2.text.h hVar) {
            if (hVar == null) {
                this.a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.c = hVar;
            androidx.emoji2.text.h hVar2 = this.c;
            i iVar = new i();
            d dVar = this.a.m;
            EmojiCompat emojiCompat = this.a;
            this.b = new androidx.emoji2.text.d(hVar2, iVar, dVar, emojiCompat.h, emojiCompat.i);
            this.a.n();
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        final EmojiCompat a;

        public b(EmojiCompat emojiCompat) {
            this.a = emojiCompat;
        }

        public abstract void a();

        public abstract CharSequence b(@NonNull CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, boolean z);

        public abstract void c(@NonNull EditorInfo editorInfo);
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        @NonNull
        final g a;
        boolean b;
        boolean c;
        @Nullable
        int[] d;
        @Nullable
        Set<e> e;
        boolean f;
        int g = -16711936;
        int h = 0;
        @NonNull
        d i = new androidx.emoji2.text.b();

        public c(@NonNull g gVar) {
            e26.h(gVar, "metadataLoader cannot be null.");
            this.a = gVar;
        }

        @NonNull
        public final g a() {
            return this.a;
        }

        @NonNull
        public c b(int i) {
            this.h = i;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a(@NonNull CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3);
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public void a(@Nullable Throwable th) {
        }

        public void b() {
        }
    }

    /* loaded from: classes.dex */
    public static class f implements Runnable {
        private final List<e> a;
        private final Throwable b;
        private final int c;

        public f(@NonNull e eVar, int i) {
            this(Arrays.asList((e) e26.h(eVar, "initCallback cannot be null")), i, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.a.size();
            int i = 0;
            if (this.c != 1) {
                while (i < size) {
                    this.a.get(i).a(this.b);
                    i++;
                }
                return;
            }
            while (i < size) {
                this.a.get(i).b();
                i++;
            }
        }

        public f(@NonNull Collection<e> collection, int i) {
            this(collection, i, null);
        }

        public f(@NonNull Collection<e> collection, int i, @Nullable Throwable th) {
            e26.h(collection, "initCallbacks cannot be null");
            this.a = new ArrayList(collection);
            this.c = i;
            this.b = th;
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(@NonNull h hVar);
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract void a(@Nullable Throwable th);

        public abstract void b(@NonNull androidx.emoji2.text.h hVar);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class i {
        public a22 a(@NonNull EmojiMetadata emojiMetadata) {
            return new wa8(emojiMetadata);
        }
    }

    private EmojiCompat(@NonNull c cVar) {
        this.g = cVar.b;
        this.h = cVar.c;
        this.i = cVar.d;
        this.j = cVar.f;
        this.k = cVar.g;
        this.f = cVar.a;
        this.l = cVar.h;
        this.m = cVar.i;
        pt ptVar = new pt();
        this.b = ptVar;
        Set<e> set = cVar.e;
        if (set != null && !set.isEmpty()) {
            ptVar.addAll(cVar.e);
        }
        this.e = new a(this);
        l();
    }

    @NonNull
    public static EmojiCompat b() {
        EmojiCompat emojiCompat;
        boolean z;
        synchronized (n) {
            emojiCompat = p;
            if (emojiCompat != null) {
                z = true;
            } else {
                z = false;
            }
            e26.i(z, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    public static boolean e(@NonNull InputConnection inputConnection, @NonNull Editable editable, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, boolean z) {
        return androidx.emoji2.text.d.c(inputConnection, editable, i2, i3, z);
    }

    public static boolean f(@NonNull Editable editable, int i2, @NonNull KeyEvent keyEvent) {
        return androidx.emoji2.text.d.d(editable, i2, keyEvent);
    }

    @NonNull
    public static EmojiCompat g(@NonNull c cVar) {
        EmojiCompat emojiCompat = p;
        if (emojiCompat == null) {
            synchronized (n) {
                try {
                    emojiCompat = p;
                    if (emojiCompat == null) {
                        emojiCompat = new EmojiCompat(cVar);
                        p = emojiCompat;
                    }
                } finally {
                }
            }
        }
        return emojiCompat;
    }

    public static boolean h() {
        if (p != null) {
            return true;
        }
        return false;
    }

    private boolean j() {
        if (d() == 1) {
            return true;
        }
        return false;
    }

    private void l() {
        this.a.writeLock().lock();
        try {
            if (this.l == 0) {
                this.c = 0;
            }
            this.a.writeLock().unlock();
            if (d() == 0) {
                this.e.a();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int c() {
        return this.k;
    }

    public int d() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean i() {
        return this.j;
    }

    public void k() {
        boolean z = true;
        if (this.l != 1) {
            z = false;
        }
        e26.i(z, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            this.e.a();
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void m(@Nullable Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new f(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public void n() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new f(arrayList, this.c));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @Nullable
    @CheckResult
    public CharSequence o(@Nullable CharSequence charSequence) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        return p(charSequence, 0, length);
    }

    @Nullable
    @CheckResult
    public CharSequence p(@Nullable CharSequence charSequence, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        return q(charSequence, i2, i3, Integer.MAX_VALUE);
    }

    @Nullable
    @CheckResult
    public CharSequence q(@Nullable CharSequence charSequence, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4) {
        return r(charSequence, i2, i3, i4, 0);
    }

    @Nullable
    @CheckResult
    public CharSequence r(@Nullable CharSequence charSequence, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4, int i5) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        e26.i(j(), "Not initialized yet");
        e26.e(i2, "start cannot be negative");
        e26.e(i3, "end cannot be negative");
        e26.e(i4, "maxEmojiCount cannot be negative");
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        e26.b(z, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        if (i2 <= charSequence.length()) {
            z2 = true;
        } else {
            z2 = false;
        }
        e26.b(z2, "start should be < than charSequence length");
        if (i3 <= charSequence.length()) {
            z3 = true;
        } else {
            z3 = false;
        }
        e26.b(z3, "end should be < than charSequence length");
        if (charSequence.length() != 0 && i2 != i3) {
            if (i5 != 1) {
                if (i5 != 2) {
                    z4 = this.g;
                } else {
                    z4 = false;
                }
            } else {
                z4 = true;
            }
            return this.e.b(charSequence, i2, i3, i4, z4);
        }
        return charSequence;
    }

    public void s(@NonNull e eVar) {
        e26.h(eVar, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c != 1 && this.c != 2) {
                this.b.add(eVar);
                this.a.writeLock().unlock();
            }
            this.d.post(new f(eVar, this.c));
            this.a.writeLock().unlock();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public void t(@NonNull e eVar) {
        e26.h(eVar, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            this.b.remove(eVar);
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void u(@NonNull EditorInfo editorInfo) {
        if (j() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.e.c(editorInfo);
        }
    }
}
