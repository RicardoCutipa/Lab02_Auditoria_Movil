package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wandoujia/feedback/model/CustomField;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "id", "", "value", "", "(JLjava/lang/Object;)V", "getId", "()J", "setId", "(J)V", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CustomField implements Serializable {
    private long id;
    @Nullable
    private Object value;

    public CustomField() {
        this(0L, null, 3, null);
    }

    public static /* synthetic */ CustomField copy$default(CustomField customField, long j, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            j = customField.id;
        }
        if ((i & 2) != 0) {
            obj = customField.value;
        }
        return customField.copy(j, obj);
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final Object component2() {
        return this.value;
    }

    @NotNull
    public final CustomField copy(long j, @Nullable Object obj) {
        return new CustomField(j, obj);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomField) {
            CustomField customField = (CustomField) obj;
            return this.id == customField.id && cr3.a(this.value, customField.value);
        }
        return false;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        int a = gq5.a(this.id) * 31;
        Object obj = this.value;
        return a + (obj == null ? 0 : obj.hashCode());
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setValue(@Nullable Object obj) {
        this.value = obj;
    }

    @NotNull
    public String toString() {
        long j = this.id;
        Object obj = this.value;
        return "CustomField(id=" + j + ", value=" + obj + ")";
    }

    public CustomField(long j, @Nullable Object obj) {
        this.id = j;
        this.value = obj;
    }

    public /* synthetic */ CustomField(long j, Object obj, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : obj);
    }
}
