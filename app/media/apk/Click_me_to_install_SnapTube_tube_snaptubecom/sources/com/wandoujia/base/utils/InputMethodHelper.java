package com.wandoujia.base.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import o.i24;
@TargetApi(14)
/* loaded from: classes4.dex */
public class InputMethodHelper implements i24 {
    public ViewTreeObserver.OnGlobalLayoutListener a;
    public c b;
    public Rect c;
    public Rect d;
    public Activity e;

    /* loaded from: classes4.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z;
            Rect i = InputMethodHelper.i(this.a);
            if (InputMethodHelper.this.d == null) {
                InputMethodHelper.this.d = new Rect(i);
            }
            InputMethodHelper.this.d.top = i.bottom;
            InputMethodHelper.this.d.bottom = InputMethodHelper.this.c.bottom;
            if (InputMethodHelper.this.b != null) {
                c cVar = InputMethodHelper.this.b;
                Rect rect = InputMethodHelper.this.d;
                if (InputMethodHelper.this.d.height() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                cVar.a(rect, z);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends FragmentManager.FragmentLifecycleCallbacks {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ InputMethodHelper b;

        public b(Fragment fragment, InputMethodHelper inputMethodHelper) {
            this.a = fragment;
            this.b = inputMethodHelper;
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.a && fragment.getActivity() != null) {
                this.b.n(fragment.getActivity());
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (fragment == this.a) {
                this.b.o(fragment.getActivity());
                fragment.getFragmentManager().unregisterFragmentLifecycleCallbacks(this);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(Rect rect, boolean z);
    }

    public InputMethodHelper(c cVar) {
        this.b = cVar;
    }

    public static void h(Fragment fragment, c cVar) {
        if (fragment == null) {
            return;
        }
        InputMethodHelper inputMethodHelper = new InputMethodHelper(cVar);
        if (fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().registerFragmentLifecycleCallbacks(new b(fragment, inputMethodHelper), false);
        }
    }

    public static Rect i(View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        this.c = i(decorView);
        this.a = new a(decorView);
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.a);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onStart() {
        n(this.e);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onStop() {
        o(this.e);
    }

    public final void o(Activity activity) {
        if (this.b != null) {
            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.a);
        }
    }
}
