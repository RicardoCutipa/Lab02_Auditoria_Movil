package com.snaptube.premium.playback.detail;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
import o.z5;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u00192\u00020\u0001:\u0001\u0010B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/snaptube/premium/playback/detail/OrientationStateSaver;", "Lo/jg1;", "Landroid/app/Activity;", "activity", "", "orientationRuntime", "<init>", "(Landroid/app/Activity;I)V", "Lo/j24;", "owner", "Lo/dd8;", "M", "(Lo/j24;)V", "F", "", SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN, "a", "(Z)V", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "b", "I", com.snaptube.player_guide.c.a, "savedOrientation", "d", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class OrientationStateSaver implements jg1 {
    public static final a d = new a(null);
    public final Activity a;
    public final int b;
    public int c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final OrientationStateSaver a(Fragment fragment, int i) {
            cr3.f(fragment, "fragment");
            FragmentActivity requireActivity = fragment.requireActivity();
            cr3.e(requireActivity, "fragment.requireActivity()");
            OrientationStateSaver orientationStateSaver = new OrientationStateSaver(requireActivity, i);
            fragment.getLifecycle().a(orientationStateSaver);
            return orientationStateSaver;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public OrientationStateSaver(Activity activity, int i) {
        cr3.f(activity, "activity");
        this.a = activity;
        this.b = i;
        this.c = -1;
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        int i;
        cr3.f(j24Var, "owner");
        if (this.c == this.a.getRequestedOrientation() || (i = this.c) == -1) {
            return;
        }
        z5.b(this.a, i);
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        int requestedOrientation = this.a.getRequestedOrientation();
        this.c = requestedOrientation;
        int i = this.b;
        if (i != requestedOrientation) {
            z5.b(this.a, i);
        }
    }

    public final void a(boolean z) {
        if (z) {
            z5.b(this.a, 1);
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
