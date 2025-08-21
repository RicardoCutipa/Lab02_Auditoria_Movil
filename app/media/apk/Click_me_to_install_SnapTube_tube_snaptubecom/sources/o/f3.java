package o;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class f3 {
    @Nullable
    private final Object a;

    @RequiresApi(16)
    /* loaded from: classes.dex */
    public static class a extends AccessibilityNodeProvider {
        final f3 a;

        public a(f3 f3Var) {
            this.a = f3Var;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            e3 b = this.a.b(i);
            if (b == null) {
                return null;
            }
            return b.J0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<e3> c = this.a.c(str, i);
            if (c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(c.get(i2).J0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.a.f(i, i2, bundle);
        }
    }

    @RequiresApi(19)
    /* loaded from: classes.dex */
    public static class b extends a {
        public b(f3 f3Var) {
            super(f3Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            e3 d = this.a.d(i);
            if (d == null) {
                return null;
            }
            return d.J0();
        }
    }

    @RequiresApi(26)
    /* loaded from: classes.dex */
    public static class c extends b {
        public c(f3 f3Var) {
            super(f3Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.a.a(i, e3.K0(accessibilityNodeInfo), str, bundle);
        }
    }

    public f3() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new c(this);
        } else {
            this.a = new b(this);
        }
    }

    @Nullable
    public e3 b(int i) {
        return null;
    }

    @Nullable
    public List<e3> c(@NonNull String str, int i) {
        return null;
    }

    @Nullable
    public e3 d(int i) {
        return null;
    }

    @Nullable
    public Object e() {
        return this.a;
    }

    public boolean f(int i, int i2, @Nullable Bundle bundle) {
        return false;
    }

    public f3(@Nullable Object obj) {
        this.a = obj;
    }

    public void a(int i, @NonNull e3 e3Var, @NonNull String str, @Nullable Bundle bundle) {
    }
}
