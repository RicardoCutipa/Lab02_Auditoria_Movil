package com.snaptube.mixed_list.fragment;

import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
import o.gm6;
import o.h93;
import o.n34;
import o.p34;
import o.yp4;
import o.zf3;
/* loaded from: classes3.dex */
public abstract class a implements yp4 {
    @InjectedFieldSignature("com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.checker")
    public static void a(AbstractMultiTabFragment abstractMultiTabFragment, h93 h93Var) {
        abstractMultiTabFragment.v = h93Var;
    }

    @InjectedFieldSignature("com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.dataSourceLazy")
    public static void b(AbstractMultiTabFragment abstractMultiTabFragment, Lazy<p34> lazy) {
        abstractMultiTabFragment.s = lazy;
    }

    @InjectedFieldSignature("com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.fragmentRouter")
    public static void c(AbstractMultiTabFragment abstractMultiTabFragment, gm6 gm6Var) {
        abstractMultiTabFragment.r = gm6Var;
    }

    @InjectedFieldSignature("com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.listCache")
    public static void d(AbstractMultiTabFragment abstractMultiTabFragment, n34 n34Var) {
        abstractMultiTabFragment.t = n34Var;
    }

    @InjectedFieldSignature("com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.sensorsTracker")
    public static void e(AbstractMultiTabFragment abstractMultiTabFragment, zf3 zf3Var) {
        abstractMultiTabFragment.u = zf3Var;
    }
}
