package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R$attr;
import androidx.constraintlayout.widget.R$styleable;
import o.qn2;
import o.wd1;
/* loaded from: classes.dex */
public class MotionLabel extends View implements qn2 {
    public static String V = "MotionLabel";
    public float A;
    public float B;
    public float C;
    public Drawable D;
    public Matrix E;
    public Bitmap F;
    public BitmapShader G;
    public Matrix H;
    public float I;
    public float J;
    public float K;
    public float L;
    public Paint M;
    public int N;
    public Rect O;
    public Paint P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public TextPaint a;
    public Path b;
    public int c;
    public int d;
    public boolean e;
    public float f;
    public float g;
    public ViewOutlineProvider h;
    public RectF i;
    public float j;
    public float k;
    public int l;
    public int m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public String f34o;
    public boolean p;
    public Rect q;
    public int r;
    public int s;
    public int t;
    public int u;
    public String v;
    public Layout w;
    public int x;
    public int y;
    public boolean z;

    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = MotionLabel.this.getWidth();
            int height = MotionLabel.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionLabel.this.f) / 2.0f);
        }
    }

    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.g);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.j = 48.0f;
        this.k = Float.NaN;
        this.n = 0.0f;
        this.f34o = "Hello World";
        this.p = true;
        this.q = new Rect();
        this.r = 1;
        this.s = 1;
        this.t = 1;
        this.u = 1;
        this.x = 8388659;
        this.y = 0;
        this.z = false;
        this.I = Float.NaN;
        this.J = Float.NaN;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = new Paint();
        this.N = 0;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        this.U = Float.NaN;
        g(context, null);
    }

    private float getHorizontalOffset() {
        float f;
        float f2;
        if (Float.isNaN(this.k)) {
            f = 1.0f;
        } else {
            f = this.j / this.k;
        }
        TextPaint textPaint = this.a;
        String str = this.f34o;
        float measureText = f * textPaint.measureText(str, 0, str.length());
        if (Float.isNaN(this.B)) {
            f2 = getMeasuredWidth();
        } else {
            f2 = this.B;
        }
        return ((((f2 - getPaddingLeft()) - getPaddingRight()) - measureText) * (this.K + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f;
        float f2;
        if (Float.isNaN(this.k)) {
            f = 1.0f;
        } else {
            f = this.j / this.k;
        }
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        if (Float.isNaN(this.C)) {
            f2 = getMeasuredHeight();
        } else {
            f2 = this.C;
        }
        float paddingTop = (f2 - getPaddingTop()) - getPaddingBottom();
        float f3 = fontMetrics.descent;
        float f4 = fontMetrics.ascent;
        return (((paddingTop - ((f3 - f4) * f)) * (1.0f - this.L)) / 2.0f) - (f * f4);
    }

    @Override // o.qn2
    public void a(float f, float f2, float f3, float f4) {
        float f5;
        int i = (int) (f + 0.5f);
        this.A = f - i;
        int i2 = (int) (f3 + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (f4 + 0.5f);
        int i5 = (int) (0.5f + f2);
        int i6 = i4 - i5;
        float f6 = f3 - f;
        this.B = f6;
        float f7 = f4 - f2;
        this.C = f7;
        d(f, f2, f3, f4);
        if (getMeasuredHeight() == i6 && getMeasuredWidth() == i3) {
            super.layout(i, i5, i2, i4);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            super.layout(i, i5, i2, i4);
        }
        if (this.z) {
            if (this.O == null) {
                this.P = new Paint();
                this.O = new Rect();
                this.P.set(this.a);
                this.Q = this.P.getTextSize();
            }
            this.B = f6;
            this.C = f7;
            Paint paint = this.P;
            String str = this.f34o;
            paint.getTextBounds(str, 0, str.length(), this.O);
            float height = this.O.height() * 1.3f;
            float f8 = (f6 - this.s) - this.r;
            float f9 = (f7 - this.u) - this.t;
            float width = this.O.width();
            if (width * f9 > height * f8) {
                this.a.setTextSize((this.Q * f8) / width);
            } else {
                this.a.setTextSize((this.Q * f9) / height);
            }
            if (this.e || !Float.isNaN(this.k)) {
                if (Float.isNaN(this.k)) {
                    f5 = 1.0f;
                } else {
                    f5 = this.j / this.k;
                }
                f(f5);
            }
        }
    }

    public final void d(float f, float f2, float f3, float f4) {
        if (this.H == null) {
            return;
        }
        this.B = f3 - f;
        this.C = f4 - f2;
        l();
    }

    public Bitmap e(Bitmap bitmap, int i) {
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i2 = 0; i2 < i && width >= 32 && height >= 32; i2++) {
            width /= 2;
            height /= 2;
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
        }
        return createScaledBitmap;
    }

    public void f(float f) {
        if (!this.e && f == 1.0f) {
            return;
        }
        this.b.reset();
        String str = this.f34o;
        int length = str.length();
        this.a.getTextBounds(str, 0, length, this.q);
        this.a.getTextPath(str, 0, length, 0.0f, 0.0f, this.b);
        if (f != 1.0f) {
            Log.v(V, wd1.a() + " scale " + f);
            Matrix matrix = new Matrix();
            matrix.postScale(f, f);
            this.b.transform(matrix);
        }
        Rect rect = this.q;
        rect.right--;
        rect.left++;
        rect.bottom++;
        rect.top--;
        RectF rectF = new RectF();
        rectF.bottom = getHeight();
        rectF.right = getWidth();
        this.p = false;
    }

    public final void g(Context context, AttributeSet attributeSet) {
        i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLabel);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R$styleable.MotionLabel_android_text) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == R$styleable.MotionLabel_android_fontFamily) {
                    this.v = obtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MotionLabel_scaleFromTextSize) {
                    this.k = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.k);
                } else if (index == R$styleable.MotionLabel_android_textSize) {
                    this.j = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.j);
                } else if (index == R$styleable.MotionLabel_android_textStyle) {
                    this.l = obtainStyledAttributes.getInt(index, this.l);
                } else if (index == R$styleable.MotionLabel_android_typeface) {
                    this.m = obtainStyledAttributes.getInt(index, this.m);
                } else if (index == R$styleable.MotionLabel_android_textColor) {
                    this.c = obtainStyledAttributes.getColor(index, this.c);
                } else if (index == R$styleable.MotionLabel_borderRound) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.g);
                    this.g = dimension;
                    setRound(dimension);
                } else if (index == R$styleable.MotionLabel_borderRoundPercent) {
                    float f = obtainStyledAttributes.getFloat(index, this.f);
                    this.f = f;
                    setRoundPercent(f);
                } else if (index == R$styleable.MotionLabel_android_gravity) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == R$styleable.MotionLabel_android_autoSizeTextType) {
                    this.y = obtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.MotionLabel_textOutlineColor) {
                    this.d = obtainStyledAttributes.getInt(index, this.d);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textOutlineThickness) {
                    this.n = obtainStyledAttributes.getDimension(index, this.n);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textBackground) {
                    this.D = obtainStyledAttributes.getDrawable(index);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textBackgroundPanX) {
                    this.R = obtainStyledAttributes.getFloat(index, this.R);
                } else if (index == R$styleable.MotionLabel_textBackgroundPanY) {
                    this.S = obtainStyledAttributes.getFloat(index, this.S);
                } else if (index == R$styleable.MotionLabel_textPanX) {
                    this.K = obtainStyledAttributes.getFloat(index, this.K);
                } else if (index == R$styleable.MotionLabel_textPanY) {
                    this.L = obtainStyledAttributes.getFloat(index, this.L);
                } else if (index == R$styleable.MotionLabel_textBackgroundRotate) {
                    this.U = obtainStyledAttributes.getFloat(index, this.U);
                } else if (index == R$styleable.MotionLabel_textBackgroundZoom) {
                    this.T = obtainStyledAttributes.getFloat(index, this.T);
                } else if (index == R$styleable.MotionLabel_textureHeight) {
                    this.I = obtainStyledAttributes.getDimension(index, this.I);
                } else if (index == R$styleable.MotionLabel_textureWidth) {
                    this.J = obtainStyledAttributes.getDimension(index, this.J);
                } else if (index == R$styleable.MotionLabel_textureEffect) {
                    this.N = obtainStyledAttributes.getInt(index, this.N);
                }
            }
            obtainStyledAttributes.recycle();
        }
        k();
        j();
    }

    public float getRound() {
        return this.g;
    }

    public float getRoundPercent() {
        return this.f;
    }

    public float getScaleFromTextSize() {
        return this.k;
    }

    public float getTextBackgroundPanX() {
        return this.R;
    }

    public float getTextBackgroundPanY() {
        return this.S;
    }

    public float getTextBackgroundRotate() {
        return this.U;
    }

    public float getTextBackgroundZoom() {
        return this.T;
    }

    public int getTextOutlineColor() {
        return this.d;
    }

    public float getTextPanX() {
        return this.K;
    }

    public float getTextPanY() {
        return this.L;
    }

    public float getTextureHeight() {
        return this.I;
    }

    public float getTextureWidth() {
        return this.J;
    }

    public Typeface getTypeface() {
        return this.a.getTypeface();
    }

    public final void h(String str, int i, int i2) {
        Typeface typeface;
        Typeface create;
        int i3;
        if (str != null) {
            typeface = Typeface.create(str, i2);
            if (typeface != null) {
                setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    typeface = Typeface.MONOSPACE;
                }
            } else {
                typeface = Typeface.SERIF;
            }
        } else {
            typeface = Typeface.SANS_SERIF;
        }
        float f = 0.0f;
        if (i2 > 0) {
            if (typeface == null) {
                create = Typeface.defaultFromStyle(i2);
            } else {
                create = Typeface.create(typeface, i2);
            }
            setTypeface(create);
            if (create != null) {
                i3 = create.getStyle();
            } else {
                i3 = 0;
            }
            int i4 = (~i3) & i2;
            TextPaint textPaint = this.a;
            if ((i4 & 1) == 0) {
                z = false;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.a;
            if ((i4 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.a.setFakeBoldText(false);
        this.a.setTextSkewX(0.0f);
        setTypeface(typeface);
    }

    public final void i(Context context, AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true);
        TextPaint textPaint = this.a;
        int i = typedValue.data;
        this.c = i;
        textPaint.setColor(i);
    }

    public void j() {
        this.r = getPaddingLeft();
        this.s = getPaddingRight();
        this.t = getPaddingTop();
        this.u = getPaddingBottom();
        h(this.v, this.m, this.l);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.n);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setFlags(128);
        setTextSize(this.j);
        this.a.setAntiAlias(true);
    }

    public final void k() {
        if (this.D != null) {
            this.H = new Matrix();
            int intrinsicWidth = this.D.getIntrinsicWidth();
            int intrinsicHeight = this.D.getIntrinsicHeight();
            int i = 128;
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                if (Float.isNaN(this.J)) {
                    intrinsicWidth = 128;
                } else {
                    intrinsicWidth = (int) this.J;
                }
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                if (!Float.isNaN(this.I)) {
                    i = (int) this.I;
                }
                intrinsicHeight = i;
            }
            if (this.N != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.F = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.F);
            this.D.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.D.setFilterBitmap(true);
            this.D.draw(canvas);
            if (this.N != 0) {
                this.F = e(this.F, 4);
            }
            Bitmap bitmap = this.F;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.G = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void l() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (Float.isNaN(this.R)) {
            f = 0.0f;
        } else {
            f = this.R;
        }
        if (Float.isNaN(this.S)) {
            f2 = 0.0f;
        } else {
            f2 = this.S;
        }
        if (Float.isNaN(this.T)) {
            f3 = 1.0f;
        } else {
            f3 = this.T;
        }
        if (!Float.isNaN(this.U)) {
            f7 = this.U;
        }
        this.H.reset();
        float width = this.F.getWidth();
        float height = this.F.getHeight();
        if (Float.isNaN(this.J)) {
            f4 = this.B;
        } else {
            f4 = this.J;
        }
        if (Float.isNaN(this.I)) {
            f5 = this.C;
        } else {
            f5 = this.I;
        }
        if (width * f5 < height * f4) {
            f6 = f4 / width;
        } else {
            f6 = f5 / height;
        }
        float f8 = f3 * f6;
        this.H.postScale(f8, f8);
        float f9 = width * f8;
        float f10 = f4 - f9;
        float f11 = f8 * height;
        float f12 = f5 - f11;
        if (!Float.isNaN(this.I)) {
            f12 = this.I / 2.0f;
        }
        if (!Float.isNaN(this.J)) {
            f10 = this.J / 2.0f;
        }
        this.H.postTranslate((((f * f10) + f4) - f9) * 0.5f, (((f2 * f12) + f5) - f11) * 0.5f);
        this.H.postRotate(f7, f4 / 2.0f, f5 / 2.0f);
        this.G.setLocalMatrix(this.H);
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        float f;
        super.layout(i, i2, i3, i4);
        boolean isNaN = Float.isNaN(this.k);
        if (isNaN) {
            f = 1.0f;
        } else {
            f = this.j / this.k;
        }
        this.B = i3 - i;
        this.C = i4 - i2;
        if (this.z) {
            if (this.O == null) {
                this.P = new Paint();
                this.O = new Rect();
                this.P.set(this.a);
                this.Q = this.P.getTextSize();
            }
            Paint paint = this.P;
            String str = this.f34o;
            paint.getTextBounds(str, 0, str.length(), this.O);
            int width = this.O.width();
            int height = (int) (this.O.height() * 1.3f);
            float f2 = (this.B - this.s) - this.r;
            float f3 = (this.C - this.u) - this.t;
            if (isNaN) {
                float f4 = width;
                float f5 = height;
                if (f4 * f3 > f5 * f2) {
                    this.a.setTextSize((this.Q * f2) / f4);
                } else {
                    this.a.setTextSize((this.Q * f3) / f5);
                }
            } else {
                float f6 = width;
                float f7 = height;
                if (f6 * f3 > f7 * f2) {
                    f = f2 / f6;
                } else {
                    f = f3 / f7;
                }
            }
        }
        if (this.e || !isNaN) {
            d(i, i2, i3, i4);
            f(f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        if (Float.isNaN(this.k)) {
            f = 1.0f;
        } else {
            f = this.j / this.k;
        }
        super.onDraw(canvas);
        if (!this.e && f == 1.0f) {
            float horizontalOffset = this.r + getHorizontalOffset();
            canvas.drawText(this.f34o, this.A + horizontalOffset, this.t + getVerticalOffset(), this.a);
            return;
        }
        if (this.p) {
            f(f);
        }
        if (this.E == null) {
            this.E = new Matrix();
        }
        if (this.e) {
            this.M.set(this.a);
            this.E.reset();
            float horizontalOffset2 = this.r + getHorizontalOffset();
            float verticalOffset = this.t + getVerticalOffset();
            this.E.postTranslate(horizontalOffset2, verticalOffset);
            this.E.preScale(f, f);
            this.b.transform(this.E);
            if (this.G != null) {
                this.a.setFilterBitmap(true);
                this.a.setShader(this.G);
            } else {
                this.a.setColor(this.c);
            }
            this.a.setStyle(Paint.Style.FILL);
            this.a.setStrokeWidth(this.n);
            canvas.drawPath(this.b, this.a);
            if (this.G != null) {
                this.a.setShader(null);
            }
            this.a.setColor(this.d);
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setStrokeWidth(this.n);
            canvas.drawPath(this.b, this.a);
            this.E.reset();
            this.E.postTranslate(-horizontalOffset2, -verticalOffset);
            this.b.transform(this.E);
            this.a.set(this.M);
            return;
        }
        float horizontalOffset3 = this.r + getHorizontalOffset();
        float verticalOffset2 = this.t + getVerticalOffset();
        this.E.reset();
        this.E.preTranslate(horizontalOffset3, verticalOffset2);
        this.b.transform(this.E);
        this.a.setColor(this.c);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setStrokeWidth(this.n);
        canvas.drawPath(this.b, this.a);
        this.E.reset();
        this.E.preTranslate(-horizontalOffset3, -verticalOffset2);
        this.b.transform(this.E);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.z = false;
        this.r = getPaddingLeft();
        this.s = getPaddingRight();
        this.t = getPaddingTop();
        this.u = getPaddingBottom();
        if (mode == 1073741824 && mode2 == 1073741824) {
            if (this.y != 0) {
                this.z = true;
            }
        } else {
            TextPaint textPaint = this.a;
            String str = this.f34o;
            textPaint.getTextBounds(str, 0, str.length(), this.q);
            if (mode != 1073741824) {
                size = (int) (this.q.width() + 0.99999f);
            }
            size += this.r + this.s;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.a.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.t + this.u + fontMetricsInt;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i) {
        if ((i & 8388615) == 0) {
            i |= 8388611;
        }
        if ((i & 112) == 0) {
            i |= 48;
        }
        if (i != this.x) {
            invalidate();
        }
        this.x = i;
        int i2 = i & 112;
        if (i2 != 48) {
            if (i2 != 80) {
                this.L = 0.0f;
            } else {
                this.L = 1.0f;
            }
        } else {
            this.L = -1.0f;
        }
        int i3 = i & 8388615;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.K = 0.0f;
                        return;
                    }
                }
            }
            this.K = 1.0f;
            return;
        }
        this.K = -1.0f;
    }

    @RequiresApi(21)
    public void setRound(float f) {
        boolean z;
        if (Float.isNaN(f)) {
            this.g = f;
            float f2 = this.f;
            this.f = -1.0f;
            setRoundPercent(f2);
            return;
        }
        if (this.g != f) {
            z = true;
        } else {
            z = false;
        }
        this.g = f;
        if (f != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.i == null) {
                this.i = new RectF();
            }
            if (this.h == null) {
                b bVar = new b();
                this.h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.reset();
            Path path = this.b;
            RectF rectF = this.i;
            float f3 = this.g;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRoundPercent(float f) {
        boolean z;
        if (this.f != f) {
            z = true;
        } else {
            z = false;
        }
        this.f = f;
        if (f != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.i == null) {
                this.i = new RectF();
            }
            if (this.h == null) {
                a aVar = new a();
                this.h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f) / 2.0f;
            this.i.set(0.0f, 0.0f, width, height);
            this.b.reset();
            this.b.addRoundRect(this.i, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.k = f;
    }

    public void setText(CharSequence charSequence) {
        this.f34o = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.R = f;
        l();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.S = f;
        l();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.U = f;
        l();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.T = f;
        l();
        invalidate();
    }

    public void setTextFillColor(int i) {
        this.c = i;
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.d = i;
        this.e = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.n = f;
        this.e = true;
        if (Float.isNaN(f)) {
            this.n = 1.0f;
            this.e = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.K = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.L = f;
        invalidate();
    }

    public void setTextSize(float f) {
        float f2;
        this.j = f;
        String str = V;
        Log.v(str, wd1.a() + "  " + f + " / " + this.k);
        TextPaint textPaint = this.a;
        if (!Float.isNaN(this.k)) {
            f = this.k;
        }
        textPaint.setTextSize(f);
        if (Float.isNaN(this.k)) {
            f2 = 1.0f;
        } else {
            f2 = this.j / this.k;
        }
        f(f2);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.I = f;
        l();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.J = f;
        l();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.a.getTypeface() != typeface) {
            this.a.setTypeface(typeface);
            if (this.w != null) {
                this.w = null;
                requestLayout();
                invalidate();
            }
        }
    }

    public MotionLabel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.j = 48.0f;
        this.k = Float.NaN;
        this.n = 0.0f;
        this.f34o = "Hello World";
        this.p = true;
        this.q = new Rect();
        this.r = 1;
        this.s = 1;
        this.t = 1;
        this.u = 1;
        this.x = 8388659;
        this.y = 0;
        this.z = false;
        this.I = Float.NaN;
        this.J = Float.NaN;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = new Paint();
        this.N = 0;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        this.U = Float.NaN;
        g(context, attributeSet);
    }

    public MotionLabel(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.j = 48.0f;
        this.k = Float.NaN;
        this.n = 0.0f;
        this.f34o = "Hello World";
        this.p = true;
        this.q = new Rect();
        this.r = 1;
        this.s = 1;
        this.t = 1;
        this.u = 1;
        this.x = 8388659;
        this.y = 0;
        this.z = false;
        this.I = Float.NaN;
        this.J = Float.NaN;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = new Paint();
        this.N = 0;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        this.U = Float.NaN;
        g(context, attributeSet);
    }
}
