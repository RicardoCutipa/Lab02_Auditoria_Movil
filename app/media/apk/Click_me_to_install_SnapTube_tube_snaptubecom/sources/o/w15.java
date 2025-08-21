package o;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.R$styleable;
import io.intercom.android.sdk.views.holder.AttributeType;
import o.q15;
import o.x15;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public final class w15 {
    public static final a c = new a(null);
    public static final ThreadLocal d = new ThreadLocal();
    public final Context a;
    public final p25 b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final a25 a(TypedValue typedValue, a25 a25Var, a25 a25Var2, String str, String str2) {
            cr3.f(typedValue, "value");
            cr3.f(a25Var2, "expectedNavType");
            cr3.f(str2, "foundType");
            if (a25Var != null && a25Var != a25Var2) {
                throw new XmlPullParserException("Type is " + ((Object) str) + " but found " + str2 + ": " + typedValue.data);
            } else if (a25Var == null) {
                return a25Var2;
            } else {
                return a25Var;
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public w15(Context context, p25 p25Var) {
        cr3.f(context, "context");
        cr3.f(p25Var, "navigatorProvider");
        this.a = context;
        this.b = p25Var;
    }

    public final NavDestination a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) {
        int depth;
        p25 p25Var = this.b;
        String name = xmlResourceParser.getName();
        cr3.e(name, "parser.name");
        NavDestination a2 = p25Var.d(name).a();
        a2.p(this.a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (cr3.a("argument", name2)) {
                    f(resources, a2, attributeSet, i);
                } else if (cr3.a("deepLink", name2)) {
                    g(resources, a2, attributeSet);
                } else if (cr3.a("action", name2)) {
                    c(resources, a2, attributeSet, xmlResourceParser, i);
                } else if (cr3.a("include", name2) && (a2 instanceof NavGraph)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, R$styleable.NavInclude);
                    cr3.e(obtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                    ((NavGraph) a2).w(b(obtainAttributes.getResourceId(R$styleable.NavInclude_graph, 0)));
                    dd8 dd8Var = dd8.a;
                    obtainAttributes.recycle();
                } else if (a2 instanceof NavGraph) {
                    ((NavGraph) a2).w(a(resources, xmlResourceParser, attributeSet, i));
                }
            }
        }
        return a2;
    }

    public final NavGraph b(int i) {
        int next;
        Resources resources = this.a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        cr3.e(xml, "res.getXml(graphResId)");
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        while (true) {
            try {
                try {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + ((Object) resources.getResourceName(i)) + " line " + xml.getLineNumber(), e);
                }
            } finally {
                xml.close();
            }
        }
        if (next == 2) {
            String name = xml.getName();
            cr3.e(resources, "res");
            cr3.e(asAttributeSet, "attrs");
            NavDestination a2 = a(resources, xml, asAttributeSet, i);
            if (a2 instanceof NavGraph) {
                return (NavGraph) a2;
            }
            throw new IllegalArgumentException(("Root element <" + ((Object) name) + "> did not inflate into a NavGraph").toString());
        }
        throw new XmlPullParserException("No start tag found");
    }

    public final void c(Resources resources, NavDestination navDestination, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i) {
        int depth;
        Context context = this.a;
        int[] iArr = androidx.navigation.common.R$styleable.NavAction;
        cr3.e(iArr, "NavAction");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_android_id, 0);
        p15 p15Var = new p15(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_destination, 0), null, null, 6, null);
        x15.a aVar = new x15.a();
        aVar.d(obtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_launchSingleTop, false));
        aVar.j(obtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_restoreState, false));
        aVar.g(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popUpTo, -1), obtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_popUpToInclusive, false), obtainStyledAttributes.getBoolean(androidx.navigation.common.R$styleable.NavAction_popUpToSaveState, false));
        aVar.b(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_enterAnim, -1));
        aVar.c(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_exitAnim, -1));
        aVar.e(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popEnterAnim, -1));
        aVar.f(obtainStyledAttributes.getResourceId(androidx.navigation.common.R$styleable.NavAction_popExitAnim, -1));
        p15Var.e(aVar.a());
        Bundle bundle = new Bundle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2 && cr3.a("argument", xmlResourceParser.getName())) {
                e(resources, bundle, attributeSet, i);
            }
        }
        if (!bundle.isEmpty()) {
            p15Var.d(bundle);
        }
        navDestination.q(resourceId, p15Var);
        obtainStyledAttributes.recycle();
    }

    public final q15 d(TypedArray typedArray, Resources resources, int i) {
        a25 a25Var;
        q15.a aVar = new q15.a();
        boolean z = false;
        int i2 = 0;
        aVar.c(typedArray.getBoolean(androidx.navigation.common.R$styleable.NavArgument_nullable, false));
        ThreadLocal threadLocal = d;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(androidx.navigation.common.R$styleable.NavArgument_argType);
        Object obj = null;
        if (string != null) {
            a25Var = a25.c.a(string, resources.getResourcePackageName(i));
        } else {
            a25Var = null;
        }
        int i3 = androidx.navigation.common.R$styleable.NavArgument_android_defaultValue;
        if (typedArray.getValue(i3, typedValue)) {
            a25 a25Var2 = a25.e;
            if (a25Var == a25Var2) {
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    i2 = i4;
                } else if (typedValue.type != 16 || typedValue.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + a25Var.b() + ". Must be a reference to a resource.");
                }
                obj = Integer.valueOf(i2);
            } else {
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    if (a25Var == null) {
                        a25Var = a25Var2;
                        obj = Integer.valueOf(i5);
                    } else {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + a25Var.b() + ". You must use a \"" + a25Var2.b() + "\" type to reference other resources.");
                    }
                } else if (a25Var == a25.m) {
                    obj = typedArray.getString(i3);
                } else {
                    int i6 = typedValue.type;
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                if (i6 != 18) {
                                    if (i6 >= 16 && i6 <= 31) {
                                        a25 a25Var3 = a25.i;
                                        if (a25Var == a25Var3) {
                                            a25Var = c.a(typedValue, a25Var, a25Var3, string, AttributeType.FLOAT);
                                            obj = Float.valueOf(typedValue.data);
                                        } else {
                                            a25Var = c.a(typedValue, a25Var, a25.d, string, "integer");
                                            obj = Integer.valueOf(typedValue.data);
                                        }
                                    } else {
                                        throw new XmlPullParserException(cr3.o("unsupported argument type ", Integer.valueOf(typedValue.type)));
                                    }
                                } else {
                                    a25Var = c.a(typedValue, a25Var, a25.k, string, AttributeType.BOOLEAN);
                                    if (typedValue.data != 0) {
                                        z = true;
                                    }
                                    obj = Boolean.valueOf(z);
                                }
                            } else {
                                a25Var = c.a(typedValue, a25Var, a25.d, string, "dimension");
                                obj = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                            }
                        } else {
                            a25Var = c.a(typedValue, a25Var, a25.i, string, AttributeType.FLOAT);
                            obj = Float.valueOf(typedValue.getFloat());
                        }
                    } else {
                        String obj2 = typedValue.string.toString();
                        if (a25Var == null) {
                            a25Var = a25.c.b(obj2);
                        }
                        obj = a25Var.e(obj2);
                    }
                }
            }
        }
        if (obj != null) {
            aVar.b(obj);
        }
        if (a25Var != null) {
            aVar.d(a25Var);
        }
        return aVar.a();
    }

    public final void e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, androidx.navigation.common.R$styleable.NavArgument);
        cr3.e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(androidx.navigation.common.R$styleable.NavArgument_android_name);
        if (string != null) {
            q15 d2 = d(obtainAttributes, resources, i);
            if (d2.b()) {
                d2.d(string, bundle);
            }
            dd8 dd8Var = dd8.a;
            obtainAttributes.recycle();
            return;
        }
        throw new XmlPullParserException("Arguments must have a name");
    }

    public final void f(Resources resources, NavDestination navDestination, AttributeSet attributeSet, int i) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, androidx.navigation.common.R$styleable.NavArgument);
        cr3.e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(androidx.navigation.common.R$styleable.NavArgument_android_name);
        if (string != null) {
            navDestination.a(string, d(obtainAttributes, resources, i));
            dd8 dd8Var = dd8.a;
            obtainAttributes.recycle();
            return;
        }
        throw new XmlPullParserException("Arguments must have a name");
    }

    public final void g(Resources resources, NavDestination navDestination, AttributeSet attributeSet) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, androidx.navigation.common.R$styleable.NavDeepLink);
        cr3.e(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = obtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_uri);
        String string2 = obtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_action);
        String string3 = obtainAttributes.getString(androidx.navigation.common.R$styleable.NavDeepLink_mimeType);
        if ((string != null && string.length() != 0) || ((string2 != null && string2.length() != 0) || (string3 != null && string3.length() != 0))) {
            NavDeepLink.a aVar = new NavDeepLink.a();
            if (string != null) {
                String packageName = this.a.getPackageName();
                cr3.e(packageName, "context.packageName");
                aVar.d(wq7.G(string, "${applicationId}", packageName, false, 4, null));
            }
            if (string2 != null && string2.length() != 0) {
                String packageName2 = this.a.getPackageName();
                cr3.e(packageName2, "context.packageName");
                aVar.b(wq7.G(string2, "${applicationId}", packageName2, false, 4, null));
            }
            if (string3 != null) {
                String packageName3 = this.a.getPackageName();
                cr3.e(packageName3, "context.packageName");
                aVar.c(wq7.G(string3, "${applicationId}", packageName3, false, 4, null));
            }
            navDestination.b(aVar.a());
            dd8 dd8Var = dd8.a;
            obtainAttributes.recycle();
            return;
        }
        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
    }
}
