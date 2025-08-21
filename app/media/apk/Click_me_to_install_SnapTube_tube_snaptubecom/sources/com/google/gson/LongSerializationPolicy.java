package com.google.gson;

import o.av3;
import o.lv3;
import o.sv3;
/* loaded from: classes2.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public av3 serialize(Long l) {
            if (l == null) {
                return lv3.a;
            }
            return new sv3(l);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public av3 serialize(Long l) {
            if (l == null) {
                return lv3.a;
            }
            return new sv3(l.toString());
        }
    };

    public abstract av3 serialize(Long l);
}
