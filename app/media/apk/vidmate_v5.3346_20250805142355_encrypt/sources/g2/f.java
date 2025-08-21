package g2;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* compiled from: JsonValueObjectEncoderContext.java */
/* loaded from: classes.dex */
public final class f implements e2.d, e2.f {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1496a = true;

    /* renamed from: b  reason: collision with root package name */
    public final JsonWriter f1497b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<Class<?>, e2.c<?>> f1498c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<Class<?>, e2.e<?>> f1499d;
    public final e2.c<Object> e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1500f;

    public f(Writer writer, HashMap hashMap, HashMap hashMap2, a aVar, boolean z5) {
        this.f1497b = new JsonWriter(writer);
        this.f1498c = hashMap;
        this.f1499d = hashMap2;
        this.e = aVar;
        this.f1500f = z5;
    }

    @Override // e2.d
    public final f a(String str, boolean z5) {
        i();
        this.f1497b.name(str);
        i();
        this.f1497b.value(z5);
        return this;
    }

    @Override // e2.d
    public final f b(int i6, String str) {
        i();
        this.f1497b.name(str);
        i();
        this.f1497b.value(i6);
        return this;
    }

    @Override // e2.f
    public final f c(String str) {
        i();
        this.f1497b.value(str);
        return this;
    }

    @Override // e2.f
    public final f d(boolean z5) {
        i();
        this.f1497b.value(z5);
        return this;
    }

    @Override // e2.d
    public final f f(long j6, String str) {
        i();
        this.f1497b.name(str);
        i();
        this.f1497b.value(j6);
        return this;
    }

    public final f g(Object obj) {
        if (obj == null) {
            this.f1497b.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.f1497b.value((Number) obj);
            return this;
        } else {
            int i6 = 0;
            if (obj.getClass().isArray()) {
                if (obj instanceof byte[]) {
                    i();
                    this.f1497b.value(Base64.encodeToString((byte[]) obj, 2));
                    return this;
                }
                this.f1497b.beginArray();
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    int length = iArr.length;
                    while (i6 < length) {
                        this.f1497b.value(iArr[i6]);
                        i6++;
                    }
                } else if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    int length2 = jArr.length;
                    while (i6 < length2) {
                        long j6 = jArr[i6];
                        i();
                        this.f1497b.value(j6);
                        i6++;
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    int length3 = dArr.length;
                    while (i6 < length3) {
                        this.f1497b.value(dArr[i6]);
                        i6++;
                    }
                } else if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    int length4 = zArr.length;
                    while (i6 < length4) {
                        this.f1497b.value(zArr[i6]);
                        i6++;
                    }
                } else if (obj instanceof Number[]) {
                    Number[] numberArr = (Number[]) obj;
                    int length5 = numberArr.length;
                    while (i6 < length5) {
                        g(numberArr[i6]);
                        i6++;
                    }
                } else {
                    Object[] objArr = (Object[]) obj;
                    int length6 = objArr.length;
                    while (i6 < length6) {
                        g(objArr[i6]);
                        i6++;
                    }
                }
                this.f1497b.endArray();
                return this;
            } else if (obj instanceof Collection) {
                this.f1497b.beginArray();
                for (Object obj2 : (Collection) obj) {
                    g(obj2);
                }
                this.f1497b.endArray();
                return this;
            } else if (obj instanceof Map) {
                this.f1497b.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        e(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new e2.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.f1497b.endObject();
                return this;
            } else {
                e2.c<?> cVar = this.f1498c.get(obj.getClass());
                if (cVar != null) {
                    this.f1497b.beginObject();
                    cVar.encode(obj, this);
                    this.f1497b.endObject();
                    return this;
                }
                e2.e<?> eVar = this.f1499d.get(obj.getClass());
                if (eVar != null) {
                    eVar.encode(obj, this);
                    return this;
                } else if (obj instanceof Enum) {
                    String name = ((Enum) obj).name();
                    i();
                    this.f1497b.value(name);
                    return this;
                } else {
                    e2.c<Object> cVar2 = this.e;
                    this.f1497b.beginObject();
                    cVar2.encode(obj, this);
                    this.f1497b.endObject();
                    return this;
                }
            }
        }
    }

    @Override // e2.d
    /* renamed from: h */
    public final f e(Object obj, String str) {
        if (this.f1500f) {
            if (obj == null) {
                return this;
            }
            i();
            this.f1497b.name(str);
            return g(obj);
        }
        i();
        this.f1497b.name(str);
        if (obj == null) {
            this.f1497b.nullValue();
            return this;
        }
        return g(obj);
    }

    public final void i() {
        if (this.f1496a) {
            return;
        }
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }
}
