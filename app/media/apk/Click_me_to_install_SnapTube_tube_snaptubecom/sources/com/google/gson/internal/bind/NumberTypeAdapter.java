package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import o.b03;
import o.ja8;
import o.ka8;
import o.m48;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class NumberTypeAdapter extends ja8 {
    public static final ka8 b = f(ToNumberPolicy.LAZILY_PARSED_NUMBER);
    public final m48 a;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public NumberTypeAdapter(m48 m48Var) {
        this.a = m48Var;
    }

    public static ka8 e(m48 m48Var) {
        if (m48Var == ToNumberPolicy.LAZILY_PARSED_NUMBER) {
            return b;
        }
        return f(m48Var);
    }

    public static ka8 f(m48 m48Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                if (typeToken.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // o.ja8
    /* renamed from: g */
    public Number b(wv3 wv3Var) {
        JsonToken n0 = wv3Var.n0();
        int i = a.a[n0.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new JsonSyntaxException("Expecting number, got: " + n0 + "; at path " + wv3Var.z());
            }
            return this.a.readNumber(wv3Var);
        }
        wv3Var.d0();
        return null;
    }

    @Override // o.ja8
    /* renamed from: h */
    public void d(sw3 sw3Var, Number number) {
        sw3Var.q0(number);
    }
}
