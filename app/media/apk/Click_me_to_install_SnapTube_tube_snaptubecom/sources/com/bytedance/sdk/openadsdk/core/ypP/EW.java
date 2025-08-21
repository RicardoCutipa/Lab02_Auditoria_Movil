package com.bytedance.sdk.openadsdk.core.ypP;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.oA.AJB;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.utils.bTk;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.core.widget.oA;
import com.bytedance.sdk.openadsdk.seu.Zd;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.Wd;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;
import o.qi3;
import o.ri3;
/* loaded from: classes.dex */
public class EW implements com.bytedance.adsdk.ugeno.EW {

    /* renamed from: com.bytedance.sdk.openadsdk.core.ypP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0167EW {
        void EW(Drawable drawable);
    }

    /* loaded from: classes.dex */
    public static class NP implements Mw {
        private WeakReference<oA> EW;

        public NP(oA oAVar) {
            this.EW = new WeakReference<>(oAVar);
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(YB yb) {
            try {
                oA oAVar = this.EW.get();
                if (oAVar == null) {
                    return;
                }
                Object NP = yb.NP();
                if (NP instanceof byte[]) {
                    if (yb.oA()) {
                        oAVar.EW((byte[]) NP, false);
                        oAVar.setRepeatConfig(true);
                        oAVar.NP();
                        return;
                    }
                    oAVar.setImageDrawable(Wd.EW((byte[]) NP, 0));
                } else if (NP instanceof Bitmap) {
                    oAVar.setImageBitmap((Bitmap) NP);
                }
            } catch (Throwable th) {
                EW(1002, "", th);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class lc implements Mw {
        private final WeakReference<ImageView> EW;
        private final EW NP;
        private final int Zd;
        private final int lc;

        public lc(ImageView imageView, EW ew, int i, int i2) {
            this.EW = new WeakReference<>(imageView);
            this.NP = ew;
            this.lc = i;
            this.Zd = i2;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(YB yb) {
            try {
                final ImageView imageView = this.EW.get();
                if (imageView == null) {
                    return;
                }
                final Object NP = yb.NP();
                if (NP instanceof byte[]) {
                    if (yb.oA()) {
                        if (Build.VERSION.SDK_INT > 30) {
                            this.NP.EW(imageView, (byte[]) NP, this.lc, this.Zd);
                        } else {
                            this.NP.EW((byte[]) NP, imageView);
                        }
                    } else if (this.NP.EW((byte[]) NP)) {
                        this.NP.EW(imageView, (byte[]) NP, this.lc, this.Zd);
                    } else {
                        final Bitmap EW = new com.bytedance.sdk.component.oA.lc.NP.EW(this.lc, this.Zd, imageView.getScaleType(), Bitmap.Config.RGB_565, this.lc, this.Zd).EW((byte[]) NP);
                        if (EW != null) {
                            MP.EW((Runnable) new dZO("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.lc.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    imageView.setImageBitmap(EW);
                                }
                            });
                        }
                    }
                } else if (NP instanceof Bitmap) {
                    MP.EW((Runnable) new dZO("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.lc.2
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) NP);
                        }
                    });
                }
            } catch (Throwable th) {
                ypP.EW("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    private void NP(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap EW = new com.bytedance.sdk.component.oA.lc.NP.EW(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).EW(bArr);
        if (EW != null) {
            MP.EW((Runnable) new dZO("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(EW);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable NP(byte[] bArr) {
        FileOutputStream fileOutputStream;
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        try {
            boolean lc2 = com.bytedance.sdk.openadsdk.multipro.NP.lc();
            File EW = bTk.EW(PS.EW(), lc2, lc2 ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(EW);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    createSource = ImageDecoder.createSource(EW);
                    decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return decodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(PS.EW().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    ypP.EW("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EW
    public void EW(com.bytedance.adsdk.ugeno.core.dZO dzo, String str, ImageView imageView) {
        String EW = EW(str);
        if (imageView instanceof oA) {
            oA oAVar = (oA) imageView;
            oAVar.setAdjustViewBounds(true);
            oAVar.setBackgroundColor(0);
            Zd.EW(EW).lc(3).EW(Bitmap.Config.RGB_565).EW(new NP(oAVar));
            return;
        }
        AJB EW2 = Zd.EW(EW);
        EW(dzo, EW2, EW);
        EW2.EW(imageView);
    }

    @Override // com.bytedance.adsdk.ugeno.EW
    public void EW(com.bytedance.adsdk.ugeno.core.dZO dzo, String str, ImageView imageView, int i, int i2) {
        String EW = EW(str);
        AJB lc2 = Zd.EW(EW).lc(3);
        EW(dzo, lc2, EW);
        lc2.EW(new lc(imageView, this, i, i2), 4);
    }

    public void NP(com.bytedance.adsdk.ugeno.core.dZO dzo, String str, final EW.InterfaceC0086EW interfaceC0086EW) {
        AJB lc2 = Zd.EW(str).lc(1);
        EW(dzo, lc2, str);
        lc2.EW(new Mw() { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.5
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(YB yb) {
                if (yb == null) {
                    interfaceC0086EW.EW(null);
                } else if (interfaceC0086EW != null) {
                    Object NP2 = yb.NP();
                    if (NP2 instanceof Bitmap) {
                        interfaceC0086EW.EW((Bitmap) NP2);
                        return;
                    }
                    if (yb.NP() instanceof byte[]) {
                        try {
                            interfaceC0086EW.EW(BitmapFactory.decodeByteArray((byte[]) yb.NP(), 0, ((byte[]) yb.NP()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0086EW.EW(null);
                }
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i, String str2, Throwable th) {
                EW.InterfaceC0086EW interfaceC0086EW2 = interfaceC0086EW;
                if (interfaceC0086EW2 != null) {
                    interfaceC0086EW2.EW(null);
                }
            }
        }, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final ImageView imageView, byte[] bArr, int i, int i2) {
        ImageDecoder.Source createSource;
        final Drawable decodeDrawable;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(wrap);
            try {
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                if (decodeDrawable != null) {
                    MP.EW((Runnable) new dZO("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageDrawable(decodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e) {
                ypP.EW("ImageLoaderProvider", e.getMessage());
                return;
            }
        }
        NP(imageView, bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(byte[] bArr, final ImageView imageView) {
        try {
            ypP.EW("ImageLoaderProvider", "load animation image");
            EW(bArr, new InterfaceC0167EW() { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.3
                @Override // com.bytedance.sdk.openadsdk.core.ypP.EW.InterfaceC0167EW
                public void EW(final Drawable drawable) {
                    MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
                                ri3.a(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            ypP.EW("ImageLoaderProvider", e.getMessage());
        }
    }

    private void EW(final byte[] bArr, final InterfaceC0167EW interfaceC0167EW) {
        MP.NP(new dZO("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable NP2 = EW.this.NP(bArr);
                InterfaceC0167EW interfaceC0167EW2 = interfaceC0167EW;
                if (interfaceC0167EW2 != null) {
                    interfaceC0167EW2.EW(NP2);
                }
            }
        });
    }

    public boolean EW(byte[] bArr) {
        return com.bytedance.sdk.component.adexpress.Zd.bTk.EW(bArr, 0);
    }

    @Override // com.bytedance.adsdk.ugeno.EW
    public void EW(com.bytedance.adsdk.ugeno.core.dZO dzo, String str, EW.InterfaceC0086EW interfaceC0086EW) {
        NP(dzo, EW(str), interfaceC0086EW);
    }

    private void EW(com.bytedance.adsdk.ugeno.core.dZO dzo, @NonNull AJB ajb, String str) {
        Map<String, Object> NP2;
        if (dzo == null || (NP2 = dzo.NP()) == null) {
            return;
        }
        Object obj = NP2.get("image_info");
        if (obj instanceof Map) {
            ajb.EW((String) ((Map) obj).get(str));
        }
        String str2 = (String) NP2.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ajb.NP(str2);
    }

    private String EW(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS)) {
            return str;
        }
        if (str.indexOf(46) < 0) {
            str = str + ".png";
        }
        return dms.YeO().oKG() + "static/" + str;
    }
}
