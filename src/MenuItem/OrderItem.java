package MenuItem;

class OrderItem {
    private MenuItem menu;
    private int jumlah;
    
    public OrderItem(MenuItem menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }
    
    public MenuItem getMenu() {
        return menu;
    }
    
    public int getJumlah() {
        return jumlah;
    }

    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }
}