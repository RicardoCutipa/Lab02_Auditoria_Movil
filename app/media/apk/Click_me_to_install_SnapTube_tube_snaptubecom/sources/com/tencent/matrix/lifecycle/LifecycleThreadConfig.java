package com.tencent.matrix.lifecycle;

import o.cr3;
import o.dd8;
import o.hj4;
import o.jv2;
import o.lv2;
import o.nf1;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LifecycleThreadConfig {
    public final int a;
    public final long b;
    public final jv2 c;
    public final lv2 d;

    public LifecycleThreadConfig() {
        this(0, 0L, null, null, 15, null);
    }

    public final jv2 a() {
        return this.c;
    }

    public final lv2 b() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LifecycleThreadConfig) {
                LifecycleThreadConfig lifecycleThreadConfig = (LifecycleThreadConfig) obj;
                return this.a == lifecycleThreadConfig.a && this.b == lifecycleThreadConfig.b && cr3.a(this.c, lifecycleThreadConfig.c) && cr3.a(this.d, lifecycleThreadConfig.d);
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.b;
        int i = ((this.a * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        jv2 jv2Var = this.c;
        int hashCode = (i + (jv2Var != null ? jv2Var.hashCode() : 0)) * 31;
        lv2 lv2Var = this.d;
        return hashCode + (lv2Var != null ? lv2Var.hashCode() : 0);
    }

    public String toString() {
        return "LifecycleThreadConfig(maxPoolSize=" + this.a + ", keepAliveSeconds=" + this.b + ", onHeavyTaskDetected=" + this.c + ", onWorkerBlocked=" + this.d + ")";
    }

    public LifecycleThreadConfig(int i, long j, jv2 jv2Var, lv2 lv2Var) {
        cr3.f(jv2Var, "onHeavyTaskDetected");
        cr3.f(lv2Var, "onWorkerBlocked");
        this.a = i;
        this.b = j;
        this.c = jv2Var;
        this.d = lv2Var;
    }

    public /* synthetic */ LifecycleThreadConfig(int i, long j, jv2 jv2Var, lv2 lv2Var, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? 30L : j, (i2 & 4) != 0 ? new jv2() { // from class: com.tencent.matrix.lifecycle.LifecycleThreadConfig.1
            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, ((Number) obj2).longValue());
                return dd8.a;
            }

            public final void invoke(@NotNull String str, long j2) {
                cr3.f(str, "task");
                hj4.b("Matrix.Lifecycle.Thread", "heavy task(cost " + j2 + "ms):" + str, new Object[0]);
            }
        } : jv2Var, (i2 & 8) != 0 ? new lv2() { // from class: com.tencent.matrix.lifecycle.LifecycleThreadConfig.2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (String) obj2, ((Number) obj3).longValue());
                return dd8.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2, long j2) {
                cr3.f(str, "thread");
                cr3.f(str2, "stacktrace");
                hj4.b("Matrix.Lifecycle.Thread", "thread: " + str + ", cost: " + j2 + ", " + str2, new Object[0]);
            }
        } : lv2Var);
    }
}
