public class Item {
    String name;
    int num;

    public Item(String name, int num){
        this.name = name;
        this.num = num;
    }

    public String toString(){
        return name + "(" + num + ")";
    }
}
