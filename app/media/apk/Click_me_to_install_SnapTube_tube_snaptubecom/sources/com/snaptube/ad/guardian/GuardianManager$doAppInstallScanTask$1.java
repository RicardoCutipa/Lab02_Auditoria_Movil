package com.snaptube.ad.guardian;

import android.app.Application;
import android.content.Context;
import com.snaptube.ad.guardian.GuardianManager$activityLifecycleCallbacks$2;
import com.snaptube.ad.guardian.entity.InstallingConfig;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.guardian.GuardianManager$doAppInstallScanTask$1", f = "GuardianManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGuardianManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuardianManager.kt\ncom/snaptube/ad/guardian/GuardianManager$doAppInstallScanTask$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
/* loaded from: classes3.dex */
public final class GuardianManager$doAppInstallScanTask$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ GuardianManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuardianManager$doAppInstallScanTask$1(GuardianManager guardianManager, Continuation<? super GuardianManager$doAppInstallScanTask$1> continuation) {
        super(2, continuation);
        this.this$0 = guardianManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GuardianManager$doAppInstallScanTask$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Context g;
        String m;
        InstallingConfig installingConfig;
        InstallingConfig installingConfig2;
        long j;
        Context g2;
        String str;
        InstallingConfig installingConfig3;
        Integer num;
        InstallingConfig installingConfig4;
        boolean j2;
        InstallingConfig installingConfig5;
        Context g3;
        GuardianManager$activityLifecycleCallbacks$2.AnonymousClass1 f;
        Context g4;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            GuardianManager guardianManager = this.this$0;
            GuardianUtils guardianUtils = GuardianUtils.INSTANCE;
            guardianManager.c = guardianUtils.getInstallStartPackageNameList();
            GuardianManager guardianManager2 = this.this$0;
            g = guardianManager2.g();
            cr3.e(g, "context");
            String selfbuildAdUrl = GlobalConfig.getSelfbuildAdUrl(TrackConstant.CONFIG_INSTALL_API_PATH);
            cr3.e(selfbuildAdUrl, "getSelfbuildAdUrl(TrackC….CONFIG_INSTALL_API_PATH)");
            m = guardianManager2.m(g, selfbuildAdUrl);
            installingConfig = this.this$0.c;
            if (installingConfig != null) {
                installingConfig2 = this.this$0.c;
                if (installingConfig2 != null) {
                    j = installingConfig2.getNextRequestTimestamp();
                } else {
                    j = 0;
                }
                if (System.currentTimeMillis() > j) {
                    g2 = this.this$0.g();
                    Context applicationContext = g2.getApplicationContext();
                    cr3.e(applicationContext, "context.applicationContext");
                    InstallingConfig doRequestPackageNameConfig$default = GuardianUtils.doRequestPackageNameConfig$default(guardianUtils, applicationContext, m, 0, 4, null);
                    if (doRequestPackageNameConfig$default != null) {
                        this.this$0.c = doRequestPackageNameConfig$default;
                    }
                }
            } else {
                GuardianManager guardianManager3 = this.this$0;
                g4 = guardianManager3.g();
                Context applicationContext2 = g4.getApplicationContext();
                cr3.e(applicationContext2, "context.applicationContext");
                guardianManager3.c = GuardianUtils.doRequestPackageNameConfig$default(guardianUtils, applicationContext2, m, 0, 4, null);
            }
            this.this$0.k();
            str = this.this$0.a;
            installingConfig3 = this.this$0.c;
            Integer num2 = null;
            if (installingConfig3 != null) {
                num = installingConfig3.getType();
            } else {
                num = null;
            }
            ProductionEnv.debugLog(str, "strategyType = " + num);
            GuardianManager guardianManager4 = this.this$0;
            installingConfig4 = guardianManager4.c;
            j2 = guardianManager4.j(installingConfig4);
            if (j2) {
                installingConfig5 = this.this$0.c;
                if (installingConfig5 != null) {
                    num2 = installingConfig5.getType();
                }
                if (num2 != null && num2.intValue() == 1) {
                    this.this$0.o();
                } else if (num2 != null && num2.intValue() == 2) {
                    this.this$0.h = true;
                } else {
                    return dd8.a;
                }
                g3 = this.this$0.g();
                Context applicationContext3 = g3.getApplicationContext();
                cr3.d(applicationContext3, "null cannot be cast to non-null type android.app.Application");
                f = this.this$0.f();
                ((Application) applicationContext3).registerActivityLifecycleCallbacks(f);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((GuardianManager$doAppInstallScanTask$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
