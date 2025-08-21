package com.dywx.dyapm;

import com.dywx.dyapm.DyApmConfig;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public class b extends DyApmConfig {
    @Override // com.dywx.dyapm.DyApmConfig
    public int a() {
        return 10000;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public Set b() {
        return new HashSet();
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public DyApmConfig.SampleStrategy c() {
        return DyApmConfig.SampleStrategy.TestStrategy;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public boolean d() {
        return true;
    }

    @Override // com.dywx.dyapm.DyApmConfig
    public boolean e() {
        return true;
    }
}
