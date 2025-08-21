package org.mozilla.javascript.optimizer;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.ScriptNode;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class BodyCodegen {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ECMAERROR_EXCEPTION = 2;
    private static final int EVALUATOR_EXCEPTION = 1;
    private static final int EXCEPTION_MAX = 5;
    private static final int FINALLY_EXCEPTION = 4;
    static final int GENERATOR_START = 0;
    static final int GENERATOR_TERMINATE = -1;
    static final int GENERATOR_YIELD_START = 1;
    private static final int JAVASCRIPT_EXCEPTION = 0;
    private static final int MAX_LOCALS = 1024;
    private static final int THROWABLE_EXCEPTION = 3;
    private short argsLocal;
    ClassFileWriter cfw;
    Codegen codegen;
    CompilerEnvirons compilerEnv;
    private short contextLocal;
    private int enterAreaStartLabel;
    private int epilogueLabel;
    private Map<Node, FinallyReturnPoint> finallys;
    private short firstFreeLocal;
    private OptFunctionNode fnCurrent;
    private short funObjLocal;
    private short generatorStateLocal;
    private int generatorSwitch;
    private boolean hasVarsInRegs;
    private boolean inDirectCallFunction;
    private boolean inLocalBlock;
    private boolean isGenerator;
    private boolean itsForcedObjectParameters;
    private int itsLineNumber;
    private short itsOneArgArray;
    private short itsZeroArgArray;
    private List<Node> literals;
    private int[] locals;
    private short localsMax;
    private short operationLocal;
    private short popvLocal;
    private int savedCodeOffset;
    ScriptNode scriptOrFn;
    public int scriptOrFnIndex;
    private short thisObjLocal;
    private short[] varRegisters;
    private short variableObjectLocal;
    private ExceptionManager exceptionManager = new ExceptionManager();
    private int maxLocals = 0;
    private int maxStack = 0;
    private int unnestedYieldCount = 0;
    private IdentityHashMap<Node, String> unnestedYields = new IdentityHashMap<>();

    /* loaded from: classes5.dex */
    public class ExceptionManager {
        private LinkedList<ExceptionInfo> exceptionInfo = new LinkedList<>();

        /* loaded from: classes5.dex */
        public class ExceptionInfo {
            Node finallyBlock;
            int[] handlerLabels = new int[5];
            int[] exceptionStarts = new int[5];
            Node currentFinally = null;

            public ExceptionInfo(Jump jump, Node node) {
                this.finallyBlock = node;
            }
        }

        public ExceptionManager() {
        }

        private void endCatch(ExceptionInfo exceptionInfo, int i, int i2) {
            int i3 = exceptionInfo.exceptionStarts[i];
            if (i3 != 0) {
                if (BodyCodegen.this.cfw.l0(i3) != BodyCodegen.this.cfw.l0(i2)) {
                    BodyCodegen.this.cfw.z(exceptionInfo.exceptionStarts[i], i2, exceptionInfo.handlerLabels[i], BodyCodegen.exceptionTypeToName(i));
                    return;
                }
                return;
            }
            throw new IllegalStateException("bad exception start");
        }

        private ExceptionInfo getTop() {
            return this.exceptionInfo.getLast();
        }

        public void addHandler(int i, int i2, int i3) {
            ExceptionInfo top = getTop();
            top.handlerLabels[i] = i2;
            top.exceptionStarts[i] = i3;
        }

        public void markInlineFinallyEnd(Node node, int i) {
            LinkedList<ExceptionInfo> linkedList = this.exceptionInfo;
            ListIterator<ExceptionInfo> listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                ExceptionInfo previous = listIterator.previous();
                for (int i2 = 0; i2 < 5; i2++) {
                    if (previous.handlerLabels[i2] != 0 && previous.currentFinally == node) {
                        previous.exceptionStarts[i2] = i;
                        previous.currentFinally = null;
                    }
                }
                if (previous.finallyBlock == node) {
                    return;
                }
            }
        }

        public void markInlineFinallyStart(Node node, int i) {
            LinkedList<ExceptionInfo> linkedList = this.exceptionInfo;
            ListIterator<ExceptionInfo> listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                ExceptionInfo previous = listIterator.previous();
                for (int i2 = 0; i2 < 5; i2++) {
                    if (previous.handlerLabels[i2] != 0 && previous.currentFinally == null) {
                        endCatch(previous, i2, i);
                        previous.exceptionStarts[i2] = 0;
                        previous.currentFinally = node;
                    }
                }
                if (previous.finallyBlock == node) {
                    return;
                }
            }
        }

        public void popExceptionInfo() {
            this.exceptionInfo.removeLast();
        }

        public void pushExceptionInfo(Jump jump) {
            this.exceptionInfo.add(new ExceptionInfo(jump, BodyCodegen.getFinallyAtTarget(jump.getFinally())));
        }

        public int removeHandler(int i, int i2) {
            ExceptionInfo top = getTop();
            int i3 = top.handlerLabels[i];
            if (i3 == 0) {
                return 0;
            }
            endCatch(top, i, i2);
            top.handlerLabels[i] = 0;
            return i3;
        }

        public void setHandlers(int[] iArr, int i) {
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                if (i3 != 0) {
                    addHandler(i2, i3, i);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class FinallyReturnPoint {
        public List<Integer> jsrPoints = new ArrayList();
        public int tableLabel = 0;
    }

    private void addDoubleWrap() {
        addOptRuntimeInvoke("wrapDouble", "(D)Ljava/lang/Double;");
    }

    private void addGoto(Node node, int i) {
        this.cfw.s(i, getTargetLabel(node));
    }

    private void addGotoWithReturn(Node node) {
        FinallyReturnPoint finallyReturnPoint = this.finallys.get(node);
        this.cfw.K(finallyReturnPoint.jsrPoints.size());
        addGoto(node, Token.LAST_TOKEN);
        this.cfw.r(87);
        int q = this.cfw.q();
        this.cfw.q0(q);
        finallyReturnPoint.jsrPoints.add(Integer.valueOf(q));
    }

    private void addInstructionCount() {
        addInstructionCount(Math.max(this.cfw.k0() - this.savedCodeOffset, 1));
    }

    private void addJumpedBooleanWrap(int i, int i2) {
        this.cfw.q0(i2);
        int q = this.cfw.q();
        this.cfw.u(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;");
        this.cfw.s(Token.LAST_TOKEN, q);
        this.cfw.q0(i);
        this.cfw.u(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;");
        this.cfw.q0(q);
        this.cfw.Z(-1);
    }

    private void addLoadPropertyIds(Object[] objArr, int i) {
        addNewObjectArray(i);
        for (int i2 = 0; i2 != i; i2++) {
            this.cfw.r(89);
            this.cfw.P(i2);
            Object obj = objArr[i2];
            if (obj instanceof String) {
                this.cfw.R((String) obj);
            } else {
                this.cfw.P(((Integer) obj).intValue());
                addScriptRuntimeInvoke("wrapInt", "(I)Ljava/lang/Integer;");
            }
            this.cfw.r(83);
        }
    }

    private void addLoadPropertyValues(Node node, Node node2, int i) {
        int i2 = 0;
        if (this.isGenerator) {
            for (int i3 = 0; i3 != i; i3++) {
                int type = node2.getType();
                if (type != 152 && type != 153 && type != 164) {
                    generateExpression(node2, node);
                } else {
                    generateExpression(node2.getFirstChild(), node);
                }
                node2 = node2.getNext();
            }
            addNewObjectArray(i);
            while (i2 != i) {
                this.cfw.r(90);
                this.cfw.r(95);
                this.cfw.P((i - i2) - 1);
                this.cfw.r(95);
                this.cfw.r(83);
                i2++;
            }
            return;
        }
        addNewObjectArray(i);
        while (i2 != i) {
            this.cfw.r(89);
            this.cfw.P(i2);
            int type2 = node2.getType();
            if (type2 != 152 && type2 != 153 && type2 != 164) {
                generateExpression(node2, node);
            } else {
                generateExpression(node2.getFirstChild(), node);
            }
            this.cfw.r(83);
            node2 = node2.getNext();
            i2++;
        }
    }

    private void addNewObjectArray(int i) {
        if (i == 0) {
            short s = this.itsZeroArgArray;
            if (s >= 0) {
                this.cfw.v(s);
                return;
            } else {
                this.cfw.u(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
                return;
            }
        }
        this.cfw.P(i);
        this.cfw.t(PsExtractor.PRIVATE_STREAM_1, "java/lang/Object");
    }

    private void addObjectToDouble() {
        addScriptRuntimeInvoke("toNumber", "(Ljava/lang/Object;)D");
    }

    private void addOptRuntimeInvoke(String str, String str2) {
        this.cfw.F(184, "org/mozilla/javascript/optimizer/OptRuntime", str, str2);
    }

    private void addScriptRuntimeInvoke(String str, String str2) {
        this.cfw.F(184, "org.mozilla.javascript.ScriptRuntime", str, str2);
    }

    private void dcpLoadAsNumber(int i) {
        this.cfw.v(i);
        this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
        int q = this.cfw.q();
        this.cfw.s(Token.ARROW, q);
        short n0 = this.cfw.n0();
        this.cfw.v(i);
        addObjectToDouble();
        int q2 = this.cfw.q();
        this.cfw.s(Token.LAST_TOKEN, q2);
        this.cfw.r0(q, n0);
        this.cfw.x(i + 1);
        this.cfw.q0(q2);
    }

    private void dcpLoadAsObject(int i) {
        this.cfw.v(i);
        this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
        int q = this.cfw.q();
        this.cfw.s(Token.ARROW, q);
        short n0 = this.cfw.n0();
        this.cfw.v(i);
        int q2 = this.cfw.q();
        this.cfw.s(Token.LAST_TOKEN, q2);
        this.cfw.r0(q, n0);
        this.cfw.x(i + 1);
        addDoubleWrap();
        this.cfw.q0(q2);
    }

    private void decReferenceWordLocal(short s) {
        int[] iArr = this.locals;
        iArr[s] = iArr[s] - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String exceptionTypeToName(int i) {
        if (i == 0) {
            return "org/mozilla/javascript/JavaScriptException";
        }
        if (i == 1) {
            return "org/mozilla/javascript/EvaluatorException";
        }
        if (i == 2) {
            return "org/mozilla/javascript/EcmaError";
        }
        if (i == 3) {
            return "java/lang/Throwable";
        }
        if (i == 4) {
            return null;
        }
        throw Kit.codeBug();
    }

    private Node findNestedYield(Node node) {
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild.getType() != 73 && firstChild.getType() != 166) {
                Node findNestedYield = findNestedYield(firstChild);
                if (findNestedYield != null) {
                    return findNestedYield;
                }
            } else {
                return firstChild;
            }
        }
        return null;
    }

    private void genSimpleCompare(int i, int i2, int i3) {
        if (i2 != -1) {
            switch (i) {
                case 14:
                    this.cfw.r(Token.GET);
                    this.cfw.s(Token.CONST, i2);
                    break;
                case 15:
                    this.cfw.r(Token.GET);
                    this.cfw.s(Token.ARRAYCOMP, i2);
                    break;
                case 16:
                    this.cfw.r(Token.TO_DOUBLE);
                    this.cfw.s(Token.SETCONSTVAR, i2);
                    break;
                case 17:
                    this.cfw.r(Token.TO_DOUBLE);
                    this.cfw.s(Token.SETCONST, i2);
                    break;
                default:
                    throw Codegen.badTree();
            }
            if (i3 != -1) {
                this.cfw.s(Token.LAST_TOKEN, i3);
                return;
            }
            return;
        }
        throw Codegen.badTree();
    }

    private void generateActivationExit() {
        if (this.fnCurrent != null && !this.hasVarsInRegs) {
            this.cfw.v(this.contextLocal);
            addScriptRuntimeInvoke("exitActivationFunction", "(Lorg/mozilla/javascript/Context;)V");
            return;
        }
        throw Kit.codeBug();
    }

    private void generateArrayLiteralFactory(Node node, int i) {
        initBodyGeneration();
        short s = this.firstFreeLocal;
        short s2 = (short) (s + 1);
        this.firstFreeLocal = s2;
        this.argsLocal = s;
        this.localsMax = s2;
        this.cfw.E0(this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + i, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;", (short) 2);
        visitArrayLiteral(node, node.getFirstChild(), true);
        this.cfw.r(176);
        this.cfw.F0((short) (this.localsMax + 1));
    }

    private void generateCallArgArray(Node node, Node node2, boolean z) {
        short s;
        int i = 0;
        for (Node node3 = node2; node3 != null; node3 = node3.getNext()) {
            i++;
        }
        if (i == 1 && (s = this.itsOneArgArray) >= 0) {
            this.cfw.v(s);
        } else {
            addNewObjectArray(i);
        }
        for (int i2 = 0; i2 != i; i2++) {
            if (!this.isGenerator) {
                this.cfw.r(89);
                this.cfw.P(i2);
            }
            if (!z) {
                generateExpression(node2, node);
            } else {
                int nodeIsDirectCallParameter = nodeIsDirectCallParameter(node2);
                if (nodeIsDirectCallParameter >= 0) {
                    dcpLoadAsObject(nodeIsDirectCallParameter);
                } else {
                    generateExpression(node2, node);
                    if (node2.getIntProp(8, -1) == 0) {
                        addDoubleWrap();
                    }
                }
            }
            if (this.isGenerator) {
                short newWordLocal = getNewWordLocal();
                this.cfw.w(newWordLocal);
                this.cfw.t(PsExtractor.AUDIO_STREAM, "[Ljava/lang/Object;");
                this.cfw.r(89);
                this.cfw.P(i2);
                this.cfw.v(newWordLocal);
                releaseWordLocal(newWordLocal);
            }
            this.cfw.r(83);
            node2 = node2.getNext();
        }
    }

    private void generateCatchBlock(int i, short s, int i2, int i3, int i4) {
        if (i4 == 0) {
            i4 = this.cfw.q();
        }
        this.cfw.p0(i4);
        this.cfw.w(i3);
        this.cfw.v(s);
        this.cfw.w(this.variableObjectLocal);
        this.cfw.s(Token.LAST_TOKEN, i2);
    }

    private void generateCheckForThrowOrClose(int i, boolean z, int i2) {
        int q = this.cfw.q();
        int q2 = this.cfw.q();
        this.cfw.q0(q);
        this.cfw.v(this.argsLocal);
        generateThrowJavaScriptException();
        this.cfw.q0(q2);
        this.cfw.v(this.argsLocal);
        this.cfw.t(PsExtractor.AUDIO_STREAM, "java/lang/Throwable");
        this.cfw.r(191);
        if (i != -1) {
            this.cfw.q0(i);
        }
        if (!z) {
            this.cfw.s0(this.generatorSwitch, i2);
        }
        this.cfw.C(this.operationLocal);
        this.cfw.K(2);
        this.cfw.s(Token.LETEXPR, q2);
        this.cfw.C(this.operationLocal);
        this.cfw.K(1);
        this.cfw.s(Token.LETEXPR, q);
    }

    private void generateEpilogue() {
        if (this.compilerEnv.isGenerateObserverCount()) {
            addInstructionCount();
        }
        if (this.isGenerator) {
            Map<Node, int[]> liveLocals = ((FunctionNode) this.scriptOrFn).getLiveLocals();
            if (liveLocals != null) {
                List<Node> resumptionPoints = ((FunctionNode) this.scriptOrFn).getResumptionPoints();
                for (int i = 0; i < resumptionPoints.size(); i++) {
                    Node node = resumptionPoints.get(i);
                    int[] iArr = liveLocals.get(node);
                    if (iArr != null) {
                        this.cfw.s0(this.generatorSwitch, getNextGeneratorState(node));
                        generateGetGeneratorLocalsState();
                        for (int i2 = 0; i2 < iArr.length; i2++) {
                            this.cfw.r(89);
                            this.cfw.K(i2);
                            this.cfw.r(50);
                            this.cfw.w(iArr[i2]);
                        }
                        this.cfw.r(87);
                        this.cfw.s(Token.LAST_TOKEN, getTargetLabel(node));
                    }
                }
            }
            Map<Node, FinallyReturnPoint> map = this.finallys;
            if (map != null) {
                for (Map.Entry<Node, FinallyReturnPoint> entry : map.entrySet()) {
                    if (entry.getKey().getType() == 126) {
                        FinallyReturnPoint value = entry.getValue();
                        this.cfw.r0(value.tableLabel, (short) 1);
                        int V = this.cfw.V(0, value.jsrPoints.size() - 1);
                        this.cfw.u0(V);
                        int i3 = 0;
                        for (int i4 = 0; i4 < value.jsrPoints.size(); i4++) {
                            this.cfw.s0(V, i3);
                            this.cfw.s(Token.LAST_TOKEN, value.jsrPoints.get(i4).intValue());
                            i3++;
                        }
                    }
                }
            }
        }
        int i5 = this.epilogueLabel;
        if (i5 != -1) {
            this.cfw.q0(i5);
        }
        if (this.isGenerator) {
            if (((FunctionNode) this.scriptOrFn).getResumptionPoints() != null) {
                this.cfw.u0(this.generatorSwitch);
            }
            generateSetGeneratorResumptionPoint(-1);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.generatorStateLocal);
            addOptRuntimeInvoke("throwStopIteration", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            Codegen.pushUndefined(this.cfw);
            this.cfw.r(176);
        } else if (this.hasVarsInRegs) {
            this.cfw.r(176);
        } else if (this.fnCurrent == null) {
            this.cfw.v(this.popvLocal);
            this.cfw.r(176);
        } else {
            generateActivationExit();
            this.cfw.r(176);
            int q = this.cfw.q();
            this.cfw.p0(q);
            short newWordLocal = getNewWordLocal();
            this.cfw.w(newWordLocal);
            generateActivationExit();
            this.cfw.v(newWordLocal);
            releaseWordLocal(newWordLocal);
            this.cfw.r(191);
            this.cfw.z(this.enterAreaStartLabel, this.epilogueLabel, q, null);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:817)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:160)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:856)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:160)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    private void generateExpression(org.mozilla.javascript.Node r18, org.mozilla.javascript.Node r19) {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.optimizer.BodyCodegen.generateExpression(org.mozilla.javascript.Node, org.mozilla.javascript.Node):void");
    }

    private void generateFunctionAndThisObj(Node node, Node node2) {
        int type = node.getType();
        int type2 = node.getType();
        if (type2 != 33) {
            if (type2 != 34) {
                if (type2 != 36) {
                    if (type2 != 39) {
                        generateExpression(node, node2);
                        this.cfw.v(this.contextLocal);
                        addScriptRuntimeInvoke("getValueFunctionAndThis", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Callable;");
                    } else {
                        this.cfw.R(node.getString());
                        this.cfw.v(this.contextLocal);
                        this.cfw.v(this.variableObjectLocal);
                        addScriptRuntimeInvoke("getNameFunctionAndThis", "(Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;");
                    }
                    this.cfw.v(this.contextLocal);
                    addScriptRuntimeInvoke("lastStoredScriptable", "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Scriptable;");
                }
            } else {
                throw Kit.codeBug();
            }
        }
        Node firstChild = node.getFirstChild();
        generateExpression(firstChild, node);
        Node next = firstChild.getNext();
        if (type == 33) {
            this.cfw.R(next.getString());
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addScriptRuntimeInvoke("getPropFunctionAndThis", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;");
        } else {
            generateExpression(next, node);
            if (node.getIntProp(8, -1) != -1) {
                addDoubleWrap();
            }
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addScriptRuntimeInvoke("getElemFunctionAndThis", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;");
        }
        this.cfw.v(this.contextLocal);
        addScriptRuntimeInvoke("lastStoredScriptable", "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Scriptable;");
    }

    private void generateGenerator() {
        this.cfw.E0(this.codegen.getBodyMethodName(this.scriptOrFn), this.codegen.getBodyMethodSignature(this.scriptOrFn), (short) 10);
        initBodyGeneration();
        short s = this.firstFreeLocal;
        short s2 = (short) (s + 1);
        this.firstFreeLocal = s2;
        this.argsLocal = s;
        this.localsMax = s2;
        if (this.fnCurrent != null) {
            this.cfw.v(this.funObjLocal);
            this.cfw.F(185, "org/mozilla/javascript/Scriptable", "getParentScope", "()Lorg/mozilla/javascript/Scriptable;");
            this.cfw.w(this.variableObjectLocal);
        }
        this.cfw.v(this.funObjLocal);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.v(this.argsLocal);
        this.cfw.S(this.scriptOrFn.isInStrictMode());
        addScriptRuntimeInvoke("createFunctionActivation", "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Z)Lorg/mozilla/javascript/Scriptable;");
        this.cfw.w(this.variableObjectLocal);
        this.cfw.t(187, this.codegen.mainClassName);
        this.cfw.r(89);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.v(this.contextLocal);
        this.cfw.P(this.scriptOrFnIndex);
        this.cfw.F(183, this.codegen.mainClassName, "<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V");
        generateNestedFunctionInits();
        this.cfw.v(this.variableObjectLocal);
        this.cfw.v(this.thisObjLocal);
        this.cfw.K(this.maxLocals);
        this.cfw.K(this.maxStack);
        addOptRuntimeInvoke("createNativeGenerator", "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;II)Lorg/mozilla/javascript/Scriptable;");
        this.cfw.r(176);
        this.cfw.F0((short) (this.localsMax + 1));
    }

    private void generateGetGeneratorLocalsState() {
        this.cfw.v(this.generatorStateLocal);
        addOptRuntimeInvoke("getGeneratorLocalsState", "(Ljava/lang/Object;)[Ljava/lang/Object;");
    }

    private void generateGetGeneratorResumptionPoint() {
        this.cfw.v(this.generatorStateLocal);
        this.cfw.u(Context.VERSION_1_8, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "resumptionPoint", "I");
    }

    private void generateGetGeneratorStackState() {
        this.cfw.v(this.generatorStateLocal);
        addOptRuntimeInvoke("getGeneratorStackState", "(Ljava/lang/Object;)[Ljava/lang/Object;");
    }

    private void generateIfJump(Node node, Node node2, int i, int i2) {
        int type = node.getType();
        Node firstChild = node.getFirstChild();
        if (type != 26) {
            if (type != 46 && type != 47) {
                if (type != 52 && type != 53) {
                    if (type != 105 && type != 106) {
                        switch (type) {
                            case 12:
                            case 13:
                                break;
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                                break;
                            default:
                                generateExpression(node, node2);
                                addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
                                this.cfw.s(Token.LET, i);
                                this.cfw.s(Token.LAST_TOKEN, i2);
                                return;
                        }
                    } else {
                        int q = this.cfw.q();
                        if (type == 106) {
                            generateIfJump(firstChild, node, q, i2);
                        } else {
                            generateIfJump(firstChild, node, i, q);
                        }
                        this.cfw.q0(q);
                        generateIfJump(firstChild.getNext(), node, i, i2);
                        return;
                    }
                }
                visitIfJumpRelOp(node, firstChild, i, i2);
                return;
            }
            visitIfJumpEqOp(node, firstChild, i, i2);
            return;
        }
        generateIfJump(firstChild, node, i2, i);
    }

    private void generateIntegerUnwrap() {
        this.cfw.F(182, "java/lang/Integer", "intValue", "()I");
    }

    private void generateIntegerWrap() {
        this.cfw.F(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
    }

    private void generateLocalYieldPoint(Node node, boolean z) {
        short n0 = this.cfw.n0();
        int i = this.maxStack;
        if (i <= n0) {
            i = n0;
        }
        this.maxStack = i;
        if (n0 != 0) {
            generateGetGeneratorStackState();
            for (int i2 = 0; i2 < n0; i2++) {
                this.cfw.r(90);
                this.cfw.r(95);
                this.cfw.K(i2);
                this.cfw.r(95);
                this.cfw.r(83);
            }
            this.cfw.r(87);
        }
        Node firstChild = node.getFirstChild();
        if (firstChild != null) {
            generateExpression(firstChild, node);
        } else {
            Codegen.pushUndefined(this.cfw);
        }
        if (node.getType() == 166) {
            this.cfw.t(187, "org/mozilla/javascript/ES6Generator$YieldStarResult");
            this.cfw.r(90);
            this.cfw.r(95);
            this.cfw.F(183, "org/mozilla/javascript/ES6Generator$YieldStarResult", "<init>", "(Ljava/lang/Object;)V");
        }
        int nextGeneratorState = getNextGeneratorState(node);
        generateSetGeneratorResumptionPoint(nextGeneratorState);
        boolean generateSaveLocals = generateSaveLocals(node);
        this.cfw.r(176);
        generateCheckForThrowOrClose(getTargetLabel(node), generateSaveLocals, nextGeneratorState);
        if (n0 != 0) {
            generateGetGeneratorStackState();
            for (int i3 = n0 - 1; i3 >= 0; i3--) {
                this.cfw.r(89);
                this.cfw.K(i3);
                this.cfw.r(50);
                this.cfw.r(95);
            }
            this.cfw.r(87);
        }
        if (z) {
            this.cfw.v(this.argsLocal);
        }
    }

    private void generateNestedFunctionInits() {
        int functionCount = this.scriptOrFn.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            OptFunctionNode optFunctionNode = OptFunctionNode.get(this.scriptOrFn, i);
            if (optFunctionNode.fnode.getFunctionType() == 1) {
                visitFunction(optFunctionNode, 1);
            }
        }
    }

    private void generateObjectLiteralFactory(Node node, int i) {
        initBodyGeneration();
        short s = this.firstFreeLocal;
        short s2 = (short) (s + 1);
        this.firstFreeLocal = s2;
        this.argsLocal = s;
        this.localsMax = s2;
        this.cfw.E0(this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + i, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;", (short) 2);
        visitObjectLiteral(node, node.getFirstChild(), true);
        this.cfw.r(176);
        this.cfw.F0((short) (this.localsMax + 1));
    }

    private void generatePrologue() {
        boolean z;
        String str;
        String str2;
        short newWordLocal;
        String str3;
        short s;
        if (this.inDirectCallFunction) {
            int paramCount = this.scriptOrFn.getParamCount();
            if (this.firstFreeLocal != 4) {
                Kit.codeBug();
            }
            for (int i = 0; i != paramCount; i++) {
                short[] sArr = this.varRegisters;
                short s2 = this.firstFreeLocal;
                sArr[i] = s2;
                this.firstFreeLocal = (short) (s2 + 3);
            }
            if (!this.fnCurrent.getParameterNumberContext()) {
                this.itsForcedObjectParameters = true;
                for (int i2 = 0; i2 != paramCount; i2++) {
                    short s3 = this.varRegisters[i2];
                    this.cfw.v(s3);
                    this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                    int q = this.cfw.q();
                    this.cfw.s(Token.YIELD_STAR, q);
                    this.cfw.x(s3 + 1);
                    addDoubleWrap();
                    this.cfw.w(s3);
                    this.cfw.q0(q);
                }
            }
        }
        if (this.fnCurrent != null) {
            this.cfw.v(this.funObjLocal);
            this.cfw.F(185, "org/mozilla/javascript/Scriptable", "getParentScope", "()Lorg/mozilla/javascript/Scriptable;");
            this.cfw.w(this.variableObjectLocal);
        }
        short s4 = this.firstFreeLocal;
        short s5 = (short) (s4 + 1);
        this.firstFreeLocal = s5;
        this.argsLocal = s4;
        this.localsMax = s5;
        if (this.isGenerator) {
            short s6 = (short) (s5 + 1);
            this.firstFreeLocal = s6;
            this.operationLocal = s5;
            this.localsMax = s6;
            this.cfw.v(this.thisObjLocal);
            short s7 = this.firstFreeLocal;
            short s8 = (short) (s7 + 1);
            this.firstFreeLocal = s8;
            this.generatorStateLocal = s7;
            this.localsMax = s8;
            this.cfw.t(PsExtractor.AUDIO_STREAM, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState");
            this.cfw.r(89);
            this.cfw.w(this.generatorStateLocal);
            this.cfw.u(Context.VERSION_1_8, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "thisObj", "Lorg/mozilla/javascript/Scriptable;");
            this.cfw.w(this.thisObjLocal);
            if (this.epilogueLabel == -1) {
                this.epilogueLabel = this.cfw.q();
            }
            List<Node> resumptionPoints = ((FunctionNode) this.scriptOrFn).getResumptionPoints();
            if (resumptionPoints != null) {
                generateGetGeneratorResumptionPoint();
                this.generatorSwitch = this.cfw.V(0, resumptionPoints.size());
                generateCheckForThrowOrClose(-1, false, 0);
            }
        }
        if (this.fnCurrent == null && this.scriptOrFn.getRegexpCount() != 0) {
            this.cfw.v(this.contextLocal);
            this.cfw.F(184, this.codegen.mainClassName, "_reInit", "(Lorg/mozilla/javascript/Context;)V");
        }
        if (this.compilerEnv.isGenerateObserverCount()) {
            saveCurrentCodeOffset();
        }
        if (this.isGenerator) {
            return;
        }
        if (this.hasVarsInRegs) {
            int paramCount2 = this.scriptOrFn.getParamCount();
            if (paramCount2 > 0 && !this.inDirectCallFunction) {
                this.cfw.v(this.argsLocal);
                this.cfw.r(190);
                this.cfw.P(paramCount2);
                int q2 = this.cfw.q();
                this.cfw.s(Token.COMMENT, q2);
                this.cfw.v(this.argsLocal);
                this.cfw.P(paramCount2);
                addScriptRuntimeInvoke("padArguments", "([Ljava/lang/Object;I)[Ljava/lang/Object;");
                this.cfw.w(this.argsLocal);
                this.cfw.q0(q2);
            }
            int paramCount3 = this.fnCurrent.fnode.getParamCount();
            int paramAndVarCount = this.fnCurrent.fnode.getParamAndVarCount();
            boolean[] paramAndVarConst = this.fnCurrent.fnode.getParamAndVarConst();
            short s9 = -1;
            for (int i3 = 0; i3 != paramAndVarCount; i3++) {
                if (i3 < paramCount3) {
                    if (!this.inDirectCallFunction) {
                        newWordLocal = getNewWordLocal();
                        this.cfw.v(this.argsLocal);
                        this.cfw.P(i3);
                        this.cfw.r(50);
                        this.cfw.w(newWordLocal);
                    } else {
                        newWordLocal = -1;
                    }
                } else if (this.fnCurrent.isNumberVar(i3)) {
                    newWordLocal = getNewWordPairLocal(paramAndVarConst[i3]);
                    this.cfw.O(0.0d);
                    this.cfw.y(newWordLocal);
                } else {
                    newWordLocal = getNewWordLocal(paramAndVarConst[i3]);
                    if (s9 == -1) {
                        Codegen.pushUndefined(this.cfw);
                        s9 = newWordLocal;
                    } else {
                        this.cfw.v(s9);
                    }
                    this.cfw.w(newWordLocal);
                }
                if (newWordLocal >= 0) {
                    if (paramAndVarConst[i3]) {
                        this.cfw.P(0);
                        ClassFileWriter classFileWriter = this.cfw;
                        if (this.fnCurrent.isNumberVar(i3)) {
                            s = 2;
                        } else {
                            s = 1;
                        }
                        classFileWriter.D(s + newWordLocal);
                    }
                    this.varRegisters[i3] = newWordLocal;
                }
                if (this.compilerEnv.isGenerateDebugInfo()) {
                    String paramOrVarName = this.fnCurrent.fnode.getParamOrVarName(i3);
                    if (this.fnCurrent.isNumberVar(i3)) {
                        str3 = "D";
                    } else {
                        str3 = "Ljava/lang/Object;";
                    }
                    int k0 = this.cfw.k0();
                    if (newWordLocal < 0) {
                        newWordLocal = this.varRegisters[i3];
                    }
                    this.cfw.Y(paramOrVarName, str3, k0, newWordLocal);
                }
            }
            return;
        }
        ScriptNode scriptNode = this.scriptOrFn;
        if ((scriptNode instanceof FunctionNode) && ((FunctionNode) scriptNode).getFunctionType() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (this.fnCurrent != null) {
            this.cfw.v(this.funObjLocal);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.argsLocal);
            if (z) {
                str2 = "createArrowFunctionActivation";
            } else {
                str2 = "createFunctionActivation";
            }
            this.cfw.S(this.scriptOrFn.isInStrictMode());
            addScriptRuntimeInvoke(str2, "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Z)Lorg/mozilla/javascript/Scriptable;");
            this.cfw.w(this.variableObjectLocal);
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addScriptRuntimeInvoke("enterActivationFunction", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V");
            str = "activation";
        } else {
            this.cfw.v(this.funObjLocal);
            this.cfw.v(this.thisObjLocal);
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.P(0);
            addScriptRuntimeInvoke("initScript", "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Z)V");
            str = AdBlockRuleConfigKt.DEFAULT_ALL_REGION;
        }
        this.enterAreaStartLabel = this.cfw.q();
        this.epilogueLabel = this.cfw.q();
        this.cfw.q0(this.enterAreaStartLabel);
        generateNestedFunctionInits();
        if (this.compilerEnv.isGenerateDebugInfo()) {
            ClassFileWriter classFileWriter2 = this.cfw;
            classFileWriter2.Y(str, "Lorg/mozilla/javascript/Scriptable;", classFileWriter2.k0(), this.variableObjectLocal);
        }
        OptFunctionNode optFunctionNode = this.fnCurrent;
        if (optFunctionNode == null) {
            this.popvLocal = getNewWordLocal();
            Codegen.pushUndefined(this.cfw);
            this.cfw.w(this.popvLocal);
            int endLineno = this.scriptOrFn.getEndLineno();
            if (endLineno != -1) {
                this.cfw.I((short) endLineno);
                return;
            }
            return;
        }
        if (optFunctionNode.itsContainsCalls0) {
            this.itsZeroArgArray = getNewWordLocal();
            this.cfw.u(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
            this.cfw.w(this.itsZeroArgArray);
        }
        if (this.fnCurrent.itsContainsCalls1) {
            this.itsOneArgArray = getNewWordLocal();
            this.cfw.P(1);
            this.cfw.t(PsExtractor.PRIVATE_STREAM_1, "java/lang/Object");
            this.cfw.w(this.itsOneArgArray);
        }
    }

    private boolean generateSaveLocals(Node node) {
        int i = 0;
        for (int i2 = 0; i2 < this.firstFreeLocal; i2++) {
            if (this.locals[i2] != 0) {
                i++;
            }
        }
        if (i == 0) {
            ((FunctionNode) this.scriptOrFn).addLiveLocals(node, null);
            return false;
        }
        int i3 = this.maxLocals;
        if (i3 <= i) {
            i3 = i;
        }
        this.maxLocals = i3;
        int[] iArr = new int[i];
        int i4 = 0;
        for (int i5 = 0; i5 < this.firstFreeLocal; i5++) {
            if (this.locals[i5] != 0) {
                iArr[i4] = i5;
                i4++;
            }
        }
        ((FunctionNode) this.scriptOrFn).addLiveLocals(node, iArr);
        generateGetGeneratorLocalsState();
        for (int i6 = 0; i6 < i; i6++) {
            this.cfw.r(89);
            this.cfw.K(i6);
            this.cfw.v(iArr[i6]);
            this.cfw.r(83);
        }
        this.cfw.r(87);
        return true;
    }

    private void generateSetGeneratorResumptionPoint(int i) {
        this.cfw.v(this.generatorStateLocal);
        this.cfw.K(i);
        this.cfw.u(181, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "resumptionPoint", "I");
    }

    private void generateSetGeneratorReturnValue() {
        this.cfw.v(this.generatorStateLocal);
        this.cfw.r(95);
        addOptRuntimeInvoke("setGeneratorReturnValue", "(Ljava/lang/Object;Ljava/lang/Object;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void generateStatement(org.mozilla.javascript.Node r9) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.optimizer.BodyCodegen.generateStatement(org.mozilla.javascript.Node):void");
    }

    private void generateThrowJavaScriptException() {
        this.cfw.t(187, "org/mozilla/javascript/JavaScriptException");
        this.cfw.r(90);
        this.cfw.r(95);
        this.cfw.R(this.scriptOrFn.getSourceName());
        this.cfw.P(this.itsLineNumber);
        this.cfw.F(183, "org/mozilla/javascript/JavaScriptException", "<init>", "(Ljava/lang/Object;Ljava/lang/String;I)V");
        this.cfw.r(191);
    }

    private void generateYieldPoint(Node node, boolean z) {
        if (this.unnestedYields.containsKey(node)) {
            if (z) {
                this.cfw.v(this.variableObjectLocal);
                this.cfw.M(this.unnestedYields.get(node));
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                addScriptRuntimeInvoke("getObjectPropNoWarn", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
                return;
            }
            return;
        }
        Node findNestedYield = findNestedYield(node);
        if (findNestedYield != null) {
            generateYieldPoint(findNestedYield, true);
            String str = "__nested__yield__" + this.unnestedYieldCount;
            this.unnestedYieldCount++;
            this.cfw.v(this.variableObjectLocal);
            this.cfw.r(95);
            this.cfw.M(str);
            this.cfw.r(95);
            this.cfw.v(this.contextLocal);
            addScriptRuntimeInvoke("setObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            this.cfw.r(87);
            this.unnestedYields.put(findNestedYield, str);
        }
        generateLocalYieldPoint(node, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Node getFinallyAtTarget(Node node) {
        Node next;
        if (node == null) {
            return null;
        }
        if (node.getType() == 126) {
            return node;
        }
        if (node.getType() == 132 && (next = node.getNext()) != null && next.getType() == 126) {
            return next;
        }
        throw Kit.codeBug("bad finally target");
    }

    private static int getLocalBlockRegister(Node node) {
        return ((Node) node.getProp(3)).getExistingIntProp(2);
    }

    private short getNewWordIntern(int i) {
        short s;
        int i2;
        int[] iArr = this.locals;
        if (i > 1) {
            s = this.firstFreeLocal;
            loop0: while (true) {
                if (s + i <= 1024) {
                    i2 = 0;
                    while (i2 < i) {
                        if (iArr[s + i2] != 0) {
                            break;
                        }
                        i2++;
                    }
                    break loop0;
                }
                s = -1;
                break;
                s += i2 + 1;
            }
        } else {
            s = this.firstFreeLocal;
        }
        if (s != -1) {
            iArr[s] = 1;
            if (i > 1) {
                iArr[s + 1] = 1;
            }
            if (i > 2) {
                iArr[s + 2] = 1;
            }
            if (s == this.firstFreeLocal) {
                for (int i3 = i + s; i3 < 1024; i3++) {
                    if (iArr[i3] == 0) {
                        short s2 = (short) i3;
                        this.firstFreeLocal = s2;
                        if (this.localsMax < s2) {
                            this.localsMax = s2;
                        }
                        return s;
                    }
                }
            } else {
                return s;
            }
        }
        throw Context.reportRuntimeError("Program too complex (out of locals)");
    }

    private short getNewWordLocal(boolean z) {
        return getNewWordIntern(z ? 2 : 1);
    }

    private short getNewWordPairLocal(boolean z) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        return getNewWordIntern(i);
    }

    private int getNextGeneratorState(Node node) {
        return ((FunctionNode) this.scriptOrFn).getResumptionPoints().indexOf(node) + 1;
    }

    private int getTargetLabel(Node node) {
        int labelId = node.labelId();
        if (labelId == -1) {
            int q = this.cfw.q();
            node.labelId(q);
            return q;
        }
        return labelId;
    }

    private void incReferenceWordLocal(short s) {
        int[] iArr = this.locals;
        iArr[s] = iArr[s] + 1;
    }

    private void initBodyGeneration() {
        int paramAndVarCount;
        this.varRegisters = null;
        if (this.scriptOrFn.getType() == 110) {
            OptFunctionNode optFunctionNode = OptFunctionNode.get(this.scriptOrFn);
            this.fnCurrent = optFunctionNode;
            boolean z = !optFunctionNode.fnode.requiresActivation();
            this.hasVarsInRegs = z;
            if (z && (paramAndVarCount = this.fnCurrent.fnode.getParamAndVarCount()) != 0) {
                this.varRegisters = new short[paramAndVarCount];
            }
            boolean isTargetOfDirectCall = this.fnCurrent.isTargetOfDirectCall();
            this.inDirectCallFunction = isTargetOfDirectCall;
            if (isTargetOfDirectCall && !this.hasVarsInRegs) {
                Codegen.badTree();
            }
        } else {
            this.fnCurrent = null;
            this.hasVarsInRegs = false;
            this.inDirectCallFunction = false;
        }
        this.locals = new int[1024];
        this.funObjLocal = (short) 0;
        this.contextLocal = (short) 1;
        this.variableObjectLocal = (short) 2;
        this.thisObjLocal = (short) 3;
        this.localsMax = (short) 4;
        this.firstFreeLocal = (short) 4;
        this.popvLocal = (short) -1;
        this.argsLocal = (short) -1;
        this.itsZeroArgArray = (short) -1;
        this.itsOneArgArray = (short) -1;
        this.epilogueLabel = -1;
        this.enterAreaStartLabel = -1;
        this.generatorStateLocal = (short) -1;
    }

    private void inlineFinally(Node node, int i, int i2) {
        Node finallyAtTarget = getFinallyAtTarget(node);
        finallyAtTarget.resetTargets();
        this.exceptionManager.markInlineFinallyStart(finallyAtTarget, i);
        for (Node firstChild = finallyAtTarget.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            generateStatement(firstChild);
        }
        this.exceptionManager.markInlineFinallyEnd(finallyAtTarget, i2);
    }

    private static boolean isArithmeticNode(Node node) {
        int type = node.getType();
        if (type != 22 && type != 25 && type != 24 && type != 23) {
            return false;
        }
        return true;
    }

    private int nodeIsDirectCallParameter(Node node) {
        if (node.getType() == 55 && this.inDirectCallFunction && !this.itsForcedObjectParameters) {
            int varIndex = this.fnCurrent.getVarIndex(node);
            if (this.fnCurrent.isParameter(varIndex)) {
                return this.varRegisters[varIndex];
            }
            return -1;
        }
        return -1;
    }

    private void releaseWordLocal(short s) {
        if (s < this.firstFreeLocal) {
            this.firstFreeLocal = s;
        }
        this.locals[s] = 0;
    }

    private void saveCurrentCodeOffset() {
        this.savedCodeOffset = this.cfw.k0();
    }

    private void updateLineNumber(Node node) {
        int lineno = node.getLineno();
        this.itsLineNumber = lineno;
        if (lineno == -1) {
            return;
        }
        this.cfw.I((short) lineno);
    }

    private boolean varIsDirectCallParameter(int i) {
        if (this.fnCurrent.isParameter(i) && this.inDirectCallFunction && !this.itsForcedObjectParameters) {
            return true;
        }
        return false;
    }

    private void visitArithmetic(Node node, int i, Node node2, Node node3) {
        if (node.getIntProp(8, -1) != -1) {
            generateExpression(node2, node);
            generateExpression(node2.getNext(), node);
            this.cfw.r(i);
            return;
        }
        boolean isArithmeticNode = isArithmeticNode(node3);
        generateExpression(node2, node);
        if (!isArithmeticNode(node2)) {
            addObjectToDouble();
        }
        generateExpression(node2.getNext(), node);
        if (!isArithmeticNode(node2.getNext())) {
            addObjectToDouble();
        }
        this.cfw.r(i);
        if (!isArithmeticNode) {
            addDoubleWrap();
        }
    }

    private void visitArrayLiteral(Node node, Node node2, boolean z) {
        int i = 0;
        int i2 = 0;
        for (Node node3 = node2; node3 != null; node3 = node3.getNext()) {
            i2++;
        }
        if (!z && ((i2 > 10 || this.cfw.k0() > 30000) && !this.hasVarsInRegs && !this.isGenerator && !this.inLocalBlock)) {
            if (this.literals == null) {
                this.literals = new LinkedList();
            }
            this.literals.add(node);
            this.cfw.v(this.funObjLocal);
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.thisObjLocal);
            this.cfw.v(this.argsLocal);
            this.cfw.F(182, this.codegen.mainClassName, this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + this.literals.size(), "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
            return;
        }
        if (this.isGenerator) {
            for (int i3 = 0; i3 != i2; i3++) {
                generateExpression(node2, node);
                node2 = node2.getNext();
            }
            addNewObjectArray(i2);
            while (i != i2) {
                this.cfw.r(90);
                this.cfw.r(95);
                this.cfw.P((i2 - i) - 1);
                this.cfw.r(95);
                this.cfw.r(83);
                i++;
            }
        } else {
            addNewObjectArray(i2);
            while (i != i2) {
                this.cfw.r(89);
                this.cfw.P(i);
                generateExpression(node2, node);
                this.cfw.r(83);
                node2 = node2.getNext();
                i++;
            }
        }
        int[] iArr = (int[]) node.getProp(11);
        if (iArr == null) {
            this.cfw.r(1);
            this.cfw.r(3);
        } else {
            this.cfw.R(OptRuntime.encodeIntArray(iArr));
            this.cfw.P(iArr.length);
        }
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        addOptRuntimeInvoke("newArrayLiteral", "([Ljava/lang/Object;Ljava/lang/String;ILorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
    }

    private void visitBitOp(Node node, int i, Node node2) {
        int intProp = node.getIntProp(8, -1);
        generateExpression(node2, node);
        if (i == 20) {
            addScriptRuntimeInvoke("toUint32", "(Ljava/lang/Object;)J");
            generateExpression(node2.getNext(), node);
            addScriptRuntimeInvoke("toInt32", "(Ljava/lang/Object;)I");
            this.cfw.P(31);
            this.cfw.r(126);
            this.cfw.r(125);
            this.cfw.r(138);
            addDoubleWrap();
            return;
        }
        if (intProp == -1) {
            addScriptRuntimeInvoke("toInt32", "(Ljava/lang/Object;)I");
            generateExpression(node2.getNext(), node);
            addScriptRuntimeInvoke("toInt32", "(Ljava/lang/Object;)I");
        } else {
            addScriptRuntimeInvoke("toInt32", "(D)I");
            generateExpression(node2.getNext(), node);
            addScriptRuntimeInvoke("toInt32", "(D)I");
        }
        if (i != 18) {
            if (i != 19) {
                switch (i) {
                    case 9:
                        this.cfw.r(128);
                        break;
                    case 10:
                        this.cfw.r(130);
                        break;
                    case 11:
                        this.cfw.r(126);
                        break;
                    default:
                        throw Codegen.badTree();
                }
            } else {
                this.cfw.r(122);
            }
        } else {
            this.cfw.r(120);
        }
        this.cfw.r(135);
        if (intProp == -1) {
            addDoubleWrap();
        }
    }

    private void visitDotQuery(Node node, Node node2) {
        updateLineNumber(node);
        generateExpression(node2, node);
        this.cfw.v(this.variableObjectLocal);
        addScriptRuntimeInvoke("enterDotQuery", "(Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
        this.cfw.w(this.variableObjectLocal);
        this.cfw.r(1);
        int q = this.cfw.q();
        this.cfw.q0(q);
        this.cfw.r(87);
        generateExpression(node2.getNext(), node);
        addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
        this.cfw.v(this.variableObjectLocal);
        addScriptRuntimeInvoke("updateDotQuery", "(ZLorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
        this.cfw.r(89);
        this.cfw.s(198, q);
        this.cfw.v(this.variableObjectLocal);
        addScriptRuntimeInvoke("leaveDotQuery", "(Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
        this.cfw.w(this.variableObjectLocal);
    }

    private void visitFunction(OptFunctionNode optFunctionNode, int i) {
        int index = this.codegen.getIndex(optFunctionNode.fnode);
        this.cfw.t(187, this.codegen.mainClassName);
        this.cfw.r(89);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.v(this.contextLocal);
        this.cfw.P(index);
        this.cfw.F(183, this.codegen.mainClassName, "<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V");
        if (i == 4) {
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.thisObjLocal);
            addOptRuntimeInvoke("bindThis", "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Function;");
        }
        if (i != 2 && i != 4) {
            this.cfw.P(i);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.contextLocal);
            addOptRuntimeInvoke("initFunction", "(Lorg/mozilla/javascript/NativeFunction;ILorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;)V");
        }
    }

    private void visitGetProp(Node node, Node node2) {
        generateExpression(node2, node);
        Node next = node2.getNext();
        generateExpression(next, node);
        if (node.getType() == 34) {
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addScriptRuntimeInvoke("getObjectPropNoWarn", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
        } else if (node2.getType() == 43 && next.getType() == 41) {
            this.cfw.v(this.contextLocal);
            addScriptRuntimeInvoke("getObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
        } else {
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addScriptRuntimeInvoke("getObjectProp", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
        }
    }

    private void visitGetVar(Node node) {
        if (!this.hasVarsInRegs) {
            Kit.codeBug();
        }
        int varIndex = this.fnCurrent.getVarIndex(node);
        short s = this.varRegisters[varIndex];
        if (varIsDirectCallParameter(varIndex)) {
            if (node.getIntProp(8, -1) != -1) {
                dcpLoadAsNumber(s);
            } else {
                dcpLoadAsObject(s);
            }
        } else if (this.fnCurrent.isNumberVar(varIndex)) {
            this.cfw.x(s);
        } else {
            this.cfw.v(s);
        }
    }

    private void visitGoto(Jump jump, int i, Node node) {
        Node node2 = jump.target;
        if (i != 6 && i != 7) {
            if (i == 136) {
                if (this.isGenerator) {
                    addGotoWithReturn(node2);
                    return;
                } else {
                    inlineFinally(node2);
                    return;
                }
            }
            addGoto(node2, Token.LAST_TOKEN);
        } else if (node != null) {
            int targetLabel = getTargetLabel(node2);
            int q = this.cfw.q();
            if (i == 6) {
                generateIfJump(node, jump, targetLabel, q);
            } else {
                generateIfJump(node, jump, q, targetLabel);
            }
            this.cfw.q0(q);
        } else {
            throw Codegen.badTree();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void visitIfJumpEqOp(org.mozilla.javascript.Node r18, org.mozilla.javascript.Node r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.optimizer.BodyCodegen.visitIfJumpEqOp(org.mozilla.javascript.Node, org.mozilla.javascript.Node, int, int):void");
    }

    private void visitIfJumpRelOp(Node node, Node node2, int i, int i2) {
        String str;
        String str2;
        if (i != -1 && i2 != -1) {
            int type = node.getType();
            Node next = node2.getNext();
            if (type != 53 && type != 52) {
                int intProp = node.getIntProp(8, -1);
                int nodeIsDirectCallParameter = nodeIsDirectCallParameter(node2);
                int nodeIsDirectCallParameter2 = nodeIsDirectCallParameter(next);
                if (intProp != -1) {
                    if (intProp != 2) {
                        generateExpression(node2, node);
                    } else if (nodeIsDirectCallParameter != -1) {
                        dcpLoadAsNumber(nodeIsDirectCallParameter);
                    } else {
                        generateExpression(node2, node);
                        addObjectToDouble();
                    }
                    if (intProp != 1) {
                        generateExpression(next, node);
                    } else if (nodeIsDirectCallParameter2 != -1) {
                        dcpLoadAsNumber(nodeIsDirectCallParameter2);
                    } else {
                        generateExpression(next, node);
                        addObjectToDouble();
                    }
                    genSimpleCompare(type, i, i2);
                    return;
                }
                if (nodeIsDirectCallParameter != -1 && nodeIsDirectCallParameter2 != -1) {
                    short n0 = this.cfw.n0();
                    int q = this.cfw.q();
                    this.cfw.v(nodeIsDirectCallParameter);
                    this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                    this.cfw.s(Token.YIELD_STAR, q);
                    this.cfw.x(nodeIsDirectCallParameter + 1);
                    dcpLoadAsNumber(nodeIsDirectCallParameter2);
                    genSimpleCompare(type, i, i2);
                    if (n0 == this.cfw.n0()) {
                        this.cfw.q0(q);
                        int q2 = this.cfw.q();
                        this.cfw.v(nodeIsDirectCallParameter2);
                        this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                        this.cfw.s(Token.YIELD_STAR, q2);
                        this.cfw.v(nodeIsDirectCallParameter);
                        addObjectToDouble();
                        this.cfw.x(nodeIsDirectCallParameter2 + 1);
                        genSimpleCompare(type, i, i2);
                        if (n0 == this.cfw.n0()) {
                            this.cfw.q0(q2);
                            this.cfw.v(nodeIsDirectCallParameter);
                            this.cfw.v(nodeIsDirectCallParameter2);
                        } else {
                            throw Codegen.badTree();
                        }
                    } else {
                        throw Codegen.badTree();
                    }
                } else {
                    generateExpression(node2, node);
                    generateExpression(next, node);
                }
                if (type == 17 || type == 16) {
                    this.cfw.r(95);
                }
                if (type != 14 && type != 16) {
                    str2 = "cmp_LE";
                } else {
                    str2 = "cmp_LT";
                }
                addScriptRuntimeInvoke(str2, "(Ljava/lang/Object;Ljava/lang/Object;)Z");
                this.cfw.s(Token.LET, i);
                this.cfw.s(Token.LAST_TOKEN, i2);
                return;
            }
            generateExpression(node2, node);
            generateExpression(next, node);
            this.cfw.v(this.contextLocal);
            if (type == 53) {
                str = "instanceOf";
            } else {
                str = "in";
            }
            addScriptRuntimeInvoke(str, "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Z");
            this.cfw.s(Token.LET, i);
            this.cfw.s(Token.LAST_TOKEN, i2);
            return;
        }
        throw Codegen.badTree();
    }

    private void visitIncDec(Node node) {
        boolean z;
        int existingIntProp = node.getExistingIntProp(13);
        Node firstChild = node.getFirstChild();
        int type = firstChild.getType();
        if (type != 33) {
            if (type != 34) {
                if (type != 36) {
                    if (type != 39) {
                        if (type != 55) {
                            if (type != 68) {
                                Codegen.badTree();
                                return;
                            }
                            generateExpression(firstChild.getFirstChild(), node);
                            this.cfw.v(this.contextLocal);
                            this.cfw.v(this.variableObjectLocal);
                            this.cfw.P(existingIntProp);
                            addScriptRuntimeInvoke("refIncrDecr", "(Lorg/mozilla/javascript/Ref;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;");
                            return;
                        }
                        if (!this.hasVarsInRegs) {
                            Kit.codeBug();
                        }
                        if ((existingIntProp & 2) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int varIndex = this.fnCurrent.getVarIndex(firstChild);
                        short s = this.varRegisters[varIndex];
                        if (this.fnCurrent.fnode.getParamAndVarConst()[varIndex]) {
                            if (node.getIntProp(8, -1) != -1) {
                                this.cfw.x(s + (varIsDirectCallParameter(varIndex) ? 1 : 0));
                                if (!z) {
                                    this.cfw.O(1.0d);
                                    if ((existingIntProp & 1) == 0) {
                                        this.cfw.r(99);
                                        return;
                                    } else {
                                        this.cfw.r(103);
                                        return;
                                    }
                                }
                                return;
                            }
                            if (varIsDirectCallParameter(varIndex)) {
                                dcpLoadAsObject(s);
                            } else {
                                this.cfw.v(s);
                            }
                            if (z) {
                                this.cfw.r(89);
                                addObjectToDouble();
                                this.cfw.r(88);
                                return;
                            }
                            addObjectToDouble();
                            this.cfw.O(1.0d);
                            if ((existingIntProp & 1) == 0) {
                                this.cfw.r(99);
                            } else {
                                this.cfw.r(103);
                            }
                            addDoubleWrap();
                            return;
                        } else if (node.getIntProp(8, -1) != -1) {
                            boolean varIsDirectCallParameter = varIsDirectCallParameter(varIndex);
                            ClassFileWriter classFileWriter = this.cfw;
                            int i = s + (varIsDirectCallParameter ? 1 : 0);
                            classFileWriter.x(i);
                            if (z) {
                                this.cfw.r(92);
                            }
                            this.cfw.O(1.0d);
                            if ((existingIntProp & 1) == 0) {
                                this.cfw.r(99);
                            } else {
                                this.cfw.r(103);
                            }
                            if (!z) {
                                this.cfw.r(92);
                            }
                            this.cfw.y(i);
                            return;
                        } else {
                            if (varIsDirectCallParameter(varIndex)) {
                                dcpLoadAsObject(s);
                            } else {
                                this.cfw.v(s);
                            }
                            addObjectToDouble();
                            if (z) {
                                this.cfw.r(92);
                            }
                            this.cfw.O(1.0d);
                            if ((existingIntProp & 1) == 0) {
                                this.cfw.r(99);
                            } else {
                                this.cfw.r(103);
                            }
                            addDoubleWrap();
                            if (!z) {
                                this.cfw.r(89);
                            }
                            this.cfw.w(s);
                            if (z) {
                                addDoubleWrap();
                                return;
                            }
                            return;
                        }
                    }
                    this.cfw.v(this.variableObjectLocal);
                    this.cfw.R(firstChild.getString());
                    this.cfw.v(this.contextLocal);
                    this.cfw.P(existingIntProp);
                    addScriptRuntimeInvoke("nameIncrDecr", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;I)Ljava/lang/Object;");
                    return;
                }
                Node firstChild2 = firstChild.getFirstChild();
                generateExpression(firstChild2, node);
                generateExpression(firstChild2.getNext(), node);
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                this.cfw.P(existingIntProp);
                if (firstChild2.getNext().getIntProp(8, -1) != -1) {
                    addOptRuntimeInvoke("elemIncrDecr", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;");
                    return;
                } else {
                    addScriptRuntimeInvoke("elemIncrDecr", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;");
                    return;
                }
            }
            throw Kit.codeBug();
        }
        Node firstChild3 = firstChild.getFirstChild();
        generateExpression(firstChild3, node);
        generateExpression(firstChild3.getNext(), node);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.P(existingIntProp);
        addScriptRuntimeInvoke("propIncrDecr", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;");
    }

    private void visitObjectLiteral(Node node, Node node2, boolean z) {
        Object[] objArr = (Object[]) node.getProp(12);
        int length = objArr.length;
        if (!z && ((length > 10 || this.cfw.k0() > 30000) && !this.hasVarsInRegs && !this.isGenerator && !this.inLocalBlock)) {
            if (this.literals == null) {
                this.literals = new LinkedList();
            }
            this.literals.add(node);
            this.cfw.v(this.funObjLocal);
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.thisObjLocal);
            this.cfw.v(this.argsLocal);
            this.cfw.F(182, this.codegen.mainClassName, this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + this.literals.size(), "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
            return;
        }
        if (this.isGenerator) {
            addLoadPropertyValues(node, node2, length);
            addLoadPropertyIds(objArr, length);
            this.cfw.r(95);
        } else {
            addLoadPropertyIds(objArr, length);
            addLoadPropertyValues(node, node2, length);
        }
        Node node3 = node2;
        for (int i = 0; i != length; i++) {
            int type = node3.getType();
            if (type != 152 && type != 153) {
                node3 = node3.getNext();
            } else {
                this.cfw.P(length);
                this.cfw.s(188, 10);
                for (int i2 = 0; i2 != length; i2++) {
                    this.cfw.r(89);
                    this.cfw.P(i2);
                    int type2 = node2.getType();
                    if (type2 == 152) {
                        this.cfw.r(2);
                    } else if (type2 == 153) {
                        this.cfw.r(4);
                    } else {
                        this.cfw.r(3);
                    }
                    this.cfw.r(79);
                    node2 = node2.getNext();
                }
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                addScriptRuntimeInvoke("newObjectLiteral", "([Ljava/lang/Object;[Ljava/lang/Object;[ILorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
            }
        }
        this.cfw.r(1);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        addScriptRuntimeInvoke("newObjectLiteral", "([Ljava/lang/Object;[Ljava/lang/Object;[ILorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
    }

    private void visitOptimizedCall(Node node, OptFunctionNode optFunctionNode, int i, Node node2) {
        short newWordLocal;
        String bodyMethodName;
        Node next = node2.getNext();
        String str = this.codegen.mainClassName;
        if (i == 30) {
            generateExpression(node2, node);
            newWordLocal = 0;
        } else {
            generateFunctionAndThisObj(node2, node);
            newWordLocal = getNewWordLocal();
            this.cfw.w(newWordLocal);
        }
        int q = this.cfw.q();
        int q2 = this.cfw.q();
        this.cfw.r(89);
        this.cfw.t(193, str);
        this.cfw.s(Token.SET, q2);
        this.cfw.t(PsExtractor.AUDIO_STREAM, str);
        this.cfw.r(89);
        this.cfw.u(Context.VERSION_1_8, str, "_id", "I");
        this.cfw.P(this.codegen.getIndex(optFunctionNode.fnode));
        this.cfw.s(160, q2);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        if (i == 30) {
            this.cfw.r(1);
        } else {
            this.cfw.v(newWordLocal);
        }
        for (Node node3 = next; node3 != null; node3 = node3.getNext()) {
            int nodeIsDirectCallParameter = nodeIsDirectCallParameter(node3);
            if (nodeIsDirectCallParameter >= 0) {
                this.cfw.v(nodeIsDirectCallParameter);
                this.cfw.x(nodeIsDirectCallParameter + 1);
            } else if (node3.getIntProp(8, -1) == 0) {
                this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                generateExpression(node3, node);
            } else {
                generateExpression(node3, node);
                this.cfw.O(0.0d);
            }
        }
        this.cfw.u(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
        ClassFileWriter classFileWriter = this.cfw;
        Codegen codegen = this.codegen;
        String str2 = codegen.mainClassName;
        if (i == 30) {
            bodyMethodName = codegen.getDirectCtorName(optFunctionNode.fnode);
        } else {
            bodyMethodName = codegen.getBodyMethodName(optFunctionNode.fnode);
        }
        classFileWriter.F(184, str2, bodyMethodName, this.codegen.getBodyMethodSignature(optFunctionNode.fnode));
        this.cfw.s(Token.LAST_TOKEN, q);
        this.cfw.q0(q2);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        if (i != 30) {
            this.cfw.v(newWordLocal);
            releaseWordLocal(newWordLocal);
        }
        generateCallArgArray(node, next, true);
        if (i == 30) {
            addScriptRuntimeInvoke("newObject", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
        } else {
            this.cfw.F(185, "org/mozilla/javascript/Callable", NotificationCompat.CATEGORY_CALL, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;");
        }
        this.cfw.q0(q);
    }

    private void visitSetConst(Node node, Node node2) {
        String string = node.getFirstChild().getString();
        while (node2 != null) {
            generateExpression(node2, node);
            node2 = node2.getNext();
        }
        this.cfw.v(this.contextLocal);
        this.cfw.R(string);
        addScriptRuntimeInvoke("setConst", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Ljava/lang/String;)Ljava/lang/Object;");
    }

    private void visitSetConstVar(Node node, Node node2, boolean z) {
        boolean z2;
        if (!this.hasVarsInRegs) {
            Kit.codeBug();
        }
        int varIndex = this.fnCurrent.getVarIndex(node);
        generateExpression(node2.getNext(), node);
        if (node.getIntProp(8, -1) != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        short s = this.varRegisters[varIndex];
        int q = this.cfw.q();
        int q2 = this.cfw.q();
        if (z2) {
            int i = s + 2;
            this.cfw.C(i);
            this.cfw.s(Token.LET, q2);
            short n0 = this.cfw.n0();
            this.cfw.P(1);
            this.cfw.D(i);
            this.cfw.y(s);
            if (z) {
                this.cfw.x(s);
                this.cfw.r0(q2, n0);
            } else {
                this.cfw.s(Token.LAST_TOKEN, q);
                this.cfw.r0(q2, n0);
                this.cfw.r(88);
            }
        } else {
            int i2 = s + 1;
            this.cfw.C(i2);
            this.cfw.s(Token.LET, q2);
            short n02 = this.cfw.n0();
            this.cfw.P(1);
            this.cfw.D(i2);
            this.cfw.w(s);
            if (z) {
                this.cfw.v(s);
                this.cfw.r0(q2, n02);
            } else {
                this.cfw.s(Token.LAST_TOKEN, q);
                this.cfw.r0(q2, n02);
                this.cfw.r(87);
            }
        }
        this.cfw.q0(q);
    }

    private void visitSetElem(int i, Node node, Node node2) {
        boolean z;
        generateExpression(node2, node);
        Node next = node2.getNext();
        if (i == 141) {
            this.cfw.r(89);
        }
        generateExpression(next, node);
        Node next2 = next.getNext();
        if (node.getIntProp(8, -1) != -1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 141) {
            if (z) {
                this.cfw.r(93);
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                addScriptRuntimeInvoke("getObjectIndex", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
            } else {
                this.cfw.r(90);
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                addScriptRuntimeInvoke("getObjectElem", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
            }
        }
        generateExpression(next2, node);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        if (z) {
            addScriptRuntimeInvoke("setObjectIndex", "(Ljava/lang/Object;DLjava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
        } else {
            addScriptRuntimeInvoke("setObjectElem", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
        }
    }

    private void visitSetName(Node node, Node node2) {
        String string = node.getFirstChild().getString();
        while (node2 != null) {
            generateExpression(node2, node);
            node2 = node2.getNext();
        }
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.R(string);
        addScriptRuntimeInvoke("setName", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/Object;");
    }

    private void visitSetProp(int i, Node node, Node node2) {
        generateExpression(node2, node);
        Node next = node2.getNext();
        if (i == 140) {
            this.cfw.r(89);
        }
        generateExpression(next, node);
        Node next2 = next.getNext();
        if (i == 140) {
            this.cfw.r(90);
            if (node2.getType() == 43 && next.getType() == 41) {
                this.cfw.v(this.contextLocal);
                addScriptRuntimeInvoke("getObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            } else {
                this.cfw.v(this.contextLocal);
                this.cfw.v(this.variableObjectLocal);
                addScriptRuntimeInvoke("getObjectProp", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
            }
        }
        generateExpression(next2, node);
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        addScriptRuntimeInvoke("setObjectProp", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
    }

    private void visitSetVar(Node node, Node node2, boolean z) {
        boolean z2;
        if (!this.hasVarsInRegs) {
            Kit.codeBug();
        }
        int varIndex = this.fnCurrent.getVarIndex(node);
        generateExpression(node2.getNext(), node);
        if (node.getIntProp(8, -1) != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        short s = this.varRegisters[varIndex];
        if (this.fnCurrent.fnode.getParamAndVarConst()[varIndex]) {
            if (!z) {
                if (z2) {
                    this.cfw.r(88);
                } else {
                    this.cfw.r(87);
                }
            }
        } else if (varIsDirectCallParameter(varIndex)) {
            if (z2) {
                if (z) {
                    this.cfw.r(92);
                }
                this.cfw.v(s);
                this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                int q = this.cfw.q();
                int q2 = this.cfw.q();
                this.cfw.s(Token.ARROW, q);
                short n0 = this.cfw.n0();
                addDoubleWrap();
                this.cfw.w(s);
                this.cfw.s(Token.LAST_TOKEN, q2);
                this.cfw.r0(q, n0);
                this.cfw.y(s + 1);
                this.cfw.q0(q2);
                return;
            }
            if (z) {
                this.cfw.r(89);
            }
            this.cfw.w(s);
        } else {
            boolean isNumberVar = this.fnCurrent.isNumberVar(varIndex);
            if (z2) {
                if (isNumberVar) {
                    this.cfw.y(s);
                    if (z) {
                        this.cfw.x(s);
                        return;
                    }
                    return;
                }
                if (z) {
                    this.cfw.r(92);
                }
                addDoubleWrap();
                this.cfw.w(s);
                return;
            }
            if (isNumberVar) {
                Kit.codeBug();
            }
            this.cfw.w(s);
            if (z) {
                this.cfw.v(s);
            }
        }
    }

    private void visitSpecialCall(Node node, int i, int i2, Node node2) {
        String str;
        String str2;
        this.cfw.v(this.contextLocal);
        if (i == 30) {
            generateExpression(node2, node);
        } else {
            generateFunctionAndThisObj(node2, node);
        }
        generateCallArgArray(node, node2.getNext(), false);
        if (i == 30) {
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.thisObjLocal);
            this.cfw.P(i2);
            str = "newObjectSpecial";
            str2 = "(Lorg/mozilla/javascript/Context;Ljava/lang/Object;[Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;";
        } else {
            this.cfw.v(this.variableObjectLocal);
            this.cfw.v(this.thisObjLocal);
            this.cfw.P(i2);
            String sourceName = this.scriptOrFn.getSourceName();
            ClassFileWriter classFileWriter = this.cfw;
            if (sourceName == null) {
                sourceName = "";
            }
            classFileWriter.R(sourceName);
            this.cfw.P(this.itsLineNumber);
            str = "callSpecial";
            str2 = "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;ILjava/lang/String;I)Ljava/lang/Object;";
        }
        addOptRuntimeInvoke(str, str2);
    }

    private void visitStandardCall(Node node, Node node2) {
        String str;
        String str2;
        if (node.getType() == 38) {
            Node next = node2.getNext();
            int type = node2.getType();
            if (next == null) {
                if (type == 39) {
                    this.cfw.R(node2.getString());
                    str = "callName0";
                    str2 = "(Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                } else if (type == 33) {
                    Node firstChild = node2.getFirstChild();
                    generateExpression(firstChild, node);
                    this.cfw.R(firstChild.getNext().getString());
                    str = "callProp0";
                    str2 = "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                } else if (type != 34) {
                    generateFunctionAndThisObj(node2, node);
                    str = "call0";
                    str2 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                } else {
                    throw Kit.codeBug();
                }
            } else if (type == 39) {
                String string = node2.getString();
                generateCallArgArray(node, next, false);
                this.cfw.R(string);
                str = "callName";
                str2 = "([Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
            } else {
                int i = 0;
                for (Node node3 = next; node3 != null; node3 = node3.getNext()) {
                    i++;
                }
                generateFunctionAndThisObj(node2, node);
                if (i == 1) {
                    generateExpression(next, node);
                    str = "call1";
                    str2 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                } else if (i == 2) {
                    generateExpression(next, node);
                    generateExpression(next.getNext(), node);
                    str = "call2";
                    str2 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                } else {
                    generateCallArgArray(node, next, false);
                    str = "callN";
                    str2 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
                }
            }
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            addOptRuntimeInvoke(str, str2);
            return;
        }
        throw Codegen.badTree();
    }

    private void visitStandardNew(Node node, Node node2) {
        if (node.getType() == 30) {
            Node next = node2.getNext();
            generateExpression(node2, node);
            this.cfw.v(this.contextLocal);
            this.cfw.v(this.variableObjectLocal);
            generateCallArgArray(node, next, false);
            addScriptRuntimeInvoke("newObject", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;");
            return;
        }
        throw Codegen.badTree();
    }

    private void visitStrictSetName(Node node, Node node2) {
        String string = node.getFirstChild().getString();
        while (node2 != null) {
            generateExpression(node2, node);
            node2 = node2.getNext();
        }
        this.cfw.v(this.contextLocal);
        this.cfw.v(this.variableObjectLocal);
        this.cfw.R(string);
        addScriptRuntimeInvoke("strictSetName", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/Object;");
    }

    private void visitSwitch(Jump jump, Node node) {
        generateExpression(node, jump);
        short newWordLocal = getNewWordLocal();
        this.cfw.w(newWordLocal);
        for (Jump jump2 = (Jump) node.getNext(); jump2 != null; jump2 = (Jump) jump2.getNext()) {
            if (jump2.getType() == 116) {
                generateExpression(jump2.getFirstChild(), jump2);
                this.cfw.v(newWordLocal);
                addScriptRuntimeInvoke("shallowEq", "(Ljava/lang/Object;Ljava/lang/Object;)Z");
                addGoto(jump2.target, Token.LET);
            } else {
                throw Codegen.badTree();
            }
        }
        releaseWordLocal(newWordLocal);
    }

    private void visitTryCatchFinally(Jump jump, Node node) {
        int i;
        int i2;
        short newWordLocal = getNewWordLocal();
        this.cfw.v(this.variableObjectLocal);
        this.cfw.w(newWordLocal);
        int q = this.cfw.q();
        this.cfw.r0(q, (short) 0);
        Node node2 = jump.target;
        Node node3 = jump.getFinally();
        int[] iArr = new int[5];
        this.exceptionManager.pushExceptionInfo(jump);
        if (node2 != null) {
            iArr[0] = this.cfw.q();
            iArr[1] = this.cfw.q();
            iArr[2] = this.cfw.q();
            Context currentContext = Context.getCurrentContext();
            if (currentContext != null && currentContext.hasFeature(13)) {
                iArr[3] = this.cfw.q();
            }
        }
        if (node3 != null) {
            iArr[4] = this.cfw.q();
        }
        this.exceptionManager.setHandlers(iArr, q);
        if (this.isGenerator && node3 != null) {
            FinallyReturnPoint finallyReturnPoint = new FinallyReturnPoint();
            if (this.finallys == null) {
                this.finallys = new HashMap();
            }
            this.finallys.put(node3, finallyReturnPoint);
            this.finallys.put(node3.getNext(), finallyReturnPoint);
        }
        for (Node node4 = node; node4 != null; node4 = node4.getNext()) {
            if (node4 == node2) {
                int targetLabel = getTargetLabel(node2);
                this.exceptionManager.removeHandler(0, targetLabel);
                this.exceptionManager.removeHandler(1, targetLabel);
                this.exceptionManager.removeHandler(2, targetLabel);
                this.exceptionManager.removeHandler(3, targetLabel);
            }
            generateStatement(node4);
        }
        int q2 = this.cfw.q();
        this.cfw.s(Token.LAST_TOKEN, q2);
        int localBlockRegister = getLocalBlockRegister(jump);
        if (node2 != null) {
            int labelId = node2.labelId();
            i = localBlockRegister;
            i2 = q2;
            generateCatchBlock(0, newWordLocal, labelId, localBlockRegister, iArr[0]);
            generateCatchBlock(1, newWordLocal, labelId, localBlockRegister, iArr[1]);
            generateCatchBlock(2, newWordLocal, labelId, localBlockRegister, iArr[2]);
            Context currentContext2 = Context.getCurrentContext();
            if (currentContext2 != null && currentContext2.hasFeature(13)) {
                generateCatchBlock(3, newWordLocal, labelId, i, iArr[3]);
            }
        } else {
            i = localBlockRegister;
            i2 = q2;
        }
        if (node3 != null) {
            int q3 = this.cfw.q();
            int q4 = this.cfw.q();
            this.cfw.p0(q3);
            if (!this.isGenerator) {
                this.cfw.q0(iArr[4]);
            }
            int i3 = i;
            this.cfw.w(i3);
            this.cfw.v(newWordLocal);
            this.cfw.w(this.variableObjectLocal);
            int labelId2 = node3.labelId();
            if (this.isGenerator) {
                addGotoWithReturn(node3);
            } else {
                inlineFinally(node3, iArr[4], q4);
            }
            this.cfw.v(i3);
            if (this.isGenerator) {
                this.cfw.t(PsExtractor.AUDIO_STREAM, "java/lang/Throwable");
            }
            this.cfw.r(191);
            this.cfw.q0(q4);
            if (this.isGenerator) {
                this.cfw.z(q, labelId2, q3, null);
            }
        }
        releaseWordLocal(newWordLocal);
        this.cfw.q0(i2);
        if (!this.isGenerator) {
            this.exceptionManager.popExceptionInfo();
        }
    }

    private void visitTypeofname(Node node) {
        int indexForNameNode;
        if (this.hasVarsInRegs && (indexForNameNode = this.fnCurrent.fnode.getIndexForNameNode(node)) >= 0) {
            if (this.fnCurrent.isNumberVar(indexForNameNode)) {
                this.cfw.R(AttributeType.NUMBER);
                return;
            } else if (varIsDirectCallParameter(indexForNameNode)) {
                short s = this.varRegisters[indexForNameNode];
                this.cfw.v(s);
                this.cfw.u(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                int q = this.cfw.q();
                this.cfw.s(Token.ARROW, q);
                short n0 = this.cfw.n0();
                this.cfw.v(s);
                addScriptRuntimeInvoke("typeof", "(Ljava/lang/Object;)Ljava/lang/String;");
                int q2 = this.cfw.q();
                this.cfw.s(Token.LAST_TOKEN, q2);
                this.cfw.r0(q, n0);
                this.cfw.R(AttributeType.NUMBER);
                this.cfw.q0(q2);
                return;
            } else {
                this.cfw.v(this.varRegisters[indexForNameNode]);
                addScriptRuntimeInvoke("typeof", "(Ljava/lang/Object;)Ljava/lang/String;");
                return;
            }
        }
        this.cfw.v(this.variableObjectLocal);
        this.cfw.R(node.getString());
        addScriptRuntimeInvoke("typeofName", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/String;");
    }

    public void generateBodyCode() {
        Node node;
        this.isGenerator = Codegen.isGenerator(this.scriptOrFn);
        initBodyGeneration();
        if (this.isGenerator) {
            ClassFileWriter classFileWriter = this.cfw;
            classFileWriter.E0(this.codegen.getBodyMethodName(this.scriptOrFn) + "_gen", "(" + this.codegen.mainClassSignature + "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/Object;", (short) 10);
        } else {
            this.cfw.E0(this.codegen.getBodyMethodName(this.scriptOrFn), this.codegen.getBodyMethodSignature(this.scriptOrFn), (short) 10);
        }
        generatePrologue();
        if (this.fnCurrent != null) {
            node = this.scriptOrFn.getLastChild();
        } else {
            node = this.scriptOrFn;
        }
        generateStatement(node);
        generateEpilogue();
        this.cfw.F0((short) (this.localsMax + 1));
        if (this.isGenerator) {
            generateGenerator();
        }
        if (this.literals != null) {
            for (int i = 0; i < this.literals.size(); i++) {
                Node node2 = this.literals.get(i);
                int type = node2.getType();
                if (type != 66) {
                    if (type != 67) {
                        Kit.codeBug(Token.typeToName(type));
                    } else {
                        generateObjectLiteralFactory(node2, i + 1);
                    }
                } else {
                    generateArrayLiteralFactory(node2, i + 1);
                }
            }
        }
    }

    private short getNewWordLocal() {
        return getNewWordIntern(1);
    }

    private void addInstructionCount(int i) {
        this.cfw.v(this.contextLocal);
        this.cfw.P(i);
        addScriptRuntimeInvoke("addInstructionCount", "(Lorg/mozilla/javascript/Context;I)V");
    }

    private void inlineFinally(Node node) {
        int q = this.cfw.q();
        int q2 = this.cfw.q();
        this.cfw.q0(q);
        inlineFinally(node, q, q2);
        this.cfw.q0(q2);
    }
}
