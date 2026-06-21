package Opgaver.Ser;

public class App {

    public static void main(String[] args) {

        Storage<Keeper> storageForKeepers = new Storage();

        Keeper legendaryKeeper = storageForKeepers.readObject("src\\Opgaver\\Ser\\stored-legendary-keeper.data");
        System.out.println(legendaryKeeper);

//         Keeper mediocreKeeper = new Keeper("Jesper Hansen");
//         storageForKeepers.saveObject("src\\Opgaver\\Ser\\stored-legendary-keeper.data", mediocreKeeper);
    }
}