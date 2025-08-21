package com.wandoujia.base.utils;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.common.internal.BaseGmsClient;
import o.cr3;
import o.dd8;
import o.k6;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public abstract class ResultFragmentKt {
    public static final ResultFragment a(FragmentManager fragmentManager) {
        cr3.f(fragmentManager, "fragmentManager");
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("ResultFragment");
        if (findFragmentByTag != null) {
            return (ResultFragment) findFragmentByTag;
        }
        ResultFragment resultFragment = new ResultFragment();
        fragmentManager.beginTransaction().add(resultFragment, "ResultFragment").commitNowAllowingStateLoss();
        return resultFragment;
    }

    public static final void b(final FragmentActivity fragmentActivity, Class cls, Bundle bundle, k6 k6Var, final vu2 vu2Var, final tu2 tu2Var) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        cr3.e(supportFragmentManager, "this.supportFragmentManager");
        ResultFragment a = a(supportFragmentManager);
        a.O2(cls);
        a.N2(new vu2() { // from class: com.wandoujia.base.utils.ResultFragmentKt$internalStartActivityForResult$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Intent) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Intent intent) {
                Fragment findFragmentByTag = FragmentActivity.this.getSupportFragmentManager().findFragmentByTag("ResultFragment");
                if (findFragmentByTag != null) {
                    FragmentActivity.this.getSupportFragmentManager().beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
                }
                vu2Var.invoke(intent);
            }
        });
        a.M2(new tu2() { // from class: com.wandoujia.base.utils.ResultFragmentKt$internalStartActivityForResult$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m366invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m366invoke() {
                Fragment findFragmentByTag = FragmentActivity.this.getSupportFragmentManager().findFragmentByTag("ResultFragment");
                if (findFragmentByTag != null) {
                    FragmentActivity.this.getSupportFragmentManager().beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
                }
                tu2Var.invoke();
            }
        });
        a.K2(bundle, k6Var);
    }

    public static final void c(AppCompatActivity appCompatActivity, int i, PendingIntent pendingIntent, vu2 vu2Var, tu2 tu2Var) {
        cr3.f(appCompatActivity, "<this>");
        cr3.f(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        cr3.f(vu2Var, "onSuccess");
        cr3.f(tu2Var, "onFail");
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", i);
        bundle.putInt("start_type", 3);
        bundle.putParcelable(CloudMessagingReceiver.IntentKeys.PENDING_INTENT, pendingIntent);
        b(appCompatActivity, null, bundle, null, vu2Var, tu2Var);
    }
}
