package com.sibsutis.devices;

public class Phone extends Device {
    
    // Конструктор без IP
    public Phone(int id, int price) {
        super(id, price, null);
    }
    
    // Конструктор с IP
    public Phone(int id, int price, String ip) {
        super(id, price, ip);
    }
    
    // Реализация абстрактного метода
    @Override
    public String getDeviceType() {
        return "Телефон";
    }
    
    // equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Phone phone = (Phone) o;
        // Все поля уже проверены в super.equals()
        return true;
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}