package com.dayuwuxian.clean.photo.scan;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import o.c61;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/dayuwuxian/clean/photo/scan/ScreenShotsScanWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo/c61;", "coroutineScope", "j", "(Lo/c61;)Landroidx/work/ListenableWorker$a;", "d", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "e", "Z", "isRunning", "()Z", "setRunning", "(Z)V", f.c, "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class ScreenShotsScanWorker extends CoroutineWorker {
    public static final a f = new a(null);
    public static boolean g;
    public final Context d;
    public boolean e;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final void a(boolean z) {
            ScreenShotsScanWorker.g = z;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotsScanWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        cr3.f(context, "context");
        cr3.f(workerParameters, SnapAdConstants.KEY_PARAMS);
        this.d = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$1
            if (r0 == 0) goto L13
            r0 = r6
            com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$1 r0 = (com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$1 r0 = new com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.c.b(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.c.b(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = o.nn1.b()
            com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$2 r2 = new com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = o.xd0.g(r6, r2, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            java.lang.String r0 = "override suspend fun doW…        }\n        }\n    }"
            o.cr3.e(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isRunning() {
        return this.e;
    }

    public final ListenableWorker.a j(c61 c61Var) {
        String i = getInputData().i("from");
        if (i == null) {
            i = "normal";
        }
        ScreenShotsScanManager.a.m(this.d, i);
        ListenableWorker.a c = ListenableWorker.a.c();
        cr3.e(c, "success()");
        return c;
    }

    public final void setRunning(boolean z) {
        this.e = z;
    }
}
