package o;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class li3 {
    public static final Object d = new Object();
    public final Context a;
    public final String b;
    public final Map c;

    public li3(Drawable.Callback callback, String str, ki3 ki3Var, Map map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.b = str + '/';
        } else {
            this.b = str;
        }
        if (!(callback instanceof View)) {
            ib4.c("LottieDrawable must be inside of a view for images to work.");
            this.c = new HashMap();
            this.a = null;
            return;
        }
        this.a = ((View) callback).getContext();
        this.c = map;
        d(ki3Var);
    }

    public Bitmap a(String str) {
        rd4 rd4Var = (rd4) this.c.get(str);
        if (rd4Var == null) {
            return null;
        }
        Bitmap a = rd4Var.a();
        if (a != null) {
            return a;
        }
        String b = rd4Var.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (b.startsWith("data:") && b.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(b.substring(b.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e) {
                ib4.d("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.b)) {
                AssetManager assets = this.a.getAssets();
                try {
                    return c(str, zi8.l(BitmapFactory.decodeStream(assets.open(this.b + b), null, options), rd4Var.e(), rd4Var.c()));
                } catch (IllegalArgumentException e2) {
                    ib4.d("Unable to decode image.", e2);
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException e3) {
            ib4.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        if ((context == null && this.a == null) || this.a.equals(context)) {
            return true;
        }
        return false;
    }

    public final Bitmap c(String str, Bitmap bitmap) {
        synchronized (d) {
            ((rd4) this.c.get(str)).f(bitmap);
        }
        return bitmap;
    }

    public void d(ki3 ki3Var) {
    }
}
