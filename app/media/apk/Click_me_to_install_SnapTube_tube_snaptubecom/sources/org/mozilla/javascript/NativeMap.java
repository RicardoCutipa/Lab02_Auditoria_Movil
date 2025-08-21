package org.mozilla.javascript;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Iterator;
import org.mozilla.javascript.Hashtable;
import org.mozilla.javascript.NativeCollectionIterator;
/* loaded from: classes5.dex */
public class NativeMap extends IdScriptableObject {
    static final String ITERATOR_TAG = "Map Iterator";
    private static final int Id_clear = 6;
    private static final int Id_constructor = 1;
    private static final int Id_delete = 4;
    private static final int Id_entries = 9;
    private static final int Id_forEach = 10;
    private static final int Id_get = 3;
    private static final int Id_has = 5;
    private static final int Id_keys = 7;
    private static final int Id_set = 2;
    private static final int Id_values = 8;
    private static final int MAX_PROTOTYPE_ID = 12;
    private static final int SymbolId_getSize = 11;
    private static final int SymbolId_toStringTag = 12;
    private static final long serialVersionUID = 1171922614280016891L;
    private final Hashtable entries = new Hashtable();
    private boolean instanceOfMap = false;
    private static final Object MAP_TAG = "Map";
    private static final Object NULL_VALUE = new Object();

    public static void init(Context context, Scriptable scriptable, boolean z) {
        NativeMap nativeMap = new NativeMap();
        nativeMap.exportAsJSClass(12, scriptable, false);
        ScriptableObject scriptableObject = (ScriptableObject) context.newObject(scriptable);
        scriptableObject.put("enumerable", scriptableObject, Boolean.FALSE);
        scriptableObject.put("configurable", scriptableObject, Boolean.TRUE);
        scriptableObject.put(QuickDownloadConfigProvider.METHOD_GET, scriptableObject, nativeMap.get(NativeSet.GETSIZE, nativeMap));
        nativeMap.defineOwnProperty(context, Format.Fields.SIZE, scriptableObject);
        if (z) {
            nativeMap.sealObject();
        }
    }

    private Object js_clear() {
        this.entries.clear();
        return Undefined.instance;
    }

    private Object js_delete(Object obj) {
        boolean z;
        if (this.entries.delete(obj) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private Object js_forEach(Context context, Scriptable scriptable, Object obj, Object obj2) {
        if (obj instanceof Callable) {
            Callable callable = (Callable) obj;
            boolean isStrictMode = context.isStrictMode();
            Iterator<Hashtable.Entry> it2 = this.entries.iterator();
            while (it2.hasNext()) {
                Scriptable objectOrNull = ScriptRuntime.toObjectOrNull(context, obj2, scriptable);
                if (objectOrNull == null && !isStrictMode) {
                    objectOrNull = scriptable;
                }
                if (objectOrNull == null) {
                    objectOrNull = Undefined.SCRIPTABLE_UNDEFINED;
                }
                Hashtable.Entry next = it2.next();
                Object obj3 = next.value;
                if (obj3 == NULL_VALUE) {
                    obj3 = null;
                }
                callable.call(context, scriptable, objectOrNull, new Object[]{obj3, next.key, this});
            }
            return Undefined.instance;
        }
        throw ScriptRuntime.typeError2("msg.isnt.function", obj, ScriptRuntime.typeof(obj));
    }

    private Object js_get(Object obj) {
        Object obj2 = this.entries.get(obj);
        if (obj2 == null) {
            return Undefined.instance;
        }
        if (obj2 == NULL_VALUE) {
            return null;
        }
        return obj2;
    }

    private Object js_getSize() {
        return Integer.valueOf(this.entries.size());
    }

    private Object js_has(Object obj) {
        return Boolean.valueOf(this.entries.has(obj));
    }

    private Object js_iterator(Scriptable scriptable, NativeCollectionIterator.Type type) {
        return new NativeCollectionIterator(scriptable, ITERATOR_TAG, type, this.entries.iterator());
    }

    private Object js_set(Object obj, Object obj2) {
        if (obj2 == null) {
            obj2 = NULL_VALUE;
        }
        if ((obj instanceof Number) && ((Number) obj).doubleValue() == ScriptRuntime.negativeZero) {
            obj = ScriptRuntime.zeroObj;
        }
        this.entries.put(obj, obj2);
        return this;
    }

    public static void loadFromIterable(Context context, Scriptable scriptable, ScriptableObject scriptableObject, Object obj) {
        if (obj != null) {
            Object obj2 = Undefined.instance;
            if (!obj2.equals(obj)) {
                Object callIterator = ScriptRuntime.callIterator(obj, context, scriptable);
                if (obj2.equals(callIterator)) {
                    return;
                }
                Callable propFunctionAndThis = ScriptRuntime.getPropFunctionAndThis(ScriptableObject.ensureScriptableObject(context.newObject(scriptable, scriptableObject.getClassName())).getPrototype(), "set", context, scriptable);
                ScriptRuntime.lastStoredScriptable(context);
                IteratorLikeIterable iteratorLikeIterable = new IteratorLikeIterable(context, scriptable, callIterator);
                try {
                    Iterator<Object> it2 = iteratorLikeIterable.iterator();
                    while (it2.hasNext()) {
                        Scriptable ensureScriptable = ScriptableObject.ensureScriptable(it2.next());
                        if (!(ensureScriptable instanceof Symbol)) {
                            Object obj3 = ensureScriptable.get(0, ensureScriptable);
                            Object obj4 = Scriptable.NOT_FOUND;
                            if (obj3 == obj4) {
                                obj3 = Undefined.instance;
                            }
                            Object obj5 = ensureScriptable.get(1, ensureScriptable);
                            if (obj5 == obj4) {
                                obj5 = Undefined.instance;
                            }
                            propFunctionAndThis.call(context, scriptable, scriptableObject, new Object[]{obj3, obj5});
                        } else {
                            throw ScriptRuntime.typeError1("msg.arg.not.object", ScriptRuntime.typeof(ensureScriptable));
                        }
                    }
                    iteratorLikeIterable.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            iteratorLikeIterable.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
        }
    }

    private static NativeMap realThis(Scriptable scriptable, IdFunctionObject idFunctionObject) {
        if (scriptable != null) {
            try {
                NativeMap nativeMap = (NativeMap) scriptable;
                if (nativeMap.instanceOfMap) {
                    return nativeMap;
                }
                throw IdScriptableObject.incompatibleCallError(idFunctionObject);
            } catch (ClassCastException unused) {
                throw IdScriptableObject.incompatibleCallError(idFunctionObject);
            }
        }
        throw IdScriptableObject.incompatibleCallError(idFunctionObject);
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        if (!idFunctionObject.hasTag(MAP_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        switch (idFunctionObject.methodId()) {
            case 1:
                if (scriptable2 == null) {
                    NativeMap nativeMap = new NativeMap();
                    nativeMap.instanceOfMap = true;
                    if (objArr.length > 0) {
                        loadFromIterable(context, scriptable, nativeMap, objArr[0]);
                    }
                    return nativeMap;
                }
                throw ScriptRuntime.typeError1("msg.no.new", "Map");
            case 2:
                NativeMap realThis = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj = objArr[0];
                } else {
                    obj = Undefined.instance;
                }
                if (objArr.length > 1) {
                    obj2 = objArr[1];
                } else {
                    obj2 = Undefined.instance;
                }
                return realThis.js_set(obj, obj2);
            case 3:
                NativeMap realThis2 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj3 = objArr[0];
                } else {
                    obj3 = Undefined.instance;
                }
                return realThis2.js_get(obj3);
            case 4:
                NativeMap realThis3 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj4 = objArr[0];
                } else {
                    obj4 = Undefined.instance;
                }
                return realThis3.js_delete(obj4);
            case 5:
                NativeMap realThis4 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj5 = objArr[0];
                } else {
                    obj5 = Undefined.instance;
                }
                return realThis4.js_has(obj5);
            case 6:
                return realThis(scriptable2, idFunctionObject).js_clear();
            case 7:
                return realThis(scriptable2, idFunctionObject).js_iterator(scriptable, NativeCollectionIterator.Type.KEYS);
            case 8:
                return realThis(scriptable2, idFunctionObject).js_iterator(scriptable, NativeCollectionIterator.Type.VALUES);
            case 9:
                return realThis(scriptable2, idFunctionObject).js_iterator(scriptable, NativeCollectionIterator.Type.BOTH);
            case 10:
                NativeMap realThis5 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj6 = objArr[0];
                } else {
                    obj6 = Undefined.instance;
                }
                if (objArr.length > 1) {
                    obj7 = objArr[1];
                } else {
                    obj7 = Undefined.instance;
                }
                return realThis5.js_forEach(context, scriptable, obj6, obj7);
            case 11:
                return realThis(scriptable2, idFunctionObject).js_getSize();
            default:
                throw new IllegalArgumentException("Map.prototype has no method: " + idFunctionObject.getFunctionName());
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(Symbol symbol) {
        if (NativeSet.GETSIZE.equals(symbol)) {
            return 11;
        }
        if (SymbolKey.ITERATOR.equals(symbol)) {
            return 9;
        }
        return SymbolKey.TO_STRING_TAG.equals(symbol) ? 12 : 0;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Map";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        int i2;
        String str3;
        if (i != 11) {
            if (i != 12) {
                switch (i) {
                    case 1:
                        str = "constructor";
                        str2 = str;
                        i2 = 0;
                        break;
                    case 2:
                        str2 = "set";
                        i2 = 2;
                        break;
                    case 3:
                        str3 = QuickDownloadConfigProvider.METHOD_GET;
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 4:
                        str3 = "delete";
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 5:
                        str3 = "has";
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 6:
                        str = "clear";
                        str2 = str;
                        i2 = 0;
                        break;
                    case 7:
                        str = "keys";
                        str2 = str;
                        i2 = 0;
                        break;
                    case 8:
                        str = "values";
                        str2 = str;
                        i2 = 0;
                        break;
                    case 9:
                        str = RemoteConfigConstants$ResponseFieldKey.ENTRIES;
                        str2 = str;
                        i2 = 0;
                        break;
                    case 10:
                        str3 = "forEach";
                        str2 = str3;
                        i2 = 1;
                        break;
                    default:
                        throw new IllegalArgumentException(String.valueOf(i));
                }
                initPrototypeMethod(MAP_TAG, i, str2, (String) null, i2);
                return;
            }
            initPrototypeValue(12, SymbolKey.TO_STRING_TAG, getClassName(), 3);
            return;
        }
        initPrototypeMethod(MAP_TAG, i, NativeSet.GETSIZE, "get size", 0);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i;
        int length = str.length();
        if (length == 3) {
            char charAt = str.charAt(0);
            if (charAt == 'g') {
                if (str.charAt(2) == 't' && str.charAt(1) == 'e') {
                    return 3;
                }
            } else if (charAt == 'h') {
                if (str.charAt(2) == 's' && str.charAt(1) == 'a') {
                    return 5;
                }
            } else if (charAt == 's' && str.charAt(2) == 't' && str.charAt(1) == 'e') {
                return 2;
            }
        } else {
            if (length == 4) {
                str2 = "keys";
                i = 7;
            } else if (length == 5) {
                str2 = "clear";
                i = 6;
            } else if (length == 6) {
                char charAt2 = str.charAt(0);
                if (charAt2 == 'd') {
                    str2 = "delete";
                    i = 4;
                } else if (charAt2 == 'v') {
                    str2 = "values";
                    i = 8;
                }
            } else if (length == 7) {
                char charAt3 = str.charAt(0);
                if (charAt3 == 'e') {
                    str2 = RemoteConfigConstants$ResponseFieldKey.ENTRIES;
                    i = 9;
                } else if (charAt3 == 'f') {
                    str2 = "forEach";
                    i = 10;
                }
            } else if (length == 11) {
                str2 = "constructor";
                i = 1;
            }
            if (str2 != null || str2 == str || str2.equals(str)) {
                return i;
            }
            return 0;
        }
        str2 = null;
        i = 0;
        return str2 != null ? i : i;
    }
}
