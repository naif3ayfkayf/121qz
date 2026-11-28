/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import manthe.Class106;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class1337;
import manthe.Class1369;
import manthe.Class1380;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class248;
import manthe.Class900;
import manthe.Class938;

public class Class1336
extends Class1316
implements Class248 {
    private String field_0;
    private Class106 field_1;
    protected Class1369 field_2;
    private boolean field_3;
    private Class1405 field_4;
    private static int[] field_5;

    public Class1336(Class106 class106) {
        this.field_0 = class106.H();
        this.field_1 = class106;
        if (class106.equals(Class106.field_0)) {
            return;
        }
        this.a(Class1336.b.field_14);
        this.c(200.0);
        this.a(100.0);
        this.W().e(false);
        this.W().b("wrap");
        this.ap();
        this.a(false);
    }

    public void ap() {
        this.field_2 = new Class1369(this, "new" + this.field_0.toLowerCase(), this.field_0);
        this.a(this.field_2);
        ArrayList<Class1405> arrayList = new ArrayList<Class1405>(Class938.field_6.H().e());
        Collections.sort(arrayList, new Class900());
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = (Class1405)iterator.next();
            if (!class1405.Q().equals(this.field_1)) continue;
            Class1337 class1337 = new Class1337(this, class1405);
            this.a((Class1297)class1337, new Object[0]);
            class1337.R();
        }
        return;
    }

    public int ao() {
        int n = 0;
        Iterator<Class1297> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return n;
            }
            Class1297 class1297 = iterator.next();
            if (class1297 instanceof Class1337) {
                boolean bl = ((Class1337)class1297).S().x();
                ((Class1337)class1297).f(false);
                if (!bl) {
                    ++n;
                }
                if (Class1516.field_40) {
                    class1297.a(true);
                    continue;
                }
                class1297.a(bl);
                continue;
            }
            if (class1297 instanceof Class1380) continue;
            class1297.a(false);
        }
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        this.a((Class1405)null);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    public Class1337 b(Class1405 class1405) {
        Class1297 class1297;
        Iterator<Class1297> iterator = this.w().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1297 = iterator.next()) instanceof Class1337) || !((Class1337)class1297).S().equals(class1405));
        return (Class1337)class1297;
    }

    public Class1405 ak() {
        return this.field_4;
    }

    public Class106 an() {
        return this.field_1;
    }

    public String al() {
        return this.field_0;
    }

    public void a(Class1405 class1405) {
        if (this.field_4 != null) {
            this.b(this.field_4).N();
        }
        this.field_4 = class1405;
        if (this.field_2 == null) {
            return;
        }
        if (class1405 == null) {
            this.field_2.a((Class1405)null);
            this.field_2.b((Class1405)null);
            return;
        }
        int n = -1;
        int n6 = -1;
        block0: for (Class1297 class1297 : this.w()) {
            int n10;
            if (!(class1297 instanceof Class1337) || !((Class1337)class1297).S().equals(class1405)) continue;
            for (n10 = this.w().indexOf(class1297) - 1; n10 > 0; --n10) {
                if (!(this.w().get(n10) instanceof Class1337) || !((Class1337)this.w().get(n10)).S().x()) continue;
                n6 = n10;
                break;
            }
            for (n10 = this.w().indexOf(class1297) + 1; n10 < this.w().size(); ++n10) {
                if (!(this.w().get(n10) instanceof Class1337) || !((Class1337)this.w().get(n10)).S().x()) continue;
                n = n10;
                break block0;
            }
        }
        this.field_2.a(n == -1 ? null : ((Class1337)this.w().get(n)).S());
        this.field_2.b(n6 == -1 ? null : ((Class1337)this.w().get(n6)).S());
        this.M();
    }

    @Override
    public String ad() {
        return this.field_1.H();
    }

    @Override
    public void n() {
        if (this.field_2 == null) {
            return;
        }
        this.field_3 = !this.field_3;
        this.field_2.J();
    }

    @Override
    public boolean m() {
        return this.field_3;
    }

    public static void b(int[] nArray) {
        field_5 = nArray;
    }

    public static int[] am() {
        return field_5;
    }

    static {
        if (Class1336.am() != null) {
            Class1336.b(new int[3]);
        }
    }
}

