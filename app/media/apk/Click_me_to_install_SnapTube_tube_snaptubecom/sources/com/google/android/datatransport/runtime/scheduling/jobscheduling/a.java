package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;
import o.xt0;
/* loaded from: classes2.dex */
public final class a extends SchedulerConfig {
    public final xt0 a;
    public final Map b;

    public a(xt0 xt0Var, Map map) {
        if (xt0Var != null) {
            this.a = xt0Var;
            if (map != null) {
                this.b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public xt0 d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        if (this.a.equals(schedulerConfig.d()) && this.b.equals(schedulerConfig.g())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public Map g() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
