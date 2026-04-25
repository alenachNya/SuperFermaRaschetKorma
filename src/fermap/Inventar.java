/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fermap;
import java.util.ArrayList;
import java.util.List;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Student
 */
public class Inventar {
    private List<Korm> korms = new ArrayList<>();


    // Добавить технику
    public void addKorm(Korm korm) {
        korms.add(korm);
        System.out.println("Добавлен корм: " + korm.getInventarNumber());
    }


    // Удалить по инвентарному номеру
    public boolean removeKorm(String InventarNumber) {
        return korms.removeIf(c -> c.getInventarNumber().equals(InventarNumber));
    }


    // Найти по инвентарному номеру
    public Korm findKorm(String InventarNumber) {
        for (Korm c : korms) {
            if (c.getInventarNumber().equals(InventarNumber)) {
                return c;
            }
        }
        return null;
    }


    // Вывести весь список
    public void printAll() {
        if (korms.isEmpty()) {
            System.out.println("Склад пуст.");
            return;
        }
        System.out.println("=== Учет корма для животных ===");
        for (Korm c : korms) {
            System.out.println(c);
        }
    }


    // Пример: изменить статус
    public void updateStatus(String InventarNumber, String newStatus) {
        Korm kor = findKorm(InventarNumber);
        if (kor != null) {
            kor.setStatus(newStatus);
            System.out.println("Статус обновлен для " + InventarNumber);
        } else {
            System.out.println("Корм не найден.");
        }
    }
}