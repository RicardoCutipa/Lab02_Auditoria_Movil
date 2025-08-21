package com.snaptube.premium.uninstall;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.notification.a;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.tu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.uninstall.AppUninstallSurveyNotify$show$1", f = "AppUninstallSurveyNotify.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppUninstallSurveyNotify.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppUninstallSurveyNotify.kt\ncom/snaptube/premium/uninstall/AppUninstallSurveyNotify$show$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AppUninstallSurveyNotify.kt\ncom/snaptube/premium/uninstall/AppUninstallSurveyNotify\n*L\n1#1,117:1\n1#2:118\n79#3:119\n95#3:120\n*S KotlinDebug\n*F\n+ 1 AppUninstallSurveyNotify.kt\ncom/snaptube/premium/uninstall/AppUninstallSurveyNotify$show$1\n*L\n64#1:119\n64#1:120\n*E\n"})
/* loaded from: classes4.dex */
public final class AppUninstallSurveyNotify$show$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ NotificationCompat.e $builder;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $image;
    final /* synthetic */ tu2 $showCallback;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUninstallSurveyNotify$show$1(String str, NotificationCompat.e eVar, tu2 tu2Var, Context context, Continuation<? super AppUninstallSurveyNotify$show$1> continuation) {
        super(2, continuation);
        this.$image = str;
        this.$builder = eVar;
        this.$showCallback = tu2Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AppUninstallSurveyNotify$show$1(this.$image, this.$builder, this.$showCallback, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Bitmap bitmap;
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
            String str = this.$image;
            if (str != null) {
                Context context = this.$context;
                AppUninstallSurveyNotify appUninstallSurveyNotify = AppUninstallSurveyNotify.a;
                CoroutineDispatcher b = nn1.b();
                AppUninstallSurveyNotify$loadImageForNotify$2 appUninstallSurveyNotify$loadImageForNotify$2 = new AppUninstallSurveyNotify$loadImageForNotify$2(context, str, null);
                this.label = 1;
                obj = xd0.g(b, appUninstallSurveyNotify$loadImageForNotify$2, this);
                if (obj == f) {
                    return f;
                }
            } else {
                bitmap = null;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.$builder.I(new NotificationCompat.b().i(bitmap).h(null));
                }
                a aVar = a.a;
                Notification c = this.$builder.c();
                cr3.e(c, "builder.build()");
                aVar.d(12441, c);
                this.$showCallback.invoke();
                return dd8.a;
            }
        }
        bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.$builder.I(new NotificationCompat.b().i(bitmap).h(null));
        }
        a aVar2 = a.a;
        Notification c2 = this.$builder.c();
        cr3.e(c2, "builder.build()");
        aVar2.d(12441, c2);
        this.$showCallback.invoke();
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AppUninstallSurveyNotify$show$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
