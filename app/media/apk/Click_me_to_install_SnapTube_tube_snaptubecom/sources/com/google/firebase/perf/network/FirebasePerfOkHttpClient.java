package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import o.b98;
import o.di6;
import o.fp4;
import o.gk6;
import o.hk6;
import o.hp3;
import o.ig0;
import o.kg0;
import o.m73;
import o.q35;
import o.r35;
/* loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    public static void a(gk6 gk6Var, q35 q35Var, long j, long j2) {
        di6 Z = gk6Var.Z();
        if (Z == null) {
            return;
        }
        q35Var.F(Z.k().y().toString());
        q35Var.n(Z.h());
        if (Z.a() != null) {
            long contentLength = Z.a().contentLength();
            if (contentLength != -1) {
                q35Var.s(contentLength);
            }
        }
        hk6 a = gk6Var.a();
        if (a != null) {
            long contentLength2 = a.contentLength();
            if (contentLength2 != -1) {
                q35Var.B(contentLength2);
            }
            fp4 contentType = a.contentType();
            if (contentType != null) {
                q35Var.A(contentType.toString());
            }
        }
        q35Var.p(gk6Var.f());
        q35Var.z(j);
        q35Var.D(j2);
        q35Var.b();
    }

    @Keep
    public static void enqueue(ig0 ig0Var, kg0 kg0Var) {
        Timer timer = new Timer();
        ig0Var.d(new hp3(kg0Var, b98.k(), timer, timer.f()));
    }

    @Keep
    public static gk6 execute(ig0 ig0Var) throws IOException {
        q35 c = q35.c(b98.k());
        Timer timer = new Timer();
        long f = timer.f();
        try {
            gk6 execute = ig0Var.execute();
            a(execute, c, f, timer.c());
            return execute;
        } catch (IOException e) {
            di6 request = ig0Var.request();
            if (request != null) {
                m73 k = request.k();
                if (k != null) {
                    c.F(k.y().toString());
                }
                if (request.h() != null) {
                    c.n(request.h());
                }
            }
            c.z(f);
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }
}
