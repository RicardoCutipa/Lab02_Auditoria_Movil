package kotlin.io;

import androidx.fragment.app.FragmentTransaction;
import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import kotlin.sequences.SequencesKt__SequencesKt;
import o.bu0;
import o.cr3;
import o.d34;
import o.d37;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class TextStreamsKt {
    public static final long a(Reader reader, Writer writer, int i) {
        cr3.f(reader, "<this>");
        cr3.f(writer, "out");
        char[] cArr = new char[i];
        int read = reader.read(cArr);
        long j = 0;
        while (read >= 0) {
            writer.write(cArr, 0, read);
            j += read;
            read = reader.read(cArr);
        }
        return j;
    }

    public static /* synthetic */ long b(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = FragmentTransaction.TRANSIT_EXIT_MASK;
        }
        return a(reader, writer, i);
    }

    public static final void c(Reader reader, vu2 vu2Var) {
        BufferedReader bufferedReader;
        cr3.f(reader, "<this>");
        cr3.f(vu2Var, "action");
        if (reader instanceof BufferedReader) {
            bufferedReader = (BufferedReader) reader;
        } else {
            bufferedReader = new BufferedReader(reader, FragmentTransaction.TRANSIT_EXIT_MASK);
        }
        try {
            for (Object obj : d(bufferedReader)) {
                vu2Var.invoke(obj);
            }
            dd8 dd8Var = dd8.a;
            bu0.a(bufferedReader, null);
        } finally {
        }
    }

    public static final d37 d(BufferedReader bufferedReader) {
        cr3.f(bufferedReader, "<this>");
        return SequencesKt__SequencesKt.d(new d34(bufferedReader));
    }

    public static final List e(Reader reader) {
        cr3.f(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        c(reader, new vu2() { // from class: kotlin.io.TextStreamsKt$readLines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                cr3.f(str, "it");
                arrayList.add(str);
            }
        });
        return arrayList;
    }

    public static final String f(Reader reader) {
        cr3.f(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        b(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        cr3.e(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}
