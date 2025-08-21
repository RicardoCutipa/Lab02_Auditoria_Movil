package com.snaptube.premium.app.task;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.dialog.TestSuitFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.dd8;
import o.ee1;
import o.g6;
import o.tu2;
import o.w27;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SensorInitTask$run$2 extends Lambda implements tu2 {
    public static final SensorInitTask$run$2 INSTANCE = new SensorInitTask$run$2();

    public SensorInitTask$run$2() {
        super(0);
    }

    public static final void b() {
        FragmentActivity fragmentActivity;
        Activity f = g6.f();
        if (f instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) f;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            new TestSuitFragment().G2(fragmentActivity.getSupportFragmentManager());
        }
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m131invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m131invoke() {
        ee1.c = true;
        w27.b().a(new w27.a() { // from class: com.snaptube.premium.app.task.b
            @Override // o.w27.a
            public final void onShake() {
                SensorInitTask$run$2.b();
            }
        });
        w27.b().c();
    }
}
