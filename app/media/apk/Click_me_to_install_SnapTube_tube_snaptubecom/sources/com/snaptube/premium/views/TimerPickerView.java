package com.snaptube.premium.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.premium.R$styleable;
import com.vungle.ads.internal.protos.Sdk;
import o.ew6;
/* loaded from: classes4.dex */
public class TimerPickerView extends View {
    public int A;
    public String[] A0;
    public int B;
    public CharSequence[] B0;
    public int C;
    public CharSequence[] C0;
    public int D;
    public HandlerThread D0;
    public int E;
    public Handler E0;
    public String F;
    public Handler F0;
    public String G;
    public int G0;
    public String H;
    public int H0;
    public String I;
    public int I0;
    public float J;
    public int J0;
    public float K;
    public int K0;
    public float L;
    public float L0;
    public float M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public boolean O0;
    public boolean P;
    public int P0;
    public boolean Q;
    public int Q0;
    public boolean R;
    public int R0;
    public boolean S;
    public float S0;
    public boolean T;
    public float T0;
    public boolean U;
    public float U0;
    public boolean V;
    public int V0;
    public boolean W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public ew6 f0;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f482o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public VelocityTracker v0;
    public int w;
    public Paint w0;
    public int x;
    public Paint x0;
    public int y;
    public TextPaint y0;
    public int z;
    public Paint z0;

    /* loaded from: classes4.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int F;
            int i;
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 == 2) {
                    TimerPickerView.this.R(message.arg1, message.arg2, message.obj);
                    return;
                }
                return;
            }
            int i3 = 0;
            if (!TimerPickerView.this.f0.j()) {
                if (TimerPickerView.this.G0 == 0) {
                    TimerPickerView.this.P(1);
                }
                TimerPickerView.this.E0.sendMessageDelayed(TimerPickerView.this.C(1, 0, 0, message.obj), 32L);
                return;
            }
            if (TimerPickerView.this.W0 == 0) {
                TimerPickerView.this.P(0);
                TimerPickerView timerPickerView = TimerPickerView.this;
                F = timerPickerView.F(timerPickerView.X0);
            } else {
                if (TimerPickerView.this.G0 == 0) {
                    TimerPickerView.this.P(1);
                }
                if (TimerPickerView.this.W0 < (-TimerPickerView.this.R0) / 2) {
                    i = (int) (((TimerPickerView.this.R0 + TimerPickerView.this.W0) * 300.0f) / TimerPickerView.this.R0);
                    TimerPickerView.this.f0.k(0, TimerPickerView.this.X0, 0, TimerPickerView.this.R0 + TimerPickerView.this.W0, i * 3);
                    TimerPickerView timerPickerView2 = TimerPickerView.this;
                    F = timerPickerView2.F(timerPickerView2.X0 + TimerPickerView.this.R0 + TimerPickerView.this.W0);
                } else {
                    i = (int) (((-TimerPickerView.this.W0) * 300.0f) / TimerPickerView.this.R0);
                    TimerPickerView.this.f0.k(0, TimerPickerView.this.X0, 0, TimerPickerView.this.W0, i * 3);
                    TimerPickerView timerPickerView3 = TimerPickerView.this;
                    F = timerPickerView3.F(timerPickerView3.X0 + TimerPickerView.this.W0);
                }
                i3 = i;
                TimerPickerView.this.postInvalidate();
            }
            TimerPickerView timerPickerView4 = TimerPickerView.this;
            Message C = timerPickerView4.C(2, timerPickerView4.C, F, message.obj);
            if (TimerPickerView.this.W) {
                TimerPickerView.this.F0.sendMessageDelayed(C, i3 * 2);
            } else {
                TimerPickerView.this.E0.sendMessageDelayed(C, i3 * 2);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 2) {
                TimerPickerView.this.R(message.arg1, message.arg2, message.obj);
            } else if (i == 3) {
                TimerPickerView.this.requestLayout();
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
    }

    /* loaded from: classes4.dex */
    public interface d {
    }

    /* loaded from: classes4.dex */
    public interface e {
    }

    /* loaded from: classes4.dex */
    public interface f {
    }

    public TimerPickerView(Context context) {
        super(context);
        this.a = -7303024;
        this.b = -695533;
        this.c = -695533;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = -855310;
        this.n = -1776412;
        this.f482o = 3;
        this.p = 0;
        this.q = 0;
        this.r = 3;
        this.s = 0;
        this.t = 0;
        this.u = -1;
        this.v = -1;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 150;
        this.E = 8;
        this.J = 1.0f;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = true;
        this.O = false;
        this.P = true;
        this.Q = false;
        this.R = false;
        this.S = true;
        this.T = false;
        this.U = true;
        this.V = false;
        this.W = true;
        this.w0 = new Paint();
        this.x0 = new Paint();
        this.y0 = new TextPaint();
        this.z0 = new Paint();
        this.G0 = 0;
        this.L0 = 0.0f;
        this.M0 = 0.0f;
        this.N0 = 0.0f;
        this.O0 = false;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        H(context);
    }

    private TextUtils.TruncateAt getEllipsizeType() {
        String str = this.G;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 0;
                    break;
                }
                break;
            case 100571:
                if (str.equals(TtmlNode.END)) {
                    c2 = 1;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return TextUtils.TruncateAt.MIDDLE;
            case 1:
                return TextUtils.TruncateAt.END;
            case 2:
                return TextUtils.TruncateAt.START;
            default:
                throw new IllegalArgumentException("Illegal text ellipsize type.");
        }
    }

    public final int A(CharSequence[] charSequenceArr, Paint paint) {
        if (charSequenceArr == null) {
            return 0;
        }
        int i = 0;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence != null) {
                i = Math.max(E(charSequence, paint), i);
            }
        }
        return i;
    }

    public final Message B(int i) {
        return C(i, 0, 0, null);
    }

    public final Message C(int i, int i2, int i3, Object obj) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.arg1 = i2;
        obtain.arg2 = i3;
        obtain.obj = obj;
        return obtain;
    }

    public final float D(Paint.FontMetrics fontMetrics) {
        if (fontMetrics == null) {
            return 0.0f;
        }
        return Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
    }

    public final int E(CharSequence charSequence, Paint paint) {
        if (!TextUtils.isEmpty(charSequence)) {
            return (int) (paint.measureText(charSequence.toString()) + 0.5f);
        }
        return 0;
    }

    public final int F(int i) {
        int i2 = this.R0;
        boolean z = false;
        if (i2 == 0) {
            return 0;
        }
        int i3 = (i / i2) + (this.r / 2);
        int oneRecycleSize = getOneRecycleSize();
        if (this.P && this.S) {
            z = true;
        }
        int z2 = z(i3, oneRecycleSize, z);
        if (z2 >= 0 && z2 < getOneRecycleSize()) {
            return z2 + this.u;
        }
        throw new IllegalArgumentException("getWillPickIndexByGlobalY illegal index : " + z2 + " getOneRecycleSize() : " + getOneRecycleSize() + " mWrapSelectorWheel : " + this.P);
    }

    public final void G() {
        if (this.A0 == null) {
            this.A0 = r0;
            String[] strArr = {MBridgeConstans.ENDCARD_URL_TYPE_PL};
        }
    }

    public final void H(Context context) {
        this.f0 = ew6.c(context);
        this.D = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.E = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.d == 0) {
            this.d = U(context, 14.0f);
        }
        if (this.e == 0) {
            this.e = U(context, 16.0f);
        }
        if (this.f == 0) {
            this.f = U(context, 14.0f);
        }
        if (this.i == 0) {
            this.i = s(context, 8.0f);
        }
        if (this.j == 0) {
            this.j = s(context, 8.0f);
        }
        this.w0.setColor(this.n);
        this.w0.setAntiAlias(true);
        this.x0.setColor(this.m);
        this.x0.setAntiAlias(true);
        this.y0.setColor(this.a);
        this.y0.setAntiAlias(true);
        TextPaint textPaint = this.y0;
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        this.z0.setColor(this.c);
        this.z0.setAntiAlias(true);
        this.z0.setTextAlign(align);
        this.z0.setTextSize(this.f);
        int i = this.r;
        if (i % 2 == 0) {
            this.r = i + 1;
        }
        if (this.u == -1 || this.v == -1) {
            f0();
        }
        J();
    }

    public final void I(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TimerPickerView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 18) {
                this.r = obtainStyledAttributes.getInt(index, 3);
            } else if (index == 3) {
                this.n = obtainStyledAttributes.getColor(index, -1776412);
            } else if (index == 13) {
                this.m = obtainStyledAttributes.getColor(index, -855310);
            } else if (index == 6) {
                this.f482o = obtainStyledAttributes.getDimensionPixelSize(index, 3);
            } else if (index == 5) {
                this.p = obtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == 4) {
                this.q = obtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == 21) {
                this.A0 = q(obtainStyledAttributes.getTextArray(index));
            } else if (index == 23) {
                this.a = obtainStyledAttributes.getColor(index, -7303024);
            } else if (index == 24) {
                this.b = obtainStyledAttributes.getColor(index, -695533);
            } else if (index == 22) {
                this.c = obtainStyledAttributes.getColor(index, -695533);
            } else if (index == 27) {
                this.d = obtainStyledAttributes.getDimensionPixelSize(index, U(context, 14.0f));
            } else if (index == 28) {
                this.e = obtainStyledAttributes.getDimensionPixelSize(index, U(context, 16.0f));
            } else if (index == 26) {
                this.f = obtainStyledAttributes.getDimensionPixelSize(index, U(context, 14.0f));
            } else if (index == 15) {
                this.u = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 14) {
                this.v = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 29) {
                this.P = obtainStyledAttributes.getBoolean(index, true);
            } else if (index == 20) {
                this.N = obtainStyledAttributes.getBoolean(index, true);
            } else if (index == 19) {
                this.O = obtainStyledAttributes.getBoolean(index, false);
            } else if (index == 8) {
                this.F = obtainStyledAttributes.getString(index);
            } else if (index == 0) {
                this.I = obtainStyledAttributes.getString(index);
            } else if (index == 7) {
                this.H = obtainStyledAttributes.getString(index);
            } else if (index == 12) {
                this.i = obtainStyledAttributes.getDimensionPixelSize(index, s(context, 8.0f));
            } else if (index == 11) {
                this.j = obtainStyledAttributes.getDimensionPixelSize(index, s(context, 8.0f));
            } else if (index == 10) {
                this.k = obtainStyledAttributes.getDimensionPixelSize(index, s(context, 2.0f));
            } else if (index == 9) {
                this.l = obtainStyledAttributes.getDimensionPixelSize(index, s(context, 5.0f));
            } else if (index == 1) {
                this.B0 = obtainStyledAttributes.getTextArray(index);
            } else if (index == 2) {
                this.C0 = obtainStyledAttributes.getTextArray(index);
            } else if (index == 17) {
                this.V = obtainStyledAttributes.getBoolean(index, false);
            } else if (index == 16) {
                this.W = obtainStyledAttributes.getBoolean(index, true);
            } else if (index == 25) {
                this.G = obtainStyledAttributes.getString(index);
            } else if (index == 30) {
                this.U = obtainStyledAttributes.getBoolean(index, true);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void J() {
        HandlerThread handlerThread = new HandlerThread("HandlerThread-For-Refreshing");
        this.D0 = handlerThread;
        handlerThread.start();
        this.E0 = new a(this.D0.getLooper());
        this.F0 = new b();
    }

    public final void K() {
        r(getPickedIndexRelativeToRaw() - this.u, false);
        this.P = false;
        postInvalidate();
    }

    public final boolean L(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        return str.equals(str2);
    }

    public final int M(int i) {
        if (this.P && this.S) {
            return i;
        }
        int i2 = this.K0;
        if (i < i2 || i > (i2 = this.J0)) {
            return i2;
        }
        return i;
    }

    public final int N(int i) {
        int mode = View.MeasureSpec.getMode(i);
        this.Z0 = mode;
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom() + (this.r * (this.z + (this.k * 2)));
            if (mode == Integer.MIN_VALUE) {
                return Math.min(paddingTop, size);
            }
            return paddingTop;
        }
        return size;
    }

    public final int O(int i) {
        int i2;
        int mode = View.MeasureSpec.getMode(i);
        this.Y0 = mode;
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int i3 = 0;
            if (Math.max(this.g, this.h) == 0) {
                i2 = 0;
            } else {
                i2 = this.j;
            }
            if (Math.max(this.g, this.h) != 0) {
                i3 = this.i;
            }
            int paddingLeft = getPaddingLeft() + getPaddingRight() + Math.max(this.A, Math.max(this.y, this.B) + ((i3 + Math.max(this.g, this.h) + i2 + (this.l * 2)) * 2));
            if (mode == Integer.MIN_VALUE) {
                return Math.min(paddingLeft, size);
            }
            return paddingLeft;
        }
        return size;
    }

    public final void P(int i) {
        if (this.G0 == i) {
            return;
        }
        this.G0 = i;
    }

    public final void Q() {
        VelocityTracker velocityTracker = this.v0;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.v0.recycle();
            this.v0 = null;
        }
    }

    public final void R(int i, int i2, Object obj) {
        P(0);
        if (i != i2 && obj != null && (obj instanceof Boolean)) {
            ((Boolean) obj).booleanValue();
        }
        this.C = i2;
        if (this.T) {
            this.T = false;
            K();
        }
    }

    public final void S(int i) {
        T(i, true);
    }

    public final void T(int i, boolean z) {
        int pickedIndexRelativeToRaw;
        int pickedIndexRelativeToRaw2;
        int i2;
        int i3;
        int i4;
        if ((!this.P || !this.S) && ((pickedIndexRelativeToRaw2 = (pickedIndexRelativeToRaw = getPickedIndexRelativeToRaw()) + i) > (i2 = this.v) || pickedIndexRelativeToRaw2 < (i2 = this.u))) {
            i = i2 - pickedIndexRelativeToRaw;
        }
        int i5 = this.W0;
        int i6 = this.R0;
        if (i5 < (-i6) / 2) {
            int i7 = i6 + i5;
            int i8 = (int) (((i5 + i6) * 300.0f) / i6);
            if (i < 0) {
                i4 = (-i8) - (i * 300);
            } else {
                i4 = i8 + (i * 300);
            }
            i3 = i4;
            i5 = i7;
        } else {
            int i9 = (int) (((-i5) * 300.0f) / i6);
            if (i < 0) {
                i3 = i9 - (i * 300);
            } else {
                i3 = i9 + (i * 300);
            }
        }
        int i10 = i5 + (i * i6);
        if (i3 < 300) {
            i3 = 300;
        }
        if (i3 > 600) {
            i3 = Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
        }
        this.f0.k(0, this.X0, 0, i10, i3);
        if (z) {
            this.E0.sendMessageDelayed(B(1), i3 / 4);
        } else {
            this.E0.sendMessageDelayed(C(1, 0, 0, new Boolean(z)), i3 / 4);
        }
        postInvalidate();
    }

    public final int U(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public final void V() {
        Handler handler = this.E0;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    public void W() {
        ew6 ew6Var = this.f0;
        if (ew6Var != null && !ew6Var.j()) {
            ew6 ew6Var2 = this.f0;
            ew6Var2.k(0, ew6Var2.g(), 0, 0, 1);
            this.f0.a();
            postInvalidate();
        }
    }

    public final void X(String[] strArr) {
        this.A0 = strArr;
        g0();
    }

    public final void Y() {
        int i = this.r;
        int i2 = i / 2;
        this.s = i2;
        int i3 = i2 + 1;
        this.t = i3;
        int i4 = this.Q0;
        this.S0 = (i2 * i4) / i;
        this.T0 = (i3 * i4) / i;
    }

    public final void Z() {
        int i = this.d;
        int i2 = this.R0;
        if (i > i2) {
            this.d = i2;
        }
        if (this.e > i2) {
            this.e = i2;
        }
        Paint paint = this.z0;
        if (paint != null) {
            paint.setTextSize(this.f);
            this.M = D(this.z0.getFontMetrics());
            this.g = E(this.F, this.z0);
            TextPaint textPaint = this.y0;
            if (textPaint != null) {
                textPaint.setTextSize(this.e);
                this.L = D(this.y0.getFontMetrics());
                this.y0.setTextSize(this.d);
                this.K = D(this.y0.getFontMetrics());
                return;
            }
            throw new IllegalArgumentException("mPaintText should not be null.");
        }
        throw new IllegalArgumentException("mPaintHint should not be null.");
    }

    public final void a0() {
        float textSize = this.y0.getTextSize();
        this.y0.setTextSize(this.e);
        this.z = (int) ((this.y0.getFontMetrics().bottom - this.y0.getFontMetrics().top) + 0.5d);
        this.y0.setTextSize(textSize);
    }

    public final void b0(boolean z) {
        c0();
        a0();
        if (z) {
            if (this.Y0 == Integer.MIN_VALUE || this.Z0 == Integer.MIN_VALUE) {
                this.F0.sendEmptyMessage(3);
            }
        }
    }

    public final void c0() {
        float textSize = this.y0.getTextSize();
        this.y0.setTextSize(this.e);
        this.y = A(this.A0, this.y0);
        this.A = A(this.B0, this.y0);
        this.B = A(this.C0, this.y0);
        this.y0.setTextSize(this.f);
        this.h = E(this.I, this.y0);
        this.y0.setTextSize(textSize);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.R0 != 0 && this.f0.b()) {
            this.X0 = this.f0.g();
            n();
            postInvalidate();
        }
    }

    public final void d0() {
        this.J0 = 0;
        this.K0 = (-this.r) * this.R0;
        if (this.A0 != null) {
            int oneRecycleSize = getOneRecycleSize();
            int i = this.r;
            int i2 = this.R0;
            this.J0 = ((oneRecycleSize - (i / 2)) - 1) * i2;
            this.K0 = (-(i / 2)) * i2;
        }
    }

    public final void e0() {
        G();
        g0();
        this.u = 0;
        this.v = this.A0.length - 1;
    }

    public final void f0() {
        G();
        g0();
        if (this.u == -1) {
            this.u = 0;
        }
        if (this.v == -1) {
            this.v = this.A0.length - 1;
        }
        setMinAndMaxShowIndex(this.u, this.v, false);
    }

    public final void g0() {
        boolean z;
        if (this.A0.length <= this.r) {
            z = false;
        } else {
            z = true;
        }
        this.S = z;
    }

    public String getContentByCurrValue() {
        return this.A0[getValue() - this.w];
    }

    public String[] getDisplayedValues() {
        return this.A0;
    }

    public int getMaxValue() {
        return this.x;
    }

    public int getMinValue() {
        return this.w;
    }

    public int getOneRecycleSize() {
        return (this.v - this.u) + 1;
    }

    public int getPickedIndexRelativeToRaw() {
        int i = this.W0;
        if (i != 0) {
            int i2 = this.R0;
            if (i < (-i2) / 2) {
                return F(this.X0 + i2 + i);
            }
            return F(this.X0 + i);
        }
        return F(this.X0);
    }

    public int getRawContentSize() {
        String[] strArr = this.A0;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public int getValue() {
        return getPickedIndexRelativeToRaw() + this.w;
    }

    public boolean getWrapSelectorWheel() {
        return this.P;
    }

    public boolean getWrapSelectorWheelAbsolutely() {
        if (this.P && this.S) {
            return true;
        }
        return false;
    }

    public final void n() {
        int floor = (int) Math.floor(this.X0 / this.R0);
        this.V0 = floor;
        this.W0 = -(this.X0 - (floor * this.R0));
    }

    public final void o(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        for (int i = 0; i < this.r; i++) {
            int i2 = this.R0;
            if (i2 * i <= y && y < i2 * (i + 1)) {
                p(i);
                return;
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = this.D0;
        if (handlerThread == null || !handlerThread.isAlive()) {
            J();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D0.quit();
        if (this.R0 == 0) {
            return;
        }
        if (!this.f0.j()) {
            this.f0.a();
            this.X0 = this.f0.g();
            n();
            int i = this.W0;
            if (i != 0) {
                int i2 = this.R0;
                if (i < (-i2) / 2) {
                    this.X0 = this.X0 + i2 + i;
                } else {
                    this.X0 += i;
                }
                n();
            }
            P(0);
        }
        this.C = F(this.X0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        w(canvas);
        v(canvas);
        t(canvas);
        u(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b0(false);
        setMeasuredDimension(O(i), N(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        this.P0 = i;
        this.Q0 = i2;
        this.R0 = i2 / this.r;
        this.U0 = ((i + getPaddingLeft()) - getPaddingRight()) / 2.0f;
        boolean z = false;
        if (getOneRecycleSize() > 1) {
            if (this.R) {
                i5 = getValue() - this.w;
            } else if (this.Q) {
                i5 = this.V0 + ((this.r - 1) / 2);
            }
            if (this.P && this.S) {
                z = true;
            }
            r(i5, z);
            Z();
            d0();
            Y();
            this.R = true;
        }
        i5 = 0;
        if (this.P) {
            z = true;
        }
        r(i5, z);
        Z();
        d0();
        Y();
        this.R = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r1 < r3) goto L23;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.views.TimerPickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(int i) {
        int i2;
        if (i >= 0 && i < (i2 = this.r)) {
            S(i - (i2 / 2));
        }
    }

    public final String[] q(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            return null;
        }
        String[] strArr = new String[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            strArr[i] = charSequenceArr[i].toString();
        }
        return strArr;
    }

    public final void r(int i, boolean z) {
        int i2 = i - ((this.r - 1) / 2);
        this.V0 = i2;
        int z2 = z(i2, getOneRecycleSize(), z);
        this.V0 = z2;
        int i3 = this.R0;
        if (i3 == 0) {
            this.Q = true;
            return;
        }
        this.X0 = i3 * z2;
        int i4 = z2 + (this.r / 2);
        this.H0 = i4;
        int oneRecycleSize = i4 % getOneRecycleSize();
        this.H0 = oneRecycleSize;
        if (oneRecycleSize < 0) {
            this.H0 = oneRecycleSize + getOneRecycleSize();
        }
        this.I0 = this.H0;
        n();
    }

    public final int s(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setContentTextTypeface(Typeface typeface) {
        this.y0.setTypeface(typeface);
    }

    public void setDisplayedValues(String[] strArr, boolean z) {
        setDisplayedValuesAndPickedIndex(strArr, 0, z);
    }

    public void setDisplayedValuesAndPickedIndex(String[] strArr, int i, boolean z) {
        boolean z2;
        W();
        if (strArr != null) {
            if (i >= 0) {
                X(strArr);
                b0(true);
                d0();
                e0();
                this.C = this.u + i;
                if (this.P && this.S) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r(i, z2);
                if (z) {
                    this.E0.sendMessageDelayed(B(1), 0L);
                    postInvalidate();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("pickedIndex should not be negative, now pickedIndex is " + i);
        }
        throw new IllegalArgumentException("newDisplayedValues should not be null.");
    }

    public void setDividerColor(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        this.w0.setColor(i);
        postInvalidate();
    }

    public void setFriction(float f2) {
        if (f2 > 0.0f) {
            ViewConfiguration.get(getContext());
            this.J = ViewConfiguration.getScrollFriction() / f2;
            return;
        }
        throw new IllegalArgumentException("you should set a a positive float friction, now friction is " + f2);
    }

    public void setHintText(String str) {
        if (L(this.F, str)) {
            return;
        }
        this.F = str;
        this.M = D(this.z0.getFontMetrics());
        this.g = E(this.F, this.z0);
        this.F0.sendEmptyMessage(3);
    }

    public void setHintTextColor(int i) {
        if (this.c == i) {
            return;
        }
        this.c = i;
        this.z0.setColor(i);
        postInvalidate();
    }

    public void setHintTextTypeface(Typeface typeface) {
        this.z0.setTypeface(typeface);
    }

    public void setMaxValue(int i) {
        this.x = i;
        int i2 = i - this.w;
        int i3 = this.u;
        int i4 = i2 + i3;
        this.v = i4;
        setMinAndMaxShowIndex(i3, i4);
        d0();
    }

    public void setMinAndMaxShowIndex(int i, int i2) {
        setMinAndMaxShowIndex(i, i2, true);
    }

    public void setMinValue(int i) {
        this.w = i;
        this.u = 0;
        d0();
    }

    public void setNormalTextColor(int i) {
        if (this.a == i) {
            return;
        }
        this.a = i;
        postInvalidate();
    }

    public void setOnScrollListener(c cVar) {
    }

    public void setOnValueChangeListenerInScrolling(e eVar) {
    }

    public void setOnValueChangedListener(d dVar) {
    }

    public void setOnValueChangedListenerRelativeToRaw(f fVar) {
    }

    public void setPickedIndexRelativeToMin(int i) {
        boolean z;
        if (i >= 0 && i < getOneRecycleSize()) {
            this.C = this.u + i;
            if (this.P && this.S) {
                z = true;
            } else {
                z = false;
            }
            r(i, z);
            postInvalidate();
        }
    }

    public void setPickedIndexRelativeToRaw(int i) {
        boolean z;
        int i2 = this.u;
        if (i2 > -1 && i2 <= i && i <= this.v) {
            this.C = i;
            int i3 = i - i2;
            if (this.P && this.S) {
                z = true;
            } else {
                z = false;
            }
            r(i3, z);
            postInvalidate();
        }
    }

    public void setSelectedTextColor(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        postInvalidate();
    }

    public void setValue(int i) {
        int i2 = this.w;
        if (i >= i2 && i <= this.x) {
            setPickedIndexRelativeToRaw(i - i2);
        }
    }

    public void setWrapSelectorWheel(boolean z) {
        if (this.P != z) {
            if (!z) {
                if (this.G0 == 0) {
                    K();
                    return;
                } else {
                    this.T = true;
                    return;
                }
            }
            this.P = z;
            g0();
            postInvalidate();
        }
    }

    public final void t(Canvas canvas) {
        boolean z;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        float f5 = 0.0f;
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            if (i3 < this.r + 1) {
                float f6 = this.W0 + (this.R0 * i3);
                int i4 = this.V0 + i3;
                int oneRecycleSize = getOneRecycleSize();
                if (this.P && this.S) {
                    z = true;
                } else {
                    z = false;
                }
                int z3 = z(i4, oneRecycleSize, z);
                int i5 = this.r;
                if (i3 == i5 / 2) {
                    f4 = (this.W0 + i2) / this.R0;
                    i = x(f4, this.a, this.b);
                    f2 = y(f4, this.d, this.e);
                    f3 = y(f4, this.K, this.L);
                } else if (i3 == (i5 / 2) + 1) {
                    float f7 = 1.0f - f5;
                    int x = x(f7, this.a, this.b);
                    float y = y(f7, this.d, this.e);
                    float y2 = y(f7, this.K, this.L);
                    f4 = f5;
                    i = x;
                    f2 = y;
                    f3 = y2;
                } else {
                    int i6 = this.a;
                    f2 = this.d;
                    f3 = this.K;
                    f4 = f5;
                    i = i6;
                }
                this.y0.setColor(i);
                this.y0.setTextSize(f2);
                TextPaint textPaint = this.y0;
                boolean z4 = this.U;
                if (i3 != this.r / 2) {
                    z2 = false;
                }
                textPaint.setFakeBoldText(z2 & z4);
                if (z3 >= 0 && z3 < getOneRecycleSize()) {
                    CharSequence charSequence = this.A0[z3 + this.u];
                    if (this.G != null) {
                        charSequence = TextUtils.ellipsize(charSequence, this.y0, getWidth() - (this.l * 2), getEllipsizeType());
                    }
                    canvas.drawText(charSequence.toString(), this.U0, f6 + (this.R0 / 2) + f3, this.y0);
                } else if (!TextUtils.isEmpty(this.H)) {
                    canvas.drawText(this.H, this.U0, f6 + (this.R0 / 2) + f3, this.y0);
                }
                i3++;
                f5 = f4;
            } else {
                return;
            }
        }
    }

    public final void u(Canvas canvas) {
        if (TextUtils.isEmpty(this.F)) {
            return;
        }
        canvas.drawText(this.F, this.U0 + ((this.y + this.g) / 2) + this.i, ((this.S0 + this.T0) / 2.0f) + this.M, this.z0);
    }

    public final void v(Canvas canvas) {
        if (this.O) {
            canvas.drawLine(getPaddingLeft(), getPaddingTop() + this.p, getPaddingLeft() + this.f482o, (this.Q0 - getPaddingBottom()) - this.q, this.w0);
            canvas.drawLine((this.P0 - getPaddingRight()) - this.f482o, getPaddingTop() + this.p, this.P0 - getPaddingRight(), (this.Q0 - getPaddingBottom()) - this.q, this.w0);
        }
    }

    public final void w(Canvas canvas) {
        if (this.N) {
            canvas.drawRect(new RectF(getPaddingLeft(), this.S0, this.P0 - getPaddingRight(), this.T0), this.x0);
        }
    }

    public final int x(float f2, int i, int i2) {
        int i3 = (i & ViewCompat.MEASURED_STATE_MASK) >>> 24;
        int i4 = (i & 16711680) >>> 16;
        int i5 = (i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        int i6 = i & 255;
        return ((int) (i6 + (((i2 & 255) - i6) * f2))) | (((int) (i3 + (((((-16777216) & i2) >>> 24) - i3) * f2))) << 24) | (((int) (i4 + ((((16711680 & i2) >>> 16) - i4) * f2))) << 16) | (((int) (i5 + ((((65280 & i2) >>> 8) - i5) * f2))) << 8);
    }

    public final float y(float f2, float f3, float f4) {
        return f3 + ((f4 - f3) * f2);
    }

    public final int z(int i, int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        if (z) {
            int i3 = i % i2;
            if (i3 < 0) {
                return i3 + i2;
            }
            return i3;
        }
        return i;
    }

    public void setDisplayedValues(String[] strArr) {
        V();
        W();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        boolean z = true;
        if ((this.x - this.w) + 1 <= strArr.length) {
            X(strArr);
            b0(true);
            this.C = this.u;
            r(0, (this.P && this.S) ? false : false);
            postInvalidate();
            this.F0.sendEmptyMessage(3);
            return;
        }
        throw new IllegalArgumentException("mMaxValue - mMinValue + 1 should not be greater than mDisplayedValues.length, now ((mMaxValue - mMinValue + 1) is " + ((this.x - this.w) + 1) + " newDisplayedValues.length is " + strArr.length + ", you need to set MaxValue and MinValue before setDisplayedValues(String[])");
    }

    public void setMinAndMaxShowIndex(int i, int i2, boolean z) {
        this.u = i;
        this.v = i2;
        if (z) {
            this.C = i;
            r(0, this.P && this.S);
            postInvalidate();
        }
    }

    public TimerPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -7303024;
        this.b = -695533;
        this.c = -695533;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = -855310;
        this.n = -1776412;
        this.f482o = 3;
        this.p = 0;
        this.q = 0;
        this.r = 3;
        this.s = 0;
        this.t = 0;
        this.u = -1;
        this.v = -1;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 150;
        this.E = 8;
        this.J = 1.0f;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = true;
        this.O = false;
        this.P = true;
        this.Q = false;
        this.R = false;
        this.S = true;
        this.T = false;
        this.U = true;
        this.V = false;
        this.W = true;
        this.w0 = new Paint();
        this.x0 = new Paint();
        this.y0 = new TextPaint();
        this.z0 = new Paint();
        this.G0 = 0;
        this.L0 = 0.0f;
        this.M0 = 0.0f;
        this.N0 = 0.0f;
        this.O0 = false;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        I(context, attributeSet);
        H(context);
    }

    public TimerPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -7303024;
        this.b = -695533;
        this.c = -695533;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = -855310;
        this.n = -1776412;
        this.f482o = 3;
        this.p = 0;
        this.q = 0;
        this.r = 3;
        this.s = 0;
        this.t = 0;
        this.u = -1;
        this.v = -1;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 150;
        this.E = 8;
        this.J = 1.0f;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = true;
        this.O = false;
        this.P = true;
        this.Q = false;
        this.R = false;
        this.S = true;
        this.T = false;
        this.U = true;
        this.V = false;
        this.W = true;
        this.w0 = new Paint();
        this.x0 = new Paint();
        this.y0 = new TextPaint();
        this.z0 = new Paint();
        this.G0 = 0;
        this.L0 = 0.0f;
        this.M0 = 0.0f;
        this.N0 = 0.0f;
        this.O0 = false;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        I(context, attributeSet);
        H(context);
    }
}
