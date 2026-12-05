package product;

import java.util.Arrays;
import java.util.NoSuchElementException;

//- создание (+ с начальной мощностью) |+|
//- добавление в конец |+|
//- добавление по индексу |+|
//- получение элемента по индексу |+|
//- удаление элемента по индексу (возвращать удаленный элемент) |+|
//- длина/размер |+|
//- isEmpty() |+|
//- indexOf - индекс вхождения элемента
//- toString
public class ExpandableArray {
    private Product[] products;
    private int size;

    public ExpandableArray() {
        products = new Product[10];
        size = 0;
    }

    public ExpandableArray(int a) {
        if (a <= 0) {
            throw new IllegalArgumentException("Capacity can't have this value");
        } else {
            products = new Product[a];
        }
        size = 0;
    }

    public void addEnd(Product object) {
        if (this.size < products.length) {
            products[this.size] = object;
            this.size += 1;
        } else {
            this.extend();
            this.addEnd(object);
        }
    }

    public void addByIndex(Product product, int a) {
        if (a < 0 || a > this.size) throw new IndexOutOfBoundsException("Невозможно добавить");
        if (this.size < products.length) {
            for (int i = this.size - 1; i >= a ; i--) {
                products[i+1] = products[i];
            }
            products[a] = product;
            this.size ++;
        } else {
            this.extend();
            this.addByIndex(product,a);
        }
    }

    public Product findByIndex(int a) {
        if (this.size == 0) throw new NoSuchElementException("Пустой список");
        if (a < 0 || a >= this.size) throw new IndexOutOfBoundsException("Элемента под таким индексом не существует");
        return products[a];
    }

    public Product deleteByIndex(int a) {
        if (this.size == 0) throw new NoSuchElementException("Пустой список");
        if (a < 0 || a >= this.size) throw new IndexOutOfBoundsException("Элемента под таким индексом не существует");
        Product pr = products[a];
        for (int i = a+1; i <= this.size - 1; i++) {
            products[i-1] = products [i];
        }
        products[size - 1] = null;
        this.size --;
        return pr;
    }

    public String sizeCapacity() {
        return "size:" + this.size + " and capacity:" + products.length;
    }

    public void extend() {
        products = Arrays.copyOf(products, products.length * 2);
    }

    public boolean isEmpty() {
        if (this.size == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        StringBuilder str =  new StringBuilder("");
        for (int i = 0; i < this.size; i++) {
            str.append(products[i]);
            str.append(" ");
        }
        return str.toString();
    }

    public int indexOf(Product product) {
        for (int i = 0; i < this.size; i++) {
            if ((products[i] != null && products[i].equals(product)) || (product == null && products[i] == null)) {
                return i;
            }
        }
        return -1;
    }

}
