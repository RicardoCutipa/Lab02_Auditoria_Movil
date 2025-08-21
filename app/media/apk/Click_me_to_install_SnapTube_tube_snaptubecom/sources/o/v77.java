package o;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.share.GenericFileProvider;
import com.snaptube.premium.share.SharePopupFragment;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class v77 {
    public SharePopupFragment.ShareType a;
    public f77 b;
    public y67 c;
    public String d;
    public List e;
    public List f;
    public Context g = PhoenixApplication.y();

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharePopupFragment.ShareType.values().length];
            a = iArr;
            try {
                iArr[SharePopupFragment.ShareType.TYPE_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_IMAGE_AND_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_SNAPTUBE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public v77(SharePopupFragment.ShareType shareType, f77 f77Var, String str) {
        this.a = shareType;
        this.b = f77Var;
        this.d = str;
    }

    public final String a(SharePopupFragment.ShareType shareType, f77 f77Var) {
        StringBuilder sb = new StringBuilder();
        int i = a.a[shareType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            String e = f77Var.e();
            String a2 = f77Var.a();
            String f = f77Var.f();
            if (!TextUtils.isEmpty(e)) {
                sb.append(e);
            }
            if (!TextUtils.isEmpty(a2)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(a2);
            }
            if (!TextUtils.isEmpty(f)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(f);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public Intent b(o77 o77Var) {
        Intent intent = new Intent("android.intent.action.SEND");
        String e = this.c.e();
        intent.setPackage(e);
        intent.setClassName(e, this.c.b());
        if (TextUtils.equals("com.whatsapp", e)) {
            com.snaptube.premium.share.f.c(this.g, intent, o77Var, a(this.a, this.b), this.b.g());
        } else {
            c(intent, o77Var);
        }
        intent.setFlags(268435456);
        intent.setFlags(67108864);
        return intent;
    }

    public final void c(Intent intent, o77 o77Var) {
        String a2 = a(this.a, this.b);
        int i = a.a[this.a.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                intent.setType(di2.a);
                if (!TextUtils.isEmpty(o77Var.a)) {
                    intent.putExtra("android.intent.extra.STREAM", GenericFileProvider.b(this.g, Uri.fromFile(new File(o77Var.a))));
                    return;
                }
                return;
            }
            return;
        }
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", a2);
    }

    public String d() {
        return this.d;
    }

    public y67 e() {
        return this.c;
    }

    public List f() {
        return this.f;
    }

    public List g() {
        return this.e;
    }

    public f77 h() {
        return this.b;
    }

    public SharePopupFragment.ShareType i() {
        return this.a;
    }

    public final List j(String str) {
        String str2;
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        List<ResolveInfo> queryIntentActivities = PhoenixApplication.y().getPackageManager().queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        if (queryIntentActivities.size() > 0) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                    str2 = activityInfo.packageName;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public void k(y67 y67Var) {
        this.c = y67Var;
    }

    public final void l(List list) {
        this.f = list;
    }

    public void m(List list) {
        this.e = list;
    }

    public void n(f77 f77Var) {
        this.b = f77Var;
    }

    public void o(SharePopupFragment.ShareType shareType) {
        this.a = shareType;
    }

    public void p(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (arrayList.contains(SnapAdConstants.VALUE_FEATURE_SMS)) {
            List j = j("smsto:");
            arrayList.remove(SnapAdConstants.VALUE_FEATURE_SMS);
            arrayList.addAll(j);
        }
        if (arrayList.contains("email")) {
            List j2 = j("mailto:");
            arrayList.remove("email");
            arrayList.addAll(j2);
        }
        l(arrayList);
    }

    public boolean q() {
        f77 f77Var;
        y67 y67Var;
        if (this.a == SharePopupFragment.ShareType.TYPE_UNKNOWN || (f77Var = this.b) == null || !f77Var.p() || (y67Var = this.c) == null || !y67Var.g(false)) {
            return false;
        }
        return true;
    }

    public boolean r(String str) {
        y67 y67Var = this.c;
        if (y67Var != null && oq7.c(y67Var.a(), str)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "ShareSession{shareType=" + this.a + ", shareEntity=" + this.b + ", shareDest=" + this.c + ", shareDestList=" + this.e + ", shareDestFilter=" + this.f + ", callbackId=" + this.d + '}';
    }
}
