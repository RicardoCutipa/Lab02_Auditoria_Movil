package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.navigation.Navigator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.c;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt__SequencesKt;
import o.cr3;
import o.nf1;
import o.tb6;
import o.vu2;
import o.wq7;
import o.x15;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Navigator.Name("activity")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/ActivityNavigator$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "l", "()Landroidx/navigation/ActivityNavigator$b;", "", CampaignEx.JSON_KEY_AD_K, "()Z", "destination", "Landroid/os/Bundle;", "args", "Lo/x15;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Landroidx/navigation/NavDestination;", "m", "(Landroidx/navigation/ActivityNavigator$b;Landroid/os/Bundle;Lo/x15;Landroidx/navigation/Navigator$a;)Landroidx/navigation/NavDestination;", c.a, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "hostActivity", "e", "a", "b", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public class ActivityNavigator extends Navigator {
    public static final a e = new a(null);
    public final Context c;
    public final Activity d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends NavDestination {
        public Intent l;
        public String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Navigator navigator) {
            super(navigator);
            cr3.f(navigator, "activityNavigator");
        }

        public final b A(String str) {
            if (this.l == null) {
                this.l = new Intent();
            }
            Intent intent = this.l;
            cr3.c(intent);
            intent.setAction(str);
            return this;
        }

        public final b B(ComponentName componentName) {
            if (this.l == null) {
                this.l = new Intent();
            }
            Intent intent = this.l;
            cr3.c(intent);
            intent.setComponent(componentName);
            return this;
        }

        public final b C(Uri uri) {
            if (this.l == null) {
                this.l = new Intent();
            }
            Intent intent = this.l;
            cr3.c(intent);
            intent.setData(uri);
            return this;
        }

        public final b D(String str) {
            this.m = str;
            return this;
        }

        public final b E(String str) {
            if (this.l == null) {
                this.l = new Intent();
            }
            Intent intent = this.l;
            cr3.c(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            Boolean valueOf;
            boolean booleanValue;
            if (obj == null || !(obj instanceof b) || !super.equals(obj)) {
                return false;
            }
            Intent intent = this.l;
            if (intent == null) {
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(intent.filterEquals(((b) obj).l));
            }
            if (valueOf == null) {
                if (((b) obj).l == null) {
                    booleanValue = true;
                } else {
                    booleanValue = false;
                }
            } else {
                booleanValue = valueOf.booleanValue();
            }
            if (!booleanValue || !cr3.a(this.m, ((b) obj).m)) {
                return false;
            }
            return true;
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int filterHashCode;
            int hashCode = super.hashCode() * 31;
            Intent intent = this.l;
            int i = 0;
            if (intent == null) {
                filterHashCode = 0;
            } else {
                filterHashCode = intent.filterHashCode();
            }
            int i2 = (hashCode + filterHashCode) * 31;
            String str = this.m;
            if (str != null) {
                i = str.hashCode();
            }
            return i2 + i;
        }

        @Override // androidx.navigation.NavDestination
        public void p(Context context, AttributeSet attributeSet) {
            cr3.f(context, "context");
            cr3.f(attributeSet, "attrs");
            super.p(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.ActivityNavigator);
            cr3.e(obtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            String string = obtainAttributes.getString(R$styleable.ActivityNavigator_targetPackage);
            if (string != null) {
                String packageName = context.getPackageName();
                cr3.e(packageName, "context.packageName");
                string = wq7.G(string, "${applicationId}", packageName, false, 4, null);
            }
            E(string);
            String string2 = obtainAttributes.getString(R$styleable.ActivityNavigator_android_name);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = cr3.o(context.getPackageName(), string2);
                }
                B(new ComponentName(context, string2));
            }
            A(obtainAttributes.getString(R$styleable.ActivityNavigator_action));
            String string3 = obtainAttributes.getString(R$styleable.ActivityNavigator_data);
            if (string3 != null) {
                C(Uri.parse(string3));
            }
            D(obtainAttributes.getString(R$styleable.ActivityNavigator_dataPattern));
            obtainAttributes.recycle();
        }

        @Override // androidx.navigation.NavDestination
        public String toString() {
            ComponentName x = x();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (x != null) {
                sb.append(" class=");
                sb.append(x.getClassName());
            } else {
                String w = w();
                if (w != null) {
                    sb.append(" action=");
                    sb.append(w);
                }
            }
            String sb2 = sb.toString();
            cr3.e(sb2, "sb.toString()");
            return sb2;
        }

        @Override // androidx.navigation.NavDestination
        public boolean v() {
            return false;
        }

        public final String w() {
            Intent intent = this.l;
            if (intent == null) {
                return null;
            }
            return intent.getAction();
        }

        public final ComponentName x() {
            Intent intent = this.l;
            if (intent == null) {
                return null;
            }
            return intent.getComponent();
        }

        public final String y() {
            return this.m;
        }

        public final Intent z() {
            return this.l;
        }
    }

    public ActivityNavigator(Context context) {
        Object obj;
        cr3.f(context, "context");
        this.c = context;
        Iterator it2 = SequencesKt__SequencesKt.h(context, new vu2() { // from class: androidx.navigation.ActivityNavigator$hostActivity$1
            @Override // o.vu2
            @Nullable
            public final Context invoke(@NotNull Context context2) {
                cr3.f(context2, "it");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        this.d = (Activity) obj;
    }

    @Override // androidx.navigation.Navigator
    public boolean k() {
        Activity activity = this.d;
        if (activity != null) {
            activity.finish();
            return true;
        }
        return false;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l */
    public b a() {
        return new b(this);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: m */
    public NavDestination d(b bVar, Bundle bundle, x15 x15Var, Navigator.a aVar) {
        Intent intent;
        int intExtra;
        cr3.f(bVar, "destination");
        if (bVar.z() != null) {
            Intent intent2 = new Intent(bVar.z());
            if (bundle != null) {
                intent2.putExtras(bundle);
                String y = bVar.y();
                if (y != null && y.length() != 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(y);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle.containsKey(group)) {
                            matcher.appendReplacement(stringBuffer, "");
                            stringBuffer.append(Uri.encode(String.valueOf(bundle.get(group))));
                        } else {
                            throw new IllegalArgumentException("Could not find " + ((Object) group) + " in " + bundle + " to fill data pattern " + ((Object) y));
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    intent2.setData(Uri.parse(stringBuffer.toString()));
                }
            }
            if (this.d == null) {
                intent2.addFlags(268435456);
            }
            if (x15Var != null && x15Var.g()) {
                intent2.addFlags(536870912);
            }
            Activity activity = this.d;
            if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
            }
            intent2.putExtra("android-support-navigation:ActivityNavigator:current", bVar.k());
            Resources resources = this.c.getResources();
            if (x15Var != null) {
                int c = x15Var.c();
                int d = x15Var.d();
                if ((c > 0 && cr3.a(resources.getResourceTypeName(c), "animator")) || (d > 0 && cr3.a(resources.getResourceTypeName(d), "animator"))) {
                    Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + ((Object) resources.getResourceName(c)) + " and popExit resource " + ((Object) resources.getResourceName(d)) + " when launching " + bVar);
                } else {
                    intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", c);
                    intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", d);
                }
            }
            this.c.startActivity(intent2);
            if (x15Var != null && this.d != null) {
                int a2 = x15Var.a();
                int b2 = x15Var.b();
                if ((a2 > 0 && cr3.a(resources.getResourceTypeName(a2), "animator")) || (b2 > 0 && cr3.a(resources.getResourceTypeName(b2), "animator"))) {
                    Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + ((Object) resources.getResourceName(a2)) + " and exit resource " + ((Object) resources.getResourceName(b2)) + "when launching " + bVar);
                    return null;
                } else if (a2 >= 0 || b2 >= 0) {
                    this.d.overridePendingTransition(tb6.c(a2, 0), tb6.c(b2, 0));
                    return null;
                } else {
                    return null;
                }
            }
            return null;
        }
        throw new IllegalStateException(("Destination " + bVar.k() + " does not have an Intent set.").toString());
    }
}
