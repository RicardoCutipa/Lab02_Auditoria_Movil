package org.mozilla.javascript;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.mozilla.javascript.json.JsonParser;
/* loaded from: classes5.dex */
public final class NativeJSON extends IdScriptableObject {
    private static final int Id_parse = 2;
    private static final int Id_stringify = 3;
    private static final int Id_toSource = 1;
    private static final Object JSON_TAG = "JSON";
    private static final int LAST_METHOD_ID = 3;
    private static final int MAX_ID = 3;
    private static final int MAX_STRINGIFY_GAP_LENGTH = 10;
    private static final long serialVersionUID = -4567599697595654984L;

    /* loaded from: classes5.dex */
    public static class StringifyState {
        Context cx;
        String gap;
        String indent;
        List<Object> propertyList;
        Callable replacer;
        Scriptable scope;
        Stack<Scriptable> stack = new Stack<>();

        public StringifyState(Context context, Scriptable scriptable, String str, String str2, Callable callable, List<Object> list) {
            this.cx = context;
            this.scope = scriptable;
            this.indent = str;
            this.gap = str2;
            this.replacer = callable;
            this.propertyList = list;
        }
    }

    private NativeJSON() {
    }

    public static void init(Scriptable scriptable, boolean z) {
        NativeJSON nativeJSON = new NativeJSON();
        nativeJSON.activatePrototypeMap(3);
        nativeJSON.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeJSON.setParentScope(scriptable);
        if (z) {
            nativeJSON.sealObject();
        }
        ScriptableObject.defineProperty(scriptable, "JSON", nativeJSON, 2);
    }

    private static String ja(NativeArray nativeArray, StringifyState stringifyState) {
        String str;
        Object str2;
        if (stringifyState.stack.search(nativeArray) == -1) {
            stringifyState.stack.push(nativeArray);
            String str3 = stringifyState.indent;
            stringifyState.indent += stringifyState.gap;
            LinkedList linkedList = new LinkedList();
            long length = nativeArray.getLength();
            for (long j = 0; j < length; j++) {
                if (j > 2147483647L) {
                    str2 = str(Long.toString(j), nativeArray, stringifyState);
                } else {
                    str2 = str(Integer.valueOf((int) j), nativeArray, stringifyState);
                }
                if (str2 == Undefined.instance) {
                    linkedList.add("null");
                } else {
                    linkedList.add(str2);
                }
            }
            if (linkedList.isEmpty()) {
                str = "[]";
            } else if (stringifyState.gap.length() == 0) {
                str = '[' + join(linkedList, RequestTimeModel.DELIMITER) + ']';
            } else {
                str = "[\n" + stringifyState.indent + join(linkedList, ",\n" + stringifyState.indent) + '\n' + str3 + ']';
            }
            stringifyState.stack.pop();
            stringifyState.indent = str3;
            return str;
        }
        throw ScriptRuntime.typeError0("msg.cyclic.value");
    }

    private static String jo(Scriptable scriptable, StringifyState stringifyState) {
        Object[] ids;
        String str;
        if (stringifyState.stack.search(scriptable) == -1) {
            stringifyState.stack.push(scriptable);
            String str2 = stringifyState.indent;
            stringifyState.indent += stringifyState.gap;
            List<Object> list = stringifyState.propertyList;
            if (list != null) {
                ids = list.toArray();
            } else {
                ids = scriptable.getIds();
            }
            LinkedList linkedList = new LinkedList();
            for (Object obj : ids) {
                Object str3 = str(obj, scriptable, stringifyState);
                if (str3 != Undefined.instance) {
                    String str4 = quote(obj.toString()) + ":";
                    if (stringifyState.gap.length() > 0) {
                        str4 = str4 + " ";
                    }
                    linkedList.add(str4 + str3);
                }
            }
            if (linkedList.isEmpty()) {
                str = "{}";
            } else if (stringifyState.gap.length() == 0) {
                str = '{' + join(linkedList, RequestTimeModel.DELIMITER) + '}';
            } else {
                str = "{\n" + stringifyState.indent + join(linkedList, ",\n" + stringifyState.indent) + '\n' + str2 + '}';
            }
            stringifyState.stack.pop();
            stringifyState.indent = str2;
            return str;
        }
        throw ScriptRuntime.typeError0("msg.cyclic.value");
    }

    private static String join(Collection<Object> collection, String str) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        Iterator<Object> it2 = collection.iterator();
        if (!it2.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(it2.next().toString());
        while (it2.hasNext()) {
            sb.append(str);
            sb.append(it2.next());
        }
        return sb.toString();
    }

    private static Object parse(Context context, Scriptable scriptable, String str) {
        try {
            return new JsonParser(context, scriptable).parseValue(str);
        } catch (JsonParser.ParseException e) {
            throw ScriptRuntime.constructError("SyntaxError", e.getMessage());
        }
    }

    private static String quote(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\f') {
                if (charAt != '\r') {
                    if (charAt != '\"') {
                        if (charAt != '\\') {
                            switch (charAt) {
                                case '\b':
                                    sb.append("\\b");
                                    continue;
                                case '\t':
                                    sb.append("\\t");
                                    continue;
                                case '\n':
                                    sb.append("\\n");
                                    continue;
                                default:
                                    if (charAt < ' ') {
                                        sb.append("\\u");
                                        sb.append(String.format("%04x", Integer.valueOf(charAt)));
                                        continue;
                                    } else {
                                        sb.append(charAt);
                                        break;
                                    }
                            }
                        } else {
                            sb.append("\\\\");
                        }
                    } else {
                        sb.append("\\\"");
                    }
                } else {
                    sb.append("\\r");
                }
            } else {
                sb.append("\\f");
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    private static String repeat(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    private static Object str(Object obj, Scriptable scriptable, StringifyState stringifyState) {
        Object property;
        if (obj instanceof String) {
            property = ScriptableObject.getProperty(scriptable, (String) obj);
        } else {
            property = ScriptableObject.getProperty(scriptable, ((Number) obj).intValue());
        }
        if (property instanceof Scriptable) {
            Scriptable scriptable2 = (Scriptable) property;
            if (ScriptableObject.hasProperty(scriptable2, "toJSON") && (ScriptableObject.getProperty(scriptable2, "toJSON") instanceof Callable)) {
                property = ScriptableObject.callMethod(stringifyState.cx, scriptable2, "toJSON", new Object[]{obj});
            }
        }
        Callable callable = stringifyState.replacer;
        if (callable != null) {
            property = callable.call(stringifyState.cx, stringifyState.scope, scriptable, new Object[]{obj, property});
        }
        if (property instanceof NativeNumber) {
            property = Double.valueOf(ScriptRuntime.toNumber(property));
        } else if (property instanceof NativeString) {
            property = ScriptRuntime.toString(property);
        } else if (property instanceof NativeBoolean) {
            property = ((NativeBoolean) property).getDefaultValue(ScriptRuntime.BooleanClass);
        }
        if (property == null) {
            return "null";
        }
        if (property.equals(Boolean.TRUE)) {
            return "true";
        }
        if (property.equals(Boolean.FALSE)) {
            return "false";
        }
        if (property instanceof CharSequence) {
            return quote(property.toString());
        }
        if (property instanceof Number) {
            double doubleValue = ((Number) property).doubleValue();
            if (Double.isNaN(doubleValue) || doubleValue == Double.POSITIVE_INFINITY || doubleValue == Double.NEGATIVE_INFINITY) {
                return "null";
            }
            return ScriptRuntime.toString(property);
        } else if ((property instanceof Scriptable) && !(property instanceof Callable)) {
            if (property instanceof NativeArray) {
                return ja((NativeArray) property, stringifyState);
            }
            return jo((Scriptable) property, stringifyState);
        } else {
            return Undefined.instance;
        }
    }

    public static Object stringify(Context context, Scriptable scriptable, Object obj, Object obj2, Object obj3) {
        Callable callable;
        LinkedList linkedList;
        String str;
        String substring;
        if (obj2 instanceof Callable) {
            callable = (Callable) obj2;
            linkedList = null;
        } else if (obj2 instanceof NativeArray) {
            LinkedList linkedList2 = new LinkedList();
            NativeArray nativeArray = (NativeArray) obj2;
            for (Integer num : nativeArray.getIndexIds()) {
                Object obj4 = nativeArray.get(num.intValue(), nativeArray);
                if (!(obj4 instanceof String) && !(obj4 instanceof Number)) {
                    if ((obj4 instanceof NativeString) || (obj4 instanceof NativeNumber)) {
                        linkedList2.add(ScriptRuntime.toString(obj4));
                    }
                } else {
                    linkedList2.add(obj4);
                }
            }
            linkedList = linkedList2;
            callable = null;
        } else {
            callable = null;
            linkedList = null;
        }
        if (obj3 instanceof NativeNumber) {
            obj3 = Double.valueOf(ScriptRuntime.toNumber(obj3));
        } else if (obj3 instanceof NativeString) {
            obj3 = ScriptRuntime.toString(obj3);
        }
        if (obj3 instanceof Number) {
            int min = Math.min(10, (int) ScriptRuntime.toInteger(obj3));
            if (min <= 0) {
                substring = "";
            } else {
                substring = repeat(' ', min);
            }
        } else {
            if (!(obj3 instanceof String)) {
                str = "";
            } else {
                String str2 = (String) obj3;
                if (str2.length() > 10) {
                    substring = str2.substring(0, 10);
                } else {
                    str = str2;
                }
            }
            StringifyState stringifyState = new StringifyState(context, scriptable, "", str, callable, linkedList);
            NativeObject nativeObject = new NativeObject();
            nativeObject.setParentScope(scriptable);
            nativeObject.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
            nativeObject.defineProperty("", obj, 0);
            return str("", nativeObject, stringifyState);
        }
        str = substring;
        StringifyState stringifyState2 = new StringifyState(context, scriptable, "", str, callable, linkedList);
        NativeObject nativeObject2 = new NativeObject();
        nativeObject2.setParentScope(scriptable);
        nativeObject2.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeObject2.defineProperty("", obj, 0);
        return str("", nativeObject2, stringifyState2);
    }

    private static Object walk(Context context, Scriptable scriptable, Callable callable, Scriptable scriptable2, Object obj) {
        Object obj2;
        Object[] ids;
        if (obj instanceof Number) {
            obj2 = scriptable2.get(((Number) obj).intValue(), scriptable2);
        } else {
            obj2 = scriptable2.get((String) obj, scriptable2);
        }
        if (obj2 instanceof Scriptable) {
            Scriptable scriptable3 = (Scriptable) obj2;
            if (scriptable3 instanceof NativeArray) {
                long length = ((NativeArray) scriptable3).getLength();
                for (long j = 0; j < length; j++) {
                    if (j > 2147483647L) {
                        String l = Long.toString(j);
                        Object walk = walk(context, scriptable, callable, scriptable3, l);
                        if (walk == Undefined.instance) {
                            scriptable3.delete(l);
                        } else {
                            scriptable3.put(l, scriptable3, walk);
                        }
                    } else {
                        int i = (int) j;
                        Object walk2 = walk(context, scriptable, callable, scriptable3, Integer.valueOf(i));
                        if (walk2 == Undefined.instance) {
                            scriptable3.delete(i);
                        } else {
                            scriptable3.put(i, scriptable3, walk2);
                        }
                    }
                }
            } else {
                for (Object obj3 : scriptable3.getIds()) {
                    Object walk3 = walk(context, scriptable, callable, scriptable3, obj3);
                    if (walk3 == Undefined.instance) {
                        if (obj3 instanceof Number) {
                            scriptable3.delete(((Number) obj3).intValue());
                        } else {
                            scriptable3.delete((String) obj3);
                        }
                    } else if (obj3 instanceof Number) {
                        scriptable3.put(((Number) obj3).intValue(), scriptable3, walk3);
                    } else {
                        scriptable3.put((String) obj3, scriptable3, walk3);
                    }
                }
            }
        }
        return callable.call(context, scriptable, scriptable2, new Object[]{obj, obj2});
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        Object obj2;
        Object obj3;
        if (!idFunctionObject.hasTag(JSON_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        if (methodId != 1) {
            Callable callable = null;
            if (methodId != 2) {
                if (methodId == 3) {
                    int length = objArr.length;
                    if (length != 1) {
                        if (length != 2) {
                            if (length != 3) {
                                obj3 = null;
                                obj2 = null;
                                return stringify(context, scriptable, callable, obj3, obj2);
                            }
                            callable = objArr[2];
                        }
                        Object obj4 = callable;
                        callable = objArr[1];
                        obj = obj4;
                    } else {
                        obj = null;
                    }
                    obj2 = obj;
                    obj3 = callable;
                    callable = objArr[0];
                    return stringify(context, scriptable, callable, obj3, obj2);
                }
                throw new IllegalStateException(String.valueOf(methodId));
            }
            String scriptRuntime = ScriptRuntime.toString(objArr, 0);
            if (objArr.length > 1) {
                callable = objArr[1];
            }
            if (callable instanceof Callable) {
                return parse(context, scriptable, scriptRuntime, callable);
            }
            return parse(context, scriptable, scriptRuntime);
        }
        return "JSON";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i;
        int length = str.length();
        if (length != 5) {
            if (length != 8) {
                if (length != 9) {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "stringify";
                    i = 3;
                }
            } else {
                str2 = "toSource";
                i = 1;
            }
        } else {
            str2 = "parse";
            i = 2;
        }
        if (str2 != null && str2 != str && !str2.equals(str)) {
            return 0;
        }
        return i;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "JSON";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        int i2 = 3;
        if (i <= 3) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "stringify";
                    } else {
                        throw new IllegalStateException(String.valueOf(i));
                    }
                } else {
                    str = "parse";
                    i2 = 2;
                }
            } else {
                i2 = 0;
                str = "toSource";
            }
            initPrototypeMethod(JSON_TAG, i, str, i2);
            return;
        }
        throw new IllegalStateException(String.valueOf(i));
    }

    public static Object parse(Context context, Scriptable scriptable, String str, Callable callable) {
        Object parse = parse(context, scriptable, str);
        Scriptable newObject = context.newObject(scriptable);
        newObject.put("", newObject, parse);
        return walk(context, scriptable, callable, newObject, "");
    }
}
