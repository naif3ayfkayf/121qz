/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1003;
import manthe.Class106;
import manthe.Class1094;
import manthe.Class1438;
import manthe.Class1452;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class255;
import manthe.Class336;
import manthe.Class45;
import manthe.Class66;
import manthe.Class721;
import manthe.Class726;
import manthe.Class731;
import manthe.Class735;
import manthe.Class736;
import manthe.Class739;
import manthe.Class740;
import manthe.Class744;
import manthe.Class745;
import manthe.Class746;
import manthe.Class749;
import manthe.Class750;
import manthe.Class751;
import manthe.Class752;
import manthe.Class753;
import manthe.Class754;
import manthe.Class755;
import manthe.Class758;
import manthe.Class762;
import manthe.Class763;
import manthe.Class766;
import manthe.Class768;
import manthe.Class769;
import manthe.Class770;
import manthe.Class773;
import manthe.Class774;
import manthe.Class777;
import manthe.Class789;
import manthe.Class793;
import manthe.Class815;
import manthe.Class821;
import manthe.Class835;
import manthe.Class895;
import manthe.Class938;
import manthe.Class945;
import manthe.Class956;
import manthe.Class957;

public class Class1405
extends Class1452
implements Class66 {
    private final String field_0;
    private final int field_1;
    private final int field_2;
    private final List<Class169> field_3 = new ArrayList<Class169>();
    private final List<Class945> field_4 = new ArrayList<Class945>();
    private final List<Class1438> field_5 = new ArrayList<Class1438>();
    protected Class106 field_6;
    private String field_7;
    private boolean field_8;
    private boolean field_9;
    private boolean field_10 = false;
    private String field_11;
    private Class957 field_12;
    private Class1094 field_13;
    private boolean field_14 = true;
    private boolean field_15;
    private static int field_16;

    public Class1405(String string, int n, int n6, Class106 class106, String string2) {
        this.field_0 = string;
        this.field_1 = n;
        this.field_2 = n6;
        this.field_6 = class106;
        this.field_11 = string2;
        if (n != 0) {
            this.c().add(n);
        }
    }

    public Class1405(String string, int n, Class106 class106) {
        this(string, 0, n, class106, null);
    }

    public Class1405(String string, int n, Class106 class106, String string2) {
        this(string, 0, n, class106, string2);
    }

    private Class1405(String string, int n) {
        this(string, n, 0, Class106.field_0, null);
    }

    public Class1405(String string) {
        this(string, 0, Class106.field_0);
    }

    public void z() {
        if (this.n() && !Class1.ib()) {
            return;
        }
        if (this.p() && this.c().isEmpty()) {
            return;
        }
        boolean bl = this.field_8;
        this.d(!this.field_8);
        if (Class895.field_12 != null) {
            Class895.field_12.an();
        }
        if (Class1516.field_2.field_17.u().booleanValue() && bl != this.field_8 && this.Q() != Class106.field_0) {
            Class938.field_6.r().a(new Class45(Class956.INFO, "Module Toggled", new Class1003(this.H() + " \u00a7fhas been " + (this.N() ? "\u00a7aEnabled" : "\u00a7cDisabled") + "\u00a7f!", Class956.INFO, true), 0.0, 0.0, 750L));
        }
    }

    public boolean N() {
        return this.field_8;
    }

    public void a(boolean bl, boolean bl2) {
        if (this.n() && !Class1.ib()) {
            return;
        }
        if (!bl2 && this.l() != null && !this.x() && bl) {
            Class938.field_6.r().a("Hidden Module", "Attempted to toggle " + this.H() + "!", Class956.WARNING, 2500L);
            return;
        }
        this.field_8 = bl;
        if (this.field_8) {
            this.s();
        } else {
            this.J();
        }
        Class938.field_6.H().a(this);
        if (this.l() != null) {
            this.l().n(this.field_8);
        }
    }

    public void d(boolean bl) {
        this.a(bl, false);
    }

    @Override
    public String H() {
        return this.field_0;
    }

    public String w() {
        return this.field_7 != null && !this.field_7.equals("") ? Class255.field_3 + "7 " + this.field_7 : "";
    }

    public void a(String string) {
        this.field_7 = string;
    }

    public int y() {
        return this.field_2;
    }

    public Class106 Q() {
        return this.field_6;
    }

    public boolean n() {
        return false;
    }

    public void a(Class749 class749) {
        if (class749.getKey() <= 0) {
            return;
        }
        if (this.c().isEmpty()) {
            return;
        }
        if (class749.isDown() && Class336.x().a() == null) {
            this.a(class749.getKey());
        }
    }

    public void a(Class758 class758) {
    }

    public void s() {
        this.field_5.forEach(Class1405::s);
    }

    public void J() {
        this.field_5.forEach(Class1405::J);
    }

    public void b(Class769 class769) {
    }

    public void a(Class769 class769) {
    }

    public void a(Class763 class763) {
    }

    public void a(Class773 class773) {
    }

    public void b(Class773 class773) {
    }

    public void a(Class726 class726) {
    }

    public void a(Class793 class793) {
    }

    public void a(Class821 class821) {
    }

    public void a(Class721 class721) {
    }

    public void a(Class777 class777) {
    }

    public void a(Class752 class752) {
    }

    public void a(Class766 class766) {
    }

    public void a(Class789 class789) {
    }

    public void a(Class815 class815) {
    }

    public void a(Class835 class835) {
    }

    public void a(Class768 class768) {
    }

    public void a(Class762 class762) {
    }

    public void a(Class753 class753) {
    }

    public void a(Class770 class770) {
    }

    public void t() {
    }

    public void a(Class755 class755) {
    }

    public void a(Class745 class745) {
    }

    public void a(Class735 class735) {
    }

    public void b(Class754 class754) {
    }

    public void a(Class754 class754) {
    }

    public void a(Class746 class746) {
    }

    public void a(Class774 class774) {
    }

    public void a(Class731 class731) {
    }

    public void a(Class739 class739) {
    }

    public void a(Class736 class736) {
    }

    public void a(Class744 class744) {
    }

    public void a(Class750 class750) {
    }

    public void a(Class751 class751) {
    }

    public void a(Class740 class740) {
    }

    public void k() {
    }

    public void m() {
    }

    public void a(Class1405 class1405) {
    }

    public List<Class1438> O() {
        return this.field_5;
    }

    public List<Class169> r() {
        return this.field_3;
    }

    public Class1438 b(String string) {
        Class1438 class1438;
        Iterator<Class1438> iterator = this.O().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class1438 = iterator.next()).H().equalsIgnoreCase(string));
        return class1438;
    }

    public Class169 c(String string) {
        Class169 class169;
        Iterator<Class169> iterator = this.r().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class169 = iterator.next()).e().equalsIgnoreCase(string) && !class169.H().equalsIgnoreCase(string));
        return class169;
    }

    public void a(Class1438 ... class1438Array) {
        this.O().addAll(Arrays.asList(class1438Array));
    }

    public void a(Class169 ... class169Array) {
        this.r().addAll(Arrays.asList(class169Array));
    }

    public List<Class945> K() {
        if (!this.field_10) {
            this.method_0();
        }
        return this.field_4;
    }

    private void method_0() {
        Iterator<Class169> iterator = this.r().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_10 = true;
                return;
            }
            Class169 class169 = iterator.next();
            if (class169.c() == null) continue;
            this.field_4.add((Class945)class169.c());
        }
    }

    public JsonObject R() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.H());
        jsonObject.add("keybinds", (JsonElement)this.b());
        JsonArray jsonArray = new JsonArray();
        for (Class169 class169 : this.field_3) {
            if (!class169.f()) continue;
            jsonArray.add((JsonElement)class169.m());
        }
        jsonObject.add("values", (JsonElement)jsonArray);
        if (this.field_13 != null) {
            jsonObject.addProperty("visible", Boolean.valueOf(this.field_13.Y().G()));
        }
        return jsonObject;
    }

    public void a(JsonObject jsonObject) {
        this.c().clear();
        if (jsonObject.get("name") != null && !jsonObject.get("name").isJsonNull() && jsonObject.get("name").getAsString().equalsIgnoreCase(this.H())) {
            if (jsonObject.get("keybind") != null && !jsonObject.get("keybind").isJsonNull()) {
                this.c(jsonObject.get("keybind").getAsInt());
                this.c().add(this.P());
            } else if (jsonObject.get("keybinds") != null && jsonObject.get("keybinds").isJsonArray()) {
                try {
                    this.a(jsonObject.getAsJsonArray("keybinds"));
                }
                catch (Exception exception) {}
            } else {
                this.c().clear();
                this.c().add(this.field_1);
            }
            JsonArray jsonArray = jsonObject.getAsJsonArray("values");
            Iterator iterator = jsonArray.iterator();
            while (iterator.hasNext()) {
                JsonObject jsonObject2 = ((JsonElement)iterator.next()).getAsJsonObject();
                for (Class169 class169 : this.field_3) {
                    if (!class169.e().equalsIgnoreCase(jsonObject2.get("id").getAsString())) continue;
                    class169.a(jsonObject2);
                }
            }
            if (jsonObject.get("visible") != null && !jsonObject.get("visible").isJsonNull() && this.field_13 != null) {
                boolean bl = jsonObject.get("visible").getAsBoolean();
                this.field_13.Y().g(bl);
            }
        }
    }

    public String M() {
        return this.field_11;
    }

    public void d(String string) {
        this.field_11 = string;
    }

    public int P() {
        return this.field_1;
    }

    public void q() {
    }

    public void a(long l, boolean bl) {
        if (this.field_12 != null) {
            this.field_12.a(false);
        }
        this.field_12 = new Class957(this, l, bl);
        new Thread(this.field_12).start();
    }

    public boolean p() {
        return this.field_9;
    }

    @Override
    public String g() {
        return String.format(" %s7[%sr%s%s7]%sr %s", Class255.field_3, Class255.field_3, this.a(), Class255.field_3, Class255.field_3, this.H());
    }

    public String toString() {
        return "Module{name='" + this.field_0 + '\'' + ", defaultKeybind=" + this.field_1 + ", guiColor=" + this.field_2 + ", values=" + this.field_3 + ", components=" + this.field_4 + ", subModules=" + this.field_5 + ", guiCategory=" + this.field_6 + ", suffix='" + this.field_7 + '\'' + ", enabled=" + this.field_8 + ", requiresBind=" + this.field_9 + ", registeredComponents=" + this.field_10 + ", tooltip='" + this.field_11 + '\'' + ", moduleRunnable=" + this.field_12 + ", guiButton=" + this.field_13 + ", defaultVisible=" + this.field_14 + ", favorited=" + this.field_15 + '}';
    }

    @Override
    public void h() {
        this.z();
    }

    public boolean v() {
        return this.field_14;
    }

    public void c(boolean bl) {
        this.field_14 = bl;
    }

    public Class1094 l() {
        return this.field_13;
    }

    public void a(Class1094 class1094) {
        this.field_13 = class1094;
    }

    public boolean x() {
        if (this.field_13 != null && this.field_13.Y() != null) {
            return this.field_13.Y().G();
        }
        return false;
    }

    public boolean L() {
        return this.field_15;
    }

    public void a(boolean bl) {
        if (bl) {
            Class938.field_6.A().b(this);
        } else {
            Class938.field_6.A().c(this);
        }
    }

    public void b(boolean bl) {
        this.field_15 = bl;
    }

    @Override
    public boolean j() {
        return this.field_8;
    }

    public static void d(int n) {
        field_16 = n;
    }

    public static int u() {
        return field_16;
    }

    public static int o() {
        int n = Class1405.u();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1405.o() == 0) {
            Class1405.d(61);
        }
    }
}

