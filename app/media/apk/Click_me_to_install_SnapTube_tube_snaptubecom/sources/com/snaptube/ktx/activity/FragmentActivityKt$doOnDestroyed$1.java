package com.snaptube.ktx.activity;

import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.j24;
import o.vu2;
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/snaptube/ktx/activity/FragmentActivityKt$doOnDestroyed$1", "Landroidx/lifecycle/g;", "Lo/j24;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lo/dd8;", "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "kotlin-standard_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFragmentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt$doOnDestroyed$1\n*L\n1#1,49:1\n*E\n"})
/* loaded from: classes3.dex */
public final class FragmentActivityKt$doOnDestroyed$1 implements g {
    public final /* synthetic */ vu2 a;
    public final /* synthetic */ FragmentActivity b;

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.a.invoke(this.b);
            j24Var.getLifecycle().d(this);
        }
    }
}
