package o;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.Constants$ScionAnalytics$MessageType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!¨\u0006#"}, d2 = {"Lo/a49;", "Lo/x39;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "bounds", "Lo/dd8;", "i", "(Landroid/app/Activity;Landroid/graphics/Rect;)V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)I", "Landroid/view/Display;", Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION, "Landroid/view/DisplayCutout;", com.snaptube.player_guide.f.c, "(Landroid/view/Display;)Landroid/view/DisplayCutout;", "Lo/w39;", "a", "(Landroid/app/Activity;)Lo/w39;", "e", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "d", com.snaptube.player_guide.c.a, "b", "Landroid/graphics/Point;", com.mbridge.msdk.c.h.a, "(Landroid/view/Display;)Landroid/graphics/Point;", "", "Ljava/lang/String;", "TAG", "window_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public final class a49 implements x39 {
    @NotNull
    public static final a49 a = new a49();
    @NotNull
    private static final String b;

    static {
        String simpleName = a49.class.getSimpleName();
        cr3.e(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        b = simpleName;
    }

    private a49() {
    }

    @RequiresApi(28)
    @SuppressLint({"BanUncheckedReflection"})
    private final DisplayCutout f(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object newInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, newInstance);
            Field declaredField = newInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(newInstance);
            if (!y39.a(obj)) {
                return null;
            }
            return z39.a(obj);
        } catch (ClassNotFoundException e) {
            Log.w(b, e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w(b, e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w(b, e3);
            return null;
        } catch (NoSuchFieldException e4) {
            Log.w(b, e4);
            return null;
        } catch (NoSuchMethodException e5) {
            Log.w(b, e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.w(b, e6);
            return null;
        }
    }

    private final int g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void i(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    @NotNull
    public w39 a(@NotNull Activity activity) {
        Rect b2;
        cr3.f(activity, "activity");
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            b2 = x5.a.a(activity);
        } else if (i >= 29) {
            b2 = e(activity);
        } else if (i >= 28) {
            b2 = d(activity);
        } else if (i >= 24) {
            b2 = c(activity);
        } else {
            b2 = b(activity);
        }
        return new w39(b2);
    }

    @RequiresApi(14)
    @NotNull
    public final Rect b(@NotNull Activity activity) {
        int i;
        cr3.f(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        cr3.e(defaultDisplay, "defaultDisplay");
        Point h = h(defaultDisplay);
        Rect rect = new Rect();
        int i2 = h.x;
        if (i2 != 0 && (i = h.y) != 0) {
            rect.right = i2;
            rect.bottom = i;
        } else {
            defaultDisplay.getRectSize(rect);
        }
        return rect;
    }

    @RequiresApi(24)
    @NotNull
    public final Rect c(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!u5.a.a(activity)) {
            cr3.e(defaultDisplay, "defaultDisplay");
            Point h = h(defaultDisplay);
            int g = g(activity);
            int i = rect.bottom;
            if (i + g == h.y) {
                rect.bottom = i + g;
            } else {
                int i2 = rect.right;
                if (i2 + g == h.x) {
                    rect.right = i2 + g;
                }
            }
        }
        return rect;
    }

    @RequiresApi(28)
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    public final Rect d(@NotNull Activity activity) {
        DisplayCutout f;
        cr3.f(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (u5.a.a(activity)) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (invoke != null) {
                    rect.set((Rect) invoke);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (invoke2 != null) {
                    rect.set((Rect) invoke2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
            }
        } catch (IllegalAccessException e) {
            Log.w(b, e);
            i(activity, rect);
        } catch (NoSuchFieldException e2) {
            Log.w(b, e2);
            i(activity, rect);
        } catch (NoSuchMethodException e3) {
            Log.w(b, e3);
            i(activity, rect);
        } catch (InvocationTargetException e4) {
            Log.w(b, e4);
            i(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        on1 on1Var = on1.a;
        cr3.e(defaultDisplay, "currentDisplay");
        on1Var.a(defaultDisplay, point);
        u5 u5Var = u5.a;
        if (!u5Var.a(activity)) {
            int g = g(activity);
            int i = rect.bottom;
            if (i + g == point.y) {
                rect.bottom = i + g;
            } else {
                int i2 = rect.right;
                if (i2 + g == point.x) {
                    rect.right = i2 + g;
                } else if (rect.left == g) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !u5Var.a(activity) && (f = f(defaultDisplay)) != null) {
            int i3 = rect.left;
            tn1 tn1Var = tn1.a;
            if (i3 == tn1Var.b(f)) {
                rect.left = 0;
            }
            if (point.x - rect.right == tn1Var.c(f)) {
                rect.right += tn1Var.c(f);
            }
            if (rect.top == tn1Var.d(f)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == tn1Var.a(f)) {
                rect.bottom += tn1Var.a(f);
            }
        }
        return rect;
    }

    @RequiresApi(29)
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    public final Rect e(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (invoke != null) {
                return new Rect((Rect) invoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException e) {
            Log.w(b, e);
            return d(activity);
        } catch (NoSuchFieldException e2) {
            Log.w(b, e2);
            return d(activity);
        } catch (NoSuchMethodException e3) {
            Log.w(b, e3);
            return d(activity);
        } catch (InvocationTargetException e4) {
            Log.w(b, e4);
            return d(activity);
        }
    }

    @RequiresApi(14)
    @VisibleForTesting
    @NotNull
    public final Point h(@NotNull Display display) {
        cr3.f(display, Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION);
        Point point = new Point();
        on1.a.a(display, point);
        return point;
    }
}
