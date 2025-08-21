package com.tencent.matrix.lifecycle;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.ag3;
import o.cr3;
import o.dd8;
import o.nf1;
import o.ng3;
import o.pg3;
import o.td5;
import o.vu2;
/* loaded from: classes4.dex */
public class a implements pg3 {
    public volatile State a;
    public final ConcurrentHashMap b;
    public final boolean c;

    /* renamed from: com.tencent.matrix.lifecycle.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class RunnableC0470a implements Runnable {
        public final /* synthetic */ vu2 a;
        public final /* synthetic */ ng3 b;

        public RunnableC0470a(vu2 vu2Var, ng3 ng3Var) {
            this.a = vu2Var;
            this.b = ng3Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Runnable {
        public final /* synthetic */ vu2 a;
        public final /* synthetic */ ng3 b;

        public b(vu2 vu2Var, ng3 ng3Var) {
            this.a = vu2Var;
            this.b = ng3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.invoke(this.b);
        }

        public String toString() {
            return String.valueOf(this.b);
        }
    }

    public a() {
        this(false, 1, null);
    }

    @Override // o.mg3
    public synchronized void a(ng3 ng3Var) {
        try {
            cr3.f(ng3Var, "observer");
            td5 td5Var = (td5) this.b.get(ng3Var);
            if (td5Var != null) {
                com.tencent.matrix.lifecycle.b.a(td5Var, null);
            } else {
                this.b.put(ng3Var, new td5(ng3Var, this));
                if (this.c) {
                    vu2 dispatch = this.a.getDispatch();
                    if (dispatch != null) {
                        h(dispatch, ng3Var);
                    }
                } else {
                    vu2 dispatch2 = this.a.getDispatch();
                    if (dispatch2 != null) {
                        dd8 dd8Var = (dd8) dispatch2.invoke(ng3Var);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.og3
    public boolean f() {
        if (this.a == State.ON) {
            return true;
        }
        return false;
    }

    public final void g() {
        if (this.c) {
            State state = this.a;
            for (Map.Entry entry : this.b.entrySet()) {
                vu2 dispatch = state.getDispatch();
                if (dispatch != null) {
                    h(dispatch, (ng3) entry.getKey());
                }
            }
            return;
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            vu2 dispatch2 = this.a.getDispatch();
            if (dispatch2 != null) {
                dd8 dd8Var = (dd8) dispatch2.invoke(entry2.getKey());
            }
        }
    }

    public final void h(vu2 vu2Var, ng3 ng3Var) {
        if ((ng3Var instanceof ag3) && ((ag3) ng3Var).c()) {
            MatrixLifecycleThread.f.h().post(new RunnableC0470a(vu2Var, ng3Var));
        } else {
            MatrixLifecycleThread.f.g().execute(new b(vu2Var, ng3Var));
        }
    }

    public synchronized void i(ng3 ng3Var) {
        cr3.f(ng3Var, "observer");
        this.b.remove(ng3Var);
    }

    public final synchronized void n() {
        State state = this.a;
        State state2 = State.OFF;
        if (state == state2) {
            return;
        }
        this.a = state2;
        g();
    }

    public final synchronized void o() {
        State state = this.a;
        State state2 = State.ON;
        if (state == state2) {
            return;
        }
        this.a = state2;
        g();
    }

    public a(boolean z) {
        this.c = z;
        this.a = State.INIT;
        this.b = new ConcurrentHashMap();
    }

    public /* synthetic */ a(boolean z, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? true : z);
    }
}
