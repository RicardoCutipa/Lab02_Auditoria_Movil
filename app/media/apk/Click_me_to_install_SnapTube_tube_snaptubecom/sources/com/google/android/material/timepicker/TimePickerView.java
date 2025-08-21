package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;
/* loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {
    public final Chip A;
    public final ClockHandView B;
    public final ClockFaceView C;
    public final MaterialButtonToggleGroup D;
    public final View.OnClickListener E;
    public f F;
    public g G;
    public e H;
    public final Chip z;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.G != null) {
                TimePickerView.this.G.f(((Integer) view.getTag(R$id.selection_type)).intValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements MaterialButtonToggleGroup.e {
        public b() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            int i2;
            if (i == R$id.material_clock_period_pm_button) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (TimePickerView.this.F != null && z) {
                TimePickerView.this.F.e(i2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean onDoubleTap = super.onDoubleTap(motionEvent);
            if (TimePickerView.this.H != null) {
                TimePickerView.this.H.a();
            }
            return onDoubleTap;
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector a;

        public d(GestureDetector gestureDetector) {
            this.a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* loaded from: classes2.dex */
    public interface f {
        void e(int i);
    }

    /* loaded from: classes2.dex */
    public interface g {
        void f(int i);
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void A0(String[] strArr, int i) {
        this.C.y0(strArr, i);
    }

    public final void B0() {
        d dVar = new d(new GestureDetector(getContext(), new c()));
        this.z.setOnTouchListener(dVar);
        this.A.setOnTouchListener(dVar);
    }

    public void C0() {
        this.D.setVisibility(0);
    }

    public void D0(int i, int i2, int i3) {
        int i4;
        if (i == 1) {
            i4 = R$id.material_clock_period_pm_button;
        } else {
            i4 = R$id.material_clock_period_am_button;
        }
        this.D.j(i4);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(i3));
        String format2 = String.format(locale, "%02d", Integer.valueOf(i2));
        this.z.setText(format);
        this.A.setText(format2);
    }

    public final void E0() {
        int i;
        if (this.D.getVisibility() == 0) {
            androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
            aVar.p(this);
            if (ViewCompat.getLayoutDirection(this) == 0) {
                i = 2;
            } else {
                i = 1;
            }
            aVar.n(R$id.material_clock_display, i);
            aVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        E0();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            E0();
        }
    }

    public void p0(ClockHandView.d dVar) {
        this.B.b(dVar);
    }

    public void q0(int i) {
        boolean z;
        Chip chip = this.z;
        boolean z2 = false;
        if (i == 12) {
            z = true;
        } else {
            z = false;
        }
        chip.setChecked(z);
        Chip chip2 = this.A;
        if (i == 10) {
            z2 = true;
        }
        chip2.setChecked(z2);
    }

    public void r0(boolean z) {
        this.B.j(z);
    }

    public void s0(float f2, boolean z) {
        this.B.m(f2, z);
    }

    public void t0(androidx.core.view.a aVar) {
        ViewCompat.setAccessibilityDelegate(this.z, aVar);
    }

    public void u0(androidx.core.view.a aVar) {
        ViewCompat.setAccessibilityDelegate(this.A, aVar);
    }

    public void v0(ClockHandView.c cVar) {
        this.B.o(cVar);
    }

    public void w0(e eVar) {
        this.H = eVar;
    }

    public void x0(f fVar) {
        this.F = fVar;
    }

    public void y0(g gVar) {
        this.G = gVar;
    }

    public final void z0() {
        Chip chip = this.z;
        int i = R$id.selection_type;
        chip.setTag(i, 12);
        this.A.setTag(i, 10);
        this.z.setOnClickListener(this.E);
        this.A.setOnClickListener(this.E);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.E = new a();
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        this.C = (ClockFaceView) findViewById(R$id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.D = materialButtonToggleGroup;
        materialButtonToggleGroup.g(new b());
        this.z = (Chip) findViewById(R$id.material_minute_tv);
        this.A = (Chip) findViewById(R$id.material_hour_tv);
        this.B = (ClockHandView) findViewById(R$id.material_clock_hand);
        B0();
        z0();
    }
}
