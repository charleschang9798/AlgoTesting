//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    List<Item> l = new ArrayList<Item>();
    l.add(new Item("a", 1));
    l.add(new Item("b", 2));
    l.add(new Item("c", 2));
    l.add(new Item("d", 10));
    l.add(new Item("e", 1));

    l.sort(new Comparator<Item>() {
        @Override
        public int compare(Item o1, Item o2) {
            if(o1.num != o2.num){
                return Integer.compare(o2.num, o1.num);
            }
            return o1.name.compareTo(o2.name);
        }
    });

    System.out.println(l);

    l.get(2).num += 4;

    l.sort(new Comparator<Item>() {
        @Override
        public int compare(Item o1, Item o2) {
            if(o1.num != o2.num){
                return Integer.compare(o2.num, o1.num);
            }
            return o1.name.compareTo(o2.name);
        }
    });

    System.out.println(l);
}
