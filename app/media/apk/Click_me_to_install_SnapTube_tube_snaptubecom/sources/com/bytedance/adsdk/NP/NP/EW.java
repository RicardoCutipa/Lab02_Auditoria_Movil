package com.bytedance.adsdk.NP.NP;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.NP.lc;
import com.bytedance.adsdk.NP.lc.oIF;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class EW {
    private final AssetManager Zd;
    private lc oA;
    private final oIF<String> EW = new oIF<>();
    private final Map<oIF<String>, Typeface> NP = new HashMap();
    private final Map<String, Typeface> lc = new HashMap();
    private String bTk = ".ttf";

    public EW(Drawable.Callback callback, lc lcVar) {
        this.oA = lcVar;
        if (!(callback instanceof View)) {
            this.Zd = null;
        } else {
            this.Zd = ((View) callback).getContext().getAssets();
        }
    }

    private Typeface NP(com.bytedance.adsdk.NP.lc.lc lcVar) {
        Typeface typeface;
        String EW = lcVar.EW();
        Typeface typeface2 = this.lc.get(EW);
        if (typeface2 != null) {
            return typeface2;
        }
        String lc = lcVar.lc();
        String NP = lcVar.NP();
        lc lcVar2 = this.oA;
        if (lcVar2 != null) {
            typeface = lcVar2.EW(EW, lc, NP);
            if (typeface == null) {
                typeface = this.oA.EW(EW);
            }
        } else {
            typeface = null;
        }
        lc lcVar3 = this.oA;
        if (lcVar3 != null && typeface == null) {
            String NP2 = lcVar3.NP(EW, lc, NP);
            if (NP2 == null) {
                NP2 = this.oA.NP(EW);
            }
            if (NP2 != null) {
                try {
                    typeface = Typeface.createFromAsset(this.Zd, NP2);
                } catch (Throwable unused) {
                    typeface = Typeface.DEFAULT;
                }
            }
        }
        if (lcVar.Zd() != null) {
            return lcVar.Zd();
        }
        if (typeface == null) {
            try {
                typeface = Typeface.createFromAsset(this.Zd, "fonts/" + EW + this.bTk);
            } catch (Throwable unused2) {
                typeface = Typeface.DEFAULT;
            }
        }
        this.lc.put(EW, typeface);
        return typeface;
    }

    public void EW(lc lcVar) {
        this.oA = lcVar;
    }

    public void EW(String str) {
        this.bTk = str;
    }

    public Typeface EW(com.bytedance.adsdk.NP.lc.lc lcVar) {
        this.EW.EW(lcVar.EW(), lcVar.lc());
        Typeface typeface = this.NP.get(this.EW);
        if (typeface != null) {
            return typeface;
        }
        Typeface EW = EW(NP(lcVar), lcVar.lc());
        this.NP.put(this.EW, EW);
        return EW;
    }

    private Typeface EW(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (contains && contains2) ? 3 : contains ? 2 : contains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
