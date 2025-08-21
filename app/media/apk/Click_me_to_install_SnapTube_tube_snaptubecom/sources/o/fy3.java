package o;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class fy3 {
    public static HashMap b;
    public HashMap a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        try {
            hashMap.put("KeyAttribute", ay3.class.getConstructor(null));
            b.put("KeyPosition", jy3.class.getConstructor(null));
            b.put("KeyCycle", cy3.class.getConstructor(null));
            b.put("KeyTimeCycle", ly3.class.getConstructor(null));
            b.put("KeyTrigger", my3.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public fy3() {
    }

    public void a(ov4 ov4Var) {
        ArrayList arrayList = (ArrayList) this.a.get(-1);
        if (arrayList != null) {
            ov4Var.b(arrayList);
        }
    }

    public void b(ov4 ov4Var) {
        ArrayList arrayList = (ArrayList) this.a.get(Integer.valueOf(ov4Var.c));
        if (arrayList != null) {
            ov4Var.b(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.a.get(-1);
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                zx3 zx3Var = (zx3) it2.next();
                if (zx3Var.f(((ConstraintLayout.b) ov4Var.b.getLayoutParams()).b0)) {
                    ov4Var.a(zx3Var);
                }
            }
        }
    }

    public void c(zx3 zx3Var) {
        if (!this.a.containsKey(Integer.valueOf(zx3Var.b))) {
            this.a.put(Integer.valueOf(zx3Var.b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.a.get(Integer.valueOf(zx3Var.b));
        if (arrayList != null) {
            arrayList.add(zx3Var);
        }
    }

    public ArrayList d(int i) {
        return (ArrayList) this.a.get(Integer.valueOf(i));
    }

    public fy3(Context context, XmlPullParser xmlPullParser) {
        Exception e;
        zx3 zx3Var;
        Constructor constructor;
        HashMap hashMap;
        HashMap hashMap2;
        try {
            int eventType = xmlPullParser.getEventType();
            zx3 zx3Var2 = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (b.containsKey(name)) {
                        try {
                            constructor = (Constructor) b.get(name);
                        } catch (Exception e2) {
                            zx3 zx3Var3 = zx3Var2;
                            e = e2;
                            zx3Var = zx3Var3;
                        }
                        if (constructor != null) {
                            zx3Var = (zx3) constructor.newInstance(null);
                            try {
                                zx3Var.e(context, Xml.asAttributeSet(xmlPullParser));
                                c(zx3Var);
                            } catch (Exception e3) {
                                e = e3;
                                Log.e("KeyFrames", "unable to create ", e);
                                zx3Var2 = zx3Var;
                                continue;
                                eventType = xmlPullParser.next();
                            }
                            zx3Var2 = zx3Var;
                            continue;
                        } else {
                            throw new NullPointerException("Keymaker for " + name + " not found");
                            break;
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (zx3Var2 != null && (hashMap2 = zx3Var2.e) != null) {
                            ConstraintAttribute.i(context, xmlPullParser, hashMap2);
                            continue;
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && zx3Var2 != null && (hashMap = zx3Var2.e) != null) {
                        ConstraintAttribute.i(context, xmlPullParser, hashMap);
                        continue;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }
}
