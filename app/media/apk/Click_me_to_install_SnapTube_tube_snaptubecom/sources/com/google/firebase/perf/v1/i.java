package com.google.firebase.perf.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.s;
import com.google.protobuf.y;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.im5;
import o.kr4;
/* loaded from: classes2.dex */
public final class i extends GeneratedMessageLite implements kr4 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final i DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile im5 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private MapFieldLite<String, Long> counters_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String name_ = "";
    private s.i subtraces_ = GeneratedMessageLite.emptyProtobufList();
    private s.i perfSessions_ = GeneratedMessageLite.emptyProtobufList();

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

        public b h(Iterable iterable) {
            copyOnWrite();
            ((i) this.instance).q(iterable);
            return this;
        }

        public b i(Iterable iterable) {
            copyOnWrite();
            ((i) this.instance).r(iterable);
            return this;
        }

        public b j(h hVar) {
            copyOnWrite();
            ((i) this.instance).s(hVar);
            return this;
        }

        public b k(i iVar) {
            copyOnWrite();
            ((i) this.instance).t(iVar);
            return this;
        }

        public b l(Map map) {
            copyOnWrite();
            ((i) this.instance).C().putAll(map);
            return this;
        }

        public b m(Map map) {
            copyOnWrite();
            ((i) this.instance).D().putAll(map);
            return this;
        }

        public b n(String str, long j) {
            str.getClass();
            copyOnWrite();
            ((i) this.instance).C().put(str, Long.valueOf(j));
            return this;
        }

        public b o(long j) {
            copyOnWrite();
            ((i) this.instance).N(j);
            return this;
        }

        public b p(long j) {
            copyOnWrite();
            ((i) this.instance).O(j);
            return this;
        }

        public b q(String str) {
            copyOnWrite();
            ((i) this.instance).P(str);
            return this;
        }

        public b() {
            super(i.DEFAULT_INSTANCE);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public static final y a = y.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT64, 0L);
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public static final y a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            a = y.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        GeneratedMessageLite.registerDefaultInstance(i.class, iVar);
    }

    public static i A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map D() {
        return L();
    }

    private MapFieldLite L() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    public static b M() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Iterable iterable) {
        v();
        com.google.protobuf.a.addAll(iterable, (List) this.perfSessions_);
    }

    private void v() {
        s.i iVar = this.perfSessions_;
        if (!iVar.isModifiable()) {
            this.perfSessions_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public long B() {
        return this.durationUs_;
    }

    public final Map C() {
        return K();
    }

    public String E() {
        return this.name_;
    }

    public List F() {
        return this.perfSessions_;
    }

    public List G() {
        return this.subtraces_;
    }

    public boolean H() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public final MapFieldLite I() {
        return this.counters_;
    }

    public final MapFieldLite J() {
        return this.customAttributes_;
    }

    public final MapFieldLite K() {
        if (!this.counters_.isMutable()) {
            this.counters_ = this.counters_.mutableCopy();
        }
        return this.counters_;
    }

    public final void O(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    public final void P(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.a, "subtraces_", i.class, "customAttributes_", d.a, "perfSessions_", h.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                im5 im5Var = PARSER;
                if (im5Var == null) {
                    synchronized (i.class) {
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

    public final void r(Iterable iterable) {
        w();
        com.google.protobuf.a.addAll(iterable, (List) this.subtraces_);
    }

    public final void s(h hVar) {
        hVar.getClass();
        v();
        this.perfSessions_.add(hVar);
    }

    public final void t(i iVar) {
        iVar.getClass();
        w();
        this.subtraces_.add(iVar);
    }

    public boolean u(String str) {
        str.getClass();
        return J().containsKey(str);
    }

    public final void w() {
        s.i iVar = this.subtraces_;
        if (!iVar.isModifiable()) {
            this.subtraces_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public int x() {
        return I().size();
    }

    public Map y() {
        return Collections.unmodifiableMap(I());
    }

    public Map z() {
        return Collections.unmodifiableMap(J());
    }
}
