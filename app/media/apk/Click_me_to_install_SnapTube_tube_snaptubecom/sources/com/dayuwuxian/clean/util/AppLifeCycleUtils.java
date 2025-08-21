package com.dayuwuxian.clean.util;

import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/dayuwuxian/clean/util/AppLifeCycleUtils;", "Lo/jg1;", "<init>", "()V", "Lo/j24;", "owner", "Lo/dd8;", "onStart", "(Lo/j24;)V", "onStop", "a", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class AppLifeCycleUtils implements jg1 {
    public static final a a = new a(null);
    public static boolean b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // o.jg1
    public void onStart(j24 j24Var) {
        cr3.f(j24Var, "owner");
        b = false;
    }

    @Override // o.jg1
    public void onStop(j24 j24Var) {
        cr3.f(j24Var, "owner");
        b = true;
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }
}
