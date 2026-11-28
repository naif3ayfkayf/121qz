/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import manthe.Class106;
import manthe.Class1201;
import manthe.Class1263;
import manthe.Class133;
import manthe.Class135;
import manthe.Class1405;
import manthe.Class1465;
import manthe.Class1493;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class28;
import manthe.Class336;
import manthe.Class34;
import manthe.Class363;
import manthe.Class389;
import manthe.Class397;
import manthe.Class41;
import manthe.Class422;
import manthe.Class424;
import manthe.Class434;
import manthe.Class439;
import manthe.Class441;
import manthe.Class452;
import manthe.Class455;
import manthe.Class460;
import manthe.Class62;
import manthe.Class769;
import manthe.Class842;
import manthe.Class938;
import manthe.Class948;
import manthe.Class967;

public class Class1484
extends Class1405 {
    private final Queue<Integer> field_0 = new ArrayDeque<Integer>();
    private final Class28 field_1 = new Class28();
    private final Class175 field_2 = Class175.a(this, "Delay", "#", "", 1.0, 100.0, 120.0, 200.0, 1.0);
    private final Class133 field_3 = Class133.a((Object)this, "Best Items", true, "Keeps the best set of armor, sword, axe, pickaxe and bow");
    private final Class133 field_4 = Class133.a((Object)this, "Remove Negative Potions", true, "Will always throw out negative potions");
    private final Class133 field_5 = Class133.a((Object)this, "Remove Food", true, "Remove Food except for Golden Apples");
    private final Class133 field_6 = Class133.a((Object)this, "Open Inventory", true, "Opens your inventory when cleaning.");
    private final Class133 field_7 = Class133.a((Object)this, "Inventory Only", true, "Only cleans while your inventory is open.");
    private final Class135 field_8 = Class135.a((Object)this, "invcleaner-whitelisted", "Whitelisted", Class135.field_0, 1, Collections.emptyList());
    private final Class135 field_9 = Class135.a((Object)this, "invcleaner-blacklisted", "Blacklisted", Class135.field_2, Collections.emptyList());
    private final Class967 field_10 = new Class967("On Key");
    private final Class967 field_11 = new Class967("Toggle");
    private final Class150 field_12 = Class150.a((Object)this, "Activation", this.field_10, this.field_10, this.field_11);
    private Class424[] field_13;
    private Class424 field_14;
    private Class424 field_15;
    private Class424 field_16;
    private Class424 field_17;
    private boolean field_18;
    private static String[] field_19;

    public Class1484() {
        super("InvCleaner", -13181746, Class106.field_2, "Cleans blacklisted items from your inventory.\nDoes not throw out whitelisted items.");
        this.field_12.a(this.field_6, this.field_7);
        this.field_12.a((Class169)this.field_6, this.field_10);
        this.field_12.a((Class169)this.field_7, this.field_11);
        this.a(this.field_12, this.field_2, this.field_6, this.field_7, this.field_3, this.field_4, this.field_5, this.field_8, this.field_9);
    }

    private static double method_0(Class424 class424) {
        int n = 0;
        if (class424.e()) {
            return n;
        }
        if (class424.k().d() && class424.k().a(Class15.field_104)) {
            Class439 class439 = new Class439(class424.k());
            n = class439.m();
        }
        return n += Class397.a(new Class424[]{class424}, Class460.a(Class336.k()));
    }

    public static double b(Class424 class424) {
        double d3 = Class1484.method_0(class424);
        d3 += (double)Class397.a(32, class424);
        d3 += (double)Class397.a(16, class424);
        d3 += (double)Class397.a(19, class424);
        d3 += (double)Class397.a(20, class424);
        d3 += (double)Class397.a(48, class424);
        return d3 += (double)Class397.a(34, class424);
    }

    @Override
    public boolean p() {
        return this.field_12.v() == this.field_10;
    }

    public boolean S() {
        return this.N() && this.field_18 && (this.field_6.u() != false || Class336.x().e());
    }

    @Override
    public void m() {
        this.field_8.b("344", 1);
        this.field_8.b("384", 1);
        this.field_8.b("332", 1);
        this.field_8.b("346", 1);
        this.field_8.b("368", 1);
        this.field_9.b("280", -1);
        this.field_9.b("287", -1);
        this.field_9.b("318", -1);
        this.field_9.b("345", -1);
        this.field_9.b("288", -1);
        this.field_9.b("374", -1);
        this.field_9.b("116", -1);
        this.field_9.b("54", -1);
        this.field_9.b("145", -1);
    }

    @Override
    public void s() {
        this.field_0.clear();
        this.field_18 = false;
    }

    private boolean method_1() {
        Object object;
        Class363 class363 = Class336.k();
        if (!Class336.x().a(Class15.field_29) && this.field_6.u().booleanValue() && this.field_12.v() == this.field_10) {
            int n = Class336.s().t().i();
            Class389.a(n, true);
            Class389.a(n);
            Class389.a(n, false);
            return false;
        }
        this.field_13 = this.method_5();
        this.field_14 = this.method_4(Class15.field_43, new Class62(this));
        this.field_15 = this.method_4(Class15.field_121, new Class948(this));
        this.field_17 = this.method_4(Class15.field_115, new Class34(this));
        this.field_16 = this.method_4(Class15.field_81, new Class1263(this));
        if (class363.aY().e()) {
            return false;
        }
        HashMap<Integer, Class1201> hashMap = new HashMap<Integer, Class1201>();
        block4: for (Class434 object2 : class363.aY().f()) {
            try {
                if (!object2.h() || object2.f().e()) continue;
                for (Object object3 : class363.aU().g()) {
                    if (object3 != null && object3.equals(object2.f())) continue block4;
                }
                object = object2.f().k();
                int list = Class455.a((Class455)object);
                Class842 class842 = this.field_8.d(object2.f().k().h() + "");
                if (class842 == null) {
                    class842 = this.field_8.d(object2.f().k().a(object2.f()));
                }
                if (class842 != null && class842.c()) {
                    Object object3;
                    if (hashMap.containsKey(list)) {
                        object3 = (Class1201)hashMap.get(list);
                    } else {
                        Class1201 class1201 = new Class1201(list, class842.f());
                        hashMap.put(list, class1201);
                        object3 = class1201;
                    }
                    ((Class1201)object3).a(object2.g());
                }
                if (!this.method_3(object2.f())) continue;
                this.method_2(object2.g());
            }
            catch (Exception exception) {
                Class938.a(exception);
            }
        }
        try {
            for (Map.Entry entry : hashMap.entrySet()) {
                object = (Class1201)entry.getValue();
                ((Class1201)object).c();
                List<Integer> list = ((Class1201)object).a();
                if (list.size() <= 0) continue;
                for (int i = Class1201.method_0((Class1201)object); i < list.size(); ++i) {
                    this.method_2(list.get(i));
                }
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
        return true;
    }

    @Override
    public void b(Class769 class769) {
        if (Class938.field_6.H().b(Class41.class).U() || Class938.field_6.H().b(Class1493.class).V() || Class938.field_6.H().b(Class1465.class).S() || Class938.field_6.t().c()) {
            this.field_18 = false;
            return;
        }
        Class363 class363 = Class336.k();
        if (!this.field_18) {
            if (this.method_1() && !this.field_18 && this.field_12.v() == this.field_10) {
                this.d(false);
                if (this.field_6.u().booleanValue()) {
                    class363.aX();
                }
            }
            return;
        }
        if (this.field_12.v() == this.field_11 && this.field_7.u().booleanValue() && (!Class336.x().a(Class15.field_29) || class363.a8().g())) {
            return;
        }
        if (this.field_18 && this.field_6.u().booleanValue() && !Class336.x().a(Class15.field_29)) {
            this.z();
            return;
        }
        if (!this.field_0.isEmpty()) {
            if (this.field_1.a((long)this.field_2.t())) {
                this.field_1.d();
                int n = this.field_0.poll();
                Class336.K().a(class363.aY().g(), n, 0, 0, class363);
            }
            return;
        }
        if (this.field_12.v() == this.field_10) {
            this.d(false);
            if (this.field_6.u().booleanValue()) {
                class363.aX();
            }
        } else {
            this.field_18 = false;
        }
        if (class363.a8().g() && Class336.x().a(Class15.field_29) && this.field_12.v() == this.field_10) {
            this.d(false);
        }
    }

    private void method_2(int n) {
        if (this.field_0.contains(n)) {
            return;
        }
        this.field_0.add(n);
        this.field_0.add(-999);
        this.field_18 = true;
    }

    private boolean method_3(Class424 class424) {
        Class439 class439;
        Class455 class455 = class424.k();
        if (class455.a(Class15.field_104) && this.field_13[(class439 = new Class439(class455)).k()] != null && !this.field_13[class439.k()].equals(class424)) {
            return true;
        }
        boolean bl = true;
        if (this.field_3.u().booleanValue()) {
            bl = class455.a(Class15.field_115) && !this.field_17.equals(class424) || class455.a(Class15.field_121) && !this.field_15.equals(class424) || class455.a(Class15.field_43) && !this.field_14.equals(class424) || class455.a(Class15.field_81) && !this.field_16.equals(class424);
        }
        return this.field_9.a(class424) || bl || this.field_5.u() != false && class455.a(Class15.field_42) && !class455.a(Class15.field_120) || this.field_4.u() != false && class455.a(Class15.field_28) && this.method_6(class424);
    }

    private Class424 method_4(Class clazz, Comparator comparator) {
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        for (Class434 class434 : Class336.k().aY().f()) {
            if (!class434.h() || !class434.f().d() || !class434.f().k().a(clazz)) continue;
            arrayList.add(class434.f());
        }
        arrayList.sort(comparator);
        Collections.reverse(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Class424)arrayList.get(0);
    }

    private Class424[] method_5() {
        Class424[] class424Array = new Class424[4];
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        List<Class434> list = Class336.k().aY().f();
        for (Class434 class281 : list) {
            if (!class281.h() || !class281.f().k().a(Class15.field_104)) continue;
            arrayList.add(class281.f());
        }
        Iterator<Class434> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Class424 class424 = (Class424)((Object)iterator.next());
            Class439 class439 = new Class439(class424.k());
            Class424 class4242 = class424Array[class439.k()];
            if (class4242 != null && !(Class1484.method_0(class424) > Class1484.method_0(class4242))) continue;
            class424Array[class439.k()] = class424;
        }
        return class424Array;
    }

    private boolean method_6(Class424 class424) {
        Class422 class422;
        Class441 class441;
        if (!class424.k().a(Class15.field_28)) {
            return false;
        }
        Class452 class452 = new Class452(class424.k());
        List<Class422> list = class452.f(class424);
        Iterator<Class422> iterator = list.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(class441 = Class441.a((class422 = iterator.next()).g())).r());
        return true;
    }

    public Class135 X() {
        return this.field_8;
    }

    public Class135 U() {
        return this.field_9;
    }

    @Override
    public void a(JsonObject jsonObject) {
        JsonObject jsonObject2;
        JsonArray jsonArray;
        super.a(jsonObject);
        if (jsonObject.get("whitelisted-items") != null) {
            jsonArray = jsonObject.get("whitelisted-items").getAsJsonArray();
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("id", this.field_8.e());
            jsonObject2.add("value", (JsonElement)jsonArray);
            this.field_8.a(jsonObject2);
        }
        if (jsonObject.get("blacklisted-items") != null) {
            jsonArray = jsonObject.get("blacklisted-items").getAsJsonArray();
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("id", this.field_9.e());
            jsonObject2.add("value", (JsonElement)jsonArray);
            this.field_9.a(jsonObject2);
        }
    }

    public static void b(String[] stringArray) {
        field_19 = stringArray;
    }

    public static String[] T() {
        return field_19;
    }

    static {
        if (Class1484.T() != null) {
            Class1484.b(new String[2]);
        }
    }
}

