package o;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class aw3 {
    public static Field[] a(Class cls) {
        if (cls == null) {
            return new Field[0];
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            arrayList.add(field);
        }
        for (Field field2 : a(cls.getSuperclass())) {
            arrayList.add(field2);
        }
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    public static boolean b(Class cls) {
        if (cls != String.class && cls != Double.class) {
            return false;
        }
        return true;
    }

    public static String c(Object obj) {
        return e(obj).toString();
    }

    public static JSONArray d(Collection collection) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : collection) {
            Class<?> cls = obj.getClass();
            if (b(cls)) {
                jSONArray.put(obj);
            } else if (Collection.class.isAssignableFrom(cls)) {
                jSONArray.put(d((Collection) obj));
            } else if (!cls.isArray()) {
                jSONArray.put(e(obj));
            }
        }
        return jSONArray;
    }

    public static JSONObject e(Object obj) {
        Field[] a;
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        for (Field field : a(obj.getClass())) {
            if (!Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                try {
                    String name = field.getName();
                    if (!name.equals("this$0") && !name.startsWith("shadow$_")) {
                        Class<?> type = field.getType();
                        if (b(type)) {
                            if (field.get(obj) != null) {
                                jSONObject.put(name, field.get(obj));
                            }
                        } else if (type == Boolean.TYPE) {
                            jSONObject.put(name, field.getBoolean(obj));
                        } else if (type == Integer.TYPE) {
                            jSONObject.put(name, field.getInt(obj));
                        } else if (type == Long.TYPE) {
                            jSONObject.put(name, field.getLong(obj));
                        } else if (type == Double.TYPE) {
                            jSONObject.put(name, field.getDouble(obj));
                        } else if (type == Byte.TYPE) {
                            jSONObject.put(name, (int) field.getByte(obj));
                        } else if (type == Short.TYPE) {
                            jSONObject.put(name, (int) field.getShort(obj));
                        } else if (type == Float.TYPE) {
                            jSONObject.put(name, field.getFloat(obj));
                        } else if (type == Character.TYPE) {
                            jSONObject.put(name, (int) field.getChar(obj));
                        } else if (Collection.class.isAssignableFrom(type)) {
                            Object obj3 = field.get(obj);
                            if (obj3 != null) {
                                jSONObject.put(name, d((Collection) obj3));
                            }
                        } else if (!type.isArray() && (obj2 = field.get(obj)) != null) {
                            jSONObject.put(name, e(obj2));
                        }
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return jSONObject;
    }
}
