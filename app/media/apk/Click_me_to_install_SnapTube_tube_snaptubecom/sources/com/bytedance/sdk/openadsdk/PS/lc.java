package com.bytedance.sdk.openadsdk.PS;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.NP.EW.EW.EW.seu;
import com.bytedance.sdk.component.NP.EW.Zd;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.oA.dZO;
import com.bytedance.sdk.component.oIF.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class lc {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile lc EW;
    private final com.bytedance.sdk.component.oIF.EW NP;
    private com.bytedance.sdk.openadsdk.PS.EW.lc lc;

    private lc(Context context) {
        EW.C0122EW c0122ew = new EW.C0122EW();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.oIF.EW EW2 = c0122ew.EW(10000L, timeUnit).NP(10000L, timeUnit).lc(10000L, timeUnit).EW(true).EW();
        this.NP = EW2;
        com.bytedance.sdk.component.NP.EW.EW.EW.EW.EW(new seu() { // from class: com.bytedance.sdk.openadsdk.PS.lc.1
            @Override // com.bytedance.sdk.component.NP.EW.EW.EW.seu
            public ExecutorService EW() {
                if (dms.YeO().ZdT()) {
                    return MP.AJB();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.NP.EW.EW.EW.seu
            public boolean NP() {
                return dms.YeO().ZdT();
            }
        });
        Zd EW3 = EW2.oA().EW();
        if (EW3 != null) {
            EW3.EW(32);
        }
    }

    public static lc EW() {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = new lc(PS.EW());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    private void Zd() {
        if (this.lc == null) {
            this.lc = new com.bytedance.sdk.openadsdk.PS.EW.lc();
        }
    }

    public com.bytedance.sdk.component.oIF.EW NP() {
        return this.NP;
    }

    public com.bytedance.sdk.openadsdk.PS.EW.lc lc() {
        Zd();
        return this.lc;
    }

    public void EW(String str, int i, int i2, ImageView imageView, UtC utC) {
        com.bytedance.sdk.openadsdk.seu.Zd.EW(str).EW(i).NP(i2).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(utC, str, imageView));
    }

    public void EW(int i, final ImageView imageView, final UtC utC) {
        com.bytedance.sdk.openadsdk.seu.Zd.EW(utC.bTk()).EW(i).NP(i).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(utC, utC.bTk(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.PS.lc.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (imageView.getDrawable() != null) {
                        Intent intent = new Intent();
                        String oIF = utC.oIF();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(oIF));
                        try {
                            com.bytedance.sdk.component.utils.NP.EW(PS.EW(), intent, null);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    public void EW(Jjt jjt, ImageView imageView, UtC utC) {
        if (jjt == null || TextUtils.isEmpty(jjt.EW()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.seu.Zd.EW(jjt).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(utC, jjt.EW(), imageView));
    }

    public void EW(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.seu.Zd.EW(str).lc(2).EW(new dZO() { // from class: com.bytedance.sdk.openadsdk.PS.lc.4
            @Override // com.bytedance.sdk.component.oA.dZO
            public Bitmap EW(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.Zd.EW.EW(view2.getContext(), bitmap, 10);
            }
        }).EW(new Mw<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.PS.lc.3
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(YB<Bitmap> yb) {
                final View view2;
                if (yb == null) {
                    return;
                }
                final Bitmap NP = yb.NP();
                if (!(NP instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (MP.oA()) {
                    if (view2 instanceof ImageView) {
                        ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), NP));
                        return;
                    } else {
                        view2.setBackground(new BitmapDrawable(view2.getResources(), NP));
                        return;
                    }
                }
                view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.PS.lc.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        View view3 = view2;
                        if (view3 instanceof ImageView) {
                            ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) NP));
                        } else {
                            view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) NP));
                        }
                    }
                });
            }
        });
    }
}
