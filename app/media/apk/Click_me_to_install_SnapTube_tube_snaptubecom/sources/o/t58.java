package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import o.nz7;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public class t58 extends MaterialShapeDrawable implements nz7.b {
    public static final int P = R$style.Widget_MaterialComponents_Tooltip;
    public static final int Q = R$attr.tooltipStyle;
    public final Paint.FontMetrics A;
    public final nz7 B;
    public final View.OnLayoutChangeListener C;
    public final Rect D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public float L;
    public final float M;
    public float N;
    public float O;
    public CharSequence y;
    public final Context z;

    /* loaded from: classes2.dex */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            t58.this.D0(view);
        }
    }

    public t58(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A = new Paint.FontMetrics();
        nz7 nz7Var = new nz7(this);
        this.B = nz7Var;
        this.C = new a();
        this.D = new Rect();
        this.K = 1.0f;
        this.L = 1.0f;
        this.M = 0.5f;
        this.N = 0.5f;
        this.O = 1.0f;
        this.z = context;
        nz7Var.e().density = context.getResources().getDisplayMetrics().density;
        nz7Var.e().setTextAlign(Paint.Align.CENTER);
    }

    private float r0() {
        this.B.e().getFontMetrics(this.A);
        Paint.FontMetrics fontMetrics = this.A;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    public static t58 t0(Context context, AttributeSet attributeSet, int i, int i2) {
        t58 t58Var = new t58(context, attributeSet, i, i2);
        t58Var.y0(attributeSet, i, i2);
        return t58Var;
    }

    private void y0(AttributeSet attributeSet, int i, int i2) {
        TypedArray h = t08.h(this.z, attributeSet, R$styleable.Tooltip, i, i2, new int[0]);
        this.I = this.z.getResources().getDimensionPixelSize(R$dimen.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(D().v().s(u0()).m());
        B0(h.getText(R$styleable.Tooltip_android_text));
        C0(xi4.f(this.z, h, R$styleable.Tooltip_android_textAppearance));
        a0(ColorStateList.valueOf(h.getColor(R$styleable.Tooltip_backgroundTint, vi4.g(iv0.p(vi4.c(this.z, 16842801, t58.class.getCanonicalName()), 229), iv0.p(vi4.c(this.z, R$attr.colorOnBackground, t58.class.getCanonicalName()), Token.SET)))));
        k0(ColorStateList.valueOf(vi4.c(this.z, R$attr.colorSurface, t58.class.getCanonicalName())));
        this.E = h.getDimensionPixelSize(R$styleable.Tooltip_android_padding, 0);
        this.F = h.getDimensionPixelSize(R$styleable.Tooltip_android_minWidth, 0);
        this.G = h.getDimensionPixelSize(R$styleable.Tooltip_android_minHeight, 0);
        this.H = h.getDimensionPixelSize(R$styleable.Tooltip_android_layout_margin, 0);
        h.recycle();
    }

    public void A0(float f) {
        this.N = 1.2f;
        this.K = f;
        this.L = f;
        this.O = nj.b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void B0(CharSequence charSequence) {
        if (!TextUtils.equals(this.y, charSequence)) {
            this.y = charSequence;
            this.B.i(true);
            invalidateSelf();
        }
    }

    public void C0(hz7 hz7Var) {
        this.B.h(hz7Var, this.z);
    }

    public final void D0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.J = iArr[0];
        view.getWindowVisibleDisplayFrame(this.D);
    }

    @Override // o.nz7.b
    public void a() {
        invalidateSelf();
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.scale(this.K, this.L, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.N));
        canvas.translate(q0(), (float) (-((this.I * Math.sqrt(2.0d)) - this.I)));
        super.draw(canvas);
        w0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.B.e().getTextSize(), this.G);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.E * 2) + x0(), this.F);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(D().v().s(u0()).m());
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, o.nz7.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final float q0() {
        int i;
        if (((this.D.right - getBounds().right) - this.J) - this.H < 0) {
            i = ((this.D.right - getBounds().right) - this.J) - this.H;
        } else if (((this.D.left - getBounds().left) - this.J) + this.H > 0) {
            i = ((this.D.left - getBounds().left) - this.J) + this.H;
        } else {
            return 0.0f;
        }
        return i;
    }

    public final float s0(Rect rect) {
        return rect.centerY() - r0();
    }

    public final x02 u0() {
        float width = ((float) (getBounds().width() - (this.I * Math.sqrt(2.0d)))) / 2.0f;
        return new wd5(new li4(this.I), Math.min(Math.max(-q0(), -width), width));
    }

    public void v0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.C);
    }

    public final void w0(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Rect bounds = getBounds();
        int s0 = (int) s0(bounds);
        if (this.B.d() != null) {
            this.B.e().drawableState = getState();
            this.B.j(this.z);
            this.B.e().setAlpha((int) (this.O * 255.0f));
        }
        CharSequence charSequence = this.y;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), s0, this.B.e());
    }

    public final float x0() {
        CharSequence charSequence = this.y;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.B.f(charSequence.toString());
    }

    public void z0(View view) {
        if (view == null) {
            return;
        }
        D0(view);
        view.addOnLayoutChangeListener(this.C);
    }
}
