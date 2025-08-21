package io.intercom.android.sdk.conversation.attribute;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class AutoValue_AttributeMetadata extends AttributeMetadata {
    private final int position;
    private final int totalCount;

    public AutoValue_AttributeMetadata(int i, int i2) {
        this.position = i;
        this.totalCount = i2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AttributeMetadata)) {
            return false;
        }
        AttributeMetadata attributeMetadata = (AttributeMetadata) obj;
        if (this.position == attributeMetadata.getPosition() && this.totalCount == attributeMetadata.getTotalCount()) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.conversation.attribute.AttributeMetadata
    public int getPosition() {
        return this.position;
    }

    @Override // io.intercom.android.sdk.conversation.attribute.AttributeMetadata
    public int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return ((this.position ^ 1000003) * 1000003) ^ this.totalCount;
    }

    public String toString() {
        return "AttributeMetadata{position=" + this.position + ", totalCount=" + this.totalCount + "}";
    }
}
