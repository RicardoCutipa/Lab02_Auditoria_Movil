package com.google.android.exoplayer2.extractor;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.mb2;
import o.tb2;
import o.y06;
/* loaded from: classes2.dex */
public interface Extractor {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface ReadResult {
    }

    boolean a(mb2 mb2Var);

    void b(tb2 tb2Var);

    int d(mb2 mb2Var, y06 y06Var);

    void release();

    void seek(long j, long j2);
}
