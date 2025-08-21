package com.bytedance.adsdk.NP.NP;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.NP.AJB;
import com.bytedance.adsdk.NP.Zd;
import com.bytedance.adsdk.NP.bTk.bTk;
import java.io.IOException;
import java.util.Map;
/* loaded from: classes.dex */
public class NP {
    private static final Object EW = new Object();
    private final Context NP;
    private Zd Zd;
    private final String lc;
    private final Map<String, AJB> oA;

    public NP(Drawable.Callback callback, String str, Zd zd, Map<String, AJB> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.lc = str + '/';
        } else {
            this.lc = str;
        }
        this.oA = map;
        EW(zd);
        if (!(callback instanceof View)) {
            this.NP = null;
        } else {
            this.NP = ((View) callback).getContext().getApplicationContext();
        }
    }

    private Bitmap NP(String str, Bitmap bitmap) {
        synchronized (EW) {
            this.oA.get(str).EW(bitmap);
        }
        return bitmap;
    }

    public void EW(Zd zd) {
        this.Zd = zd;
    }

    public Bitmap EW(String str, Bitmap bitmap) {
        if (bitmap == null) {
            AJB ajb = this.oA.get(str);
            Bitmap AJB = ajb.AJB();
            ajb.EW(null);
            return AJB;
        }
        Bitmap AJB2 = this.oA.get(str).AJB();
        NP(str, bitmap);
        return AJB2;
    }

    public Bitmap EW(String str) {
        AJB ajb = this.oA.get(str);
        if (ajb == null) {
            return null;
        }
        Bitmap AJB = ajb.AJB();
        if (AJB != null) {
            return AJB;
        }
        Zd zd = this.Zd;
        if (zd != null) {
            return zd.EW(ajb);
        }
        Context context = this.NP;
        if (context == null) {
            return null;
        }
        String dZO = ajb.dZO();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (dZO.startsWith("data:") && dZO.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(dZO.substring(dZO.indexOf(44) + 1), 0);
                return NP(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.lc)) {
                AssetManager assets = context.getAssets();
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(this.lc + dZO), null, options);
                    if (decodeStream == null) {
                        return null;
                    }
                    return NP(str, bTk.EW(decodeStream, ajb.EW(), ajb.NP()));
                } catch (IllegalArgumentException unused2) {
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException unused3) {
            return null;
        }
    }

    public boolean EW(Context context) {
        return (context == null && this.NP == null) || this.NP.equals(context);
    }
}
