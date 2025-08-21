package com.snaptube.premium.uninstall;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.xi6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lo/c61;)Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.uninstall.AppUninstallSurveyNotify$loadImageForNotify$2", f = "AppUninstallSurveyNotify.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppUninstallSurveyNotify.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppUninstallSurveyNotify.kt\ncom/snaptube/premium/uninstall/AppUninstallSurveyNotify$loadImageForNotify$2\n*L\n1#1,117:1\n*E\n"})
/* loaded from: classes4.dex */
public final class AppUninstallSurveyNotify$loadImageForNotify$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUninstallSurveyNotify$loadImageForNotify$2(Context context, String str, Continuation<? super AppUninstallSurveyNotify$loadImageForNotify$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AppUninstallSurveyNotify$loadImageForNotify$2(this.$context, this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            try {
                return (Bitmap) a.v(this.$context).c().Q0(this.$url).a(xi6.B0(400, 225).c()).V0().get();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super Bitmap> continuation) {
        return ((AppUninstallSurveyNotify$loadImageForNotify$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
