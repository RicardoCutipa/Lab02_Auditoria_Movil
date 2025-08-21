package com.snaptube.premium.whatsapp.fileobserver;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;
import o.a56;
import o.ca8;
import o.dd8;
import o.dr3;
import o.jv2;
import o.si8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lo/a56;", "Lkotlin/Pair;", "", "", "Lo/dd8;", "<anonymous>", "(Lo/a56;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.whatsapp.fileobserver.WhatsAppFileObserver$Companion$asFlow$1", f = "WhatsAppFileObserver.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class WhatsAppFileObserver$Companion$asFlow$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;

    /* loaded from: classes4.dex */
    public static final class a extends com.snaptube.premium.whatsapp.fileobserver.a {
        public final /* synthetic */ a56 c;

        public a(a56 a56Var) {
            this.c = a56Var;
        }

        @Override // o.dx4
        public void a(int i, String str) {
            String R = si8.R(i);
            ProductionEnv.d("WhatsAppFileObserver", "onEvent: " + R);
            this.c.n(ca8.a(Integer.valueOf(i), str));
        }
    }

    public WhatsAppFileObserver$Companion$asFlow$1(Continuation<? super WhatsAppFileObserver$Companion$asFlow$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        WhatsAppFileObserver$Companion$asFlow$1 whatsAppFileObserver$Companion$asFlow$1 = new WhatsAppFileObserver$Companion$asFlow$1(continuation);
        whatsAppFileObserver$Companion$asFlow$1.L$0 = obj;
        return whatsAppFileObserver$Companion$asFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            a56 a56Var = (a56) this.L$0;
            final a aVar = new a(a56Var);
            aVar.b();
            tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.whatsapp.fileobserver.WhatsAppFileObserver$Companion$asFlow$1.1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m207invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m207invoke() {
                    a.this.c();
                }
            };
            this.label = 1;
            if (ProduceKt.a(a56Var, tu2Var, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull a56 a56Var, @Nullable Continuation<? super dd8> continuation) {
        return ((WhatsAppFileObserver$Companion$asFlow$1) create(a56Var, continuation)).invokeSuspend(dd8.a);
    }
}
