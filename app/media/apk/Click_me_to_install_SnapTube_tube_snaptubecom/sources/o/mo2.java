package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt__BuildersKt;
import kotlinx.coroutines.flow.FlowKt__ChannelsKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt;
import kotlinx.coroutines.flow.FlowKt__DelayKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt;
/* loaded from: classes5.dex */
public abstract class mo2 {
    public static final io2 A(io2 io2Var, int i, jv2 jv2Var) {
        return FlowKt__MergeKt.a(io2Var, i, jv2Var);
    }

    public static final io2 C(io2 io2Var) {
        return FlowKt__MergeKt.c(io2Var);
    }

    public static final io2 D(io2 io2Var, int i) {
        return FlowKt__MergeKt.d(io2Var, i);
    }

    public static final io2 E(jv2 jv2Var) {
        return FlowKt__BuildersKt.c(jv2Var);
    }

    public static final io2 F(io2 io2Var, io2 io2Var2, lv2 lv2Var) {
        return FlowKt__ZipKt.c(io2Var, io2Var2, lv2Var);
    }

    public static final io2 G(Object obj) {
        return FlowKt__BuildersKt.d(obj);
    }

    public static final io2 H(Object... objArr) {
        return FlowKt__BuildersKt.e(objArr);
    }

    public static final io2 I(io2 io2Var, CoroutineContext coroutineContext) {
        return no2.f(io2Var, coroutineContext);
    }

    public static final it3 J(io2 io2Var, c61 c61Var) {
        return FlowKt__CollectKt.d(io2Var, c61Var);
    }

    public static final io2 K(io2 io2Var, jv2 jv2Var) {
        return FlowKt__MergeKt.e(io2Var, jv2Var);
    }

    public static final io2 L(io2 io2Var, lv2 lv2Var) {
        return FlowKt__EmittersKt.d(io2Var, lv2Var);
    }

    public static final io2 M(io2 io2Var, jv2 jv2Var) {
        return FlowKt__TransformKt.b(io2Var, jv2Var);
    }

    public static final io2 N(io2 io2Var, jv2 jv2Var) {
        return FlowKt__EmittersKt.e(io2Var, jv2Var);
    }

    public static final g87 O(g87 g87Var, jv2 jv2Var) {
        return FlowKt__ShareKt.e(g87Var, jv2Var);
    }

    public static final fd6 P(io2 io2Var, c61 c61Var) {
        return FlowKt__ChannelsKt.e(io2Var, c61Var);
    }

    public static final io2 Q(io2 io2Var, long j) {
        return FlowKt__DelayKt.e(io2Var, j);
    }

    public static final g87 R(io2 io2Var, c61 c61Var, p87 p87Var, int i) {
        return FlowKt__ShareKt.f(io2Var, c61Var, p87Var, i);
    }

    public static final io2 T(io2 io2Var, jv2 jv2Var) {
        return FlowKt__LimitKt.b(io2Var, jv2Var);
    }

    public static final io2 U(io2 io2Var, lv2 lv2Var) {
        return FlowKt__MergeKt.f(io2Var, lv2Var);
    }

    public static final io2 V(io2 io2Var) {
        return FlowKt__TransformKt.c(io2Var);
    }

    public static final g87 a(gz4 gz4Var) {
        return FlowKt__ShareKt.a(gz4Var);
    }

    public static final dn7 b(hz4 hz4Var) {
        return FlowKt__ShareKt.b(hz4Var);
    }

    public static final io2 c(io2 io2Var, int i, BufferOverflow bufferOverflow) {
        return no2.a(io2Var, i, bufferOverflow);
    }

    public static final io2 e(jv2 jv2Var) {
        return FlowKt__BuildersKt.a(jv2Var);
    }

    public static final io2 f(io2 io2Var) {
        return no2.c(io2Var);
    }

    public static final io2 g(io2 io2Var, lv2 lv2Var) {
        return FlowKt__ErrorsKt.a(io2Var, lv2Var);
    }

    public static final Object h(io2 io2Var, jo2 jo2Var, Continuation continuation) {
        return FlowKt__ErrorsKt.b(io2Var, jo2Var, continuation);
    }

    public static final io2 i(jv2 jv2Var) {
        return FlowKt__BuildersKt.b(jv2Var);
    }

    public static final Object j(io2 io2Var, Continuation continuation) {
        return FlowKt__CollectKt.a(io2Var, continuation);
    }

    public static final Object k(io2 io2Var, jv2 jv2Var, Continuation continuation) {
        return FlowKt__CollectKt.b(io2Var, jv2Var, continuation);
    }

    public static final io2 l(io2 io2Var, io2 io2Var2, lv2 lv2Var) {
        return FlowKt__ZipKt.b(io2Var, io2Var2, lv2Var);
    }

    public static final io2 m(io2 io2Var) {
        return no2.e(io2Var);
    }

    public static final io2 n(fd6 fd6Var) {
        return FlowKt__ChannelsKt.b(fd6Var);
    }

    public static final io2 o(io2 io2Var, long j) {
        return FlowKt__DelayKt.a(io2Var, j);
    }

    public static final io2 p(io2 io2Var) {
        return FlowKt__DistinctKt.a(io2Var);
    }

    public static final io2 q(io2 io2Var, int i) {
        return FlowKt__LimitKt.a(io2Var, i);
    }

    public static final Object r(jo2 jo2Var, io2 io2Var, Continuation continuation) {
        return FlowKt__CollectKt.c(jo2Var, io2Var, continuation);
    }

    public static final Object s(jo2 jo2Var, fd6 fd6Var, Continuation continuation) {
        return FlowKt__ChannelsKt.c(jo2Var, fd6Var, continuation);
    }

    public static final void t(jo2 jo2Var) {
        FlowKt__EmittersKt.b(jo2Var);
    }

    public static final io2 u(io2 io2Var) {
        return FlowKt__TransformKt.a(io2Var);
    }

    public static final Object v(io2 io2Var, Continuation continuation) {
        return FlowKt__ReduceKt.a(io2Var, continuation);
    }

    public static final Object w(io2 io2Var, jv2 jv2Var, Continuation continuation) {
        return FlowKt__ReduceKt.b(io2Var, jv2Var, continuation);
    }

    public static final Object x(io2 io2Var, Continuation continuation) {
        return FlowKt__ReduceKt.c(io2Var, continuation);
    }

    public static final fd6 y(c61 c61Var, long j, long j2) {
        return FlowKt__DelayKt.c(c61Var, j, j2);
    }
}
