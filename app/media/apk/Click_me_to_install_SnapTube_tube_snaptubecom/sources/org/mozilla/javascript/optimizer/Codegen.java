package org.mozilla.javascript.optimizer;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.player_guide.c;
import java.util.HashMap;
import java.util.List;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Evaluator;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.GeneratedClassLoader;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeFunction;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.SecurityController;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.ScriptNode;
/* loaded from: classes5.dex */
public class Codegen implements Evaluator {
    static final String DEFAULT_MAIN_METHOD_CLASS = "org.mozilla.javascript.optimizer.OptRuntime";
    static final String FUNCTION_CONSTRUCTOR_SIGNATURE = "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V";
    static final String FUNCTION_INIT_SIGNATURE = "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V";
    static final String ID_FIELD_NAME = "_id";
    static final String REGEXP_INIT_METHOD_NAME = "_reInit";
    static final String REGEXP_INIT_METHOD_SIGNATURE = "(Lorg/mozilla/javascript/Context;)V";
    private static final String SUPER_CLASS_NAME = "org.mozilla.javascript.NativeFunction";
    private static final Object globalLock = new Object();
    private static int globalSerialClassCounter;
    private CompilerEnvirons compilerEnv;
    private ObjArray directCallTargets;
    private double[] itsConstantList;
    private int itsConstantListSize;
    String mainClassName;
    String mainClassSignature;
    private String mainMethodClass = DEFAULT_MAIN_METHOD_CLASS;
    private ObjToIntMap scriptOrFnIndexes;
    ScriptNode[] scriptOrFnNodes;

    private static void addDoubleWrap(ClassFileWriter classFileWriter) {
        classFileWriter.F(184, "org/mozilla/javascript/optimizer/OptRuntime", "wrapDouble", "(D)Ljava/lang/Double;");
    }

    public static RuntimeException badTree() {
        throw new RuntimeException("Bad tree in codegen");
    }

    private static void collectScriptNodes_r(ScriptNode scriptNode, ObjArray objArray) {
        objArray.add(scriptNode);
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            collectScriptNodes_r(scriptNode.getFunctionNode(i), objArray);
        }
    }

    private Class<?> defineClass(Object obj, Object obj2) {
        Object[] objArr = (Object[]) obj;
        String str = (String) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        GeneratedClassLoader createLoader = SecurityController.createLoader(getClass().getClassLoader(), obj2);
        try {
            Class<?> defineClass = createLoader.defineClass(str, bArr);
            createLoader.linkClass(defineClass);
            return defineClass;
        } catch (IllegalArgumentException | SecurityException e) {
            throw new RuntimeException("Malformed optimizer package " + e);
        }
    }

    private void emitConstantDudeInitializers(ClassFileWriter classFileWriter) {
        int i = this.itsConstantListSize;
        if (i == 0) {
            return;
        }
        classFileWriter.E0("<clinit>", "()V", (short) 24);
        double[] dArr = this.itsConstantList;
        for (int i2 = 0; i2 != i; i2++) {
            double d = dArr[i2];
            String str = "_k" + i2;
            String staticConstantWrapperType = getStaticConstantWrapperType(d);
            classFileWriter.B(str, staticConstantWrapperType, (short) 10);
            int i3 = (int) d;
            if (i3 == d) {
                classFileWriter.P(i3);
                classFileWriter.F(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            } else {
                classFileWriter.O(d);
                addDoubleWrap(classFileWriter);
            }
            classFileWriter.u(179, this.mainClassName, str, staticConstantWrapperType);
        }
        classFileWriter.r(177);
        classFileWriter.F0((short) 0);
    }

    private void emitDirectConstructor(ClassFileWriter classFileWriter, OptFunctionNode optFunctionNode) {
        classFileWriter.E0(getDirectCtorName(optFunctionNode.fnode), getBodyMethodSignature(optFunctionNode.fnode), (short) 10);
        int paramCount = optFunctionNode.fnode.getParamCount();
        int i = paramCount * 3;
        int i2 = i + 4;
        int i3 = i + 5;
        classFileWriter.v(0);
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.F(182, "org/mozilla/javascript/BaseFunction", "createObject", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
        classFileWriter.w(i3);
        classFileWriter.v(0);
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.v(i3);
        for (int i4 = 0; i4 < paramCount; i4++) {
            int i5 = i4 * 3;
            classFileWriter.v(i5 + 4);
            classFileWriter.x(i5 + 5);
        }
        classFileWriter.v(i2);
        classFileWriter.F(184, this.mainClassName, getBodyMethodName(optFunctionNode.fnode), getBodyMethodSignature(optFunctionNode.fnode));
        int q = classFileWriter.q();
        classFileWriter.r(89);
        classFileWriter.t(193, "org/mozilla/javascript/Scriptable");
        classFileWriter.s(Token.SET, q);
        classFileWriter.t(PsExtractor.AUDIO_STREAM, "org/mozilla/javascript/Scriptable");
        classFileWriter.r(176);
        classFileWriter.q0(q);
        classFileWriter.v(i3);
        classFileWriter.r(176);
        classFileWriter.F0((short) (i + 6));
    }

    private void emitRegExpInit(ClassFileWriter classFileWriter) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
            if (i2 == scriptNodeArr.length) {
                break;
            }
            i3 += scriptNodeArr[i2].getRegexpCount();
            i2++;
        }
        if (i3 == 0) {
            return;
        }
        short s = 10;
        classFileWriter.E0(REGEXP_INIT_METHOD_NAME, REGEXP_INIT_METHOD_SIGNATURE, (short) 10);
        classFileWriter.B("_reInitDone", "Z", (short) 74);
        classFileWriter.u(178, this.mainClassName, "_reInitDone", "Z");
        int q = classFileWriter.q();
        classFileWriter.s(Token.SET, q);
        classFileWriter.r(177);
        classFileWriter.q0(q);
        classFileWriter.v(0);
        classFileWriter.F(184, "org/mozilla/javascript/ScriptRuntime", "checkRegExpProxy", "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/RegExpProxy;");
        classFileWriter.w(1);
        int i4 = 0;
        while (true) {
            ScriptNode[] scriptNodeArr2 = this.scriptOrFnNodes;
            if (i4 != scriptNodeArr2.length) {
                ScriptNode scriptNode = scriptNodeArr2[i4];
                int regexpCount = scriptNode.getRegexpCount();
                int i5 = 0;
                while (i5 != regexpCount) {
                    String compiledRegexpName = getCompiledRegexpName(scriptNode, i5);
                    String regexpString = scriptNode.getRegexpString(i5);
                    String regexpFlags = scriptNode.getRegexpFlags(i5);
                    classFileWriter.B(compiledRegexpName, "Ljava/lang/Object;", s);
                    classFileWriter.v(1);
                    classFileWriter.v(i);
                    classFileWriter.R(regexpString);
                    if (regexpFlags == null) {
                        classFileWriter.r(1);
                    } else {
                        classFileWriter.R(regexpFlags);
                    }
                    classFileWriter.F(185, "org/mozilla/javascript/RegExpProxy", "compileRegExp", "(Lorg/mozilla/javascript/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;");
                    classFileWriter.u(179, this.mainClassName, compiledRegexpName, "Ljava/lang/Object;");
                    i5++;
                    i = 0;
                    s = 10;
                }
                i4++;
                i = 0;
                s = 10;
            } else {
                classFileWriter.P(1);
                classFileWriter.u(179, this.mainClassName, "_reInitDone", "Z");
                classFileWriter.r(177);
                classFileWriter.F0((short) 2);
                return;
            }
        }
    }

    private void generateCallMethod(ClassFileWriter classFileWriter, boolean z) {
        boolean z2;
        int i;
        int paramCount;
        classFileWriter.E0(NotificationCompat.CATEGORY_CALL, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;", (short) 17);
        int q = classFileWriter.q();
        classFileWriter.v(1);
        classFileWriter.F(184, "org/mozilla/javascript/ScriptRuntime", "hasTopCall", "(Lorg/mozilla/javascript/Context;)Z");
        classFileWriter.s(Token.LET, q);
        classFileWriter.v(0);
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.v(3);
        classFileWriter.v(4);
        classFileWriter.S(z);
        classFileWriter.F(184, "org/mozilla/javascript/ScriptRuntime", "doTopCall", "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Z)Ljava/lang/Object;");
        classFileWriter.r(176);
        classFileWriter.q0(q);
        classFileWriter.v(0);
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.v(3);
        classFileWriter.v(4);
        int length = this.scriptOrFnNodes.length;
        if (2 <= length) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            classFileWriter.N();
            classFileWriter.u(Context.VERSION_1_8, classFileWriter.j0(), ID_FIELD_NAME, "I");
            i = classFileWriter.V(1, length - 1);
        } else {
            i = 0;
        }
        short s = 0;
        for (int i2 = 0; i2 != length; i2++) {
            ScriptNode scriptNode = this.scriptOrFnNodes[i2];
            if (z2) {
                if (i2 == 0) {
                    classFileWriter.u0(i);
                    s = classFileWriter.n0();
                } else {
                    classFileWriter.t0(i, i2 - 1, s);
                }
            }
            if (scriptNode.getType() == 110) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
                if (optFunctionNode.isTargetOfDirectCall() && (paramCount = optFunctionNode.fnode.getParamCount()) != 0) {
                    for (int i3 = 0; i3 != paramCount; i3++) {
                        classFileWriter.r(190);
                        classFileWriter.P(i3);
                        int q2 = classFileWriter.q();
                        int q3 = classFileWriter.q();
                        classFileWriter.s(Token.METHOD, q2);
                        classFileWriter.v(4);
                        classFileWriter.P(i3);
                        classFileWriter.r(50);
                        classFileWriter.s(Token.LAST_TOKEN, q3);
                        classFileWriter.q0(q2);
                        pushUndefined(classFileWriter);
                        classFileWriter.q0(q3);
                        classFileWriter.Z(-1);
                        classFileWriter.O(0.0d);
                        classFileWriter.v(4);
                    }
                }
            }
            classFileWriter.F(184, this.mainClassName, getBodyMethodName(scriptNode), getBodyMethodSignature(scriptNode));
            classFileWriter.r(176);
        }
        classFileWriter.F0((short) 5);
    }

    private byte[] generateCode(String str) {
        boolean z;
        String str2;
        boolean z2 = true;
        if (this.scriptOrFnNodes[0].getType() == 137) {
            z = true;
        } else {
            z = false;
        }
        ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
        if (scriptNodeArr.length <= 1 && z) {
            z2 = false;
        }
        boolean isInStrictMode = scriptNodeArr[0].isInStrictMode();
        if (this.compilerEnv.isGenerateDebugInfo()) {
            str2 = this.scriptOrFnNodes[0].getSourceName();
        } else {
            str2 = null;
        }
        ClassFileWriter classFileWriter = new ClassFileWriter(this.mainClassName, SUPER_CLASS_NAME, str2);
        classFileWriter.B(ID_FIELD_NAME, "I", (short) 2);
        if (z2) {
            generateFunctionConstructor(classFileWriter);
        }
        if (z) {
            classFileWriter.E("org/mozilla/javascript/Script");
            generateScriptCtor(classFileWriter);
            generateMain(classFileWriter);
            generateExecute(classFileWriter);
        }
        generateCallMethod(classFileWriter, isInStrictMode);
        generateResumeGenerator(classFileWriter);
        generateNativeFunctionOverrides(classFileWriter, str);
        int length = this.scriptOrFnNodes.length;
        for (int i = 0; i != length; i++) {
            ScriptNode scriptNode = this.scriptOrFnNodes[i];
            BodyCodegen bodyCodegen = new BodyCodegen();
            bodyCodegen.cfw = classFileWriter;
            bodyCodegen.codegen = this;
            bodyCodegen.compilerEnv = this.compilerEnv;
            bodyCodegen.scriptOrFn = scriptNode;
            bodyCodegen.scriptOrFnIndex = i;
            bodyCodegen.generateBodyCode();
            if (scriptNode.getType() == 110) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
                generateFunctionInit(classFileWriter, optFunctionNode);
                if (optFunctionNode.isTargetOfDirectCall()) {
                    emitDirectConstructor(classFileWriter, optFunctionNode);
                }
            }
        }
        emitRegExpInit(classFileWriter);
        emitConstantDudeInitializers(classFileWriter);
        return classFileWriter.G0();
    }

    private static void generateExecute(ClassFileWriter classFileWriter) {
        classFileWriter.E0("exec", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;", (short) 17);
        classFileWriter.N();
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.r(89);
        classFileWriter.r(1);
        classFileWriter.F(182, classFileWriter.j0(), NotificationCompat.CATEGORY_CALL, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;");
        classFileWriter.r(176);
        classFileWriter.F0((short) 3);
    }

    private void generateFunctionConstructor(ClassFileWriter classFileWriter) {
        int i;
        int i2;
        boolean z = true;
        classFileWriter.E0("<init>", FUNCTION_CONSTRUCTOR_SIGNATURE, (short) 1);
        short s = 0;
        classFileWriter.v(0);
        classFileWriter.F(183, SUPER_CLASS_NAME, "<init>", "()V");
        classFileWriter.N();
        classFileWriter.C(3);
        classFileWriter.u(181, classFileWriter.j0(), ID_FIELD_NAME, "I");
        classFileWriter.N();
        classFileWriter.v(2);
        classFileWriter.v(1);
        if (this.scriptOrFnNodes[0].getType() == 137) {
            i = 1;
        } else {
            i = 0;
        }
        int length = this.scriptOrFnNodes.length;
        if (i != length) {
            if (2 > length - i) {
                z = false;
            }
            if (z) {
                classFileWriter.C(3);
                i2 = classFileWriter.V(i + 1, length - 1);
            } else {
                i2 = 0;
            }
            for (int i3 = i; i3 != length; i3++) {
                if (z) {
                    if (i3 == i) {
                        classFileWriter.u0(i2);
                        s = classFileWriter.n0();
                    } else {
                        classFileWriter.t0(i2, (i3 - 1) - i, s);
                    }
                }
                classFileWriter.F(183, this.mainClassName, getFunctionInitMethodName(OptFunctionNode.get(this.scriptOrFnNodes[i3])), FUNCTION_INIT_SIGNATURE);
                classFileWriter.r(177);
            }
            classFileWriter.F0((short) 4);
            return;
        }
        throw badTree();
    }

    private void generateFunctionInit(ClassFileWriter classFileWriter, OptFunctionNode optFunctionNode) {
        classFileWriter.E0(getFunctionInitMethodName(optFunctionNode), FUNCTION_INIT_SIGNATURE, (short) 18);
        classFileWriter.N();
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.F(182, "org/mozilla/javascript/NativeFunction", "initScriptFunction", FUNCTION_INIT_SIGNATURE);
        if (optFunctionNode.fnode.getRegexpCount() != 0) {
            classFileWriter.v(1);
            classFileWriter.F(184, this.mainClassName, REGEXP_INIT_METHOD_NAME, REGEXP_INIT_METHOD_SIGNATURE);
        }
        classFileWriter.r(177);
        classFileWriter.F0((short) 3);
    }

    private void generateMain(ClassFileWriter classFileWriter) {
        classFileWriter.E0("main", "([Ljava/lang/String;)V", (short) 9);
        classFileWriter.t(187, classFileWriter.j0());
        classFileWriter.r(89);
        classFileWriter.F(183, classFileWriter.j0(), "<init>", "()V");
        classFileWriter.r(42);
        classFileWriter.F(184, this.mainMethodClass, "main", "(Lorg/mozilla/javascript/Script;[Ljava/lang/String;)V");
        classFileWriter.r(177);
        classFileWriter.F0((short) 1);
    }

    private void generateNativeFunctionOverrides(ClassFileWriter classFileWriter, String str) {
        short s;
        int i;
        short s2 = 1;
        classFileWriter.E0("getLanguageVersion", "()I", (short) 1);
        classFileWriter.P(this.compilerEnv.getLanguageVersion());
        int i2 = 172;
        classFileWriter.r(172);
        classFileWriter.F0((short) 1);
        int i3 = 0;
        while (i3 != 7) {
            if (i3 != 4 || str != null) {
                int i4 = 3;
                switch (i3) {
                    case 0:
                        classFileWriter.E0("getFunctionName", "()Ljava/lang/String;", s2);
                        s = 1;
                        break;
                    case 1:
                        classFileWriter.E0("getParamCount", "()I", s2);
                        s = 1;
                        break;
                    case 2:
                        classFileWriter.E0("getParamAndVarCount", "()I", s2);
                        s = 1;
                        break;
                    case 3:
                        classFileWriter.E0("getParamOrVarName", "(I)Ljava/lang/String;", s2);
                        s = 2;
                        break;
                    case 4:
                        classFileWriter.E0("getEncodedSource", "()Ljava/lang/String;", s2);
                        classFileWriter.R(str);
                        s = 1;
                        break;
                    case 5:
                        classFileWriter.E0("getParamOrVarConst", "(I)Z", s2);
                        s = 3;
                        break;
                    case 6:
                        classFileWriter.E0("isGeneratorFunction", "()Z", (short) 4);
                        s = 1;
                        break;
                    default:
                        throw Kit.codeBug();
                }
                int length = this.scriptOrFnNodes.length;
                if (length > s2) {
                    classFileWriter.N();
                    classFileWriter.u(Context.VERSION_1_8, classFileWriter.j0(), ID_FIELD_NAME, "I");
                    i = classFileWriter.V(s2, length - 1);
                } else {
                    i = 0;
                }
                int i5 = 0;
                short s3 = 0;
                while (i5 != length) {
                    ScriptNode scriptNode = this.scriptOrFnNodes[i5];
                    if (i5 == 0) {
                        if (length > s2) {
                            classFileWriter.u0(i);
                            s3 = classFileWriter.n0();
                        }
                    } else {
                        classFileWriter.t0(i, i5 - 1, s3);
                    }
                    switch (i3) {
                        case 0:
                            if (scriptNode.getType() == 137) {
                                classFileWriter.R("");
                            } else {
                                classFileWriter.R(((FunctionNode) scriptNode).getName());
                            }
                            classFileWriter.r(176);
                            break;
                        case 1:
                            classFileWriter.P(scriptNode.getParamCount());
                            classFileWriter.r(i2);
                            break;
                        case 2:
                            classFileWriter.P(scriptNode.getParamAndVarCount());
                            i2 = 172;
                            classFileWriter.r(172);
                            break;
                        case 3:
                            int paramAndVarCount = scriptNode.getParamAndVarCount();
                            if (paramAndVarCount == 0) {
                                classFileWriter.r(1);
                                classFileWriter.r(176);
                                break;
                            } else if (paramAndVarCount == 1) {
                                classFileWriter.R(scriptNode.getParamOrVarName(0));
                                classFileWriter.r(176);
                                break;
                            } else {
                                classFileWriter.C(1);
                                int V = classFileWriter.V(1, paramAndVarCount - 1);
                                int i6 = 0;
                                while (i6 != paramAndVarCount) {
                                    if (classFileWriter.n0() != 0) {
                                        Kit.codeBug();
                                    }
                                    String paramOrVarName = scriptNode.getParamOrVarName(i6);
                                    if (i6 == 0) {
                                        classFileWriter.u0(V);
                                    } else {
                                        classFileWriter.t0(V, i6 - 1, 0);
                                    }
                                    classFileWriter.R(paramOrVarName);
                                    classFileWriter.r(176);
                                    i6++;
                                    i2 = 172;
                                }
                                break;
                            }
                        case 4:
                            classFileWriter.P(scriptNode.getEncodedSourceStart());
                            classFileWriter.P(scriptNode.getEncodedSourceEnd());
                            classFileWriter.F(182, "java/lang/String", "substring", "(II)Ljava/lang/String;");
                            classFileWriter.r(176);
                            break;
                        case 5:
                            int paramAndVarCount2 = scriptNode.getParamAndVarCount();
                            boolean[] paramAndVarConst = scriptNode.getParamAndVarConst();
                            if (paramAndVarCount2 == 0) {
                                classFileWriter.r(i4);
                                classFileWriter.r(i2);
                                break;
                            } else if (paramAndVarCount2 == s2) {
                                classFileWriter.S(paramAndVarConst[0]);
                                classFileWriter.r(i2);
                                break;
                            } else {
                                classFileWriter.C(s2);
                                int V2 = classFileWriter.V(s2, paramAndVarCount2 - 1);
                                for (int i7 = 0; i7 != paramAndVarCount2; i7++) {
                                    if (classFileWriter.n0() != 0) {
                                        Kit.codeBug();
                                    }
                                    if (i7 == 0) {
                                        classFileWriter.u0(V2);
                                    } else {
                                        classFileWriter.t0(V2, i7 - 1, 0);
                                    }
                                    classFileWriter.S(paramAndVarConst[i7]);
                                    classFileWriter.r(i2);
                                }
                                break;
                            }
                        case 6:
                            if (scriptNode instanceof FunctionNode) {
                                classFileWriter.S(((FunctionNode) scriptNode).isES6Generator());
                            } else {
                                classFileWriter.S(false);
                            }
                            classFileWriter.r(i2);
                            break;
                        default:
                            throw Kit.codeBug();
                    }
                    i5++;
                    s2 = 1;
                    i4 = 3;
                }
                classFileWriter.F0(s);
            }
            i3++;
            s2 = 1;
        }
    }

    private void generateResumeGenerator(ClassFileWriter classFileWriter) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
            if (i2 >= scriptNodeArr.length) {
                break;
            }
            if (isGenerator(scriptNodeArr[i2])) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            return;
        }
        classFileWriter.E0("resumeGenerator", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", (short) 17);
        classFileWriter.v(0);
        classFileWriter.v(1);
        classFileWriter.v(2);
        classFileWriter.v(4);
        classFileWriter.v(5);
        classFileWriter.C(3);
        classFileWriter.N();
        classFileWriter.u(Context.VERSION_1_8, classFileWriter.j0(), ID_FIELD_NAME, "I");
        int V = classFileWriter.V(0, this.scriptOrFnNodes.length - 1);
        classFileWriter.u0(V);
        int q = classFileWriter.q();
        while (true) {
            ScriptNode[] scriptNodeArr2 = this.scriptOrFnNodes;
            if (i < scriptNodeArr2.length) {
                ScriptNode scriptNode = scriptNodeArr2[i];
                classFileWriter.t0(V, i, 6);
                if (isGenerator(scriptNode)) {
                    String str = this.mainClassName;
                    classFileWriter.F(184, str, getBodyMethodName(scriptNode) + "_gen", "(" + this.mainClassSignature + "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/Object;");
                    classFileWriter.r(176);
                } else {
                    classFileWriter.s(Token.LAST_TOKEN, q);
                }
                i++;
            } else {
                classFileWriter.q0(q);
                pushUndefined(classFileWriter);
                classFileWriter.r(176);
                classFileWriter.F0((short) 6);
                return;
            }
        }
    }

    private static void generateScriptCtor(ClassFileWriter classFileWriter) {
        classFileWriter.E0("<init>", "()V", (short) 1);
        classFileWriter.N();
        classFileWriter.F(183, SUPER_CLASS_NAME, "<init>", "()V");
        classFileWriter.N();
        classFileWriter.P(0);
        classFileWriter.u(181, classFileWriter.j0(), ID_FIELD_NAME, "I");
        classFileWriter.r(177);
        classFileWriter.F0((short) 1);
    }

    private static String getStaticConstantWrapperType(double d) {
        if (((int) d) == d) {
            return "Ljava/lang/Integer;";
        }
        return "Ljava/lang/Double;";
    }

    private static void initOptFunctions_r(ScriptNode scriptNode) {
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            FunctionNode functionNode = scriptNode.getFunctionNode(i);
            new OptFunctionNode(functionNode);
            initOptFunctions_r(functionNode);
        }
    }

    private void initScriptNodesData(ScriptNode scriptNode) {
        ObjArray objArray = new ObjArray();
        collectScriptNodes_r(scriptNode, objArray);
        int size = objArray.size();
        ScriptNode[] scriptNodeArr = new ScriptNode[size];
        this.scriptOrFnNodes = scriptNodeArr;
        objArray.toArray(scriptNodeArr);
        this.scriptOrFnIndexes = new ObjToIntMap(size);
        for (int i = 0; i != size; i++) {
            this.scriptOrFnIndexes.put(this.scriptOrFnNodes[i], i);
        }
    }

    public static boolean isGenerator(ScriptNode scriptNode) {
        if (scriptNode.getType() == 110 && ((FunctionNode) scriptNode).isGenerator()) {
            return true;
        }
        return false;
    }

    public static void pushUndefined(ClassFileWriter classFileWriter) {
        classFileWriter.u(178, "org/mozilla/javascript/Undefined", "instance", "Ljava/lang/Object;");
    }

    private void transform(ScriptNode scriptNode) {
        initOptFunctions_r(scriptNode);
        int optimizationLevel = this.compilerEnv.getOptimizationLevel();
        HashMap hashMap = null;
        if (optimizationLevel > 0 && scriptNode.getType() == 137) {
            int functionCount = scriptNode.getFunctionCount();
            for (int i = 0; i != functionCount; i++) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode, i);
                if (optFunctionNode.fnode.getFunctionType() == 1) {
                    String name = optFunctionNode.fnode.getName();
                    if (name.length() != 0) {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        hashMap.put(name, optFunctionNode);
                    }
                }
            }
        }
        if (hashMap != null) {
            this.directCallTargets = new ObjArray();
        }
        new OptTransformer(hashMap, this.directCallTargets).transform(scriptNode, this.compilerEnv);
        if (optimizationLevel > 0) {
            new Optimizer().optimize(scriptNode);
        }
    }

    @Override // org.mozilla.javascript.Evaluator
    public void captureStackInfo(RhinoException rhinoException) {
        throw new UnsupportedOperationException();
    }

    public String cleanName(ScriptNode scriptNode) {
        if (scriptNode instanceof FunctionNode) {
            Name functionName = ((FunctionNode) scriptNode).getFunctionName();
            if (functionName == null) {
                return "anonymous";
            }
            return functionName.getIdentifier();
        }
        return "script";
    }

    @Override // org.mozilla.javascript.Evaluator
    public Object compile(CompilerEnvirons compilerEnvirons, ScriptNode scriptNode, String str, boolean z) {
        int i;
        synchronized (globalLock) {
            i = globalSerialClassCounter + 1;
            globalSerialClassCounter = i;
        }
        String str2 = c.a;
        if (scriptNode.getSourceName().length() > 0) {
            str2 = scriptNode.getSourceName().replaceAll("\\W", "_");
            if (!Character.isJavaIdentifierStart(str2.charAt(0))) {
                str2 = "_" + str2;
            }
        }
        String str3 = "org.mozilla.javascript.gen." + str2 + "_" + i;
        return new Object[]{str3, compileToClassFile(compilerEnvirons, str3, scriptNode, str, z)};
    }

    public byte[] compileToClassFile(CompilerEnvirons compilerEnvirons, String str, ScriptNode scriptNode, String str2, boolean z) {
        this.compilerEnv = compilerEnvirons;
        transform(scriptNode);
        if (z) {
            scriptNode = scriptNode.getFunctionNode(0);
        }
        initScriptNodesData(scriptNode);
        this.mainClassName = str;
        this.mainClassSignature = ClassFileWriter.d0(str);
        return generateCode(str2);
    }

    @Override // org.mozilla.javascript.Evaluator
    public Function createFunctionObject(Context context, Scriptable scriptable, Object obj, Object obj2) {
        try {
            return (NativeFunction) defineClass(obj, obj2).getConstructors()[0].newInstance(scriptable, context, 0);
        } catch (Exception e) {
            throw new RuntimeException("Unable to instantiate compiled class:" + e.toString());
        }
    }

    @Override // org.mozilla.javascript.Evaluator
    public Script createScriptObject(Object obj, Object obj2) {
        try {
            return (Script) defineClass(obj, obj2).newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Unable to instantiate compiled class:" + e.toString());
        }
    }

    public String getBodyMethodName(ScriptNode scriptNode) {
        return "_c_" + cleanName(scriptNode) + "_" + getIndex(scriptNode);
    }

    public String getBodyMethodSignature(ScriptNode scriptNode) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(this.mainClassSignature);
        sb.append("Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;");
        if (scriptNode.getType() == 110) {
            OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
            if (optFunctionNode.isTargetOfDirectCall()) {
                int paramCount = optFunctionNode.fnode.getParamCount();
                for (int i = 0; i != paramCount; i++) {
                    sb.append("Ljava/lang/Object;D");
                }
            }
        }
        sb.append("[Ljava/lang/Object;)Ljava/lang/Object;");
        return sb.toString();
    }

    public String getCompiledRegexpName(ScriptNode scriptNode, int i) {
        return "_re" + getIndex(scriptNode) + "_" + i;
    }

    public String getDirectCtorName(ScriptNode scriptNode) {
        return "_n" + getIndex(scriptNode);
    }

    public String getFunctionInitMethodName(OptFunctionNode optFunctionNode) {
        return "_i" + getIndex(optFunctionNode.fnode);
    }

    public int getIndex(ScriptNode scriptNode) {
        return this.scriptOrFnIndexes.getExisting(scriptNode);
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getPatchedStack(RhinoException rhinoException, String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.mozilla.javascript.Evaluator
    public List<String> getScriptStack(RhinoException rhinoException) {
        throw new UnsupportedOperationException();
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getSourcePositionFromStack(Context context, int[] iArr) {
        throw new UnsupportedOperationException();
    }

    public void pushNumberAsObject(ClassFileWriter classFileWriter, double d) {
        if (d == 0.0d) {
            if (1.0d / d > 0.0d) {
                classFileWriter.u(178, "org/mozilla/javascript/ScriptRuntime", "zeroObj", "Ljava/lang/Double;");
                return;
            }
            classFileWriter.O(d);
            addDoubleWrap(classFileWriter);
        } else if (d == 1.0d) {
            classFileWriter.u(178, "org/mozilla/javascript/optimizer/OptRuntime", "oneObj", "Ljava/lang/Double;");
        } else if (d == -1.0d) {
            classFileWriter.u(178, "org/mozilla/javascript/optimizer/OptRuntime", "minusOneObj", "Ljava/lang/Double;");
        } else if (Double.isNaN(d)) {
            classFileWriter.u(178, "org/mozilla/javascript/ScriptRuntime", "NaNobj", "Ljava/lang/Double;");
        } else {
            int i = this.itsConstantListSize;
            if (i >= 2000) {
                classFileWriter.O(d);
                addDoubleWrap(classFileWriter);
                return;
            }
            int i2 = 0;
            if (i == 0) {
                this.itsConstantList = new double[64];
            } else {
                double[] dArr = this.itsConstantList;
                int i3 = 0;
                while (i3 != i && dArr[i3] != d) {
                    i3++;
                }
                if (i == dArr.length) {
                    double[] dArr2 = new double[i * 2];
                    System.arraycopy(this.itsConstantList, 0, dArr2, 0, i);
                    this.itsConstantList = dArr2;
                }
                i2 = i3;
            }
            if (i2 == i) {
                this.itsConstantList[i] = d;
                this.itsConstantListSize = i + 1;
            }
            classFileWriter.u(178, this.mainClassName, "_k" + i2, getStaticConstantWrapperType(d));
        }
    }

    @Override // org.mozilla.javascript.Evaluator
    public void setEvalScriptFlag(Script script) {
        throw new UnsupportedOperationException();
    }

    public void setMainMethodClass(String str) {
        this.mainMethodClass = str;
    }
}
