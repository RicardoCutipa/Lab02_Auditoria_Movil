package o;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class ap2 {
    public final AssetManager d;
    public zo2 e;
    public final fz4 a = new fz4();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public String f = ".ttf";

    public ap2(Drawable.Callback callback, zo2 zo2Var) {
        this.e = zo2Var;
        if (!(callback instanceof View)) {
            ib4.c("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
            return;
        }
        this.d = ((View) callback).getContext().getAssets();
    }

    public final Typeface a(String str) {
        Typeface typeface;
        String b;
        Typeface typeface2 = (Typeface) this.c.get(str);
        if (typeface2 != null) {
            return typeface2;
        }
        zo2 zo2Var = this.e;
        if (zo2Var != null) {
            typeface = zo2Var.a(str);
        } else {
            typeface = null;
        }
        zo2 zo2Var2 = this.e;
        if (zo2Var2 != null && typeface == null && (b = zo2Var2.b(str)) != null) {
            typeface = Typeface.createFromAsset(this.d, b);
        }
        if (typeface == null) {
            typeface = Typeface.createFromAsset(this.d, "fonts/" + str + this.f);
        }
        this.c.put(str, typeface);
        return typeface;
    }

    public Typeface b(String str, String str2) {
        this.a.b(str, str2);
        Typeface typeface = (Typeface) this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface d = d(a(str), str2);
        this.b.put(this.a, d);
        return d;
    }

    public void c(zo2 zo2Var) {
        this.e = zo2Var;
    }

    public final Typeface d(Typeface typeface, String str) {
        int i;
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        if (contains && contains2) {
            i = 3;
        } else if (contains) {
            i = 2;
        } else if (contains2) {
            i = 1;
        } else {
            i = 0;
        }
        if (typeface.getStyle() == i) {
            return typeface;
        }
        return Typeface.create(typeface, i);
    }
}
