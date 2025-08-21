package o;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
/* loaded from: classes3.dex */
public class cq3 {
    public static final String a = "cq3";

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            RxBus.d().h(this.a, this.b, this.c);
        }
    }

    public static void a(Activity activity, Intent intent) {
        if (!bq3.a(intent.getAction())) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("action not supported: " + dq3.a(intent)));
            return;
        }
        String str = a;
        ProductionEnv.debugLog(str, "fireTopIntent: Top intent= " + dq3.a(intent));
        if (e(intent.getAction())) {
            g(intent);
        } else {
            NavigationManager.q1(activity, intent);
        }
    }

    public static void b(Activity activity, String str) {
        String str2 = a;
        ProductionEnv.debugLog(str2, "handleIntentStack: activity=" + activity.getLocalClassName() + ", currentTime= " + str);
        Intent intent = activity.getIntent();
        if (!c(intent)) {
            return;
        }
        Intent f = f(intent);
        while (f != null && !d(f)) {
            f.setExtrasClassLoader(PhoenixApplication.y().getClassLoader());
            if (!TextUtils.equals(str, f.getStringExtra("trigger_time"))) {
                bq3.b(intent, f);
                return;
            }
            Intent f2 = f(intent);
            if (f2 != null && d(f2)) {
                h(intent, f);
                a(activity, f);
                return;
            }
            a(activity, f);
            f = f2;
        }
    }

    public static boolean c(Intent intent) {
        if (intent == null) {
            return false;
        }
        intent.setExtrasClassLoader(PhoenixApplication.y().getClassLoader());
        try {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("intent_stack");
            if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(e.getMessage() + ", Intent: " + dq3.a(intent)));
            return false;
        }
    }

    public static boolean d(Intent intent) {
        return TextUtils.equals(intent.getAction(), "activity_border");
    }

    public static boolean e(String str) {
        return TextUtils.equals(str, "send_rxbus_event");
    }

    public static Intent f(Intent intent) {
        if (intent == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("intent is null"));
            return null;
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("intent_stack");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            return null;
        }
        Parcelable parcelable = (Parcelable) parcelableArrayListExtra.get(parcelableArrayListExtra.size() - 1);
        if (!(parcelable instanceof Intent)) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("parcelable is not an Intent"));
            return null;
        }
        Intent intent2 = new Intent((Intent) parcelable);
        parcelableArrayListExtra.remove(parcelableArrayListExtra.size() - 1);
        String str = a;
        ProductionEnv.debugLog(str, "pop: Top intent= " + dq3.a(intent2));
        return intent2;
    }

    public static void g(Intent intent) {
        int intExtra = intent.getIntExtra("extra_rxbus_event", -1);
        if (intExtra == -1) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("RxBus event not set"));
            return;
        }
        new Handler().postDelayed(new a(intExtra, intent.getStringExtra("extra_rxbus_str1"), intent.getStringExtra("extra_rxbus_str2")), intent.getLongExtra("extra_rxbus_delay", 0L));
    }

    public static void h(Intent intent, Intent intent2) {
        String str = a;
        ProductionEnv.debugLog(str, "transferStack: source intent= " + dq3.a(intent));
        ProductionEnv.debugLog(str, "transferStack: destination intent= " + dq3.a(intent2));
        if (intent == null || intent2 == null || !c(intent)) {
            return;
        }
        if (c(intent2)) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("destination intent already has stack: " + dq3.a(intent2)));
            return;
        }
        intent2.putExtra("intent_stack", intent.getParcelableArrayListExtra("intent_stack"));
    }
}
