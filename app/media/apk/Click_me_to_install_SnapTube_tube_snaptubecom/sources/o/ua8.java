package o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ua8 {
    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, FontResourcesParserCompat.c> a = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public class a implements c<FontsContractCompat.b> {
        public a() {
        }

        @Override // o.ua8.c
        /* renamed from: c */
        public int b(FontsContractCompat.b bVar) {
            return bVar.e();
        }

        @Override // o.ua8.c
        /* renamed from: d */
        public boolean a(FontsContractCompat.b bVar) {
            return bVar.f();
        }
    }

    /* loaded from: classes.dex */
    public class b implements c<FontResourcesParserCompat.d> {
        public b() {
        }

        @Override // o.ua8.c
        /* renamed from: c */
        public int b(FontResourcesParserCompat.d dVar) {
            return dVar.e();
        }

        @Override // o.ua8.c
        /* renamed from: d */
        public boolean a(FontResourcesParserCompat.d dVar) {
            return dVar.f();
        }
    }

    /* loaded from: classes.dex */
    public interface c<T> {
        boolean a(T t);

        int b(T t);
    }

    private void a(Typeface typeface, FontResourcesParserCompat.c cVar) {
        long j = j(typeface);
        if (j != 0) {
            this.a.put(Long.valueOf(j), cVar);
        }
    }

    private FontResourcesParserCompat.d f(FontResourcesParserCompat.c cVar, int i) {
        return (FontResourcesParserCompat.d) g(cVar.a(), i, new b());
    }

    private static <T> T g(T[] tArr, int i, c<T> cVar) {
        int i2;
        boolean z;
        if ((i & 1) == 0) {
            i2 = 400;
        } else {
            i2 = 700;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return (T) h(tArr, i2, z, cVar);
    }

    private static <T> T h(T[] tArr, int i, boolean z, c<T> cVar) {
        int i2;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = Math.abs(cVar.b(t2) - i) * 2;
            if (cVar.a(t2) == z) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            int i4 = abs + i2;
            if (t == null || i3 > i4) {
                t = t2;
                i3 = i4;
            }
        }
        return t;
    }

    private static long j(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    @Nullable
    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i) {
        FontResourcesParserCompat.d f = f(cVar, i);
        if (f == null) {
            return null;
        }
        Typeface d = oa8.d(context, resources, f.b(), f.a(), 0, i);
        a(d, cVar);
        return d;
    }

    @Nullable
    public Typeface c(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.b[] bVarArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(i(bVarArr, i).d());
            try {
                Typeface d = d(context, inputStream);
                va8.a(inputStream);
                return d;
            } catch (IOException unused) {
                va8.a(inputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                va8.a(inputStream2);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface d(Context context, InputStream inputStream) {
        File e = va8.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (!va8.d(e, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(e.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    @Nullable
    public Typeface e(Context context, Resources resources, int i, String str, int i2) {
        File e = va8.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (!va8.c(e, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(e.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    public FontsContractCompat.b i(FontsContractCompat.b[] bVarArr, int i) {
        return (FontsContractCompat.b) g(bVarArr, i, new a());
    }
}
