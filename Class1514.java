/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class166;
import manthe.Class28;
import manthe.Class282;
import manthe.Class309;
import manthe.Class336;
import manthe.Class356;
import manthe.Class390;
import manthe.Class769;
import manthe.Class842;

public class Class1514
extends Class1405 {
    private final Queue<String> field_0 = new ConcurrentLinkedQueue<String>();
    private final List<Integer> field_1 = new ArrayList<Integer>();
    private final Class133 field_2 = Class133.a((Object)this, "Callout", false, "Calls out who the suspected murderer is in chat.");
    private final Class166 field_3 = Class166.a((Object)this, "murder-messages", "Messages", "Use %s to use the murderer's name", Class166.field_1, Arrays.asList("%s is the murderer!", "i saw that %s!"));
    private final Class137 field_4 = Class137.a((Object)this, "Delay", "#", "ms", 0.0, 3100.0, 5000.0, "Delay between murderer callouts.");
    private final Class135 field_5 = Class135.a((Object)this, "murderer-items", "Murderer Items", Class135.field_2, Arrays.asList(new Class842("swords"), new Class842("shovels"), new Class842("axes"), new Class842("pickaxes"), new Class842(288), new Class842(396), new Class842(421), new Class842(398), new Class842(369), new Class842(75), new Class842(50), new Class842(352)));
    private final Class28 field_6 = new Class28();
    private Object field_7;

    public Class1514() {
        super("MurdererFinder", -11859, Class106.field_6, "Shows a list of suspected Murderers.");
        this.field_2.a(this.field_4, this.field_3);
        this.a(this.field_2, this.field_4, this.field_3, this.field_5);
    }

    @Override
    public void t() {
        if (this.field_1.size() > 0) {
            Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
            int n = 25;
            Class309 class309 = Class336.m();
            class309.d("\u00a7nMurderer List", (double)(class282.g() / 2 - 20), 15.0, -1);
            for (Object e10 : Class336.t().k()) {
                Class356 class356;
                if (!Class15.field_3.isAssignableFrom(e10.getClass()) || Class15.field_4.isAssignableFrom(e10.getClass()) || !this.field_1.contains((class356 = new Class356(e10)).q())) continue;
                class309.d(class356.S(), (double)(class282.g() / 2 - 20), (double)n, -1);
                n += 10;
            }
        }
    }

    @Override
    public void b(Class769 class769) {
        if (this.field_7 == null || !Class336.t().a().equals(this.field_7)) {
            this.field_1.clear();
            this.field_0.clear();
            this.field_7 = Class336.t().a();
        }
        if (this.field_0.size() > 0 && this.field_6.a(this.field_4.a().longValue())) {
            Class336.k().a(this.field_0.poll());
            this.field_6.d();
        }
        Iterator iterator = Class336.t().k().iterator();
        while (iterator.hasNext()) {
            Class356 class356;
            Object e10 = iterator.next();
            if (!Class15.field_3.isAssignableFrom(e10.getClass()) || Class15.field_4.isAssignableFrom(e10.getClass()) || this.field_1.contains((class356 = new Class356(e10)).q()) || !class356.a_().d() || !this.field_5.a(class356.a_())) continue;
            this.field_1.add(class356.q());
            if (!this.field_2.u().booleanValue()) continue;
            List<String> list = this.field_3.s();
            int n = (int)Math.round((double)list.size() * Math.random());
            if (n >= list.size()) {
                n = list.size() - 1;
            }
            String string = list.get(n).replace("%s", class356.S());
            this.field_0.add(string);
        }
        return;
    }

    public boolean a(Class390 class390) {
        if (!class390.a(Class15.field_3)) {
            return false;
        }
        return this.field_1.contains(class390.q());
    }
}

