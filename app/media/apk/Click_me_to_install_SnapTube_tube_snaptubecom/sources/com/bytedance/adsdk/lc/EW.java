package com.bytedance.adsdk.lc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.bytedance.adsdk.NP.AJB;
import com.bytedance.adsdk.NP.Zd;
import com.bytedance.adsdk.NP.bTk;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.lc.NP;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;
/* loaded from: classes.dex */
public class EW extends lc<bTk> {
    private String Do;
    protected ImageView.ScaleType EW;
    @Deprecated
    private boolean JWZ;
    protected ImageView.ScaleType NP;
    private float Pfm;
    private boolean TTc;
    private HashMap<String, Bitmap> TgP;
    private boolean Ws;
    private float ZdT;
    private String aKF;
    private int xPu;

    /* renamed from: com.bytedance.adsdk.lc.EW$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Zd {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.NP.Zd
        public Bitmap EW(final AJB ajb) {
            final String str;
            if (ajb == null) {
                return null;
            }
            String seu = ajb.seu();
            String dZO = ajb.dZO();
            if (!TextUtils.isEmpty(seu) && TextUtils.isEmpty(dZO)) {
                str = NP.EW(seu, ((lc) EW.this).oA);
            } else if (!TextUtils.isEmpty(dZO) && TextUtils.isEmpty(seu)) {
                str = NP.EW(dZO, ((lc) EW.this).oA);
            } else if (!TextUtils.isEmpty(dZO) && !TextUtils.isEmpty(seu)) {
                str = NP.EW(seu, ((lc) EW.this).oA) + NP.EW(dZO, ((lc) EW.this).oA);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bitmap bitmap = (Bitmap) EW.this.TgP.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            com.bytedance.adsdk.ugeno.Zd.EW().NP().EW(((lc) EW.this).AJB, str, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.lc.EW.1.1
                @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
                public void EW(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, ajb.EW(), ajb.NP(), false);
                        EW.this.TgP.put(str, createScaledBitmap);
                        dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.lc.EW.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((bTk) ((lc) EW.this).bTk).EW(ajb.oIF(), createScaledBitmap);
                            }
                        });
                    }
                }
            });
            return (Bitmap) EW.this.TgP.get(str);
        }
    }

    public EW(Context context) {
        super(context);
        this.aKF = "images";
        this.Pfm = 1.0f;
        this.EW = ImageView.ScaleType.FIT_CENTER;
        this.NP = ImageView.ScaleType.FIT_XY;
        this.TgP = new HashMap<>();
    }

    private ImageView.ScaleType dZO(String str) {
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
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = 6;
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
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    private ImageView.ScaleType seu(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 101393:
                if (str.equals("fit")) {
                    c = 0;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c = 1;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return ImageView.ScaleType.FIT_CENTER;
            case 1:
                return ImageView.ScaleType.CENTER_CROP;
            case 2:
            default:
                return scaleType;
        }
    }

    private String oIF(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(ImagesContract.LOCAL)) {
            if (str.contains("shake_phone")) {
                return "lottie_json/shake_phone.json";
            }
            return str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "";
        }
        return "";
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public bTk Zd() {
        bTk btk = new bTk(this.lc);
        btk.EW(this);
        return btk;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        ((bTk) this.bTk).setProgress(this.ZdT);
        if (this.Pfm <= 0.0f) {
            this.Pfm = 1.0f;
        }
        ((bTk) this.bTk).setSpeed(this.Pfm);
        if (this.Do.startsWith(ImagesContract.LOCAL)) {
            ((bTk) this.bTk).setAnimation(oIF(this.Do));
            ((bTk) this.bTk).setImageAssetsFolder(this.aKF);
        } else {
            ((bTk) this.bTk).setAnimationFromUrl(this.Do);
        }
        ((bTk) this.bTk).setImageAssetDelegate(new AnonymousClass1());
        if (MsH()) {
            ((bTk) this.bTk).setScaleType(this.NP);
        } else {
            ((bTk) this.bTk).setScaleType(this.EW);
        }
        if (MsH()) {
            ((bTk) this.bTk).setRepeatCount(this.xPu);
        } else {
            ((bTk) this.bTk).EW(this.JWZ);
        }
        lc();
    }

    public void lc() {
        ((bTk) this.bTk).EW();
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
            case -1001078227:
                if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                    c = 2;
                    break;
                }
                break;
            case -878289888:
                if (str.equals("imagePath")) {
                    c = 3;
                    break;
                }
                break;
            case -291235277:
                if (str.equals("autoReverse")) {
                    c = 4;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c = 5;
                    break;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c = 6;
                    break;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    c = 7;
                    break;
                }
                break;
            case 1438608771:
                if (str.equals("autoPlay")) {
                    c = '\b';
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.NP = seu(str2);
                return;
            case 1:
                this.EW = dZO(str2);
                return;
            case 2:
                this.ZdT = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 3:
                this.aKF = str2;
                return;
            case 4:
                this.TTc = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, false);
                return;
            case 5:
                this.Do = str2;
                return;
            case 6:
                if (MsH()) {
                    this.xPu = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0);
                    return;
                } else {
                    this.JWZ = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, false);
                    return;
                }
            case 7:
                this.Pfm = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 1.0f);
                return;
            case '\b':
                this.Ws = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, false);
                return;
            case '\t':
                this.Ws = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, true);
                return;
            default:
                return;
        }
    }
}
