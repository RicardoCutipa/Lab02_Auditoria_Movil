package o;

import java.util.Arrays;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ss3 {
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (r7 != '}') goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[LOOP:0: B:3:0x0004->B:15:0x0023, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0026 A[EDGE_INSN: B:34:0x0026->B:16:0x0026 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r8, int r9, int r10) {
        /*
            int r0 = r9 + (-1)
            r1 = 0
            r2 = 0
        L4:
            r3 = 125(0x7d, float:1.75E-43)
            r4 = 123(0x7b, float:1.72E-43)
            r5 = 93
            r6 = 91
            if (r0 < 0) goto L26
            char r7 = r8.charAt(r0)
            if (r7 == r6) goto L1e
            if (r7 == r5) goto L1b
            if (r7 == r4) goto L1e
            if (r7 == r3) goto L1b
            goto L20
        L1b:
            int r2 = r2 + (-1)
            goto L20
        L1e:
            int r2 = r2 + 1
        L20:
            if (r2 != r10) goto L23
            goto L26
        L23:
            int r0 = r0 + (-1)
            goto L4
        L26:
            r7 = 0
            if (r2 == r10) goto L2a
            return r7
        L2a:
            int r9 = r9 + 1
            int r2 = r8.length()
            if (r9 >= r2) goto L46
            char r2 = r8.charAt(r9)
            if (r2 == r6) goto L42
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L42
            if (r2 == r3) goto L3f
            goto L44
        L3f:
            int r1 = r1 + 1
            goto L44
        L42:
            int r1 = r1 + (-1)
        L44:
            if (r1 != r10) goto L2a
        L46:
            if (r1 == r10) goto L49
            return r7
        L49:
            int r9 = r9 + 1
            java.lang.String r8 = r8.substring(r0, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ss3.a(java.lang.String, int, int):java.lang.String");
    }

    public static JSONObject b(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            JSONObject optJSONObject = jSONObject.optJSONObject(str);
            if (optJSONObject != null) {
                return optJSONObject;
            }
        }
        throw new JSONException("can`t find target from " + Arrays.toString(strArr));
    }

    public static Object c(Object obj, Object obj2) {
        if ((obj instanceof JSONObject) && (obj2 instanceof String)) {
            return ((JSONObject) obj).get((String) obj2);
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof Integer)) {
            return ((JSONArray) obj).get(((Integer) obj2).intValue());
        }
        return null;
    }

    public static Object d(Object obj, Object... objArr) {
        if (obj != null && objArr.length >= 1) {
            for (Object obj2 : objArr) {
                obj = c(obj, obj2);
                if (obj == null) {
                    return null;
                }
            }
            return obj;
        }
        throw new IllegalAccessException("getString: object is null or args is less then 1");
    }

    public static String e(JSONObject jSONObject, String... strArr) {
        if (jSONObject != null && strArr.length >= 1) {
            for (String str : strArr) {
                String optString = jSONObject.optString(str);
                if (!oq7.j(optString)) {
                    return optString;
                }
            }
        }
        return null;
    }

    public static boolean f(JSONArray jSONArray, String str) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                if ((obj instanceof String) && str.equals(obj)) {
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    public static boolean g(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            return false;
        }
        return true;
    }

    public static JSONArray h(JSONObject jSONObject, String str) {
        Object i = i(jSONObject, str);
        if (i instanceof JSONArray) {
            return (JSONArray) i;
        }
        return null;
    }

    public static Object i(JSONObject jSONObject, String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.push(jSONObject);
        while (!linkedList.isEmpty()) {
            Object pop = linkedList.pop();
            if (pop instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) pop;
                Object opt = jSONObject2.opt(str);
                if (opt != null) {
                    return opt;
                }
                for (String str2 : jSONObject2.keySet()) {
                    Object obj = jSONObject2.get(str2);
                    if (obj instanceof JSONObject) {
                        linkedList.push(obj);
                    } else if (obj instanceof JSONArray) {
                        r((JSONArray) obj, linkedList);
                    }
                }
            } else if (pop instanceof JSONArray) {
                r((JSONArray) pop, linkedList);
            }
        }
        return null;
    }

    public static int j(JSONObject jSONObject, Object... objArr) {
        Object n = n(jSONObject, objArr);
        if (n instanceof Integer) {
            return ((Integer) n).intValue();
        }
        return -1;
    }

    public static JSONArray k(Object obj, Object... objArr) {
        Object n = n(obj, objArr);
        if (n instanceof JSONArray) {
            return (JSONArray) n;
        }
        return null;
    }

    public static JSONObject l(Object obj, Object... objArr) {
        Object n = n(obj, objArr);
        if (n instanceof JSONObject) {
            return (JSONObject) n;
        }
        return null;
    }

    public static JSONObject m(JSONObject jSONObject, String... strArr) {
        try {
            return b(jSONObject, strArr);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static Object n(Object obj, Object... objArr) {
        try {
            return d(obj, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String o(JSONObject jSONObject, Object... objArr) {
        Object n = n(jSONObject, objArr);
        if (n instanceof String) {
            return (String) n;
        }
        return null;
    }

    public static String p(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            return jSONArray.optString(0);
        }
        return null;
    }

    public static String q(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            return null;
        }
        for (String str : strArr) {
            String optString = jSONObject.optString(str);
            if (!h08.b(optString)) {
                return optString;
            }
        }
        return null;
    }

    public static void r(JSONArray jSONArray, LinkedList linkedList) {
        for (int i = 0; i < jSONArray.length(); i++) {
            linkedList.push(jSONArray.get(i));
        }
    }

    public static String s(String str, String str2, boolean z) {
        char c;
        char c2;
        int indexOf = str.indexOf(str2);
        if (indexOf == -1) {
            return null;
        }
        if (z) {
            c = '[';
            c2 = ']';
        } else {
            c = '{';
            c2 = '}';
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z2 = false;
        while (indexOf < str.length()) {
            char charAt = str.charAt(indexOf);
            if (charAt == c) {
                i++;
                z2 = true;
            } else if (charAt == c2) {
                i--;
            }
            if (z2) {
                sb.append(charAt);
            }
            if (z2 && i == 0) {
                return sb.toString();
            }
            indexOf++;
        }
        return null;
    }
}
