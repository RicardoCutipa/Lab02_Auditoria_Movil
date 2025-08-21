package com.snaptube.premium.choosepath;

import android.util.Pair;
import com.wandoujia.download.utils.StorageUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.ap7;
import o.c61;
import o.cr3;
import o.cz4;
import o.dd8;
import o.dr3;
import o.fh4;
import o.jv2;
import o.nc0;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$initRootStorage$1", f = "ChooseDownloadPathViewModel.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ChooseDownloadPathViewModel$initRootStorage$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ ChooseDownloadPathViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$initRootStorage$1$1", f = "ChooseDownloadPathViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$initRootStorage$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        int label;
        final /* synthetic */ ChooseDownloadPathViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChooseDownloadPathViewModel chooseDownloadPathViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chooseDownloadPathViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                this.this$0.o0();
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
    public ChooseDownloadPathViewModel$initRootStorage$1(ChooseDownloadPathViewModel chooseDownloadPathViewModel, Continuation<? super ChooseDownloadPathViewModel$initRootStorage$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseDownloadPathViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseDownloadPathViewModel$initRootStorage$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        cz4 cz4Var;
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
            List<String> o2 = ap7.n().o();
            this.this$0.m0().clear();
            List m0 = this.this$0.m0();
            List j = StorageUtil.j();
            cr3.e(j, "getRootStoragePath()");
            m0.addAll(j);
            for (String str : o2) {
                List m02 = this.this$0.m0();
                Pair create = Pair.create(str, nc0.c(3));
                cr3.e(create, "create<String, Int>(\n   …_STORAGE_TYPE\n          )");
                m02.add(create);
            }
            cz4Var = this.this$0.b;
            cz4Var.m(this.this$0.m0());
            fh4 c = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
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
        return ((ChooseDownloadPathViewModel$initRootStorage$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
