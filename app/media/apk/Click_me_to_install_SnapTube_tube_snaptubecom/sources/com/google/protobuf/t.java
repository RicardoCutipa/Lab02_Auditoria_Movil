package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
public class t extends u {
    private final b0 defaultInstance;

    /* loaded from: classes2.dex */
    public static class b implements Map.Entry {
        private Map.Entry<Object, t> entry;

        public t getField() {
            return this.entry.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.entry.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            t value = this.entry.getValue();
            if (value == null) {
                return null;
            }
            return value.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof b0) {
                return this.entry.getValue().setValue((b0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<Object, t> entry) {
            this.entry = entry;
        }
    }

    /* loaded from: classes2.dex */
    public static class c implements Iterator {
        private Iterator<Map.Entry<Object, Object>> iterator;

        public c(Iterator<Map.Entry<Object, Object>> it2) {
            this.iterator = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            Map.Entry<Object, Object> next = this.iterator.next();
            return next.getValue() instanceof t ? new b(next) : next;
        }
    }

    public t(b0 b0Var, l lVar, ByteString byteString) {
        super(lVar, byteString);
        this.defaultInstance = b0Var;
    }

    @Override // com.google.protobuf.u
    public boolean containsDefaultInstance() {
        if (!super.containsDefaultInstance() && this.value != this.defaultInstance) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.u
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public b0 getValue() {
        return getValue(this.defaultInstance);
    }

    @Override // com.google.protobuf.u
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
