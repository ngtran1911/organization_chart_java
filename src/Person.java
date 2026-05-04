public class Person extends Component{
    private final String role;
    private final String name;

    public Person(int level, String name, String role){
        super(level);
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print() {
        String space = "";
        for (int i = 0; i < level * 2; i++) {
            space = space + " ";
        }
        if(role != null){
            System.out.println(space +"Worker: " + name + " (" + role +")");
        }else
            System.out.println (space + "Worker: " + name );
    }
}
