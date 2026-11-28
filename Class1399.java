/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1308;
import manthe.Class1342;
import manthe.Class1516;
import manthe.Class204;
import manthe.Class938;

public class Class1399
extends Class1342 {
    public Class1399(String string) {
        super(string);
        this.e(false);
        this.G = Class1399.b.field_0;
    }

    @Override
    public void Q() {
        if (!this.L()) {
            this.c("");
            return;
        }
        String[] stringArray = this.N().split(" ");
        String string = stringArray[0];
        String string2 = stringArray.length > 1 ? stringArray[1] : stringArray[0];
        Class938.field_6.N().b(new Class204(string, string2));
        Class1516.b(Class1308.class).ak();
        this.c("");
    }

    @Override
    public double l() {
        return this.e() - 35.0;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

