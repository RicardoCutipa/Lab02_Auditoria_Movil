package com.snaptube.premium;

import android.content.res.Configuration;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.cr3;
import o.cz4;
import o.i14;
import o.rd5;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes2.dex */
public final class ConfigurationObservable {
    public static final ConfigurationObservable a = new ConfigurationObservable();
    public static final i14 b = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.ConfigurationObservable$configuration$2
        @Override // o.tu2
        @NotNull
        public final cz4 invoke() {
            return new cz4();
        }
    });
    public static final Set c = new LinkedHashSet();

    public static final void c(Configuration configuration) {
        cr3.f(configuration, "newConfiguration");
        for (rd5 rd5Var : c) {
            a.a().j(rd5Var);
        }
        c.clear();
        a.a().p(configuration);
    }

    public final cz4 a() {
        return (cz4) b.getValue();
    }

    public final void b(rd5 rd5Var) {
        cr3.f(rd5Var, "observer");
        c.add(rd5Var);
    }
}
