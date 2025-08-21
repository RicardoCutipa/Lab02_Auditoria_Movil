package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.a;
import androidx.core.provider.FontsContractCompat;
/* loaded from: classes.dex */
public abstract class oa8 {
    private static final ua8 a;
    private static final je4 b;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class a extends FontsContractCompat.FontRequestCallback {
        @Nullable
        private a.e a;

        public a(@Nullable a.e eVar) {
            this.a = eVar;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void a(int i) {
            a.e eVar = this.a;
            if (eVar != null) {
                eVar.f(i);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void b(@NonNull Typeface typeface) {
            a.e eVar = this.a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new ta8();
        } else if (i >= 28) {
            a = new sa8();
        } else if (i >= 26) {
            a = new ra8();
        } else if (i >= 24 && qa8.m()) {
            a = new qa8();
        } else {
            a = new pa8();
        }
        b = new je4(16);
    }

    @NonNull
    public static Typeface a(@NonNull Context context, @Nullable Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface b(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.b[] bVarArr, int i) {
        return a.c(context, cancellationSignal, bVarArr, i);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface c(@NonNull Context context, @NonNull FontResourcesParserCompat.b bVar, @NonNull Resources resources, int i, @Nullable String str, int i2, int i3, @Nullable a.e eVar, @Nullable Handler handler, boolean z) {
        Typeface b2;
        boolean z2;
        int i4;
        if (bVar instanceof FontResourcesParserCompat.e) {
            FontResourcesParserCompat.e eVar2 = (FontResourcesParserCompat.e) bVar;
            Typeface g = g(eVar2.c());
            if (g != null) {
                if (eVar != null) {
                    eVar.d(g, handler);
                }
                return g;
            }
            if (!z ? eVar == null : eVar2.a() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                i4 = eVar2.d();
            } else {
                i4 = -1;
            }
            b2 = FontsContractCompat.c(context, eVar2.b(), i3, z2, i4, a.e.e(handler), new a(eVar));
        } else {
            b2 = a.b(context, (FontResourcesParserCompat.c) bVar, resources, i3);
            if (eVar != null) {
                if (b2 != null) {
                    eVar.d(b2, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (b2 != null) {
            b.put(e(resources, i, str, i2, i3), b2);
        }
        return b2;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface d(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2, int i3) {
        Typeface e = a.e(context, resources, i, str, i3);
        if (e != null) {
            b.put(e(resources, i, str, i2, i3), e);
        }
        return e;
    }

    private static String e(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface f(@NonNull Resources resources, int i, @Nullable String str, int i2, int i3) {
        return (Typeface) b.get(e(resources, i, str, i2, i3));
    }

    private static Typeface g(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
