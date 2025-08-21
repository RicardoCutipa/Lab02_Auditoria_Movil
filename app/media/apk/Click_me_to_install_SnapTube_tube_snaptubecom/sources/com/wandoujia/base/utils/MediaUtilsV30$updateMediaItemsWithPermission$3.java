package com.wandoujia.base.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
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
import o.tu2;
import o.vu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.wandoujia.base.utils.MediaUtilsV30$updateMediaItemsWithPermission$3", f = "MediaUtilsV30.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MediaUtilsV30$updateMediaItemsWithPermission$3 extends SuspendLambda implements jv2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ List<String> $filePaths;
    final /* synthetic */ tu2 $onFail;
    final /* synthetic */ tu2 $onSuccess;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.wandoujia.base.utils.MediaUtilsV30$updateMediaItemsWithPermission$3$1", f = "MediaUtilsV30.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.wandoujia.base.utils.MediaUtilsV30$updateMediaItemsWithPermission$3$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ List<Uri> $mediaList;
        final /* synthetic */ tu2 $onFail;
        final /* synthetic */ tu2 $onSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, List<Uri> list, tu2 tu2Var, tu2 tu2Var2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$mediaList = list;
            this.$onFail = tu2Var;
            this.$onSuccess = tu2Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.$mediaList, this.$onFail, this.$onSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                Activity activity = this.$activity;
                List<Uri> list = this.$mediaList;
                final tu2 tu2Var = this.$onSuccess;
                vu2 vu2Var = new vu2() { // from class: com.wandoujia.base.utils.MediaUtilsV30.updateMediaItemsWithPermission.3.1.1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Intent) obj2);
                        return dd8.a;
                    }

                    public final void invoke(@Nullable Intent intent) {
                        tu2 tu2Var2 = tu2.this;
                        if (tu2Var2 != null) {
                            tu2Var2.invoke();
                        }
                    }
                };
                tu2 tu2Var2 = this.$onFail;
                if (tu2Var2 == null) {
                    tu2Var2 = new tu2() { // from class: com.wandoujia.base.utils.MediaUtilsV30.updateMediaItemsWithPermission.3.1.2
                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m363invoke() {
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m363invoke();
                            return dd8.a;
                        }
                    };
                }
                MediaUtilsV30.i(activity, list, vu2Var, tu2Var2);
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
    public MediaUtilsV30$updateMediaItemsWithPermission$3(List<String> list, Activity activity, tu2 tu2Var, tu2 tu2Var2, Continuation<? super MediaUtilsV30$updateMediaItemsWithPermission$3> continuation) {
        super(2, continuation);
        this.$filePaths = list;
        this.$activity = activity;
        this.$onFail = tu2Var;
        this.$onSuccess = tu2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaUtilsV30$updateMediaItemsWithPermission$3(this.$filePaths, this.$activity, this.$onFail, this.$onSuccess, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List c;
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
            c = MediaUtilsV30.a.c(this.$filePaths, this.$activity);
            fh4 c2 = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activity, c, this.$onFail, this.$onSuccess, null);
            this.label = 1;
            if (xd0.g(c2, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MediaUtilsV30$updateMediaItemsWithPermission$3) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
