package com.dywx.dyapm;

import android.content.Context;
import android.util.Log;
import com.dywx.dyapm.DyApmConfig;
import o.jq2;
import o.ky1;
import o.mr3;
import o.oh1;
import o.oy1;
import o.py1;
import o.v52;
/* loaded from: classes2.dex */
public class c extends oh1 {
    public Context b;
    public oy1 c;
    public ky1 d;

    public c(Context context, oy1 oy1Var) {
        super(context);
        this.b = context;
        this.c = oy1Var;
    }

    @Override // o.yx5
    public void b(mr3 mr3Var) {
        if (DyApmConfig.SampleStrategy.TestStrategy == py1.e()) {
            e(mr3Var);
        } else {
            d(mr3Var);
        }
    }

    public final void d(mr3 mr3Var) {
        if ("Trace_FPS".equals(mr3Var.b())) {
            jq2 b = py1.b(mr3Var.a());
            try {
                if (this.d == null) {
                    this.d = new ky1(this.b.getApplicationContext(), this.c);
                }
                this.d.b(b);
                this.d.a();
                if (py1.f()) {
                    Log.d("DyApm_TAG", " dy apm onReport FPS data = " + b.toString());
                }
            } catch (Exception e) {
                if (py1.f()) {
                    Log.e("DyApm_TAG", " dy apm onReport e:" + e.toString());
                }
            }
        } else if ("Trace_EvilMethod".equals(mr3Var.b())) {
            v52 a = py1.a(mr3Var.a());
            this.c.a(a, mr3Var.a().toString());
            if (py1.f()) {
                Log.d("DyApm_TAG", " dy apm onReport Evil data = " + a.toString());
            }
        }
    }

    public final void e(mr3 mr3Var) {
        try {
            String jSONObject = mr3Var.a().toString();
            this.c.b(mr3Var.a().toString());
            if (py1.f()) {
                Log.w("DyApm_TAG", " dy apm onReport test data :" + jSONObject);
            }
        } catch (Exception e) {
            if (py1.f()) {
                Log.e("DyApm_TAG", " dy apm onReport test data e:" + e.toString());
            }
        }
    }
}
