package Opgaver.Testeksamen.navigation;

import java.util.ArrayList;
import java.util.List;

public class NavigationMenu extends NavigationComponent {
    private String name;
    private List<NavigationComponent> componentList;

    public NavigationMenu(String name) {
        this.name = name;
        this.componentList = new ArrayList<>();
    }

    @Override
    public ArrayList<NavigationComponent> getChildren() {
        return new ArrayList<>(componentList);
    }

    @Override
    public void addChild(NavigationComponent component) {
        if (!componentList.contains(component))
            componentList.add(component);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void print() {
        System.out.println("\n--- Menu: " + getName() + " ---");
        for (NavigationComponent component : componentList) {
            component.print();
        }
    }

}
