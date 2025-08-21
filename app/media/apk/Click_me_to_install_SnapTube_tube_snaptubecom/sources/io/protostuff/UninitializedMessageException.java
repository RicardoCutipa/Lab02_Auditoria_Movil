package io.protostuff;

import o.dr4;
import o.vu6;
/* loaded from: classes5.dex */
public final class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    public final Object targetMessage;
    public final vu6 targetSchema;

    public UninitializedMessageException(dr4 dr4Var) {
        this(dr4Var, dr4Var.cachedSchema());
    }

    public <T> T getTargetMessage() {
        return (T) this.targetMessage;
    }

    public <T> vu6 getTargetSchema() {
        return this.targetSchema;
    }

    public UninitializedMessageException(Object obj, vu6 vu6Var) {
        this.targetMessage = obj;
        this.targetSchema = vu6Var;
    }

    public UninitializedMessageException(String str, dr4 dr4Var) {
        this(str, dr4Var, dr4Var.cachedSchema());
    }

    public UninitializedMessageException(String str, Object obj, vu6 vu6Var) {
        super(str);
        this.targetMessage = obj;
        this.targetSchema = vu6Var;
    }
}
