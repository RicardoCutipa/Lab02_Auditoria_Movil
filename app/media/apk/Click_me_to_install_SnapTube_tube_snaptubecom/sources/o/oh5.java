package o;

import android.widget.ImageView;
import com.snaptube.util.ProductionEnv;
import java.util.List;
/* loaded from: classes4.dex */
public final class oh5 {
    public static final oh5 a = new oh5();
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final List f;
    public static final xi6 g;

    static {
        String str = i10.a() + "/image/em-video/2d6343d2dc2af105121af2ab9695e8ca_.webp";
        b = str;
        c = i10.a() + "/image/em-video/4faf65772ea4e87eeb014e42c70b428e.png";
        String str2 = i10.a() + "/image/em-video/7ea350989e15de49f8d359f944f1e26d.png";
        d = str2;
        String str3 = i10.a() + "/image/em-video/ffaeda59ab215ed4c6127a19398c43b5.png";
        e = str3;
        f = vu0.o(str2, str3, str);
        q60 i = ((xi6) new xi6().k()).i(xm1.c);
        cr3.e(i, "RequestOptions()\n    .do…e.DiskCacheStrategy.DATA)");
        g = (xi6) i;
    }

    public final List a() {
        return f;
    }

    public final void b(ImageView imageView, String str) {
        cr3.f(str, "url");
        if (imageView == null) {
            ProductionEnv.throwExceptForDebugging("OnlinePicLoadViewIsEmptyException", new RuntimeException());
        } else {
            com.bumptech.glide.a.w(imageView).y(str).a(g).H0(imageView);
        }
    }
}
