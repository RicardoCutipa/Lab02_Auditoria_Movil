package o;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.youtube.proto.ApiData;
import com.youtube.proto.BaseInfo;
import com.youtube.proto.CommonInfo;
import com.youtube.proto.ContentFilter;
import com.youtube.proto.Empty;
import com.youtube.proto.FilterArgument;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class bj6 {
    public static final Empty a = new Empty();

    public static BaseInfo a(Context context) {
        xn1 xn1Var = new xn1(context.getResources().getDisplayMetrics());
        return new BaseInfo.Builder().appVersionName(q01.b(context)).local(Locale.getDefault().toString()).countryCode(xv7.b(context)).androidId(xv7.a(context)).widthInDp(Integer.valueOf(xn1Var.a)).heightInDp(Integer.valueOf(xn1Var.b)).widthInInch(Float.valueOf(xn1Var.c)).heightInInch(Float.valueOf(xn1Var.d)).width(Integer.valueOf(xn1Var.a)).height(Integer.valueOf(xn1Var.b)).density(Integer.valueOf(xn1Var.e)).screenType(Integer.valueOf(xn1.a(context))).gmsVersionCode(Integer.valueOf(xv7.c(context))).networkType(Integer.valueOf(new dj9(context).d())).platform("Android").manufacture(Build.MANUFACTURER).model(Build.MODEL).sdk(Integer.valueOf(Build.VERSION.SDK_INT)).osVersion(Build.VERSION.RELEASE).timeOffsetInMinutes(Integer.valueOf((int) TimeUnit.MILLISECONDS.toMinutes(TimeZone.getDefault().getOffset(System.currentTimeMillis())))).playerType(3).unknow(4).build();
    }

    public static byte[] b(Context context, String str, String str2, String str3) {
        if (context != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("browse params error: browseId & pageId both empty");
            }
            ApiData.Builder builder = new ApiData.Builder();
            builder.commonInfo(c(context));
            if (!TextUtils.isEmpty(str2)) {
                builder.data3(str2);
            }
            if (TextUtils.isEmpty(str3)) {
                builder.data2(str);
            } else {
                builder.data7(str3);
            }
            return builder.build().encode();
        }
        throw new IllegalArgumentException("browse params error: context is null");
    }

    public static CommonInfo c(Context context) {
        CommonInfo.Builder base = new CommonInfo.Builder().base(a(context));
        Empty empty = a;
        return base.empty3(empty).empty6(empty).build();
    }

    public static byte[] d(Context context) {
        ApiData.Builder builder = new ApiData.Builder();
        builder.commonInfo = c(context);
        return builder.build().encode();
    }

    public static byte[] e(Context context, String str, String str2) {
        if (context != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("next params error: videoId & next both empty");
            }
            ApiData.Builder builder = new ApiData.Builder();
            builder.commonInfo(c(context));
            if (!TextUtils.isEmpty(str)) {
                builder.data2(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                builder.data8(str2);
            }
            return builder.build().encode();
        }
        throw new IllegalArgumentException("next params error: context is null");
    }

    public static byte[] f(Context context, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                ApiData.Builder builder = new ApiData.Builder();
                builder.commonInfo(c(context));
                builder.data2(str);
                return builder.build().encode();
            }
            throw new IllegalArgumentException("player params error: videoId is empty");
        }
        throw new IllegalArgumentException("player params error: context is null");
    }

    public static byte[] g(Context context, String str, String str2, int i, int i2, int i3) {
        if (context != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("search params error: query & nextOffset both empty");
            }
            ApiData.Builder builder = new ApiData.Builder();
            builder.commonInfo(c(context));
            if (TextUtils.isEmpty(str2)) {
                builder.data2(str);
            } else {
                builder.data8(str2);
            }
            if (i != 0 || i2 != 0 || i3 != 0) {
                builder.filter(new ContentFilter.Builder().type(Integer.valueOf(i)).uploadTime(Integer.valueOf(i2)).duration(Integer.valueOf(i3)).build());
            }
            return builder.build().encode();
        }
        throw new IllegalArgumentException("search params error: context is null");
    }

    public static byte[] h(Context context, String str, String str2, String str3) {
        if (context != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("search params error: query & nextOffset both empty");
            }
            ApiData.Builder builder = new ApiData.Builder();
            builder.commonInfo(c(context));
            if (TextUtils.isEmpty(str2)) {
                builder.data2(str);
            } else {
                builder.data8(str2);
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.equals(str3, "none")) {
                builder.filterArg(new FilterArgument.Builder().option(Arrays.asList(TextUtils.split(str3, RequestTimeModel.DELIMITER))).build());
            }
            return builder.build().encode();
        }
        throw new IllegalArgumentException("search params error: context is null");
    }
}
