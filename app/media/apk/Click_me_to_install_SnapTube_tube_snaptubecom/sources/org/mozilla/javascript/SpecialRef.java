package org.mozilla.javascript;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SpecialRef extends Ref {
    private static final int SPECIAL_NONE = 0;
    private static final int SPECIAL_PARENT = 2;
    private static final int SPECIAL_PROTO = 1;
    private static final long serialVersionUID = -7521596632456797847L;
    private String name;
    private Scriptable target;
    private int type;

    private SpecialRef(Scriptable scriptable, int i, String str) {
        this.target = scriptable;
        this.type = i;
        this.name = str;
    }

    public static Ref createSpecial(Context context, Scriptable scriptable, Object obj, String str) {
        int i;
        Scriptable objectOrNull = ScriptRuntime.toObjectOrNull(context, obj, scriptable);
        if (objectOrNull != null) {
            if (str.equals("__proto__")) {
                i = 1;
            } else if (str.equals("__parent__")) {
                i = 2;
            } else {
                throw new IllegalArgumentException(str);
            }
            if (!context.hasFeature(5)) {
                i = 0;
            }
            return new SpecialRef(objectOrNull, i, str);
        }
        throw ScriptRuntime.undefReadError(obj, str);
    }

    @Override // org.mozilla.javascript.Ref
    public boolean delete(Context context) {
        if (this.type == 0) {
            return ScriptRuntime.deleteObjectElem(this.target, this.name, context);
        }
        return false;
    }

    @Override // org.mozilla.javascript.Ref
    public Object get(Context context) {
        int i = this.type;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.target.getParentScope();
                }
                throw Kit.codeBug();
            }
            return this.target.getPrototype();
        }
        return ScriptRuntime.getObjectProp(this.target, this.name, context);
    }

    @Override // org.mozilla.javascript.Ref
    public boolean has(Context context) {
        if (this.type == 0) {
            return ScriptRuntime.hasObjectElem(this.target, this.name, context);
        }
        return true;
    }

    @Override // org.mozilla.javascript.Ref
    @Deprecated
    public Object set(Context context, Object obj) {
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    @Override // org.mozilla.javascript.Ref
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object set(org.mozilla.javascript.Context r4, org.mozilla.javascript.Scriptable r5, java.lang.Object r6) {
        /*
            r3 = this;
            int r0 = r3.type
            if (r0 == 0) goto L6f
            r1 = 1
            if (r0 == r1) goto L10
            r2 = 2
            if (r0 != r2) goto Lb
            goto L10
        Lb:
            java.lang.RuntimeException r4 = org.mozilla.javascript.Kit.codeBug()
            throw r4
        L10:
            org.mozilla.javascript.Scriptable r5 = org.mozilla.javascript.ScriptRuntime.toObjectOrNull(r4, r6, r5)
            if (r5 == 0) goto L34
            r0 = r5
        L17:
            org.mozilla.javascript.Scriptable r2 = r3.target
            if (r0 == r2) goto L2b
            int r2 = r3.type
            if (r2 != r1) goto L24
            org.mozilla.javascript.Scriptable r0 = r0.getPrototype()
            goto L28
        L24:
            org.mozilla.javascript.Scriptable r0 = r0.getParentScope()
        L28:
            if (r0 != 0) goto L17
            goto L34
        L2b:
            java.lang.String r4 = "msg.cyclic.value"
            java.lang.String r5 = r3.name
            org.mozilla.javascript.EvaluatorException r4 = org.mozilla.javascript.Context.reportRuntimeError1(r4, r5)
            throw r4
        L34:
            int r0 = r3.type
            if (r0 != r1) goto L69
            int r4 = r4.getLanguageVersion()
            r0 = 200(0xc8, float:2.8E-43)
            if (r4 < r0) goto L63
            java.lang.String r4 = "object"
            if (r6 == 0) goto L4e
            java.lang.String r6 = org.mozilla.javascript.ScriptRuntime.typeof(r6)
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L5a
        L4e:
            org.mozilla.javascript.Scriptable r6 = r3.target
            java.lang.String r6 = org.mozilla.javascript.ScriptRuntime.typeof(r6)
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L5d
        L5a:
            java.lang.Object r4 = org.mozilla.javascript.Undefined.instance
            return r4
        L5d:
            org.mozilla.javascript.Scriptable r4 = r3.target
            r4.setPrototype(r5)
            goto L6e
        L63:
            org.mozilla.javascript.Scriptable r4 = r3.target
            r4.setPrototype(r5)
            goto L6e
        L69:
            org.mozilla.javascript.Scriptable r4 = r3.target
            r4.setParentScope(r5)
        L6e:
            return r5
        L6f:
            org.mozilla.javascript.Scriptable r5 = r3.target
            java.lang.String r0 = r3.name
            java.lang.Object r4 = org.mozilla.javascript.ScriptRuntime.setObjectProp(r5, r0, r6, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.SpecialRef.set(org.mozilla.javascript.Context, org.mozilla.javascript.Scriptable, java.lang.Object):java.lang.Object");
    }
}
