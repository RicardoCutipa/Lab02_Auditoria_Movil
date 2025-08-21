package com.snaptube.premium.files.downloaded;

import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.e74;
import o.fh4;
import o.jv2;
import o.nn1;
import o.xd0;
import o.yp1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.downloaded.DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3", f = "DownloadedTaskFragment.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3 extends SuspendLambda implements jv2 {
    final /* synthetic */ TaskInfo $taskInfo;
    int label;
    final /* synthetic */ DownloadedTaskFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.files.downloaded.DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3$1", f = "DownloadedTaskFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ DownloadData $downloadData;
        int label;
        final /* synthetic */ DownloadedTaskFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DownloadedTaskFragment downloadedTaskFragment, DownloadData downloadData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = downloadedTaskFragment;
            this.$downloadData = downloadData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$downloadData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                this.this$0.a3(this.$downloadData);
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
    public DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3(TaskInfo taskInfo, DownloadedTaskFragment downloadedTaskFragment, Continuation<? super DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3> continuation) {
        super(2, continuation);
        this.$taskInfo = taskInfo;
        this.this$0 = downloadedTaskFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3(this.$taskInfo, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        LocalVideoAlbumInfo n;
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
            DownloadData g = yp1.a.g(this.$taskInfo);
            e74 q = ((VideoMyThingsCardModel) g.d()).q();
            if (q != null && (n = q.n()) != null) {
                n.initSubtitle();
            }
            fh4 c = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, g, null);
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
        return ((DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
