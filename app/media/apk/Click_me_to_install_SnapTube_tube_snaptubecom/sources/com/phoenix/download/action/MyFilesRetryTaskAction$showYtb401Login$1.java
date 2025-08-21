package com.phoenix.download.action;

import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.qr7;
import o.tu2;
import o.um6;
import o.vu2;
import o.w3;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class MyFilesRetryTaskAction$showYtb401Login$1 extends Lambda implements tu2 {
    final /* synthetic */ MyFilesRetryTaskAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyFilesRetryTaskAction$showYtb401Login$1(MyFilesRetryTaskAction myFilesRetryTaskAction) {
        super(0);
        this.this$0 = myFilesRetryTaskAction;
    }

    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void d(Throwable th) {
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m50invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m50invoke() {
        MyFilesRetryTaskAction myFilesRetryTaskAction = this.this$0;
        c g = RxBus.d().c(1050).g(RxBus.f);
        final MyFilesRetryTaskAction myFilesRetryTaskAction2 = this.this$0;
        final vu2 vu2Var = new vu2() { // from class: com.phoenix.download.action.MyFilesRetryTaskAction$showYtb401Login$1.1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                qr7 qr7Var;
                cr3.f(dVar, "<anonymous parameter 0>");
                super/*o.hl6*/.f();
                qr7Var = MyFilesRetryTaskAction.this.d;
                if (qr7Var != null) {
                    um6.a(qr7Var);
                }
            }
        };
        myFilesRetryTaskAction.d = g.s0(new w3() { // from class: com.phoenix.download.action.a
            @Override // o.w3
            public final void call(Object obj) {
                MyFilesRetryTaskAction$showYtb401Login$1.c(vu2.this, obj);
            }
        }, new w3() { // from class: com.phoenix.download.action.b
            @Override // o.w3
            public final void call(Object obj) {
                MyFilesRetryTaskAction$showYtb401Login$1.d((Throwable) obj);
            }
        });
    }
}
