package com.bytedance.adsdk.ugeno.seu.Zd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.EW.bTk;
import com.bytedance.adsdk.ugeno.EW.oA;
import com.bytedance.adsdk.ugeno.core.IAnimation;
/* loaded from: classes.dex */
public class EW extends ImageView implements oA, IAnimation {
    static final /* synthetic */ boolean NP = true;
    private boolean AJB;
    private int Jjt;
    private int Mw;
    private ImageView.ScaleType PS;
    private Shader.TileMode UtC;
    private boolean Wd;
    private Drawable YB;
    private Drawable bTk;
    private float dZO;
    private boolean dms;
    private Shader.TileMode du;
    private com.bytedance.adsdk.ugeno.lc fg;
    private float lc;
    private final float[] oA;
    private ColorStateList oIF;
    private bTk phC;
    private ColorFilter seu;
    private boolean ypP;
    public static final Shader.TileMode EW = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] Zd = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: com.bytedance.adsdk.ugeno.seu.Zd.EW$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            EW = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EW[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                EW[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                EW[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public EW(Context context) {
        super(context);
        this.oA = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.oIF = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.dZO = 0.0f;
        this.seu = null;
        this.AJB = false;
        this.ypP = false;
        this.dms = false;
        this.Wd = false;
        Shader.TileMode tileMode = EW;
        this.UtC = tileMode;
        this.du = tileMode;
        this.phC = new bTk(this);
    }

    private Drawable EW() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.Jjt;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.Jjt, e);
                this.Jjt = 0;
            }
        }
        return NP.EW(drawable);
    }

    private Drawable NP() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.Mw;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.Mw, e);
                this.Mw = 0;
            }
        }
        return NP.EW(drawable);
    }

    private void Zd() {
        Drawable drawable = this.YB;
        if (drawable != null && this.AJB) {
            Drawable mutate = drawable.mutate();
            this.YB = mutate;
            if (this.ypP) {
                mutate.setColorFilter(this.seu);
            }
        }
    }

    private void lc() {
        EW(this.YB, this.PS);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.oIF.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.oIF;
    }

    public float getBorderRadius() {
        return this.phC.EW();
    }

    public float getBorderWidth() {
        return this.dZO;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f = 0.0f;
        for (float f2 : this.oA) {
            f = Math.max(f2, f);
        }
        return f;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRipple() {
        return this.lc;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRubIn() {
        return this.phC.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.PS;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getShine() {
        return this.phC.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getStretch() {
        return this.phC.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.UtC;
    }

    public Shader.TileMode getTileModeY() {
        return this.du;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            lcVar.EW(canvas, this);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            lcVar.EW(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            int[] EW2 = lcVar.EW(i, i2);
            super.onMeasure(EW2[0], EW2[1]);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.lc lcVar = this.fg;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.bTk = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.bTk = drawable;
        EW(true);
        super.setBackgroundDrawable(this.bTk);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.Mw != i) {
            this.Mw = i;
            Drawable NP2 = NP();
            this.bTk = NP2;
            setBackgroundDrawable(NP2);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderRadius(float f) {
        bTk btk = this.phC;
        if (btk != null) {
            btk.EW(f);
        }
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.seu != colorFilter) {
            this.seu = colorFilter;
            this.ypP = true;
            this.AJB = true;
            Zd();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        EW(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        EW(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.Jjt = 0;
        this.YB = NP.EW(bitmap);
        lc();
        super.setImageDrawable(this.YB);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.Jjt = 0;
        this.YB = NP.EW(drawable);
        lc();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.Jjt != i) {
            this.Jjt = i;
            this.YB = EW();
            lc();
            super.setImageDrawable(this.YB);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.dms = z;
        lc();
        EW(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.lc = f;
        bTk btk = this.phC;
        if (btk != null) {
            btk.NP(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        bTk btk = this.phC;
        if (btk != null) {
            btk.oA(f);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!NP && scaleType == null) {
            throw new AssertionError();
        }
        if (this.PS != scaleType) {
            this.PS = scaleType;
            switch (AnonymousClass1.EW[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            lc();
            EW(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        bTk btk = this.phC;
        if (btk != null) {
            btk.lc(f);
        }
    }

    public void setStretch(float f) {
        bTk btk = this.phC;
        if (btk != null) {
            btk.Zd(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.UtC == tileMode) {
            return;
        }
        this.UtC = tileMode;
        lc();
        EW(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.du == tileMode) {
            return;
        }
        this.du = tileMode;
        lc();
        EW(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.oIF.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.oIF = colorStateList;
        lc();
        EW(false);
        if (this.dZO > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.dZO == f) {
            return;
        }
        this.dZO = f;
        lc();
        EW(false);
        invalidate();
    }

    private void EW(boolean z) {
        if (this.Wd) {
            if (z) {
                this.bTk = NP.EW(this.bTk);
            }
            EW(this.bTk, ImageView.ScaleType.FIT_XY);
        }
    }

    private void EW(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof NP) {
            NP np = (NP) drawable;
            np.EW(scaleType).EW(this.dZO).EW(this.oIF).EW(this.dms).EW(this.UtC).NP(this.du);
            float[] fArr = this.oA;
            if (fArr != null) {
                np.EW(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            Zd();
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                EW(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public void EW(float f, float f2, float f3, float f4) {
        float[] fArr = this.oA;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        lc();
        EW(false);
        invalidate();
    }

    public void EW(com.bytedance.adsdk.ugeno.lc lcVar) {
        this.fg = lcVar;
    }
}
