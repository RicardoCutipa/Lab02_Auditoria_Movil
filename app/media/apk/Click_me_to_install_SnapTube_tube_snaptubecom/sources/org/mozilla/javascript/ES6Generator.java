package org.mozilla.javascript;
/* loaded from: classes5.dex */
public final class ES6Generator extends IdScriptableObject {
    private static final Object GENERATOR_TAG = "Generator";
    private static final int Id_next = 1;
    private static final int Id_return = 2;
    private static final int Id_throw = 3;
    private static final int MAX_PROTOTYPE_ID = 4;
    private static final int SymbolId_iterator = 4;
    private static final long serialVersionUID = 1645892441041347273L;
    private Object delegee;
    private NativeFunction function;
    private int lineNumber;
    private String lineSource;
    private Object savedState;
    private State state = State.SUSPENDED_START;

    /* loaded from: classes5.dex */
    public enum State {
        SUSPENDED_START,
        SUSPENDED_YIELD,
        EXECUTING,
        COMPLETED
    }

    /* loaded from: classes5.dex */
    public static final class YieldStarResult {
        private Object result;

        public YieldStarResult(Object obj) {
            this.result = obj;
        }

        public Object getResult() {
            return this.result;
        }
    }

    private ES6Generator() {
    }

    private Object callReturnOptionally(Context context, Scriptable scriptable, Object obj) {
        Object[] objArr;
        Object obj2 = Undefined.instance;
        if (obj2.equals(obj)) {
            objArr = ScriptRuntime.emptyArgs;
        } else {
            objArr = new Object[]{obj};
        }
        Object objectPropNoWarn = ScriptRuntime.getObjectPropNoWarn(this.delegee, "return", context, scriptable);
        if (!obj2.equals(objectPropNoWarn)) {
            if (objectPropNoWarn instanceof Callable) {
                return ((Callable) objectPropNoWarn).call(context, scriptable, ScriptableObject.ensureScriptable(this.delegee), objArr);
            }
            throw ScriptRuntime.typeError2("msg.isnt.function", "return", ScriptRuntime.typeof(objectPropNoWarn));
        }
        return null;
    }

    public static ES6Generator init(ScriptableObject scriptableObject, boolean z) {
        ES6Generator eS6Generator = new ES6Generator();
        if (scriptableObject != null) {
            eS6Generator.setParentScope(scriptableObject);
            eS6Generator.setPrototype(ScriptableObject.getObjectPrototype(scriptableObject));
        }
        eS6Generator.activatePrototypeMap(4);
        if (z) {
            eS6Generator.sealObject();
        }
        if (scriptableObject != null) {
            scriptableObject.associateValue(GENERATOR_TAG, eS6Generator);
        }
        return eS6Generator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
        if (r0 == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
        if (r13.state == r2) goto L25;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.Scriptable resumeAbruptLocal(org.mozilla.javascript.Context r14, org.mozilla.javascript.Scriptable r15, int r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.ES6Generator.resumeAbruptLocal(org.mozilla.javascript.Context, org.mozilla.javascript.Scriptable, int, java.lang.Object):org.mozilla.javascript.Scriptable");
    }

    private Scriptable resumeDelegee(Context context, Scriptable scriptable, Object obj) {
        Object[] objArr;
        try {
            if (Undefined.instance.equals(obj)) {
                objArr = ScriptRuntime.emptyArgs;
            } else {
                objArr = new Object[]{obj};
            }
            Scriptable ensureScriptable = ScriptableObject.ensureScriptable(ScriptRuntime.getPropFunctionAndThis(this.delegee, ES6Iterator.NEXT_METHOD, context, scriptable).call(context, scriptable, ScriptRuntime.lastStoredScriptable(context), objArr));
            if (ScriptRuntime.isIteratorDone(context, ensureScriptable)) {
                this.delegee = null;
                return resumeLocal(context, scriptable, ScriptableObject.getProperty(ensureScriptable, "value"));
            }
            return ensureScriptable;
        } catch (RhinoException e) {
            this.delegee = null;
            return resumeAbruptLocal(context, scriptable, 1, e);
        }
    }

    private Scriptable resumeDelegeeReturn(Context context, Scriptable scriptable, Object obj) {
        try {
            Object callReturnOptionally = callReturnOptionally(context, scriptable, obj);
            if (callReturnOptionally != null) {
                if (ScriptRuntime.isIteratorDone(context, callReturnOptionally)) {
                    this.delegee = null;
                    return resumeAbruptLocal(context, scriptable, 2, ScriptRuntime.getObjectPropNoWarn(callReturnOptionally, "value", context, scriptable));
                }
                return ScriptableObject.ensureScriptable(callReturnOptionally);
            }
            this.delegee = null;
            return resumeAbruptLocal(context, scriptable, 2, obj);
        } catch (RhinoException e) {
            this.delegee = null;
            return resumeAbruptLocal(context, scriptable, 1, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.mozilla.javascript.Scriptable] */
    private Scriptable resumeDelegeeThrow(Context context, Scriptable scriptable, Object obj) {
        boolean z = false;
        try {
            Object call = ScriptRuntime.getPropFunctionAndThis(this.delegee, "throw", context, scriptable).call(context, scriptable, ScriptRuntime.lastStoredScriptable(context), new Object[]{obj});
            if (ScriptRuntime.isIteratorDone(context, call)) {
                try {
                    callReturnOptionally(context, scriptable, Undefined.instance);
                    this.delegee = null;
                    context = resumeLocal(context, scriptable, ScriptRuntime.getObjectProp(call, "value", context, scriptable));
                    return context;
                } catch (RhinoException e) {
                    e = e;
                    z = true;
                    if (!z) {
                        try {
                            try {
                                callReturnOptionally(context, scriptable, Undefined.instance);
                            } catch (RhinoException e2) {
                                Scriptable resumeAbruptLocal = resumeAbruptLocal(context, scriptable, 1, e2);
                                this.delegee = null;
                                return resumeAbruptLocal;
                            }
                        } catch (Throwable th) {
                            this.delegee = null;
                            throw th;
                        }
                    }
                    this.delegee = null;
                    return resumeAbruptLocal(context, scriptable, 1, e);
                }
            }
            return ScriptableObject.ensureScriptable(call);
        } catch (RhinoException e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
        if (r11.state == r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008c, code lost:
        r11.state = org.mozilla.javascript.ES6Generator.State.SUSPENDED_YIELD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b9, code lost:
        if (r11.state == r13) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.Scriptable resumeLocal(org.mozilla.javascript.Context r12, org.mozilla.javascript.Scriptable r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.ES6Generator.resumeLocal(org.mozilla.javascript.Context, org.mozilla.javascript.Scriptable, java.lang.Object):org.mozilla.javascript.Scriptable");
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        if (!idFunctionObject.hasTag(GENERATOR_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        if (scriptable2 instanceof ES6Generator) {
            ES6Generator eS6Generator = (ES6Generator) scriptable2;
            if (objArr.length >= 1) {
                obj = objArr[0];
            } else {
                obj = Undefined.instance;
            }
            if (methodId != 1) {
                if (methodId != 2) {
                    if (methodId != 3) {
                        if (methodId == 4) {
                            return scriptable2;
                        }
                        throw new IllegalArgumentException(String.valueOf(methodId));
                    } else if (eS6Generator.delegee == null) {
                        return eS6Generator.resumeAbruptLocal(context, scriptable, 1, obj);
                    } else {
                        return eS6Generator.resumeDelegeeThrow(context, scriptable, obj);
                    }
                } else if (eS6Generator.delegee == null) {
                    return eS6Generator.resumeAbruptLocal(context, scriptable, 2, obj);
                } else {
                    return eS6Generator.resumeDelegeeReturn(context, scriptable, obj);
                }
            } else if (eS6Generator.delegee == null) {
                return eS6Generator.resumeLocal(context, scriptable, obj);
            } else {
                return eS6Generator.resumeDelegee(context, scriptable, obj);
            }
        }
        throw IdScriptableObject.incompatibleCallError(idFunctionObject);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(Symbol symbol) {
        return SymbolKey.ITERATOR.equals(symbol) ? 4 : 0;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Generator";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        if (i == 4) {
            initPrototypeMethod(GENERATOR_TAG, i, SymbolKey.ITERATOR, "[Symbol.iterator]", 0);
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "throw";
                } else {
                    throw new IllegalArgumentException(String.valueOf(i));
                }
            } else {
                str = "return";
            }
        } else {
            str = ES6Iterator.NEXT_METHOD;
        }
        initPrototypeMethod(GENERATOR_TAG, i, str, 1);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i;
        int length = str.length();
        if (length == 4) {
            str2 = ES6Iterator.NEXT_METHOD;
            i = 1;
        } else if (length == 5) {
            str2 = "throw";
            i = 3;
        } else if (length == 6) {
            str2 = "return";
            i = 2;
        } else {
            str2 = null;
            i = 0;
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            return i;
        }
        return 0;
    }

    public ES6Generator(Scriptable scriptable, NativeFunction nativeFunction, Object obj) {
        this.function = nativeFunction;
        this.savedState = obj;
        Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
        setParentScope(topLevelScope);
        setPrototype((ES6Generator) ScriptableObject.getTopScopeValue(topLevelScope, GENERATOR_TAG));
    }
}
