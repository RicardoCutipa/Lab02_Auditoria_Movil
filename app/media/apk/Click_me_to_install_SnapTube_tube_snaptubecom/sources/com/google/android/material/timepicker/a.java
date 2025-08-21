package com.google.android.material.timepicker;

import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import com.google.android.material.R$string;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import o.g38;
import o.ys0;
/* loaded from: classes2.dex */
public class a implements ClockHandView.d, TimePickerView.g, TimePickerView.f, ClockHandView.c, g38 {
    public static final String[] f = {"12", "1", MBridgeConstans.API_REUQEST_CATEGORY_APP, "3", "4", CampaignEx.CLICKMODE_ON, "6", "7", "8", DbParams.GZIP_DATA_ENCRYPT, "10", "11"};
    public static final String[] g = {"00", MBridgeConstans.API_REUQEST_CATEGORY_APP, "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};
    public static final String[] h = {"00", CampaignEx.CLICKMODE_ON, "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
    public TimePickerView a;
    public TimeModel b;
    public float c;
    public float d;
    public boolean e = false;

    public a(TimePickerView timePickerView, TimeModel timeModel) {
        this.a = timePickerView;
        this.b = timeModel;
        j();
    }

    @Override // o.g38
    public void a() {
        this.a.setVisibility(0);
    }

    @Override // o.g38
    public void b() {
        this.a.setVisibility(8);
    }

    @Override // o.g38
    public void c() {
        this.d = this.b.c() * h();
        TimeModel timeModel = this.b;
        this.c = timeModel.e * 6;
        l(timeModel.f, false);
        m();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void d(float f2, boolean z) {
        this.e = true;
        TimeModel timeModel = this.b;
        int i = timeModel.e;
        int i2 = timeModel.d;
        if (timeModel.f == 10) {
            this.a.s0(this.d, false);
            if (!((AccessibilityManager) ContextCompat.getSystemService(this.a.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                l(12, true);
            }
        } else {
            int round = Math.round(f2);
            if (!z) {
                this.b.i(((round + 15) / 30) * 5);
                this.c = this.b.e * 6;
            }
            this.a.s0(this.c, z);
        }
        this.e = false;
        m();
        k(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void e(int i) {
        this.b.j(i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.g
    public void f(int i) {
        l(i, true);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.d
    public void g(float f2, boolean z) {
        if (this.e) {
            return;
        }
        TimeModel timeModel = this.b;
        int i = timeModel.d;
        int i2 = timeModel.e;
        int round = Math.round(f2);
        TimeModel timeModel2 = this.b;
        if (timeModel2.f == 12) {
            timeModel2.i((round + 3) / 6);
            this.c = (float) Math.floor(this.b.e * 6);
        } else {
            this.b.h((round + (h() / 2)) / h());
            this.d = this.b.c() * h();
        }
        if (!z) {
            m();
            k(i, i2);
        }
    }

    public final int h() {
        if (this.b.c == 1) {
            return 15;
        }
        return 30;
    }

    public final String[] i() {
        if (this.b.c == 1) {
            return g;
        }
        return f;
    }

    public void j() {
        if (this.b.c == 0) {
            this.a.C0();
        }
        this.a.p0(this);
        this.a.y0(this);
        this.a.x0(this);
        this.a.v0(this);
        n();
        c();
    }

    public final void k(int i, int i2) {
        TimeModel timeModel = this.b;
        if (timeModel.e != i2 || timeModel.d != i) {
            this.a.performHapticFeedback(4);
        }
    }

    public void l(int i, boolean z) {
        boolean z2;
        String[] i2;
        int i3;
        float f2;
        if (i == 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.r0(z2);
        this.b.f = i;
        TimePickerView timePickerView = this.a;
        if (z2) {
            i2 = h;
        } else {
            i2 = i();
        }
        if (z2) {
            i3 = R$string.material_minute_suffix;
        } else {
            i3 = R$string.material_hour_suffix;
        }
        timePickerView.A0(i2, i3);
        TimePickerView timePickerView2 = this.a;
        if (z2) {
            f2 = this.c;
        } else {
            f2 = this.d;
        }
        timePickerView2.s0(f2, z);
        this.a.q0(i);
        this.a.u0(new ys0(this.a.getContext(), R$string.material_hour_selection));
        this.a.t0(new ys0(this.a.getContext(), R$string.material_minute_selection));
    }

    public final void m() {
        TimePickerView timePickerView = this.a;
        TimeModel timeModel = this.b;
        timePickerView.D0(timeModel.g, timeModel.c(), this.b.e);
    }

    public final void n() {
        o(f, "%d");
        o(g, "%d");
        o(h, "%02d");
    }

    public final void o(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = TimeModel.b(this.a.getResources(), strArr[i], str);
        }
    }
}
