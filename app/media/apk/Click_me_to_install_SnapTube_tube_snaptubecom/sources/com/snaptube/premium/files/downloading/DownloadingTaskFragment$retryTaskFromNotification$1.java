package com.snaptube.premium.files.downloading;

import com.phoenix.download.action.MyFilesRetryTaskAction;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.downloading.DownloadingTaskFragment$retryTaskFromNotification$1", f = "DownloadingTaskFragment.kt", i = {}, l = {Token.USE_STACK}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadingTaskFragment$retryTaskFromNotification$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Long $taskId;
    int label;
    final /* synthetic */ DownloadingTaskFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.files.downloading.DownloadingTaskFragment$retryTaskFromNotification$1$1", f = "DownloadingTaskFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.files.downloading.DownloadingTaskFragment$retryTaskFromNotification$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ TaskInfo $taskInfo;
        int label;
        final /* synthetic */ DownloadingTaskFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DownloadingTaskFragment downloadingTaskFragment, TaskInfo taskInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = downloadingTaskFragment;
            this.$taskInfo = taskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$taskInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                if (SocialLoginPopupFragment.A.a()) {
                    return dd8.a;
                }
                new MyFilesRetryTaskAction(this.this$0.getContext(), this.$taskInfo).execute();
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
    public DownloadingTaskFragment$retryTaskFromNotification$1(Long l, DownloadingTaskFragment downloadingTaskFragment, Continuation<? super DownloadingTaskFragment$retryTaskFromNotification$1> continuation) {
        super(2, continuation);
        this.$taskId = l;
        this.this$0 = downloadingTaskFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadingTaskFragment$retryTaskFromNotification$1(this.$taskId, this.this$0, continuation);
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
            TaskInfo x0 = TaskInfoDBUtils.x0(this.$taskId.longValue());
            if (x0 == null) {
                return dd8.a;
            }
            fh4 c = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, x0, null);
            this.label = 1;
            if (xd0.g(c, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DownloadingTaskFragment$retryTaskFromNotification$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
