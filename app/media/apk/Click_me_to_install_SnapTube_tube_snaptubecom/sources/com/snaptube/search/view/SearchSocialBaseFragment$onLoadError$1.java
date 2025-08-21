package com.snaptube.search.view;

import android.text.TextUtils;
import android.util.Log;
import com.snaptube.premium.search.plugin.log.SearchException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.py6;
import o.u18;
import o.yw6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.search.view.SearchSocialBaseFragment$onLoadError$1", f = "SearchSocialBaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SearchSocialBaseFragment$onLoadError$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Throwable $e;
    int label;
    final /* synthetic */ SearchSocialBaseFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSocialBaseFragment$onLoadError$1(Throwable th, SearchSocialBaseFragment searchSocialBaseFragment, Continuation<? super SearchSocialBaseFragment$onLoadError$1> continuation) {
        super(2, continuation);
        this.$e = th;
        this.this$0 = searchSocialBaseFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchSocialBaseFragment$onLoadError$1(this.$e, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        py6 py6Var;
        String str;
        String x5;
        String A5;
        String x52;
        String A52;
        String A53;
        int y5;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            String stackTraceString = Log.getStackTraceString(u18.c(this.$e));
            cr3.e(stackTraceString, "getStackTraceString(Thro…il.getOriginThrowable(e))");
            String c = yw6.c(stackTraceString);
            py6Var = this.this$0.w0;
            if (py6Var != null) {
                x52 = this.this$0.x5();
                A52 = this.this$0.A5();
                String B5 = this.this$0.B5();
                A53 = this.this$0.A5();
                SearchSocialBaseFragment searchSocialBaseFragment = this.this$0;
                y5 = searchSocialBaseFragment.y5(searchSocialBaseFragment.U4());
                cr3.e(c, "searchErrorType");
                py6Var.a(x52, A52, B5, A53, 0, y5, c, false);
            }
            Throwable th = this.$e;
            str = this.this$0.U;
            SearchException i = com.snaptube.search.b.i(th, !TextUtils.isEmpty(str));
            py6.a aVar = py6.b;
            String B52 = this.this$0.B5();
            x5 = this.this$0.x5();
            A5 = this.this$0.A5();
            cr3.e(i, "searchException");
            aVar.b(B52, x5, A5, i, c, stackTraceString);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchSocialBaseFragment$onLoadError$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
