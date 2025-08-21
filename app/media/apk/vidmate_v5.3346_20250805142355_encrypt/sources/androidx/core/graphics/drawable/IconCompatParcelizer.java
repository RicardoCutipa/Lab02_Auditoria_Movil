package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.bytedance.boost_multidex.BuildConfig;
import java.nio.charset.Charset;
import w.a;
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i6 = iconCompat.f150a;
        if (aVar.h(1)) {
            i6 = aVar.i();
        }
        iconCompat.f150a = i6;
        byte[] bArr = iconCompat.f152c;
        if (aVar.h(2)) {
            bArr = aVar.f();
        }
        iconCompat.f152c = bArr;
        Parcelable parcelable = iconCompat.f153d;
        if (aVar.h(3)) {
            parcelable = aVar.j();
        }
        iconCompat.f153d = parcelable;
        int i7 = iconCompat.e;
        if (aVar.h(4)) {
            i7 = aVar.i();
        }
        iconCompat.e = i7;
        int i8 = iconCompat.f154f;
        if (aVar.h(5)) {
            i8 = aVar.i();
        }
        iconCompat.f154f = i8;
        Parcelable parcelable2 = iconCompat.f155g;
        if (aVar.h(6)) {
            parcelable2 = aVar.j();
        }
        iconCompat.f155g = (ColorStateList) parcelable2;
        String str = iconCompat.f157i;
        if (aVar.h(7)) {
            str = aVar.k();
        }
        iconCompat.f157i = str;
        String str2 = iconCompat.f158j;
        if (aVar.h(8)) {
            str2 = aVar.k();
        }
        iconCompat.f158j = str2;
        iconCompat.f156h = PorterDuff.Mode.valueOf(iconCompat.f157i);
        switch (iconCompat.f150a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                Parcelable parcelable3 = iconCompat.f153d;
                if (parcelable3 != null) {
                    iconCompat.f151b = parcelable3;
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid icon");
                }
            case 1:
            case 5:
                Parcelable parcelable4 = iconCompat.f153d;
                if (parcelable4 != null) {
                    iconCompat.f151b = parcelable4;
                    break;
                } else {
                    byte[] bArr2 = iconCompat.f152c;
                    iconCompat.f151b = bArr2;
                    iconCompat.f150a = 3;
                    iconCompat.e = 0;
                    iconCompat.f154f = bArr2.length;
                    break;
                }
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f152c, Charset.forName("UTF-16"));
                iconCompat.f151b = str3;
                if (iconCompat.f150a == 2 && iconCompat.f158j == null) {
                    iconCompat.f158j = str3.split(":", -1)[0];
                    break;
                }
                break;
            case 3:
                iconCompat.f151b = iconCompat.f152c;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f157i = iconCompat.f156h.name();
        switch (iconCompat.f150a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                iconCompat.f153d = (Parcelable) iconCompat.f151b;
                break;
            case 1:
            case 5:
                iconCompat.f153d = (Parcelable) iconCompat.f151b;
                break;
            case 2:
                iconCompat.f152c = ((String) iconCompat.f151b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f152c = (byte[]) iconCompat.f151b;
                break;
            case 4:
            case 6:
                iconCompat.f152c = iconCompat.f151b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i6 = iconCompat.f150a;
        if (-1 != i6) {
            aVar.m(1);
            aVar.q(i6);
        }
        byte[] bArr = iconCompat.f152c;
        if (bArr != null) {
            aVar.m(2);
            aVar.o(bArr);
        }
        Parcelable parcelable = iconCompat.f153d;
        if (parcelable != null) {
            aVar.m(3);
            aVar.r(parcelable);
        }
        int i7 = iconCompat.e;
        if (i7 != 0) {
            aVar.m(4);
            aVar.q(i7);
        }
        int i8 = iconCompat.f154f;
        if (i8 != 0) {
            aVar.m(5);
            aVar.q(i8);
        }
        ColorStateList colorStateList = iconCompat.f155g;
        if (colorStateList != null) {
            aVar.m(6);
            aVar.r(colorStateList);
        }
        String str = iconCompat.f157i;
        if (str != null) {
            aVar.m(7);
            aVar.s(str);
        }
        String str2 = iconCompat.f158j;
        if (str2 != null) {
            aVar.m(8);
            aVar.s(str2);
        }
    }
}
