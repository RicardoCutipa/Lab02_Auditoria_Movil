package com.tencent.matrix.lifecycle;

import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.ng3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B.\b\u0002\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR4\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/tencent/matrix/lifecycle/State;", "", "Lkotlin/Function1;", "Lo/ng3;", "Lkotlin/ParameterName;", "name", "observer", "Lo/dd8;", "dispatch", "<init>", "(Ljava/lang/String;ILo/vu2;)V", "Lo/vu2;", "getDispatch", "()Lo/vu2;", "INIT", "ON", "OFF", "lib_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public enum State {
    INIT(null),
    ON(new vu2() { // from class: com.tencent.matrix.lifecycle.State.1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ng3) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull ng3 ng3Var) {
            cr3.f(ng3Var, "observer");
            ng3Var.e();
        }
    }),
    OFF(new vu2() { // from class: com.tencent.matrix.lifecycle.State.2
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ng3) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull ng3 ng3Var) {
            cr3.f(ng3Var, "observer");
            ng3Var.d();
        }
    });
    
    @Nullable
    private final vu2 dispatch;

    State(vu2 vu2Var) {
        this.dispatch = vu2Var;
    }

    @Nullable
    public final vu2 getDispatch() {
        return this.dispatch;
    }
}
