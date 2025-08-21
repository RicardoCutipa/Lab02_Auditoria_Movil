package com.snaptube.premium.files;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.snaptube.premium.configs.Config;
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
import o.vu2;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.FilesDialogHelper$tryShowCleanDialog$1", f = "FilesDialogHelper.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class FilesDialogHelper$tryShowCleanDialog$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $positionSource;
    int label;
    final /* synthetic */ FilesDialogHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesDialogHelper$tryShowCleanDialog$1(FilesDialogHelper filesDialogHelper, String str, Continuation<? super FilesDialogHelper$tryShowCleanDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = filesDialogHelper;
        this.$positionSource = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FilesDialogHelper$tryShowCleanDialog$1(this.this$0, this.$positionSource, continuation);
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
            this.label = 1;
            if (yi1.a(300L, this) == f) {
                return f;
            }
        }
        final FilesDialogHelper filesDialogHelper = this.this$0;
        final String str = this.$positionSource;
        filesDialogHelper.o(new vu2() { // from class: com.snaptube.premium.files.FilesDialogHelper$tryShowCleanDialog$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke(((Number) obj2).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                boolean m0;
                if (j / ((long) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) >= Config.R()) {
                    m0 = FilesDialogHelper.this.m0();
                    if (!m0) {
                        FilesDialogHelper.this.q0(j, str);
                        return;
                    } else {
                        ProductionEnv.d("FilesDialogHelper", "tryShowCleanDialog isCleanExposeIn24Hour = true");
                        return;
                    }
                }
                ProductionEnv.d("FilesDialogHelper", "tryShowCleanDialog junkSize < maxJunkSize");
            }
        });
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FilesDialogHelper$tryShowCleanDialog$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
