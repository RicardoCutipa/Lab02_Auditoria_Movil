package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import o.m48;
import o.wv3;
/* loaded from: classes2.dex */
public enum ToNumberPolicy implements m48 {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberPolicy, o.m48
        public Double readNumber(wv3 wv3Var) throws IOException {
            return Double.valueOf(wv3Var.x());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberPolicy, o.m48
        public Number readNumber(wv3 wv3Var) throws IOException {
            return new LazilyParsedNumber(wv3Var.g0());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        @Override // com.google.gson.ToNumberPolicy, o.m48
        public Number readNumber(wv3 wv3Var) throws IOException, JsonParseException {
            String g0 = wv3Var.g0();
            try {
                try {
                    return Long.valueOf(Long.parseLong(g0));
                } catch (NumberFormatException unused) {
                    Double valueOf = Double.valueOf(g0);
                    if (!valueOf.isInfinite()) {
                        if (valueOf.isNaN()) {
                        }
                        return valueOf;
                    }
                    if (!wv3Var.t()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + wv3Var.o());
                    }
                    return valueOf;
                }
            } catch (NumberFormatException e) {
                throw new JsonParseException("Cannot parse " + g0 + "; at path " + wv3Var.o(), e);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberPolicy, o.m48
        public BigDecimal readNumber(wv3 wv3Var) throws IOException {
            String g0 = wv3Var.g0();
            try {
                return new BigDecimal(g0);
            } catch (NumberFormatException e) {
                throw new JsonParseException("Cannot parse " + g0 + "; at path " + wv3Var.o(), e);
            }
        }
    };

    @Override // o.m48
    public abstract /* synthetic */ Number readNumber(wv3 wv3Var) throws IOException;
}
