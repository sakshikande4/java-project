class Item {

    int id;
    String name;

    Item(int i, String n) {

        id = i;
        name = n;
    }
}

public class Main {

    public static void main(String[] args) {

        Item[][] warehouse = new Item[2][2];

        Item a = new Item(101, "Laptop");
        Item b = new Item(102, "Mouse");

  
        warehouse[0][0] = a;
        warehouse[1][1] = b;

       
        System.out.println("Warehouse Items:\n");

        for(int i = 0; i < 2; i++) {

            for(int j = 0; j < 2; j++) {

                if(warehouse[i][j] != null) {

                    System.out.println(
                        warehouse[i][j].id + " " +
                        warehouse[i][j].name +
                        " at location [" + i + "][" + j + "]"
                    );
                }
            }
        }

       
        int searchId = 102;

        System.out.println("\nSearching...\n");

        for(int i = 0; i < 2; i++) {

            for(int j = 0; j < 2; j++) {

                if(warehouse[i][j] != null &&
                   warehouse[i][j].id == searchId) {

                    System.out.println(
                        "Item Found at [" + i + "][" + j + "]"
                    );

                    System.out.println(
                        "Item Name: " +
                        warehouse[i][j].name
                    );
                }
            }
        }
    }
}

