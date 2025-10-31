package MenuItem;
import java.util.ArrayList;

class Order {
    private ArrayList<OrderItem> items;
    private String namaPelanggan;
    private String noMeja;

    public Order(String namaPelanggan, String noMeja) {
        this.items = new ArrayList<>();
        this.namaPelanggan = namaPelanggan;
        this.noMeja = noMeja;
    }

    public void tambahItem(MenuItem menu, int jumlah) {
        items.add(new OrderItem(menu, jumlah));
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNoMeja() {
        return noMeja;
    }


    public double hitungTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getTotalItem() {
        int total = 0;
        for (OrderItem item : items) {
            total += item.getJumlah();
        }
        return total;
    }
}