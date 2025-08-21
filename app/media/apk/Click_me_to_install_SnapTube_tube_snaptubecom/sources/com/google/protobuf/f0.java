package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import o.rh4;
import o.wu6;
/* loaded from: classes2.dex */
public final class f0 {
    private static final f0 INSTANCE = new f0();
    private final ConcurrentMap<Class<?>, i0> schemaCache = new ConcurrentHashMap();
    private final wu6 schemaFactory = new rh4();

    private f0() {
    }

    public static f0 getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int i = 0;
        for (i0 i0Var : this.schemaCache.values()) {
            if (i0Var instanceof d0) {
                i += ((d0) i0Var).getSchemaSize();
            }
        }
        return i;
    }

    public <T> boolean isInitialized(T t) {
        return schemaFor((f0) t).isInitialized(t);
    }

    public <T> void makeImmutable(T t) {
        schemaFor((f0) t).makeImmutable(t);
    }

    public <T> void mergeFrom(T t, h0 h0Var) throws IOException {
        mergeFrom(t, h0Var, l.getEmptyRegistry());
    }

    public i0 registerSchema(Class<?> cls, i0 i0Var) {
        s.checkNotNull(cls, "messageType");
        s.checkNotNull(i0Var, "schema");
        return this.schemaCache.putIfAbsent(cls, i0Var);
    }

    @CanIgnoreReturnValue
    public i0 registerSchemaOverride(Class<?> cls, i0 i0Var) {
        s.checkNotNull(cls, "messageType");
        s.checkNotNull(i0Var, "schema");
        return this.schemaCache.put(cls, i0Var);
    }

    public <T> i0 schemaFor(Class<T> cls) {
        s.checkNotNull(cls, "messageType");
        i0 i0Var = this.schemaCache.get(cls);
        if (i0Var == null) {
            i0 createSchema = this.schemaFactory.createSchema(cls);
            i0 registerSchema = registerSchema(cls, createSchema);
            return registerSchema != null ? registerSchema : createSchema;
        }
        return i0Var;
    }

    public <T> void writeTo(T t, Writer writer) throws IOException {
        schemaFor((f0) t).writeTo(t, writer);
    }

    public <T> void mergeFrom(T t, h0 h0Var, l lVar) throws IOException {
        schemaFor((f0) t).mergeFrom(t, h0Var, lVar);
    }

    public <T> i0 schemaFor(T t) {
        return schemaFor((Class) t.getClass());
    }
}
