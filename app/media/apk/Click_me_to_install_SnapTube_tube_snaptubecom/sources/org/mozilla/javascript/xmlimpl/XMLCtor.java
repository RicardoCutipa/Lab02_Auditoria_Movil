package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;
/* loaded from: classes5.dex */
class XMLCtor extends IdFunctionObject {
    private static final int Id_defaultSettings = 1;
    private static final int Id_ignoreComments = 1;
    private static final int Id_ignoreProcessingInstructions = 2;
    private static final int Id_ignoreWhitespace = 3;
    private static final int Id_prettyIndent = 4;
    private static final int Id_prettyPrinting = 5;
    private static final int Id_setSettings = 3;
    private static final int Id_settings = 2;
    private static final int MAX_FUNCTION_ID = 3;
    private static final int MAX_INSTANCE_ID = 5;
    private static final Object XMLCTOR_TAG = "XMLCtor";
    static final long serialVersionUID = -8708195078359817341L;
    private XmlProcessor options;

    public XMLCtor(XML xml, Object obj, int i, int i2) {
        super(xml, obj, i, i2);
        this.options = xml.getProcessor();
        activatePrototypeMap(3);
    }

    private void readSettings(Scriptable scriptable) {
        for (int i = 1; i <= 5; i++) {
            int maxInstanceId = super.getMaxInstanceId() + i;
            Object property = ScriptableObject.getProperty(scriptable, getInstanceIdName(maxInstanceId));
            if (property != Scriptable.NOT_FOUND) {
                if (i != 1 && i != 2 && i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException();
                        }
                    } else {
                        if (!(property instanceof Number)) {
                        }
                        setInstanceIdValue(maxInstanceId, property);
                    }
                }
                if (!(property instanceof Boolean)) {
                }
                setInstanceIdValue(maxInstanceId, property);
            }
        }
    }

    private void writeSetting(Scriptable scriptable) {
        for (int i = 1; i <= 5; i++) {
            int maxInstanceId = super.getMaxInstanceId() + i;
            ScriptableObject.putProperty(scriptable, getInstanceIdName(maxInstanceId), getInstanceIdValue(maxInstanceId));
        }
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        if (!idFunctionObject.hasTag(XMLCTOR_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        if (methodId != 1) {
            if (methodId != 2) {
                if (methodId == 3) {
                    if (objArr.length != 0 && (obj = objArr[0]) != null && obj != Undefined.instance) {
                        if (obj instanceof Scriptable) {
                            readSettings((Scriptable) obj);
                        }
                    } else {
                        this.options.setDefault();
                    }
                    return Undefined.instance;
                }
                throw new IllegalArgumentException(String.valueOf(methodId));
            }
            Scriptable newObject = context.newObject(scriptable);
            writeSetting(newObject);
            return newObject;
        }
        this.options.setDefault();
        Scriptable newObject2 = context.newObject(scriptable);
        writeSetting(newObject2);
        return newObject2;
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public int findInstanceIdInfo(String str) {
        String str2;
        int i;
        int length = str.length();
        int i2 = 0;
        if (length != 12) {
            if (length != 14) {
                if (length != 16) {
                    if (length == 28) {
                        str2 = "ignoreProcessingInstructions";
                        i = 2;
                    }
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "ignoreWhitespace";
                    i = 3;
                }
            } else {
                char charAt = str.charAt(0);
                if (charAt == 'i') {
                    str2 = "ignoreComments";
                    i = 1;
                } else {
                    if (charAt == 'p') {
                        str2 = "prettyPrinting";
                        i = 5;
                    }
                    str2 = null;
                    i = 0;
                }
            }
        } else {
            str2 = "prettyIndent";
            i = 4;
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            i2 = i;
        }
        if (i2 == 0) {
            return super.findInstanceIdInfo(str);
        }
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
            throw new IllegalStateException();
        }
        return IdScriptableObject.instanceIdInfo(6, super.getMaxInstanceId() + i2);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i;
        int length = str.length();
        if (length == 8) {
            str2 = "settings";
            i = 2;
        } else if (length == 11) {
            str2 = "setSettings";
            i = 3;
        } else if (length == 15) {
            str2 = "defaultSettings";
            i = 1;
        } else {
            str2 = null;
            i = 0;
        }
        if (str2 != null && str2 != str && !str2.equals(str)) {
            return 0;
        }
        return i;
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public String getInstanceIdName(int i) {
        int maxInstanceId = i - super.getMaxInstanceId();
        if (maxInstanceId != 1) {
            if (maxInstanceId != 2) {
                if (maxInstanceId != 3) {
                    if (maxInstanceId != 4) {
                        if (maxInstanceId != 5) {
                            return super.getInstanceIdName(i);
                        }
                        return "prettyPrinting";
                    }
                    return "prettyIndent";
                }
                return "ignoreWhitespace";
            }
            return "ignoreProcessingInstructions";
        }
        return "ignoreComments";
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public Object getInstanceIdValue(int i) {
        int maxInstanceId = i - super.getMaxInstanceId();
        if (maxInstanceId != 1) {
            if (maxInstanceId != 2) {
                if (maxInstanceId != 3) {
                    if (maxInstanceId != 4) {
                        if (maxInstanceId != 5) {
                            return super.getInstanceIdValue(i);
                        }
                        return ScriptRuntime.wrapBoolean(this.options.isPrettyPrinting());
                    }
                    return ScriptRuntime.wrapInt(this.options.getPrettyIndent());
                }
                return ScriptRuntime.wrapBoolean(this.options.isIgnoreWhitespace());
            }
            return ScriptRuntime.wrapBoolean(this.options.isIgnoreProcessingInstructions());
        }
        return ScriptRuntime.wrapBoolean(this.options.isIgnoreComments());
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public int getMaxInstanceId() {
        return super.getMaxInstanceId() + 5;
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public boolean hasInstance(Scriptable scriptable) {
        if (!(scriptable instanceof XML) && !(scriptable instanceof XMLList)) {
            return false;
        }
        return true;
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str2 = "setSettings";
                    initPrototypeMethod(XMLCTOR_TAG, i, str2, i2);
                }
                throw new IllegalArgumentException(String.valueOf(i));
            }
            str = "settings";
        } else {
            str = "defaultSettings";
        }
        str2 = str;
        i2 = 0;
        initPrototypeMethod(XMLCTOR_TAG, i, str2, i2);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    public void setInstanceIdValue(int i, Object obj) {
        int maxInstanceId = i - super.getMaxInstanceId();
        if (maxInstanceId != 1) {
            if (maxInstanceId != 2) {
                if (maxInstanceId != 3) {
                    if (maxInstanceId != 4) {
                        if (maxInstanceId != 5) {
                            super.setInstanceIdValue(i, obj);
                            return;
                        } else {
                            this.options.setPrettyPrinting(ScriptRuntime.toBoolean(obj));
                            return;
                        }
                    }
                    this.options.setPrettyIndent(ScriptRuntime.toInt32(obj));
                    return;
                }
                this.options.setIgnoreWhitespace(ScriptRuntime.toBoolean(obj));
                return;
            }
            this.options.setIgnoreProcessingInstructions(ScriptRuntime.toBoolean(obj));
            return;
        }
        this.options.setIgnoreComments(ScriptRuntime.toBoolean(obj));
    }
}
