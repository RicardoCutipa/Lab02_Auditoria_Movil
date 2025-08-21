package io.intercom.android.sdk.models;
/* loaded from: classes5.dex */
final class AutoValue_OperatorClientCondition extends OperatorClientCondition {
    private final String conditionId;
    private final String id;

    public AutoValue_OperatorClientCondition(String str, String str2) {
        if (str != null) {
            this.id = str;
            if (str2 != null) {
                this.conditionId = str2;
                return;
            }
            throw new NullPointerException("Null conditionId");
        }
        throw new NullPointerException("Null id");
    }

    @Override // io.intercom.android.sdk.models.OperatorClientCondition
    public String conditionId() {
        return this.conditionId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OperatorClientCondition)) {
            return false;
        }
        OperatorClientCondition operatorClientCondition = (OperatorClientCondition) obj;
        if (this.id.equals(operatorClientCondition.id()) && this.conditionId.equals(operatorClientCondition.conditionId())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.id.hashCode() ^ 1000003) * 1000003) ^ this.conditionId.hashCode();
    }

    @Override // io.intercom.android.sdk.models.OperatorClientCondition
    public String id() {
        return this.id;
    }

    public String toString() {
        return "OperatorClientCondition{id=" + this.id + ", conditionId=" + this.conditionId + "}";
    }
}
