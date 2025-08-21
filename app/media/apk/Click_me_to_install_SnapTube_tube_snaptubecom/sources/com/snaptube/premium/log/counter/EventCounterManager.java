package com.snaptube.premium.log.counter;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.b;
import o.cr3;
import o.ha3;
import o.i14;
import o.q47;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class EventCounterManager {
    public static final EventCounterManager a = new EventCounterManager();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.log.counter.EventCounterManager$counters$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentHashMap<String, ha3> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    public static final ha3 a(String str) {
        cr3.f(str, Format.Fields.TAG);
        EventCounterManager eventCounterManager = a;
        ha3 ha3Var = (ha3) eventCounterManager.b().get(str);
        if (ha3Var == null) {
            q47 q47Var = new q47();
            eventCounterManager.b().put(str, q47Var);
            return q47Var;
        }
        return ha3Var;
    }

    public final ConcurrentHashMap b() {
        return (ConcurrentHashMap) b.getValue();
    }
}
