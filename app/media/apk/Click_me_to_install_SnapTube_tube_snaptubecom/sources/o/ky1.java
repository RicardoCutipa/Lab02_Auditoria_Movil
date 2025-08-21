package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes2.dex */
public class ky1 implements ProcessUILifecycleOwner.b {
    public SharedPreferences k;
    public oy1 n;
    public final int b = 0;
    public final int c = 1;
    public final int d = 2;
    public final int e = 3;
    public final int f = 4;
    public final int g = 5;
    public final int h = 6;
    public final int i = 7;
    public final int j = 8;
    public final Object l = new Object();
    public int m = 0;
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public ky1(Context context, oy1 oy1Var) {
        this.k = context.getSharedPreferences("pref.dy.apm_fps", 0);
        this.n = oy1Var;
        ProcessUILifecycleOwner.y.q(this);
    }

    public void a() {
        if (this.m >= 30) {
            c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0108 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:5:0x0005, B:10:0x0015, B:12:0x001b, B:15:0x0039, B:17:0x0051, B:18:0x005c, B:20:0x0068, B:41:0x00db, B:46:0x00e8, B:48:0x0108, B:49:0x0122, B:45:0x00e6, B:23:0x0077, B:26:0x0089, B:29:0x0098, B:32:0x00aa, B:35:0x00b9, B:38:0x00c8, B:39:0x00d1, B:51:0x0124), top: B:55:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(o.jq2 r12) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ky1.b(o.jq2):void");
    }

    public void c() {
        jq2[] jq2VarArr;
        synchronized (this.l) {
            try {
                if (this.a.size() == 0) {
                    return;
                }
                Iterator it2 = this.a.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        for (jq2 jq2Var : (jq2[]) ((Map.Entry) it2.next()).getValue()) {
                            if (jq2Var == null) {
                                if (py1.f()) {
                                    Log.d("DyApm_Fps_TAG", " dy apm report fps is null.");
                                }
                            } else if (TextUtils.isEmpty(jq2Var.b)) {
                                if (py1.f()) {
                                    Log.w("DyApm_Fps_TAG", " dy apm report fps scene is empty.");
                                }
                            } else if (py1.g(jq2Var.b)) {
                                if (py1.f()) {
                                    Log.w("DyApm_Fps_TAG", " dy apm report fps scene is in activity bl, exclude.");
                                }
                            } else {
                                String d = py1.d(jq2Var);
                                if (TextUtils.isEmpty(d)) {
                                    if (py1.f()) {
                                        Log.w("DyApm_Fps_TAG", " dy apm report fps report data is empty.");
                                    }
                                } else {
                                    oy1 oy1Var = this.n;
                                    if (oy1Var != null) {
                                        oy1Var.a(jq2Var, d);
                                    }
                                    if (py1.f()) {
                                        Log.d("DyApm_Fps_TAG", " dy apm report fps data." + jq2Var.b + "_" + jq2Var.p);
                                    }
                                }
                            }
                        }
                    } else {
                        this.a.clear();
                        this.k.edit().clear().apply();
                        this.m = 0;
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
