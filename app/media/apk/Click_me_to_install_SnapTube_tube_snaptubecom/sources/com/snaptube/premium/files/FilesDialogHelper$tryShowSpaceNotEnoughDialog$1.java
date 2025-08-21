package com.snaptube.premium.files;

import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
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
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.FilesDialogHelper$tryShowSpaceNotEnoughDialog$1", f = "FilesDialogHelper.kt", i = {}, l = {123, 135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class FilesDialogHelper$tryShowSpaceNotEnoughDialog$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ FilesDialogHelper this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.files.FilesDialogHelper$tryShowSpaceNotEnoughDialog$1$1", f = "FilesDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.files.FilesDialogHelper$tryShowSpaceNotEnoughDialog$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ TaskInfo $errorTaskInfo;
        int label;
        final /* synthetic */ FilesDialogHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FilesDialogHelper filesDialogHelper, TaskInfo taskInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = filesDialogHelper;
            this.$errorTaskInfo = taskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$errorTaskInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                this.this$0.u0(this.$errorTaskInfo.V);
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
    public FilesDialogHelper$tryShowSpaceNotEnoughDialog$1(FilesDialogHelper filesDialogHelper, Continuation<? super FilesDialogHelper$tryShowSpaceNotEnoughDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = filesDialogHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FilesDialogHelper$tryShowSpaceNotEnoughDialog$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FilesFragment filesFragment;
        boolean o0;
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
            this.label = 1;
            if (yi1.a(500L, this) == f) {
                return f;
            }
        }
        filesFragment = this.this$0.f;
        TaskInfo i3 = filesFragment.i3();
        if (i3 != null) {
            o0 = this.this$0.o0();
            if (o0) {
                ProductionEnv.d("FilesDialogHelper", "tryShowSpaceDialog isCleanIn24Hour = true");
                return dd8.a;
            }
            fh4 c = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, i3, null);
            this.label = 2;
            if (xd0.g(c, anonymousClass1, this) == f) {
                return f;
            }
            return dd8.a;
        }
        ProductionEnv.d("FilesDialogHelper", "tryShowSpaceDialog hasErrorTaskNotEnoughSpace = false");
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FilesDialogHelper$tryShowSpaceNotEnoughDialog$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
