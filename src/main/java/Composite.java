import java.util.ArrayList;
import java.util.List;

public class Composite {
    public static void main(String[] args) {
        System.out.println("\n~Меню приложения~");

        Menu fileMenu = new Menu("file");
        fileMenu.add(new MenuItem("New", 0.0));
        fileMenu.add(new MenuItem("Open", 0.0));
        fileMenu.add(new MenuItem("Exit", 0.0));

        Menu editMenu = new Menu("edit");
        editMenu.add(new MenuItem("Copy", 0.0));
        editMenu.add(new MenuItem("Paste", 0.0));

        Menu mainMenu = new Menu("Main");
        mainMenu.add(fileMenu);
        mainMenu.add(editMenu);

        mainMenu.print("");
        System.out.println("Всего пунктов: "+ mainMenu.countItems());
    }

}

interface MenuComponent{
    void print(String indent);
}

class MenuItem implements MenuComponent{
    private final String name;
    private final double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s%s - $%.2f%n", indent, name, price);
    }
}

class Menu implements MenuComponent{
    private final String name;
    private final List<MenuComponent> items = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(MenuComponent item){
         items.add(item);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + name);
        for (MenuComponent item : items){
            item.print(indent + " ");
        }
    }

    public int countItems(){
        int count = 0;

        for (MenuComponent item : items){
            if (item instanceof MenuItem) {
                count++;
            }  else if (item instanceof Menu){
                count += ((Menu) item).countItems();
            }
        }
        return count;
    }
}
