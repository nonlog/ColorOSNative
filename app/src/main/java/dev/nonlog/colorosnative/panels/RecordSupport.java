package dev.nonlog.colorosnative.panels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final /* synthetic */ class RecordSupport {
    public static /* synthetic */ int m(float f, float f2, float f3) {
        return (((Float.hashCode(f) * 31) + Float.hashCode(f2)) * 31) + Float.hashCode(f3);
    }

    public static /* synthetic */ int m(int i, int i2, int i3, int i4) {
        return (((((i * 31) + i2) * 31) + i3) * 31) + i4;
    }

    public static /* synthetic */ int m(int i, Object obj, Object obj2, Object obj3) {
        return (((((i * 31) + Objects.hashCode(obj)) * 31) + Objects.hashCode(obj2)) * 31) + Objects.hashCode(obj3);
    }

    public static /* synthetic */ int m(long j, Object obj) {
        return (Long.hashCode(j) * 31) + Objects.hashCode(obj);
    }

    public static /* synthetic */ int m(long j, Object obj, Object obj2) {
        return (((Long.hashCode(j) * 31) + Objects.hashCode(obj)) * 31) + Objects.hashCode(obj2);
    }

    public static /* synthetic */ int m(Object obj, Object obj2) {
        return (Objects.hashCode(obj) * 31) + Objects.hashCode(obj2);
    }

    public static /* synthetic */ int m(Object obj, Object obj2, Object obj3) {
        return (((Objects.hashCode(obj) * 31) + Objects.hashCode(obj2)) * 31) + Objects.hashCode(obj3);
    }

    public static /* synthetic */ int m(Object obj, Object obj2, Object obj3, Object obj4) {
        return (((((Objects.hashCode(obj) * 31) + Objects.hashCode(obj2)) * 31) + Objects.hashCode(obj3)) * 31) + Objects.hashCode(obj4);
    }

    public static /* synthetic */ int m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return (((((((Objects.hashCode(obj) * 31) + Objects.hashCode(obj2)) * 31) + Objects.hashCode(obj3)) * 31) + Objects.hashCode(obj4)) * 31) + Objects.hashCode(obj5);
    }

    public static /* synthetic */ int m(boolean z, int i, int i2, int i3, Object obj) {
        return (((((((Boolean.hashCode(z) * 31) + i) * 31) + i2) * 31) + i3) * 31) + Objects.hashCode(obj);
    }

    public static /* synthetic */ int m(boolean z, Object obj, Object obj2, Object obj3) {
        return (((((Boolean.hashCode(z) * 31) + Objects.hashCode(obj)) * 31) + Objects.hashCode(obj2)) * 31) + Objects.hashCode(obj3);
    }

    public static /* synthetic */ String m(Object[] objArr, Class cls, String str) {
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getSimpleName()).append("[");
        for (int i = 0; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]).append("=").append(objArr[i]);
            if (i != strArrSplit.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static /* synthetic */ List m(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Objects.requireNonNull(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
