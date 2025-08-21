package org.mozilla.javascript;

import com.snaptube.taskManager.CombinTask;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.mozilla.javascript.ES6Generator;
import org.mozilla.javascript.Interpreter;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.debug.DebugFrame;
import org.mozilla.javascript.debug.Debugger;
/* loaded from: classes5.dex */
public final class Interpreter extends Icode implements Evaluator {
    static final int EXCEPTION_HANDLER_SLOT = 2;
    static final int EXCEPTION_LOCAL_SLOT = 4;
    static final int EXCEPTION_SCOPE_SLOT = 5;
    static final int EXCEPTION_SLOT_SIZE = 6;
    static final int EXCEPTION_TRY_END_SLOT = 1;
    static final int EXCEPTION_TRY_START_SLOT = 0;
    static final int EXCEPTION_TYPE_SLOT = 3;
    InterpreterData itsData;

    /* loaded from: classes5.dex */
    public static final class ContinuationJump implements Serializable {
        private static final long serialVersionUID = 7687739156004308247L;
        CallFrame branchFrame;
        CallFrame capturedFrame;
        Object result;
        double resultDbl;

        public ContinuationJump(NativeContinuation nativeContinuation, CallFrame callFrame) {
            CallFrame callFrame2 = (CallFrame) nativeContinuation.getImplementation();
            this.capturedFrame = callFrame2;
            if (callFrame2 != null && callFrame != null) {
                int i = callFrame2.frameIndex - callFrame.frameIndex;
                if (i != 0) {
                    if (i < 0) {
                        i = -i;
                    } else {
                        callFrame = callFrame2;
                        callFrame2 = callFrame;
                    }
                    do {
                        callFrame = callFrame.parentFrame;
                        i--;
                    } while (i != 0);
                    if (callFrame.frameIndex != callFrame2.frameIndex) {
                        Kit.codeBug();
                    }
                    callFrame = callFrame2;
                    callFrame2 = callFrame;
                }
                while (callFrame2 != callFrame && callFrame2 != null) {
                    callFrame2 = callFrame2.parentFrame;
                    callFrame = callFrame.parentFrame;
                }
                this.branchFrame = callFrame2;
                if (callFrame2 != null && !callFrame2.frozen) {
                    Kit.codeBug();
                    return;
                }
                return;
            }
            this.branchFrame = null;
        }
    }

    /* loaded from: classes5.dex */
    public static class GeneratorState {
        int operation;
        RuntimeException returnedException;
        Object value;

        public GeneratorState(int i, Object obj) {
            this.operation = i;
            this.value = obj;
        }
    }

    private static void addInstructionCount(Context context, CallFrame callFrame, int i) {
        int i2 = context.instructionCount + (callFrame.pc - callFrame.pcPrevBranch) + i;
        context.instructionCount = i2;
        if (i2 > context.instructionThreshold) {
            context.observeInstructionCount(i2);
            context.instructionCount = 0;
        }
    }

    private static int bytecodeSpan(int i) {
        if (i != -66 && i != -65 && i != -54 && i != -23) {
            if (i == -21) {
                return 5;
            }
            if (i != 50) {
                if (i != 57) {
                    if (i != 73 && i != 5 && i != 6 && i != 7) {
                        switch (i) {
                            case -63:
                            case -62:
                                break;
                            case -61:
                                break;
                            default:
                                switch (i) {
                                    case -49:
                                    case -48:
                                        break;
                                    case -47:
                                        return 5;
                                    case -46:
                                        return 3;
                                    case -45:
                                        return 2;
                                    default:
                                        switch (i) {
                                            case -40:
                                                return 5;
                                            case -39:
                                                return 3;
                                            case -38:
                                                return 2;
                                            default:
                                                switch (i) {
                                                    case -28:
                                                        return 5;
                                                    case -27:
                                                    case -26:
                                                        return 3;
                                                    default:
                                                        switch (i) {
                                                            case CombinTask.WRITE_PACKET_ERROR /* -11 */:
                                                            case CombinTask.WRITE_HEADER_ERROR /* -10 */:
                                                            case CombinTask.CREATE_FILE_ERROR /* -9 */:
                                                            case CombinTask.COPY_CONTEXT_ERROR /* -8 */:
                                                            case CombinTask.ALLOC_STREAM_ERROR /* -7 */:
                                                                return 2;
                                                            case CombinTask.ALLOC_CONTEXT_ERROR /* -6 */:
                                                                break;
                                                            default:
                                                                if (Icode.validBytecode(i)) {
                                                                    return 1;
                                                                }
                                                                throw Kit.codeBug();
                                                        }
                                                }
                                        }
                                }
                        }
                    }
                }
                return 2;
            }
        }
        return 3;
    }

    public static NativeContinuation captureContinuation(Context context) {
        Object obj = context.lastInterpreterFrame;
        if (obj != null && (obj instanceof CallFrame)) {
            return captureContinuation(context, (CallFrame) obj, true);
        }
        throw new IllegalStateException("Interpreter frames not found");
    }

    private static CallFrame captureFrameForGenerator(CallFrame callFrame) {
        callFrame.frozen = true;
        CallFrame cloneFrozen = callFrame.cloneFrozen();
        callFrame.frozen = false;
        cloneFrozen.parentFrame = null;
        cloneFrozen.frameIndex = 0;
        return cloneFrozen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean compareIdata(InterpreterData interpreterData, InterpreterData interpreterData2) {
        if (interpreterData != interpreterData2 && !Objects.equals(getEncodedSource(interpreterData), getEncodedSource(interpreterData2))) {
            return false;
        }
        return true;
    }

    private static void doAdd(Object[] objArr, double[] dArr, int i, Context context) {
        double number;
        double number2;
        double d;
        boolean z;
        double number3;
        int i2 = i + 1;
        Object obj = objArr[i2];
        Object obj2 = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            d = dArr[i2];
            if (obj2 == uniqueTag) {
                dArr[i] = dArr[i] + d;
                return;
            }
            z = true;
        } else if (obj2 == uniqueTag) {
            obj2 = obj;
            d = dArr[i];
            z = false;
        } else if (!(obj2 instanceof Scriptable) && !(obj instanceof Scriptable)) {
            if (obj2 instanceof CharSequence) {
                if (obj instanceof CharSequence) {
                    objArr[i] = new ConsString((CharSequence) obj2, (CharSequence) obj);
                    return;
                } else {
                    objArr[i] = new ConsString((CharSequence) obj2, ScriptRuntime.toCharSequence(obj));
                    return;
                }
            } else if (obj instanceof CharSequence) {
                objArr[i] = new ConsString(ScriptRuntime.toCharSequence(obj2), (CharSequence) obj);
                return;
            } else {
                if (obj2 instanceof Number) {
                    number = ((Number) obj2).doubleValue();
                } else {
                    number = ScriptRuntime.toNumber(obj2);
                }
                if (obj instanceof Number) {
                    number2 = ((Number) obj).doubleValue();
                } else {
                    number2 = ScriptRuntime.toNumber(obj);
                }
                objArr[i] = uniqueTag;
                dArr[i] = number + number2;
                return;
            }
        } else {
            objArr[i] = ScriptRuntime.add(obj2, obj, context);
            return;
        }
        if (obj2 instanceof Scriptable) {
            Object wrapNumber = ScriptRuntime.wrapNumber(d);
            if (!z) {
                Object obj3 = obj2;
                obj2 = wrapNumber;
                wrapNumber = obj3;
            }
            objArr[i] = ScriptRuntime.add(obj2, wrapNumber, context);
        } else if (obj2 instanceof CharSequence) {
            String numberToString = ScriptRuntime.numberToString(d, 10);
            if (z) {
                objArr[i] = new ConsString((CharSequence) obj2, numberToString);
            } else {
                objArr[i] = new ConsString(numberToString, (CharSequence) obj2);
            }
        } else {
            if (obj2 instanceof Number) {
                number3 = ((Number) obj2).doubleValue();
            } else {
                number3 = ScriptRuntime.toNumber(obj2);
            }
            objArr[i] = uniqueTag;
            dArr[i] = number3 + d;
        }
    }

    private static int doArithmetic(CallFrame callFrame, int i, Object[] objArr, double[] dArr, int i2) {
        double stack_double = stack_double(callFrame, i2);
        int i3 = i2 - 1;
        double stack_double2 = stack_double(callFrame, i3);
        objArr[i3] = UniqueTag.DOUBLE_MARK;
        switch (i) {
            case 22:
                stack_double2 -= stack_double;
                break;
            case 23:
                stack_double2 *= stack_double;
                break;
            case 24:
                stack_double2 /= stack_double;
                break;
            case 25:
                stack_double2 %= stack_double;
                break;
        }
        dArr[i3] = stack_double2;
        return i3;
    }

    private static int doBitOp(CallFrame callFrame, int i, Object[] objArr, double[] dArr, int i2) {
        int stack_int32 = stack_int32(callFrame, i2 - 1);
        int stack_int322 = stack_int32(callFrame, i2);
        int i3 = i2 - 1;
        objArr[i3] = UniqueTag.DOUBLE_MARK;
        if (i != 18) {
            if (i != 19) {
                switch (i) {
                    case 9:
                        stack_int32 |= stack_int322;
                        break;
                    case 10:
                        stack_int32 ^= stack_int322;
                        break;
                    case 11:
                        stack_int32 &= stack_int322;
                        break;
                }
            } else {
                stack_int32 >>= stack_int322;
            }
        } else {
            stack_int32 <<= stack_int322;
        }
        dArr[i3] = stack_int32;
        return i3;
    }

    private static int doCallSpecial(Context context, CallFrame callFrame, Object[] objArr, double[] dArr, int i, byte[] bArr, int i2) {
        boolean z;
        int i3;
        int i4 = callFrame.pc;
        int i5 = bArr[i4] & 255;
        if (bArr[i4 + 1] != 0) {
            z = true;
        } else {
            z = false;
        }
        int index = getIndex(bArr, i4 + 2);
        if (z) {
            i3 = i - i2;
            Object obj = objArr[i3];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i3]);
            }
            objArr[i3] = ScriptRuntime.newSpecial(context, obj, getArgsArray(objArr, dArr, i3 + 1, i2), callFrame.scope, i5);
        } else {
            i3 = i - (i2 + 1);
            objArr[i3] = ScriptRuntime.callSpecial(context, (Callable) objArr[i3], (Scriptable) objArr[i3 + 1], getArgsArray(objArr, dArr, i3 + 2, i2), callFrame.scope, callFrame.thisObj, i5, callFrame.idata.itsSourceFile, index);
        }
        callFrame.pc += 4;
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r8 >= r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r8 > r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (r8 <= r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
        if (r8 < r1) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int doCompare(org.mozilla.javascript.Interpreter.CallFrame r5, int r6, java.lang.Object[] r7, double[] r8, int r9) {
        /*
            int r0 = r9 + (-1)
            r1 = r7[r9]
            r2 = r7[r0]
            org.mozilla.javascript.UniqueTag r3 = org.mozilla.javascript.UniqueTag.DOUBLE_MARK
            if (r1 != r3) goto L11
            r1 = r8[r9]
            double r8 = stack_double(r5, r0)
            goto L1a
        L11:
            if (r2 != r3) goto L39
            double r1 = org.mozilla.javascript.ScriptRuntime.toNumber(r1)
            r3 = r8[r0]
            r8 = r3
        L1a:
            r5 = 0
            r3 = 1
            switch(r6) {
                case 14: goto L34;
                case 15: goto L2f;
                case 16: goto L2a;
                case 17: goto L24;
                default: goto L1f;
            }
        L1f:
            java.lang.RuntimeException r5 = org.mozilla.javascript.Kit.codeBug()
            throw r5
        L24:
            int r6 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r6 < 0) goto L54
        L28:
            r5 = 1
            goto L54
        L2a:
            int r6 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r6 <= 0) goto L54
            goto L28
        L2f:
            int r6 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r6 > 0) goto L54
            goto L28
        L34:
            int r6 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r6 >= 0) goto L54
            goto L28
        L39:
            switch(r6) {
                case 14: goto L50;
                case 15: goto L4b;
                case 16: goto L46;
                case 17: goto L41;
                default: goto L3c;
            }
        L3c:
            java.lang.RuntimeException r5 = org.mozilla.javascript.Kit.codeBug()
            throw r5
        L41:
            boolean r5 = org.mozilla.javascript.ScriptRuntime.cmp_LE(r1, r2)
            goto L54
        L46:
            boolean r5 = org.mozilla.javascript.ScriptRuntime.cmp_LT(r1, r2)
            goto L54
        L4b:
            boolean r5 = org.mozilla.javascript.ScriptRuntime.cmp_LE(r2, r1)
            goto L54
        L50:
            boolean r5 = org.mozilla.javascript.ScriptRuntime.cmp_LT(r2, r1)
        L54:
            java.lang.Boolean r5 = org.mozilla.javascript.ScriptRuntime.wrapBoolean(r5)
            r7[r0] = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Interpreter.doCompare(org.mozilla.javascript.Interpreter$CallFrame, int, java.lang.Object[], double[], int):int");
    }

    private static int doDelName(Context context, CallFrame callFrame, int i, Object[] objArr, double[] dArr, int i2) {
        boolean z;
        Object obj = objArr[i2];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i2]);
        }
        int i3 = i2 - 1;
        Object obj2 = objArr[i3];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i3]);
        }
        Scriptable scriptable = callFrame.scope;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        objArr[i3] = ScriptRuntime.delete(obj2, obj, context, scriptable, z);
        return i3;
    }

    private static int doElemIncDec(Context context, CallFrame callFrame, byte[] bArr, Object[] objArr, double[] dArr, int i) {
        Object obj = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i]);
        }
        int i2 = i - 1;
        Object obj2 = objArr[i2];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i2]);
        }
        objArr[i2] = ScriptRuntime.elemIncrDecr(obj2, obj, context, callFrame.scope, bArr[callFrame.pc]);
        callFrame.pc++;
        return i2;
    }

    private static boolean doEquals(Object[] objArr, double[] dArr, int i) {
        int i2 = i + 1;
        Object obj = objArr[i2];
        Object obj2 = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            if (obj2 == uniqueTag) {
                if (dArr[i] == dArr[i2]) {
                    return true;
                }
                return false;
            }
            return ScriptRuntime.eqNumber(dArr[i2], obj2);
        } else if (obj2 == uniqueTag) {
            return ScriptRuntime.eqNumber(dArr[i], obj);
        } else {
            return ScriptRuntime.eq(obj2, obj);
        }
    }

    private static int doGetElem(Context context, CallFrame callFrame, Object[] objArr, double[] dArr, int i) {
        Object objectIndex;
        int i2 = i - 1;
        Object obj = objArr[i2];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i2]);
        }
        Object obj2 = objArr[i];
        if (obj2 != uniqueTag) {
            objectIndex = ScriptRuntime.getObjectElem(obj, obj2, context, callFrame.scope);
        } else {
            objectIndex = ScriptRuntime.getObjectIndex(obj, dArr[i], context, callFrame.scope);
        }
        objArr[i2] = objectIndex;
        return i2;
    }

    private static int doGetVar(CallFrame callFrame, Object[] objArr, double[] dArr, int i, Object[] objArr2, double[] dArr2, int i2) {
        int i3 = i + 1;
        if (!callFrame.useActivation) {
            objArr[i3] = objArr2[i2];
            dArr[i3] = dArr2[i2];
        } else {
            String str = callFrame.idata.argNames[i2];
            Scriptable scriptable = callFrame.scope;
            objArr[i3] = scriptable.get(str, scriptable);
        }
        return i3;
    }

    private static int doInOrInstanceof(Context context, int i, Object[] objArr, double[] dArr, int i2) {
        boolean instanceOf;
        Object obj = objArr[i2];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i2]);
        }
        int i3 = i2 - 1;
        Object obj2 = objArr[i3];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i3]);
        }
        if (i == 52) {
            instanceOf = ScriptRuntime.in(obj2, obj, context);
        } else {
            instanceOf = ScriptRuntime.instanceOf(obj2, obj, context);
        }
        objArr[i3] = ScriptRuntime.wrapBoolean(instanceOf);
        return i3;
    }

    private static int doRefMember(Context context, Object[] objArr, double[] dArr, int i, int i2) {
        Object obj = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i]);
        }
        int i3 = i - 1;
        Object obj2 = objArr[i3];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i3]);
        }
        objArr[i3] = ScriptRuntime.memberRef(obj2, obj, context, i2);
        return i3;
    }

    private static int doRefNsMember(Context context, Object[] objArr, double[] dArr, int i, int i2) {
        Object obj = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i]);
        }
        int i3 = i - 1;
        Object obj2 = objArr[i3];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i3]);
        }
        int i4 = i - 2;
        Object obj3 = objArr[i4];
        if (obj3 == uniqueTag) {
            obj3 = ScriptRuntime.wrapNumber(dArr[i4]);
        }
        objArr[i4] = ScriptRuntime.memberRef(obj3, obj2, obj, context, i2);
        return i4;
    }

    private static int doRefNsName(Context context, CallFrame callFrame, Object[] objArr, double[] dArr, int i, int i2) {
        Object obj = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i]);
        }
        int i3 = i - 1;
        Object obj2 = objArr[i3];
        if (obj2 == uniqueTag) {
            obj2 = ScriptRuntime.wrapNumber(dArr[i3]);
        }
        objArr[i3] = ScriptRuntime.nameRef(obj2, obj, context, callFrame.scope, i2);
        return i3;
    }

    private static int doSetConstVar(CallFrame callFrame, Object[] objArr, double[] dArr, int i, Object[] objArr2, double[] dArr2, int[] iArr, int i2) {
        if (!callFrame.useActivation) {
            int i3 = iArr[i2];
            if ((i3 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    objArr2[i2] = objArr[i];
                    iArr[i2] = i3 & (-9);
                    dArr2[i2] = dArr[i];
                }
            } else {
                throw Context.reportRuntimeError1("msg.var.redecl", callFrame.idata.argNames[i2]);
            }
        } else {
            Object obj = objArr[i];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i]);
            }
            String str = callFrame.idata.argNames[i2];
            Scriptable scriptable = callFrame.scope;
            if (scriptable instanceof ConstProperties) {
                ((ConstProperties) scriptable).putConst(str, scriptable, obj);
            } else {
                throw Kit.codeBug();
            }
        }
        return i;
    }

    private static int doSetElem(Context context, CallFrame callFrame, Object[] objArr, double[] dArr, int i) {
        Object objectIndex;
        int i2 = i - 2;
        Object obj = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            obj = ScriptRuntime.wrapNumber(dArr[i]);
        }
        Object obj2 = obj;
        Object obj3 = objArr[i2];
        if (obj3 == uniqueTag) {
            obj3 = ScriptRuntime.wrapNumber(dArr[i2]);
        }
        Object obj4 = obj3;
        int i3 = i - 1;
        Object obj5 = objArr[i3];
        if (obj5 != uniqueTag) {
            objectIndex = ScriptRuntime.setObjectElem(obj4, obj5, obj2, context, callFrame.scope);
        } else {
            objectIndex = ScriptRuntime.setObjectIndex(obj4, dArr[i3], obj2, context, callFrame.scope);
        }
        objArr[i2] = objectIndex;
        return i2;
    }

    private static int doSetVar(CallFrame callFrame, Object[] objArr, double[] dArr, int i, Object[] objArr2, double[] dArr2, int[] iArr, int i2) {
        if (!callFrame.useActivation) {
            if ((iArr[i2] & 1) == 0) {
                objArr2[i2] = objArr[i];
                dArr2[i2] = dArr[i];
            }
        } else {
            Object obj = objArr[i];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i]);
            }
            String str = callFrame.idata.argNames[i2];
            Scriptable scriptable = callFrame.scope;
            scriptable.put(str, scriptable, obj);
        }
        return i;
    }

    private static boolean doShallowEquals(Object[] objArr, double[] dArr, int i) {
        double d;
        double doubleValue;
        int i2 = i + 1;
        Object obj = objArr[i2];
        Object obj2 = objArr[i];
        UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
        if (obj == uniqueTag) {
            doubleValue = dArr[i2];
            if (obj2 == uniqueTag) {
                d = dArr[i];
            } else if (!(obj2 instanceof Number)) {
                return false;
            } else {
                d = ((Number) obj2).doubleValue();
            }
        } else if (obj2 == uniqueTag) {
            d = dArr[i];
            if (!(obj instanceof Number)) {
                return false;
            }
            doubleValue = ((Number) obj).doubleValue();
        } else {
            return ScriptRuntime.shallowEq(obj2, obj);
        }
        if (d != doubleValue) {
            return false;
        }
        return true;
    }

    private static int doVarIncDec(Context context, CallFrame callFrame, Object[] objArr, double[] dArr, int i, Object[] objArr2, double[] dArr2, int[] iArr, int i2) {
        double number;
        double d;
        boolean z;
        int i3 = i + 1;
        InterpreterData interpreterData = callFrame.idata;
        byte b = interpreterData.itsICode[callFrame.pc];
        if (!callFrame.useActivation) {
            Object obj = objArr2[i2];
            UniqueTag uniqueTag = UniqueTag.DOUBLE_MARK;
            if (obj == uniqueTag) {
                number = dArr2[i2];
            } else {
                number = ScriptRuntime.toNumber(obj);
            }
            if ((b & 1) == 0) {
                d = 1.0d + number;
            } else {
                d = number - 1.0d;
            }
            if ((b & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((iArr[i2] & 1) == 0) {
                if (obj != uniqueTag) {
                    objArr2[i2] = uniqueTag;
                }
                dArr2[i2] = d;
                objArr[i3] = uniqueTag;
                if (!z) {
                    number = d;
                }
                dArr[i3] = number;
            } else if (z && obj != uniqueTag) {
                objArr[i3] = obj;
            } else {
                objArr[i3] = uniqueTag;
                if (!z) {
                    number = d;
                }
                dArr[i3] = number;
            }
        } else {
            objArr[i3] = ScriptRuntime.nameIncrDecr(callFrame.scope, interpreterData.argNames[i2], context, b);
        }
        callFrame.pc++;
        return i3;
    }

    public static void dumpICode(InterpreterData interpreterData) {
    }

    private static void enterFrame(Context context, CallFrame callFrame, Object[] objArr, boolean z) {
        boolean z2;
        CallFrame callFrame2;
        boolean z3 = callFrame.idata.itsNeedsActivation;
        if (callFrame.debuggerFrame != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z3 || z2) {
            Scriptable scriptable = callFrame.scope;
            if (scriptable == null) {
                Kit.codeBug();
            } else if (z) {
                while (scriptable instanceof NativeWith) {
                    scriptable = scriptable.getParentScope();
                    if (scriptable == null || ((callFrame2 = callFrame.parentFrame) != null && callFrame2.scope == scriptable)) {
                        Kit.codeBug();
                        break;
                    }
                }
            }
            if (z2) {
                callFrame.debuggerFrame.onEnter(context, scriptable, callFrame.thisObj, objArr);
            }
            if (z3) {
                ScriptRuntime.enterActivationFunction(context, scriptable);
            }
        }
    }

    private static void exitFrame(Context context, CallFrame callFrame, Object obj) {
        Object obj2;
        double d;
        if (callFrame.idata.itsNeedsActivation) {
            ScriptRuntime.exitActivationFunction(context);
        }
        DebugFrame debugFrame = callFrame.debuggerFrame;
        if (debugFrame != null) {
            try {
                if (obj instanceof Throwable) {
                    debugFrame.onExit(context, true, obj);
                    return;
                }
                ContinuationJump continuationJump = (ContinuationJump) obj;
                if (continuationJump == null) {
                    obj2 = callFrame.result;
                } else {
                    obj2 = continuationJump.result;
                }
                if (obj2 == UniqueTag.DOUBLE_MARK) {
                    if (continuationJump == null) {
                        d = callFrame.resultDbl;
                    } else {
                        d = continuationJump.resultDbl;
                    }
                    obj2 = ScriptRuntime.wrapNumber(d);
                }
                callFrame.debuggerFrame.onExit(context, false, obj2);
            } catch (Throwable th) {
                PrintStream printStream = System.err;
                printStream.println("RHINO USAGE WARNING: onExit terminated with exception");
                th.printStackTrace(printStream);
            }
        }
    }

    private static Object freezeGenerator(Context context, CallFrame callFrame, int i, GeneratorState generatorState, boolean z) {
        if (generatorState.operation != 2) {
            callFrame.frozen = true;
            callFrame.result = callFrame.stack[i];
            callFrame.resultDbl = callFrame.sDbl[i];
            callFrame.savedStackTop = i;
            callFrame.pc--;
            ScriptRuntime.exitActivationFunction(context);
            Object obj = callFrame.result;
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(callFrame.resultDbl);
            }
            if (z) {
                return new ES6Generator.YieldStarResult(obj);
            }
            return obj;
        }
        throw ScriptRuntime.typeError0("msg.yield.closing");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object[] getArgsArray(Object[] objArr, double[] dArr, int i, int i2) {
        if (i2 == 0) {
            return ScriptRuntime.emptyArgs;
        }
        Object[] objArr2 = new Object[i2];
        int i3 = 0;
        while (i3 != i2) {
            Object obj = objArr[i];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i]);
            }
            objArr2[i3] = obj;
            i3++;
            i++;
        }
        return objArr2;
    }

    public static String getEncodedSource(InterpreterData interpreterData) {
        String str = interpreterData.encodedSource;
        if (str == null) {
            return null;
        }
        return str.substring(interpreterData.encodedSourceStart, interpreterData.encodedSourceEnd);
    }

    private static int getExceptionHandler(CallFrame callFrame, boolean z) {
        int[] iArr = callFrame.idata.itsExceptionTable;
        int i = -1;
        if (iArr == null) {
            return -1;
        }
        int i2 = callFrame.pc - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 != iArr.length; i5 += 6) {
            int i6 = iArr[i5];
            int i7 = iArr[i5 + 1];
            if (i6 <= i2 && i2 < i7 && (!z || iArr[i5 + 3] == 1)) {
                if (i >= 0) {
                    if (i3 >= i7) {
                        if (i4 > i6) {
                            Kit.codeBug();
                        }
                        if (i3 == i7) {
                            Kit.codeBug();
                        }
                    }
                }
                i = i5;
                i4 = i6;
                i3 = i7;
            }
        }
        return i;
    }

    private static int getIndex(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private static int getInt(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int[] getLineNumbers(InterpreterData interpreterData) {
        UintMap uintMap = new UintMap();
        byte[] bArr = interpreterData.itsICode;
        int length = bArr.length;
        int i = 0;
        while (i != length) {
            byte b = bArr[i];
            int bytecodeSpan = bytecodeSpan(b);
            if (b == -26) {
                if (bytecodeSpan != 3) {
                    Kit.codeBug();
                }
                uintMap.put(getIndex(bArr, i + 1), 0);
            }
            i += bytecodeSpan;
        }
        return uintMap.getKeys();
    }

    private static int getShort(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | (bArr[i] << 8);
    }

    private static CallFrame initFrame(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr, double[] dArr, int i, int i2, InterpretedFunction interpretedFunction, CallFrame callFrame) {
        CallFrame callFrame2 = new CallFrame(context, scriptable2, interpretedFunction, callFrame);
        callFrame2.initializeArgs(context, scriptable, objArr, dArr, i, i2);
        enterFrame(context, callFrame2, objArr, false);
        return callFrame2;
    }

    private static CallFrame initFrameForApplyOrCall(Context context, CallFrame callFrame, int i, Object[] objArr, double[] dArr, int i2, int i3, Scriptable scriptable, IdFunctionObject idFunctionObject, InterpretedFunction interpretedFunction) {
        Scriptable scriptable2;
        Object[] applyArguments;
        CallFrame callFrame2 = callFrame;
        if (i != 0) {
            int i4 = i2 + 2;
            Object obj = objArr[i4];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i4]);
            }
            scriptable2 = ScriptRuntime.toObjectOrNull(context, obj, callFrame2.scope);
        } else {
            scriptable2 = null;
        }
        if (scriptable2 == null) {
            scriptable2 = ScriptRuntime.getTopCallScope(context);
        }
        if (i3 == -55) {
            exitFrame(context, callFrame, null);
            callFrame2 = callFrame2.parentFrame;
        } else {
            callFrame2.savedStackTop = i2;
            callFrame2.savedCallOp = i3;
        }
        CallFrame callFrame3 = callFrame2;
        if (BaseFunction.isApply(idFunctionObject)) {
            if (i < 2) {
                applyArguments = ScriptRuntime.emptyArgs;
            } else {
                applyArguments = ScriptRuntime.getApplyArguments(context, objArr[i2 + 3]);
            }
            Object[] objArr2 = applyArguments;
            return initFrame(context, scriptable, scriptable2, objArr2, null, 0, objArr2.length, interpretedFunction, callFrame3);
        }
        for (int i5 = 1; i5 < i; i5++) {
            int i6 = i2 + 1 + i5;
            int i7 = i2 + 2 + i5;
            objArr[i6] = objArr[i7];
            dArr[i6] = dArr[i7];
        }
        return initFrame(context, scriptable, scriptable2, objArr, dArr, i2 + 2, i < 2 ? 0 : i - 1, interpretedFunction, callFrame3);
    }

    private static CallFrame initFrameForNoSuchMethod(Context context, CallFrame callFrame, int i, Object[] objArr, double[] dArr, int i2, int i3, Scriptable scriptable, Scriptable scriptable2, ScriptRuntime.NoSuchMethodShim noSuchMethodShim, InterpretedFunction interpretedFunction) {
        CallFrame callFrame2;
        int i4 = i2 + 2;
        Object[] objArr2 = new Object[i];
        int i5 = 0;
        while (i5 < i) {
            Object obj = objArr[i4];
            if (obj == UniqueTag.DOUBLE_MARK) {
                obj = ScriptRuntime.wrapNumber(dArr[i4]);
            }
            objArr2[i5] = obj;
            i5++;
            i4++;
        }
        Object[] objArr3 = {noSuchMethodShim.methodName, context.newArray(scriptable2, objArr2)};
        if (i3 == -55) {
            CallFrame callFrame3 = callFrame.parentFrame;
            exitFrame(context, callFrame, null);
            callFrame2 = callFrame3;
        } else {
            callFrame2 = callFrame;
        }
        CallFrame initFrame = initFrame(context, scriptable2, scriptable, objArr3, null, 0, 2, interpretedFunction, callFrame2);
        if (i3 != -55) {
            callFrame.savedStackTop = i2;
            callFrame.savedCallOp = i3;
        }
        return initFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initFunction(Context context, Scriptable scriptable, InterpretedFunction interpretedFunction, int i) {
        InterpretedFunction createFunction = InterpretedFunction.createFunction(context, scriptable, interpretedFunction, i);
        ScriptRuntime.initFunction(context, scriptable, createFunction, createFunction.idata.itsFunctionType, interpretedFunction.idata.evalScriptFlag);
    }

    public static Object interpret(InterpretedFunction interpretedFunction, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (!ScriptRuntime.hasTopCall(context)) {
            Kit.codeBug();
        }
        Object obj = context.interpreterSecurityDomain;
        Object obj2 = interpretedFunction.securityDomain;
        if (obj != obj2) {
            context.interpreterSecurityDomain = obj2;
            try {
                return interpretedFunction.securityController.callWithDomain(obj2, context, interpretedFunction, scriptable, scriptable2, objArr);
            } finally {
                context.interpreterSecurityDomain = obj;
            }
        }
        CallFrame initFrame = initFrame(context, scriptable, scriptable2, objArr, null, 0, objArr.length, interpretedFunction, null);
        initFrame.isContinuationsTopFrame = context.isContinuationsTopCall;
        context.isContinuationsTopCall = false;
        return interpretLoop(context, initFrame, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1109:?, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0451, code lost:
        r1 = r8;
        r14 = r9;
        r36 = r10;
        r8 = r13;
        r4 = r15;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0742, code lost:
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x1586, code lost:
        r4 = r44;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x1904, code lost:
        exitFrame(r47, r14, r7);
        r2 = r14.result;
     */
    /* JADX WARN: Code restructure failed: missing block: B:666:0x1909, code lost:
        r3 = r14.resultDbl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x190b, code lost:
        r6 = r14.parentFrame;
     */
    /* JADX WARN: Code restructure failed: missing block: B:668:0x190d, code lost:
        if (r6 == null) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x1911, code lost:
        if (r6.frozen == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:671:0x1913, code lost:
        r6 = r6.cloneFrozen();
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x1918, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:673:0x1919, code lost:
        r19 = r2;
        r20 = r3;
        r3 = r6;
        r4 = r9;
        r0 = r0;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:674:0x1921, code lost:
        setCallResult(r6, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:675:0x1924, code lost:
        r20 = r3;
        r3 = r6;
        r19 = r7;
        r13 = r8;
        r4 = r9;
        r2 = r25;
        r14 = r33;
        r10 = r36;
        r8 = r1;
        r9 = r19;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:676:0x1939, code lost:
        r9 = r22;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:677:0x193d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:678:0x193e, code lost:
        r19 = r2;
        r20 = r3;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:679:0x1942, code lost:
        r4 = r9;
        r3 = r14;
        r0 = r0;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x1946, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:681:0x1947, code lost:
        r19 = r2;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:736:0x1a50, code lost:
        if (r47.hasFeature(13) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:738:0x1a54, code lost:
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:750:0x1a72, code lost:
        if (r47.hasFeature(13) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:788:0x1adf, code lost:
        r1 = r47.previousInterpreterInvocations;
     */
    /* JADX WARN: Code restructure failed: missing block: B:789:0x1ae1, code lost:
        if (r1 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:791:0x1ae7, code lost:
        if (r1.size() == 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:792:0x1ae9, code lost:
        r47.lastInterpreterFrame = r47.previousInterpreterInvocations.pop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:793:0x1af2, code lost:
        r47.lastInterpreterFrame = r7;
        r47.previousInterpreterInvocations = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:794:0x1af6, code lost:
        if (r9 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:796:0x1afa, code lost:
        if ((r9 instanceof java.lang.RuntimeException) == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:798:0x1afe, code lost:
        throw r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:800:0x1b01, code lost:
        throw ((java.lang.Error) r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:801:0x1b02, code lost:
        if (r2 == r8) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:804:0x1b09, code lost:
        return org.mozilla.javascript.ScriptRuntime.wrapNumber(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02eb, code lost:
        r5 = 2;
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x10ef A[Catch: all -> 0x10fe, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x110a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x149b A[Catch: all -> 0x10fe, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:485:0x14a6 A[Catch: all -> 0x10fe, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x14ae A[Catch: all -> 0x10fe, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x14bc A[Catch: all -> 0x10fe, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x14e2 A[Catch: all -> 0x10fe, TRY_LEAVE, TryCatch #41 {all -> 0x10fe, blocks: (B:425:0x10e1, B:427:0x10ef, B:435:0x111e, B:432:0x110e, B:434:0x1118, B:469:0x139a, B:467:0x1363, B:491:0x14e2, B:497:0x14fb, B:482:0x149b, B:483:0x149e, B:485:0x14a6, B:488:0x14bc, B:486:0x14ae, B:442:0x11b5, B:443:0x11d9, B:444:0x11fe, B:445:0x1223, B:447:0x1254, B:448:0x1274, B:449:0x1294, B:450:0x12b5, B:458:0x1309, B:462:0x1333, B:466:0x135e, B:468:0x1377, B:470:0x13b0, B:471:0x13d3, B:472:0x13f8, B:473:0x141f, B:475:0x1440, B:476:0x1446, B:477:0x1452, B:479:0x147b, B:480:0x1495), top: B:893:0x10e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:496:0x14f9  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x1511 A[Catch: all -> 0x16fa, TRY_ENTER, TRY_LEAVE, TryCatch #40 {all -> 0x16fa, blocks: (B:493:0x14ea, B:500:0x1511), top: B:891:0x14ea }] */
    /* JADX WARN: Removed duplicated region for block: B:691:0x1976 A[Catch: all -> 0x1895, TryCatch #51 {all -> 0x1895, blocks: (B:683:0x1966, B:689:0x1971, B:691:0x1976, B:665:0x1904, B:696:0x19b1, B:651:0x188f, B:657:0x189f, B:659:0x18bd, B:661:0x18c4, B:663:0x18ea, B:664:0x18f0), top: B:911:0x1966 }] */
    /* JADX WARN: Removed duplicated region for block: B:711:0x1a1b  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x1a1e  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x1a43  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x1a46  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x1a77  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x1a89  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x1a9c  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x1b0a  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:926:0x1b11 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:933:0x1abb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:940:0x196a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:956:0x1996 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r1v385, types: [org.mozilla.javascript.Interpreter$GeneratorState] */
    /* JADX WARN: Type inference failed for: r1v386 */
    /* JADX WARN: Type inference failed for: r1v387, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v390 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r7v142 */
    /* JADX WARN: Type inference failed for: r7v143 */
    /* JADX WARN: Type inference failed for: r7v144 */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.mozilla.javascript.ObjArray, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [org.mozilla.javascript.Interpreter$ContinuationJump] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Object interpretLoop(org.mozilla.javascript.Context r47, org.mozilla.javascript.Interpreter.CallFrame r48, java.lang.Object r49) {
        /*
            Method dump skipped, instructions count: 7244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Interpreter.interpretLoop(org.mozilla.javascript.Context, org.mozilla.javascript.Interpreter$CallFrame, java.lang.Object):java.lang.Object");
    }

    private static CallFrame processThrowable(Context context, Object obj, CallFrame callFrame, int i, boolean z) {
        if (i >= 0) {
            if (callFrame.frozen) {
                callFrame = callFrame.cloneFrozen();
            }
            int[] iArr = callFrame.idata.itsExceptionTable;
            int i2 = iArr[i + 2];
            callFrame.pc = i2;
            if (z) {
                callFrame.pcPrevBranch = i2;
            }
            callFrame.savedStackTop = callFrame.emptyStackTop;
            int i3 = callFrame.localShift;
            int i4 = iArr[i + 5] + i3;
            int i5 = i3 + iArr[i + 4];
            Object[] objArr = callFrame.stack;
            callFrame.scope = (Scriptable) objArr[i4];
            objArr[i5] = obj;
        } else {
            ContinuationJump continuationJump = (ContinuationJump) obj;
            if (continuationJump.branchFrame != callFrame) {
                Kit.codeBug();
            }
            if (continuationJump.capturedFrame == null) {
                Kit.codeBug();
            }
            CallFrame callFrame2 = continuationJump.capturedFrame;
            int i6 = callFrame2.frameIndex + 1;
            CallFrame callFrame3 = continuationJump.branchFrame;
            if (callFrame3 != null) {
                i6 -= callFrame3.frameIndex;
            }
            CallFrame[] callFrameArr = null;
            int i7 = 0;
            for (int i8 = 0; i8 != i6; i8++) {
                if (!callFrame2.frozen) {
                    Kit.codeBug();
                }
                if (callFrame2.useActivation) {
                    if (callFrameArr == null) {
                        callFrameArr = new CallFrame[i6 - i8];
                    }
                    callFrameArr[i7] = callFrame2;
                    i7++;
                }
                callFrame2 = callFrame2.parentFrame;
            }
            while (i7 != 0) {
                i7--;
                enterFrame(context, callFrameArr[i7], ScriptRuntime.emptyArgs, true);
            }
            callFrame = continuationJump.capturedFrame.cloneFrozen();
            setCallResult(callFrame, continuationJump.result, continuationJump.resultDbl);
        }
        callFrame.throwable = null;
        return callFrame;
    }

    public static Object restartContinuation(NativeContinuation nativeContinuation, Context context, Scriptable scriptable, Object[] objArr) {
        Object obj;
        if (!ScriptRuntime.hasTopCall(context)) {
            return ScriptRuntime.doTopCall(nativeContinuation, context, scriptable, null, objArr, context.isTopLevelStrict);
        }
        if (objArr.length == 0) {
            obj = Undefined.instance;
        } else {
            obj = objArr[0];
        }
        if (((CallFrame) nativeContinuation.getImplementation()) == null) {
            return obj;
        }
        ContinuationJump continuationJump = new ContinuationJump(nativeContinuation, null);
        continuationJump.result = obj;
        return interpretLoop(context, null, continuationJump);
    }

    public static Object resumeGenerator(Context context, Scriptable scriptable, int i, Object obj, Object obj2) {
        CallFrame callFrame = (CallFrame) obj;
        GeneratorState generatorState = new GeneratorState(i, obj2);
        if (i == 2) {
            try {
                return interpretLoop(context, callFrame, generatorState);
            } catch (RuntimeException e) {
                if (e == obj2) {
                    return Undefined.instance;
                }
                throw e;
            }
        }
        Object interpretLoop = interpretLoop(context, callFrame, generatorState);
        RuntimeException runtimeException = generatorState.returnedException;
        if (runtimeException == null) {
            return interpretLoop;
        }
        throw runtimeException;
    }

    private static void setCallResult(CallFrame callFrame, Object obj, double d) {
        int i = callFrame.savedCallOp;
        if (i == 38) {
            Object[] objArr = callFrame.stack;
            int i2 = callFrame.savedStackTop;
            objArr[i2] = obj;
            callFrame.sDbl[i2] = d;
        } else if (i == 30) {
            if (obj instanceof Scriptable) {
                callFrame.stack[callFrame.savedStackTop] = obj;
            }
        } else {
            Kit.codeBug();
        }
        callFrame.savedCallOp = 0;
    }

    private static boolean stack_boolean(CallFrame callFrame, int i) {
        Object obj = callFrame.stack[i];
        if (Boolean.TRUE.equals(obj)) {
            return true;
        }
        if (Boolean.FALSE.equals(obj)) {
            return false;
        }
        if (obj == UniqueTag.DOUBLE_MARK) {
            double d = callFrame.sDbl[i];
            if (!Double.isNaN(d) && d != 0.0d) {
                return true;
            }
            return false;
        } else if (obj == null || obj == Undefined.instance) {
            return false;
        } else {
            if (obj instanceof Number) {
                double doubleValue = ((Number) obj).doubleValue();
                if (!Double.isNaN(doubleValue) && doubleValue != 0.0d) {
                    return true;
                }
                return false;
            }
            return ScriptRuntime.toBoolean(obj);
        }
    }

    private static double stack_double(CallFrame callFrame, int i) {
        Object obj = callFrame.stack[i];
        if (obj != UniqueTag.DOUBLE_MARK) {
            return ScriptRuntime.toNumber(obj);
        }
        return callFrame.sDbl[i];
    }

    private static int stack_int32(CallFrame callFrame, int i) {
        Object obj = callFrame.stack[i];
        if (obj == UniqueTag.DOUBLE_MARK) {
            return ScriptRuntime.toInt32(callFrame.sDbl[i]);
        }
        return ScriptRuntime.toInt32(obj);
    }

    private static Object thawGenerator(CallFrame callFrame, int i, GeneratorState generatorState, int i2) {
        callFrame.frozen = false;
        int index = getIndex(callFrame.idata.itsICode, callFrame.pc);
        callFrame.pc += 2;
        int i3 = generatorState.operation;
        if (i3 == 1) {
            return new JavaScriptException(generatorState.value, callFrame.idata.itsSourceFile, index);
        }
        if (i3 == 2) {
            return generatorState.value;
        }
        if (i3 == 0) {
            if (i2 == 73 || i2 == -66) {
                callFrame.stack[i] = generatorState.value;
            }
            return Scriptable.NOT_FOUND;
        }
        throw Kit.codeBug();
    }

    @Override // org.mozilla.javascript.Evaluator
    public void captureStackInfo(RhinoException rhinoException) {
        CallFrame[] callFrameArr;
        Context currentContext = Context.getCurrentContext();
        if (currentContext != null && currentContext.lastInterpreterFrame != null) {
            ObjArray objArray = currentContext.previousInterpreterInvocations;
            if (objArray != null && objArray.size() != 0) {
                int size = currentContext.previousInterpreterInvocations.size();
                if (currentContext.previousInterpreterInvocations.peek() == currentContext.lastInterpreterFrame) {
                    size--;
                }
                callFrameArr = new CallFrame[size + 1];
                currentContext.previousInterpreterInvocations.toArray(callFrameArr);
            } else {
                callFrameArr = new CallFrame[1];
            }
            callFrameArr[callFrameArr.length - 1] = (CallFrame) currentContext.lastInterpreterFrame;
            int i = 0;
            for (int i2 = 0; i2 != callFrameArr.length; i2++) {
                i += callFrameArr[i2].frameIndex + 1;
            }
            int[] iArr = new int[i];
            int length = callFrameArr.length;
            while (length != 0) {
                length--;
                for (CallFrame callFrame = callFrameArr[length]; callFrame != null; callFrame = callFrame.parentFrame) {
                    i--;
                    iArr[i] = callFrame.pcSourceLineStart;
                }
            }
            if (i != 0) {
                Kit.codeBug();
            }
            rhinoException.interpreterStackInfo = callFrameArr;
            rhinoException.interpreterLineData = iArr;
            return;
        }
        rhinoException.interpreterStackInfo = null;
        rhinoException.interpreterLineData = null;
    }

    @Override // org.mozilla.javascript.Evaluator
    public Object compile(CompilerEnvirons compilerEnvirons, ScriptNode scriptNode, String str, boolean z) {
        InterpreterData compile = new CodeGenerator().compile(compilerEnvirons, scriptNode, str, z);
        this.itsData = compile;
        return compile;
    }

    @Override // org.mozilla.javascript.Evaluator
    public Function createFunctionObject(Context context, Scriptable scriptable, Object obj, Object obj2) {
        if (obj != this.itsData) {
            Kit.codeBug();
        }
        return InterpretedFunction.createFunction(context, scriptable, this.itsData, obj2);
    }

    @Override // org.mozilla.javascript.Evaluator
    public Script createScriptObject(Object obj, Object obj2) {
        if (obj != this.itsData) {
            Kit.codeBug();
        }
        return InterpretedFunction.createScript(this.itsData, obj2);
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getPatchedStack(RhinoException rhinoException, String str) {
        char charAt;
        StringBuilder sb = new StringBuilder(str.length() + 1000);
        String systemProperty = SecurityUtilities.getSystemProperty("line.separator");
        CallFrame[] callFrameArr = (CallFrame[]) rhinoException.interpreterStackInfo;
        int[] iArr = rhinoException.interpreterLineData;
        int length = callFrameArr.length;
        int length2 = iArr.length;
        int i = 0;
        while (length != 0) {
            length--;
            int indexOf = str.indexOf("org.mozilla.javascript.Interpreter.interpretLoop", i);
            if (indexOf < 0) {
                break;
            }
            int i2 = indexOf + 48;
            while (i2 != str.length() && (charAt = str.charAt(i2)) != '\n' && charAt != '\r') {
                i2++;
            }
            sb.append(str.substring(i, i2));
            for (CallFrame callFrame = callFrameArr[length]; callFrame != null; callFrame = callFrame.parentFrame) {
                if (length2 == 0) {
                    Kit.codeBug();
                }
                length2--;
                InterpreterData interpreterData = callFrame.idata;
                sb.append(systemProperty);
                sb.append("\tat script");
                String str2 = interpreterData.itsName;
                if (str2 != null && str2.length() != 0) {
                    sb.append('.');
                    sb.append(interpreterData.itsName);
                }
                sb.append('(');
                sb.append(interpreterData.itsSourceFile);
                int i3 = iArr[length2];
                if (i3 >= 0) {
                    sb.append(':');
                    sb.append(getIndex(interpreterData.itsICode, i3));
                }
                sb.append(')');
            }
            i = i2;
        }
        sb.append(str.substring(i));
        return sb.toString();
    }

    @Override // org.mozilla.javascript.Evaluator
    public List<String> getScriptStack(RhinoException rhinoException) {
        ScriptStackElement[][] scriptStackElements = getScriptStackElements(rhinoException);
        ArrayList arrayList = new ArrayList(scriptStackElements.length);
        String systemProperty = SecurityUtilities.getSystemProperty("line.separator");
        for (ScriptStackElement[] scriptStackElementArr : scriptStackElements) {
            StringBuilder sb = new StringBuilder();
            for (ScriptStackElement scriptStackElement : scriptStackElementArr) {
                scriptStackElement.renderJavaStyle(sb);
                sb.append(systemProperty);
            }
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public ScriptStackElement[][] getScriptStackElements(RhinoException rhinoException) {
        int i;
        String str;
        if (rhinoException.interpreterStackInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CallFrame[] callFrameArr = (CallFrame[]) rhinoException.interpreterStackInfo;
        int[] iArr = rhinoException.interpreterLineData;
        int length = callFrameArr.length;
        int length2 = iArr.length;
        while (length != 0) {
            length--;
            CallFrame callFrame = callFrameArr[length];
            ArrayList arrayList2 = new ArrayList();
            while (callFrame != null) {
                if (length2 == 0) {
                    Kit.codeBug();
                }
                length2--;
                InterpreterData interpreterData = callFrame.idata;
                String str2 = interpreterData.itsSourceFile;
                int i2 = iArr[length2];
                if (i2 >= 0) {
                    i = getIndex(interpreterData.itsICode, i2);
                } else {
                    i = -1;
                }
                String str3 = interpreterData.itsName;
                if (str3 != null && str3.length() != 0) {
                    str = interpreterData.itsName;
                } else {
                    str = null;
                }
                callFrame = callFrame.parentFrame;
                arrayList2.add(new ScriptStackElement(str2, str, i));
            }
            arrayList.add(arrayList2.toArray(new ScriptStackElement[arrayList2.size()]));
        }
        return (ScriptStackElement[][]) arrayList.toArray(new ScriptStackElement[arrayList.size()]);
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getSourcePositionFromStack(Context context, int[] iArr) {
        CallFrame callFrame = (CallFrame) context.lastInterpreterFrame;
        InterpreterData interpreterData = callFrame.idata;
        int i = callFrame.pcSourceLineStart;
        if (i >= 0) {
            iArr[0] = getIndex(interpreterData.itsICode, i);
        } else {
            iArr[0] = 0;
        }
        return interpreterData.itsSourceFile;
    }

    @Override // org.mozilla.javascript.Evaluator
    public void setEvalScriptFlag(Script script) {
        ((InterpretedFunction) script).idata.evalScriptFlag = true;
    }

    private static NativeContinuation captureContinuation(Context context, CallFrame callFrame, boolean z) {
        Object[] objArr;
        NativeContinuation nativeContinuation = new NativeContinuation();
        ScriptRuntime.setObjectProtoAndParent(nativeContinuation, ScriptRuntime.getTopCallScope(context));
        CallFrame callFrame2 = callFrame;
        CallFrame callFrame3 = callFrame2;
        while (callFrame2 != null && !callFrame2.frozen) {
            callFrame2.frozen = true;
            int i = callFrame2.savedStackTop + 1;
            while (true) {
                objArr = callFrame2.stack;
                if (i == objArr.length) {
                    break;
                }
                objArr[i] = null;
                callFrame2.stackAttributes[i] = 0;
                i++;
            }
            int i2 = callFrame2.savedCallOp;
            if (i2 == 38) {
                objArr[callFrame2.savedStackTop] = null;
            } else if (i2 != 30) {
                Kit.codeBug();
            }
            callFrame3 = callFrame2;
            callFrame2 = callFrame2.parentFrame;
        }
        if (z) {
            while (true) {
                CallFrame callFrame4 = callFrame3.parentFrame;
                if (callFrame4 == null) {
                    break;
                }
                callFrame3 = callFrame4;
            }
            if (!callFrame3.isContinuationsTopFrame) {
                throw new IllegalStateException("Cannot capture continuation from JavaScript code not called directly by executeScriptWithContinuations or callFunctionWithContinuations");
            }
        }
        nativeContinuation.initImplementation(callFrame);
        return nativeContinuation;
    }

    /* loaded from: classes5.dex */
    public static class CallFrame implements Cloneable, Serializable {
        private static final long serialVersionUID = -2843792508994958978L;
        final DebugFrame debuggerFrame;
        final int emptyStackTop;
        final InterpretedFunction fnOrScript;
        int frameIndex;
        boolean frozen;
        final InterpreterData idata;
        boolean isContinuationsTopFrame;
        final int localShift;
        CallFrame parentFrame;
        int pc;
        int pcPrevBranch;
        int pcSourceLineStart;
        Object result;
        double resultDbl;
        double[] sDbl;
        int savedCallOp;
        int savedStackTop;
        Scriptable scope;
        Object[] stack;
        int[] stackAttributes;
        final Scriptable thisObj;
        Object throwable;
        final boolean useActivation;
        final CallFrame varSource;

        public CallFrame(Context context, Scriptable scriptable, InterpretedFunction interpretedFunction, CallFrame callFrame) {
            DebugFrame debugFrame;
            boolean z;
            InterpreterData interpreterData = interpretedFunction.idata;
            this.idata = interpreterData;
            Debugger debugger = context.debugger;
            if (debugger != null) {
                debugFrame = debugger.getFrame(context, interpreterData);
            } else {
                debugFrame = null;
            }
            this.debuggerFrame = debugFrame;
            if (debugFrame == null && !interpreterData.itsNeedsActivation) {
                z = false;
            } else {
                z = true;
            }
            this.useActivation = z;
            int i = interpreterData.itsMaxVars;
            int i2 = (interpreterData.itsMaxLocals + i) - 1;
            this.emptyStackTop = i2;
            this.fnOrScript = interpretedFunction;
            this.varSource = this;
            this.localShift = i;
            this.thisObj = scriptable;
            this.parentFrame = callFrame;
            int i3 = callFrame != null ? callFrame.frameIndex + 1 : 0;
            this.frameIndex = i3;
            if (i3 <= context.getMaximumInterpreterStackDepth()) {
                this.result = Undefined.instance;
                this.pcSourceLineStart = interpreterData.firstLinePC;
                this.savedStackTop = i2;
                return;
            }
            throw Context.reportRuntimeError("Exceeded maximum stack depth");
        }

        private Boolean equalsInTopScope(final Object obj) {
            return (Boolean) EqualObjectGraphs.withThreadLocal(new java.util.function.Function() { // from class: org.mozilla.javascript.b
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    Boolean lambda$equalsInTopScope$1;
                    lambda$equalsInTopScope$1 = Interpreter.CallFrame.this.lambda$equalsInTopScope$1(obj, (EqualObjectGraphs) obj2);
                    return lambda$equalsInTopScope$1;
                }
            });
        }

        private boolean fieldsEqual(CallFrame callFrame, EqualObjectGraphs equalObjectGraphs) {
            if (this.frameIndex == callFrame.frameIndex && this.pc == callFrame.pc && Interpreter.compareIdata(this.idata, callFrame.idata) && equalObjectGraphs.equalGraphs(this.varSource.stack, callFrame.varSource.stack) && Arrays.equals(this.varSource.sDbl, callFrame.varSource.sDbl) && equalObjectGraphs.equalGraphs(this.thisObj, callFrame.thisObj) && equalObjectGraphs.equalGraphs(this.fnOrScript, callFrame.fnOrScript) && equalObjectGraphs.equalGraphs(this.scope, callFrame.scope)) {
                return true;
            }
            return false;
        }

        private boolean isStrictTopFrame() {
            CallFrame callFrame = this;
            while (true) {
                CallFrame callFrame2 = callFrame.parentFrame;
                if (callFrame2 == null) {
                    return callFrame.idata.isStrict;
                }
                callFrame = callFrame2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$equals$0(Object obj, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
            return equalsInTopScope(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$equalsInTopScope$1(Object obj, EqualObjectGraphs equalObjectGraphs) {
            return equals(this, (CallFrame) obj, equalObjectGraphs);
        }

        public CallFrame cloneFrozen() {
            if (!this.frozen) {
                Kit.codeBug();
            }
            try {
                CallFrame callFrame = (CallFrame) clone();
                callFrame.stack = (Object[]) this.stack.clone();
                callFrame.stackAttributes = (int[]) this.stackAttributes.clone();
                callFrame.sDbl = (double[]) this.sDbl.clone();
                callFrame.frozen = false;
                return callFrame;
            } catch (CloneNotSupportedException unused) {
                throw new IllegalStateException();
            }
        }

        public boolean equals(final Object obj) {
            if (obj instanceof CallFrame) {
                Context enter = Context.enter();
                try {
                    if (ScriptRuntime.hasTopCall(enter)) {
                        return equalsInTopScope(obj).booleanValue();
                    }
                    Scriptable topLevelScope = ScriptableObject.getTopLevelScope(this.scope);
                    return ((Boolean) ScriptRuntime.doTopCall(new Callable() { // from class: org.mozilla.javascript.c
                        @Override // org.mozilla.javascript.Callable
                        public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
                            Object lambda$equals$0;
                            lambda$equals$0 = Interpreter.CallFrame.this.lambda$equals$0(obj, context, scriptable, scriptable2, objArr);
                            return lambda$equals$0;
                        }
                    }, enter, topLevelScope, topLevelScope, ScriptRuntime.emptyArgs, isStrictTopFrame())).booleanValue();
                } finally {
                    Context.exit();
                }
            }
            return false;
        }

        public int hashCode() {
            int i = 0;
            int i2 = 0;
            CallFrame callFrame = this;
            while (true) {
                i = (((i * 31) + callFrame.pc) * 31) + callFrame.idata.icodeHashCode();
                callFrame = callFrame.parentFrame;
                if (callFrame == null) {
                    break;
                }
                int i3 = i2 + 1;
                if (i2 >= 8) {
                    break;
                }
                i2 = i3;
            }
            return i;
        }

        public void initializeArgs(Context context, Scriptable scriptable, Object[] objArr, double[] dArr, int i, int i2) {
            if (this.useActivation) {
                if (dArr != null) {
                    objArr = Interpreter.getArgsArray(objArr, dArr, i, i2);
                }
                dArr = null;
                i = 0;
            }
            if (this.idata.itsFunctionType != 0) {
                Scriptable parentScope = this.fnOrScript.getParentScope();
                this.scope = parentScope;
                if (this.useActivation) {
                    InterpreterData interpreterData = this.idata;
                    if (interpreterData.itsFunctionType == 4) {
                        this.scope = ScriptRuntime.createArrowFunctionActivation(this.fnOrScript, parentScope, objArr, interpreterData.isStrict);
                    } else {
                        this.scope = ScriptRuntime.createFunctionActivation(this.fnOrScript, parentScope, objArr, interpreterData.isStrict);
                    }
                }
            } else {
                this.scope = scriptable;
                InterpretedFunction interpretedFunction = this.fnOrScript;
                ScriptRuntime.initScript(interpretedFunction, this.thisObj, context, scriptable, interpretedFunction.idata.evalScriptFlag);
            }
            InterpreterData interpreterData2 = this.idata;
            if (interpreterData2.itsNestedFunctions != null) {
                if (interpreterData2.itsFunctionType != 0 && !interpreterData2.itsNeedsActivation) {
                    Kit.codeBug();
                }
                int i3 = 0;
                while (true) {
                    InterpreterData[] interpreterDataArr = this.idata.itsNestedFunctions;
                    if (i3 >= interpreterDataArr.length) {
                        break;
                    }
                    if (interpreterDataArr[i3].itsFunctionType == 1) {
                        Interpreter.initFunction(context, this.scope, this.fnOrScript, i3);
                    }
                    i3++;
                }
            }
            InterpreterData interpreterData3 = this.idata;
            int i4 = interpreterData3.itsMaxFrameArray;
            if (i4 != this.emptyStackTop + interpreterData3.itsMaxStack + 1) {
                Kit.codeBug();
            }
            this.stack = new Object[i4];
            this.stackAttributes = new int[i4];
            this.sDbl = new double[i4];
            int paramAndVarCount = this.idata.getParamAndVarCount();
            for (int i5 = 0; i5 < paramAndVarCount; i5++) {
                if (this.idata.getParamOrVarConst(i5)) {
                    this.stackAttributes[i5] = 13;
                }
            }
            int i6 = this.idata.argCount;
            if (i6 <= i2) {
                i2 = i6;
            }
            System.arraycopy(objArr, i, this.stack, 0, i2);
            if (dArr != null) {
                System.arraycopy(dArr, i, this.sDbl, 0, i2);
            }
            while (i2 != this.idata.itsMaxVars) {
                this.stack[i2] = Undefined.instance;
                i2++;
            }
        }

        private static Boolean equals(CallFrame callFrame, CallFrame callFrame2, EqualObjectGraphs equalObjectGraphs) {
            while (callFrame != callFrame2) {
                if (callFrame != null && callFrame2 != null) {
                    if (!callFrame.fieldsEqual(callFrame2, equalObjectGraphs)) {
                        return Boolean.FALSE;
                    }
                    callFrame = callFrame.parentFrame;
                    callFrame2 = callFrame2.parentFrame;
                } else {
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        }
    }
}
