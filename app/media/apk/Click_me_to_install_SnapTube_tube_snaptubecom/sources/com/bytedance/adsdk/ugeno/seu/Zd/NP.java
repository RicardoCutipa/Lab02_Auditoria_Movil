package com.bytedance.adsdk.ugeno.seu.Zd;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.HashSet;
import o.qi3;
/* loaded from: classes.dex */
public class NP extends Drawable {
    private final Matrix AJB;
    private float Jjt;
    private final boolean[] Mw;
    private boolean PS;
    private float UtC;
    private boolean Wd;
    private final RectF YB;
    private final Bitmap Zd;
    private final int bTk;
    private final RectF dZO;
    private Shader.TileMode dms;
    private ColorStateList du;
    private ImageView.ScaleType fg;
    private final RectF lc;
    private final Paint oA;
    private final int oIF;
    private final Paint seu;
    private Shader.TileMode ypP;
    private final RectF EW = new RectF();
    private final RectF NP = new RectF();

    /* renamed from: com.bytedance.adsdk.ugeno.seu.Zd.NP$1  reason: invalid class name */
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
                EW[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                EW[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public NP(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.lc = rectF;
        this.dZO = new RectF();
        this.AJB = new Matrix();
        this.YB = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.ypP = tileMode;
        this.dms = tileMode;
        this.Wd = true;
        this.Jjt = 0.0f;
        this.Mw = new boolean[]{true, true, true, true};
        this.PS = false;
        this.UtC = 0.0f;
        this.du = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.fg = ImageView.ScaleType.FIT_CENTER;
        this.Zd = bitmap;
        int width = bitmap.getWidth();
        this.bTk = width;
        int height = bitmap.getHeight();
        this.oIF = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.oA = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.seu = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.du.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.UtC);
    }

    public static NP EW(Bitmap bitmap) {
        if (bitmap != null) {
            return new NP(bitmap);
        }
        return null;
    }

    public static Bitmap NP(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.Wd) {
            BitmapShader bitmapShader = new BitmapShader(this.Zd, this.ypP, this.dms);
            Shader.TileMode tileMode = this.ypP;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.dms == tileMode2) {
                bitmapShader.setLocalMatrix(this.AJB);
            }
            this.oA.setShader(bitmapShader);
            this.Wd = false;
        }
        if (this.PS) {
            if (this.UtC > 0.0f) {
                canvas.drawOval(this.NP, this.oA);
                canvas.drawOval(this.dZO, this.seu);
                return;
            }
            canvas.drawOval(this.NP, this.oA);
        } else if (EW(this.Mw)) {
            float f = this.Jjt;
            if (this.UtC > 0.0f) {
                canvas.drawRoundRect(this.NP, f, f, this.oA);
                canvas.drawRoundRect(this.dZO, f, f, this.seu);
                EW(canvas);
                NP(canvas);
                return;
            }
            canvas.drawRoundRect(this.NP, f, f, this.oA);
            EW(canvas);
        } else {
            canvas.drawRect(this.NP, this.oA);
            if (this.UtC > 0.0f) {
                canvas.drawRect(this.dZO, this.seu);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.oA.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.oA.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.oIF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.bTk;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.du.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.EW.set(rect);
        EW();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.du.getColorForState(iArr, 0);
        if (this.seu.getColor() != colorForState) {
            this.seu.setColor(colorForState);
            return true;
        }
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.oA.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.oA.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.oA.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.oA.setFilterBitmap(z);
        invalidateSelf();
    }

    public static Drawable EW(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof NP) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), EW(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap NP = NP(drawable);
        return NP != null ? new NP(NP) : drawable;
    }

    private void NP(Canvas canvas) {
        float f;
        if (NP(this.Mw) || this.Jjt == 0.0f) {
            return;
        }
        RectF rectF = this.NP;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width() + f2;
        float height = f3 + this.NP.height();
        float f4 = this.Jjt;
        float f5 = this.UtC / 2.0f;
        if (!this.Mw[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.seu);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.seu);
        }
        if (!this.Mw[1]) {
            canvas.drawLine((width - f4) - f5, f3, width, f3, this.seu);
            canvas.drawLine(width, f3 - f5, width, f3 + f4, this.seu);
        }
        if (this.Mw[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((width - f4) - f5, height, width + f5, height, this.seu);
            canvas.drawLine(width, height - f, width, height, this.seu);
        }
        if (this.Mw[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, height, f2 + f, height, this.seu);
        canvas.drawLine(f2, height - f, f2, height, this.seu);
    }

    private void EW() {
        float width;
        float height;
        int i = AnonymousClass1.EW[this.fg.ordinal()];
        if (i == 1) {
            this.dZO.set(this.EW);
            RectF rectF = this.dZO;
            float f = this.UtC;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.AJB.reset();
            this.AJB.setTranslate((int) (((this.dZO.width() - this.bTk) * 0.5f) + 0.5f), (int) (((this.dZO.height() - this.oIF) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.dZO.set(this.EW);
            RectF rectF2 = this.dZO;
            float f2 = this.UtC;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.AJB.reset();
            float f3 = 0.0f;
            if (this.bTk * this.dZO.height() > this.dZO.width() * this.oIF) {
                width = this.dZO.height() / this.oIF;
                f3 = (this.dZO.width() - (this.bTk * width)) * 0.5f;
                height = 0.0f;
            } else {
                width = this.dZO.width() / this.bTk;
                height = (this.dZO.height() - (this.oIF * width)) * 0.5f;
            }
            this.AJB.setScale(width, width);
            Matrix matrix = this.AJB;
            float f4 = this.UtC;
            matrix.postTranslate(((int) (f3 + 0.5f)) + (f4 / 2.0f), ((int) (height + 0.5f)) + (f4 / 2.0f));
        } else if (i == 3) {
            this.AJB.reset();
            float min = (((float) this.bTk) > this.EW.width() || ((float) this.oIF) > this.EW.height()) ? Math.min(this.EW.width() / this.bTk, this.EW.height() / this.oIF) : 1.0f;
            this.AJB.setScale(min, min);
            this.AJB.postTranslate((int) (((this.EW.width() - (this.bTk * min)) * 0.5f) + 0.5f), (int) (((this.EW.height() - (this.oIF * min)) * 0.5f) + 0.5f));
            this.dZO.set(this.lc);
            this.AJB.mapRect(this.dZO);
            RectF rectF3 = this.dZO;
            float f5 = this.UtC;
            rectF3.inset(f5 / 2.0f, f5 / 2.0f);
            this.AJB.setRectToRect(this.lc, this.dZO, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.dZO.set(this.lc);
            this.AJB.setRectToRect(this.lc, this.EW, Matrix.ScaleToFit.END);
            this.AJB.mapRect(this.dZO);
            RectF rectF4 = this.dZO;
            float f6 = this.UtC;
            rectF4.inset(f6 / 2.0f, f6 / 2.0f);
            this.AJB.setRectToRect(this.lc, this.dZO, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.dZO.set(this.lc);
            this.AJB.setRectToRect(this.lc, this.EW, Matrix.ScaleToFit.START);
            this.AJB.mapRect(this.dZO);
            RectF rectF5 = this.dZO;
            float f7 = this.UtC;
            rectF5.inset(f7 / 2.0f, f7 / 2.0f);
            this.AJB.setRectToRect(this.lc, this.dZO, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.dZO.set(this.lc);
            this.AJB.setRectToRect(this.lc, this.EW, Matrix.ScaleToFit.CENTER);
            this.AJB.mapRect(this.dZO);
            RectF rectF6 = this.dZO;
            float f8 = this.UtC;
            rectF6.inset(f8 / 2.0f, f8 / 2.0f);
            this.AJB.setRectToRect(this.lc, this.dZO, Matrix.ScaleToFit.FILL);
        } else {
            this.dZO.set(this.EW);
            RectF rectF7 = this.dZO;
            float f9 = this.UtC;
            rectF7.inset(f9 / 2.0f, f9 / 2.0f);
            this.AJB.reset();
            this.AJB.setRectToRect(this.lc, this.dZO, Matrix.ScaleToFit.FILL);
        }
        this.NP.set(this.dZO);
        this.Wd = true;
    }

    public NP NP(Shader.TileMode tileMode) {
        if (this.dms != tileMode) {
            this.dms = tileMode;
            this.Wd = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean NP(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void EW(Canvas canvas) {
        if (NP(this.Mw) || this.Jjt == 0.0f) {
            return;
        }
        RectF rectF = this.NP;
        float f = rectF.left;
        float f2 = rectF.top;
        float width = rectF.width() + f;
        float height = this.NP.height() + f2;
        float f3 = this.Jjt;
        if (!this.Mw[0]) {
            this.YB.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.YB, this.oA);
        }
        if (!this.Mw[1]) {
            this.YB.set(width - f3, f2, width, f3);
            canvas.drawRect(this.YB, this.oA);
        }
        if (!this.Mw[2]) {
            this.YB.set(width - f3, height - f3, width, height);
            canvas.drawRect(this.YB, this.oA);
        }
        if (this.Mw[3]) {
            return;
        }
        this.YB.set(f, height - f3, f3 + f, height);
        canvas.drawRect(this.YB, this.oA);
    }

    public NP EW(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(floatValue) && !Float.isNaN(floatValue) && floatValue >= 0.0f) {
                    this.Jjt = floatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(floatValue)));
                }
            } else {
                this.Jjt = 0.0f;
            }
            boolean[] zArr = this.Mw;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public NP EW(float f) {
        this.UtC = f;
        this.seu.setStrokeWidth(f);
        return this;
    }

    public NP EW(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.du = colorStateList;
        this.seu.setColor(colorStateList.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public NP EW(boolean z) {
        this.PS = z;
        return this;
    }

    public NP EW(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.fg != scaleType) {
            this.fg = scaleType;
            EW();
        }
        return this;
    }

    public NP EW(Shader.TileMode tileMode) {
        if (this.ypP != tileMode) {
            this.ypP = tileMode;
            this.Wd = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean EW(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
