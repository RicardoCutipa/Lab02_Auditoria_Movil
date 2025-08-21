package o;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class xm3 {

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ EditText a;

        public a(EditText editText) {
            this.a = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            xm3.d(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ EditText a;

        public b(EditText editText) {
            this.a = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            xm3.d(this.a);
        }
    }

    public static void a(Activity activity) {
        View view;
        if (activity != null) {
            view = activity.getCurrentFocus();
        } else {
            view = null;
        }
        if (view != null) {
            b(activity, view.getWindowToken());
        }
    }

    public static void b(Context context, IBinder iBinder) {
        InputMethodManager inputMethodManager;
        if (iBinder == null || context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
    }

    public static void c(View view) {
        if (view == null) {
            return;
        }
        view.clearFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.View] */
    public static void d(EditText editText) {
        boolean z;
        EditText editText2;
        Context context = editText.getContext();
        if (context == null) {
            return;
        }
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        EditText editText3 = null;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Method declaredMethod = inputMethodManager.getClass().getDeclaredMethod("getServedViewLocked", null);
                declaredMethod.setAccessible(true);
                editText2 = (View) declaredMethod.invoke(inputMethodManager, null);
            } else {
                Field declaredField = inputMethodManager.getClass().getDeclaredField("mServedView");
                declaredField.setAccessible(true);
                editText2 = (View) declaredField.get(inputMethodManager);
            }
            editText3 = editText2;
        } catch (Exception unused) {
        }
        if (editText3 != null && editText != editText3) {
            z = inputMethodManager.showSoftInput(editText3, 1);
        } else {
            z = false;
        }
        if (!z) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static void e(EditText editText) {
        if (editText == null) {
            return;
        }
        editText.post(new a(editText));
    }

    public static void f(EditText editText, long j) {
        if (editText == null) {
            return;
        }
        if (j <= 0) {
            d(editText);
        }
        editText.postDelayed(new b(editText), j);
    }
}
