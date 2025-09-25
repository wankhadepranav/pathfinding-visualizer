//There are several types of employees in the Company and they are having different bonuses based on their designation, Let's see how this can be implemented through method overriding.

import java.io.*;
import java.util.*;
import java.math.*;

class Empoyee{
    int bonus(){
        return 500;
    }
}

class Programmer extends Employee{
    int bonus(){
        return 1000;
    }
}

class Manager extends Employee{
    int bonus(){
        return 2000;
    }
}

class poly2{
    public static void main(String[] args) {
        Programmer p=new Programmer();
        Manager m=new Manager();
        System.out.println("Programmer's Bonus:"+p.bonus());
        System.out.println("Manager's Bonus:"+m.bonus());
    }
}
