package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import o.em5;
import o.x68;
/* loaded from: classes2.dex */
public abstract class TagPayloadReader {
    public final x68 a;

    /* loaded from: classes2.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(x68 x68Var) {
        this.a = x68Var;
    }

    public final boolean a(em5 em5Var, long j) {
        if (b(em5Var) && c(em5Var, j)) {
            return true;
        }
        return false;
    }

    public abstract boolean b(em5 em5Var);

    public abstract boolean c(em5 em5Var, long j);
}
