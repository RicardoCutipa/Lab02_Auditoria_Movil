package com.snaptube.premium.app.task;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.task.FeedbackFetchTask;
import com.wandoujia.zendesk.FeedbackUnReadHelper;
import o.cr3;
import o.ee5;
import o.jf2;
import o.md9;
import o.mv2;
import o.nf2;
import o.o18;
import o.rd5;
import o.sz;
import o.uv2;
import o.vu2;
/* loaded from: classes4.dex */
public final class FeedbackFetchTask implements sz {

    /* loaded from: classes4.dex */
    public static final class a implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public a(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final void c() {
        FeedbackUnReadHelper.a.g().j(new a(FeedbackFetchTask$observeFeedbackUnReadData$1$1.INSTANCE));
    }

    public final void b() {
        o18.k(new Runnable() { // from class: o.tf2
            @Override // java.lang.Runnable
            public final void run() {
                FeedbackFetchTask.c();
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        b();
        FeedbackUnReadHelper feedbackUnReadHelper = FeedbackUnReadHelper.a;
        if (feedbackUnReadHelper.i() && feedbackUnReadHelper.h()) {
            if (!md9.g()) {
                ee5 E = PhoenixApplication.B().E();
                cr3.e(E, "getInstance().okHttpClient");
                jf2.a w0 = PhoenixApplication.B().b().w0();
                cr3.e(w0, "getInstance().getUserCom…edbackActivityComponent()");
                Context y = PhoenixApplication.y();
                cr3.e(y, "getAppContext()");
                md9.f(E, w0, new nf2(y));
            }
            feedbackUnReadHelper.c();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "FeedbackFetchTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
