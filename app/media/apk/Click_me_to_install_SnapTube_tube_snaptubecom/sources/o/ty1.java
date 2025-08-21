package o;

import android.app.Application;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.tencent.matrix.AppActiveMatrixDelegate;
import com.tencent.matrix.util.DeviceUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ty1 extends sw5 {
    public Handler e = gj4.a();
    public Runnable f;
    public volatile HashMap g;
    public volatile String h;
    public long i;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ty1 ty1Var = ty1.this;
                ty1Var.g = iq4.b(ty1Var.a());
                ty1 ty1Var2 = ty1.this;
                ty1Var2.h = iq4.a(DeviceUtil.d(ty1Var2.a()));
                if (py1.f()) {
                    hj4.a("DyMemoryPlugin", "onCheckInterval running mem = " + ty1.this.g.toString() + ", deviceMemFree = " + ty1.this.h, new Object[0]);
                }
                ty1.this.o();
                ty1.this.e.postDelayed(this, ty1.this.i);
            } catch (Throwable th) {
                hj4.b("DyMemoryPlugin", "check running mem e = " + th.toString(), new Object[0]);
            }
        }
    }

    public ty1(int i) {
        long j = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.i = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.i = i > 0 ? i : j;
    }

    @Override // o.sw5
    public void c(Application application, yx5 yx5Var) {
        super.c(application, yx5Var);
    }

    @Override // o.sw5
    public void g() {
        super.g();
        a aVar = new a();
        this.f = aVar;
        this.e.post(aVar);
    }

    public final void o() {
        Integer num;
        try {
            if (py1.h()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scene", AppActiveMatrixDelegate.INSTANCE.getVisibleScene());
                if (this.g != null && (num = (Integer) this.g.get("mem_totalPss")) != null && num.intValue() != 0) {
                    for (Map.Entry entry : this.g.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
                String a2 = iq4.a(DeviceUtil.f(a()));
                if (!TextUtils.isEmpty(a2)) {
                    jSONObject.put("mem", a2);
                }
                if (!TextUtils.isEmpty(this.h)) {
                    jSONObject.put("mem_free", this.h);
                }
                String name = DeviceUtil.c(a()).name();
                if (!TextUtils.isEmpty(name)) {
                    jSONObject.put("machine", name);
                }
                mr3 mr3Var = new mr3();
                mr3Var.f("Trace_Memory");
                mr3Var.d(jSONObject);
                f(mr3Var);
            }
        } catch (Throwable th) {
            if (py1.f()) {
                hj4.b("DyMemoryPlugin", "check running mem e = " + th.toString(), new Object[0]);
            }
        }
    }

    public String p() {
        return this.h;
    }

    public HashMap q() {
        return this.g;
    }
}
