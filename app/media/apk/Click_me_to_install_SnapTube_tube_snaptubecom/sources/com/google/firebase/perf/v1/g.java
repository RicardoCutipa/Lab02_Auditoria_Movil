package com.google.firebase.perf.v1;

import com.google.firebase.perf.v1.c;
import com.google.protobuf.GeneratedMessageLite;
import o.ao5;
import o.im5;
/* loaded from: classes2.dex */
public final class g extends GeneratedMessageLite implements ao5 {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final g DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile im5 PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private c applicationInfo_;
    private int bitField0_;
    private f gaugeMetric_;
    private NetworkRequestMetric networkRequestMetric_;
    private i traceMetric_;
    private TransportInfo transportInfo_;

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
    public static final class b extends GeneratedMessageLite.b implements ao5 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // o.ao5
        public boolean a() {
            return ((g) this.instance).a();
        }

        @Override // o.ao5
        public boolean b() {
            return ((g) this.instance).b();
        }

        @Override // o.ao5
        public NetworkRequestMetric c() {
            return ((g) this.instance).c();
        }

        @Override // o.ao5
        public boolean e() {
            return ((g) this.instance).e();
        }

        @Override // o.ao5
        public i f() {
            return ((g) this.instance).f();
        }

        @Override // o.ao5
        public f g() {
            return ((g) this.instance).g();
        }

        public b h(c.b bVar) {
            copyOnWrite();
            ((g) this.instance).o((c) bVar.build());
            return this;
        }

        public b i(f fVar) {
            copyOnWrite();
            ((g) this.instance).p(fVar);
            return this;
        }

        public b j(NetworkRequestMetric networkRequestMetric) {
            copyOnWrite();
            ((g) this.instance).q(networkRequestMetric);
            return this;
        }

        public b k(i iVar) {
            copyOnWrite();
            ((g) this.instance).r(iVar);
            return this;
        }

        public b() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        GeneratedMessageLite.registerDefaultInstance(g.class, gVar);
    }

    public static b n() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // o.ao5
    public boolean a() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // o.ao5
    public boolean b() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // o.ao5
    public NetworkRequestMetric c() {
        NetworkRequestMetric networkRequestMetric = this.networkRequestMetric_;
        if (networkRequestMetric == null) {
            return NetworkRequestMetric.y();
        }
        return networkRequestMetric;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                im5 im5Var = PARSER;
                if (im5Var == null) {
                    synchronized (g.class) {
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

    @Override // o.ao5
    public boolean e() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // o.ao5
    public i f() {
        i iVar = this.traceMetric_;
        if (iVar == null) {
            return i.A();
        }
        return iVar;
    }

    @Override // o.ao5
    public f g() {
        f fVar = this.gaugeMetric_;
        if (fVar == null) {
            return f.r();
        }
        return fVar;
    }

    public c l() {
        c cVar = this.applicationInfo_;
        if (cVar == null) {
            return c.n();
        }
        return cVar;
    }

    public boolean m() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public final void o(c cVar) {
        cVar.getClass();
        this.applicationInfo_ = cVar;
        this.bitField0_ |= 1;
    }

    public final void p(f fVar) {
        fVar.getClass();
        this.gaugeMetric_ = fVar;
        this.bitField0_ |= 8;
    }

    public final void q(NetworkRequestMetric networkRequestMetric) {
        networkRequestMetric.getClass();
        this.networkRequestMetric_ = networkRequestMetric;
        this.bitField0_ |= 4;
    }

    public final void r(i iVar) {
        iVar.getClass();
        this.traceMetric_ = iVar;
        this.bitField0_ |= 2;
    }
}
