package o;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes4.dex */
public class y67 {
    public final int a;
    public final int b;
    public final ResolveInfo c;
    public String d;
    public String e;

    public y67(int i, int i2) {
        this(i, i2, null);
    }

    public String a() {
        if (this.c != null) {
            return b();
        }
        if (this.b > 0) {
            return PhoenixApplication.y().getString(this.b);
        }
        return null;
    }

    public String b() {
        String str;
        ActivityInfo activityInfo;
        if (TextUtils.isEmpty(this.e)) {
            ResolveInfo resolveInfo = this.c;
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                str = activityInfo.name;
            } else {
                str = null;
            }
            this.e = str;
        }
        return this.e;
    }

    public String c(PackageManager packageManager) {
        ActivityInfo activityInfo;
        ApplicationInfo applicationInfo;
        ResolveInfo resolveInfo = this.c;
        if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && (applicationInfo = activityInfo.applicationInfo) != null) {
            return applicationInfo.loadLabel(packageManager).toString();
        }
        return null;
    }

    public String d(PackageManager packageManager) {
        ResolveInfo resolveInfo = this.c;
        if (resolveInfo != null) {
            return resolveInfo.loadLabel(packageManager).toString();
        }
        return null;
    }

    public String e() {
        String str;
        ActivityInfo activityInfo;
        if (TextUtils.isEmpty(this.d)) {
            ResolveInfo resolveInfo = this.c;
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                str = activityInfo.packageName;
            } else {
                str = null;
            }
            this.d = str;
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y67 y67Var = (y67) obj;
        if (this.a != y67Var.a || this.b != y67Var.b) {
            return false;
        }
        ResolveInfo resolveInfo = this.c;
        if (resolveInfo == null ? y67Var.c != null : !resolveInfo.equals(y67Var.c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? y67Var.d != null : !str.equals(y67Var.d)) {
            return false;
        }
        String str2 = this.e;
        String str3 = y67Var.e;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public Drawable f(Context context) {
        ResolveInfo resolveInfo = this.c;
        if (resolveInfo != null) {
            return resolveInfo.loadIcon(context.getPackageManager());
        }
        if (this.a > 0) {
            return context.getResources().getDrawable(this.a);
        }
        return null;
    }

    public boolean g(boolean z) {
        if (z) {
            if (TextUtils.isEmpty(e()) || TextUtils.isEmpty(b())) {
                return false;
            }
            return true;
        }
        PackageManager packageManager = PhoenixApplication.y().getPackageManager();
        if ((TextUtils.isEmpty(c(packageManager)) || TextUtils.isEmpty(d(packageManager)) || TextUtils.isEmpty(b()) || TextUtils.isEmpty(e())) && this.b != R.string.share_copy_url) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = ((this.a * 31) + this.b) * 31;
        ResolveInfo resolveInfo = this.c;
        int i4 = 0;
        if (resolveInfo != null) {
            i = resolveInfo.hashCode();
        } else {
            i = 0;
        }
        int i5 = (i3 + i) * 31;
        String str = this.d;
        if (str != null) {
            i2 = str.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str2 = this.e;
        if (str2 != null) {
            i4 = str2.hashCode();
        }
        return i6 + i4;
    }

    public String toString() {
        return "ShareDest{iconRes=" + this.a + ", label=" + this.b + ", info=" + this.c + ", packageName='" + this.d + "', activityName='" + this.e + "'}";
    }

    public y67(int i, int i2, ResolveInfo resolveInfo) {
        this(i, i2, resolveInfo, null, null);
    }

    public y67(String str, String str2) {
        this(0, 0, null, str, str2);
    }

    public y67(int i, int i2, ResolveInfo resolveInfo, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = resolveInfo;
        this.d = str;
        this.e = str2;
    }
}
