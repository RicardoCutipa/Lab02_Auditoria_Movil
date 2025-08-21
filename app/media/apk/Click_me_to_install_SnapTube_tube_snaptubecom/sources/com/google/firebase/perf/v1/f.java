package com.google.firebase.perf.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.s;
import o.im5;
import o.kr4;
/* loaded from: classes2.dex */
public final class f extends GeneratedMessageLite implements kr4 {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final f DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile im5 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private e gaugeMetadata_;
    private String sessionId_ = "";
    private s.i cpuMetricReadings_ = GeneratedMessageLite.emptyProtobufList();
    private s.i androidMemoryReadings_ = GeneratedMessageLite.emptyProtobufList();

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b implements kr4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b h(com.google.firebase.perf.v1.b bVar) {
            copyOnWrite();
            ((f) this.instance).l(bVar);
            return this;
        }

        public b i(d dVar) {
            copyOnWrite();
            ((f) this.instance).m(dVar);
            return this;
        }

        public b j(e eVar) {
            copyOnWrite();
            ((f) this.instance).w(eVar);
            return this;
        }

        public b k(String str) {
            copyOnWrite();
            ((f) this.instance).setSessionId(str);
            return this;
        }

        public b() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        GeneratedMessageLite.registerDefaultInstance(f.class, fVar);
    }

    public static f r() {
        return DEFAULT_INSTANCE;
    }

    public static b v() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", d.class, "gaugeMetadata_", "androidMemoryReadings_", com.google.firebase.perf.v1.b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                im5 im5Var = PARSER;
                if (im5Var == null) {
                    synchronized (f.class) {
                        try {
                            im5Var = PARSER;
                            if (im5Var == null) {
                                im5Var = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = im5Var;
                            }
                        } finally {
                        }
                    }
                }
                return im5Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final void l(com.google.firebase.perf.v1.b bVar) {
        bVar.getClass();
        n();
        this.androidMemoryReadings_.add(bVar);
    }

    public final void m(d dVar) {
        dVar.getClass();
        o();
        this.cpuMetricReadings_.add(dVar);
    }

    public final void n() {
        s.i iVar = this.androidMemoryReadings_;
        if (!iVar.isModifiable()) {
            this.androidMemoryReadings_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public final void o() {
        s.i iVar = this.cpuMetricReadings_;
        if (!iVar.isModifiable()) {
            this.cpuMetricReadings_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public int p() {
        return this.androidMemoryReadings_.size();
    }

    public int q() {
        return this.cpuMetricReadings_.size();
    }

    public e s() {
        e eVar = this.gaugeMetadata_;
        if (eVar == null) {
            return e.k();
        }
        return eVar;
    }

    public final void setSessionId(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    public boolean t() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean u() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public final void w(e eVar) {
        eVar.getClass();
        this.gaugeMetadata_ = eVar;
        this.bitField0_ |= 2;
    }
}
