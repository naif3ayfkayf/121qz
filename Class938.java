/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import a.Class4;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import manthe.Class1100;
import manthe.Class1146;
import manthe.Class1152;
import manthe.Class1194;
import manthe.Class1223;
import manthe.Class1237;
import manthe.Class1257;
import manthe.Class1275;
import manthe.Class1401;
import manthe.Class1423;
import manthe.Class1434;
import manthe.Class1441;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class153;
import manthe.Class163;
import manthe.Class192;
import manthe.Class21;
import manthe.Class226;
import manthe.Class232;
import manthe.Class237;
import manthe.Class245;
import manthe.Class254;
import manthe.Class255;
import manthe.Class26;
import manthe.Class267;
import manthe.Class277;
import manthe.Class281;
import manthe.Class336;
import manthe.Class44;
import manthe.Class521;
import manthe.Class725;
import manthe.Class840;
import manthe.Class847;
import manthe.Class859;
import manthe.Class895;
import manthe.Class90;
import manthe.Class956;
import manthe.Class962;
import manthe.Class991;

public class Class938 {
    public final static boolean field_0 = false;
    public final static boolean field_1 = false;
    public final static String field_2 = "4.06";
    private final static int[] field_3 = new int[]{13, 15, 23};
    public static boolean field_4 = false;
    public static boolean field_5;
    public static Class938 field_6;
    private final ConcurrentMap<Integer, Class859> field_7;
    private final ConcurrentMap<Integer, Class859> field_8;
    private final ConcurrentMap<Integer, Class859> field_9;
    private final ConcurrentMap<Integer, Class859> field_10;
    private final boolean field_11;
    private final Class163 field_12;
    private final Class1434 field_13;
    public Class521 field_14;
    public boolean field_15;
    private Class1146 field_16;
    private Class962 field_17;
    private Class277 field_18;
    private Class26 field_19;
    private Class1152 field_20;
    private Class840 field_21;
    private Class1257 field_22;
    private Class267 field_23;
    private Class1223 field_24;
    private Class895 field_25;
    private Class1237 field_26;
    private Class245 field_27;
    private Class255 field_28;
    private Class1441 field_29;
    private Class254 field_30;
    private Class1100 field_31;
    private boolean field_32;
    private boolean field_33;
    private Class859 field_34;
    private Class859 field_35;
    private Class859 field_36;
    private Class859 field_37;
    private Class859 field_38;
    private Class859 field_39;
    private Class232 field_40;
    private Class1423 field_41;
    private String field_42;
    private boolean field_43;
    private Class226 field_44;
    private Class237 field_45;
    private Class21 field_46;
    private Class153 field_47;
    private final String field_48 = "proxima";
    private final String field_49 = "arial";
    private static String[] field_50;

    /*
     * Unable to fully structure code
     */
    public Class938() {
        block4: {
            super();
            this.field_7 = new ConcurrentHashMap<Integer, Class859>();
            this.field_8 = new ConcurrentHashMap<Integer, Class859>();
            this.field_9 = new ConcurrentHashMap<Integer, Class859>();
            this.field_10 = new ConcurrentHashMap<Integer, Class859>();
            var1_1 = Class938.P();
            this.field_12 = new Class163();
            this.field_13 = new Class1434();
            this.field_48 = "proxima";
            this.field_49 = "arial";
            Class938.field_6 = this;
            this.field_11 = Class1.iv();
            v0 = this;
            if (var1_1 == null) ** GOTO lbl19
            if (v0.field_11) break block4;
            this.field_14 = new Class521();
            try {
                v0 = this;
lbl19:
                // 2 sources

                v0.field_14.method_0();
            }
            catch (Exception var2_2) {
                // empty catch block
            }
        }
    }

    public static void a(String string) {
        Class1.p(String.format("[%02d] %s", System.currentTimeMillis(), string));
    }

    public static void a(Exception exception) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        exception.printStackTrace(printWriter);
        String string = "\nException " + exception.getClass().getCanonicalName() + " " + stringWriter.toString();
        Class938.a(string);
    }

    public static boolean C() {
        int[] nArray = field_3;
        int n = nArray.length;
        int n6 = 0;
        while (n6 < n) {
            int n10 = nArray[n6];
            if (n10 == Class192.c()) {
                return true;
            }
            ++n6;
        }
        return false;
    }

    public void i() {
        String[] stringArray = Class938.P();
        Class15.a();
        String[] stringArray2 = stringArray;
        Class938 class938 = this;
        if (stringArray2 != null) {
            if (class938.field_11) {
                Class1.fs();
                Class15.a();
                Class1.rsc();
            }
            this.field_16 = new Class1146();
            this.field_16.c();
            Class1.fs();
            Class1146.field_0.clear();
            this.field_16 = new Class1146();
            class938 = this;
        }
        class938.field_16.c();
        Class1.su(Class336.E().f());
        Executors.newSingleThreadExecutor().execute(new Class1194(this));
        if (Class281.b()) {
            Class938.b(new String[4]);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void B() {
        String[] stringArray = Class938.P();
        Class938 class938 = this;
        if (stringArray != null) {
            block9: {
                if (!class938.field_11) {
                    this.field_20 = new Class1152();
                    this.field_20.a();
                    while (!this.field_20.b()) {
                        try {
                            Thread.sleep(10L);
                        }
                        catch (InterruptedException interruptedException) {
                            interruptedException.printStackTrace();
                            if (stringArray != null) {
                                continue;
                            }
                            break block9;
                        }
                    }
                    return;
                }
            }
            this.field_44 = new Class226();
            this.field_44.e();
            class938 = this;
        }
        class938.field_44.a();
        while (!this.field_44.f()) {
            try {
                Thread.sleep(10L);
                if (stringArray == null) return;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                if (stringArray != null) continue;
            }
        }
        this.field_44.b();
    }

    public void v() {
        block6: {
            Class938 class938;
            block4: {
                block5: {
                    String[] stringArray = Class938.P();
                    class938 = this;
                    if (stringArray == null) break block4;
                    if (class938.field_11) break block5;
                    this.field_20.c();
                    if (stringArray != null) break block6;
                }
                this.field_44.c();
                class938 = this;
            }
            class938.field_44.a();
        }
        if (Class192.c() == 15) {
            // empty if block
        }
    }

    public void Q() {
        Class938 class938;
        String[] stringArray;
        block9: {
            block10: {
                String[] stringArray2 = Class938.P();
                this.field_21 = new Class840();
                this.field_21.a(24, 1);
                this.B();
                this.field_17 = new Class962();
                this.field_30 = new Class254();
                this.field_22 = new Class1257();
                this.field_23 = new Class267();
                this.field_26 = new Class1237();
                this.field_27 = new Class245();
                this.field_28 = new Class255();
                this.field_29 = new Class1441();
                this.field_18 = new Class277();
                this.field_18.g();
                this.field_28.field_30 = this.field_18.b(Class1401.class);
                this.field_19 = new Class26();
                this.field_25 = new Class895();
                stringArray = stringArray2;
                this.field_25.c();
                this.field_24 = new Class1223();
                this.field_24.a((JsonObject)null);
                this.field_18.d();
                this.z();
                this.field_18.a();
                this.v();
                class938 = this;
                if (stringArray != null) {
                    if (class938.field_28.field_32.u().booleanValue() && Class938.C()) {
                        ((Class991)this.field_28.field_29.c()).g(true);
                        Class1.sb();
                        ((Class991)this.field_28.field_29.c()).g(true);
                    }
                    class938 = this;
                }
                if (stringArray == null) break block9;
                if (class938.field_24.a() == null) break block10;
                class938 = field_6;
                if (stringArray == null) break block9;
                if (class938.D().field_2.u().booleanValue()) {
                    this.field_24.a().x();
                }
            }
            this.field_31 = new Class1100();
            Class1516.an();
            Class1275.ar();
            class938 = field_6;
        }
        Class1516 class1516 = class938.H().b(Class1516.class);
        if (stringArray != null) {
            if (class1516.field_11.u().booleanValue()) {
                this.field_13.a("Finished Loading", "Press " + class1516.a() + " to open GUI", 5000L);
            }
            this.field_43 = false;
        }
        if (stringArray == null) {
            Class281.b(!Class281.c());
        }
    }

    public Class1146 M() {
        return this.field_16;
    }

    public void b(boolean bl) {
        new Class847(this, bl).start();
    }

    public Class277 H() {
        return this.field_18;
    }

    public Class962 o() {
        return this.field_17;
    }

    public Class1152 O() {
        return this.field_20;
    }

    public boolean x() {
        return this.field_15;
    }

    public Class840 y() {
        return this.field_21;
    }

    public Class232 s() {
        return this.field_40;
    }

    public Class1257 N() {
        return this.field_22;
    }

    public Class267 b() {
        return this.field_23;
    }

    public Class1223 l() {
        return this.field_24;
    }

    public Class1237 f() {
        return this.field_26;
    }

    public Class895 F() {
        return this.field_25;
    }

    public void a(JsonObject jsonObject) {
        JsonArray jsonArray;
        if (jsonObject.get("friends") != null && !jsonObject.get("friends").isJsonNull()) {
            jsonArray = jsonObject.get("friends").getAsJsonArray();
            this.field_22.a(jsonArray);
        }
        if (jsonObject.get("profiles") != null && !jsonObject.get("profiles").isJsonNull()) {
            jsonArray = jsonObject.get("profiles").getAsJsonObject();
            this.field_24.a((JsonObject)jsonArray);
        }
        if (jsonObject.get("otherdata") != null && !jsonObject.get("otherdata").isJsonNull() && (jsonArray = jsonObject.get("otherdata").getAsJsonArray()).size() > 0) {
            this.field_30.a(jsonArray);
            if (this.field_24.a(this.field_29.field_4.a()) != null) {
                Class44 class44 = this.field_24.a(this.field_29.field_4.a());
                this.field_24.c(class44);
            }
        }
    }

    public JsonObject c() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("friends", (JsonElement)this.field_22.c());
        jsonObject.add("profiles", (JsonElement)this.field_24.e());
        jsonObject.add("otherdata", (JsonElement)this.field_30.a());
        return jsonObject;
    }

    public void z() {
        try {
            String string = new String(Class90.a(Class1.gs()));
            JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
            jsonReader.setLenient(true);
            JsonObject jsonObject = (JsonObject)new Gson().fromJson(jsonReader, JsonObject.class);
            if (jsonObject != null) {
                field_6.a(jsonObject);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void K() {
        try {
            try {
                if (field_6.l().a() != null) {
                    field_6.l().a().B();
                }
            }
            catch (Exception exception) {
                Class938.a(exception);
                Class1.mb(1);
            }
            JsonObject jsonObject = field_6.c();
            Class1.ss(Class90.a(jsonObject.toString().getBytes()));
            for (Class44 class44 : this.field_24.d()) {
                class44.a(true);
            }
            this.r().a("Saved Settings", "Your settings have been successfully saved.", 2000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.field_43 = false;
    }

    public void p() {
        if (this.field_41 == null || this.field_41.a()) {
            this.field_41 = new Class1423();
            new Thread(this.field_41).start();
        } else {
            this.field_41.a(true);
        }
    }

    public Class255 t() {
        return this.field_28;
    }

    public Class245 d() {
        return this.field_27;
    }

    public boolean L() {
        return this.field_32;
    }

    public void d(boolean bl) {
        this.field_32 = bl;
    }

    public boolean m() {
        return this.field_33;
    }

    public void c(boolean bl) {
        this.field_33 = bl;
    }

    public Class1441 D() {
        return this.field_29;
    }

    public Class254 T() {
        return this.field_30;
    }

    public Class1100 R() {
        return this.field_31;
    }

    public Class21 e() {
        if (this.field_46 == null) {
            this.field_46 = new Class21();
            this.field_47 = new Class153();
        }
        return this.field_46;
    }

    public Class153 w() {
        return this.field_47;
    }

    public void S() {
        field_4 = true;
        this.field_40 = new Class232();
        this.field_40.a();
        this.field_13.a("Blatant Enabled", "Vape is now in Blatant Mode.", Class956.WARNING, 5000L);
    }

    public void k() {
        this.field_40.b();
    }

    private void method_0() {
        this.field_34 = new Class859("arial", 16);
        this.field_7.put(16, this.field_34);
        this.field_38 = new Class859("arial", 12);
        this.field_7.put(12, this.field_38);
        this.field_35 = new Class859("proxima", 16);
        this.field_8.put(16, this.field_35);
        this.field_39 = new Class859("proxima", 12);
        this.field_8.put(12, this.field_39);
        this.field_36 = new Class859("arialbd", 16);
        this.field_9.put(16, this.field_36);
        this.field_37 = new Class859("proximabd", 16);
        this.field_10.put(16, this.field_37);
    }

    public Class859 a(boolean bl) {
        if (bl) {
            return Class1516.field_2 != null && Class1516.field_2.ab() ? this.field_37 : this.field_36;
        }
        return Class1516.field_2 != null && Class1516.field_2.ab() ? this.field_35 : this.field_34;
    }

    public Class859 j() {
        return this.a(false);
    }

    public Class859 E() {
        return Class1516.field_2 != null && Class1516.field_2.ab() ? this.field_39 : this.field_38;
    }

    public Class859 a(double d3) {
        return this.b(d3, true);
    }

    public Class859 b(double d3, boolean bl) {
        int n;
        int n6 = (int)(16.0 * d3);
        int n10 = n = Class1516.field_2.field_9.u() != false ? 1 : Class336.s().x();
        if (n == 0) {
            n = 3;
        }
        if (!bl) {
            n = 1;
        }
        n6 *= n;
        if (Class1516.field_2.ab()) {
            if (!this.field_8.containsKey(n6)) {
                Class859 class859 = new Class859("proxima", n6);
                this.field_8.put(n6, class859);
                return class859;
            }
            return (Class859)this.field_8.get(n6);
        }
        if (!this.field_7.containsKey(n6)) {
            Class859 class859 = new Class859("arial", n6);
            this.field_7.put(n6, class859);
            return class859;
        }
        return (Class859)this.field_7.get(n6);
    }

    public Class859 a(double d3, boolean bl) {
        int n;
        int n6 = (int)(16.0 * d3);
        int n10 = n = Class1516.field_2.field_9.u() != false ? 1 : Class336.s().x();
        if (n == 0) {
            n = 3;
        }
        if (!bl) {
            n = 1;
        }
        n6 *= n;
        if (Class1516.field_2.ab()) {
            if (!this.field_10.containsKey(n6)) {
                Class859 class859 = new Class859("proximabd", n6);
                this.field_10.put(n6, class859);
                return class859;
            }
            return (Class859)this.field_10.get(n6);
        }
        if (!this.field_9.containsKey(n6)) {
            Class859 class859 = new Class859("arialbd", n6);
            this.field_9.put(n6, class859);
            return class859;
        }
        return (Class859)this.field_9.get(n6);
    }

    public void G() {
        Class4.onGuiClosed(Class4.getGuiObject());
        Class336.a(null);
        Class1516 class1516 = this.H().b(Class1516.class);
        class1516.z();
        this.F().c();
        class1516.k();
        this.z();
    }

    public synchronized String J() {
        if (this.field_42 == null) {
            String string = Class1.gp("all");
            byte[] byArray = Class90.a(string);
            this.field_42 = new String(byArray);
        }
        return this.field_42;
    }

    public void n() {
        this.field_43 = true;
    }

    public boolean q() {
        return this.field_43;
    }

    public boolean h() {
        return this.field_11;
    }

    public Class226 u() {
        return this.field_44;
    }

    public Class26 A() {
        return this.field_19;
    }

    public Class163 I() {
        return this.field_12;
    }

    public void g() {
        this.method_0();
        Class725.b();
    }

    public Class1434 r() {
        return this.field_13;
    }

    static Class237 method_1(Class938 class938) {
        return class938.field_45;
    }

    static boolean method_2(Class938 class938) {
        return class938.field_11;
    }

    static Class226 method_3(Class938 class938) {
        return class938.field_44;
    }

    static Class21 method_4(Class938 class938) {
        return class938.field_46;
    }

    static {
        Class938.b(new String[5]);
        field_5 = false;
    }

    public static void b(String[] stringArray) {
        field_50 = stringArray;
    }

    public static String[] P() {
        return field_50;
    }

    private static Exception method_5(Exception exception) {
        return exception;
    }
}

