package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;
/* loaded from: classes5.dex */
public class ObjectProperty extends InfixExpression {
    public ObjectProperty() {
        this.type = 104;
    }

    public boolean isGetterMethod() {
        if (this.type == 152) {
            return true;
        }
        return false;
    }

    public boolean isMethod() {
        if (!isGetterMethod() && !isSetterMethod() && !isNormalMethod()) {
            return false;
        }
        return true;
    }

    public boolean isNormalMethod() {
        if (this.type == 164) {
            return true;
        }
        return false;
    }

    public boolean isSetterMethod() {
        if (this.type == 153) {
            return true;
        }
        return false;
    }

    public void setIsGetterMethod() {
        this.type = Token.GET;
    }

    public void setIsNormalMethod() {
        this.type = Token.METHOD;
    }

    public void setIsSetterMethod() {
        this.type = Token.SET;
    }

    public void setNodeType(int i) {
        if (i != 104 && i != 152 && i != 153 && i != 164) {
            throw new IllegalArgumentException("invalid node type: " + i);
        }
        setType(i);
    }

    @Override // org.mozilla.javascript.ast.InfixExpression, org.mozilla.javascript.ast.AstNode
    public String toSource(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        int i2 = i + 1;
        sb.append(makeIndent(i2));
        if (isGetterMethod()) {
            sb.append("get ");
        } else if (isSetterMethod()) {
            sb.append("set ");
        }
        AstNode astNode = this.left;
        if (getType() == 104) {
            i = 0;
        }
        sb.append(astNode.toSource(i));
        if (this.type == 104) {
            sb.append(": ");
        }
        AstNode astNode2 = this.right;
        if (getType() == 104) {
            i2 = 0;
        }
        sb.append(astNode2.toSource(i2));
        return sb.toString();
    }

    public ObjectProperty(int i) {
        super(i);
        this.type = 104;
    }

    public ObjectProperty(int i, int i2) {
        super(i, i2);
        this.type = 104;
    }
}
