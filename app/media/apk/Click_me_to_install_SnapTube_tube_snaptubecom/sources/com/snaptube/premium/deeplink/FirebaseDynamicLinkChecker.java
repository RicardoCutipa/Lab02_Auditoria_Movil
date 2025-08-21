package com.snaptube.premium.deeplink;

import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.premium.activity.DeepLinkActivity;
import com.snaptube.premium.deeplink.FirebaseDynamicLinkChecker;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.models.carousel.ActionType;
import kotlin.Metadata;
import o.bk2;
import o.cr3;
import o.j24;
import o.nf1;
import o.vn5;
import o.vu2;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\n2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/snaptube/premium/deeplink/FirebaseDynamicLinkChecker;", "Landroidx/lifecycle/g;", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "Lo/j24;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lo/dd8;", "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "Lo/vn5;", "data", "n", "(Lo/vn5;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "i", "(Ljava/lang/Exception;)V", h.a, "()V", "Landroid/net/Uri;", ActionType.LINK, "g", "(Landroid/net/Uri;)V", "a", "Landroidx/fragment/app/FragmentActivity;", "b", "Landroid/net/Uri;", "mPendingLink", c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FirebaseDynamicLinkChecker implements g {
    public static final a c = new a(null);
    public final FragmentActivity a;
    public Uri b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentActivity fragmentActivity) {
            cr3.f(fragmentActivity, "activity");
            fragmentActivity.getLifecycle().a(new FirebaseDynamicLinkChecker(fragmentActivity));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public FirebaseDynamicLinkChecker(FragmentActivity fragmentActivity) {
        cr3.f(fragmentActivity, "mActivity");
        this.a = fragmentActivity;
    }

    public static final void f(FragmentActivity fragmentActivity) {
        c.a(fragmentActivity);
    }

    public static final void o(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void g(Uri uri) {
        this.a.getLifecycle().d(this);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.setClass(this.a, DeepLinkActivity.class);
        this.a.startActivity(intent);
    }

    public final void h() {
        ProductionEnv.debugLog("deeplink", "Fetch dynamic link canceled");
        this.a.getLifecycle().d(this);
    }

    public final void i(Exception exc) {
        String message = exc.getMessage();
        ProductionEnv.debugLog("deeplink", "Fetch dynamic link failed. message: " + message);
        exc.printStackTrace();
        this.a.getLifecycle().d(this);
    }

    public final void n(vn5 vn5Var) {
        Uri a2;
        if (vn5Var != null && (a2 = vn5Var.a()) != null) {
            if (this.a.getLifecycle().b() != Lifecycle.State.RESUMED) {
                this.b = a2;
            } else {
                g(a2);
            }
        }
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        int i = b.a[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    j24Var.getLifecycle().d(this);
                    return;
                }
                return;
            }
            Uri uri = this.b;
            if (uri != null) {
                cr3.c(uri);
                g(uri);
                this.b = null;
                return;
            }
            return;
        }
        Task a2 = bk2.b().a(this.a.getIntent());
        FragmentActivity fragmentActivity = this.a;
        final FirebaseDynamicLinkChecker$onStateChanged$1 firebaseDynamicLinkChecker$onStateChanged$1 = new FirebaseDynamicLinkChecker$onStateChanged$1(this);
        a2.addOnSuccessListener(fragmentActivity, new OnSuccessListener() { // from class: o.xj2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseDynamicLinkChecker.o(vu2.this, obj);
            }
        }).addOnFailureListener(this.a, new OnFailureListener() { // from class: o.yj2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                FirebaseDynamicLinkChecker.this.i(exc);
            }
        }).addOnCanceledListener(this.a, new OnCanceledListener() { // from class: o.zj2
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                FirebaseDynamicLinkChecker.this.h();
            }
        });
    }
}
