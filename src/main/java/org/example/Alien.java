package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    @Autowired
    @Qualifier("laptop")
    private Computer comp;

    public Alien(){
        System.out.println("Alien object created");
    }

    public Alien(Computer comp) {
        System.out.println("parameterised constructor");
        this.comp = comp;
    }

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public  void run(){
        System.out.println(" I love you so much i saw you in my dreams yesterday");
        comp.compile();
    }

}
