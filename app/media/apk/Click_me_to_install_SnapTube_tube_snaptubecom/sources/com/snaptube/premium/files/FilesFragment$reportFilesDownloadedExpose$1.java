package com.snaptube.premium.files;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.vi2;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.FilesFragment$reportFilesDownloadedExpose$1", f = "FilesFragment.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class FilesFragment$reportFilesDownloadedExpose$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ FilesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesFragment$reportFilesDownloadedExpose$1(FilesFragment filesFragment, Continuation<? super FilesFragment$reportFilesDownloadedExpose$1> continuation) {
        super(2, continuation);
        this.this$0 = filesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FilesFragment$reportFilesDownloadedExpose$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FilesViewModel h3;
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
            this.label = 1;
            if (yi1.a(200L, this) == f) {
                return f;
            }
        }
        h3 = this.this$0.h3();
        if (!h3.g0()) {
            vi2.f();
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FilesFragment$reportFilesDownloadedExpose$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
