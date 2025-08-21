package com.squareup.wire.internal;

import java.time.Duration;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.e66;
import o.wq7;
import org.jetbrains.annotations.NotNull;
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/squareup/wire/internal/DurationJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "()V", "fromString", "value", "", "toStringOrNumber", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class DurationJsonFormatter implements JsonFormatter<Duration> {
    public static final DurationJsonFormatter INSTANCE = new DurationJsonFormatter();

    private DurationJsonFormatter() {
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    public /* bridge */ /* synthetic */ Object toStringOrNumber(Duration duration) {
        return toStringOrNumber2(e66.a(duration));
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    @NotNull
    public Duration fromString(@NotNull String str) {
        int i;
        Duration ofSeconds;
        Duration ofSeconds2;
        cr3.f(str, "value");
        int b0 = StringsKt__StringsKt.b0(str, 's', 0, false, 6, null);
        if (b0 == str.length() - 1) {
            int b02 = StringsKt__StringsKt.b0(str, '.', 0, false, 6, null);
            if (b02 == -1) {
                String substring = str.substring(0, b0);
                cr3.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                ofSeconds2 = Duration.ofSeconds(Long.parseLong(substring));
                cr3.e(ofSeconds2, "Duration.ofSeconds(seconds)");
                return ofSeconds2;
            }
            String substring2 = str.substring(0, b02);
            cr3.e(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long parseLong = Long.parseLong(substring2);
            int i2 = b02 + 1;
            String substring3 = str.substring(i2, b0);
            cr3.e(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            long parseLong2 = Long.parseLong(substring3);
            if (wq7.M(str, "-", false, 2, null)) {
                parseLong2 = -parseLong2;
            }
            int i3 = b0 - i2;
            int i4 = i3;
            while (true) {
                if (i4 >= 9) {
                    break;
                }
                parseLong2 *= 10;
                i4++;
            }
            for (i = 9; i < i3; i++) {
                parseLong2 /= 10;
            }
            ofSeconds = Duration.ofSeconds(parseLong, parseLong2);
            cr3.e(ofSeconds, "Duration.ofSeconds(seconds, nanos)");
            return ofSeconds;
        }
        throw new NumberFormatException();
    }

    @NotNull
    /* renamed from: toStringOrNumber  reason: avoid collision after fix types in other method */
    public String toStringOrNumber2(@NotNull Duration duration) {
        long seconds;
        int nano;
        String str;
        cr3.f(duration, "value");
        seconds = duration.getSeconds();
        nano = duration.getNano();
        if (seconds < 0) {
            if (seconds == Long.MIN_VALUE) {
                str = "-922337203685477580";
                seconds = 8;
            } else {
                seconds = -seconds;
                str = "-";
            }
            if (nano != 0) {
                seconds--;
                nano = 1000000000 - nano;
            }
        } else {
            str = "";
        }
        if (nano == 0) {
            String format = String.format("%s%ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds)}, 2));
            cr3.e(format, "java.lang.String.format(this, *args)");
            return format;
        } else if (nano % 1000000 == 0) {
            String format2 = String.format("%s%d.%03ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(nano / 1000000)}, 3));
            cr3.e(format2, "java.lang.String.format(this, *args)");
            return format2;
        } else if (nano % 1000 == 0) {
            String format3 = String.format("%s%d.%06ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(nano / 1000)}, 3));
            cr3.e(format3, "java.lang.String.format(this, *args)");
            return format3;
        } else {
            String format4 = String.format("%s%d.%09ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(nano)}, 3));
            cr3.e(format4, "java.lang.String.format(this, *args)");
            return format4;
        }
    }
}
