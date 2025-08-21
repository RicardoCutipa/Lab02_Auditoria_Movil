package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import o.qc1;
import o.yx3;
/* loaded from: classes.dex */
public interface c {

    /* loaded from: classes.dex */
    public interface a {
        void a(yx3 yx3Var, Object obj, qc1 qc1Var, DataSource dataSource, yx3 yx3Var2);

        void b(yx3 yx3Var, Exception exc, qc1 qc1Var, DataSource dataSource);

        void c();
    }

    void cancel();

    boolean d();
}
