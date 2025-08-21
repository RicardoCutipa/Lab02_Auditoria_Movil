package o;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class zy7 implements Iterable {
    public final ArrayList a = new ArrayList();
    public final Context b;

    /* loaded from: classes.dex */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    public zy7(Context context) {
        this.b = context;
    }

    public static zy7 e(Context context) {
        return new zy7(context);
    }

    public zy7 a(Intent intent) {
        this.a.add(intent);
        return this;
    }

    public zy7 b(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.b.getPackageManager());
        }
        if (component != null) {
            d(component);
        }
        a(intent);
        return this;
    }

    public zy7 c(Activity activity) {
        Intent intent;
        if (activity instanceof a) {
            intent = ((a) activity).getSupportParentActivityIntent();
        } else {
            intent = null;
        }
        if (intent == null) {
            intent = b25.a(activity);
        }
        if (intent != null) {
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(this.b.getPackageManager());
            }
            d(component);
            a(intent);
        }
        return this;
    }

    public zy7 d(ComponentName componentName) {
        int size = this.a.size();
        try {
            Intent b = b25.b(this.b, componentName);
            while (b != null) {
                this.a.add(size, b);
                b = b25.b(this.b, b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public Intent f(int i) {
        return (Intent) this.a.get(i);
    }

    public int g() {
        return this.a.size();
    }

    public void h() {
        i(null);
    }

    public void i(Bundle bundle) {
        if (!this.a.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.a.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.startActivities(this.b, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.b.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.a.iterator();
    }
}
