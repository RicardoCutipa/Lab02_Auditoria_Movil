package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import o.yq3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"o/yq3", "com/squareup/wire/internal/Internal__InternalKt"}, d2 = {}, k = 4, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class Internal {
    @JvmName(name = "-redactElements")
    @NotNull
    /* renamed from: -redactElements  reason: not valid java name */
    public static final <T> List<T> m213redactElements(@NotNull List<? extends T> list, @NotNull ProtoAdapter<T> protoAdapter) {
        return Internal__InternalKt.a(list, protoAdapter);
    }

    @NotNull
    public static final String boxedOneOfClassName(@NotNull String str) {
        return Internal__InternalKt.c(str);
    }

    @NotNull
    public static final String boxedOneOfKeyFieldName(@NotNull String str, @NotNull String str2) {
        return Internal__InternalKt.d(str, str2);
    }

    @NotNull
    public static final String boxedOneOfKeysFieldName(@NotNull String str) {
        return Internal__InternalKt.e(str);
    }

    public static final void checkElementsNotNull(@NotNull List<?> list) {
        Internal__InternalKt.f(list);
    }

    @Deprecated(message = "Please regenerate code using wire-compiler version 3.0.0 or higher.", replaceWith = @ReplaceWith(expression = "com.squareup.internal.Internal.copyOf(list)", imports = {}))
    @NotNull
    public static final <T> List<T> copyOf(@NotNull String str, @Nullable List<? extends T> list) {
        return Internal__InternalKt.h(str, list);
    }

    public static final int countNonNull(@Nullable Object obj, @Nullable Object obj2) {
        return Internal__InternalKt.l(obj, obj2);
    }

    public static final boolean equals(@Nullable Object obj, @Nullable Object obj2) {
        return Internal__InternalKt.o(obj, obj2);
    }

    @Nullable
    public static final <E extends WireEnum> E getIdentityOrNull(@NotNull Class<E> cls) {
        return (E) yq3.a(cls);
    }

    @NotNull
    public static final <T> List<T> immutableCopyOf(@NotNull String str, @NotNull List<? extends T> list) {
        return Internal__InternalKt.q(str, list);
    }

    @NotNull
    public static final <K, V> Map<K, V> immutableCopyOfMapWithStructValues(@NotNull String str, @NotNull Map<K, ? extends V> map) {
        return Internal__InternalKt.s(str, map);
    }

    public static final <T> T immutableCopyOfStruct(@NotNull String str, T t) {
        return (T) Internal__InternalKt.t(str, t);
    }

    @NotNull
    public static final IllegalStateException missingRequiredFields(@NotNull Object... objArr) {
        return Internal__InternalKt.u(objArr);
    }

    @NotNull
    public static final <T> List<T> newMutableList() {
        return Internal__InternalKt.v();
    }

    @NotNull
    public static final <K, V> Map<K, V> newMutableMap() {
        return Internal__InternalKt.w();
    }

    public static final <T> void redactElements(@NotNull List<T> list, @NotNull ProtoAdapter<T> protoAdapter) {
        yq3.b(list, protoAdapter);
    }

    @NotNull
    public static final String sanitize(@NotNull String str) {
        return Internal__InternalKt.x(str);
    }

    @JvmName(name = "-redactElements")
    @NotNull
    /* renamed from: -redactElements  reason: not valid java name */
    public static final <K, V> Map<K, V> m214redactElements(@NotNull Map<K, ? extends V> map, @NotNull ProtoAdapter<V> protoAdapter) {
        return Internal__InternalKt.b(map, protoAdapter);
    }

    public static final void checkElementsNotNull(@NotNull Map<?, ?> map) {
        Internal__InternalKt.g(map);
    }

    @NotNull
    public static final <T> List<T> copyOf(@NotNull List<? extends T> list) {
        return Internal__InternalKt.i(list);
    }

    public static final int countNonNull(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3) {
        return Internal__InternalKt.m(obj, obj2, obj3);
    }

    @NotNull
    public static final <K, V> Map<K, V> immutableCopyOf(@NotNull String str, @NotNull Map<K, ? extends V> map) {
        return Internal__InternalKt.r(str, map);
    }

    public static final <T> void redactElements(@NotNull Map<?, T> map, @NotNull ProtoAdapter<T> protoAdapter) {
        yq3.c(map, protoAdapter);
    }

    @NotNull
    public static final String sanitize(@NotNull List<String> list) {
        return Internal__InternalKt.y(list);
    }

    @Deprecated(message = "Please regenerate code using wire-compiler version 3.0.0 or higher.", replaceWith = @ReplaceWith(expression = "com.squareup.internal.Internal.copyOf(map)", imports = {}))
    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull String str, @Nullable Map<K, ? extends V> map) {
        return Internal__InternalKt.j(str, map);
    }

    public static final int countNonNull(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @NotNull Object... objArr) {
        return Internal__InternalKt.n(obj, obj2, obj3, obj4, objArr);
    }

    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull Map<K, ? extends V> map) {
        return Internal__InternalKt.k(map);
    }
}
