package com.sibsutis.devices;

public class PersonalComputer extends Device {
    
    // Конструктор без IP
    public PersonalComputer(int id, int price) {
        super(id, price, null);
    }
    
    // Конструктор с IP
    public PersonalComputer(int id, int price, String ip) {
        super(id, price, ip);
    }
    
    // Реализация абстрактного метода
    @Override
    public String getDeviceType() {
        return "Персональный компьютер";
    }
    
    // equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PersonalComputer that = (PersonalComputer) o;
        // Все поля уже проверены в super.equals()
        return true;
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}