package com.snaptube.premium.notification;

import android.content.Context;
import android.widget.RemoteViews;
import com.snaptube.premium.R;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.fh4;
import o.jv2;
import o.nn1;
import o.xd0;
import o.zb5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showNotify$1", f = "NotificationToolBarHelper.kt", i = {}, l = {Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class NotificationToolBarHelper$Companion$showNotify$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $junkSize;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showNotify$1$1", f = "NotificationToolBarHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showNotify$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ long $junkSize;
        final /* synthetic */ List<zb5> $list;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, List<zb5> list, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$list = list;
            this.$junkSize = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$list, this.$junkSize, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                RemoteViews remoteViews = new RemoteViews(this.$context.getPackageName(), (int) R.layout.notification_toolbar_layout);
                NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
                RemoteViews F = companion.F(remoteViews, this.$context, this.$list, this.$junkSize);
                if (F != null) {
                    companion.J(companion.D(this.$context, F));
                }
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationToolBarHelper$Companion$showNotify$1(Context context, long j, Continuation<? super NotificationToolBarHelper$Companion$showNotify$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$junkSize = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NotificationToolBarHelper$Companion$showNotify$1(this.$context, this.$junkSize, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean G;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
            Context context = this.$context;
            long j = this.$junkSize;
            this.label = 1;
            obj = companion.z(context, j, this);
            if (obj == f) {
                return f;
            }
        }
        List list = (List) obj;
        NotificationToolBarHelper.Companion companion2 = NotificationToolBarHelper.a;
        NotificationToolBarHelper.h = false;
        G = NotificationToolBarHelper.a.G(list);
        ProductionEnv.d("NotificationToolBarHelper", "dataUnChanged=" + G);
        if (G) {
            return dd8.a;
        }
        fh4 c = nn1.c();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, list, this.$junkSize, null);
        this.label = 2;
        if (xd0.g(c, anonymousClass1, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((NotificationToolBarHelper$Companion$showNotify$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
