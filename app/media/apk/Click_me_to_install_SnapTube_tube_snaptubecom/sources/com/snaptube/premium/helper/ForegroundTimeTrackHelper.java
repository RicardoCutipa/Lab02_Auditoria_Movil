package com.snaptube.premium.helper;

import android.os.SystemClock;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0005J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "Lo/jg1;", "Lo/j24;", "lifecycleOwner", "<init>", "(Lo/j24;)V", "owner", "Lo/dd8;", "M", "F", "", "a", "()J", c.a, "()V", "J", "start", "b", "totalTime", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ForegroundTimeTrackHelper implements jg1 {
    public long a;
    public long b;

    public ForegroundTimeTrackHelper(j24 j24Var) {
        cr3.f(j24Var, "lifecycleOwner");
        this.a = -1L;
        j24Var.getLifecycle().a(this);
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        cr3.f(j24Var, "owner");
        c();
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        this.a = SystemClock.elapsedRealtime();
    }

    public final long a() {
        c();
        return this.b / 1000;
    }

    public final void c() {
        if (this.a != -1) {
            this.b += SystemClock.elapsedRealtime() - this.a;
            this.a = -1L;
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }
}
