class mammal {
    void mam(){
        System.out.println("Inside Mammal class");
    }
}

class Lion extends mammal{
    void roar(){
        System.out.println("Inside Lion class");
    }
}

class Human extends mammal{
    void hum(){
        System.out.println("Inside Human class");
    }
}

class main3 {
    public static void main(String[] args) {
        Lion obj = new Lion();
        obj.mam();
        obj.roar();

        Human s = new Human();
        s.hum();
        
    }
}
