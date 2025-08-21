package com.snaptube.player;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.service.PlayerService;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$IntRef;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.lc3;
import o.nc0;
import o.nn1;
import o.q48;
import o.sh5;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.player.OnlineMediaQueueManager$addPlayListToQueue$1", f = "OnlineMediaQueueManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class OnlineMediaQueueManager$addPlayListToQueue$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Ref$IntRef $addedCount;
    final /* synthetic */ List<sh5> $insertMedias;
    final /* synthetic */ boolean $isShowAddedCountToast;
    final /* synthetic */ long $playPosition;
    final /* synthetic */ String $playUrl;
    final /* synthetic */ String $queryFrom;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.player.OnlineMediaQueueManager$addPlayListToQueue$1$2", f = "OnlineMediaQueueManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.player.OnlineMediaQueueManager$addPlayListToQueue$1$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
        final /* synthetic */ Ref$IntRef $addedCount;
        final /* synthetic */ List<sh5> $insertMedias;
        final /* synthetic */ boolean $isShowAddedCountToast;
        final /* synthetic */ long $playPosition;
        final /* synthetic */ String $playUrl;
        final /* synthetic */ String $queryFrom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, List<sh5> list, long j, String str2, boolean z, Ref$IntRef ref$IntRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$playUrl = str;
            this.$insertMedias = list;
            this.$playPosition = j;
            this.$queryFrom = str2;
            this.$isShowAddedCountToast = z;
            this.$addedCount = ref$IntRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$playUrl, this.$insertMedias, this.$playPosition, this.$queryFrom, this.$isShowAddedCountToast, this.$addedCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String l;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                String str = this.$playUrl;
                if (str != null && str.length() > 0) {
                    l = this.$playUrl;
                } else {
                    l = ((sh5) CollectionsKt___CollectionsKt.X(this.$insertMedias)).l();
                }
                String str2 = l;
                PlayerService.a aVar = PlayerService.j;
                Context y = PhoenixApplication.y();
                cr3.e(y, "getAppContext()");
                aVar.i(y, str2, this.$playPosition, this.$queryFrom);
                if (this.$isShowAddedCountToast && this.$addedCount.element > 0) {
                    Context y2 = PhoenixApplication.y();
                    Resources resources = PhoenixApplication.y().getResources();
                    int i = this.$addedCount.element;
                    q48.m(y2, resources.getQuantityString(R.plurals.added_to_playlist, i, nc0.c(i)));
                }
                int i2 = this.$addedCount.element;
                if (i2 > 0) {
                    com.snaptube.premium.minibar.c.a.a(i2);
                    RxBus.d().g(1225, nc0.a(true));
                }
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineMediaQueueManager$addPlayListToQueue$1(List<sh5> list, Ref$IntRef ref$IntRef, String str, long j, String str2, boolean z, Continuation<? super OnlineMediaQueueManager$addPlayListToQueue$1> continuation) {
        super(2, continuation);
        this.$insertMedias = list;
        this.$addedCount = ref$IntRef;
        this.$playUrl = str;
        this.$playPosition = j;
        this.$queryFrom = str2;
        this.$isShowAddedCountToast = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        OnlineMediaQueueManager$addPlayListToQueue$1 onlineMediaQueueManager$addPlayListToQueue$1 = new OnlineMediaQueueManager$addPlayListToQueue$1(this.$insertMedias, this.$addedCount, this.$playUrl, this.$playPosition, this.$queryFrom, this.$isShowAddedCountToast, continuation);
        onlineMediaQueueManager$addPlayListToQueue$1.L$0 = obj;
        return onlineMediaQueueManager$addPlayListToQueue$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        lc3 D;
        List list;
        int u;
        int o2;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            List<sh5> list2 = this.$insertMedias;
            Ref$IntRef ref$IntRef = this.$addedCount;
            synchronized (c61Var) {
                try {
                    OnlineMediaQueueManager onlineMediaQueueManager = OnlineMediaQueueManager.a;
                    D = onlineMediaQueueManager.D();
                    List k = D.k();
                    if (k != null) {
                        cr3.e(k, "allOnlineMedias");
                        list = CollectionsKt___CollectionsKt.M0(k);
                    } else {
                        list = null;
                    }
                    if (TextUtils.isEmpty(Config.E0())) {
                        onlineMediaQueueManager.t(list2, D);
                        o2 = onlineMediaQueueManager.o(list2, D);
                        ref$IntRef.element = o2;
                    } else {
                        u = onlineMediaQueueManager.u(list2, list, D);
                        ref$IntRef.element = u;
                    }
                    dd8 dd8Var = dd8.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zd0.d(c61Var, nn1.c(), null, new AnonymousClass2(this.$playUrl, this.$insertMedias, this.$playPosition, this.$queryFrom, this.$isShowAddedCountToast, this.$addedCount, null), 2, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((OnlineMediaQueueManager$addPlayListToQueue$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
