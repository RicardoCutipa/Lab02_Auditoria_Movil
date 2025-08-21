package com.google.firebase.perf.v1;

import com.google.protobuf.s;
/* loaded from: classes2.dex */
public enum SessionVerbosity implements s.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);
    
    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    public static final s.d a = new s.d() { // from class: com.google.firebase.perf.v1.SessionVerbosity.a
        @Override // com.google.protobuf.s.d
        /* renamed from: a */
        public SessionVerbosity findValueByNumber(int i) {
            return SessionVerbosity.forNumber(i);
        }
    };
    private final int value;

    /* loaded from: classes2.dex */
    public static final class b implements s.e {
        public static final s.e a = new b();

        @Override // com.google.protobuf.s.e
        public boolean isInRange(int i) {
            if (SessionVerbosity.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    SessionVerbosity(int i) {
        this.value = i;
    }

    public static SessionVerbosity forNumber(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return GAUGES_AND_SYSTEM_EVENTS;
        }
        return SESSION_VERBOSITY_NONE;
    }

    public static s.d internalGetValueMap() {
        return a;
    }

    public static s.e internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.protobuf.s.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static SessionVerbosity valueOf(int i) {
        return forNumber(i);
    }
}
