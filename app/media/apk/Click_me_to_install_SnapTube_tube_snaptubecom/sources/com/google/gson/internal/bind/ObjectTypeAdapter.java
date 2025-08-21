package com.google.gson.internal.bind;

import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o.b03;
import o.ja8;
import o.ka8;
import o.m48;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class ObjectTypeAdapter extends ja8 {
    public static final ka8 c = f(ToNumberPolicy.DOUBLE);
    public final b03 a;
    public final m48 b;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static ka8 e(m48 m48Var) {
        if (m48Var == ToNumberPolicy.DOUBLE) {
            return c;
        }
        return f(m48Var);
    }

    private static ka8 f(final m48 m48Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                if (typeToken.getRawType() != Object.class) {
                    return null;
                }
                return new ObjectTypeAdapter(b03Var, m48.this);
            }
        };
    }

    @Override // o.ja8
    public Object b(wv3 wv3Var) {
        String str;
        boolean z;
        JsonToken n0 = wv3Var.n0();
        Object h = h(wv3Var, n0);
        if (h == null) {
            return g(wv3Var, n0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (wv3Var.r()) {
                if (h instanceof Map) {
                    str = wv3Var.Y();
                } else {
                    str = null;
                }
                JsonToken n02 = wv3Var.n0();
                Object h2 = h(wv3Var, n02);
                if (h2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (h2 == null) {
                    h2 = g(wv3Var, n02);
                }
                if (h instanceof List) {
                    ((List) h).add(h2);
                } else {
                    ((Map) h).put(str, h2);
                }
                if (z) {
                    arrayDeque.addLast(h);
                    h = h2;
                }
            } else {
                if (h instanceof List) {
                    wv3Var.g();
                } else {
                    wv3Var.k();
                }
                if (arrayDeque.isEmpty()) {
                    return h;
                }
                h = arrayDeque.removeLast();
            }
        }
    }

    @Override // o.ja8
    public void d(sw3 sw3Var, Object obj) {
        if (obj == null) {
            sw3Var.v();
            return;
        }
        ja8 s = this.a.s(obj.getClass());
        if (s instanceof ObjectTypeAdapter) {
            sw3Var.d();
            sw3Var.k();
            return;
        }
        s.d(sw3Var, obj);
    }

    public final Object g(wv3 wv3Var, JsonToken jsonToken) {
        int i = a.a[jsonToken.ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        wv3Var.d0();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: " + jsonToken);
                }
                return Boolean.valueOf(wv3Var.w());
            }
            return this.b.readNumber(wv3Var);
        }
        return wv3Var.g0();
    }

    public final Object h(wv3 wv3Var, JsonToken jsonToken) {
        int i = a.a[jsonToken.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            wv3Var.b();
            return new LinkedTreeMap();
        }
        wv3Var.a();
        return new ArrayList();
    }

    public ObjectTypeAdapter(b03 b03Var, m48 m48Var) {
        this.a = b03Var;
        this.b = m48Var;
    }
}
