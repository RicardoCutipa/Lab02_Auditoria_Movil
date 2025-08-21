package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(pl8 pl8Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = pl8Var.p(iconCompat.a, 1);
        iconCompat.c = pl8Var.j(iconCompat.c, 2);
        iconCompat.d = pl8Var.r(iconCompat.d, 3);
        iconCompat.e = pl8Var.p(iconCompat.e, 4);
        iconCompat.f = pl8Var.p(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) pl8Var.r(iconCompat.g, 6);
        iconCompat.i = pl8Var.t(iconCompat.i, 7);
        iconCompat.j = pl8Var.t(iconCompat.j, 8);
        iconCompat.q();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, pl8 pl8Var) {
        pl8Var.x(true, true);
        iconCompat.r(pl8Var.f());
        int i = iconCompat.a;
        if (-1 != i) {
            pl8Var.F(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            pl8Var.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            pl8Var.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            pl8Var.F(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            pl8Var.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            pl8Var.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            pl8Var.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            pl8Var.J(str2, 8);
        }
    }
}
