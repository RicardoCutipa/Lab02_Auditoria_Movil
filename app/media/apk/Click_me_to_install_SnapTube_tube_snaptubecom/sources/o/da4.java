package o;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
/* loaded from: classes.dex */
public final class da4 {
    private final String a;
    private final LocusId b;

    @RequiresApi(29)
    /* loaded from: classes.dex */
    public static class a {
        @NonNull
        public static LocusId a(@NonNull String str) {
            return new LocusId(str);
        }

        @NonNull
        public static String b(@NonNull LocusId locusId) {
            return locusId.getId();
        }
    }

    public da4(@NonNull String str) {
        this.a = (String) e26.j(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = a.a(str);
        } else {
            this.b = null;
        }
    }

    @NonNull
    private String a() {
        int length = this.a.length();
        return length + "_chars";
    }

    @NonNull
    @RequiresApi(29)
    public static da4 c(@NonNull LocusId locusId) {
        e26.h(locusId, "locusId cannot be null");
        return new da4((String) e26.j(a.b(locusId), "id cannot be empty"));
    }

    @NonNull
    @RequiresApi(29)
    public LocusId b() {
        return this.b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || da4.class != obj.getClass()) {
            return false;
        }
        da4 da4Var = (da4) obj;
        String str = this.a;
        if (str == null) {
            if (da4Var.a == null) {
                return true;
            }
            return false;
        }
        return str.equals(da4Var.a);
    }

    public int hashCode() {
        int hashCode;
        String str = this.a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return 31 + hashCode;
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + a() + "]";
    }
}
