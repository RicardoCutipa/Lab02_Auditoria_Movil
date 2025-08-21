package com.snaptube.player;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.minibar.OnlineMusicPlaybackController;
import com.snaptube.premium.service.PlayerService;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.lc3;
import o.nn1;
import o.q48;
import o.sh5;
import o.tu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.player.OnlineMediaQueueManager$addToQueue$1", f = "OnlineMediaQueueManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class OnlineMediaQueueManager$addToQueue$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ boolean $isAutoPlay;
    final /* synthetic */ boolean $isShowAddedCountToast;
    final /* synthetic */ sh5 $media;
    final /* synthetic */ long $playStartPosition;
    final /* synthetic */ String $queryFrom;
    final /* synthetic */ tu2 $unlimitedBlock;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.player.OnlineMediaQueueManager$addToQueue$1$1", f = "OnlineMediaQueueManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.player.OnlineMediaQueueManager$addToQueue$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ tu2 $unlimitedBlock;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(tu2 tu2Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$unlimitedBlock = tu2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$unlimitedBlock, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                tu2 tu2Var = this.$unlimitedBlock;
                if (tu2Var != null) {
                    tu2Var.invoke();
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
    public OnlineMediaQueueManager$addToQueue$1(tu2 tu2Var, sh5 sh5Var, boolean z, long j, String str, boolean z2, Continuation<? super OnlineMediaQueueManager$addToQueue$1> continuation) {
        super(2, continuation);
        this.$unlimitedBlock = tu2Var;
        this.$media = sh5Var;
        this.$isAutoPlay = z;
        this.$playStartPosition = j;
        this.$queryFrom = str;
        this.$isShowAddedCountToast = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        OnlineMediaQueueManager$addToQueue$1 onlineMediaQueueManager$addToQueue$1 = new OnlineMediaQueueManager$addToQueue$1(this.$unlimitedBlock, this.$media, this.$isAutoPlay, this.$playStartPosition, this.$queryFrom, this.$isShowAddedCountToast, continuation);
        onlineMediaQueueManager$addToQueue$1.L$0 = obj;
        return onlineMediaQueueManager$addToQueue$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean K;
        lc3 D;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            OnlineMediaQueueManager onlineMediaQueueManager = OnlineMediaQueueManager.a;
            K = onlineMediaQueueManager.K(onlineMediaQueueManager.p());
            if (!K) {
                zd0.d(c61Var, nn1.c(), null, new AnonymousClass1(this.$unlimitedBlock, null), 2, null);
                sh5 sh5Var = this.$media;
                boolean z = this.$isAutoPlay;
                long j = this.$playStartPosition;
                String str = this.$queryFrom;
                boolean z2 = this.$isShowAddedCountToast;
                synchronized (c61Var) {
                    D = onlineMediaQueueManager.D();
                    boolean C = D.C(sh5Var);
                    onlineMediaQueueManager.N(sh5Var.j());
                    if (C) {
                        zd0.d(c61Var, nn1.c(), null, new OnlineMediaQueueManager$addToQueue$1$2$1(sh5Var, z2, null), 2, null);
                    } else if (OnlineMusicPlaybackController.a.v() && TextUtils.equals(sh5Var.j(), Config.E0())) {
                        q48.l(PhoenixApplication.y(), R.string.music_play_toast);
                        return dd8.a;
                    }
                    if (z) {
                        PlayerService.a aVar = PlayerService.j;
                        Context y = PhoenixApplication.y();
                        cr3.e(y, "getAppContext()");
                        aVar.i(y, sh5Var.l(), j, str);
                    }
                    return dd8.a;
                }
            }
            q48.l(PhoenixApplication.y(), R.string.play_queue_full_toast);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((OnlineMediaQueueManager$addToQueue$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
