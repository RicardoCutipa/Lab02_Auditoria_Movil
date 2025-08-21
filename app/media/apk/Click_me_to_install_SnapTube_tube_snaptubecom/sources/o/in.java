package o;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.view.a;
import o.ey3;
/* loaded from: classes.dex */
public class in extends py0 implements sm {
    private AppCompatDelegate mDelegate;
    private final ey3.a mKeyDispatcher;

    public in(@NonNull Context context, int i) {
        super(context, e(context, i));
        this.mKeyDispatcher = new ey3.a() { // from class: o.hn
            @Override // o.ey3.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return in.this.superDispatchKeyEvent(keyEvent);
            }
        };
        AppCompatDelegate delegate = getDelegate();
        delegate.R(e(context, i));
        delegate.z(null);
    }

    private static int e(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
            return typedValue.resourceId;
        }
        return i;
    }

    @Override // o.py0, android.app.Dialog
    public void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().c(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return ey3.e(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    @Nullable
    public <T extends View> T findViewById(@IdRes int i) {
        return (T) getDelegate().k(i);
    }

    @NonNull
    public AppCompatDelegate getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AppCompatDelegate.i(this, this);
        }
        return this.mDelegate;
    }

    public ActionBar getSupportActionBar() {
        return getDelegate().t();
    }

    @Override // android.app.Dialog
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        getDelegate().v();
    }

    @Override // o.py0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().u();
        super.onCreate(bundle);
        getDelegate().z(bundle);
    }

    @Override // o.py0, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().F();
    }

    @Override // o.sm
    @Nullable
    public androidx.appcompat.view.a onWindowStartingSupportActionMode(a.InterfaceC0002a interfaceC0002a) {
        return null;
    }

    @Override // o.py0, android.app.Dialog
    public void setContentView(@LayoutRes int i) {
        getDelegate().K(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().S(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().I(i);
    }

    @Override // o.py0, android.app.Dialog
    public void setContentView(@NonNull View view) {
        getDelegate().L(view);
    }

    @Override // o.py0, android.app.Dialog
    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().M(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        getDelegate().S(getContext().getString(i));
    }

    @Override // o.sm
    public void onSupportActionModeFinished(androidx.appcompat.view.a aVar) {
    }

    @Override // o.sm
    public void onSupportActionModeStarted(androidx.appcompat.view.a aVar) {
    }
}
