/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fermap;
public class Korm {
     private String InventarNumber; // Инвентарный номер
    private String firma;           // Модель
    private String type;            // Тип: "ПК", "Ноутбук", "Монитор", "Принтер" и т.д.
    private String dlyakogo;             // Процессор
    private int kolvo;
    private String goden;          // ОЗУ в ГБ
    private String status;          // Статус: "В наличие", "На складе", "Отсутствует", "Списан"


    // Конструктор
    public Korm(String InventarNumber, String firma, String type, 
                    String dlyakogo, int kolvo, String goden, String status) {
        this.InventarNumber = InventarNumber;
        this.firma = firma;
        this.type = type;
        this.dlyakogo = dlyakogo;
        this.kolvo = kolvo;
        this.goden = goden;
        this.status = status;
    }
// Геттеры и сеттеры
    public String getInventarNumber() { return InventarNumber; }
    public String getFirma() { return firma; }
    public String getType() { return type; }
    public String getDlyakogo() { return dlyakogo; }
    public int getKolvo() { return kolvo; }
    public String getGoden() { return goden; }
    public String getStatus() { return status; }


    public void setStatus(String status) { this.status = status; }


    // Метод для вывода информации
    @Override
    public String toString() {
        return "Инв. №: " + InventarNumber +
               ", Фирма: " + firma +
               ", Тип: " + type +
               ", Для кого: " + dlyakogo +
               ", Количество: " + kolvo + " кг" +
               ", Годен до:" + goden +
               ", Статус: " + status;
    }

    public void setGoden(String goden) {
        this.goden = goden;
    }

    public void setInventarNumber(String InventarNumber) {
        this.InventarNumber = InventarNumber;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDlyakogo(String dlyakogo) {
        this.dlyakogo = dlyakogo;
    }

    public void setKolvo(int kolvo) {
        this.kolvo = kolvo;
    }
}


