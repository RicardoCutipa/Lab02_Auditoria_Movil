package org.mozilla.javascript;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Iterator;
import org.mozilla.javascript.Hashtable;
import org.mozilla.javascript.NativeCollectionIterator;
/* loaded from: classes5.dex */
public class NativeSet extends IdScriptableObject {
    static final String ITERATOR_TAG = "Set Iterator";
    private static final int Id_add = 2;
    private static final int Id_clear = 5;
    private static final int Id_constructor = 1;
    private static final int Id_delete = 3;
    private static final int Id_entries = 7;
    private static final int Id_forEach = 8;
    private static final int Id_has = 4;
    private static final int Id_keys = 6;
    private static final int Id_values = 6;
    private static final int MAX_PROTOTYPE_ID = 10;
    private static final int SymbolId_getSize = 9;
    private static final int SymbolId_toStringTag = 10;
    private static final long serialVersionUID = -8442212766987072986L;
    private final Hashtable entries = new Hashtable();
    private boolean instanceOfSet = false;
    private static final Object SET_TAG = "Set";
    static final SymbolKey GETSIZE = new SymbolKey("[Symbol.getSize]");

    public static void init(Context context, Scriptable scriptable, boolean z) {
        NativeSet nativeSet = new NativeSet();
        nativeSet.exportAsJSClass(10, scriptable, false);
        ScriptableObject scriptableObject = (ScriptableObject) context.newObject(scriptable);
        scriptableObject.put("enumerable", scriptableObject, Boolean.FALSE);
        scriptableObject.put("configurable", scriptableObject, Boolean.TRUE);
        scriptableObject.put(QuickDownloadConfigProvider.METHOD_GET, scriptableObject, nativeSet.get(GETSIZE, nativeSet));
        nativeSet.defineOwnProperty(context, Format.Fields.SIZE, scriptableObject);
        if (z) {
            nativeSet.sealObject();
        }
    }

    private Object js_add(Object obj) {
        if ((obj instanceof Number) && ((Number) obj).doubleValue() == ScriptRuntime.negativeZero) {
            obj = ScriptRuntime.zeroObj;
        }
        this.entries.put(obj, obj);
        return this;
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
                Object obj3 = it2.next().value;
                callable.call(context, scriptable, objectOrNull, new Object[]{obj3, obj3, this});
            }
            return Undefined.instance;
        }
        throw ScriptRuntime.notFunctionError(obj);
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

    public static void loadFromIterable(Context context, Scriptable scriptable, ScriptableObject scriptableObject, Object obj) {
        if (obj != null) {
            Object obj2 = Undefined.instance;
            if (!obj2.equals(obj)) {
                Object callIterator = ScriptRuntime.callIterator(obj, context, scriptable);
                if (obj2.equals(callIterator)) {
                    return;
                }
                Callable propFunctionAndThis = ScriptRuntime.getPropFunctionAndThis(ScriptableObject.ensureScriptableObject(context.newObject(scriptable, scriptableObject.getClassName())).getPrototype(), "add", context, scriptable);
                ScriptRuntime.lastStoredScriptable(context);
                IteratorLikeIterable iteratorLikeIterable = new IteratorLikeIterable(context, scriptable, callIterator);
                try {
                    Iterator<Object> it2 = iteratorLikeIterable.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (next == Scriptable.NOT_FOUND) {
                            next = Undefined.instance;
                        }
                        propFunctionAndThis.call(context, scriptable, scriptableObject, new Object[]{next});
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

    private static NativeSet realThis(Scriptable scriptable, IdFunctionObject idFunctionObject) {
        if (scriptable != null) {
            try {
                NativeSet nativeSet = (NativeSet) scriptable;
                if (nativeSet.instanceOfSet) {
                    return nativeSet;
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
        if (!idFunctionObject.hasTag(SET_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        switch (idFunctionObject.methodId()) {
            case 1:
                if (scriptable2 == null) {
                    NativeSet nativeSet = new NativeSet();
                    nativeSet.instanceOfSet = true;
                    if (objArr.length > 0) {
                        loadFromIterable(context, scriptable, nativeSet, objArr[0]);
                    }
                    return nativeSet;
                }
                throw ScriptRuntime.typeError1("msg.no.new", "Set");
            case 2:
                NativeSet realThis = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj = objArr[0];
                } else {
                    obj = Undefined.instance;
                }
                return realThis.js_add(obj);
            case 3:
                NativeSet realThis2 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj2 = objArr[0];
                } else {
                    obj2 = Undefined.instance;
                }
                return realThis2.js_delete(obj2);
            case 4:
                NativeSet realThis3 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj3 = objArr[0];
                } else {
                    obj3 = Undefined.instance;
                }
                return realThis3.js_has(obj3);
            case 5:
                return realThis(scriptable2, idFunctionObject).js_clear();
            case 6:
                return realThis(scriptable2, idFunctionObject).js_iterator(scriptable, NativeCollectionIterator.Type.VALUES);
            case 7:
                return realThis(scriptable2, idFunctionObject).js_iterator(scriptable, NativeCollectionIterator.Type.BOTH);
            case 8:
                NativeSet realThis4 = realThis(scriptable2, idFunctionObject);
                if (objArr.length > 0) {
                    obj4 = objArr[0];
                } else {
                    obj4 = Undefined.instance;
                }
                if (objArr.length > 1) {
                    obj5 = objArr[1];
                } else {
                    obj5 = Undefined.instance;
                }
                return realThis4.js_forEach(context, scriptable, obj4, obj5);
            case 9:
                return realThis(scriptable2, idFunctionObject).js_getSize();
            default:
                throw new IllegalArgumentException("Set.prototype has no method: " + idFunctionObject.getFunctionName());
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(Symbol symbol) {
        if (GETSIZE.equals(symbol)) {
            return 9;
        }
        if (SymbolKey.ITERATOR.equals(symbol)) {
            return 6;
        }
        return SymbolKey.TO_STRING_TAG.equals(symbol) ? 10 : 0;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Set";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        String str3;
        int i2;
        if (i != 9) {
            if (i != 10) {
                switch (i) {
                    case 1:
                        str = "constructor";
                        str3 = str;
                        i2 = 0;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 2:
                        str2 = "add";
                        str3 = str2;
                        i2 = 1;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 3:
                        str2 = "delete";
                        str3 = str2;
                        i2 = 1;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 4:
                        str2 = "has";
                        str3 = str2;
                        i2 = 1;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 5:
                        str = "clear";
                        str3 = str;
                        i2 = 0;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 6:
                        str = "values";
                        str3 = str;
                        i2 = 0;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 7:
                        str = RemoteConfigConstants$ResponseFieldKey.ENTRIES;
                        str3 = str;
                        i2 = 0;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    case 8:
                        str2 = "forEach";
                        str3 = str2;
                        i2 = 1;
                        initPrototypeMethod(SET_TAG, i, str3, (String) null, i2);
                        return;
                    default:
                        throw new IllegalArgumentException(String.valueOf(i));
                }
            }
            initPrototypeValue(10, SymbolKey.TO_STRING_TAG, getClassName(), 3);
            return;
        }
        initPrototypeMethod(SET_TAG, i, GETSIZE, "get size", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // org.mozilla.javascript.IdScriptableObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int findPrototypeId(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.length()
            r1 = 4
            r2 = 3
            r3 = 100
            r4 = 1
            r5 = 0
            if (r0 == r2) goto L4c
            r6 = 6
            if (r0 == r1) goto L49
            r1 = 5
            if (r0 == r1) goto L46
            if (r0 == r6) goto L34
            r1 = 7
            if (r0 == r1) goto L20
            r1 = 11
            if (r0 == r1) goto L1c
            goto L76
        L1c:
            java.lang.String r0 = "constructor"
            r1 = 1
            goto L78
        L20:
            char r0 = r8.charAt(r5)
            r2 = 101(0x65, float:1.42E-43)
            if (r0 != r2) goto L2b
            java.lang.String r0 = "entries"
            goto L78
        L2b:
            r1 = 102(0x66, float:1.43E-43)
            if (r0 != r1) goto L76
            java.lang.String r0 = "forEach"
            r1 = 8
            goto L78
        L34:
            char r0 = r8.charAt(r5)
            if (r0 != r3) goto L3e
            java.lang.String r0 = "delete"
            r1 = 3
            goto L78
        L3e:
            r1 = 118(0x76, float:1.65E-43)
            if (r0 != r1) goto L76
            java.lang.String r0 = "values"
        L44:
            r1 = 6
            goto L78
        L46:
            java.lang.String r0 = "clear"
            goto L78
        L49:
            java.lang.String r0 = "keys"
            goto L44
        L4c:
            char r0 = r8.charAt(r5)
            r2 = 97
            r6 = 2
            if (r0 != r2) goto L63
            char r0 = r8.charAt(r6)
            if (r0 != r3) goto L76
            char r0 = r8.charAt(r4)
            if (r0 != r3) goto L76
            r1 = 2
            goto L83
        L63:
            r3 = 104(0x68, float:1.46E-43)
            if (r0 != r3) goto L76
            char r0 = r8.charAt(r6)
            r3 = 115(0x73, float:1.61E-43)
            if (r0 != r3) goto L76
            char r0 = r8.charAt(r4)
            if (r0 != r2) goto L76
            goto L83
        L76:
            r0 = 0
            r1 = 0
        L78:
            if (r0 == 0) goto L83
            if (r0 == r8) goto L83
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L83
            r1 = 0
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeSet.findPrototypeId(java.lang.String):int");
    }
}
