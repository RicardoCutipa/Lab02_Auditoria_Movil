package org.mozilla.javascript;

import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.ArrayComprehension;
import org.mozilla.javascript.ast.ArrayLiteral;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.BreakStatement;
import org.mozilla.javascript.ast.CatchClause;
import org.mozilla.javascript.ast.Comment;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.EmptyStatement;
import org.mozilla.javascript.ast.ErrorNode;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
import org.mozilla.javascript.ast.IdeErrorReporter;
import org.mozilla.javascript.ast.IfStatement;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.KeywordLiteral;
import org.mozilla.javascript.ast.Label;
import org.mozilla.javascript.ast.LabeledStatement;
import org.mozilla.javascript.ast.LetNode;
import org.mozilla.javascript.ast.Loop;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.NewExpression;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.ObjectLiteral;
import org.mozilla.javascript.ast.ObjectProperty;
import org.mozilla.javascript.ast.ParenthesizedExpression;
import org.mozilla.javascript.ast.PropertyGet;
import org.mozilla.javascript.ast.RegExpLiteral;
import org.mozilla.javascript.ast.ReturnStatement;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.StringLiteral;
import org.mozilla.javascript.ast.SwitchCase;
import org.mozilla.javascript.ast.SwitchStatement;
import org.mozilla.javascript.ast.ThrowStatement;
import org.mozilla.javascript.ast.TryStatement;
import org.mozilla.javascript.ast.UnaryExpression;
import org.mozilla.javascript.ast.VariableDeclaration;
import org.mozilla.javascript.ast.VariableInitializer;
import org.mozilla.javascript.ast.WhileLoop;
import org.mozilla.javascript.ast.WithStatement;
import org.mozilla.javascript.ast.XmlDotQuery;
import org.mozilla.javascript.ast.XmlElemRef;
import org.mozilla.javascript.ast.XmlExpression;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.Yield;
/* loaded from: classes5.dex */
public class Parser {
    public static final int ARGC_LIMIT = 65536;
    static final int CLEAR_TI_MASK = 65535;
    private static final int GET_ENTRY = 2;
    private static final int METHOD_ENTRY = 8;
    private static final int PROP_ENTRY = 1;
    private static final int SET_ENTRY = 4;
    static final int TI_AFTER_EOL = 65536;
    static final int TI_CHECK_LABEL = 131072;
    boolean calledByCompileFunction;
    CompilerEnvirons compilerEnv;
    private int currentFlaggedToken;
    private Comment currentJsDocComment;
    private LabeledStatement currentLabel;
    Scope currentScope;
    ScriptNode currentScriptOrFn;
    private int currentToken;
    private boolean defaultUseStrictDirective;
    private int endFlags;
    private IdeErrorReporter errorCollector;
    private ErrorReporter errorReporter;
    private boolean inDestructuringAssignment;
    private boolean inForInit;
    protected boolean inUseStrictDirective;
    private Map<String, LabeledStatement> labelSet;
    private List<Jump> loopAndSwitchSet;
    private List<Loop> loopSet;
    protected int nestingOfFunction;
    private boolean parseFinished;
    private int prevNameTokenLineno;
    private int prevNameTokenStart;
    private String prevNameTokenString;
    private List<Comment> scannedComments;
    private char[] sourceChars;
    private String sourceURI;
    private int syntaxErrorCount;
    private TokenStream ts;

    /* loaded from: classes5.dex */
    public static class ConditionData {
        AstNode condition;
        int lp;
        int rp;

        private ConditionData() {
            this.lp = -1;
            this.rp = -1;
        }
    }

    /* loaded from: classes5.dex */
    public static class ParserException extends RuntimeException {
        private static final long serialVersionUID = 5882582646773765630L;

        private ParserException() {
        }
    }

    /* loaded from: classes5.dex */
    public class PerFunctionVariables {
        private Scope savedCurrentScope;
        private ScriptNode savedCurrentScriptOrFn;
        private int savedEndFlags;
        private boolean savedInForInit;
        private Map<String, LabeledStatement> savedLabelSet;
        private List<Jump> savedLoopAndSwitchSet;
        private List<Loop> savedLoopSet;

        public PerFunctionVariables(FunctionNode functionNode) {
            this.savedCurrentScriptOrFn = Parser.this.currentScriptOrFn;
            Parser.this.currentScriptOrFn = functionNode;
            this.savedCurrentScope = Parser.this.currentScope;
            Parser.this.currentScope = functionNode;
            this.savedLabelSet = Parser.this.labelSet;
            Parser.this.labelSet = null;
            this.savedLoopSet = Parser.this.loopSet;
            Parser.this.loopSet = null;
            this.savedLoopAndSwitchSet = Parser.this.loopAndSwitchSet;
            Parser.this.loopAndSwitchSet = null;
            this.savedEndFlags = Parser.this.endFlags;
            Parser.this.endFlags = 0;
            this.savedInForInit = Parser.this.inForInit;
            Parser.this.inForInit = false;
        }

        public void restore() {
            Parser parser = Parser.this;
            parser.currentScriptOrFn = this.savedCurrentScriptOrFn;
            parser.currentScope = this.savedCurrentScope;
            parser.labelSet = this.savedLabelSet;
            Parser.this.loopSet = this.savedLoopSet;
            Parser.this.loopAndSwitchSet = this.savedLoopAndSwitchSet;
            Parser.this.endFlags = this.savedEndFlags;
            Parser.this.inForInit = this.savedInForInit;
        }
    }

    public Parser() {
        this(new CompilerEnvirons());
    }

    private AstNode addExpr() throws IOException {
        AstNode mulExpr = mulExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 21 && peekToken != 22) {
                return mulExpr;
            }
            consumeToken();
            mulExpr = new InfixExpression(peekToken, mulExpr, mulExpr(), i);
        }
    }

    private AstNode andExpr() throws IOException {
        AstNode bitOrExpr = bitOrExpr();
        if (matchToken(106, true)) {
            return new InfixExpression(106, bitOrExpr, andExpr(), this.ts.tokenBeg);
        }
        return bitOrExpr;
    }

    /* JADX WARN: Finally extract failed */
    private List<AstNode> argumentList() throws IOException {
        if (matchToken(89, true)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = this.inForInit;
        this.inForInit = false;
        do {
            try {
                if (peekToken() == 89) {
                    break;
                }
                if (peekToken() == 73) {
                    reportError("msg.yield.parenthesized");
                }
                AstNode assignExpr = assignExpr();
                if (peekToken() == 120) {
                    try {
                        arrayList.add(generatorExpression(assignExpr, 0, true));
                    } catch (IOException unused) {
                    }
                } else {
                    arrayList.add(assignExpr);
                }
            } catch (Throwable th) {
                this.inForInit = z;
                throw th;
            }
        } while (matchToken(90, true));
        this.inForInit = z;
        mustMatchToken(89, "msg.no.paren.arg", true);
        return arrayList;
    }

    private AstNode arrayComprehension(AstNode astNode, int i) throws IOException {
        int i2;
        ConditionData conditionData;
        ArrayList arrayList = new ArrayList();
        while (peekToken() == 120) {
            arrayList.add(arrayComprehensionLoop());
        }
        if (peekToken() == 113) {
            consumeToken();
            i2 = this.ts.tokenBeg - i;
            conditionData = condition();
        } else {
            i2 = -1;
            conditionData = null;
        }
        mustMatchToken(85, "msg.no.bracket.arg", true);
        ArrayComprehension arrayComprehension = new ArrayComprehension(i, this.ts.tokenEnd - i);
        arrayComprehension.setResult(astNode);
        arrayComprehension.setLoops(arrayList);
        if (conditionData != null) {
            arrayComprehension.setIfPosition(i2);
            arrayComprehension.setFilter(conditionData.condition);
            arrayComprehension.setFilterLp(conditionData.lp - i);
            arrayComprehension.setFilterRp(conditionData.rp - i);
        }
        return arrayComprehension;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:16:0x003e, B:18:0x0046, B:20:0x004d, B:26:0x005b, B:29:0x0071, B:31:0x0077, B:32:0x0082, B:44:0x00b1, B:45:0x00b8, B:47:0x00c6, B:49:0x00cd, B:53:0x00e5, B:37:0x008e, B:39:0x0095, B:42:0x00a5, B:43:0x00aa, B:27:0x0062, B:28:0x006a, B:14:0x003a), top: B:58:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:16:0x003e, B:18:0x0046, B:20:0x004d, B:26:0x005b, B:29:0x0071, B:31:0x0077, B:32:0x0082, B:44:0x00b1, B:45:0x00b8, B:47:0x00c6, B:49:0x00cd, B:53:0x00e5, B:37:0x008e, B:39:0x0095, B:42:0x00a5, B:43:0x00aa, B:27:0x0062, B:28:0x006a, B:14:0x003a), top: B:58:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:16:0x003e, B:18:0x0046, B:20:0x004d, B:26:0x005b, B:29:0x0071, B:31:0x0077, B:32:0x0082, B:44:0x00b1, B:45:0x00b8, B:47:0x00c6, B:49:0x00cd, B:53:0x00e5, B:37:0x008e, B:39:0x0095, B:42:0x00a5, B:43:0x00aa, B:27:0x0062, B:28:0x006a, B:14:0x003a), top: B:58:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:16:0x003e, B:18:0x0046, B:20:0x004d, B:26:0x005b, B:29:0x0071, B:31:0x0077, B:32:0x0082, B:44:0x00b1, B:45:0x00b8, B:47:0x00c6, B:49:0x00cd, B:53:0x00e5, B:37:0x008e, B:39:0x0095, B:42:0x00a5, B:43:0x00aa, B:27:0x0062, B:28:0x006a, B:14:0x003a), top: B:58:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:16:0x003e, B:18:0x0046, B:20:0x004d, B:26:0x005b, B:29:0x0071, B:31:0x0077, B:32:0x0082, B:44:0x00b1, B:45:0x00b8, B:47:0x00c6, B:49:0x00cd, B:53:0x00e5, B:37:0x008e, B:39:0x0095, B:42:0x00a5, B:43:0x00aa, B:27:0x0062, B:28:0x006a, B:14:0x003a), top: B:58:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.ArrayComprehensionLoop arrayComprehensionLoop() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.arrayComprehensionLoop():org.mozilla.javascript.ast.ArrayComprehensionLoop");
    }

    private AstNode arrayLiteral() throws IOException {
        int peekToken;
        if (this.currentToken != 84) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int i2 = tokenStream.tokenEnd;
        ArrayList<AstNode> arrayList = new ArrayList();
        ArrayLiteral arrayLiteral = new ArrayLiteral(i);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int i5 = -1;
            while (true) {
                peekToken = peekToken();
                if (peekToken == 90) {
                    consumeToken();
                    i5 = this.ts.tokenEnd;
                    if (i3 == 0) {
                        i3 = 1;
                    } else {
                        arrayList.add(new EmptyExpression(this.ts.tokenBeg, 1));
                        i4++;
                    }
                } else if (peekToken != 162) {
                    break;
                } else {
                    consumeToken();
                }
            }
            if (peekToken == 85) {
                consumeToken();
                i2 = this.ts.tokenEnd;
                arrayLiteral.setDestructuringLength(arrayList.size() + i3);
                arrayLiteral.setSkipCount(i4);
                if (i5 != -1) {
                    warnTrailingComma(i, arrayList, i5);
                }
            } else if (peekToken == 120 && i3 == 0 && arrayList.size() == 1) {
                return arrayComprehension((AstNode) arrayList.get(0), i);
            } else {
                if (peekToken == 0) {
                    reportError("msg.no.bracket.arg");
                    break;
                }
                if (i3 == 0) {
                    reportError("msg.no.bracket.arg");
                }
                arrayList.add(assignExpr());
                i3 = 0;
            }
        }
        for (AstNode astNode : arrayList) {
            arrayLiteral.addElement(astNode);
        }
        arrayLiteral.setLength(i2 - i);
        return arrayLiteral;
    }

    private AstNode arrowFunction(AstNode astNode) throws IOException {
        int i;
        int i2 = this.ts.lineno;
        if (astNode != null) {
            i = astNode.getPosition();
        } else {
            i = -1;
        }
        FunctionNode functionNode = new FunctionNode(i);
        functionNode.setFunctionType(4);
        functionNode.setJsDocNode(getAndResetJsDoc());
        Map<String, Node> hashMap = new HashMap<>();
        Set<String> hashSet = new HashSet<>();
        PerFunctionVariables perFunctionVariables = new PerFunctionVariables(functionNode);
        try {
            if (astNode instanceof ParenthesizedExpression) {
                functionNode.setParens(0, astNode.getLength());
                AstNode expression = ((ParenthesizedExpression) astNode).getExpression();
                if (!(expression instanceof EmptyExpression)) {
                    arrowFunctionParams(functionNode, expression, hashMap, hashSet);
                }
            } else {
                arrowFunctionParams(functionNode, astNode, hashMap, hashSet);
            }
            if (!hashMap.isEmpty()) {
                Node node = new Node(90);
                for (Map.Entry<String, Node> entry : hashMap.entrySet()) {
                    node.addChildToBack(createDestructuringAssignment(123, entry.getValue(), createName(entry.getKey())));
                }
                functionNode.putProp(23, node);
            }
            functionNode.setBody(parseFunctionBody(4, functionNode));
            functionNode.setEncodedSourceBounds(i, this.ts.tokenEnd);
            functionNode.setLength(this.ts.tokenEnd - i);
            perFunctionVariables.restore();
            if (functionNode.isGenerator()) {
                reportError("msg.arrowfunction.generator");
                return makeErrorNode();
            }
            functionNode.setSourceName(this.sourceURI);
            functionNode.setBaseLineno(i2);
            functionNode.setEndLineno(this.ts.lineno);
            return functionNode;
        } catch (Throwable th) {
            perFunctionVariables.restore();
            throw th;
        }
    }

    private void arrowFunctionParams(FunctionNode functionNode, AstNode astNode, Map<String, Node> map, Set<String> set) {
        if (!(astNode instanceof ArrayLiteral) && !(astNode instanceof ObjectLiteral)) {
            if ((astNode instanceof InfixExpression) && astNode.getType() == 90) {
                InfixExpression infixExpression = (InfixExpression) astNode;
                arrowFunctionParams(functionNode, infixExpression.getLeft(), map, set);
                arrowFunctionParams(functionNode, infixExpression.getRight(), map, set);
                return;
            } else if (astNode instanceof Name) {
                functionNode.addParam(astNode);
                String identifier = ((Name) astNode).getIdentifier();
                defineSymbol(88, identifier);
                if (this.inUseStrictDirective) {
                    if ("eval".equals(identifier) || "arguments".equals(identifier)) {
                        reportError("msg.bad.id.strict", identifier);
                    }
                    if (set.contains(identifier)) {
                        addError("msg.dup.param.strict", identifier);
                    }
                    set.add(identifier);
                    return;
                }
                return;
            } else {
                reportError("msg.no.parm", astNode.getPosition(), astNode.getLength());
                functionNode.addParam(makeErrorNode());
                return;
            }
        }
        markDestructuring(astNode);
        functionNode.addParam(astNode);
        String nextTempName = this.currentScriptOrFn.getNextTempName();
        defineSymbol(88, nextTempName, false);
        map.put(nextTempName, astNode);
    }

    private AstNode assignExpr() throws IOException {
        int peekToken = peekToken();
        boolean z = true;
        if (peekToken == 73) {
            return returnOrYield(peekToken, true);
        }
        AstNode condExpr = condExpr();
        int peekTokenOrEOL = peekTokenOrEOL();
        if (peekTokenOrEOL == 1) {
            peekTokenOrEOL = peekToken();
        } else {
            z = false;
        }
        if (91 <= peekTokenOrEOL && peekTokenOrEOL <= 102) {
            if (this.inDestructuringAssignment) {
                reportError("msg.destruct.default.vals");
            }
            consumeToken();
            Comment andResetJsDoc = getAndResetJsDoc();
            markDestructuring(condExpr);
            Assignment assignment = new Assignment(peekTokenOrEOL, condExpr, assignExpr(), this.ts.tokenBeg);
            if (andResetJsDoc != null) {
                assignment.setJsDocNode(andResetJsDoc);
            }
            return assignment;
        } else if (peekTokenOrEOL == 83) {
            if (this.currentJsDocComment != null) {
                condExpr.setJsDocNode(getAndResetJsDoc());
                return condExpr;
            }
            return condExpr;
        } else if (!z && peekTokenOrEOL == 165) {
            consumeToken();
            return arrowFunction(condExpr);
        } else {
            return condExpr;
        }
    }

    private AstNode attributeAccess() throws IOException {
        int nextToken = nextToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        if (nextToken != 23) {
            if (nextToken != 39) {
                if (nextToken != 84) {
                    reportError("msg.no.name.after.xmlAttr");
                    return makeErrorNode();
                }
                return xmlElemRef(i, null, -1);
            }
            return propertyName(i, 0);
        }
        saveNameTokenData(i, "*", tokenStream.lineno);
        return propertyName(i, 0);
    }

    private void autoInsertSemicolon(AstNode astNode) throws IOException {
        int peekFlaggedToken = peekFlaggedToken();
        int position = astNode.getPosition();
        int i = CLEAR_TI_MASK & peekFlaggedToken;
        if (i != -1 && i != 0) {
            if (i != 83) {
                if (i != 87) {
                    if ((peekFlaggedToken & 65536) == 0) {
                        reportError("msg.no.semi.stmt");
                        return;
                    } else {
                        warnMissingSemi(position, nodeEnd(astNode));
                        return;
                    }
                }
            } else {
                consumeToken();
                astNode.setLength(this.ts.tokenEnd - position);
                return;
            }
        }
        warnMissingSemi(position, Math.max(position + 1, nodeEnd(astNode)));
    }

    private AstNode bitAndExpr() throws IOException {
        AstNode eqExpr = eqExpr();
        while (matchToken(11, true)) {
            eqExpr = new InfixExpression(11, eqExpr, eqExpr(), this.ts.tokenBeg);
        }
        return eqExpr;
    }

    private AstNode bitOrExpr() throws IOException {
        AstNode bitXorExpr = bitXorExpr();
        while (matchToken(9, true)) {
            bitXorExpr = new InfixExpression(9, bitXorExpr, bitXorExpr(), this.ts.tokenBeg);
        }
        return bitXorExpr;
    }

    private AstNode bitXorExpr() throws IOException {
        AstNode bitAndExpr = bitAndExpr();
        while (matchToken(10, true)) {
            bitAndExpr = new InfixExpression(10, bitAndExpr, bitAndExpr(), this.ts.tokenBeg);
        }
        return bitAndExpr;
    }

    private AstNode block() throws IOException {
        if (this.currentToken != 86) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        Scope scope = new Scope(i);
        scope.setLineno(this.ts.lineno);
        pushScope(scope);
        try {
            statements(scope);
            mustMatchToken(87, "msg.no.brace.block", true);
            scope.setLength(this.ts.tokenEnd - i);
            return scope;
        } finally {
            popScope();
        }
    }

    private BreakStatement breakStatement() throws IOException {
        int i;
        Name name;
        List<Jump> list;
        if (this.currentToken != 121) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.tokenEnd;
        Jump jump = null;
        if (peekTokenOrEOL() == 39) {
            name = createNameNode();
            i = getNodeEnd(name);
        } else {
            i = i4;
            name = null;
        }
        LabeledStatement matchJumpLabelName = matchJumpLabelName();
        if (matchJumpLabelName != null) {
            jump = matchJumpLabelName.getFirstLabel();
        }
        if (jump == null && name == null) {
            List<Jump> list2 = this.loopAndSwitchSet;
            if (list2 != null && list2.size() != 0) {
                jump = this.loopAndSwitchSet.get(list.size() - 1);
            } else {
                reportError("msg.bad.break", i3, i - i3);
            }
        }
        BreakStatement breakStatement = new BreakStatement(i3, i - i3);
        breakStatement.setBreakLabel(name);
        if (jump != null) {
            breakStatement.setBreakTarget(jump);
        }
        breakStatement.setLineno(i2);
        return breakStatement;
    }

    private void checkBadIncDec(UnaryExpression unaryExpression) {
        String str;
        int type = removeParens(unaryExpression.getOperand()).getType();
        if (type != 39 && type != 33 && type != 36 && type != 68 && type != 38) {
            if (unaryExpression.getType() == 107) {
                str = "msg.bad.incr";
            } else {
                str = "msg.bad.decr";
            }
            reportError(str);
        }
    }

    private void checkCallRequiresActivation(AstNode astNode) {
        if ((astNode.getType() == 39 && "eval".equals(((Name) astNode).getIdentifier())) || (astNode.getType() == 33 && "eval".equals(((PropertyGet) astNode).getProperty().getIdentifier()))) {
            setRequiresActivation();
        }
    }

    private RuntimeException codeBug() throws RuntimeException {
        throw Kit.codeBug("ts.cursor=" + this.ts.cursor + ", ts.tokenBeg=" + this.ts.tokenBeg + ", currentToken=" + this.currentToken);
    }

    private AstNode condExpr() throws IOException {
        int i;
        AstNode orExpr = orExpr();
        if (matchToken(103, true)) {
            TokenStream tokenStream = this.ts;
            int i2 = tokenStream.lineno;
            int i3 = tokenStream.tokenBeg;
            boolean z = this.inForInit;
            this.inForInit = false;
            try {
                AstNode assignExpr = assignExpr();
                this.inForInit = z;
                if (mustMatchToken(104, "msg.no.colon.cond", true)) {
                    i = this.ts.tokenBeg;
                } else {
                    i = -1;
                }
                AstNode assignExpr2 = assignExpr();
                int position = orExpr.getPosition();
                ConditionalExpression conditionalExpression = new ConditionalExpression(position, getNodeEnd(assignExpr2) - position);
                conditionalExpression.setLineno(i2);
                conditionalExpression.setTestExpression(orExpr);
                conditionalExpression.setTrueExpression(assignExpr);
                conditionalExpression.setFalseExpression(assignExpr2);
                conditionalExpression.setQuestionMarkPosition(i3 - position);
                conditionalExpression.setColonPosition(i - position);
                return conditionalExpression;
            } catch (Throwable th) {
                this.inForInit = z;
                throw th;
            }
        }
        return orExpr;
    }

    private ConditionData condition() throws IOException {
        ConditionData conditionData = new ConditionData();
        if (mustMatchToken(88, "msg.no.paren.cond", true)) {
            conditionData.lp = this.ts.tokenBeg;
        }
        conditionData.condition = expr();
        if (mustMatchToken(89, "msg.no.paren.after.cond", true)) {
            conditionData.rp = this.ts.tokenBeg;
        }
        AstNode astNode = conditionData.condition;
        if (astNode instanceof Assignment) {
            addStrictWarning("msg.equal.as.assign", "", astNode.getPosition(), conditionData.condition.getLength());
        }
        return conditionData;
    }

    private void consumeToken() {
        this.currentFlaggedToken = 0;
    }

    private ContinueStatement continueStatement() throws IOException {
        int i;
        Name name;
        List<Loop> list;
        if (this.currentToken != 122) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.tokenEnd;
        Loop loop = null;
        if (peekTokenOrEOL() == 39) {
            name = createNameNode();
            i = getNodeEnd(name);
        } else {
            i = i4;
            name = null;
        }
        LabeledStatement matchJumpLabelName = matchJumpLabelName();
        if (matchJumpLabelName == null && name == null) {
            List<Loop> list2 = this.loopSet;
            if (list2 != null && list2.size() != 0) {
                loop = this.loopSet.get(list.size() - 1);
            } else {
                reportError("msg.continue.outside");
            }
        } else {
            if (matchJumpLabelName == null || !(matchJumpLabelName.getStatement() instanceof Loop)) {
                reportError("msg.continue.nonloop", i3, i - i3);
            }
            if (matchJumpLabelName != null) {
                loop = (Loop) matchJumpLabelName.getStatement();
            }
        }
        ContinueStatement continueStatement = new ContinueStatement(i3, i - i3);
        if (loop != null) {
            continueStatement.setTarget(loop);
        }
        continueStatement.setLabel(name);
        continueStatement.setLineno(i2);
        return continueStatement;
    }

    private Name createNameNode() {
        return createNameNode(false, 39);
    }

    private StringLiteral createStringLiteral() {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        StringLiteral stringLiteral = new StringLiteral(i, tokenStream.tokenEnd - i);
        stringLiteral.setLineno(this.ts.lineno);
        stringLiteral.setValue(this.ts.getString());
        stringLiteral.setQuoteCharacter(this.ts.getQuoteChar());
        return stringLiteral;
    }

    private AstNode defaultXmlNamespace() throws IOException {
        if (this.currentToken != 117) {
            codeBug();
        }
        consumeToken();
        mustHaveXML();
        setRequiresActivation();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        if (!matchToken(39, true) || !"xml".equals(this.ts.getString())) {
            reportError("msg.bad.namespace");
        }
        if (!matchToken(39, true) || !"namespace".equals(this.ts.getString())) {
            reportError("msg.bad.namespace");
        }
        if (!matchToken(91, true)) {
            reportError("msg.bad.namespace");
        }
        AstNode expr = expr();
        UnaryExpression unaryExpression = new UnaryExpression(i2, getNodeEnd(expr) - i2);
        unaryExpression.setOperator(75);
        unaryExpression.setOperand(expr);
        unaryExpression.setLineno(i);
        return new ExpressionStatement((AstNode) unaryExpression, true);
    }

    private AstNode destructuringPrimaryExpr() throws IOException, ParserException {
        try {
            this.inDestructuringAssignment = true;
            return primaryExpr();
        } finally {
            this.inDestructuringAssignment = false;
        }
    }

    private DoLoop doLoop() throws IOException {
        if (this.currentToken != 119) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        DoLoop doLoop = new DoLoop(i);
        doLoop.setLineno(this.ts.lineno);
        enterLoop(doLoop);
        try {
            AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(doLoop);
            mustMatchToken(118, "msg.no.while.do", true);
            doLoop.setWhilePosition(this.ts.tokenBeg - i);
            ConditionData condition = condition();
            doLoop.setCondition(condition.condition);
            doLoop.setParens(condition.lp - i, condition.rp - i);
            int nodeEnd = getNodeEnd(nextStatementAfterInlineComments);
            doLoop.setBody(nextStatementAfterInlineComments);
            exitLoop();
            if (matchToken(83, true)) {
                nodeEnd = this.ts.tokenEnd;
            }
            doLoop.setLength(nodeEnd - i);
            return doLoop;
        } catch (Throwable th) {
            exitLoop();
            throw th;
        }
    }

    private void enterLoop(Loop loop) {
        if (this.loopSet == null) {
            this.loopSet = new ArrayList();
        }
        this.loopSet.add(loop);
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList();
        }
        this.loopAndSwitchSet.add(loop);
        pushScope(loop);
        LabeledStatement labeledStatement = this.currentLabel;
        if (labeledStatement != null) {
            labeledStatement.setStatement(loop);
            this.currentLabel.getFirstLabel().setLoop(loop);
            loop.setRelative(-this.currentLabel.getPosition());
        }
    }

    private void enterSwitch(SwitchStatement switchStatement) {
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList();
        }
        this.loopAndSwitchSet.add(switchStatement);
    }

    private AstNode eqExpr() throws IOException {
        AstNode relExpr = relExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 12 && peekToken != 13 && peekToken != 46 && peekToken != 47) {
                return relExpr;
            }
            consumeToken();
            if (this.compilerEnv.getLanguageVersion() == 120) {
                if (peekToken == 12) {
                    peekToken = 46;
                } else if (peekToken == 13) {
                    peekToken = 47;
                }
            }
            relExpr = new InfixExpression(peekToken, relExpr, relExpr(), i);
        }
    }

    private void exitLoop() {
        List<Loop> list = this.loopSet;
        Loop remove = list.remove(list.size() - 1);
        List<Jump> list2 = this.loopAndSwitchSet;
        list2.remove(list2.size() - 1);
        if (remove.getParent() != null) {
            remove.setRelative(remove.getParent().getPosition());
        }
        popScope();
    }

    private void exitSwitch() {
        List<Jump> list = this.loopAndSwitchSet;
        list.remove(list.size() - 1);
    }

    private AstNode expr() throws IOException {
        AstNode assignExpr = assignExpr();
        int position = assignExpr.getPosition();
        while (matchToken(90, true)) {
            int i = this.ts.tokenBeg;
            if (this.compilerEnv.isStrictMode() && !assignExpr.hasSideEffects()) {
                addStrictWarning("msg.no.side.effects", "", position, nodeEnd(assignExpr) - position);
            }
            if (peekToken() == 73) {
                reportError("msg.yield.parenthesized");
            }
            assignExpr = new InfixExpression(90, assignExpr, assignExpr(), i);
        }
        return assignExpr;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:16:0x0045, B:18:0x004d, B:20:0x0054, B:22:0x0067, B:39:0x00e8, B:41:0x00f0, B:46:0x00fc, B:56:0x0142, B:58:0x015c, B:47:0x010b, B:49:0x0114, B:51:0x0121, B:54:0x012a, B:55:0x012f, B:23:0x0076, B:25:0x0080, B:27:0x0086, B:29:0x0094, B:30:0x00a1, B:32:0x00ae, B:34:0x00c3, B:36:0x00d2, B:38:0x00e3, B:33:0x00bf, B:14:0x0040, B:57:0x014d), top: B:71:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:16:0x0045, B:18:0x004d, B:20:0x0054, B:22:0x0067, B:39:0x00e8, B:41:0x00f0, B:46:0x00fc, B:56:0x0142, B:58:0x015c, B:47:0x010b, B:49:0x0114, B:51:0x0121, B:54:0x012a, B:55:0x012f, B:23:0x0076, B:25:0x0080, B:27:0x0086, B:29:0x0094, B:30:0x00a1, B:32:0x00ae, B:34:0x00c3, B:36:0x00d2, B:38:0x00e3, B:33:0x00bf, B:14:0x0040, B:57:0x014d), top: B:71:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:16:0x0045, B:18:0x004d, B:20:0x0054, B:22:0x0067, B:39:0x00e8, B:41:0x00f0, B:46:0x00fc, B:56:0x0142, B:58:0x015c, B:47:0x010b, B:49:0x0114, B:51:0x0121, B:54:0x012a, B:55:0x012f, B:23:0x0076, B:25:0x0080, B:27:0x0086, B:29:0x0094, B:30:0x00a1, B:32:0x00ae, B:34:0x00c3, B:36:0x00d2, B:38:0x00e3, B:33:0x00bf, B:14:0x0040, B:57:0x014d), top: B:71:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:16:0x0045, B:18:0x004d, B:20:0x0054, B:22:0x0067, B:39:0x00e8, B:41:0x00f0, B:46:0x00fc, B:56:0x0142, B:58:0x015c, B:47:0x010b, B:49:0x0114, B:51:0x0121, B:54:0x012a, B:55:0x012f, B:23:0x0076, B:25:0x0080, B:27:0x0086, B:29:0x0094, B:30:0x00a1, B:32:0x00ae, B:34:0x00c3, B:36:0x00d2, B:38:0x00e3, B:33:0x00bf, B:14:0x0040, B:57:0x014d), top: B:71:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.Loop forLoop() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.forLoop():org.mozilla.javascript.ast.Loop");
    }

    private AstNode forLoopInit(int i) throws IOException {
        AstNode variables;
        try {
            this.inForInit = true;
            if (i == 83) {
                variables = new EmptyExpression(this.ts.tokenBeg, 1);
                variables.setLineno(this.ts.lineno);
            } else {
                if (i != 123 && i != 154) {
                    variables = expr();
                    markDestructuring(variables);
                }
                consumeToken();
                variables = variables(i, this.ts.tokenBeg, false);
            }
            this.inForInit = false;
            return variables;
        } catch (Throwable th) {
            this.inForInit = false;
            throw th;
        }
    }

    private FunctionNode function(int i) throws IOException {
        return function(i, false);
    }

    private AstNode generatorExpression(AstNode astNode, int i) throws IOException {
        return generatorExpression(astNode, i, false);
    }

    private GeneratorExpressionLoop generatorExpressionLoop() throws IOException {
        int i;
        AstNode createNameNode;
        int i2;
        if (nextToken() != 120) {
            codeBug();
        }
        int i3 = this.ts.tokenBeg;
        GeneratorExpressionLoop generatorExpressionLoop = new GeneratorExpressionLoop(i3);
        pushScope(generatorExpressionLoop);
        try {
            int i4 = -1;
            if (mustMatchToken(88, "msg.no.paren.for", true)) {
                i = this.ts.tokenBeg - i3;
            } else {
                i = -1;
            }
            int peekToken = peekToken();
            if (peekToken != 39) {
                if (peekToken != 84 && peekToken != 86) {
                    reportError("msg.bad.var");
                    createNameNode = null;
                } else {
                    createNameNode = destructuringPrimaryExpr();
                    markDestructuring(createNameNode);
                }
            } else {
                consumeToken();
                createNameNode = createNameNode();
            }
            if (createNameNode.getType() == 39) {
                defineSymbol(Token.LET, this.ts.getString(), true);
            }
            if (mustMatchToken(52, "msg.in.after.for.name", true)) {
                i2 = this.ts.tokenBeg - i3;
            } else {
                i2 = -1;
            }
            AstNode expr = expr();
            if (mustMatchToken(89, "msg.no.paren.for.ctrl", true)) {
                i4 = this.ts.tokenBeg - i3;
            }
            generatorExpressionLoop.setLength(this.ts.tokenEnd - i3);
            generatorExpressionLoop.setIterator(createNameNode);
            generatorExpressionLoop.setIteratedObject(expr);
            generatorExpressionLoop.setInPosition(i2);
            generatorExpressionLoop.setParens(i, i4);
            popScope();
            return generatorExpressionLoop;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    private Comment getAndResetJsDoc() {
        Comment comment = this.currentJsDocComment;
        this.currentJsDocComment = null;
        return comment;
    }

    private static String getDirective(AstNode astNode) {
        if (astNode instanceof ExpressionStatement) {
            AstNode expression = ((ExpressionStatement) astNode).getExpression();
            if (expression instanceof StringLiteral) {
                return ((StringLiteral) expression).getValue();
            }
            return null;
        }
        return null;
    }

    private AstNode getNextStatementAfterInlineComments(AstNode astNode) throws IOException {
        AstNode statement = statement();
        if (162 == statement.getType()) {
            AstNode statement2 = statement();
            if (astNode != null) {
                astNode.setInlineComment(statement);
            } else {
                statement2.setInlineComment(statement);
            }
            return statement2;
        }
        return statement;
    }

    private static int getNodeEnd(AstNode astNode) {
        return astNode.getPosition() + astNode.getLength();
    }

    private IfStatement ifStatement() throws IOException {
        int i;
        AstNode astNode;
        AstNode astNode2;
        if (this.currentToken != 113) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        int i3 = tokenStream.lineno;
        IfStatement ifStatement = new IfStatement(i2);
        ConditionData condition = condition();
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(ifStatement);
        if (matchToken(114, true)) {
            if (peekToken() == 162) {
                List<Comment> list = this.scannedComments;
                ifStatement.setElseKeyWordInlineComment(list.get(list.size() - 1));
                consumeToken();
            }
            i = this.ts.tokenBeg - i2;
            astNode = statement();
        } else {
            i = -1;
            astNode = null;
        }
        if (astNode != null) {
            astNode2 = astNode;
        } else {
            astNode2 = nextStatementAfterInlineComments;
        }
        ifStatement.setLength(getNodeEnd(astNode2) - i2);
        ifStatement.setCondition(condition.condition);
        ifStatement.setParens(condition.lp - i2, condition.rp - i2);
        ifStatement.setThenPart(nextStatementAfterInlineComments);
        ifStatement.setElsePart(astNode);
        ifStatement.setElsePosition(i);
        ifStatement.setLineno(i3);
        return ifStatement;
    }

    private AstNode let(boolean z, int i) throws IOException {
        LetNode letNode = new LetNode(i);
        letNode.setLineno(this.ts.lineno);
        if (mustMatchToken(88, "msg.no.paren.after.let", true)) {
            letNode.setLp(this.ts.tokenBeg - i);
        }
        pushScope(letNode);
        try {
            letNode.setVariables(variables(Token.LET, this.ts.tokenBeg, z));
            if (mustMatchToken(89, "msg.no.paren.let", true)) {
                letNode.setRp(this.ts.tokenBeg - i);
            }
            if (z && peekToken() == 86) {
                consumeToken();
                int i2 = this.ts.tokenBeg;
                AstNode statements = statements();
                mustMatchToken(87, "msg.no.curly.let", true);
                statements.setLength(this.ts.tokenEnd - i2);
                letNode.setLength(this.ts.tokenEnd - i);
                letNode.setBody(statements);
                letNode.setType(Token.LET);
            } else {
                AstNode expr = expr();
                letNode.setLength(getNodeEnd(expr) - i);
                letNode.setBody(expr);
                if (z) {
                    ExpressionStatement expressionStatement = new ExpressionStatement(letNode, !insideFunction());
                    expressionStatement.setLineno(letNode.getLineno());
                    popScope();
                    return expressionStatement;
                }
            }
            popScope();
            return letNode;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    private AstNode letStatement() throws IOException {
        AstNode variables;
        if (this.currentToken != 154) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        if (peekToken() == 88) {
            variables = let(true, i2);
        } else {
            variables = variables(Token.LET, i2, true);
        }
        variables.setLineno(i);
        return variables;
    }

    private int lineBeginningFor(int i) {
        char[] cArr = this.sourceChars;
        if (cArr == null) {
            return -1;
        }
        if (i <= 0) {
            return 0;
        }
        if (i >= cArr.length) {
            i = cArr.length - 1;
        }
        while (true) {
            int i2 = i - 1;
            if (i2 < 0) {
                return 0;
            }
            if (ScriptRuntime.isJSLineTerminator(cArr[i2])) {
                return i;
            }
            i = i2;
        }
    }

    private ErrorNode makeErrorNode() {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        ErrorNode errorNode = new ErrorNode(i, tokenStream.tokenEnd - i);
        errorNode.setLineno(this.ts.lineno);
        return errorNode;
    }

    private LabeledStatement matchJumpLabelName() throws IOException {
        LabeledStatement labeledStatement = null;
        if (peekTokenOrEOL() == 39) {
            consumeToken();
            Map<String, LabeledStatement> map = this.labelSet;
            if (map != null) {
                labeledStatement = map.get(this.ts.getString());
            }
            if (labeledStatement == null) {
                reportError("msg.undef.label");
            }
        }
        return labeledStatement;
    }

    private boolean matchToken(int i, boolean z) throws IOException {
        int peekToken = peekToken();
        while (peekToken == 162 && z) {
            consumeToken();
            peekToken = peekToken();
        }
        if (peekToken != i) {
            return false;
        }
        consumeToken();
        return true;
    }

    private AstNode memberExpr(boolean z) throws IOException {
        AstNode astNode;
        int peekToken = peekToken();
        int i = this.ts.lineno;
        if (peekToken != 30) {
            astNode = primaryExpr();
        } else {
            consumeToken();
            int i2 = this.ts.tokenBeg;
            NewExpression newExpression = new NewExpression(i2);
            AstNode memberExpr = memberExpr(false);
            int nodeEnd = getNodeEnd(memberExpr);
            newExpression.setTarget(memberExpr);
            if (matchToken(88, true)) {
                int i3 = this.ts.tokenBeg;
                List<AstNode> argumentList = argumentList();
                if (argumentList != null && argumentList.size() > 65536) {
                    reportError("msg.too.many.constructor.args");
                }
                TokenStream tokenStream = this.ts;
                int i4 = tokenStream.tokenBeg;
                int i5 = tokenStream.tokenEnd;
                if (argumentList != null) {
                    newExpression.setArguments(argumentList);
                }
                newExpression.setParens(i3 - i2, i4 - i2);
                nodeEnd = i5;
            }
            if (matchToken(86, true)) {
                ObjectLiteral objectLiteral = objectLiteral();
                nodeEnd = getNodeEnd(objectLiteral);
                newExpression.setInitializer(objectLiteral);
            }
            newExpression.setLength(nodeEnd - i2);
            astNode = newExpression;
        }
        astNode.setLineno(i);
        return memberExprTail(z, astNode);
    }

    private AstNode memberExprTail(boolean z, AstNode astNode) throws IOException {
        AstNode astNode2;
        if (astNode == null) {
            codeBug();
        }
        int position = astNode.getPosition();
        while (true) {
            int peekToken = peekToken();
            int i = -1;
            if (peekToken != 84) {
                if (peekToken != 88) {
                    if (peekToken != 109 && peekToken != 144) {
                        if (peekToken != 147) {
                            if (peekToken != 162) {
                                break;
                            }
                            int i2 = this.currentFlaggedToken;
                            peekUntilNonComment(peekToken);
                            int i3 = this.currentFlaggedToken;
                            if ((i3 & 65536) != 0) {
                                i2 = i3;
                            }
                            this.currentFlaggedToken = i2;
                        } else {
                            consumeToken();
                            TokenStream tokenStream = this.ts;
                            int i4 = tokenStream.tokenBeg;
                            int i5 = tokenStream.lineno;
                            mustHaveXML();
                            setRequiresActivation();
                            AstNode expr = expr();
                            int nodeEnd = getNodeEnd(expr);
                            if (mustMatchToken(89, "msg.no.paren", true)) {
                                TokenStream tokenStream2 = this.ts;
                                i = tokenStream2.tokenBeg;
                                nodeEnd = tokenStream2.tokenEnd;
                            }
                            XmlDotQuery xmlDotQuery = new XmlDotQuery(position, nodeEnd - position);
                            xmlDotQuery.setLeft(astNode);
                            xmlDotQuery.setRight(expr);
                            xmlDotQuery.setOperatorPosition(i4);
                            xmlDotQuery.setRp(i - position);
                            xmlDotQuery.setLineno(i5);
                            astNode2 = xmlDotQuery;
                        }
                    } else {
                        int i6 = this.ts.lineno;
                        astNode = propertyAccess(peekToken, astNode);
                        astNode.setLineno(i6);
                    }
                } else if (!z) {
                    break;
                } else {
                    int i7 = this.ts.lineno;
                    consumeToken();
                    checkCallRequiresActivation(astNode);
                    FunctionCall functionCall = new FunctionCall(position);
                    functionCall.setTarget(astNode);
                    functionCall.setLineno(i7);
                    functionCall.setLp(this.ts.tokenBeg - position);
                    List<AstNode> argumentList = argumentList();
                    if (argumentList != null && argumentList.size() > 65536) {
                        reportError("msg.too.many.function.args");
                    }
                    functionCall.setArguments(argumentList);
                    functionCall.setRp(this.ts.tokenBeg - position);
                    functionCall.setLength(this.ts.tokenEnd - position);
                    astNode = functionCall;
                }
            } else {
                consumeToken();
                TokenStream tokenStream3 = this.ts;
                int i8 = tokenStream3.tokenBeg;
                int i9 = tokenStream3.lineno;
                AstNode expr2 = expr();
                int nodeEnd2 = getNodeEnd(expr2);
                if (mustMatchToken(85, "msg.no.bracket.index", true)) {
                    TokenStream tokenStream4 = this.ts;
                    i = tokenStream4.tokenBeg;
                    nodeEnd2 = tokenStream4.tokenEnd;
                }
                ElementGet elementGet = new ElementGet(position, nodeEnd2 - position);
                elementGet.setTarget(astNode);
                elementGet.setElement(expr2);
                elementGet.setParens(i8, i);
                elementGet.setLineno(i9);
                astNode2 = elementGet;
            }
            astNode = astNode2;
        }
        return astNode;
    }

    private ObjectProperty methodDefinition(int i, AstNode astNode, int i2) throws IOException {
        FunctionNode function = function(2);
        Name functionName = function.getFunctionName();
        if (functionName != null && functionName.length() != 0) {
            reportError("msg.bad.prop");
        }
        ObjectProperty objectProperty = new ObjectProperty(i);
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 == 8) {
                    objectProperty.setIsNormalMethod();
                    function.setFunctionIsNormalMethod();
                }
            } else {
                objectProperty.setIsSetterMethod();
                function.setFunctionIsSetterMethod();
            }
        } else {
            objectProperty.setIsGetterMethod();
            function.setFunctionIsGetterMethod();
        }
        int nodeEnd = getNodeEnd(function);
        objectProperty.setLeft(astNode);
        objectProperty.setRight(function);
        objectProperty.setLength(nodeEnd - i);
        return objectProperty;
    }

    private AstNode mulExpr() throws IOException {
        AstNode unaryExpr = unaryExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            switch (peekToken) {
                case 23:
                case 24:
                case 25:
                    consumeToken();
                    unaryExpr = new InfixExpression(peekToken, unaryExpr, unaryExpr(), i);
                default:
                    return unaryExpr;
            }
        }
    }

    private void mustHaveXML() {
        if (!this.compilerEnv.isXmlAvailable()) {
            reportError("msg.XML.not.available");
        }
    }

    private boolean mustMatchToken(int i, String str, boolean z) throws IOException {
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        return mustMatchToken(i, str, i2, tokenStream.tokenEnd - i2, z);
    }

    private AstNode name(int i, int i2) throws IOException {
        String string = this.ts.getString();
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.lineno;
        if ((i & 131072) != 0 && peekToken() == 104) {
            Label label = new Label(i3, this.ts.tokenEnd - i3);
            label.setName(string);
            label.setLineno(this.ts.lineno);
            return label;
        }
        saveNameTokenData(i3, string, i4);
        if (this.compilerEnv.isXmlAvailable()) {
            return propertyName(-1, 0);
        }
        return createNameNode(true, 39);
    }

    private AstNode nameOrLabel() throws IOException {
        AstNode astNode;
        int nodeEnd;
        List<Comment> list;
        List<Comment> list2;
        if (this.currentToken == 39) {
            int i = this.ts.tokenBeg;
            this.currentFlaggedToken |= 131072;
            AstNode expr = expr();
            if (expr.getType() != 131) {
                ExpressionStatement expressionStatement = new ExpressionStatement(expr, !insideFunction());
                expressionStatement.lineno = expr.lineno;
                return expressionStatement;
            }
            LabeledStatement labeledStatement = new LabeledStatement(i);
            recordLabel((Label) expr, labeledStatement);
            labeledStatement.setLineno(this.ts.lineno);
            while (true) {
                if (peekToken() == 39) {
                    this.currentFlaggedToken |= 131072;
                    AstNode expr2 = expr();
                    if (expr2.getType() != 131) {
                        astNode = new ExpressionStatement(expr2, !insideFunction());
                        autoInsertSemicolon(astNode);
                        break;
                    }
                    recordLabel((Label) expr2, labeledStatement);
                } else {
                    astNode = null;
                    break;
                }
            }
            try {
                this.currentLabel = labeledStatement;
                if (astNode == null) {
                    astNode = statementHelper();
                    if (peekToken() == 162) {
                        if (astNode.getLineno() == this.scannedComments.get(list.size() - 1).getLineno()) {
                            astNode.setInlineComment(this.scannedComments.get(list2.size() - 1));
                            consumeToken();
                        }
                    }
                }
                if (astNode.getParent() == null) {
                    nodeEnd = getNodeEnd(astNode) - i;
                } else {
                    nodeEnd = getNodeEnd(astNode);
                }
                labeledStatement.setLength(nodeEnd);
                labeledStatement.setStatement(astNode);
                return labeledStatement;
            } finally {
                this.currentLabel = null;
                for (Label next : labeledStatement.getLabels()) {
                    this.labelSet.remove(next.getName());
                }
            }
        }
        throw codeBug();
    }

    private int nextToken() throws IOException {
        int peekToken = peekToken();
        consumeToken();
        return peekToken;
    }

    private static int nodeEnd(AstNode astNode) {
        return astNode.getPosition() + astNode.getLength();
    }

    private static final boolean nowAllSet(int i, int i2, int i3) {
        return (i & i3) != i3 && (i2 & i3) == i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d6, code lost:
        if (r10 != 8) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0114 A[LOOP:0: B:7:0x0024->B:76:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b A[EDGE_INSN: B:82:0x011b->B:77:0x011b ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.ObjectLiteral objectLiteral() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.objectLiteral():org.mozilla.javascript.ast.ObjectLiteral");
    }

    private AstNode objliteralProperty() throws IOException {
        switch (peekToken()) {
            case 39:
                return createNameNode();
            case 40:
                TokenStream tokenStream = this.ts;
                return new NumberLiteral(tokenStream.tokenBeg, tokenStream.getString(), this.ts.getNumber());
            case 41:
                return createStringLiteral();
            default:
                if (this.compilerEnv.isReservedKeywordAsIdentifier() && TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective)) {
                    return createNameNode();
                }
                return null;
        }
    }

    private AstNode orExpr() throws IOException {
        AstNode andExpr = andExpr();
        if (matchToken(105, true)) {
            return new InfixExpression(105, andExpr, orExpr(), this.ts.tokenBeg);
        }
        return andExpr;
    }

    private AstNode parenExpr() throws IOException {
        AstNode expr;
        boolean z = this.inForInit;
        this.inForInit = false;
        try {
            Comment andResetJsDoc = getAndResetJsDoc();
            TokenStream tokenStream = this.ts;
            int i = tokenStream.lineno;
            int i2 = tokenStream.tokenBeg;
            if (peekToken() == 89) {
                expr = new EmptyExpression(i2);
            } else {
                expr = expr();
            }
            if (peekToken() == 120) {
                AstNode generatorExpression = generatorExpression(expr, i2);
                this.inForInit = z;
                return generatorExpression;
            }
            mustMatchToken(89, "msg.no.paren", true);
            if (expr.getType() == 129 && peekToken() != 165) {
                reportError("msg.syntax");
                ErrorNode makeErrorNode = makeErrorNode();
                this.inForInit = z;
                return makeErrorNode;
            }
            ParenthesizedExpression parenthesizedExpression = new ParenthesizedExpression(i2, this.ts.tokenEnd - i2, expr);
            parenthesizedExpression.setLineno(i);
            if (andResetJsDoc == null) {
                andResetJsDoc = getAndResetJsDoc();
            }
            if (andResetJsDoc != null) {
                parenthesizedExpression.setJsDocNode(andResetJsDoc);
            }
            this.inForInit = z;
            return parenthesizedExpression;
        } catch (Throwable th) {
            this.inForInit = z;
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(10:7|(1:9)(1:63)|10|11|(3:13|(1:15)|16)(2:26|(2:27|(3:31|(2:33|(2:35|(1:50)(2:37|(2:39|40)(2:42|(2:44|(2:46|47)(1:48))(1:49))))(2:51|52))(2:53|54)|41)(3:57|56|55)))|17|18|(1:22)|23|24)(1:6))|64|(0)(0)|10|11|(0)(0)|17|18|(2:20|22)|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
        r10.nestingOfFunction--;
        r10.inUseStrictDirective = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cb, code lost:
        throw r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: all -> 0x0065, ParserException -> 0x00bc, TRY_ENTER, TryCatch #2 {ParserException -> 0x00bc, all -> 0x0065, blocks: (B:15:0x0042, B:17:0x005f, B:20:0x0067, B:22:0x006c, B:30:0x007f, B:32:0x0085, B:35:0x008d, B:37:0x0095, B:39:0x009c, B:42:0x00b8, B:40:0x00a0, B:41:0x00b1), top: B:55:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.AstNode parseFunctionBody(int r11, org.mozilla.javascript.ast.FunctionNode r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.parseFunctionBody(int, org.mozilla.javascript.ast.FunctionNode):org.mozilla.javascript.ast.AstNode");
    }

    private void parseFunctionParams(FunctionNode functionNode) throws IOException {
        if (matchToken(89, true)) {
            functionNode.setRp(this.ts.tokenBeg - functionNode.getPosition());
            return;
        }
        HashSet hashSet = new HashSet();
        HashMap hashMap = null;
        do {
            int peekToken = peekToken();
            if (peekToken != 84 && peekToken != 86) {
                if (mustMatchToken(39, "msg.no.parm", true)) {
                    AstNode createNameNode = createNameNode();
                    Comment andResetJsDoc = getAndResetJsDoc();
                    if (andResetJsDoc != null) {
                        createNameNode.setJsDocNode(andResetJsDoc);
                    }
                    functionNode.addParam(createNameNode);
                    String string = this.ts.getString();
                    defineSymbol(88, string);
                    if (this.inUseStrictDirective) {
                        if ("eval".equals(string) || "arguments".equals(string)) {
                            reportError("msg.bad.id.strict", string);
                        }
                        if (hashSet.contains(string)) {
                            addError("msg.dup.param.strict", string);
                        }
                        hashSet.add(string);
                    }
                } else {
                    functionNode.addParam(makeErrorNode());
                }
            } else {
                AstNode destructuringPrimaryExpr = destructuringPrimaryExpr();
                markDestructuring(destructuringPrimaryExpr);
                functionNode.addParam(destructuringPrimaryExpr);
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                String nextTempName = this.currentScriptOrFn.getNextTempName();
                defineSymbol(88, nextTempName, false);
                hashMap.put(nextTempName, destructuringPrimaryExpr);
            }
        } while (matchToken(90, true));
        if (hashMap != null) {
            Node node = new Node(90);
            for (Map.Entry entry : hashMap.entrySet()) {
                node.addChildToBack(createDestructuringAssignment(123, (Node) entry.getValue(), createName((String) entry.getKey())));
            }
            functionNode.putProp(23, node);
        }
        if (mustMatchToken(89, "msg.no.paren.after.parms", true)) {
            functionNode.setRp(this.ts.tokenBeg - functionNode.getPosition());
        }
    }

    private int peekFlaggedToken() throws IOException {
        peekToken();
        return this.currentFlaggedToken;
    }

    private int peekToken() throws IOException {
        if (this.currentFlaggedToken != 0) {
            return this.currentToken;
        }
        int lineno = this.ts.getLineno();
        int token = this.ts.getToken();
        int i = 0;
        boolean z = false;
        while (true) {
            if (token != 1 && token != 162) {
                break;
            } else if (token == 1) {
                lineno++;
                token = this.ts.getToken();
                z = true;
            } else if (this.compilerEnv.isRecordingComments()) {
                recordComment(lineno, this.ts.getAndResetCurrentComment());
                break;
            } else {
                token = this.ts.getToken();
            }
        }
        this.currentToken = token;
        if (z) {
            i = 65536;
        }
        this.currentFlaggedToken = token | i;
        return token;
    }

    private int peekTokenOrEOL() throws IOException {
        int peekToken = peekToken();
        if ((this.currentFlaggedToken & 65536) != 0) {
            return 1;
        }
        return peekToken;
    }

    private int peekUntilNonComment(int i) throws IOException {
        while (i == 162) {
            consumeToken();
            i = peekToken();
        }
        return i;
    }

    private ObjectProperty plainProperty(AstNode astNode, int i) throws IOException {
        int peekToken = peekToken();
        if ((peekToken == 90 || peekToken == 87) && i == 39 && this.compilerEnv.getLanguageVersion() >= 180) {
            if (!this.inDestructuringAssignment) {
                reportError("msg.bad.object.init");
            }
            Name name = new Name(astNode.getPosition(), astNode.getString());
            ObjectProperty objectProperty = new ObjectProperty();
            objectProperty.putProp(26, Boolean.TRUE);
            objectProperty.setLeftAndRight(astNode, name);
            return objectProperty;
        }
        mustMatchToken(104, "msg.no.colon.prop", true);
        ObjectProperty objectProperty2 = new ObjectProperty();
        objectProperty2.setOperatorPosition(this.ts.tokenBeg);
        objectProperty2.setLeftAndRight(astNode, assignExpr());
        return objectProperty2;
    }

    private AstNode primaryExpr() throws IOException {
        int peekFlaggedToken = peekFlaggedToken();
        int i = CLEAR_TI_MASK & peekFlaggedToken;
        if (i != -1) {
            if (i != 0) {
                if (i != 24) {
                    if (i != 84) {
                        if (i != 86) {
                            if (i != 88) {
                                if (i != 101) {
                                    if (i != 110) {
                                        if (i != 128) {
                                            if (i != 148) {
                                                if (i != 154) {
                                                    switch (i) {
                                                        case 39:
                                                            consumeToken();
                                                            return name(peekFlaggedToken, i);
                                                        case 40:
                                                            consumeToken();
                                                            String string = this.ts.getString();
                                                            if (this.inUseStrictDirective && this.ts.isNumberOldOctal()) {
                                                                reportError("msg.no.old.octal.strict");
                                                            }
                                                            if (this.ts.isNumberBinary()) {
                                                                string = "0b" + string;
                                                            }
                                                            if (this.ts.isNumberOldOctal()) {
                                                                string = MBridgeConstans.ENDCARD_URL_TYPE_PL + string;
                                                            }
                                                            if (this.ts.isNumberOctal()) {
                                                                string = "0o" + string;
                                                            }
                                                            if (this.ts.isNumberHex()) {
                                                                string = "0x" + string;
                                                            }
                                                            TokenStream tokenStream = this.ts;
                                                            return new NumberLiteral(tokenStream.tokenBeg, string, tokenStream.getNumber());
                                                        case 41:
                                                            consumeToken();
                                                            return createStringLiteral();
                                                        case 42:
                                                        case 43:
                                                        case 44:
                                                        case 45:
                                                            consumeToken();
                                                            TokenStream tokenStream2 = this.ts;
                                                            int i2 = tokenStream2.tokenBeg;
                                                            return new KeywordLiteral(i2, tokenStream2.tokenEnd - i2, i);
                                                        default:
                                                            consumeToken();
                                                            reportError("msg.syntax");
                                                            break;
                                                    }
                                                } else {
                                                    consumeToken();
                                                    return let(false, this.ts.tokenBeg);
                                                }
                                            } else {
                                                consumeToken();
                                                mustHaveXML();
                                                return attributeAccess();
                                            }
                                        } else {
                                            consumeToken();
                                            reportError("msg.reserved.id", this.ts.getString());
                                        }
                                    } else {
                                        consumeToken();
                                        return function(2);
                                    }
                                }
                            } else {
                                consumeToken();
                                return parenExpr();
                            }
                        } else {
                            consumeToken();
                            return objectLiteral();
                        }
                    } else {
                        consumeToken();
                        return arrayLiteral();
                    }
                }
                consumeToken();
                this.ts.readRegExp(i);
                TokenStream tokenStream3 = this.ts;
                int i3 = tokenStream3.tokenBeg;
                RegExpLiteral regExpLiteral = new RegExpLiteral(i3, tokenStream3.tokenEnd - i3);
                regExpLiteral.setValue(this.ts.getString());
                regExpLiteral.setFlags(this.ts.readAndClearRegExpFlags());
                return regExpLiteral;
            }
            consumeToken();
            reportError("msg.unexpected.eof");
        } else {
            consumeToken();
        }
        consumeToken();
        return makeErrorNode();
    }

    private AstNode propertyAccess(int i, AstNode astNode) throws IOException {
        int i2;
        AstNode propertyName;
        InfixExpression propertyGet;
        String keywordToName;
        if (astNode == null) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.lineno;
        int i4 = tokenStream.tokenBeg;
        consumeToken();
        if (i == 144) {
            mustHaveXML();
            i2 = 4;
        } else {
            i2 = 0;
        }
        if (!this.compilerEnv.isXmlAvailable()) {
            if (nextToken() != 39 && (!this.compilerEnv.isReservedKeywordAsIdentifier() || !TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective))) {
                reportError("msg.no.name.after.dot");
            }
            PropertyGet propertyGet2 = new PropertyGet(astNode, createNameNode(true, 33), i4);
            propertyGet2.setLineno(i3);
            return propertyGet2;
        }
        int nextToken = nextToken();
        if (nextToken != 23) {
            if (nextToken != 39) {
                if (nextToken != 50) {
                    if (nextToken != 128) {
                        if (nextToken != 148) {
                            if (this.compilerEnv.isReservedKeywordAsIdentifier() && (keywordToName = Token.keywordToName(nextToken)) != null) {
                                TokenStream tokenStream2 = this.ts;
                                saveNameTokenData(tokenStream2.tokenBeg, keywordToName, tokenStream2.lineno);
                                propertyName = propertyName(-1, i2);
                            } else {
                                reportError("msg.no.name.after.dot");
                                return makeErrorNode();
                            }
                        } else {
                            propertyName = attributeAccess();
                        }
                    } else {
                        String string = this.ts.getString();
                        TokenStream tokenStream3 = this.ts;
                        saveNameTokenData(tokenStream3.tokenBeg, string, tokenStream3.lineno);
                        propertyName = propertyName(-1, i2);
                    }
                } else {
                    TokenStream tokenStream4 = this.ts;
                    saveNameTokenData(tokenStream4.tokenBeg, "throw", tokenStream4.lineno);
                    propertyName = propertyName(-1, i2);
                }
            } else {
                propertyName = propertyName(-1, i2);
            }
        } else {
            TokenStream tokenStream5 = this.ts;
            saveNameTokenData(tokenStream5.tokenBeg, "*", tokenStream5.lineno);
            propertyName = propertyName(-1, i2);
        }
        boolean z = propertyName instanceof XmlRef;
        if (z) {
            propertyGet = new XmlMemberGet();
        } else {
            propertyGet = new PropertyGet();
        }
        if (z && i == 109) {
            propertyGet.setType(109);
        }
        int position = astNode.getPosition();
        propertyGet.setPosition(position);
        propertyGet.setLength(getNodeEnd(propertyName) - position);
        propertyGet.setOperatorPosition(i4 - position);
        propertyGet.setLineno(astNode.getLineno());
        propertyGet.setLeft(astNode);
        propertyGet.setRight(propertyName);
        return propertyGet;
    }

    private AstNode propertyName(int i, int i2) throws IOException {
        int i3;
        Name name;
        int i4;
        if (i != -1) {
            i3 = i;
        } else {
            i3 = this.ts.tokenBeg;
        }
        int i5 = this.ts.lineno;
        Name createNameNode = createNameNode(true, this.currentToken);
        if (matchToken(Token.COLONCOLON, true)) {
            i4 = this.ts.tokenBeg;
            int nextToken = nextToken();
            if (nextToken != 23) {
                if (nextToken != 39) {
                    if (nextToken != 84) {
                        reportError("msg.no.name.after.coloncolon");
                        return makeErrorNode();
                    }
                    return xmlElemRef(i, createNameNode, i4);
                }
                name = createNameNode();
            } else {
                TokenStream tokenStream = this.ts;
                saveNameTokenData(tokenStream.tokenBeg, "*", tokenStream.lineno);
                name = createNameNode(false, -1);
            }
        } else {
            name = createNameNode;
            createNameNode = null;
            i4 = -1;
        }
        if (createNameNode == null && i2 == 0 && i == -1) {
            return name;
        }
        XmlPropRef xmlPropRef = new XmlPropRef(i3, getNodeEnd(name) - i3);
        xmlPropRef.setAtPos(i);
        xmlPropRef.setNamespace(createNameNode);
        xmlPropRef.setColonPos(i4);
        xmlPropRef.setPropName(name);
        xmlPropRef.setLineno(i5);
        return xmlPropRef;
    }

    private void recordComment(int i, String str) {
        if (this.scannedComments == null) {
            this.scannedComments = new ArrayList();
        }
        TokenStream tokenStream = this.ts;
        Comment comment = new Comment(tokenStream.tokenBeg, tokenStream.getTokenLength(), this.ts.commentType, str);
        if (this.ts.commentType == Token.CommentType.JSDOC && this.compilerEnv.isRecordingLocalJsDocComments()) {
            TokenStream tokenStream2 = this.ts;
            Comment comment2 = new Comment(tokenStream2.tokenBeg, tokenStream2.getTokenLength(), this.ts.commentType, str);
            this.currentJsDocComment = comment2;
            comment2.setLineno(i);
        }
        comment.setLineno(i);
        this.scannedComments.add(comment);
    }

    private void recordLabel(Label label, LabeledStatement labeledStatement) throws IOException {
        if (peekToken() != 104) {
            codeBug();
        }
        consumeToken();
        String name = label.getName();
        Map<String, LabeledStatement> map = this.labelSet;
        if (map == null) {
            this.labelSet = new HashMap();
        } else {
            LabeledStatement labeledStatement2 = map.get(name);
            if (labeledStatement2 != null) {
                if (this.compilerEnv.isIdeMode()) {
                    Label labelByName = labeledStatement2.getLabelByName(name);
                    reportError("msg.dup.label", labelByName.getAbsolutePosition(), labelByName.getLength());
                }
                reportError("msg.dup.label", label.getPosition(), label.getLength());
            }
        }
        labeledStatement.addLabel(label);
        this.labelSet.put(name, labeledStatement);
    }

    private AstNode relExpr() throws IOException {
        AstNode shiftExpr = shiftExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 52) {
                if (peekToken != 53) {
                    switch (peekToken) {
                    }
                } else {
                    continue;
                }
                consumeToken();
                shiftExpr = new InfixExpression(peekToken, shiftExpr, shiftExpr(), i);
            } else if (!this.inForInit) {
                consumeToken();
                shiftExpr = new InfixExpression(peekToken, shiftExpr, shiftExpr(), i);
            }
        }
        return shiftExpr;
    }

    private AstNode returnOrYield(int i, boolean z) throws IOException {
        boolean z2;
        int i2;
        AstNode astNode;
        AstNode yield;
        String str;
        int i3 = 4;
        if (!insideFunction()) {
            if (i != 4) {
                str = "msg.bad.yield";
            } else {
                str = "msg.bad.return";
            }
            reportError(str);
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i4 = tokenStream.lineno;
        int i5 = tokenStream.tokenBeg;
        int i6 = tokenStream.tokenEnd;
        if (i == 73 && this.compilerEnv.getLanguageVersion() >= 200 && peekToken() == 23) {
            consumeToken();
            z2 = true;
        } else {
            z2 = false;
        }
        int peekTokenOrEOL = peekTokenOrEOL();
        if (peekTokenOrEOL != -1 && peekTokenOrEOL != 0 && peekTokenOrEOL != 1 && (peekTokenOrEOL == 73 ? this.compilerEnv.getLanguageVersion() >= 200 : peekTokenOrEOL != 83 && peekTokenOrEOL != 85 && peekTokenOrEOL != 87 && peekTokenOrEOL != 89)) {
            astNode = expr();
            i2 = getNodeEnd(astNode);
        } else {
            i2 = i6;
            astNode = null;
        }
        int i7 = this.endFlags;
        if (i == 4) {
            if (astNode == null) {
                i3 = 2;
            }
            this.endFlags = i7 | i3;
            int i8 = i2 - i5;
            yield = new ReturnStatement(i5, i8, astNode);
            if (nowAllSet(i7, this.endFlags, 6)) {
                addStrictWarning("msg.return.inconsistent", "", i5, i8);
            }
        } else {
            if (!insideFunction()) {
                reportError("msg.bad.yield");
            }
            this.endFlags |= 8;
            yield = new Yield(i5, i2 - i5, astNode, z2);
            setRequiresActivation();
            setIsGenerator();
            if (!z) {
                yield = new ExpressionStatement(yield);
            }
        }
        if (insideFunction() && nowAllSet(i7, this.endFlags, 12) && !((FunctionNode) this.currentScriptOrFn).isES6Generator()) {
            Name functionName = ((FunctionNode) this.currentScriptOrFn).getFunctionName();
            if (functionName != null && functionName.length() != 0) {
                addError("msg.generator.returns", functionName.getIdentifier());
            } else {
                addError("msg.anon.generator.returns", "");
            }
        }
        yield.setLineno(i4);
        return yield;
    }

    private void saveNameTokenData(int i, String str, int i2) {
        this.prevNameTokenStart = i;
        this.prevNameTokenString = str;
        this.prevNameTokenLineno = i2;
    }

    private AstNode shiftExpr() throws IOException {
        AstNode addExpr = addExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            switch (peekToken) {
                case 18:
                case 19:
                case 20:
                    consumeToken();
                    addExpr = new InfixExpression(peekToken, addExpr, addExpr(), i);
                default:
                    return addExpr;
            }
        }
    }

    private AstNode statement() throws IOException {
        int peekTokenOrEOL;
        String str;
        int i = this.ts.tokenBeg;
        try {
            AstNode statementHelper = statementHelper();
            if (statementHelper != null) {
                if (this.compilerEnv.isStrictMode() && !statementHelper.hasSideEffects()) {
                    int position = statementHelper.getPosition();
                    int max = Math.max(position, lineBeginningFor(position));
                    if (statementHelper instanceof EmptyStatement) {
                        str = "msg.extra.trailing.semi";
                    } else {
                        str = "msg.no.side.effects";
                    }
                    addStrictWarning(str, "", max, nodeEnd(statementHelper) - max);
                }
                if (peekToken() == 162) {
                    int lineno = statementHelper.getLineno();
                    List<Comment> list = this.scannedComments;
                    if (lineno == list.get(list.size() - 1).getLineno()) {
                        List<Comment> list2 = this.scannedComments;
                        statementHelper.setInlineComment(list2.get(list2.size() - 1));
                        consumeToken();
                    }
                }
                return statementHelper;
            }
        } catch (ParserException unused) {
        }
        do {
            peekTokenOrEOL = peekTokenOrEOL();
            consumeToken();
            if (peekTokenOrEOL == -1 || peekTokenOrEOL == 0 || peekTokenOrEOL == 1) {
                break;
            }
        } while (peekTokenOrEOL != 83);
        return new EmptyStatement(i, this.ts.tokenBeg - i);
    }

    private AstNode statementHelper() throws IOException {
        AstNode returnOrYield;
        LabeledStatement labeledStatement = this.currentLabel;
        if (labeledStatement != null && labeledStatement.getStatement() != null) {
            this.currentLabel = null;
        }
        int peekToken = peekToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        if (peekToken != -1) {
            if (peekToken != 4) {
                if (peekToken != 39) {
                    if (peekToken != 50) {
                        if (peekToken != 73) {
                            if (peekToken != 86) {
                                if (peekToken != 110) {
                                    if (peekToken != 113) {
                                        if (peekToken != 115) {
                                            if (peekToken != 82) {
                                                if (peekToken != 83) {
                                                    if (peekToken != 154) {
                                                        if (peekToken != 155) {
                                                            if (peekToken != 161) {
                                                                if (peekToken != 162) {
                                                                    switch (peekToken) {
                                                                        case 117:
                                                                            returnOrYield = defaultXmlNamespace();
                                                                            break;
                                                                        case 118:
                                                                            return whileLoop();
                                                                        case 119:
                                                                            return doLoop();
                                                                        case 120:
                                                                            return forLoop();
                                                                        case 121:
                                                                            returnOrYield = breakStatement();
                                                                            break;
                                                                        case 122:
                                                                            returnOrYield = continueStatement();
                                                                            break;
                                                                        case 123:
                                                                            break;
                                                                        case 124:
                                                                            if (this.inUseStrictDirective) {
                                                                                reportError("msg.no.with.strict");
                                                                            }
                                                                            return withStatement();
                                                                        default:
                                                                            int i2 = tokenStream.lineno;
                                                                            returnOrYield = new ExpressionStatement(expr(), true ^ insideFunction());
                                                                            returnOrYield.setLineno(i2);
                                                                            break;
                                                                    }
                                                                } else {
                                                                    List<Comment> list = this.scannedComments;
                                                                    return list.get(list.size() - 1);
                                                                }
                                                            } else {
                                                                consumeToken();
                                                                TokenStream tokenStream2 = this.ts;
                                                                int i3 = tokenStream2.tokenBeg;
                                                                returnOrYield = new KeywordLiteral(i3, tokenStream2.tokenEnd - i3, peekToken);
                                                                returnOrYield.setLineno(this.ts.lineno);
                                                            }
                                                        }
                                                        consumeToken();
                                                        TokenStream tokenStream3 = this.ts;
                                                        int i4 = tokenStream3.lineno;
                                                        VariableDeclaration variables = variables(this.currentToken, tokenStream3.tokenBeg, true);
                                                        variables.setLineno(i4);
                                                        returnOrYield = variables;
                                                    } else {
                                                        returnOrYield = letStatement();
                                                        if (!(returnOrYield instanceof VariableDeclaration) || peekToken() != 83) {
                                                            return returnOrYield;
                                                        }
                                                    }
                                                } else {
                                                    consumeToken();
                                                    int i5 = this.ts.tokenBeg;
                                                    EmptyStatement emptyStatement = new EmptyStatement(i5, this.ts.tokenEnd - i5);
                                                    emptyStatement.setLineno(this.ts.lineno);
                                                    return emptyStatement;
                                                }
                                            } else {
                                                return tryStatement();
                                            }
                                        } else {
                                            return switchStatement();
                                        }
                                    } else {
                                        return ifStatement();
                                    }
                                } else {
                                    consumeToken();
                                    return function(3);
                                }
                            } else {
                                return block();
                            }
                        }
                    } else {
                        returnOrYield = throwStatement();
                    }
                } else {
                    returnOrYield = nameOrLabel();
                    if (!(returnOrYield instanceof ExpressionStatement)) {
                        return returnOrYield;
                    }
                }
                autoInsertSemicolon(returnOrYield);
                return returnOrYield;
            }
            returnOrYield = returnOrYield(peekToken, false);
            autoInsertSemicolon(returnOrYield);
            return returnOrYield;
        }
        consumeToken();
        return makeErrorNode();
    }

    private AstNode statements(AstNode astNode) throws IOException {
        if (this.currentToken != 86 && !this.compilerEnv.isIdeMode()) {
            codeBug();
        }
        int i = this.ts.tokenBeg;
        if (astNode == null) {
            astNode = new Block(i);
        }
        astNode.setLineno(this.ts.lineno);
        while (true) {
            int peekToken = peekToken();
            if (peekToken <= 0 || peekToken == 87) {
                break;
            }
            astNode.addChild(statement());
        }
        astNode.setLength(this.ts.tokenBeg - i);
        return astNode;
    }

    private SwitchStatement switchStatement() throws IOException {
        boolean z;
        AstNode astNode;
        if (this.currentToken != 115) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        SwitchStatement switchStatement = new SwitchStatement(i);
        if (mustMatchToken(88, "msg.no.paren.switch", true)) {
            switchStatement.setLp(this.ts.tokenBeg - i);
        }
        switchStatement.setLineno(this.ts.lineno);
        switchStatement.setExpression(expr());
        enterSwitch(switchStatement);
        try {
            if (mustMatchToken(89, "msg.no.paren.after.switch", true)) {
                switchStatement.setRp(this.ts.tokenBeg - i);
            }
            mustMatchToken(86, "msg.no.brace.switch", true);
            boolean z2 = false;
            while (true) {
                int nextToken = nextToken();
                TokenStream tokenStream = this.ts;
                int i2 = tokenStream.tokenBeg;
                int i3 = tokenStream.lineno;
                if (nextToken != 87) {
                    if (nextToken != 162) {
                        if (nextToken != 116) {
                            if (nextToken != 117) {
                                reportError("msg.bad.switch");
                                break;
                            }
                            if (z2) {
                                reportError("msg.double.switch.default");
                            }
                            mustMatchToken(104, "msg.no.colon.case", true);
                            astNode = null;
                            z = true;
                        } else {
                            AstNode expr = expr();
                            mustMatchToken(104, "msg.no.colon.case", true);
                            z = z2;
                            astNode = expr;
                        }
                        SwitchCase switchCase = new SwitchCase(i2);
                        switchCase.setExpression(astNode);
                        switchCase.setLength(this.ts.tokenEnd - i);
                        switchCase.setLineno(i3);
                        while (true) {
                            int peekToken = peekToken();
                            if (peekToken == 87 || peekToken == 116 || peekToken == 117 || peekToken == 0) {
                                break;
                            } else if (peekToken == 162) {
                                List<Comment> list = this.scannedComments;
                                Comment comment = list.get(list.size() - 1);
                                if (switchCase.getInlineComment() == null && comment.getLineno() == switchCase.getLineno()) {
                                    switchCase.setInlineComment(comment);
                                } else {
                                    switchCase.addStatement(comment);
                                }
                                consumeToken();
                            } else {
                                switchCase.addStatement(statement());
                            }
                        }
                        switchStatement.addCase(switchCase);
                        z2 = z;
                    } else {
                        List<Comment> list2 = this.scannedComments;
                        switchStatement.addChild(list2.get(list2.size() - 1));
                    }
                } else {
                    switchStatement.setLength(tokenStream.tokenEnd - i);
                    break;
                }
            }
            exitSwitch();
            return switchStatement;
        } catch (Throwable th) {
            exitSwitch();
            throw th;
        }
    }

    private ThrowStatement throwStatement() throws IOException {
        if (this.currentToken != 50) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int i2 = tokenStream.lineno;
        if (peekTokenOrEOL() == 1) {
            reportError("msg.bad.throw.eol");
        }
        ThrowStatement throwStatement = new ThrowStatement(i, expr());
        throwStatement.setLineno(i2);
        return throwStatement;
    }

    private TryStatement tryStatement() throws IOException {
        Comment comment;
        int i;
        ArrayList arrayList;
        int i2;
        AstNode astNode;
        int i3;
        int i4;
        AstNode astNode2;
        boolean z;
        int i5;
        if (this.currentToken != 82) {
            codeBug();
        }
        consumeToken();
        Comment andResetJsDoc = getAndResetJsDoc();
        TokenStream tokenStream = this.ts;
        int i6 = tokenStream.tokenBeg;
        int i7 = tokenStream.lineno;
        TryStatement tryStatement = new TryStatement(i6);
        int peekToken = peekToken();
        if (peekToken == 162) {
            List<Comment> list = this.scannedComments;
            tryStatement.setInlineComment(list.get(list.size() - 1));
            consumeToken();
            peekToken = peekToken();
        }
        if (peekToken != 86) {
            reportError("msg.no.brace.try");
        }
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(tryStatement);
        int nodeEnd = getNodeEnd(nextStatementAfterInlineComments);
        int peekToken2 = peekToken();
        if (peekToken2 == 125) {
            boolean z2 = false;
            arrayList = null;
            for (int i8 = 125; matchToken(i8, true); i8 = 125) {
                int i9 = this.ts.lineno;
                if (z2) {
                    reportError("msg.catch.unreachable");
                }
                int i10 = this.ts.tokenBeg;
                if (mustMatchToken(88, "msg.no.paren.catch", true)) {
                    i3 = this.ts.tokenBeg;
                } else {
                    i3 = -1;
                }
                mustMatchToken(39, "msg.bad.catchcond", true);
                Name createNameNode = createNameNode();
                Comment andResetJsDoc2 = getAndResetJsDoc();
                if (andResetJsDoc2 != null) {
                    createNameNode.setJsDocNode(andResetJsDoc2);
                }
                String identifier = createNameNode.getIdentifier();
                if (this.inUseStrictDirective && ("eval".equals(identifier) || "arguments".equals(identifier))) {
                    reportError("msg.bad.id.strict", identifier);
                }
                if (matchToken(113, true)) {
                    i4 = this.ts.tokenBeg;
                    astNode2 = expr();
                    z = z2;
                } else {
                    i4 = -1;
                    astNode2 = null;
                    z = true;
                }
                if (mustMatchToken(89, "msg.bad.catchcond", true)) {
                    i5 = this.ts.tokenBeg;
                } else {
                    i5 = -1;
                }
                Comment comment2 = andResetJsDoc;
                mustMatchToken(86, "msg.no.brace.catchblock", true);
                Block block = (Block) statements();
                int nodeEnd2 = getNodeEnd(block);
                CatchClause catchClause = new CatchClause(i10);
                catchClause.setVarName(createNameNode);
                catchClause.setCatchCondition(astNode2);
                catchClause.setBody(block);
                if (i4 != -1) {
                    catchClause.setIfPosition(i4 - i10);
                }
                catchClause.setParens(i3, i5);
                catchClause.setLineno(i9);
                if (mustMatchToken(87, "msg.no.brace.after.body", true)) {
                    nodeEnd = this.ts.tokenEnd;
                } else {
                    nodeEnd = nodeEnd2;
                }
                catchClause.setLength(nodeEnd - i10);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(catchClause);
                z2 = z;
                andResetJsDoc = comment2;
            }
            comment = andResetJsDoc;
            i = 126;
        } else {
            comment = andResetJsDoc;
            i = 126;
            if (peekToken2 != 126) {
                mustMatchToken(126, "msg.try.no.catchfinally", true);
            }
            arrayList = null;
        }
        if (matchToken(i, true)) {
            i2 = this.ts.tokenBeg;
            astNode = statement();
            nodeEnd = getNodeEnd(astNode);
        } else {
            i2 = -1;
            astNode = null;
        }
        tryStatement.setLength(nodeEnd - i6);
        tryStatement.setTryBlock(nextStatementAfterInlineComments);
        tryStatement.setCatchClauses(arrayList);
        tryStatement.setFinallyBlock(astNode);
        if (i2 != -1) {
            tryStatement.setFinallyPosition(i2 - i6);
        }
        tryStatement.setLineno(i7);
        if (comment != null) {
            tryStatement.setJsDocNode(comment);
        }
        return tryStatement;
    }

    private AstNode unaryExpr() throws IOException {
        int peekToken = peekToken();
        if (peekToken == 162) {
            consumeToken();
            peekToken = peekUntilNonComment(peekToken);
        }
        int i = this.ts.lineno;
        if (peekToken != -1) {
            if (peekToken != 14) {
                if (peekToken != 127) {
                    if (peekToken != 21) {
                        if (peekToken != 22) {
                            if (peekToken != 26 && peekToken != 27) {
                                if (peekToken != 31) {
                                    if (peekToken != 32) {
                                        if (peekToken == 107 || peekToken == 108) {
                                            consumeToken();
                                            UnaryExpression unaryExpression = new UnaryExpression(peekToken, this.ts.tokenBeg, memberExpr(true));
                                            unaryExpression.setLineno(i);
                                            checkBadIncDec(unaryExpression);
                                            return unaryExpression;
                                        }
                                    }
                                } else {
                                    consumeToken();
                                    UnaryExpression unaryExpression2 = new UnaryExpression(peekToken, this.ts.tokenBeg, unaryExpr());
                                    unaryExpression2.setLineno(i);
                                    return unaryExpression2;
                                }
                            }
                        } else {
                            consumeToken();
                            UnaryExpression unaryExpression3 = new UnaryExpression(29, this.ts.tokenBeg, unaryExpr());
                            unaryExpression3.setLineno(i);
                            return unaryExpression3;
                        }
                    } else {
                        consumeToken();
                        UnaryExpression unaryExpression4 = new UnaryExpression(28, this.ts.tokenBeg, unaryExpr());
                        unaryExpression4.setLineno(i);
                        return unaryExpression4;
                    }
                }
                consumeToken();
                UnaryExpression unaryExpression5 = new UnaryExpression(peekToken, this.ts.tokenBeg, unaryExpr());
                unaryExpression5.setLineno(i);
                return unaryExpression5;
            } else if (this.compilerEnv.isXmlAvailable()) {
                consumeToken();
                return memberExprTail(true, xmlInitializer());
            }
            AstNode memberExpr = memberExpr(true);
            int peekTokenOrEOL = peekTokenOrEOL();
            if (peekTokenOrEOL != 107 && peekTokenOrEOL != 108) {
                return memberExpr;
            }
            consumeToken();
            UnaryExpression unaryExpression6 = new UnaryExpression(peekTokenOrEOL, this.ts.tokenBeg, memberExpr, true);
            unaryExpression6.setLineno(i);
            checkBadIncDec(unaryExpression6);
            return unaryExpression6;
        }
        consumeToken();
        return makeErrorNode();
    }

    private VariableDeclaration variables(int i, int i2, boolean z) throws IOException {
        AstNode destructuringPrimaryExpr;
        int i3;
        Name name;
        VariableDeclaration variableDeclaration = new VariableDeclaration(i2);
        variableDeclaration.setType(i);
        variableDeclaration.setLineno(this.ts.lineno);
        Comment andResetJsDoc = getAndResetJsDoc();
        if (andResetJsDoc != null) {
            variableDeclaration.setJsDocNode(andResetJsDoc);
        }
        do {
            int peekToken = peekToken();
            TokenStream tokenStream = this.ts;
            int i4 = tokenStream.tokenBeg;
            int i5 = tokenStream.tokenEnd;
            AstNode astNode = null;
            if (peekToken != 84 && peekToken != 86) {
                mustMatchToken(39, "msg.bad.var", true);
                Name createNameNode = createNameNode();
                createNameNode.setLineno(this.ts.getLineno());
                if (this.inUseStrictDirective) {
                    String string = this.ts.getString();
                    if ("eval".equals(string) || "arguments".equals(this.ts.getString())) {
                        reportError("msg.bad.id.strict", string);
                    }
                }
                defineSymbol(i, this.ts.getString(), this.inForInit);
                i3 = i5;
                name = createNameNode;
                destructuringPrimaryExpr = null;
            } else {
                destructuringPrimaryExpr = destructuringPrimaryExpr();
                int nodeEnd = getNodeEnd(destructuringPrimaryExpr);
                if (!(destructuringPrimaryExpr instanceof DestructuringForm)) {
                    reportError("msg.bad.assign.left", i4, nodeEnd - i4);
                }
                markDestructuring(destructuringPrimaryExpr);
                i3 = nodeEnd;
                name = null;
            }
            int i6 = this.ts.lineno;
            Comment andResetJsDoc2 = getAndResetJsDoc();
            if (matchToken(91, true)) {
                astNode = assignExpr();
                i3 = getNodeEnd(astNode);
            }
            VariableInitializer variableInitializer = new VariableInitializer(i4, i3 - i4);
            if (destructuringPrimaryExpr != null) {
                if (astNode == null && !this.inForInit) {
                    reportError("msg.destruct.assign.no.init");
                }
                variableInitializer.setTarget(destructuringPrimaryExpr);
            } else {
                variableInitializer.setTarget(name);
            }
            variableInitializer.setInitializer(astNode);
            variableInitializer.setType(i);
            variableInitializer.setJsDocNode(andResetJsDoc2);
            variableInitializer.setLineno(i6);
            variableDeclaration.addVariable(variableInitializer);
        } while (matchToken(90, true));
        variableDeclaration.setLength(i3 - i2);
        variableDeclaration.setIsStatement(z);
        return variableDeclaration;
    }

    private void warnMissingSemi(int i, int i2) {
        if (this.compilerEnv.isStrictMode()) {
            int[] iArr = new int[2];
            String line = this.ts.getLine(i2, iArr);
            if (this.compilerEnv.isIdeMode()) {
                i = Math.max(i, i2 - iArr[1]);
            }
            int i3 = i;
            if (line != null) {
                addStrictWarning("msg.missing.semi", "", i3, i2 - i3, iArr[0], line, iArr[1]);
            } else {
                addStrictWarning("msg.missing.semi", "", i3, i2 - i3);
            }
        }
    }

    private void warnTrailingComma(int i, List<?> list, int i2) {
        if (this.compilerEnv.getWarnTrailingComma()) {
            if (!list.isEmpty()) {
                i = ((AstNode) list.get(0)).getPosition();
            }
            int max = Math.max(i, lineBeginningFor(i2));
            addWarning("msg.extra.trailing.comma", max, i2 - max);
        }
    }

    private WhileLoop whileLoop() throws IOException {
        if (this.currentToken != 118) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        WhileLoop whileLoop = new WhileLoop(i);
        whileLoop.setLineno(this.ts.lineno);
        enterLoop(whileLoop);
        try {
            ConditionData condition = condition();
            whileLoop.setCondition(condition.condition);
            whileLoop.setParens(condition.lp - i, condition.rp - i);
            AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(whileLoop);
            whileLoop.setLength(getNodeEnd(nextStatementAfterInlineComments) - i);
            whileLoop.setBody(nextStatementAfterInlineComments);
            return whileLoop;
        } finally {
            exitLoop();
        }
    }

    private WithStatement withStatement() throws IOException {
        int i;
        if (this.currentToken != 124) {
            codeBug();
        }
        consumeToken();
        Comment andResetJsDoc = getAndResetJsDoc();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        int i4 = -1;
        if (mustMatchToken(88, "msg.no.paren.with", true)) {
            i = this.ts.tokenBeg;
        } else {
            i = -1;
        }
        AstNode expr = expr();
        if (mustMatchToken(89, "msg.no.paren.after.with", true)) {
            i4 = this.ts.tokenBeg;
        }
        WithStatement withStatement = new WithStatement(i3);
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(withStatement);
        withStatement.setLength(getNodeEnd(nextStatementAfterInlineComments) - i3);
        withStatement.setJsDocNode(andResetJsDoc);
        withStatement.setExpression(expr);
        withStatement.setStatement(nextStatementAfterInlineComments);
        withStatement.setParens(i, i4);
        withStatement.setLineno(i2);
        return withStatement;
    }

    private XmlElemRef xmlElemRef(int i, Name name, int i2) throws IOException {
        int i3;
        int i4 = this.ts.tokenBeg;
        int i5 = -1;
        if (i != -1) {
            i3 = i;
        } else {
            i3 = i4;
        }
        AstNode expr = expr();
        int nodeEnd = getNodeEnd(expr);
        if (mustMatchToken(85, "msg.no.bracket.index", true)) {
            TokenStream tokenStream = this.ts;
            int i6 = tokenStream.tokenBeg;
            nodeEnd = tokenStream.tokenEnd;
            i5 = i6;
        }
        XmlElemRef xmlElemRef = new XmlElemRef(i3, nodeEnd - i3);
        xmlElemRef.setNamespace(name);
        xmlElemRef.setColonPos(i2);
        xmlElemRef.setAtPos(i);
        xmlElemRef.setExpression(expr);
        xmlElemRef.setBrackets(i4, i5);
        return xmlElemRef;
    }

    private AstNode xmlInitializer() throws IOException {
        AstNode expr;
        if (this.currentToken != 14) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int firstXMLToken = tokenStream.getFirstXMLToken();
        if (firstXMLToken != 146 && firstXMLToken != 149) {
            reportError("msg.syntax");
            return makeErrorNode();
        }
        XmlLiteral xmlLiteral = new XmlLiteral(i);
        xmlLiteral.setLineno(this.ts.lineno);
        while (firstXMLToken == 146) {
            TokenStream tokenStream2 = this.ts;
            xmlLiteral.addFragment(new XmlString(tokenStream2.tokenBeg, tokenStream2.getString()));
            mustMatchToken(86, "msg.syntax", true);
            int i2 = this.ts.tokenBeg;
            if (peekToken() == 87) {
                expr = new EmptyExpression(i2, this.ts.tokenEnd - i2);
            } else {
                expr = expr();
            }
            mustMatchToken(87, "msg.syntax", true);
            XmlExpression xmlExpression = new XmlExpression(i2, expr);
            xmlExpression.setIsXmlAttribute(this.ts.isXMLAttribute());
            xmlExpression.setLength(this.ts.tokenEnd - i2);
            xmlLiteral.addFragment(xmlExpression);
            firstXMLToken = this.ts.getNextXMLToken();
        }
        if (firstXMLToken != 149) {
            reportError("msg.syntax");
            return makeErrorNode();
        }
        TokenStream tokenStream3 = this.ts;
        xmlLiteral.addFragment(new XmlString(tokenStream3.tokenBeg, tokenStream3.getString()));
        return xmlLiteral;
    }

    public void addError(String str) {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        addError(str, i, tokenStream.tokenEnd - i);
    }

    public void addStrictWarning(String str, String str2) {
        int i;
        int i2;
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            i = tokenStream.tokenBeg;
            i2 = tokenStream.tokenEnd - i;
        } else {
            i = -1;
            i2 = -1;
        }
        addStrictWarning(str, str2, i, i2);
    }

    public void addWarning(String str, String str2) {
        int i;
        int i2;
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            i = tokenStream.tokenBeg;
            i2 = tokenStream.tokenEnd - i;
        } else {
            i = -1;
            i2 = -1;
        }
        addWarning(str, str2, i, i2);
    }

    public void checkActivationName(String str, int i) {
        if (!insideFunction()) {
            return;
        }
        if (("arguments".equals(str) && ((FunctionNode) this.currentScriptOrFn).getFunctionType() != 4) || ((this.compilerEnv.getActivationNames() != null && this.compilerEnv.getActivationNames().contains(str)) || ("length".equals(str) && i == 33 && this.compilerEnv.getLanguageVersion() == 120))) {
            setRequiresActivation();
        }
    }

    public void checkMutableReference(Node node) {
        if ((node.getIntProp(16, 0) & 4) != 0) {
            reportError("msg.bad.assign.left");
        }
    }

    public Node createDestructuringAssignment(int i, Node node, Node node2) {
        String nextTempName = this.currentScriptOrFn.getNextTempName();
        Node destructuringAssignmentHelper = destructuringAssignmentHelper(i, node, node2, nextTempName);
        destructuringAssignmentHelper.getLastChild().addChildToBack(createName(nextTempName));
        return destructuringAssignmentHelper;
    }

    public Node createName(String str) {
        checkActivationName(str, 39);
        return Node.newString(39, str);
    }

    public Node createNumber(double d) {
        return Node.newNumber(d);
    }

    public Scope createScopeNode(int i, int i2) {
        Scope scope = new Scope();
        scope.setType(i);
        scope.setLineno(i2);
        return scope;
    }

    public void defineSymbol(int i, String str) {
        defineSymbol(i, str, false);
    }

    public boolean destructuringArray(ArrayLiteral arrayLiteral, int i, String str, Node node, List<String> list) {
        int i2;
        if (i == 155) {
            i2 = Token.SETCONST;
        } else {
            i2 = 8;
        }
        boolean z = true;
        int i3 = 0;
        for (AstNode astNode : arrayLiteral.getElements()) {
            if (astNode.getType() == 129) {
                i3++;
            } else {
                Node node2 = new Node(36, createName(str), createNumber(i3));
                if (astNode.getType() == 39) {
                    String string = astNode.getString();
                    node.addChildToBack(new Node(i2, createName(49, string, null), node2));
                    if (i != -1) {
                        defineSymbol(i, string, true);
                        list.add(string);
                    }
                } else {
                    node.addChildToBack(destructuringAssignmentHelper(i, astNode, node2, this.currentScriptOrFn.getNextTempName()));
                }
                i3++;
                z = false;
            }
        }
        return z;
    }

    public Node destructuringAssignmentHelper(int i, Node node, Node node2, String str) {
        Scope createScopeNode = createScopeNode(Token.LETEXPR, node.getLineno());
        createScopeNode.addChildToFront(new Node((int) Token.LET, createName(39, str, node2)));
        try {
            pushScope(createScopeNode);
            boolean z = true;
            defineSymbol(Token.LET, str, true);
            popScope();
            Node node3 = new Node(90);
            createScopeNode.addChildToBack(node3);
            List<String> arrayList = new ArrayList<>();
            int type = node.getType();
            if (type != 33 && type != 36) {
                if (type != 66) {
                    if (type != 67) {
                        reportError("msg.bad.assign.left");
                    } else {
                        z = destructuringObject((ObjectLiteral) node, i, str, node3, arrayList);
                    }
                } else {
                    z = destructuringArray((ArrayLiteral) node, i, str, node3, arrayList);
                }
            } else {
                if (i == 123 || i == 154 || i == 155) {
                    reportError("msg.bad.assign.left");
                }
                node3.addChildToBack(simpleAssignment(node, createName(str)));
            }
            if (z) {
                node3.addChildToBack(createNumber(0.0d));
            }
            createScopeNode.putProp(22, arrayList);
            return createScopeNode;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    public boolean destructuringObject(ObjectLiteral objectLiteral, int i, String str, Node node, List<String> list) {
        int i2;
        int i3;
        Node node2;
        if (i == 155) {
            i2 = Token.SETCONST;
        } else {
            i2 = 8;
        }
        boolean z = true;
        for (ObjectProperty objectProperty : objectLiteral.getElements()) {
            TokenStream tokenStream = this.ts;
            if (tokenStream != null) {
                i3 = tokenStream.lineno;
            } else {
                i3 = 0;
            }
            AstNode left = objectProperty.getLeft();
            if (left instanceof Name) {
                node2 = new Node(33, createName(str), Node.newString(((Name) left).getIdentifier()));
            } else if (left instanceof StringLiteral) {
                node2 = new Node(33, createName(str), Node.newString(((StringLiteral) left).getValue()));
            } else if (left instanceof NumberLiteral) {
                node2 = new Node(36, createName(str), createNumber((int) ((NumberLiteral) left).getNumber()));
            } else {
                throw codeBug();
            }
            node2.setLineno(i3);
            AstNode right = objectProperty.getRight();
            if (right.getType() == 39) {
                String identifier = ((Name) right).getIdentifier();
                node.addChildToBack(new Node(i2, createName(49, identifier, null), node2));
                if (i != -1) {
                    defineSymbol(i, identifier, true);
                    list.add(identifier);
                }
            } else {
                node.addChildToBack(destructuringAssignmentHelper(i, right, node2, this.currentScriptOrFn.getNextTempName()));
            }
            z = false;
        }
        return z;
    }

    public boolean eof() {
        return this.ts.eof();
    }

    public boolean inUseStrictDirective() {
        return this.inUseStrictDirective;
    }

    public boolean insideFunction() {
        if (this.nestingOfFunction != 0) {
            return true;
        }
        return false;
    }

    public String lookupMessage(String str) {
        return lookupMessage(str, null);
    }

    public void markDestructuring(AstNode astNode) {
        if (astNode instanceof DestructuringForm) {
            ((DestructuringForm) astNode).setIsDestructuring(true);
        } else if (astNode instanceof ParenthesizedExpression) {
            markDestructuring(((ParenthesizedExpression) astNode).getExpression());
        }
    }

    public AstRoot parse(String str, String str2, int i) {
        if (!this.parseFinished) {
            this.sourceURI = str2;
            if (this.compilerEnv.isIdeMode()) {
                this.sourceChars = str.toCharArray();
            }
            this.ts = new TokenStream(this, null, str, i);
            try {
                try {
                    return parse();
                } catch (IOException unused) {
                    throw new IllegalStateException();
                }
            } finally {
                this.parseFinished = true;
            }
        }
        throw new IllegalStateException("parser reused");
    }

    public void popScope() {
        this.currentScope = this.currentScope.getParentScope();
    }

    public void pushScope(Scope scope) {
        Scope parentScope = scope.getParentScope();
        if (parentScope != null) {
            if (parentScope != this.currentScope) {
                codeBug();
            }
        } else {
            this.currentScope.addChildScope(scope);
        }
        this.currentScope = scope;
    }

    public AstNode removeParens(AstNode astNode) {
        while (astNode instanceof ParenthesizedExpression) {
            astNode = ((ParenthesizedExpression) astNode).getExpression();
        }
        return astNode;
    }

    public void reportError(String str) {
        reportError(str, null);
    }

    public void setDefaultUseStrictDirective(boolean z) {
        this.defaultUseStrictDirective = z;
    }

    public void setIsGenerator() {
        if (insideFunction()) {
            ((FunctionNode) this.currentScriptOrFn).setIsGenerator();
        }
    }

    public void setRequiresActivation() {
        if (insideFunction()) {
            ((FunctionNode) this.currentScriptOrFn).setRequiresActivation();
        }
    }

    public Node simpleAssignment(Node node, Node node2) {
        Node firstChild;
        Node lastChild;
        int i;
        int type = node.getType();
        if (type != 33 && type != 36) {
            if (type != 39) {
                if (type == 68) {
                    Node firstChild2 = node.getFirstChild();
                    checkMutableReference(firstChild2);
                    return new Node(69, firstChild2, node2);
                }
                throw codeBug();
            }
            String identifier = ((Name) node).getIdentifier();
            if (this.inUseStrictDirective && ("eval".equals(identifier) || "arguments".equals(identifier))) {
                reportError("msg.bad.id.strict", identifier);
            }
            node.setType(49);
            return new Node(8, node, node2);
        }
        if (node instanceof PropertyGet) {
            PropertyGet propertyGet = (PropertyGet) node;
            firstChild = propertyGet.getTarget();
            lastChild = propertyGet.getProperty();
        } else if (node instanceof ElementGet) {
            ElementGet elementGet = (ElementGet) node;
            firstChild = elementGet.getTarget();
            lastChild = elementGet.getElement();
        } else {
            firstChild = node.getFirstChild();
            lastChild = node.getLastChild();
        }
        if (type == 33) {
            lastChild.setType(41);
            i = 35;
        } else {
            i = 37;
        }
        return new Node(i, firstChild, lastChild, node2);
    }

    public Parser(CompilerEnvirons compilerEnvirons) {
        this(compilerEnvirons, compilerEnvirons.getErrorReporter());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.Name createNameNode(boolean r6, int r7) {
        /*
            r5 = this;
            org.mozilla.javascript.TokenStream r0 = r5.ts
            int r1 = r0.tokenBeg
            java.lang.String r0 = r0.getString()
            org.mozilla.javascript.TokenStream r2 = r5.ts
            int r2 = r2.lineno
            java.lang.String r3 = r5.prevNameTokenString
            java.lang.String r4 = ""
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L23
            int r1 = r5.prevNameTokenStart
            java.lang.String r0 = r5.prevNameTokenString
            int r2 = r5.prevNameTokenLineno
            r3 = 0
            r5.prevNameTokenStart = r3
            r5.prevNameTokenString = r4
            r5.prevNameTokenLineno = r3
        L23:
            if (r0 != 0) goto L31
            org.mozilla.javascript.CompilerEnvirons r3 = r5.compilerEnv
            boolean r3 = r3.isIdeMode()
            if (r3 == 0) goto L2e
            goto L32
        L2e:
            r5.codeBug()
        L31:
            r4 = r0
        L32:
            org.mozilla.javascript.ast.Name r0 = new org.mozilla.javascript.ast.Name
            r0.<init>(r1, r4)
            r0.setLineno(r2)
            if (r6 == 0) goto L3f
            r5.checkActivationName(r4, r7)
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.createNameNode(boolean, int):org.mozilla.javascript.ast.Name");
    }

    private FunctionNode function(int i, boolean z) throws IOException {
        Name name;
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        AstNode astNode = null;
        if (matchToken(39, true)) {
            name = createNameNode(true, 39);
            if (this.inUseStrictDirective) {
                String identifier = name.getIdentifier();
                if ("eval".equals(identifier) || "arguments".equals(identifier)) {
                    reportError("msg.bad.id.strict", identifier);
                }
            }
            if (!matchToken(88, true)) {
                if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
                    astNode = memberExprTail(false, name);
                    name = null;
                }
                mustMatchToken(88, "msg.no.paren.parms", true);
            }
        } else if (matchToken(88, true)) {
            name = null;
        } else if (matchToken(23, true) && this.compilerEnv.getLanguageVersion() >= 200) {
            return function(i, true);
        } else {
            AstNode memberExpr = this.compilerEnv.isAllowMemberExprAsFunctionName() ? memberExpr(false) : null;
            mustMatchToken(88, "msg.no.paren.parms", true);
            astNode = memberExpr;
            name = null;
        }
        int i4 = this.currentToken == 88 ? this.ts.tokenBeg : -1;
        if ((astNode != null ? 2 : i) != 2 && name != null && name.length() > 0) {
            defineSymbol(110, name.getIdentifier());
        }
        FunctionNode functionNode = new FunctionNode(i3, name);
        functionNode.setFunctionType(i);
        if (z) {
            functionNode.setIsES6Generator();
        }
        if (i4 != -1) {
            functionNode.setLp(i4 - i3);
        }
        functionNode.setJsDocNode(getAndResetJsDoc());
        PerFunctionVariables perFunctionVariables = new PerFunctionVariables(functionNode);
        try {
            parseFunctionParams(functionNode);
            functionNode.setBody(parseFunctionBody(i, functionNode));
            functionNode.setEncodedSourceBounds(i3, this.ts.tokenEnd);
            functionNode.setLength(this.ts.tokenEnd - i3);
            if (this.compilerEnv.isStrictMode() && !functionNode.getBody().hasConsistentReturnUsage()) {
                addStrictWarning((name == null || name.length() <= 0) ? "msg.anon.no.return.value" : "msg.no.return.value", name == null ? "" : name.getIdentifier());
            }
            perFunctionVariables.restore();
            if (astNode != null) {
                Kit.codeBug();
                functionNode.setMemberExprNode(astNode);
            }
            functionNode.setSourceName(this.sourceURI);
            functionNode.setBaseLineno(i2);
            functionNode.setEndLineno(this.ts.lineno);
            if (this.compilerEnv.isIdeMode()) {
                functionNode.setParentScope(this.currentScope);
            }
            return functionNode;
        } catch (Throwable th) {
            perFunctionVariables.restore();
            throw th;
        }
    }

    private AstNode generatorExpression(AstNode astNode, int i, boolean z) throws IOException {
        int i2;
        ConditionData conditionData;
        ArrayList arrayList = new ArrayList();
        while (peekToken() == 120) {
            arrayList.add(generatorExpressionLoop());
        }
        if (peekToken() == 113) {
            consumeToken();
            i2 = this.ts.tokenBeg - i;
            conditionData = condition();
        } else {
            i2 = -1;
            conditionData = null;
        }
        if (!z) {
            mustMatchToken(89, "msg.no.paren.let", true);
        }
        GeneratorExpression generatorExpression = new GeneratorExpression(i, this.ts.tokenEnd - i);
        generatorExpression.setResult(astNode);
        generatorExpression.setLoops(arrayList);
        if (conditionData != null) {
            generatorExpression.setIfPosition(i2);
            generatorExpression.setFilter(conditionData.condition);
            generatorExpression.setFilterLp(conditionData.lp - i);
            generatorExpression.setFilterRp(conditionData.rp - i);
        }
        return generatorExpression;
    }

    private boolean mustMatchToken(int i, String str, int i2, int i3, boolean z) throws IOException {
        if (matchToken(i, z)) {
            return true;
        }
        reportError(str, i2, i3);
        return false;
    }

    public void addError(String str, int i, int i2) {
        addError(str, null, i, i2);
    }

    public void defineSymbol(int i, String str, boolean z) {
        if (str == null) {
            if (this.compilerEnv.isIdeMode()) {
                return;
            }
            codeBug();
        }
        Scope definingScope = this.currentScope.getDefiningScope(str);
        org.mozilla.javascript.ast.Symbol symbol = definingScope != null ? definingScope.getSymbol(str) : null;
        int declType = symbol != null ? symbol.getDeclType() : -1;
        String str2 = "msg.var.redecl";
        if (symbol != null && (declType == 155 || i == 155 || (definingScope == this.currentScope && declType == 154))) {
            if (declType == 155) {
                str2 = "msg.const.redecl";
            } else if (declType == 154) {
                str2 = "msg.let.redecl";
            } else if (declType != 123) {
                str2 = declType == 110 ? "msg.fn.redecl" : "msg.parm.redecl";
            }
            addError(str2, str);
        } else if (i == 88) {
            if (symbol != null) {
                addWarning("msg.dup.parms", str);
            }
            this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
        } else {
            if (i != 110 && i != 123) {
                if (i == 154) {
                    if (!z && (this.currentScope.getType() == 113 || (this.currentScope instanceof Loop))) {
                        addError("msg.let.decl.not.in.block");
                        return;
                    } else {
                        this.currentScope.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
                        return;
                    }
                } else if (i != 155) {
                    throw codeBug();
                }
            }
            if (symbol == null) {
                this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
            } else if (declType == 123) {
                addStrictWarning("msg.var.redecl", str);
            } else if (declType == 88) {
                addStrictWarning("msg.var.hides.arg", str);
            }
        }
    }

    public String lookupMessage(String str, String str2) {
        if (str2 == null) {
            return ScriptRuntime.getMessage0(str);
        }
        return ScriptRuntime.getMessage1(str, str2);
    }

    public void reportError(String str, String str2) {
        TokenStream tokenStream = this.ts;
        if (tokenStream == null) {
            reportError(str, str2, 1, 1);
            return;
        }
        int i = tokenStream.tokenBeg;
        reportError(str, str2, i, tokenStream.tokenEnd - i);
    }

    public Parser(CompilerEnvirons compilerEnvirons, ErrorReporter errorReporter) {
        this.currentFlaggedToken = 0;
        this.prevNameTokenString = "";
        this.compilerEnv = compilerEnvirons;
        this.errorReporter = errorReporter;
        if (errorReporter instanceof IdeErrorReporter) {
            this.errorCollector = (IdeErrorReporter) errorReporter;
        }
    }

    public void addError(String str, String str2) {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        addError(str, str2, i, tokenStream.tokenEnd - i);
    }

    public Node createName(int i, String str, Node node) {
        Node createName = createName(str);
        createName.setType(i);
        if (node != null) {
            createName.addChildToBack(node);
        }
        return createName;
    }

    public void addError(String str, int i) {
        String ch = Character.toString((char) i);
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        addError(str, ch, i2, tokenStream.tokenEnd - i2);
    }

    public void addStrictWarning(String str, String str2, int i, int i2) {
        if (this.compilerEnv.isStrictMode()) {
            addWarning(str, str2, i, i2);
        }
    }

    public void addWarning(String str, int i, int i2) {
        addWarning(str, null, i, i2);
    }

    public void reportError(String str, int i, int i2) {
        reportError(str, null, i, i2);
    }

    public void addError(String str, String str2, int i, int i2) {
        String str3;
        int i3;
        int i4;
        this.syntaxErrorCount++;
        String lookupMessage = lookupMessage(str, str2);
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.error(lookupMessage, this.sourceURI, i, i2);
            return;
        }
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            int lineno = tokenStream.getLineno();
            str3 = this.ts.getLine();
            i4 = this.ts.getOffset();
            i3 = lineno;
        } else {
            str3 = "";
            i3 = 1;
            i4 = 1;
        }
        this.errorReporter.error(lookupMessage, this.sourceURI, i3, str3, i4);
    }

    public void addWarning(String str, String str2, int i, int i2) {
        String lookupMessage = lookupMessage(str, str2);
        if (this.compilerEnv.reportWarningAsError()) {
            addError(str, str2, i, i2);
            return;
        }
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.warning(lookupMessage, this.sourceURI, i, i2);
        } else {
            this.errorReporter.warning(lookupMessage, this.sourceURI, this.ts.getLineno(), this.ts.getLine(), this.ts.getOffset());
        }
    }

    public void reportError(String str, String str2, int i, int i2) {
        addError(str, str2, i, i2);
        if (!this.compilerEnv.recoverFromErrors()) {
            throw new ParserException();
        }
    }

    private void addStrictWarning(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        if (this.compilerEnv.isStrictMode()) {
            addWarning(str, str2, i, i2, i3, str3, i4);
        }
    }

    private AstNode statements() throws IOException {
        return statements(null);
    }

    @Deprecated
    public AstRoot parse(Reader reader, String str, int i) throws IOException {
        if (!this.parseFinished) {
            if (this.compilerEnv.isIdeMode()) {
                return parse(Kit.readReader(reader), str, i);
            }
            try {
                this.sourceURI = str;
                this.ts = new TokenStream(this, reader, null, i);
                return parse();
            } finally {
                this.parseFinished = true;
            }
        }
        throw new IllegalStateException("parser reused");
    }

    private void addWarning(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        String lookupMessage = lookupMessage(str, str2);
        if (this.compilerEnv.reportWarningAsError()) {
            addError(str, str2, i, i2, i3, str3, i4);
            return;
        }
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.warning(lookupMessage, this.sourceURI, i, i2);
        } else {
            this.errorReporter.warning(lookupMessage, this.sourceURI, i3, str3, i4);
        }
    }

    private void addError(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        this.syntaxErrorCount++;
        String lookupMessage = lookupMessage(str, str2);
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.error(lookupMessage, this.sourceURI, i, i2);
        } else {
            this.errorReporter.error(lookupMessage, this.sourceURI, i3, str3, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.mozilla.javascript.ast.AstRoot parse() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.Parser.parse():org.mozilla.javascript.ast.AstRoot");
    }
}
