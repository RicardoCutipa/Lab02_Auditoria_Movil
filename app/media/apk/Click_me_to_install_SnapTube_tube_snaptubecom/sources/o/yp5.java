package o;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.R$string;
import com.zhihu.matisse.internal.entity.IncapableCause;
import com.zhihu.matisse.internal.entity.Item;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Set;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes5.dex */
public abstract class yp5 {
    public static final String a = "yp5";

    public static Point a(ContentResolver contentResolver, Uri uri) {
        BitmapFactory.Options options;
        InputStream openInputStream;
        InputStream inputStream = null;
        try {
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                openInputStream = contentResolver.openInputStream(uri);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException unused) {
        }
        try {
            BitmapFactory.decodeStream(openInputStream, null, options);
            Point point = new Point(options.outWidth, options.outHeight);
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return point;
        } catch (FileNotFoundException unused2) {
            inputStream = openInputStream;
            Point point2 = new Point(0, 0);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return point2;
        } catch (Throwable th2) {
            th = th2;
            inputStream = openInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static Point b(Uri uri, Activity activity) {
        float f;
        int i;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int navigationBars;
        int displayCutout;
        Insets insetsIgnoringVisibility;
        Rect bounds;
        int i2;
        int i3;
        Rect bounds2;
        int i4;
        int i5;
        ContentResolver contentResolver = activity.getContentResolver();
        Point a2 = a(contentResolver, uri);
        int i6 = a2.x;
        int i7 = a2.y;
        if (g(contentResolver, uri)) {
            i6 = a2.y;
            i7 = a2.x;
        }
        if (i7 == 0) {
            return new Point(1600, 1600);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            currentWindowMetrics = ((WindowManager) activity.getSystemService("window")).getCurrentWindowMetrics();
            windowInsets = currentWindowMetrics.getWindowInsets();
            navigationBars = WindowInsets.Type.navigationBars();
            displayCutout = WindowInsets.Type.displayCutout();
            insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars | displayCutout);
            bounds = currentWindowMetrics.getBounds();
            int width = bounds.width();
            i2 = insetsIgnoringVisibility.right;
            i3 = insetsIgnoringVisibility.left;
            f = width - (i2 + i3);
            bounds2 = currentWindowMetrics.getBounds();
            int height = bounds2.height();
            i4 = insetsIgnoringVisibility.top;
            i5 = insetsIgnoringVisibility.bottom;
            i = height - (i4 + i5);
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            f = displayMetrics.widthPixels;
            i = displayMetrics.heightPixels;
        }
        float f2 = i6;
        float f3 = f / f2;
        float f4 = i7;
        float f5 = i / f4;
        if (f3 > f5) {
            return new Point((int) (f2 * f3), (int) (f4 * f5));
        }
        return new Point((int) (f2 * f3), (int) (f4 * f5));
    }

    public static String c(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        if (uri == null) {
            return null;
        }
        if ("content".equals(uri.getScheme())) {
            try {
                Cursor query = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndex("_data"));
                            query.close();
                            return string;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query != null) {
                    query.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return uri.getPath();
        }
    }

    public static float d(long j) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("0.0");
        String format = decimalFormat.format((((float) j) / 1024.0f) / 1024.0f);
        String str = a;
        Log.e(str, "getSizeInMB: " + format);
        return Float.valueOf(format.replaceAll(RequestTimeModel.DELIMITER, ".")).floatValue();
    }

    public static IncapableCause e(Context context, Item item) {
        if (!f(context, item)) {
            return new IncapableCause(context.getString(R$string.error_file_type));
        }
        if (c27.b().j != null) {
            for (aj2 aj2Var : c27.b().j) {
                IncapableCause a2 = aj2Var.a(context, item);
                if (a2 != null) {
                    return a2;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean f(Context context, Item item) {
        Set<MimeType> set;
        if (context == null || (set = c27.b().a) == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : set) {
            if (mimeType.checkType(contentResolver, item.a())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(ContentResolver contentResolver, Uri uri) {
        try {
            int attributeInt = t62.a(c(contentResolver, uri)).getAttributeInt("Orientation", -1);
            if (attributeInt != 6 && attributeInt != 8) {
                return false;
            }
            return true;
        } catch (IOException unused) {
            String str = a;
            Log.e(str, "could not read exif info of the image: " + uri);
            return false;
        }
    }
}
