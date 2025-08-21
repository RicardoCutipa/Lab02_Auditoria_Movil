package com.snaptube.premium.notification;

import android.content.Context;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.notification.NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1", f = "NotificationToolBarHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $junkSize;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1(Context context, long j, Continuation<? super NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$junkSize = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1(this.$context, this.$junkSize, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            try {
                ProductionEnv.debugLog("NotificationToolBarHelper", "forceRefreshJunkSize");
                NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
                NotificationToolBarHelper.d = System.currentTimeMillis();
                NotificationToolBarHelper.a.t(this.$context, this.$junkSize, false);
            } catch (Exception e) {
                ProductionEnv.logException("NotificationToolBarHelper", e);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
