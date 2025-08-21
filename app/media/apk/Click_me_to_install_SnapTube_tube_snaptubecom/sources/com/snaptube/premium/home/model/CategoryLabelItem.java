package com.snaptube.premium.home.model;

import androidx.annotation.Keep;
import java.util.HashMap;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J%\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0003J9\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/home/model/CategoryLabelItem;", "", "category", "", "label", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getCategory", "()Ljava/lang/String;", "getLabel", "()Ljava/util/HashMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CategoryLabelItem {
    @NotNull
    private final String category;
    @NotNull
    private final HashMap<String, String> label;

    public CategoryLabelItem(@NotNull String str, @NotNull HashMap<String, String> hashMap) {
        cr3.f(str, "category");
        cr3.f(hashMap, "label");
        this.category = str;
        this.label = hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryLabelItem copy$default(CategoryLabelItem categoryLabelItem, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = categoryLabelItem.category;
        }
        if ((i & 2) != 0) {
            hashMap = categoryLabelItem.label;
        }
        return categoryLabelItem.copy(str, hashMap);
    }

    @NotNull
    public final String component1() {
        return this.category;
    }

    @NotNull
    public final HashMap<String, String> component2() {
        return this.label;
    }

    @NotNull
    public final CategoryLabelItem copy(@NotNull String str, @NotNull HashMap<String, String> hashMap) {
        cr3.f(str, "category");
        cr3.f(hashMap, "label");
        return new CategoryLabelItem(str, hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CategoryLabelItem) {
            CategoryLabelItem categoryLabelItem = (CategoryLabelItem) obj;
            return cr3.a(this.category, categoryLabelItem.category) && cr3.a(this.label, categoryLabelItem.label);
        }
        return false;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final HashMap<String, String> getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (this.category.hashCode() * 31) + this.label.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.category;
        HashMap<String, String> hashMap = this.label;
        return "CategoryLabelItem(category=" + str + ", label=" + hashMap + ")";
    }
}
