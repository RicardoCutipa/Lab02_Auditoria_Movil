package com.bytedance.adsdk.ugeno.seu.Zd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.adsdk.ugeno.Zd;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import o.qi3;
import o.ri3;
/* loaded from: classes.dex */
public class lc extends com.bytedance.adsdk.ugeno.NP.lc<EW> {
    protected boolean Do;
    protected String EW;
    private float JWZ;
    protected ImageView.ScaleType NP;
    private float TTc;
    private int aKF;

    public lc(Context context) {
        super(context);
        this.NP = ImageView.ScaleType.FIT_XY;
        this.aKF = -1;
        this.TTc = -1.0f;
        this.JWZ = -1.0f;
    }

    private void Yx() {
        if (this.TTc > 0.0f) {
            Zd.EW().NP().EW(this.AJB, this.EW, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.1
                @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
                public void EW(Bitmap bitmap) {
                    int i;
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap EW = dZO.EW(((com.bytedance.adsdk.ugeno.NP.lc) lc.this).lc, bitmap, (int) lc.this.TTc);
                    if (EW != null) {
                        dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((EW) ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).bTk).setImageBitmap(EW);
                            }
                        });
                    }
                    lc lcVar = lc.this;
                    if (lcVar.Do || lcVar.JWZ > 0.0f) {
                        Context context = ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).lc;
                        if (lc.this.JWZ > 0.0f) {
                            i = (int) lc.this.JWZ;
                        } else {
                            i = 10;
                        }
                        Bitmap EW2 = dZO.EW(context, bitmap, i);
                        if (EW2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.NP.lc) lc.this).lc.getResources(), EW2);
                            dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((EW) ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).bTk).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.EW NP = Zd.EW().NP();
        com.bytedance.adsdk.ugeno.core.dZO dzo = this.AJB;
        String str = this.EW;
        T t = this.bTk;
        NP.EW(dzo, str, (ImageView) t, ((EW) t).getWidth(), ((EW) this.bTk).getHeight());
        if (this.Do || this.JWZ > 0.0f) {
            Zd.EW().NP().EW(this.AJB, this.EW, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.2
                @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
                public void EW(Bitmap bitmap) {
                    int i;
                    if (bitmap != null) {
                        Context context = ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).lc;
                        if (lc.this.JWZ > 0.0f) {
                            i = (int) lc.this.JWZ;
                        } else {
                            i = 10;
                        }
                        final Bitmap EW = dZO.EW(context, bitmap, i);
                        dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (EW != null) {
                                    ((EW) ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).bTk).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.NP.lc) lc.this).lc.getResources(), EW));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    private void lc() {
        if (TextUtils.isEmpty(this.EW)) {
            return;
        }
        ((EW) this.bTk).setImageDrawable(null);
        if (this.EW.startsWith("local://")) {
            try {
                ((EW) this.bTk).setImageResource(com.bytedance.adsdk.ugeno.oIF.Zd.EW(this.lc, this.EW.replace("local://", "")));
            } catch (Throwable unused) {
            }
        } else if (this.EW.startsWith("@")) {
            try {
                ((EW) this.bTk).setImageResource(Integer.parseInt(this.EW.substring(1)));
            } catch (Exception unused2) {
            }
        } else {
            Yx();
        }
    }

    private ImageView.ScaleType oIF(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c = 3;
                    break;
                }
                break;
            case 101393:
                if (str.equals("fit")) {
                    c = 4;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c = 5;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 6;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 7;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = '\b';
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            case '\b':
                return ImageView.ScaleType.FIT_CENTER;
            case 5:
            case '\t':
                return ImageView.ScaleType.CENTER_CROP;
            case 6:
            case 7:
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public EW Zd() {
        EW ew = new EW(this.lc);
        ew.EW(this);
        return ew;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        lc();
        ((EW) this.bTk).setScaleType(this.NP);
        ((EW) this.bTk).setBorderColor(this.ltG);
        ((EW) this.bTk).setCornerRadius(this.pi);
        ((EW) this.bTk).setBorderWidth(this.Jd);
        int i = this.aKF;
        if (i != -1) {
            ((EW) this.bTk).setColorFilter(i);
        }
    }

    public void dZO(String str) {
        this.EW = str;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc, com.bytedance.adsdk.ugeno.lc
    public void dZO() {
        super.dZO();
        Drawable drawable = ((EW) this.bTk).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !qi3.a(drawable)) {
            return;
        }
        ri3.a(drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1878130163:
                if (str.equals("scaleMode")) {
                    c = 0;
                    break;
                }
                break;
            case -1877911644:
                if (str.equals("scaleType")) {
                    c = 1;
                    break;
                }
                break;
            case -878696350:
                if (str.equals("imageBlur")) {
                    c = 2;
                    break;
                }
                break;
            case -372324943:
                if (str.equals("isBgGaussianBlur")) {
                    c = 3;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c = 4;
                    break;
                }
                break;
            case 1327599912:
                if (str.equals("tintColor")) {
                    c = 5;
                    break;
                }
                break;
            case 1675225991:
                if (str.equals("imageBgBlur")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                this.NP = oIF(str2);
                return;
            case 2:
                this.TTc = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, -1.0f);
                return;
            case 3:
                this.Do = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, false);
                return;
            case 4:
                this.EW = str2;
                return;
            case 5:
                this.aKF = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case 6:
                this.JWZ = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, -1.0f);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc, com.bytedance.adsdk.ugeno.lc
    public void oIF() {
        super.oIF();
        ((EW) this.bTk).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.seu.Zd.lc.3
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((EW) ((com.bytedance.adsdk.ugeno.NP.lc) lc.this).bTk).getDrawable();
                if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
                    ri3.a(drawable).start();
                }
            }
        });
    }
}
