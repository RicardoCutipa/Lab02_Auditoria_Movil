package o;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public class af6 {
    public final Object a;
    public Map b;
    public Set c;

    public af6(Object obj) {
        this.a = obj;
    }

    public static Class[] d(String str) {
        ArrayList arrayList = new ArrayList(8);
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt != 'F') {
                if (charAt != 'L') {
                    if (charAt != 'S') {
                        if (charAt != 'I') {
                            if (charAt != 'J') {
                                if (charAt != 'Z') {
                                    if (charAt != '[') {
                                        switch (charAt) {
                                            case 'B':
                                                arrayList.add(Byte.TYPE);
                                                break;
                                            case 'C':
                                                arrayList.add(Character.TYPE);
                                                break;
                                            case 'D':
                                                arrayList.add(Double.TYPE);
                                                break;
                                            default:
                                                throw new NoSuchMethodException("invalid signature: " + str);
                                        }
                                    } else {
                                        throw new NoSuchMethodException("Not supported signature: " + str);
                                    }
                                } else {
                                    arrayList.add(Boolean.TYPE);
                                }
                            } else {
                                arrayList.add(Long.TYPE);
                            }
                        } else {
                            arrayList.add(Integer.TYPE);
                        }
                    } else {
                        arrayList.add(Short.TYPE);
                    }
                } else {
                    int indexOf = str.indexOf(59, i);
                    int i2 = i + 1;
                    if (indexOf > i2) {
                        arrayList.add(Class.forName(str.substring(i2, indexOf)));
                        i = indexOf + 1;
                    } else {
                        throw new NoSuchMethodException("invalid signature: " + str);
                    }
                }
            } else {
                arrayList.add(Float.TYPE);
            }
            i++;
        }
        return (Class[]) arrayList.toArray(new Class[arrayList.size()]);
    }

    public final void a(String str) {
        if (this.c == null) {
            this.c = new HashSet();
        }
        this.c.add(str);
    }

    public final Method b(String str) {
        Method method;
        Map map = this.b;
        if (map != null && (method = (Method) map.get(str)) != null) {
            return method;
        }
        Set set = this.c;
        if (set != null && set.contains(str)) {
            throw new NoSuchMethodException("No such method: " + str);
        }
        try {
            int indexOf = str.indexOf(35);
            if (indexOf >= 0) {
                Method method2 = this.a.getClass().getMethod(str.substring(0, indexOf), d(str.substring(indexOf + 1)));
                if (this.b == null) {
                    this.b = new HashMap(8);
                }
                this.b.put(str, method2);
                return method2;
            }
            throw new NoSuchMethodException("Invalid signature: " + str);
        } catch (ClassNotFoundException e) {
            a(str);
            throw e;
        } catch (NoSuchMethodException e2) {
            a(str);
            throw e2;
        }
    }

    public Object c(String str, Object... objArr) {
        return b(str).invoke(this.a, objArr);
    }
}
