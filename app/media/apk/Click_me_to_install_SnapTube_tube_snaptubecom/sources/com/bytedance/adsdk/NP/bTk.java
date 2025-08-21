package com.bytedance.adsdk.NP;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.NP.oIF;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class bTk extends ImageView {
    private static final String EW = "bTk";
    private static final YB<Throwable> NP = new YB<Throwable>() { // from class: com.bytedance.adsdk.NP.bTk.1
        @Override // com.bytedance.adsdk.NP.YB
        public void EW(Throwable th) {
            com.bytedance.adsdk.NP.bTk.bTk.EW(th);
        }
    };
    private com.bytedance.adsdk.ugeno.lc AJB;
    private final Set<Object> Jjt;
    private EW KW;
    private NP MsH;
    private dms<oIF> Mw;
    private oIF PS;
    private final Runnable PVN;
    private int Ps;
    private final Handler UtC;
    private final Set<Zd> Wd;
    private String XiW;
    private boolean YB;
    private final YB<Throwable> Zd;
    private int bTk;
    private String dZO;
    private boolean dms;
    private Handler du;
    private int fH;
    private long fg;
    private final YB<oIF> lc;
    private YB<Throwable> oA;
    private final seu oIF;
    private com.bytedance.adsdk.NP.lc.lc.lc phC;
    private int rHn;
    private int rkJ;
    @RawRes
    private int seu;
    private boolean ypP;

    /* renamed from: com.bytedance.adsdk.NP.bTk$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            EW = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EW[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface EW {
    }

    /* loaded from: classes.dex */
    public interface NP {
    }

    /* loaded from: classes.dex */
    public enum Zd {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* loaded from: classes.dex */
    public static class lc extends View.BaseSavedState {
        public static final Parcelable.Creator<lc> CREATOR = new Parcelable.Creator<lc>() { // from class: com.bytedance.adsdk.NP.bTk.lc.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public lc createFromParcel(Parcel parcel) {
                return new lc(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public lc[] newArray(int i) {
                return new lc[i];
            }
        };
        String EW;
        int NP;
        boolean Zd;
        int bTk;
        float lc;
        String oA;
        int oIF;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.EW);
            parcel.writeFloat(this.lc);
            parcel.writeInt(this.Zd ? 1 : 0);
            parcel.writeString(this.oA);
            parcel.writeInt(this.bTk);
            parcel.writeInt(this.oIF);
        }

        public lc(Parcelable parcelable) {
            super(parcelable);
        }

        private lc(Parcel parcel) {
            super(parcel);
            this.EW = parcel.readString();
            this.lc = parcel.readFloat();
            this.Zd = parcel.readInt() == 1;
            this.oA = parcel.readString();
            this.bTk = parcel.readInt();
            this.oIF = parcel.readInt();
        }
    }

    public bTk(Context context) {
        super(context);
        this.lc = new YB<oIF>() { // from class: com.bytedance.adsdk.NP.bTk.5
            @Override // com.bytedance.adsdk.NP.YB
            public void EW(oIF oif) {
                bTk.this.setComposition(oif);
            }
        };
        this.Zd = new YB<Throwable>() { // from class: com.bytedance.adsdk.NP.bTk.6
            @Override // com.bytedance.adsdk.NP.YB
            public void EW(Throwable th) {
                if (bTk.this.bTk != 0) {
                    bTk btk = bTk.this;
                    btk.setImageResource(btk.bTk);
                }
                (bTk.this.oA == null ? bTk.NP : bTk.this.oA).EW(th);
            }
        };
        this.bTk = 0;
        this.oIF = new seu();
        this.YB = false;
        this.ypP = false;
        this.dms = true;
        this.Wd = new HashSet();
        this.Jjt = new HashSet();
        this.UtC = new Handler(Looper.getMainLooper());
        this.fg = 0L;
        this.PVN = new Runnable() { // from class: com.bytedance.adsdk.NP.bTk.3
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + bTk.this.Ps + ", " + bTk.this.rHn);
                if (bTk.this.Ps > bTk.this.rHn) {
                    bTk.Jjt(bTk.this);
                    com.bytedance.adsdk.NP.lc.lc.lc lcVar = bTk.this.phC;
                    StringBuilder sb = new StringBuilder();
                    sb.append(bTk.this.Ps);
                    lcVar.EW(sb.toString());
                    bTk.this.invalidate();
                    bTk.this.Jjt();
                    return;
                }
                if (bTk.this.fH >= 0 && bTk.this.rkJ >= 0) {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + bTk.this.fH);
                    bTk.this.EW();
                    bTk btk = bTk.this;
                    btk.setFrame(btk.fH);
                    bTk.this.EW(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.NP.bTk.3.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (bTk.this.getFrame() >= bTk.this.rkJ - 1 && bTk.this.getFrame() < bTk.this.rkJ + 2) {
                                Log.i("TMe", "--==--- timer end, play anim, endframe: " + bTk.this.rkJ);
                                bTk.this.NP(this);
                                bTk.this.bTk();
                            }
                        }
                    });
                } else {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + bTk.this.fH + RequestTimeModel.DELIMITER + bTk.this.rkJ);
                }
                if (!TextUtils.isEmpty(bTk.this.XiW) && bTk.this.MsH != null) {
                    NP unused = bTk.this.MsH;
                    String unused2 = bTk.this.XiW;
                }
            }
        };
        dZO();
    }

    public static /* synthetic */ int Jjt(bTk btk) {
        int i = btk.Ps;
        btk.Ps = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public oIF.EW getGlobalConfig() {
        oIF fH;
        seu seuVar = this.oIF;
        if (seuVar != null && (fH = seuVar.fH()) != null) {
            return fH.YB();
        }
        return null;
    }

    private oIF.NP getGlobalEvent() {
        oIF fH;
        seu seuVar = this.oIF;
        if (seuVar != null && (fH = seuVar.fH()) != null) {
            return fH.AJB();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        oIF fH;
        seu seuVar = this.oIF;
        if (seuVar != null && (fH = seuVar.fH()) != null) {
            return fH.seu();
        }
        return null;
    }

    private void setCompositionTask(dms<oIF> dmsVar) {
        this.Wd.add(Zd.SET_ANIMATION);
        PS();
        dms();
        this.Mw = dmsVar.EW(this.lc).lc(this.Zd);
    }

    public boolean getClipToCompositionBounds() {
        return this.oIF.NP();
    }

    public oIF getComposition() {
        return this.PS;
    }

    public long getDuration() {
        oIF oif = this.PS;
        if (oif != null) {
            return oif.oA();
        }
        return 0L;
    }

    public int getFrame() {
        return this.oIF.PS();
    }

    public String getImageAssetsFolder() {
        return this.oIF.lc();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.oIF.Zd();
    }

    public float getMaxFrame() {
        return this.oIF.dms();
    }

    public float getMinFrame() {
        return this.oIF.ypP();
    }

    public UtC getPerformanceTracker() {
        return this.oIF.bTk();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.oIF.PVN();
    }

    public du getRenderMode() {
        return this.oIF.oA();
    }

    public int getRepeatCount() {
        return this.oIF.du();
    }

    public int getRepeatMode() {
        return this.oIF.UtC();
    }

    public float getSpeed() {
        return this.oIF.Wd();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof seu) && ((seu) drawable).oA() == du.SOFTWARE) {
            this.oIF.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        seu seuVar = this.oIF;
        if (drawable2 == seuVar) {
            super.invalidateDrawable(seuVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.ypP) {
            this.oIF.seu();
        }
        com.bytedance.adsdk.ugeno.lc lcVar = this.AJB;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Mw();
        Handler handler = this.du;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        lc();
        NP();
        com.bytedance.adsdk.ugeno.lc lcVar = this.AJB;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof lc)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        lc lcVar = (lc) parcelable;
        super.onRestoreInstanceState(lcVar.getSuperState());
        this.dZO = lcVar.EW;
        Set<Zd> set = this.Wd;
        Zd zd = Zd.SET_ANIMATION;
        if (!set.contains(zd) && !TextUtils.isEmpty(this.dZO)) {
            setAnimation(this.dZO);
        }
        this.seu = lcVar.NP;
        if (!this.Wd.contains(zd) && (i = this.seu) != 0) {
            setAnimation(i);
        }
        if (!this.Wd.contains(Zd.SET_PROGRESS)) {
            EW(lcVar.lc, false);
        }
        if (!this.Wd.contains(Zd.PLAY_OPTION) && lcVar.Zd) {
            EW();
        }
        if (!this.Wd.contains(Zd.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(lcVar.oA);
        }
        if (!this.Wd.contains(Zd.SET_REPEAT_MODE)) {
            setRepeatMode(lcVar.bTk);
        }
        if (!this.Wd.contains(Zd.SET_REPEAT_COUNT)) {
            setRepeatCount(lcVar.oIF);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        lc lcVar = new lc(super.onSaveInstanceState());
        lcVar.EW = this.dZO;
        lcVar.NP = this.seu;
        lcVar.lc = this.oIF.PVN();
        lcVar.Zd = this.oIF.phC();
        lcVar.oA = this.oIF.lc();
        lcVar.bTk = this.oIF.UtC();
        lcVar.oIF = this.oIF.du();
        return lcVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.NP.lc.lc.EW NP2 = NP(motionEvent);
        if (NP2 != null) {
            String seu = NP2.seu();
            if (NP2 instanceof com.bytedance.adsdk.NP.lc.lc.NP) {
                if (getGlobalConfig() != null && getGlobalConfig().EW == 1) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            }
            if (seu != null && seu.startsWith("CSJCLOSE")) {
                Mw();
            }
            AJB EW2 = EW(NP2.oA());
            if (EW2 != null && motionEvent.getAction() == 1) {
                if (TextUtils.isEmpty(EW2.oA()) && seu != null && !seu.endsWith("CSJNO")) {
                    EW(motionEvent);
                }
                int[][] bTk = EW2.bTk();
                if (bTk != null) {
                    EW(bTk);
                } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().NP) != null) {
                    EW(iArr);
                }
            }
            if (seu != null && seu.startsWith("CSJNTP")) {
                return false;
            }
            return super.onTouchEvent(motionEvent);
        } else if (getGlobalConfig() != null && getGlobalConfig().EW == 1) {
            return false;
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }

    public void setAnimation(@RawRes int i) {
        this.seu = i;
        this.dZO = null;
        setCompositionTask(EW(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        EW(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        dms<oIF> EW2;
        if (this.dms) {
            EW2 = dZO.EW(getContext(), str);
        } else {
            EW2 = dZO.EW(getContext(), str, (String) null);
        }
        setCompositionTask(EW2);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.oIF.oA(z);
    }

    public void setCacheComposition(boolean z) {
        this.dms = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.oIF.EW(z);
    }

    public void setComposition(oIF oif) {
        if (oA.EW) {
            Log.v(EW, "Set Composition \n".concat(String.valueOf(oif)));
        }
        this.oIF.setCallback(this);
        this.PS = oif;
        this.YB = true;
        boolean EW2 = this.oIF.EW(oif, getContext().getApplicationContext());
        this.YB = false;
        if (getDrawable() == this.oIF && !EW2) {
            return;
        }
        if (!EW2) {
            UtC();
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator<Object> it2 = this.Jjt.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.oIF.oIF(str);
    }

    public void setFailureListener(YB<Throwable> yb) {
        this.oA = yb;
    }

    public void setFallbackResource(int i) {
        this.bTk = i;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.NP.lc lcVar) {
        this.oIF.EW(lcVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.oIF.EW(map);
    }

    public void setFrame(int i) {
        this.oIF.lc(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.oIF.oIF(z);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.NP.Zd zd) {
        this.oIF.EW(zd);
    }

    public void setImageAssetsFolder(String str) {
        this.oIF.EW(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        dms();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        dms();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        dms();
        super.setImageResource(i);
    }

    public void setLottieAnimListener(EW ew) {
        this.KW = ew;
    }

    public void setLottieClicklistener(NP np) {
        this.MsH = np;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.oIF.NP(z);
    }

    public void setMaxFrame(int i) {
        this.oIF.NP(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.oIF.NP(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.oIF.Zd(str);
    }

    public void setMinFrame(int i) {
        this.oIF.EW(i);
    }

    public void setMinProgress(float f) {
        this.oIF.EW(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.oIF.Zd(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.oIF.lc(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        EW(f, true);
    }

    public void setRenderMode(du duVar) {
        this.oIF.EW(duVar);
    }

    public void setRepeatCount(int i) {
        this.Wd.add(Zd.SET_REPEAT_COUNT);
        this.oIF.oA(i);
    }

    public void setRepeatMode(int i) {
        this.Wd.add(Zd.SET_REPEAT_MODE);
        this.oIF.Zd(i);
    }

    public void setSafeMode(boolean z) {
        this.oIF.bTk(z);
    }

    public void setSpeed(float f) {
        this.oIF.lc(f);
    }

    public void setTextDelegate(fg fgVar) {
        this.oIF.EW(fgVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.oIF.dZO(z);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        seu seuVar;
        if (!this.YB && drawable == (seuVar = this.oIF) && seuVar.fg()) {
            bTk();
        } else if (!this.YB && (drawable instanceof seu)) {
            seu seuVar2 = (seu) drawable;
            if (seuVar2.fg()) {
                seuVar2.XiW();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    private void AJB() {
        EW(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.NP.bTk.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Map<String, Object> map;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= 0.98f) {
                    bTk.this.NP(this);
                    oIF.EW globalConfig = bTk.this.getGlobalConfig();
                    if (globalConfig != null && (map = globalConfig.lc) != null && !map.isEmpty() && bTk.this.KW != null) {
                        EW unused = bTk.this.KW;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jjt() {
        this.UtC.postDelayed(this.PVN, 1000L);
    }

    private void Mw() {
        this.UtC.removeCallbacksAndMessages(null);
    }

    private com.bytedance.adsdk.NP.lc.lc.EW NP(MotionEvent motionEvent) {
        com.bytedance.adsdk.NP.lc.lc.NP EW2;
        seu seuVar = this.oIF;
        if (seuVar == null || (EW2 = seuVar.EW()) == null) {
            return null;
        }
        return EW(EW2, motionEvent);
    }

    private void PS() {
        this.PS = null;
        this.oIF.dZO();
    }

    private void UtC() {
        boolean Zd2 = Zd();
        setImageDrawable(null);
        setImageDrawable(this.oIF);
        if (Zd2) {
            this.oIF.YB();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        seu seuVar;
        int i;
        int i2;
        final int i3;
        if (this.PS == null || (seuVar = this.oIF) == null) {
            return;
        }
        fg Ps = seuVar.Ps();
        oIF.lc dZO = this.PS.dZO();
        if (dZO == null || Ps == null) {
            return;
        }
        final int i4 = dZO.EW;
        if (i4 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4)));
            return;
        }
        int[] iArr = dZO.oA;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String EW2 = Ps.EW(dZO.lc);
        String EW3 = Ps.EW(dZO.Zd);
        try {
            i3 = Integer.parseInt(EW2);
            try {
                i5 = Integer.parseInt(EW3);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i3 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
        if (!TextUtils.isEmpty(dZO.NP)) {
            Log.i("TMe", "--==--- timer, id:" + dZO.NP);
            com.bytedance.adsdk.NP.lc.lc.lc lc2 = lc(dZO.NP);
            if (lc2 != null) {
                Log.i("TMe", "--==--- timer success");
                this.XiW = dZO.bTk;
                this.phC = lc2;
                this.Ps = i3;
                this.rHn = i3 - i5;
                this.fH = i2;
                this.rkJ = i;
                EW(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.NP.bTk.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (bTk.this.getFrame() >= i4 - 1 && bTk.this.getFrame() < i4 + 2) {
                            Log.i("TMe", "--==--- enter timer point, frame: " + bTk.this.getFrame());
                            bTk.this.NP(this);
                            if (i3 >= 0 && i5 >= 0) {
                                Log.i("TMe", "--==--- enter timer callback, start timer");
                                bTk.this.Jjt();
                            } else {
                                Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                            }
                            bTk.this.bTk();
                        }
                    }
                });
                return;
            }
            return;
        }
        Log.i("TMe", "--==--- timer fail, id is invalid: " + dZO.NP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YB() {
        Map<String, Object> map;
        oIF.EW globalConfig = getGlobalConfig();
        if (globalConfig == null || (map = globalConfig.NP) == null) {
            return;
        }
        map.isEmpty();
    }

    private void Zd(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            }
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        } else if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void dZO() {
        setSaveEnabled(false);
        this.dms = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        EW(0.0f, false);
        EW(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.oIF.EW(Boolean.valueOf(com.bytedance.adsdk.NP.bTk.bTk.EW(getContext()) != 0.0f));
        seu();
        AJB();
        ypP();
    }

    private void dms() {
        dms<oIF> dmsVar = this.Mw;
        if (dmsVar != null) {
            dmsVar.NP(this.lc);
            this.Mw.Zd(this.Zd);
        }
    }

    private void lc(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void seu() {
        EW(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.NP.bTk.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                bTk.this.NP(this);
                bTk.this.Wd();
            }
        });
    }

    private void ypP() {
        EW(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.NP.bTk.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                fg Ps;
                bTk.this.NP(this);
                String playDelayedELExpressTimeS = bTk.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (Ps = bTk.this.oIF.Ps()) != null) {
                    try {
                        int parseInt = Integer.parseInt(Ps.EW(playDelayedELExpressTimeS)) * 1000;
                        if (bTk.this.fg > 0) {
                            long elapsedRealtime = (bTk.this.fg + parseInt) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(elapsedRealtime)));
                            if (elapsedRealtime > 0) {
                                bTk.this.bTk();
                                bTk.this.setVisibility(8);
                                if (bTk.this.du == null) {
                                    bTk.this.du = new Handler(Looper.getMainLooper());
                                }
                                bTk.this.du.removeCallbacksAndMessages(null);
                                bTk.this.du.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.NP.bTk.9.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        bTk.this.setVisibility(0);
                                        bTk.this.EW();
                                        bTk.this.YB();
                                    }
                                }, elapsedRealtime);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                bTk.this.YB();
            }
        });
    }

    @MainThread
    public void bTk() {
        this.ypP = false;
        this.oIF.XiW();
    }

    @MainThread
    public void oA() {
        this.Wd.add(Zd.PLAY_OPTION);
        this.oIF.rkJ();
    }

    public void setMaxFrame(String str) {
        this.oIF.lc(str);
    }

    public void setMinFrame(String str) {
        this.oIF.NP(str);
    }

    private com.bytedance.adsdk.NP.lc.lc.lc lc(String str) {
        com.bytedance.adsdk.NP.lc.lc.NP EW2;
        seu seuVar = this.oIF;
        if (seuVar == null || (EW2 = seuVar.EW()) == null) {
            return null;
        }
        return EW(EW2, str);
    }

    public void EW(com.bytedance.adsdk.ugeno.lc lcVar) {
        this.AJB = lcVar;
    }

    private AJB EW(String str) {
        seu seuVar;
        oIF fH;
        Map<String, AJB> Mw;
        if (TextUtils.isEmpty(str) || (seuVar = this.oIF) == null || (fH = seuVar.fH()) == null || (Mw = fH.Mw()) == null) {
            return null;
        }
        return Mw.get(str);
    }

    public void setAnimation(String str) {
        this.dZO = str;
        this.seu = 0;
        setCompositionTask(NP(str));
    }

    private void NP(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
        } else if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    public void lc() {
        this.oIF.Mw();
    }

    private void EW(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i)));
            Mw();
            EW();
            setFrame(i);
            EW(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.NP.bTk.10
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (bTk.this.getFrame() >= i2 - 1 && bTk.this.getFrame() < i2 + 2) {
                        Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + bTk.this.getFrame());
                        bTk.this.NP(this);
                        bTk.this.bTk();
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private dms<oIF> NP(final String str) {
        if (isInEditMode()) {
            return new dms<>(new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.bTk.12
                @Override // java.util.concurrent.Callable
                /* renamed from: EW */
                public ypP<oIF> call() throws Exception {
                    if (bTk.this.dms) {
                        return dZO.lc(bTk.this.getContext(), str);
                    }
                    return dZO.lc(bTk.this.getContext(), str, null);
                }
            }, true);
        }
        return this.dms ? dZO.NP(getContext(), str) : dZO.NP(getContext(), str, (String) null);
    }

    public boolean Zd() {
        return this.oIF.fg();
    }

    public void NP(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.oIF.NP(animatorUpdateListener);
    }

    public void NP() {
        this.oIF.Jjt();
    }

    public void NP(Animator.AnimatorListener animatorListener) {
        this.oIF.NP(animatorListener);
    }

    private boolean EW(MotionEvent motionEvent) {
        oIF.NP globalEvent = getGlobalEvent();
        return (globalEvent == null || TextUtils.isEmpty(globalEvent.EW)) ? false : true;
    }

    private com.bytedance.adsdk.NP.lc.lc.EW EW(com.bytedance.adsdk.NP.lc.lc.NP np, MotionEvent motionEvent) {
        com.bytedance.adsdk.NP.lc.lc.EW EW2;
        for (com.bytedance.adsdk.NP.lc.lc.EW ew : np.ypP()) {
            if (ew instanceof com.bytedance.adsdk.NP.lc.lc.NP) {
                if (ew.dZO() && ew.bTk() > 0.0f) {
                    RectF rectF = new RectF();
                    ew.EW(rectF, ew.Zd(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (EW2 = EW((com.bytedance.adsdk.NP.lc.lc.NP) ew, motionEvent)) != null) {
                        return EW2;
                    }
                }
            } else if (ew.dZO() && ew.bTk() > 0.0f) {
                RectF rectF2 = new RectF();
                ew.EW(rectF2, ew.Zd(), true);
                RectF rectF3 = new RectF();
                EW(rectF3, rectF2);
                if (EW(motionEvent, rectF3)) {
                    return ew;
                }
            }
        }
        return null;
    }

    private boolean EW(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void EW(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float width2 = this.oIF.getBounds().width();
        float height2 = this.oIF.getBounds().height();
        if (width == 0.0f || height == 0.0f || width2 == 0.0f || height2 == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass4.EW[getScaleType().ordinal()];
        if (i == 1) {
            EW(matrix, width, height, width2, height2);
        } else if (i == 2) {
            NP(matrix, width, height, width2, height2);
        } else if (i == 3) {
            lc(matrix, width, height, width2, height2);
        } else if (i == 4) {
            Zd(matrix, width, height, width2, height2);
        }
        matrix.mapRect(rectF, rectF2);
    }

    private void EW(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
            return;
        }
        float f6 = f / f3;
        matrix.preScale(f6, f6);
        matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
    }

    public void EW(boolean z, Context context) {
        this.oIF.EW(z, context);
    }

    private dms<oIF> EW(@RawRes final int i) {
        if (isInEditMode()) {
            return new dms<>(new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.bTk.11
                @Override // java.util.concurrent.Callable
                /* renamed from: EW */
                public ypP<oIF> call() throws Exception {
                    if (bTk.this.dms) {
                        return dZO.NP(bTk.this.getContext(), i);
                    }
                    return dZO.NP(bTk.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.dms ? dZO.EW(getContext(), i) : dZO.EW(getContext(), i, (String) null);
    }

    public void EW(String str, String str2) {
        EW(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void EW(InputStream inputStream, String str) {
        setCompositionTask(dZO.EW(inputStream, str));
    }

    private com.bytedance.adsdk.NP.lc.lc.lc EW(com.bytedance.adsdk.NP.lc.lc.NP np, String str) {
        for (com.bytedance.adsdk.NP.lc.lc.EW ew : np.ypP()) {
            if (ew instanceof com.bytedance.adsdk.NP.lc.lc.NP) {
                com.bytedance.adsdk.NP.lc.lc.lc EW2 = EW((com.bytedance.adsdk.NP.lc.lc.NP) ew, str);
                if (EW2 != null) {
                    return EW2;
                }
            } else if (TextUtils.equals(str, ew.seu()) && (ew instanceof com.bytedance.adsdk.NP.lc.lc.lc)) {
                return (com.bytedance.adsdk.NP.lc.lc.lc) ew;
            }
        }
        return null;
    }

    @MainThread
    public void EW() {
        this.Wd.add(Zd.PLAY_OPTION);
        this.oIF.seu();
        if (this.fg == 0) {
            this.fg = SystemClock.elapsedRealtime();
        }
    }

    public void EW(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.oIF.EW(animatorUpdateListener);
    }

    public void EW(Animator.AnimatorListener animatorListener) {
        this.oIF.EW(animatorListener);
    }

    @Deprecated
    public void EW(boolean z) {
        this.oIF.oA(z ? -1 : 0);
    }

    public Bitmap EW(String str, Bitmap bitmap) {
        return this.oIF.EW(str, bitmap);
    }

    private void EW(@FloatRange(from = 0.0d, to = 1.0d) float f, boolean z) {
        if (z) {
            this.Wd.add(Zd.SET_PROGRESS);
        }
        this.oIF.Zd(f);
    }
}
